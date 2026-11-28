.class public final synthetic LVa/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/q0;


# direct methods
.method public synthetic constructor <init>(Lz0/q0;I)V
    .locals 0

    .line 1
    iput p2, p0, LVa/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVa/x;->b:Lz0/q0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LVa/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/e;

    .line 8
    .line 9
    const-string p1, "$this$Canvas"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-wide v2, LV0/y;->e:J

    .line 15
    .line 16
    new-instance p1, LV0/y;

    .line 17
    .line 18
    invoke-direct {p1, v2, v3}, LV0/y;-><init>(J)V

    .line 19
    .line 20
    .line 21
    sget-wide v2, LV0/y;->h:J

    .line 22
    .line 23
    new-instance v0, LV0/y;

    .line 24
    .line 25
    invoke-direct {v0, v2, v3}, LV0/y;-><init>(J)V

    .line 26
    .line 27
    .line 28
    new-instance v4, LV0/y;

    .line 29
    .line 30
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 31
    .line 32
    .line 33
    filled-new-array {p1, v0, v4}, [LV0/y;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-wide/16 v2, 0x0

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    const/16 v4, 0xe

    .line 45
    .line 46
    invoke-static {v0, v4, v2, v3, p1}, LV0/v$a;->e(FIJLjava/util/List;)LV0/Z;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iget-object p0, p0, LVa/x;->b:Lz0/q0;

    .line 51
    .line 52
    invoke-interface {p0}, Lz0/W;->a()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x4

    .line 57
    int-to-float v0, v0

    .line 58
    div-float v3, p1, v0

    .line 59
    .line 60
    invoke-interface {p0}, Lz0/W;->a()F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    const/4 v0, 0x2

    .line 65
    int-to-float v0, v0

    .line 66
    div-float/2addr p1, v0

    .line 67
    invoke-interface {p0}, Lz0/W;->a()F

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    div-float/2addr p0, v0

    .line 72
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    int-to-long v4, p1

    .line 77
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    int-to-long p0, p0

    .line 82
    const/16 v0, 0x20

    .line 83
    .line 84
    shl-long/2addr v4, v0

    .line 85
    const-wide v6, 0xffffffffL

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    and-long/2addr p0, v6

    .line 91
    or-long/2addr v4, p0

    .line 92
    sget-object v6, LX0/i;->a:LX0/i;

    .line 93
    .line 94
    const/16 v8, 0x28

    .line 95
    .line 96
    const/16 v7, 0xf

    .line 97
    .line 98
    invoke-static/range {v1 .. v8}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_0
    check-cast p1, Lm1/A;

    .line 105
    .line 106
    const-string v0, "coordinates"

    .line 107
    .line 108
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-wide/16 v0, 0x0

    .line 112
    .line 113
    invoke-interface {p1, v0, v1}, Lm1/A;->I(J)J

    .line 114
    .line 115
    .line 116
    move-result-wide v0

    .line 117
    const-wide v2, 0xffffffffL

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    and-long/2addr v0, v2

    .line 123
    long-to-int p1, v0

    .line 124
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    iget-object p0, p0, LVa/x;->b:Lz0/q0;

    .line 129
    .line 130
    invoke-interface {p0, p1}, Lz0/q0;->o(F)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object p0

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
