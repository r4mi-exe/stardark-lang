package stardark;
import java.util.List;

// Sealed interface representing different types of statements in the AST
sealed interface Stmt {
    record Var(Token name, Expr initializer) implements Stmt {}
    record Expression(Expr expression) implements Stmt {}
    record Print(Expr expression) implements Stmt {}
    record Block(List<Stmt> statements) implements Stmt {}
}