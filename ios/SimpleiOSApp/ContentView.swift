import SwiftUI

struct ContentView: View {
    @State private var name: String = ""
    @State private var greetingText: String = "Hello from Toondemy!"

    var body: some View {
        VStack(spacing: 20) {
            Text(greetingText)
                .font(.title2)
                .multilineTextAlignment(.center)
                .padding(.horizontal)

            TextField("Enter your name", text: $name)
                .textFieldStyle(RoundedBorderTextFieldStyle())
                .padding(.horizontal, 32)

            HStack(spacing: 16) {
                Button("Greet Me") {
                    let trimmed = name.trimmingCharacters(in: .whitespacesAndNewlines)
                    if trimmed.isEmpty {
                        greetingText = "Please enter a name!"
                    } else {
                        greetingText = "Welcome, \(trimmed)!"
                    }
                }
                .buttonStyle(.borderedProminent)

                Button("Reset") {
                    name = ""
                    greetingText = "Hello from Toondemy!"
                }
                .buttonStyle(.bordered)
            }
        }
        .padding()
    }
}
