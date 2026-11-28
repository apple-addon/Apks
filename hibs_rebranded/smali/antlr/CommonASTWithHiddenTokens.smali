.class public Lantlr/CommonASTWithHiddenTokens;
.super Lantlr/CommonAST;
.source "SourceFile"


# instance fields
.field protected hiddenAfter:Lantlr/CommonHiddenStreamToken;

.field protected hiddenBefore:Lantlr/CommonHiddenStreamToken;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/CommonAST;-><init>()V

    return-void
.end method

.method public constructor <init>(Lantlr/Token;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lantlr/CommonAST;-><init>(Lantlr/Token;)V

    return-void
.end method


# virtual methods
.method public getHiddenAfter()Lantlr/CommonHiddenStreamToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenAfter:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHiddenBefore()Lantlr/CommonHiddenStreamToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenBefore:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public initialize(Lantlr/Token;)V
    .locals 1

    .line 4
    check-cast p1, Lantlr/CommonHiddenStreamToken;

    .line 5
    invoke-super {p0, p1}, Lantlr/CommonAST;->initialize(Lantlr/Token;)V

    .line 6
    invoke-virtual {p1}, Lantlr/CommonHiddenStreamToken;->getHiddenBefore()Lantlr/CommonHiddenStreamToken;

    move-result-object v0

    iput-object v0, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenBefore:Lantlr/CommonHiddenStreamToken;

    .line 7
    invoke-virtual {p1}, Lantlr/CommonHiddenStreamToken;->getHiddenAfter()Lantlr/CommonHiddenStreamToken;

    move-result-object p1

    iput-object p1, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenAfter:Lantlr/CommonHiddenStreamToken;

    return-void
.end method

.method public initialize(Lantlr/collections/AST;)V
    .locals 2

    .line 1
    move-object v0, p1

    check-cast v0, Lantlr/CommonASTWithHiddenTokens;

    invoke-virtual {v0}, Lantlr/CommonASTWithHiddenTokens;->getHiddenBefore()Lantlr/CommonHiddenStreamToken;

    move-result-object v1

    iput-object v1, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenBefore:Lantlr/CommonHiddenStreamToken;

    .line 2
    invoke-virtual {v0}, Lantlr/CommonASTWithHiddenTokens;->getHiddenAfter()Lantlr/CommonHiddenStreamToken;

    move-result-object v0

    iput-object v0, p0, Lantlr/CommonASTWithHiddenTokens;->hiddenAfter:Lantlr/CommonHiddenStreamToken;

    .line 3
    invoke-super {p0, p1}, Lantlr/CommonAST;->initialize(Lantlr/collections/AST;)V

    return-void
.end method
