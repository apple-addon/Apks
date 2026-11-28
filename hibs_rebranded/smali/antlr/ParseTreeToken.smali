.class public Lantlr/ParseTreeToken;
.super Lantlr/ParseTree;
.source "SourceFile"


# instance fields
.field protected token:Lantlr/Token;


# direct methods
.method public constructor <init>(Lantlr/Token;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/ParseTree;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ParseTreeToken;->token:Lantlr/Token;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getLeftmostDerivation(Ljava/lang/StringBuffer;I)I
    .locals 1

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lantlr/ParseTreeToken;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    return p2
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ParseTreeToken;->token:Lantlr/Token;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "<missing token>"

    .line 11
    .line 12
    return-object v0
.end method
