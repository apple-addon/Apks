.class public final Lpc/I$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lpc/I;->b(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;Lz0/n;II)V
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
    c = "com.apple.android.music.widget.composables.ImageViewKt$ImageView$2$1"
    f = "ImageView.kt"
    l = {
        0x8d,
        0x95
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
            "Lpc/I$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lpc/I$a;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lpc/I$a;->d:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lpc/I$a;->e:F

    .line 6
    .line 7
    iput p4, p0, Lpc/I$a;->f:F

    .line 8
    .line 9
    iput p5, p0, Lpc/I$a;->g:I

    .line 10
    .line 11
    iput-object p6, p0, Lpc/I$a;->h:Lz0/t0;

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
    new-instance v0, Lpc/I$a;

    .line 2
    .line 3
    iget v5, p0, Lpc/I$a;->g:I

    .line 4
    .line 5
    iget-object v6, p0, Lpc/I$a;->h:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, Lpc/I$a;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lpc/I$a;->d:Landroid/content/Context;

    .line 10
    .line 11
    iget v3, p0, Lpc/I$a;->e:F

    .line 12
    .line 13
    iget v4, p0, Lpc/I$a;->f:F

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lpc/I$a;-><init>(Ljava/lang/String;Landroid/content/Context;FFILz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lpc/I$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lpc/I$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lpc/I$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lpc/I$a;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, Lpc/I$a;->h:Lz0/t0;

    .line 8
    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-object v4, p0, Lpc/I$a;->a:Lz0/t0;

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lpc/I$a;->a:Lz0/t0;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object v10, p0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-interface {v4, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lpc/I$a;->c:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_4

    .line 52
    .line 53
    :cond_3
    move-object v10, p0

    .line 54
    goto :goto_1

    .line 55
    :cond_4
    sget-object v5, Lmc/O;->a:Lmc/O;

    .line 56
    .line 57
    iput-object v4, p0, Lpc/I$a;->a:Lz0/t0;

    .line 58
    .line 59
    iput v3, p0, Lpc/I$a;->b:I

    .line 60
    .line 61
    iget v9, p0, Lpc/I$a;->f:F

    .line 62
    .line 63
    const/16 v11, 0x10

    .line 64
    .line 65
    iget-object v6, p0, Lpc/I$a;->d:Landroid/content/Context;

    .line 66
    .line 67
    iget v7, p0, Lpc/I$a;->e:F

    .line 68
    .line 69
    iget-object v8, p0, Lpc/I$a;->c:Ljava/lang/String;

    .line 70
    .line 71
    move-object v10, p0

    .line 72
    invoke-static/range {v5 .. v11}, Lmc/O;->n(Lmc/O;Landroid/content/Context;FLjava/lang/String;FLgi/i;I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v0, :cond_5

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_5
    move-object v1, v4

    .line 80
    :goto_0
    check-cast p1, Landroid/graphics/Bitmap;

    .line 81
    .line 82
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :goto_1
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Landroid/graphics/Bitmap;

    .line 90
    .line 91
    if-nez p0, :cond_7

    .line 92
    .line 93
    sget-object v5, Lmc/O;->a:Lmc/O;

    .line 94
    .line 95
    iput-object v4, v10, Lpc/I$a;->a:Lz0/t0;

    .line 96
    .line 97
    iput v2, v10, Lpc/I$a;->b:I

    .line 98
    .line 99
    iget v8, v10, Lpc/I$a;->g:I

    .line 100
    .line 101
    iget v9, v10, Lpc/I$a;->f:F

    .line 102
    .line 103
    iget-object v6, v10, Lpc/I$a;->d:Landroid/content/Context;

    .line 104
    .line 105
    iget v7, v10, Lpc/I$a;->e:F

    .line 106
    .line 107
    move-object v11, v10

    .line 108
    const/4 v10, 0x0

    .line 109
    invoke-virtual/range {v5 .. v11}, Lmc/O;->o(Landroid/content/Context;FIFZLgi/c;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v0, :cond_6

    .line 114
    .line 115
    :goto_2
    return-object v0

    .line 116
    :cond_6
    :goto_3
    check-cast p1, Landroid/graphics/Bitmap;

    .line 117
    .line 118
    invoke-interface {v4, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method
