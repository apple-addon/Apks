.class final Lantlr/TokenStreamRewriteEngine$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field final synthetic this$0:Lantlr/TokenStreamRewriteEngine;


# direct methods
.method public constructor <init>(Lantlr/TokenStreamRewriteEngine;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/TokenStreamRewriteEngine$1;->this$0:Lantlr/TokenStreamRewriteEngine;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lantlr/TokenStreamRewriteEngine$RewriteOperation;

    .line 2
    .line 3
    check-cast p2, Lantlr/TokenStreamRewriteEngine$RewriteOperation;

    .line 4
    .line 5
    iget p1, p1, Lantlr/TokenStreamRewriteEngine$RewriteOperation;->index:I

    .line 6
    .line 7
    iget p2, p2, Lantlr/TokenStreamRewriteEngine$RewriteOperation;->index:I

    .line 8
    .line 9
    if-ge p1, p2, :cond_0

    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    return p1

    .line 13
    :cond_0
    if-le p1, p2, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method
