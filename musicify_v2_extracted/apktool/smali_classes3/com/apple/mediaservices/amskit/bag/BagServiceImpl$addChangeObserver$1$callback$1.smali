.class public final Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;
.super Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;",
        "call",
        "",
        "changes",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;",
        "AMSKit_fullRelease"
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
            "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;


# direct methods
.method public constructor <init>(LPj/t;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
            ">;",
            "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public call(Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;)V
    .locals 2

    .line 1
    const-string v0, "changes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;->changedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;->asSequence()LFj/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, LFj/t;->N(LFj/i;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;->addedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;->asSequence()LFj/i;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, LFj/t;->N(LFj/i;)Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v0, Ljava/util/Set;

    .line 31
    .line 32
    check-cast v1, Ljava/util/Set;

    .line 33
    .line 34
    invoke-static {v0, v1}, Lbi/v;->S0(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;->removedKeys()Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;->asSequence()LFj/i;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, LFj/t;->N(LFj/i;)Ljava/util/Set;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/util/Set;

    .line 51
    .line 52
    invoke-static {v0, v1}, Lbi/v;->S0(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;->$$this$callbackFlow:LPj/t;

    .line 60
    .line 61
    invoke-interface {p1}, LPj/t;->j()LPj/s;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v1, Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 68
    .line 69
    invoke-direct {v1, v0, p0}, Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;-><init>(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagService;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v1}, LPj/i;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    :catchall_1
    move-exception v0

    .line 79
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    throw v0
.end method
