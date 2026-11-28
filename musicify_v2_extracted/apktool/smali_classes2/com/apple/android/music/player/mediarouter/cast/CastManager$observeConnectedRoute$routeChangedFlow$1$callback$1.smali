.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "com/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1",
        "LN4/m$a;",
        "LN4/m;",
        "router",
        "LN4/m$g;",
        "route",
        "",
        "onRouteChanged",
        "(LN4/m;LN4/m$g;)V",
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
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LPj/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 12
    .line 13
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    invoke-static {p0, p1}, LIj/b;->i(LPj/w;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
