.class final Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1"
    f = "ConfigurationStore.kt"
    l = {
        0x9d,
        0x9d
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

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/stores/ConfigurationStore;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->$onSuccess:Loi/l;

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


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->$onSuccess:Loi/l;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;-><init>(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 33
    .line 34
    iput v3, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->label:I

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {p1, v1, p0, v3, v4}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->bagConfigFlow$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    check-cast p1, LQj/g;

    .line 46
    .line 47
    iput v2, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->label:I

    .line 48
    .line 49
    invoke-static {p1, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_4

    .line 54
    .line 55
    :goto_1
    return-object v0

    .line 56
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->this$0:Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 59
    .line 60
    invoke-static {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->access$getTAG$p(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore$awaitBagConfigWithTimeout$2$1;->$onSuccess:Loi/l;

    .line 64
    .line 65
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method
