.class Lantlr/ActionElement;
.super Lantlr/AlternativeElement;
.source "SourceFile"


# instance fields
.field protected actionText:Ljava/lang/String;

.field protected isSemPred:Z


# direct methods
.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/AlternativeElement;-><init>(Lantlr/Grammar;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lantlr/ActionElement;->isSemPred:Z

    .line 6
    .line 7
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 18
    .line 19
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lantlr/GrammarElement;->column:I

    .line 24
    .line 25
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
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/ActionElement;)V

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
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/ActionElement;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, " "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    iget-boolean v1, p0, Lantlr/ActionElement;->isSemPred:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v1, "?"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v1, ""

    .line 21
    .line 22
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
