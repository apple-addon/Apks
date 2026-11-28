.class public abstract Lcom/airbnb/epoxy/paging/PagingEpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/airbnb/epoxy/r;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final DEFAULT_CONFIG:Landroidx/paging/T$d;


# instance fields
.field private final callback:Landroidx/paging/T$b;

.field private customConfig:Landroidx/paging/T$d;

.field private hasNotifiedInsufficientPageSize:Z

.field private isFirstBuildForList:Z

.field private lastBoundPositionWithinList:I

.field private lastBuiltLowerBound:I

.field private lastBuiltUpperBound:I

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field private pagedList:Landroidx/paging/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation
.end field

.field private scrollingTowardsEnd:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/paging/T$d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/paging/T$d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Landroidx/paging/T$d$a;->d:Z

    .line 8
    .line 9
    const/16 v1, 0x64

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroidx/paging/T$d$a;->b(I)V

    .line 12
    .line 13
    .line 14
    iput v1, v0, Landroidx/paging/T$d$a;->c:I

    .line 15
    .line 16
    const/16 v1, 0x14

    .line 17
    .line 18
    iput v1, v0, Landroidx/paging/T$d$a;->b:I

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/paging/T$d$a;->a()Landroidx/paging/T$d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->DEFAULT_CONFIG:Landroidx/paging/T$d;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBoundPositionWithinList:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->scrollingTowardsEnd:Z

    .line 13
    .line 14
    iput v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltLowerBound:I

    .line 15
    .line 16
    iput v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltUpperBound:I

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->customConfig:Landroidx/paging/T$d;

    .line 20
    .line 21
    iput-boolean v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->isFirstBuildForList:Z

    .line 22
    .line 23
    new-instance v0, Lcom/airbnb/epoxy/paging/PagingEpoxyController$a;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController$a;-><init>(Lcom/airbnb/epoxy/paging/PagingEpoxyController;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->callback:Landroidx/paging/T$b;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic access$000(Lcom/airbnb/epoxy/paging/PagingEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->updatePagedListSnapshot()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private config()Landroidx/paging/T$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->customConfig:Landroidx/paging/T$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_1
    sget-object p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->DEFAULT_CONFIG:Landroidx/paging/T$d;

    .line 14
    .line 15
    return-object p0
.end method

.method private hasBuiltFirstItem()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltLowerBound:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method private hasBuiltLastItem()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltUpperBound:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->totalListSize()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-lt v0, p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method private updatePagedListSnapshot()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Landroidx/paging/T;->r()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance v1, Landroidx/paging/m0;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroidx/paging/m0;-><init>(Landroidx/paging/T;)V

    .line 18
    .line 19
    .line 20
    move-object v0, v1

    .line 21
    :goto_0
    iput-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final buildModels()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->isFirstBuildForList:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->config()Landroidx/paging/T$d;

    move-result-object v0

    iget v0, v0, Landroidx/paging/T$d;->d:I

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->config()Landroidx/paging/T$d;

    move-result-object v0

    iget v0, v0, Landroidx/paging/T$d;->a:I

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_1

    .line 3
    iput-boolean v2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->isFirstBuildForList:Z

    .line 4
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v1

    .line 5
    iget-object v1, v1, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 6
    iget-object v1, v1, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 7
    invoke-virtual {v1}, LF/u;->k()I

    move-result v1

    .line 8
    iget-boolean v3, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->hasNotifiedInsufficientPageSize:Z

    const/4 v4, 0x1

    if-nez v3, :cond_2

    if-le v1, v0, :cond_2

    .line 9
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v3, "The page size specified in your PagedList config is smaller than the number of items shown on screen. Increase your page size and/or initial load size."

    invoke-direct {v1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Lcom/airbnb/epoxy/r;->onExceptionSwallowed(Ljava/lang/RuntimeException;)V

    .line 10
    iput-boolean v4, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->hasNotifiedInsufficientPageSize:Z

    .line 11
    :cond_2
    iget-boolean v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->scrollingTowardsEnd:Z

    if-eqz v1, :cond_3

    const v1, 0x3f333333    # 0.7f

    goto :goto_1

    :cond_3
    const v1, 0x3e99999a    # 0.3f

    :goto_1
    int-to-float v3, v0

    mul-float/2addr v3, v1

    float-to-int v1, v3

    sub-int/2addr v0, v1

    .line 12
    iget-object v3, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    iget v5, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBoundPositionWithinList:I

    sub-int/2addr v3, v5

    sub-int/2addr v3, v4

    sub-int v3, v1, v3

    if-lez v3, :cond_4

    add-int/2addr v0, v3

    sub-int/2addr v1, v3

    :cond_4
    sub-int v3, v0, v5

    if-lez v3, :cond_5

    sub-int/2addr v0, v3

    add-int/2addr v1, v3

    :cond_5
    sub-int/2addr v5, v0

    .line 13
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltLowerBound:I

    .line 14
    iget v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBoundPositionWithinList:I

    add-int/2addr v0, v1

    iget-object v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltUpperBound:I

    .line 16
    iget-object v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    iget v2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltLowerBound:I

    invoke-interface {v1, v2, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->buildModels(Ljava/util/List;)V

    return-void
.end method

.method public abstract buildModels(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public getCurrentList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPagedList()Landroidx/paging/T;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 2
    .line 3
    return-object p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;I",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBuiltLowerBound:I

    .line 2
    .line 3
    add-int/2addr p1, p3

    .line 4
    iget-object p2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    iget-object p2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Landroidx/paging/T;->s(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget p2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBoundPositionWithinList:I

    .line 20
    .line 21
    if-ge p2, p1, :cond_1

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p2, 0x0

    .line 26
    :goto_0
    iput-boolean p2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->scrollingTowardsEnd:Z

    .line 27
    .line 28
    iput p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->lastBoundPositionWithinList:I

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->config()Landroidx/paging/T$d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget p1, p1, Landroidx/paging/T$d;->b:I

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iget p2, p2, Lcom/airbnb/epoxy/s;->l:I

    .line 41
    .line 42
    sub-int/2addr p2, p3

    .line 43
    if-ge p2, p1, :cond_2

    .line 44
    .line 45
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->hasBuiltLastItem()Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-nez p2, :cond_2

    .line 50
    .line 51
    iget-boolean p2, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->scrollingTowardsEnd:Z

    .line 52
    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    :cond_2
    if-ge p3, p1, :cond_4

    .line 56
    .line 57
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->hasBuiltFirstItem()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    iget-boolean p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->scrollingTowardsEnd:Z

    .line 64
    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    :cond_3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 68
    .line 69
    .line 70
    :cond_4
    return-void
.end method

.method public setConfig(Landroidx/paging/T$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->customConfig:Landroidx/paging/T$d;

    .line 2
    .line 3
    return-void
.end method

.method public setList(Landroidx/paging/T;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/T<",
            "TT;>;)V"
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    if-ne p1, v0, :cond_0

    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    if-eqz v0, :cond_1

    .line 9
    iget-object v1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->callback:Landroidx/paging/T$b;

    invoke-virtual {v0, v1}, Landroidx/paging/T;->B(Landroidx/paging/T$b;)V

    :cond_1
    if-eqz p1, :cond_2

    .line 10
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->callback:Landroidx/paging/T$b;

    .line 11
    const-string v1, "callback"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    invoke-virtual {p1, v0}, Landroidx/paging/T;->d(Landroidx/paging/T$b;)V

    :cond_2
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->isFirstBuildForList:Z

    .line 14
    invoke-direct {p0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->updatePagedListSnapshot()V

    return-void
.end method

.method public setList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    if-ne p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->setList(Landroidx/paging/T;)V

    :cond_1
    if-nez p1, :cond_2

    .line 4
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    :cond_2
    iput-object p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->isFirstBuildForList:Z

    .line 6
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    return-void
.end method

.method public totalListSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->pagedList:Landroidx/paging/T;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, v0, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/paging/V;->getSize()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagingEpoxyController;->list:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method
