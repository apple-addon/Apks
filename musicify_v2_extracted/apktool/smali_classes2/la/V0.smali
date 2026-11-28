.class public final synthetic Lla/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/c;

.field public final synthetic b:Lz0/D1;

.field public final synthetic c:F

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LI/c;Lz0/D1;FZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/V0;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, Lla/V0;->b:Lz0/D1;

    .line 7
    .line 8
    iput p3, p0, Lla/V0;->c:F

    .line 9
    .line 10
    iput-boolean p4, p0, Lla/V0;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    const-string v0, "$this$graphicsLayer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lla/V0;->a:LI/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lla/V0;->b:Lz0/D1;

    .line 21
    .line 22
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 33
    .line 34
    .line 35
    cmpg-float v3, v1, v2

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-nez v3, :cond_0

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v3, v4

    .line 43
    :goto_0
    if-eqz v3, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v2, p0, Lla/V0;->c:F

    .line 47
    .line 48
    div-float v2, v1, v2

    .line 49
    .line 50
    :goto_1
    const/high16 v5, 0x3f000000    # 0.5f

    .line 51
    .line 52
    const/4 v6, 0x0

    .line 53
    invoke-static {v5, v6}, LV0/q;->a(FF)J

    .line 54
    .line 55
    .line 56
    move-result-wide v7

    .line 57
    invoke-interface {p1, v7, v8}, LV0/M;->y0(J)V

    .line 58
    .line 59
    .line 60
    const/high16 v5, 0x42c80000    # 100.0f

    .line 61
    .line 62
    invoke-static {v2, v5}, LNj/K;->b(FF)F

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-interface {p1, v7}, LV0/M;->r(F)V

    .line 67
    .line 68
    .line 69
    if-nez v3, :cond_2

    .line 70
    .line 71
    cmpl-float v8, v1, v6

    .line 72
    .line 73
    if-lez v8, :cond_2

    .line 74
    .line 75
    neg-float v1, v1

    .line 76
    const v8, 0x3ecccccd    # 0.4f

    .line 77
    .line 78
    .line 79
    mul-float/2addr v1, v8

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    move v1, v6

    .line 82
    :goto_2
    invoke-interface {p1, v1}, LV0/M;->F(F)V

    .line 83
    .line 84
    .line 85
    cmpl-float v0, v0, v6

    .line 86
    .line 87
    if-gtz v0, :cond_5

    .line 88
    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    cmpg-float v0, v2, v5

    .line 92
    .line 93
    const/high16 v1, 0x3f800000    # 1.0f

    .line 94
    .line 95
    if-gez v0, :cond_3

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_3
    const v0, 0x3983126f    # 2.5E-4f

    .line 99
    .line 100
    .line 101
    invoke-static {v2, v5, v0, v1}, LI6/P;->a(FFFF)F

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    const v0, 0x3f866666    # 1.05f

    .line 106
    .line 107
    .line 108
    cmpl-float v3, v1, v0

    .line 109
    .line 110
    if-lez v3, :cond_4

    .line 111
    .line 112
    move v1, v0

    .line 113
    :cond_4
    :goto_3
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p1, v1}, LV0/M;->f1(F)V

    .line 117
    .line 118
    .line 119
    :cond_5
    iget-boolean p0, p0, Lla/V0;->d:Z

    .line 120
    .line 121
    if-eqz p0, :cond_9

    .line 122
    .line 123
    cmpg-float p0, v7, v6

    .line 124
    .line 125
    if-gtz p0, :cond_6

    .line 126
    .line 127
    :goto_4
    move p0, v6

    .line 128
    goto :goto_5

    .line 129
    :cond_6
    cmpg-float p0, v2, v5

    .line 130
    .line 131
    if-gez p0, :cond_7

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_7
    sub-float/2addr v2, v5

    .line 135
    mul-float/2addr v2, v5

    .line 136
    const p0, 0x3ada740e

    .line 137
    .line 138
    .line 139
    mul-float/2addr v2, p0

    .line 140
    invoke-static {v2, v6, v5}, Lui/j;->g(FFF)F

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    :goto_5
    invoke-interface {p1, p0}, LO1/c;->A1(F)F

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    cmpl-float v0, p0, v6

    .line 149
    .line 150
    if-lez v0, :cond_8

    .line 151
    .line 152
    new-instance v0, LV0/u;

    .line 153
    .line 154
    invoke-direct {v0, p0, p0, v4}, LV0/u;-><init>(FFI)V

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_8
    const/4 v0, 0x0

    .line 159
    :goto_6
    invoke-interface {p1, v0}, LV0/M;->L(LV0/b0;)V

    .line 160
    .line 161
    .line 162
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0
.end method
