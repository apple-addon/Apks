.class public final LUa/F$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/F;->a(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LUa/F$e$a;
    }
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
    c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$5$1"
    f = "MetalShaderFallbackBackground.kt"
    l = {
        0xa4,
        0xc0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/E;

.field public b:I

.field public c:I

.field public final synthetic d:Z

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/q0;

.field public final synthetic g:Lz0/q0;

.field public final synthetic h:Lz0/t0;


# direct methods
.method public constructor <init>(ZLz0/t0;Lz0/q0;Lz0/q0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LUa/F$e;->d:Z

    .line 2
    .line 3
    iput-object p2, p0, LUa/F$e;->e:Lz0/t0;

    .line 4
    .line 5
    iput-object p3, p0, LUa/F$e;->f:Lz0/q0;

    .line 6
    .line 7
    iput-object p4, p0, LUa/F$e;->g:Lz0/q0;

    .line 8
    .line 9
    iput-object p5, p0, LUa/F$e;->h:Lz0/t0;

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
    new-instance v0, LUa/F$e;

    .line 2
    .line 3
    iget-object v5, p0, LUa/F$e;->h:Lz0/t0;

    .line 4
    .line 5
    iget-object v2, p0, LUa/F$e;->e:Lz0/t0;

    .line 6
    .line 7
    iget-object v3, p0, LUa/F$e;->f:Lz0/q0;

    .line 8
    .line 9
    iget-boolean v1, p0, LUa/F$e;->d:Z

    .line 10
    .line 11
    iget-object v4, p0, LUa/F$e;->g:Lz0/q0;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LUa/F$e;-><init>(ZLz0/t0;Lz0/q0;Lz0/q0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LUa/F$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/F$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/F$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LUa/F$e;->c:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    if-eq v1, v3, :cond_2

    .line 10
    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, LUa/F$e;->a:Lkotlin/jvm/internal/E;

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    move-object v5, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_2
    iget v1, p0, LUa/F$e;->b:I

    .line 29
    .line 30
    iget-object v4, p0, LUa/F$e;->a:Lkotlin/jvm/internal/E;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p0, LUa/F$e;->d:Z

    .line 40
    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_4
    new-instance p1, Lkotlin/jvm/internal/E;

    .line 47
    .line 48
    invoke-direct {p1}, Lkotlin/jvm/internal/E;-><init>()V

    .line 49
    .line 50
    .line 51
    move-object v5, p1

    .line 52
    :goto_0
    iget-object p1, p0, LUa/F$e;->e:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, LUa/e;

    .line 59
    .line 60
    sget-object v4, LUa/F$e$a;->a:[I

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    aget v1, v4, v1

    .line 67
    .line 68
    if-eq v1, v3, :cond_7

    .line 69
    .line 70
    const/16 v4, 0x18

    .line 71
    .line 72
    if-eq v1, v2, :cond_5

    .line 73
    .line 74
    const/4 v6, 0x3

    .line 75
    if-ne v1, v6, :cond_6

    .line 76
    .line 77
    :cond_5
    :goto_1
    move v6, v4

    .line 78
    goto :goto_2

    .line 79
    :cond_6
    new-instance p0, Lai/n;

    .line 80
    .line 81
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_7
    const/16 v4, 0x3c

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :goto_2
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, LUa/e;

    .line 93
    .line 94
    sget-object v1, LUa/e;->STATIC:LUa/e;

    .line 95
    .line 96
    if-eq p1, v1, :cond_9

    .line 97
    .line 98
    new-instance v4, LUa/H;

    .line 99
    .line 100
    iget-object v9, p0, LUa/F$e;->h:Lz0/t0;

    .line 101
    .line 102
    iget-object v7, p0, LUa/F$e;->f:Lz0/q0;

    .line 103
    .line 104
    iget-object v8, p0, LUa/F$e;->g:Lz0/q0;

    .line 105
    .line 106
    invoke-direct/range {v4 .. v9}, LUa/H;-><init>(Lkotlin/jvm/internal/E;ILz0/q0;Lz0/q0;Lz0/t0;)V

    .line 107
    .line 108
    .line 109
    iput-object v5, p0, LUa/F$e;->a:Lkotlin/jvm/internal/E;

    .line 110
    .line 111
    iput v6, p0, LUa/F$e;->b:I

    .line 112
    .line 113
    iput v3, p0, LUa/F$e;->c:I

    .line 114
    .line 115
    invoke-static {v4, p0}, Lz0/m0;->b(Loi/l;Lgi/i;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_8

    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_8
    move-object v4, v5

    .line 123
    move v1, v6

    .line 124
    :goto_3
    move v6, v1

    .line 125
    move-object v1, v4

    .line 126
    goto :goto_4

    .line 127
    :cond_9
    move-object v1, v5

    .line 128
    :goto_4
    const-wide/16 v4, 0x3e8

    .line 129
    .line 130
    int-to-long v6, v6

    .line 131
    div-long/2addr v4, v6

    .line 132
    iput-object v1, p0, LUa/F$e;->a:Lkotlin/jvm/internal/E;

    .line 133
    .line 134
    iput v2, p0, LUa/F$e;->c:I

    .line 135
    .line 136
    invoke-static {v4, v5, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-ne p1, v0, :cond_0

    .line 141
    .line 142
    :goto_5
    return-object v0
.end method
