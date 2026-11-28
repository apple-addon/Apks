.class public final Lp7/c;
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
.field public final a:Lu3/a;

.field public final b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final c:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field

.field public d:Landroidx/paging/e0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lu3/a;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Landroidx/lifecycle/MutableLiveData;)V
    .locals 1

    .line 1
    const-string v0, "queryCmd"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "playlistLoadLiveData"

    .line 7
    .line 8
    invoke-static {p4, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/paging/h$b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lp7/c;->a:Lu3/a;

    .line 15
    .line 16
    iput-object p2, p0, Lp7/c;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 17
    .line 18
    iput-object p4, p0, Lp7/c;->c:Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 4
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
    iget-object v0, p0, Lp7/c;->d:Landroidx/paging/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lp7/d;

    .line 7
    .line 8
    iget-object v1, p0, Lp7/c;->c:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    iget-object v2, p0, Lp7/c;->a:Lu3/a;

    .line 11
    .line 12
    iget-object v3, p0, Lp7/c;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 13
    .line 14
    invoke-direct {v0, v2, v3, v1}, Lp7/d;-><init>(Lu3/a;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Landroidx/lifecycle/MutableLiveData;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lp7/c;->d:Landroidx/paging/e0;

    .line 18
    .line 19
    return-object v0
.end method
