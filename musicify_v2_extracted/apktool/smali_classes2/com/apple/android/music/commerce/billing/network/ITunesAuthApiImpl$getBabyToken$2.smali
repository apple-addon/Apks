.class final Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->getBabyToken(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl$getBabyToken$2"
    f = "ITunesAuthApiImpl.kt"
    l = {
        0x3b,
        0x3b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $clientId:Ljava/lang/String;

.field final synthetic $scope:Ljava/lang/String;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->this$0:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$clientId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$scope:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->this$0:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$clientId:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$scope:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->label:I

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
    return-object p1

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
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

    .line 28
    .line 29
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->this$0:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->access$getITunesAuthApi$p(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;)Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->this$0:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    iput v3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->label:I

    .line 47
    .line 48
    invoke-static {p1, p0}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->access$getCommonHeaders(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    check-cast p1, Ljava/util/Map;

    .line 56
    .line 57
    iget-object v3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$clientId:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->$scope:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    iput-object v5, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->L$0:Ljava/lang/Object;

    .line 69
    .line 70
    iput v2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;->label:I

    .line 71
    .line 72
    invoke-virtual {v1, p1, v3, v4, p0}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;->getBabyToken(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, v0, :cond_4

    .line 77
    .line 78
    :goto_1
    return-object v0

    .line 79
    :cond_4
    return-object p0
.end method
