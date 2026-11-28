.class final Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->addChangeObserver(Ljava/util/Set;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-",
        "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1"
    f = "BagServiceImpl.kt"
    l = {
        0x79
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LPj/t;",
        "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
        "",
        "<anonymous>",
        "(LPj/t;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $limitedToKeys:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->$limitedToKeys:Ljava/util/Set;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->invokeSuspend$lambda$4(Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$4(Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;->reset()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;->close()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->$limitedToKeys:Ljava/util/Set;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;-><init>(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPj/t;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->L$0:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, LPj/t;

    .line 29
    .line 30
    new-instance v1, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 33
    .line 34
    invoke-direct {v1, p1, v3}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;-><init>(LPj/t;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->$limitedToKeys:Ljava/util/Set;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils;->createChangeObserver(Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 47
    .line 48
    :try_start_0
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5, v3}, Lcom/apple/mediaservices/amskit/bindings/BagService;->observeChanged(Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;

    .line 53
    .line 54
    .line 55
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    invoke-static {v3, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catchall_0
    move-exception p0

    .line 64
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    invoke-static {v3, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_2
    new-instance v3, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;

    .line 71
    .line 72
    invoke-direct {v3}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object v5, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->$limitedToKeys:Ljava/util/Set;

    .line 76
    .line 77
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_3

    .line 86
    .line 87
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v3, v6}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;->insert(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils;->createChangeObserver(Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 102
    .line 103
    :try_start_2
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-virtual {v6, v3, v5}, Lcom/apple/mediaservices/amskit/bindings/BagService;->observeChanged(Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;

    .line 108
    .line 109
    .line 110
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 111
    :try_start_3
    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 112
    .line 113
    .line 114
    invoke-static {v5, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    move-object v5, v6

    .line 121
    :goto_1
    new-instance v3, Lcom/apple/mediaservices/amskit/bag/a;

    .line 122
    .line 123
    invoke-direct {v3, v5, v1}, Lcom/apple/mediaservices/amskit/bag/a;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1$callback$1;)V

    .line 124
    .line 125
    .line 126
    iput v2, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;->label:I

    .line 127
    .line 128
    invoke-static {p1, v3, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-ne p0, v0, :cond_4

    .line 133
    .line 134
    return-object v0

    .line 135
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :catchall_2
    move-exception p0

    .line 139
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 140
    :catchall_3
    move-exception p1

    .line 141
    :try_start_5
    invoke-static {v3, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 145
    :catchall_4
    move-exception p0

    .line 146
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 147
    :catchall_5
    move-exception p1

    .line 148
    invoke-static {v5, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    throw p1
.end method
