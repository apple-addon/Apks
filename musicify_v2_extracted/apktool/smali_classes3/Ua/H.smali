.class public final synthetic LUa/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:I

.field public final synthetic c:Lz0/q0;

.field public final synthetic d:Lz0/q0;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/E;ILz0/q0;Lz0/q0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/H;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput p2, p0, LUa/H;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LUa/H;->c:Lz0/q0;

    .line 9
    .line 10
    iput-object p4, p0, LUa/H;->d:Lz0/q0;

    .line 11
    .line 12
    iput-object p5, p0, LUa/H;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, LUa/H;->a:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    iget-wide v2, p1, Lkotlin/jvm/internal/E;->a:J

    .line 10
    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    cmp-long v4, v2, v4

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    iget v4, p0, LUa/H;->b:I

    .line 20
    .line 21
    int-to-long v4, v4

    .line 22
    div-long/2addr v2, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sub-long v2, v0, v2

    .line 25
    .line 26
    :goto_0
    iput-wide v0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 27
    .line 28
    iget-object p1, p0, LUa/H;->e:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 37
    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 39
    .line 40
    if-eq v0, v1, :cond_2

    .line 41
    .line 42
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 49
    .line 50
    if-eq v0, v1, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 57
    .line 58
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 59
    .line 60
    if-ne p1, v0, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/high16 p1, -0x40800000    # -1.0f

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    :goto_1
    move p1, v4

    .line 67
    :goto_2
    long-to-float v0, v2

    .line 68
    iget-object v1, p0, LUa/H;->c:Lz0/q0;

    .line 69
    .line 70
    invoke-interface {v1}, Lz0/q0;->a()F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const v2, 0x124f8

    .line 75
    .line 76
    .line 77
    int-to-float v2, v2

    .line 78
    const/high16 v3, 0x40000000    # 2.0f

    .line 79
    .line 80
    div-float v2, v3, v2

    .line 81
    .line 82
    mul-float/2addr v2, v0

    .line 83
    mul-float/2addr v2, v1

    .line 84
    div-float/2addr v2, v3

    .line 85
    iget-object p0, p0, LUa/H;->d:Lz0/q0;

    .line 86
    .line 87
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    mul-float/2addr v2, p1

    .line 92
    add-float/2addr v2, v0

    .line 93
    invoke-interface {p0, v2}, Lz0/q0;->o(F)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    cmpl-float p1, p1, v4

    .line 101
    .line 102
    if-lez p1, :cond_3

    .line 103
    .line 104
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    sub-float/2addr p1, v4

    .line 109
    invoke-interface {p0, p1}, Lz0/q0;->o(F)V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_3
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    const/4 v0, 0x0

    .line 118
    cmpg-float p1, p1, v0

    .line 119
    .line 120
    if-gez p1, :cond_4

    .line 121
    .line 122
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    add-float/2addr p1, v4

    .line 127
    invoke-interface {p0, p1}, Lz0/q0;->o(F)V

    .line 128
    .line 129
    .line 130
    :cond_4
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object p0
.end method
