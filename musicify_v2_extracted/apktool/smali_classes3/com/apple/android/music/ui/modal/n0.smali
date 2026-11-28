.class public final Lcom/apple/android/music/ui/modal/n0;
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
    c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$4$1"
    f = "CustomBottomSheet.kt"
    l = {
        0x122,
        0x123
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/t0;


# direct methods
.method public constructor <init>(ZZLz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/ui/modal/n0;->b:Z

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/ui/modal/n0;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/n0;->d:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/n0;->e:Lz0/t0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/n0;->f:Lz0/t0;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    new-instance v0, Lcom/apple/android/music/ui/modal/n0;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/n0;->e:Lz0/t0;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/ui/modal/n0;->f:Lz0/t0;

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/apple/android/music/ui/modal/n0;->c:Z

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/n0;->d:Lz0/t0;

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/apple/android/music/ui/modal/n0;->b:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/ui/modal/n0;-><init>(ZZLz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/ui/modal/n0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/ui/modal/n0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ui/modal/n0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/ui/modal/n0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/n0;->d:Lz0/t0;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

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
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-boolean p1, p0, Lcom/apple/android/music/ui/modal/n0;->b:Z

    .line 35
    .line 36
    if-eqz p1, :cond_5

    .line 37
    .line 38
    sget p1, Lcom/apple/android/music/ui/modal/p0;->a:F

    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/n0;->e:Lz0/t0;

    .line 41
    .line 42
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_5

    .line 53
    .line 54
    iget-boolean p1, p0, Lcom/apple/android/music/ui/modal/n0;->c:Z

    .line 55
    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_5

    .line 69
    .line 70
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 75
    .line 76
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {p1, v1}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    iput v4, p0, Lcom/apple/android/music/ui/modal/n0;->a:I

    .line 87
    .line 88
    const-wide/16 v4, 0x1f4

    .line 89
    .line 90
    invoke-static {v4, v5, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v0, :cond_3

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    :goto_0
    sget p1, Lcom/apple/android/music/ui/modal/p0;->a:F

    .line 98
    .line 99
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/n0;->f:Lz0/t0;

    .line 100
    .line 101
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Lxh/Q;

    .line 106
    .line 107
    sget-object v1, Lcom/apple/android/music/ui/modal/u0;->HALF_EXPANDED:Lcom/apple/android/music/ui/modal/u0;

    .line 108
    .line 109
    iput v3, p0, Lcom/apple/android/music/ui/modal/n0;->a:I

    .line 110
    .line 111
    invoke-static {p1, v1, p0}, Lxh/Q;->a(Lxh/Q;Lcom/apple/android/music/ui/modal/u0;Lgi/i;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v0, :cond_4

    .line 116
    .line 117
    :goto_1
    return-object v0

    .line 118
    :cond_4
    :goto_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
