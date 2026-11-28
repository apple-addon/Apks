.class public Lantlr/collections/impl/ASTArray;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public array:[Lantlr/collections/AST;

.field public size:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/collections/impl/ASTArray;->size:I

    .line 6
    .line 7
    new-array p1, p1, [Lantlr/collections/AST;

    .line 8
    .line 9
    iput-object p1, p0, Lantlr/collections/impl/ASTArray;->array:[Lantlr/collections/AST;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public add(Lantlr/collections/AST;)Lantlr/collections/impl/ASTArray;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/collections/impl/ASTArray;->array:[Lantlr/collections/AST;

    .line 2
    .line 3
    iget v1, p0, Lantlr/collections/impl/ASTArray;->size:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Lantlr/collections/impl/ASTArray;->size:I

    .line 8
    .line 9
    aput-object p1, v0, v1

    .line 10
    .line 11
    return-object p0
.end method
