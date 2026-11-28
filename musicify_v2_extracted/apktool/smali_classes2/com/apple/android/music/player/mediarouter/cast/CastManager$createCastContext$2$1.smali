.class final Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContext(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Lce/b;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $cont:LNj/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/j<",
            "Lce/b;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;LNj/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
            "LNj/j<",
            "-",
            "Lce/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->$cont:LNj/j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lce/b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->invoke(Lce/b;)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lce/b;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lce/b;->c()Lce/j;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getSessionManagerListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    move-result-object v1

    const-class v2, Lce/e;

    .line 5
    invoke-virtual {v0, v1, v2}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTransferCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;

    move-result-object v0

    .line 7
    const-string v1, "Must be called from the main thread."

    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    iget-object v1, p1, Lce/b;->h:Lcom/google/android/gms/internal/cast/Z;

    iget-object v2, v1, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    if-eqz v2, :cond_0

    .line 10
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/cast/d0;->a(Lce/m;)V

    .line 11
    new-instance v0, Lcom/google/android/gms/internal/cast/X;

    .line 12
    invoke-direct {v0, v2}, Lcom/google/android/gms/internal/cast/X;-><init>(Lcom/google/android/gms/internal/cast/d0;)V

    .line 13
    iget-object v1, v1, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, LN4/m;->b()V

    .line 15
    invoke-static {}, LN4/m;->c()LN4/a;

    move-result-object v1

    iput-object v0, v1, LN4/a;->f:Lcom/google/android/gms/internal/cast/X;

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->$cont:LNj/j;

    invoke-interface {v0}, LNj/j;->isActive()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;->$cont:LNj/j;

    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1$1;

    invoke-interface {p0, p1, v0}, LNj/j;->E(Ljava/lang/Object;Loi/q;)V

    :cond_1
    return-void
.end method
