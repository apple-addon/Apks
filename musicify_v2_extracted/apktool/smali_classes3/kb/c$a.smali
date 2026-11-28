.class public final Lkb/c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkb/c;->subscribe(Lzh/n;)V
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
    c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getPageFromUrlSingle$$inlined$singleFromCoroutine$1$1"
    f = "BrowseRxBridge.kt"
    l = {
        0x28
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LMh/a$a;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/HashMap;

.field public final synthetic e:Ljava/util/Map;

.field public final synthetic f:Ljava/lang/Class;


# direct methods
.method public constructor <init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)V
    .locals 1

    .line 1
    sget-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    iput-object p1, p0, Lkb/c$a;->b:LMh/a$a;

    .line 4
    .line 5
    iput-object p3, p0, Lkb/c$a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lkb/c$a;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    iput-object p5, p0, Lkb/c$a;->e:Ljava/util/Map;

    .line 10
    .line 11
    iput-object p6, p0, Lkb/c$a;->f:Ljava/lang/Class;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lkb/c$a;

    .line 2
    .line 3
    iget-object v1, p0, Lkb/c$a;->b:LMh/a$a;

    .line 4
    .line 5
    sget-object p1, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 6
    .line 7
    iget-object v4, p0, Lkb/c$a;->d:Ljava/util/HashMap;

    .line 8
    .line 9
    iget-object v3, p0, Lkb/c$a;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lkb/c$a;->e:Ljava/util/Map;

    .line 12
    .line 13
    iget-object v6, p0, Lkb/c$a;->f:Ljava/lang/Class;

    .line 14
    .line 15
    move-object v2, p2

    .line 16
    invoke-direct/range {v0 .. v6}, Lkb/c$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lkb/c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lkb/c$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lkb/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lkb/c$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lkb/c$a;->b:LMh/a$a;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lkb/c$a;->c:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lkb/c$a;->d:Ljava/util/HashMap;

    .line 35
    .line 36
    iget-object v4, p0, Lkb/c$a;->e:Ljava/util/Map;

    .line 37
    .line 38
    iput v3, p0, Lkb/c$a;->a:I

    .line 39
    .line 40
    invoke-static {p1, v1, v4, p0}, LBb/g;->c(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_2

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    sget-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 50
    .line 51
    iget-object p0, p0, Lkb/c$a;->f:Ljava/lang/Class;

    .line 52
    .line 53
    invoke-virtual {v0, p1, p0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    instance-of p1, p0, Lcom/apple/android/music/model/PageModuleResponse;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    move-object p1, p0

    .line 62
    check-cast p1, Lcom/apple/android/music/model/PageModuleResponse;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const/4 p1, 0x0

    .line 66
    :goto_1
    if-eqz p1, :cond_4

    .line 67
    .line 68
    invoke-static {p1}, Lcom/apple/android/music/model/PageModuleResponseLinkerKt;->linkContentItems(Lcom/apple/android/music/model/PageModuleResponse;)Lcom/apple/android/music/model/PageModuleResponse;

    .line 69
    .line 70
    .line 71
    :cond_4
    invoke-virtual {v2}, LMh/a$a;->e()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_5

    .line 76
    .line 77
    invoke-virtual {v2, p0}, LMh/a$a;->a(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :goto_2
    invoke-virtual {v2}, LMh/a$a;->e()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_5

    .line 86
    .line 87
    invoke-virtual {v2, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 88
    .line 89
    .line 90
    :catch_1
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method
