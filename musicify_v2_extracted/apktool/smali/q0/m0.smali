.class public final synthetic Lq0/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LX0/j;

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:LI/O$a;

.field public final synthetic f:LI/O$a;

.field public final synthetic g:LI/O$a;

.field public final synthetic h:LI/O$a;


# direct methods
.method public synthetic constructor <init>(JLX0/j;FJLI/O$a;LI/O$a;LI/O$a;LI/O$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lq0/m0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lq0/m0;->b:LX0/j;

    .line 7
    .line 8
    iput p4, p0, Lq0/m0;->c:F

    .line 9
    .line 10
    iput-wide p5, p0, Lq0/m0;->d:J

    .line 11
    .line 12
    iput-object p7, p0, Lq0/m0;->e:LI/O$a;

    .line 13
    .line 14
    iput-object p8, p0, Lq0/m0;->f:LI/O$a;

    .line 15
    .line 16
    iput-object p9, p0, Lq0/m0;->g:LI/O$a;

    .line 17
    .line 18
    iput-object p10, p0, Lq0/m0;->h:LI/O$a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    iget-object v5, p0, Lq0/m0;->b:LX0/j;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/high16 v2, 0x43b40000    # 360.0f

    .line 8
    .line 9
    iget-wide v3, p0, Lq0/m0;->a:J

    .line 10
    .line 11
    invoke-static/range {v0 .. v5}, Lq0/o0;->b(LX0/e;FFJLX0/j;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lq0/m0;->e:LI/O$a;

    .line 15
    .line 16
    iget-object p1, p1, LI/O$a;->d:Lz0/C0;

    .line 17
    .line 18
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    int-to-float p1, p1

    .line 29
    const/high16 v1, 0x43580000    # 216.0f

    .line 30
    .line 31
    mul-float/2addr p1, v1

    .line 32
    const/high16 v1, 0x43b40000    # 360.0f

    .line 33
    .line 34
    rem-float/2addr p1, v1

    .line 35
    iget-object v1, p0, Lq0/m0;->f:LI/O$a;

    .line 36
    .line 37
    iget-object v1, v1, LI/O$a;->d:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iget-object v2, p0, Lq0/m0;->g:LI/O$a;

    .line 50
    .line 51
    iget-object v3, v2, LI/O$a;->d:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    sub-float/2addr v1, v3

    .line 64
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/high16 v3, -0x3d4c0000    # -90.0f

    .line 69
    .line 70
    add-float/2addr p1, v3

    .line 71
    iget-object v3, p0, Lq0/m0;->h:LI/O$a;

    .line 72
    .line 73
    iget-object v3, v3, LI/O$a;->d:Lz0/C0;

    .line 74
    .line 75
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Ljava/lang/Number;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    add-float/2addr v3, p1

    .line 86
    iget-object p1, v2, LI/O$a;->d:Lz0/C0;

    .line 87
    .line 88
    invoke-virtual {p1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/lang/Number;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    add-float/2addr p1, v3

    .line 99
    iget v2, v5, LX0/j;->c:I

    .line 100
    .line 101
    if-nez v2, :cond_0

    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    goto :goto_0

    .line 105
    :cond_0
    const/4 v2, 0x2

    .line 106
    int-to-float v2, v2

    .line 107
    sget v3, Lq0/o0;->a:F

    .line 108
    .line 109
    div-float/2addr v3, v2

    .line 110
    iget v2, p0, Lq0/m0;->c:F

    .line 111
    .line 112
    div-float/2addr v2, v3

    .line 113
    const v3, 0x42652ee1

    .line 114
    .line 115
    .line 116
    mul-float/2addr v2, v3

    .line 117
    const/high16 v3, 0x40000000    # 2.0f

    .line 118
    .line 119
    div-float/2addr v2, v3

    .line 120
    :goto_0
    add-float/2addr p1, v2

    .line 121
    const v2, 0x3dcccccd    # 0.1f

    .line 122
    .line 123
    .line 124
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    iget-wide v3, p0, Lq0/m0;->d:J

    .line 129
    .line 130
    move v1, p1

    .line 131
    invoke-static/range {v0 .. v5}, Lq0/o0;->b(LX0/e;FFJLX0/j;)V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0
.end method
