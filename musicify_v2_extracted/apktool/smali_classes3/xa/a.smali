.class public final Lxa/a;
.super Landroidx/paging/h$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/h$b<",
        "Ljava/lang/Integer;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Lu3/a;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;Landroidx/lifecycle/MutableLiveData;Lu3/a;Z)V
    .locals 1

    .line 1
    const-string v0, "mPathQueryParams"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mPaginationStatusResult"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/paging/h$b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lxa/a;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lxa/a;->b:Ljava/util/Map;

    .line 17
    .line 18
    iput-object p3, p0, Lxa/a;->c:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    iput-object p4, p0, Lxa/a;->d:Lu3/a;

    .line 21
    .line 22
    iput-boolean p5, p0, Lxa/a;->e:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/h<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/b;

    .line 2
    .line 3
    iget-object v2, p0, Lxa/a;->b:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v3, p0, Lxa/a;->c:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object v1, p0, Lxa/a;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lxa/a;->d:Lu3/a;

    .line 10
    .line 11
    iget-boolean v5, p0, Lxa/a;->e:Z

    .line 12
    .line 13
    invoke-direct/range {v0 .. v5}, Lxa/b;-><init>(Ljava/lang/String;Ljava/util/Map;Landroidx/lifecycle/MutableLiveData;Lu3/a;Z)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
