.class public final synthetic Lcom/apple/android/music/player/mediarouter/cast/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LN4/m;

.field public final synthetic b:Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;


# direct methods
.method public synthetic constructor <init>(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/c;->a:LN4/m;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/c;->b:Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/c;->b:Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/c;->a:LN4/m;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->c(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;)Lkotlin/Unit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
