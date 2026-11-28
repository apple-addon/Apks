.class public final Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "T",
        "LVe/k;",
        "await",
        "(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final await(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LVe/k<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$1;

    .line 15
    .line 16
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$1;-><init>(LNj/j;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0;

    .line 20
    .line 21
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0;-><init>(Loi/l;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, LVe/k;->f(LVe/g;)LVe/F;

    .line 25
    .line 26
    .line 27
    new-instance p1, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$2;

    .line 28
    .line 29
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$2;-><init>(LNj/j;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, LVe/k;->d(LVe/f;)LVe/F;

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$3;

    .line 36
    .line 37
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt$await$2$3;-><init>(LNj/j;)V

    .line 38
    .line 39
    .line 40
    check-cast p0, LVe/F;

    .line 41
    .line 42
    sget-object v1, LVe/m;->a:LVe/E;

    .line 43
    .line 44
    invoke-virtual {p0, v1, p1}, LVe/F;->a(Ljava/util/concurrent/Executor;LVe/d;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 52
    .line 53
    return-object p0
.end method
