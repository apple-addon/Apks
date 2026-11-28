.class final Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->enqueueWork(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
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
    c = "com.apple.android.music.playback.reporting.ReportingServiceApi26$enqueueWork$1"
    f = "ReportingServiceApi26.kt"
    l = {}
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
.field final synthetic $event:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->$event:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->$event:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object p1, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->INSTANCE:Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$ensureHelper(Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;)Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->$event:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->recordEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;->$event:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->shouldSendEventsNow(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$getPendingSendJob$p()LNj/r0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-interface {p0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-static {v1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$setPendingSendJob$p(LNj/r0;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$sendNow(Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$getPendingSendJob$p()LNj/r0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-interface {p0}, LNj/r0;->isActive()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    const/4 p1, 0x1

    .line 57
    if-ne p0, p1, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$getScope$p()LNj/G;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance p1, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1$1;

    .line 65
    .line 66
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1$1;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityHelper;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    const/4 v0, 0x3

    .line 70
    invoke-static {p0, v1, v1, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$setPendingSendJob$p(LNj/r0;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catch_0
    invoke-static {}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->access$getTAG$p()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    :catch_1
    move-exception p0

    .line 85
    throw p0

    .line 86
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 89
    .line 90
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p0
.end method
