.class public final LUa/F$b;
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
    c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$2$1"
    f = "MetalShaderFallbackBackground.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lz0/q0;

.field public final synthetic b:Lz0/q0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/q0;Lz0/q0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUa/F$b;->a:Lz0/q0;

    .line 2
    .line 3
    iput-object p2, p0, LUa/F$b;->b:Lz0/q0;

    .line 4
    .line 5
    iput-object p3, p0, LUa/F$b;->c:Lz0/t0;

    .line 6
    .line 7
    iput-object p4, p0, LUa/F$b;->d:Lz0/t0;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    new-instance v0, LUa/F$b;

    .line 2
    .line 3
    iget-object v3, p0, LUa/F$b;->c:Lz0/t0;

    .line 4
    .line 5
    iget-object v4, p0, LUa/F$b;->d:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, LUa/F$b;->a:Lz0/q0;

    .line 8
    .line 9
    iget-object v2, p0, LUa/F$b;->b:Lz0/q0;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LUa/F$b;-><init>(Lz0/q0;Lz0/q0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, LUa/F$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/F$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/F$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LUa/F$b;->c:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 15
    .line 16
    const v2, 0x3fcccccd    # 1.6f

    .line 17
    .line 18
    .line 19
    const v3, 0x40166666    # 2.35f

    .line 20
    .line 21
    .line 22
    iget-object v4, p0, LUa/F$b;->b:Lz0/q0;

    .line 23
    .line 24
    iget-object v5, p0, LUa/F$b;->a:Lz0/q0;

    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, LUa/F$b;->d:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/Number;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    int-to-float p0, p0

    .line 41
    const p1, 0x4094cccd    # 4.65f

    .line 42
    .line 43
    .line 44
    mul-float/2addr p1, p0

    .line 45
    add-float/2addr p1, v3

    .line 46
    invoke-interface {v5, p1}, Lz0/q0;->o(F)V

    .line 47
    .line 48
    .line 49
    const p1, 0x3ecccccc    # 0.39999998f

    .line 50
    .line 51
    .line 52
    mul-float/2addr p0, p1

    .line 53
    add-float/2addr p0, v2

    .line 54
    invoke-interface {v4, p0}, Lz0/q0;->o(F)V

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_0
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 63
    .line 64
    sget-object v0, LUa/F$g;->b:[I

    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    aget p0, v0, p0

    .line 71
    .line 72
    const/high16 v1, 0x40000000    # 2.0f

    .line 73
    .line 74
    const/4 v6, 0x3

    .line 75
    const/4 v7, 0x2

    .line 76
    const/4 v8, 0x1

    .line 77
    if-eq p0, v8, :cond_2

    .line 78
    .line 79
    if-eq p0, v7, :cond_1

    .line 80
    .line 81
    if-eq p0, v6, :cond_3

    .line 82
    .line 83
    const/high16 v3, 0x40a00000    # 5.0f

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    move v3, v1

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const v3, 0x3fa66666    # 1.3f

    .line 89
    .line 90
    .line 91
    :cond_3
    :goto_0
    invoke-interface {v5, v3}, Lz0/q0;->o(F)V

    .line 92
    .line 93
    .line 94
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    aget p0, v0, p0

    .line 105
    .line 106
    if-eq p0, v8, :cond_5

    .line 107
    .line 108
    if-eq p0, v7, :cond_4

    .line 109
    .line 110
    if-eq p0, v6, :cond_6

    .line 111
    .line 112
    const v2, 0x3fd9999a    # 1.7f

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_4
    const v2, 0x3fb33333    # 1.4f

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    move v2, v1

    .line 121
    :cond_6
    :goto_1
    invoke-interface {v4, v2}, Lz0/q0;->o(F)V

    .line 122
    .line 123
    .line 124
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
