.class Lantlr/RuleEndElement;
.super Lantlr/BlockEndElement;
.source "SourceFile"


# instance fields
.field protected cache:[Lantlr/Lookahead;

.field protected noFOLLOW:Z


# direct methods
.method public constructor <init>(Lantlr/Grammar;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/BlockEndElement;-><init>(Lantlr/Grammar;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Lantlr/Grammar;->maxk:I

    .line 5
    .line 6
    add-int/lit8 p1, p1, 0x1

    .line 7
    .line 8
    new-array p1, p1, [Lantlr/Lookahead;

    .line 9
    .line 10
    iput-object p1, p0, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public look(I)Lantlr/Lookahead;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 4
    .line 5
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method
