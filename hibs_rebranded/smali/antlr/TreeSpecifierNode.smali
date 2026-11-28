.class Lantlr/TreeSpecifierNode;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private firstChild:Lantlr/TreeSpecifierNode;

.field private nextSibling:Lantlr/TreeSpecifierNode;

.field private parent:Lantlr/TreeSpecifierNode;

.field private tok:Lantlr/Token;


# direct methods
.method public constructor <init>(Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lantlr/TreeSpecifierNode;->parent:Lantlr/TreeSpecifierNode;

    .line 6
    .line 7
    iput-object v0, p0, Lantlr/TreeSpecifierNode;->firstChild:Lantlr/TreeSpecifierNode;

    .line 8
    .line 9
    iput-object v0, p0, Lantlr/TreeSpecifierNode;->nextSibling:Lantlr/TreeSpecifierNode;

    .line 10
    .line 11
    iput-object p1, p0, Lantlr/TreeSpecifierNode;->tok:Lantlr/Token;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getFirstChild()Lantlr/TreeSpecifierNode;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeSpecifierNode;->firstChild:Lantlr/TreeSpecifierNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNextSibling()Lantlr/TreeSpecifierNode;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeSpecifierNode;->nextSibling:Lantlr/TreeSpecifierNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParent()Lantlr/TreeSpecifierNode;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeSpecifierNode;->parent:Lantlr/TreeSpecifierNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getToken()Lantlr/Token;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TreeSpecifierNode;->tok:Lantlr/Token;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFirstChild(Lantlr/TreeSpecifierNode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TreeSpecifierNode;->firstChild:Lantlr/TreeSpecifierNode;

    .line 2
    .line 3
    iput-object p0, p1, Lantlr/TreeSpecifierNode;->parent:Lantlr/TreeSpecifierNode;

    .line 4
    .line 5
    return-void
.end method

.method public setNextSibling(Lantlr/TreeSpecifierNode;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lantlr/TreeSpecifierNode;->nextSibling:Lantlr/TreeSpecifierNode;

    .line 2
    .line 3
    iget-object v0, p0, Lantlr/TreeSpecifierNode;->parent:Lantlr/TreeSpecifierNode;

    .line 4
    .line 5
    iput-object v0, p1, Lantlr/TreeSpecifierNode;->parent:Lantlr/TreeSpecifierNode;

    .line 6
    .line 7
    return-void
.end method
