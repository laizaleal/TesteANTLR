// Generated from MinhaLinguagem.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MinhaLinguagemParser}.
 */
public interface MinhaLinguagemListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MinhaLinguagemParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(MinhaLinguagemParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link MinhaLinguagemParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(MinhaLinguagemParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link MinhaLinguagemParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(MinhaLinguagemParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MinhaLinguagemParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(MinhaLinguagemParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MinhaLinguagemParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(MinhaLinguagemParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link MinhaLinguagemParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(MinhaLinguagemParser.TermContext ctx);
}