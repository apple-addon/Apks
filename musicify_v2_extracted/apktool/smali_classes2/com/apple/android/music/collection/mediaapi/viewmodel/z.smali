.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/z;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic h:I


# instance fields
.field public final a:Lu3/a;

.field public final b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final c:LJ9/a;

.field public final d:LZj/c;

.field public e:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

.field public final f:Lw9/a;

.field public final g:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lu3/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a:Lu3/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->c:LJ9/a;

    .line 9
    .line 10
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->d:LZj/c;

    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->f:Lw9/a;

    .line 23
    .line 24
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-direct {p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->g:Lai/t;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->g:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method
