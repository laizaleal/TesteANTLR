import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
    public static void main(String[] args) throws Exception {

        String input = "1 + 2 + 3";

        CharStream cs = CharStreams.fromString(input);

        MinhaLinguagemLexer lexer = new MinhaLinguagemLexer(cs);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        MinhaLinguagemParser parser = new MinhaLinguagemParser(tokens);

        ParseTree tree = parser.prog();

        System.out.println(tree.toStringTree(parser));
    }
}