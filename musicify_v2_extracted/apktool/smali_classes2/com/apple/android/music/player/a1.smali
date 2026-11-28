.class public final Lcom/apple/android/music/player/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:LJ4/x;

.field public final synthetic c:Landroidx/lifecycle/C;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;LJ4/x;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/a1;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/a1;->b:LJ4/x;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/a1;->c:Landroidx/lifecycle/C;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/player/a1;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v1, "title"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/player/a1;->b:LJ4/x;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    iget-object p0, p0, Lcom/apple/android/music/player/a1;->c:Landroidx/lifecycle/C;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    new-instance v3, Lcom/apple/android/music/utils/n0;

    .line 38
    .line 39
    invoke-direct {v3, v1, v0, p1, v2}, Lcom/apple/android/music/utils/n0;-><init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x3

    .line 43
    invoke-static {p0, v2, v2, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    :cond_0
    if-eqz v2, :cond_1

    .line 48
    .line 49
    new-instance p0, LI/g1;

    .line 50
    .line 51
    const/4 p1, 0x6

    .line 52
    invoke-direct {p0, p1}, LI/g1;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 56
    .line 57
    .line 58
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
