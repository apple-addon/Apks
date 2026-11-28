.class public final synthetic Lo9/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lo9/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lo9/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lo9/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lo9/b;->a:I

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
    sget p1, Lw0/z3;->c:F

    .line 10
    .line 11
    invoke-interface {v1, p1}, LO1/c;->A1(F)F

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object p1, p0, Lo9/b;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Lz0/D1;

    .line 18
    .line 19
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, LV0/y;

    .line 24
    .line 25
    iget-wide v8, v0, LV0/y;->a:J

    .line 26
    .line 27
    sget v0, Ly0/H;->a:F

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    int-to-float v2, v2

    .line 31
    div-float/2addr v0, v2

    .line 32
    invoke-interface {v1, v0}, LO1/c;->A1(F)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    div-float v11, v5, v2

    .line 37
    .line 38
    sub-float/2addr v0, v11

    .line 39
    new-instance v2, LX0/j;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    const/16 v7, 0x1e

    .line 45
    .line 46
    invoke-direct/range {v2 .. v7}, LX0/j;-><init>(IIFFI)V

    .line 47
    .line 48
    .line 49
    move-wide v3, v8

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v9, 0x0

    .line 52
    const-wide/16 v5, 0x0

    .line 53
    .line 54
    const/16 v10, 0x6c

    .line 55
    .line 56
    move-object v7, v2

    .line 57
    move-wide v2, v3

    .line 58
    move v4, v0

    .line 59
    invoke-static/range {v1 .. v10}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lo9/b;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lz0/D1;

    .line 65
    .line 66
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LO1/f;

    .line 71
    .line 72
    iget v0, v0, LO1/f;->a:F

    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    int-to-float v2, v2

    .line 76
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-lez v0, :cond_0

    .line 81
    .line 82
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, LV0/y;

    .line 87
    .line 88
    iget-wide v2, p1, LV0/y;->a:J

    .line 89
    .line 90
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, LO1/f;

    .line 95
    .line 96
    iget p0, p0, LO1/f;->a:F

    .line 97
    .line 98
    invoke-interface {v1, p0}, LO1/c;->A1(F)F

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    sub-float v4, p0, v11

    .line 103
    .line 104
    sget-object v7, LX0/i;->a:LX0/i;

    .line 105
    .line 106
    const/4 v8, 0x0

    .line 107
    const/4 v9, 0x0

    .line 108
    const-wide/16 v5, 0x0

    .line 109
    .line 110
    const/16 v10, 0x6c

    .line 111
    .line 112
    invoke-static/range {v1 .. v10}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 113
    .line 114
    .line 115
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 119
    .line 120
    const-string v0, "_connection"

    .line 121
    .line 122
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lo9/b;->b:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v0, Lo9/c;

    .line 128
    .line 129
    iget-object v0, v0, Lo9/c;->b:Lo9/c$a;

    .line 130
    .line 131
    iget-object p0, p0, Lo9/b;->c:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast p0, [Lo9/f;

    .line 134
    .line 135
    invoke-virtual {v0, p1, p0}, Landroidx/room/f;->insert(Lo5/a;[Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
