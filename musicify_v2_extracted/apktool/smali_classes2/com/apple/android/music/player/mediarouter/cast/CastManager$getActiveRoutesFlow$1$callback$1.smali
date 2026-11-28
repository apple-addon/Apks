.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008\u00a8\u0006\u000b"
    }
    d2 = {
        "com/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1",
        "LN4/m$a;",
        "LN4/m;",
        "router",
        "LN4/m$g;",
        "route",
        "",
        "onRouteAdded",
        "(LN4/m;LN4/m$g;)V",
        "onRouteRemoved",
        "onRouteChanged",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$this$callbackFlow:LPj/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/t<",
            "Ljava/util/List<",
            "+",
            "LN4/m$g;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(LPj/t;Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Ljava/util/List<",
            "+",
            "LN4/m$g;",
            ">;>;",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 4
    .line 5
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onRouteAdded(LN4/m;LN4/m$g;)V
    .locals 1

    .line 1
    const-string v0, "router"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "route"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->access$invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p1, p0}, LIj/b;->i(LPj/w;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 1

    .line 1
    const-string v0, "router"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "route"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->access$invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p1, p0}, LIj/b;->i(LPj/w;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onRouteRemoved(LN4/m;LN4/m$g;)V
    .locals 1

    .line 1
    const-string v0, "router"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "route"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1$callback$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;->access$invokeSuspend$getRoutes(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p1, p0}, LIj/b;->i(LPj/w;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
