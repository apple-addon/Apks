.class public final LSb/U2;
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
    c = "com.apple.android.music.ui.component.SharedArtworkKt$rememberSharedArtwork$1$1"
    f = "SharedArtwork.kt"
    l = {
        0x6f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:F

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic j:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LSb/R2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;IILz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "F",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Lz0/t0<",
            "LSb/R2;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/U2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LSb/U2;->b:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, LSb/U2;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, LSb/U2;->d:F

    .line 6
    .line 7
    iput-object p4, p0, LSb/U2;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LSb/U2;->f:Ljava/lang/String;

    .line 10
    .line 11
    iput p6, p0, LSb/U2;->g:I

    .line 12
    .line 13
    iput p7, p0, LSb/U2;->h:I

    .line 14
    .line 15
    iput-object p8, p0, LSb/U2;->j:Lz0/t0;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, LSb/U2;

    .line 2
    .line 3
    iget v7, p0, LSb/U2;->h:I

    .line 4
    .line 5
    iget-object v8, p0, LSb/U2;->j:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, LSb/U2;->b:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v2, p0, LSb/U2;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget v3, p0, LSb/U2;->d:F

    .line 12
    .line 13
    iget-object v4, p0, LSb/U2;->e:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, LSb/U2;->f:Ljava/lang/String;

    .line 16
    .line 17
    iget v6, p0, LSb/U2;->g:I

    .line 18
    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, LSb/U2;-><init>(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;IILz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, LSb/U2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LSb/U2;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LSb/U2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LSb/U2;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v7, p0, LSb/U2;->f:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    iget-object v3, p0, LSb/U2;->b:Landroid/content/Context;

    .line 29
    .line 30
    iget-object v4, p0, LSb/U2;->c:Ljava/lang/String;

    .line 31
    .line 32
    iget v5, p0, LSb/U2;->d:F

    .line 33
    .line 34
    iget-object v6, p0, LSb/U2;->e:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static/range {v3 .. v8}, LSb/F0;->b(Landroid/content/Context;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;LU0/f;)Li6/g$a;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget v1, p0, LSb/U2;->g:I

    .line 41
    .line 42
    iget v3, p0, LSb/U2;->h:I

    .line 43
    .line 44
    invoke-virtual {p1, v1, v3}, Li6/g$a;->e(II)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Li6/g$a;->a()Li6/g;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput v2, p0, LSb/U2;->a:I

    .line 56
    .line 57
    invoke-interface {v1, p1, p0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    :goto_0
    instance-of v0, p1, Li6/o;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    check-cast p1, Li6/o;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    move-object p1, v1

    .line 73
    :goto_1
    const/4 v0, 0x0

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    iget-object v3, p1, Li6/o;->a:Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    if-eqz v3, :cond_4

    .line 79
    .line 80
    const/4 v4, 0x7

    .line 81
    invoke-static {v3, v0, v0, v4}, Lo2/b;->b(Landroid/graphics/drawable/Drawable;III)Landroid/graphics/Bitmap;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    if-eqz v3, :cond_4

    .line 86
    .line 87
    new-instance v1, LV0/g;

    .line 88
    .line 89
    invoke-direct {v1, v3}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    if-eqz p1, :cond_6

    .line 93
    .line 94
    if-eqz v1, :cond_6

    .line 95
    .line 96
    new-instance v3, LSb/R2$b;

    .line 97
    .line 98
    sget-object v4, LZ5/f;->MEMORY_CACHE:LZ5/f;

    .line 99
    .line 100
    iget-object p1, p1, Li6/o;->c:LZ5/f;

    .line 101
    .line 102
    if-ne p1, v4, :cond_5

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    move v2, v0

    .line 106
    :goto_2
    invoke-direct {v3, v1, v2}, LSb/R2$b;-><init>(LV0/g;Z)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    sget-object v3, LSb/R2$c;->a:LSb/R2$c;

    .line 111
    .line 112
    :goto_3
    iget-object p0, p0, LSb/U2;->j:Lz0/t0;

    .line 113
    .line 114
    invoke-interface {p0, v3}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
