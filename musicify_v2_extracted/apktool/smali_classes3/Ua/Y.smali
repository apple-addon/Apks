.class public final LUa/Y;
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
    c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1"
    f = "PlaylistEditBackground.kt"
    l = {
        0x2f0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:I

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Loi/a;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Loi/a<",
            "Ljava/lang/String;",
            ">;I",
            "Loi/a<",
            "LV0/y;",
            ">;",
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUa/Y;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LUa/Y;->b:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, LUa/Y;->c:Loi/a;

    .line 4
    .line 5
    iput p3, p0, LUa/Y;->d:I

    .line 6
    .line 7
    iput-object p4, p0, LUa/Y;->e:Loi/a;

    .line 8
    .line 9
    iput-object p5, p0, LUa/Y;->f:Lz0/t0;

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
    new-instance v0, LUa/Y;

    .line 2
    .line 3
    iget-object v4, p0, LUa/Y;->e:Loi/a;

    .line 4
    .line 5
    iget-object v5, p0, LUa/Y;->f:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, LUa/Y;->b:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v2, p0, LUa/Y;->c:Loi/a;

    .line 10
    .line 11
    iget v3, p0, LUa/Y;->d:I

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LUa/Y;-><init>(Landroid/content/Context;Loi/a;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LUa/Y;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/Y;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/Y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LUa/Y;->a:I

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
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Li6/g$a;

    .line 27
    .line 28
    iget-object v1, p0, LUa/Y;->b:Landroid/content/Context;

    .line 29
    .line 30
    invoke-direct {p1, v1}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LUa/Y;->c:Loi/a;

    .line 34
    .line 35
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3}, Li7/a;->k(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Ljava/lang/String;

    .line 52
    .line 53
    iget v4, p0, LUa/Y;->d:I

    .line 54
    .line 55
    invoke-static {v4, v4, v3}, Li7/h;->a(IILjava/lang/String;)Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    :goto_0
    iput-object v3, p1, Li6/g$a;->c:Ljava/lang/Object;

    .line 65
    .line 66
    const/16 v3, 0x64

    .line 67
    .line 68
    invoke-virtual {p1, v3, v3}, Li6/g$a;->e(II)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Ljava/lang/String;

    .line 76
    .line 77
    iput-object v1, p1, Li6/g$a;->e:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1, v2}, Li6/g$a;->b(Z)V

    .line 80
    .line 81
    .line 82
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 83
    .line 84
    iput-object v1, p1, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 85
    .line 86
    iget-object v1, p0, LUa/Y;->e:Loi/a;

    .line 87
    .line 88
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, LV0/y;

    .line 93
    .line 94
    iget-wide v3, v1, LV0/y;->a:J

    .line 95
    .line 96
    sget-object v1, LUa/X;->a:Lz0/T;

    .line 97
    .line 98
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 103
    .line 104
    invoke-direct {v3, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 105
    .line 106
    .line 107
    iput-object v3, p1, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    iput-object v1, p1, Li6/g$a;->q:Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-virtual {p1}, Li6/g$a;->a()Li6/g;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 121
    .line 122
    sget-object p1, LXj/b;->b:LXj/b;

    .line 123
    .line 124
    new-instance v3, LUa/Y$a;

    .line 125
    .line 126
    iget v5, p0, LUa/Y;->d:I

    .line 127
    .line 128
    iget-object v6, p0, LUa/Y;->e:Loi/a;

    .line 129
    .line 130
    iget-object v7, p0, LUa/Y;->f:Lz0/t0;

    .line 131
    .line 132
    const/4 v8, 0x0

    .line 133
    invoke-direct/range {v3 .. v8}, LUa/Y$a;-><init>(Li6/g;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 134
    .line 135
    .line 136
    iput v2, p0, LUa/Y;->a:I

    .line 137
    .line 138
    invoke-static {p1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    if-ne p0, v0, :cond_3

    .line 143
    .line 144
    return-object v0

    .line 145
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0
.end method
