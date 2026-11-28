.class public final LQ7/l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1"
    f = "UpsellBannerUtils.kt"
    l = {
        0x3e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LR7/a;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lcom/apple/android/music/model/notifications/BannerTargetLocation;


# direct methods
.method public constructor <init>(LR7/a;Loi/a;Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ7/l;->c:LR7/a;

    .line 2
    .line 3
    iput-object p2, p0, LQ7/l;->d:Loi/a;

    .line 4
    .line 5
    iput-object p3, p0, LQ7/l;->e:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, LQ7/l;

    .line 2
    .line 3
    iget-object v1, p0, LQ7/l;->d:Loi/a;

    .line 4
    .line 5
    iget-object v2, p0, LQ7/l;->e:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 6
    .line 7
    iget-object p0, p0, LQ7/l;->c:LR7/a;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LQ7/l;-><init>(LR7/a;Loi/a;Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LQ7/l;->b:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, LQ7/l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQ7/l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQ7/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQ7/l;->a:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v3, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LQ7/l;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LNj/G;

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LQ7/l;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, LNj/G;

    .line 33
    .line 34
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 35
    .line 36
    sget-object v1, LXj/b;->b:LXj/b;

    .line 37
    .line 38
    new-instance v4, LQ7/l$a;

    .line 39
    .line 40
    iget-object v5, p0, LQ7/l;->e:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 41
    .line 42
    invoke-direct {v4, v5, v2}, LQ7/l$a;-><init>(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LQ7/l;->b:Ljava/lang/Object;

    .line 46
    .line 47
    iput v3, p0, LQ7/l;->a:I

    .line 48
    .line 49
    invoke-static {v1, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-ne v1, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    move-object v0, p1

    .line 57
    move-object p1, v1

    .line 58
    :goto_0
    const-string v1, "withContext(...)"

    .line 59
    .line 60
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 64
    .line 65
    iget-object v1, p0, LQ7/l;->c:LR7/a;

    .line 66
    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v1}, LR7/a;->j()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :cond_3
    if-eqz v2, :cond_5

    .line 74
    .line 75
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    sget-object v1, LQ7/n;->a:LQ7/n$a;

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_6

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    :goto_1
    sget-object v1, LQ7/n;->a:LQ7/n$a;

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    sget-object v1, LQ7/n;->b:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 111
    .line 112
    if-eq p1, v1, :cond_6

    .line 113
    .line 114
    :goto_2
    iget-object p0, p0, LQ7/l;->d:Loi/a;

    .line 115
    .line 116
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_6
    new-instance p0, LQ7/n$b;

    .line 121
    .line 122
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string p1, "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner."

    .line 126
    .line 127
    invoke-static {v0, p1, p0}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method
