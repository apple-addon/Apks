.class Lantlr/TokenRangeElement;
.super Lantlr/AlternativeElement;
.source "SourceFile"


# instance fields
.field protected begin:I

.field protected beginText:Ljava/lang/String;

.field protected end:I

.field protected endText:Ljava/lang/String;

.field label:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;Lantlr/Token;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p4}, Lantlr/AlternativeElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lantlr/TokenRangeElement;->begin:I

    .line 6
    .line 7
    iput p1, p0, Lantlr/TokenRangeElement;->end:I

    .line 8
    .line 9
    iget-object p1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 10
    .line 11
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 12
    .line 13
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-interface {p1, p4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lantlr/TokenSymbol;->getTokenType()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lantlr/TokenRangeElement;->begin:I

    .line 26
    .line 27
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    .line 32
    .line 33
    iget-object p1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 34
    .line 35
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 36
    .line 37
    invoke-virtual {p3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p4

    .line 41
    invoke-interface {p1, p4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lantlr/TokenSymbol;->getTokenType()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lantlr/TokenRangeElement;->end:I

    .line 50
    .line 51
    invoke-virtual {p3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 62
    .line 63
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
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/TokenRangeElement;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenRangeElement;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/TokenRangeElement;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TokenRangeElement;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/TokenRangeElement;->label:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, ".."

    .line 4
    .line 5
    const-string v2, " "

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lantlr/TokenRangeElement;->label:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    const-string v2, ":"

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 43
    .line 44
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method
