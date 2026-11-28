.class public Lcom/auraudio/music/helpers/lastfm/PaginatedResult;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private page:I

.field private pageResults:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation
.end field

.field private totalPages:I


# direct methods
.method public constructor <init>(IILjava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Collection<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->page:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->totalPages:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->pageResults:Ljava/util/Collection;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getPage()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->page:I

    .line 2
    .line 3
    return v0
.end method

.method public getPageResults()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->pageResults:Ljava/util/Collection;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalPages()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->totalPages:I

    .line 2
    .line 3
    return v0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->pageResults:Ljava/util/Collection;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/lastfm/PaginatedResult;->getPageResults()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
