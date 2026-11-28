.class public final Lcom/apple/android/music/ui/modal/h;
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
    c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$3$1"
    f = "AnthemBottomSheet.kt"
    l = {
        0xc4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:J

.field public b:I

.field public final synthetic c:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;


# direct methods
.method public constructor <init>(LM0/q;Loi/l;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/h;->c:LM0/q;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/h;->d:Loi/l;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/h;->e:Lz0/t0;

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
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/ui/modal/h;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/h;->e:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/h;->c:LM0/q;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/h;->d:Loi/l;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/ui/modal/h;-><init>(LM0/q;Loi/l;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/ui/modal/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/ui/modal/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ui/modal/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/ui/modal/h;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-wide v3, p0, Lcom/apple/android/music/ui/modal/h;->a:J

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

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
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/h;->e:Lz0/t0;

    .line 28
    .line 29
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 34
    .line 35
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 36
    .line 37
    if-ne p1, v1, :cond_3

    .line 38
    .line 39
    const-wide/16 v3, 0x1f4

    .line 40
    .line 41
    iput-wide v3, p0, Lcom/apple/android/music/ui/modal/h;->a:J

    .line 42
    .line 43
    iput v2, p0, Lcom/apple/android/music/ui/modal/h;->b:I

    .line 44
    .line 45
    invoke-static {v3, v4, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 53
    .line 54
    .line 55
    move-result-wide v5

    .line 56
    const/16 p1, 0x7d0

    .line 57
    .line 58
    int-to-long v7, p1

    .line 59
    sub-long/2addr v5, v7

    .line 60
    new-instance p1, Lcom/apple/android/music/ui/modal/g;

    .line 61
    .line 62
    invoke-direct {p1, v5, v6}, Lcom/apple/android/music/ui/modal/g;-><init>(J)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/h;->c:LM0/q;

    .line 66
    .line 67
    const-string v5, "<this>"

    .line 68
    .line 69
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-static {v1, p1, v5}, Lbi/s;->I(Ljava/util/List;Loi/l;Z)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, LM0/q;->size()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    int-to-long v5, p1

    .line 81
    div-long/2addr v7, v3

    .line 82
    div-long/2addr v5, v7

    .line 83
    long-to-int p1, v5

    .line 84
    new-instance v1, Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-direct {v1, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/h;->d:Loi/l;

    .line 90
    .line 91
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
