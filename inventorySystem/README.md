

# model/ — your data classes and the enum. Things that are something (a Book, a Category).

# contract/ — the interface lives alone, since multiple packages depend on it (model classes implement it, inventory/order consume it). Keeping it separate avoids circular-dependency confusion.

# inventory/ — the generic container logic. Isolated because it's the "engine" piece.

# order/ — business logic that uses the inventory + enum rules together.

# util/ — pure String/formatting code, kept out of business logic so it's easy to test or swap independently.

# Main.java at the top level — the only place that touches everything, so you can trace the whole flow from one file.