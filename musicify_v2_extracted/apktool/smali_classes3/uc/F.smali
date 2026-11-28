.class public final Luc/F;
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
    c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetLayoutKt$loadHeaderArtwork$1$1"
    f = "RecentlyPlayedWidgetLayout.kt"
    l = {
        0x74,
        0x7f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lz0/t0;

.field public b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:F

.field public final synthetic f:F

.field public final synthetic g:I

.field public final synthetic h:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;FFILz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "FFI",
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Luc/F;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Luc/F;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Luc/F;->d:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Luc/F;->e:F

    .line 6
    .line 7
    iput p4, p0, Luc/F;->f:F

    .line 8
    .line 9
    iput p5, p0, Luc/F;->g:I

    .line 10
    .line 11
    iput-object p6, p0, Luc/F;->h:Lz0/t0;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Luc/F;

    .line 2
    .line 3
    iget v5, p0, Luc/F;->g:I

    .line 4
    .line 5
    iget-object v6, p0, Luc/F;->h:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Luc/F;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Luc/F;->d:Landroid/content/Context;

    .line 10
    .line 11
    iget v3, p0, Luc/F;->e:F

    .line 12
    .line 13
    iget v4, p0, Luc/F;->f:F

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Luc/F;-><init>(Ljava/lang/String;Landroid/content/Context;FFILz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Luc/F;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Luc/F;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Luc/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Luc/F;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Luc/F;->a:Lz0/t0;

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_4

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
    move-object v9, p0

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Luc/F;->c:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_4

    .line 44
    .line 45
    :cond_3
    move-object v9, p0

    .line 46
    goto :goto_1

    .line 47
    :cond_4
    sget-object v4, Lmc/O;->a:Lmc/O;

    .line 48
    .line 49
    iput v3, p0, Luc/F;->b:I

    .line 50
    .line 51
    iget v8, p0, Luc/F;->f:F

    .line 52
    .line 53
    const/4 v9, 0x1

    .line 54
    iget-object v5, p0, Luc/F;->d:Landroid/content/Context;

    .line 55
    .line 56
    iget v6, p0, Luc/F;->e:F

    .line 57
    .line 58
    iget-object v7, p0, Luc/F;->c:Ljava/lang/String;

    .line 59
    .line 60
    move-object v10, p0

    .line 61
    invoke-virtual/range {v4 .. v10}, Lmc/O;->m(Landroid/content/Context;FLjava/lang/String;FZLgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    move-object v9, v10

    .line 66
    if-ne p1, v0, :cond_5

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    :goto_0
    check-cast p1, Landroid/graphics/Bitmap;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :goto_1
    const/4 p1, 0x0

    .line 73
    :goto_2
    iget-object p0, v9, Luc/F;->h:Lz0/t0;

    .line 74
    .line 75
    if-nez p1, :cond_7

    .line 76
    .line 77
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 78
    .line 79
    iput-object p0, v9, Luc/F;->a:Lz0/t0;

    .line 80
    .line 81
    iput v2, v9, Luc/F;->b:I

    .line 82
    .line 83
    iget v7, v9, Luc/F;->f:F

    .line 84
    .line 85
    const/4 v8, 0x1

    .line 86
    iget-object v4, v9, Luc/F;->d:Landroid/content/Context;

    .line 87
    .line 88
    iget v5, v9, Luc/F;->e:F

    .line 89
    .line 90
    iget v6, v9, Luc/F;->g:I

    .line 91
    .line 92
    invoke-virtual/range {v3 .. v9}, Lmc/O;->o(Landroid/content/Context;FIFZLgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_6

    .line 97
    .line 98
    :goto_3
    return-object v0

    .line 99
    :cond_6
    :goto_4
    check-cast p1, Landroid/graphics/Bitmap;

    .line 100
    .line 101
    :cond_7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
