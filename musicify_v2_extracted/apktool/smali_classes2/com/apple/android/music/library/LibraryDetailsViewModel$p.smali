.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItem(JLjava/lang/String;)V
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
    c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItem$1"
    f = "LibraryDetailsViewModel.kt"
    l = {
        0x476
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public final synthetic c:J

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;JLjava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
            "J",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel$p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->c:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->d:Ljava/lang/String;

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
    new-instance v0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->c:J

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;JLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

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
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$isUpdateCurrentPlayingItemStateInProgress(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iput v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->a:I

    .line 34
    .line 35
    invoke-static {v2, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$awaitUpdateCurrentPlayingItemStateFinish(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackPersistentId()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    const-wide/16 v4, 0x0

    .line 47
    .line 48
    cmp-long p1, v0, v4

    .line 49
    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackPersistentId()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {p1, v0, v1, v4}, Lf9/b;->p(JLjava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    new-instance v0, Ljava/lang/Integer;

    .line 84
    .line 85
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    const/4 v0, 0x0

    .line 90
    :goto_1
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    const/4 v0, 0x0

    .line 97
    invoke-virtual {v2, p1, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateAdapterAtPos(IZ)V

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    iget-wide v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->c:J

    .line 107
    .line 108
    iput-wide v0, p1, Lf9/b;->H:J

    .line 109
    .line 110
    :cond_6
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$p;->d:Ljava/lang/String;

    .line 117
    .line 118
    iput-object p0, p1, Lf9/b;->L:Ljava/lang/String;

    .line 119
    .line 120
    :cond_7
    invoke-virtual {v2, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemState(Z)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
