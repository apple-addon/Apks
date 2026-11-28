.class public final Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->onQualitySelected(Lcom/apple/android/music/playback/model/AudioQuality;)V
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
    c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$onQualitySelected$1"
    f = "AudioQualityOptionsViewModel.kt"
    l = {
        0x7a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

.field public final synthetic c:Lcom/apple/android/music/playback/model/AudioQuality;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;",
            "Lcom/apple/android/music/playback/model/AudioQuality;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->b:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->c:Lcom/apple/android/music/playback/model/AudioQuality;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->b:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->b:Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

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
    iput v4, p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$h;->a:I

    .line 30
    .line 31
    invoke-static {v3, v2, p0}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->access$confirmationsFor(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    invoke-static {v3, v2}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->access$applyQuality(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;Lcom/apple/android/music/playback/model/AudioQuality;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-static {v3}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;)LQj/j0;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    :cond_4
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v1, v0

    .line 59
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    const/16 v4, 0xf

    .line 63
    .line 64
    invoke-static {v1, v3, v2, p1, v4}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->a(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;Lcom/apple/android/music/playback/model/AudioQuality;Lcom/apple/android/music/playback/model/AudioQuality;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
