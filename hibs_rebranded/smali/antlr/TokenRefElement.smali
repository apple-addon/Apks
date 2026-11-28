.class Lantlr/TokenRefElement;
.super Lantlr/GrammarAtom;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;ZI)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p4}, Lantlr/GrammarAtom;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lantlr/GrammarAtom;->not:Z

    .line 5
    .line 6
    iget-object p3, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 7
    .line 8
    iget-object p3, p3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 9
    .line 10
    iget-object p4, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p3, p4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 19
    .line 20
    new-instance p3, Ljava/lang/StringBuffer;

    .line 21
    .line 22
    const-string p4, "Undefined token symbol: "

    .line 23
    .line 24
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p4, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p3, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    iget-object p4, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 37
    .line 38
    invoke-virtual {p4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {p1, p3, p4, v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {p3}, Lantlr/TokenSymbol;->getTokenType()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iput p1, p0, Lantlr/GrammarAtom;->tokenType:I

    .line 59
    .line 60
    invoke-virtual {p3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1}, Lantlr/GrammarAtom;->setASTNodeType(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 72
    .line 73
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
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/TokenRefElement;)V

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
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/GrammarAtom;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
