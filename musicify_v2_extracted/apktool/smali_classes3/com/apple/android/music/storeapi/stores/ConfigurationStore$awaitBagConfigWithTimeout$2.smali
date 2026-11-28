.class final Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout(LNj/G;Loi/l;Loi/p;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2"
    f = "ConfigurationStore.kt"
    l = {
        0x9b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $onSuccess:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $timeout:J

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/stores/ConfigurationStore;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$timeout:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$onSuccess:Loi/l;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$timeout:J

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$onSuccess:Loi/l;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;-><init>(JLcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, v0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->L$0:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->label:I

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LNj/G;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->L$0:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    :try_start_1
    iget-wide v3, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$timeout:J

    .line 36
    .line 37
    new-instance v1, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;

    .line 38
    .line 39
    iget-object v5, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 40
    .line 41
    iget-object v6, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$onSuccess:Loi/l;

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    invoke-direct {v1, v5, v6, v7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;-><init>(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    iput v2, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->label:I

    .line 50
    .line 51
    invoke-static {v3, v4, v1, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 55
    if-ne p0, v0, :cond_2

    .line 56
    .line 57
    return-object v0

    .line 58
    :catch_1
    move-exception v0

    .line 59
    move-object v8, v0

    .line 60
    move-object v0, p1

    .line 61
    move-object p1, v8

    .line 62
    :goto_0
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->$timeout:J

    .line 63
    .line 64
    new-instance p0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v3, "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout ("

    .line 67
    .line 68
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, " ms)"

    .line 75
    .line 76
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {v0, p0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
