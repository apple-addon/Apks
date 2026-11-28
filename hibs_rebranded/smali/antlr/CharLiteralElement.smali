.class Lantlr/CharLiteralElement;
.super Lantlr/GrammarAtom;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lantlr/LexerGrammar;Lantlr/Token;ZI)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lantlr/GrammarAtom;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lantlr/ANTLRLexer;->tokenTypeForCharLiteral(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lantlr/GrammarAtom;->tokenType:I

    .line 14
    .line 15
    iget-object p1, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 25
    .line 26
    iput-boolean p3, p0, Lantlr/GrammarAtom;->not:Z

    .line 27
    .line 28
    iput p4, p0, Lantlr/AlternativeElement;->autoGenType:I

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public generate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/CharLiteralElement;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public look(I)Lantlr/Lookahead;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 4
    .line 5
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/CharLiteralElement;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
