.class public final Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcernMediaApi(Ll8/c;)V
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
    c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMediaApi$1"
    f = "ReportConcernViewModel.kt"
    l = {
        0x128
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

.field public final synthetic c:Lgk/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Lgk/y;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/connect/activity/ReportConcernViewModel;",
            "Lgk/y;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->c:Lgk/y;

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
    new-instance p1, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->c:Lgk/y;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;-><init>(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;Lgk/y;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->b:Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->access$getMediaApi(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;)Lw9/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->c:Lgk/y;

    .line 32
    .line 33
    invoke-virtual {v1}, Lgk/y;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput v3, p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel$g;->a:I

    .line 38
    .line 39
    invoke-interface {p1, v1, p0}, Lw9/a;->N(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 47
    .line 48
    invoke-static {v2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->access$get_responseLiveData$p(Lcom/apple/android/music/connect/activity/ReportConcernViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    const/16 v2, 0xca

    .line 68
    .line 69
    if-ne v1, v2, :cond_4

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    :goto_1
    if-eqz p1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    const/16 v2, 0xc8

    .line 86
    .line 87
    if-ne v1, v2, :cond_6

    .line 88
    .line 89
    :goto_2
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_6
    :goto_3
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 93
    .line 94
    :goto_4
    const/4 v2, 0x0

    .line 95
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0
.end method
