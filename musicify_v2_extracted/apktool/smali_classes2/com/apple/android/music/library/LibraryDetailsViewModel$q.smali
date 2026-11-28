.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemState(Z)V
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
    c = "com.apple.android.music.library.LibraryDetailsViewModel$updateCurrentPlayingItemState$1"
    f = "LibraryDetailsViewModel.kt"
    l = {
        0x495
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel$q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->c:Z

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
    new-instance p1, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->c:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;ZLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->b:Lcom/apple/android/music/library/LibraryDetailsViewModel;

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
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$isUpdateCurrentPlayingItemInProgress(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iput v3, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->a:I

    .line 34
    .line 35
    invoke-static {v2, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$awaitUpdateCurrentPlayingItemFinish(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget-wide v0, p1, Lf9/b;->H:J

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    :goto_1
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/4 v3, 0x0

    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    iget-object p1, p1, Lf9/b;->L:Ljava/lang/String;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    move-object p1, v3

    .line 64
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    invoke-virtual {v4, v0, v1, p1}, Lf9/b;->p(JLjava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    new-instance v3, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 77
    .line 78
    .line 79
    :cond_5
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getDataSource$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Lf9/b;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-boolean p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$q;->c:Z

    .line 87
    .line 88
    if-eqz p1, :cond_6

    .line 89
    .line 90
    iput-boolean p0, p1, Lf9/b;->M:Z

    .line 91
    .line 92
    :cond_6
    if-eqz v3, :cond_7

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-virtual {v2, p1, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateAdapterAtPos(IZ)V

    .line 99
    .line 100
    .line 101
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0
.end method
