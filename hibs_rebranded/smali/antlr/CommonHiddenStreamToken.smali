.class public Lantlr/CommonHiddenStreamToken;
.super Lantlr/CommonToken;
.source "SourceFile"


# instance fields
.field protected hiddenAfter:Lantlr/CommonHiddenStreamToken;

.field protected hiddenBefore:Lantlr/CommonHiddenStreamToken;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/CommonToken;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lantlr/CommonToken;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public getHiddenAfter()Lantlr/CommonHiddenStreamToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CommonHiddenStreamToken;->hiddenAfter:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHiddenBefore()Lantlr/CommonHiddenStreamToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CommonHiddenStreamToken;->hiddenBefore:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public setHiddenAfter(Lantlr/CommonHiddenStreamToken;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/CommonHiddenStreamToken;->hiddenAfter:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-void
.end method

.method public setHiddenBefore(Lantlr/CommonHiddenStreamToken;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/CommonHiddenStreamToken;->hiddenBefore:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-void
.end method
