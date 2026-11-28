.class Lantlr/TokenSymbol;
.super Lantlr/GrammarSymbol;
.source "SourceFile"


# instance fields
.field protected ASTNodeType:Ljava/lang/String;

.field protected paraphrase:Ljava/lang/String;

.field protected ttype:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/GrammarSymbol;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lantlr/TokenSymbol;->paraphrase:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lantlr/TokenSymbol;->ttype:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getASTNodeType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenSymbol;->ASTNodeType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParaphrase()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenSymbol;->paraphrase:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenType()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/TokenSymbol;->ttype:I

    .line 2
    .line 3
    return v0
.end method

.method public setASTNodeType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TokenSymbol;->ASTNodeType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setParaphrase(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TokenSymbol;->paraphrase:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTokenType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/TokenSymbol;->ttype:I

    .line 2
    .line 3
    return-void
.end method
