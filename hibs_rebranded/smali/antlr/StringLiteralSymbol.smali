.class Lantlr/StringLiteralSymbol;
.super Lantlr/TokenSymbol;
.source "SourceFile"


# instance fields
.field protected label:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
