.class public final synthetic Lw7/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:LI/O$a;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;FFLI/O$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/t;->a:Lz0/t0;

    .line 5
    .line 6
    iput p2, p0, Lw7/t;->b:F

    .line 7
    .line 8
    iput p3, p0, Lw7/t;->c:F

    .line 9
    .line 10
    iput-object p4, p0, Lw7/t;->d:LI/O$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/c;

    .line 6
    .line 7
    const-string v2, "$this$drawWithContent"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Lw7/t;->a:Lz0/t0;

    .line 16
    .line 17
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    sget-wide v2, LV0/y;->h:J

    .line 26
    .line 27
    const/high16 v4, 0x3e800000    # 0.25f

    .line 28
    .line 29
    invoke-static {v2, v3, v4}, LV0/y;->b(JF)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    int-to-long v5, v5

    .line 39
    iget v7, v0, Lw7/t;->b:F

    .line 40
    .line 41
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    int-to-long v8, v8

    .line 46
    const/16 v10, 0x20

    .line 47
    .line 48
    shl-long/2addr v5, v10

    .line 49
    const-wide v11, 0xffffffffL

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    and-long/2addr v8, v11

    .line 55
    or-long/2addr v5, v8

    .line 56
    sget-wide v8, LV0/y;->b:J

    .line 57
    .line 58
    new-instance v13, LV0/y;

    .line 59
    .line 60
    invoke-direct {v13, v8, v9}, LV0/y;-><init>(J)V

    .line 61
    .line 62
    .line 63
    new-instance v14, LV0/y;

    .line 64
    .line 65
    invoke-direct {v14, v2, v3}, LV0/y;-><init>(J)V

    .line 66
    .line 67
    .line 68
    new-instance v15, LV0/y;

    .line 69
    .line 70
    invoke-direct {v15, v2, v3}, LV0/y;-><init>(J)V

    .line 71
    .line 72
    .line 73
    move/from16 p1, v4

    .line 74
    .line 75
    new-instance v4, LV0/y;

    .line 76
    .line 77
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 78
    .line 79
    .line 80
    new-instance v2, LV0/y;

    .line 81
    .line 82
    invoke-direct {v2, v8, v9}, LV0/y;-><init>(J)V

    .line 83
    .line 84
    .line 85
    filled-new-array {v13, v14, v15, v4, v2}, [LV0/y;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    iget-object v2, v0, Lw7/t;->d:LI/O$a;

    .line 94
    .line 95
    iget-object v3, v2, LI/O$a;->d:Lz0/C0;

    .line 96
    .line 97
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Ljava/lang/Number;

    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    add-float/2addr v3, v7

    .line 108
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    int-to-long v8, v4

    .line 113
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    int-to-long v3, v3

    .line 118
    shl-long/2addr v8, v10

    .line 119
    and-long/2addr v3, v11

    .line 120
    or-long v16, v8, v3

    .line 121
    .line 122
    iget-object v2, v2, LI/O$a;->d:Lz0/C0;

    .line 123
    .line 124
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Ljava/lang/Number;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    add-float/2addr v2, v7

    .line 135
    iget v0, v0, Lw7/t;->c:F

    .line 136
    .line 137
    add-float/2addr v2, v0

    .line 138
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    int-to-long v3, v0

    .line 143
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    int-to-long v7, v0

    .line 148
    shl-long v2, v3, v10

    .line 149
    .line 150
    and-long/2addr v7, v11

    .line 151
    or-long v18, v2, v7

    .line 152
    .line 153
    new-instance v13, LV0/S;

    .line 154
    .line 155
    const/16 v20, 0x0

    .line 156
    .line 157
    const/4 v15, 0x0

    .line 158
    invoke-direct/range {v13 .. v20}, LV0/S;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    .line 159
    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    const/4 v9, 0x6

    .line 163
    move-wide v2, v5

    .line 164
    const-wide/16 v4, 0x0

    .line 165
    .line 166
    const/4 v6, 0x0

    .line 167
    const/4 v7, 0x0

    .line 168
    const/16 v10, 0x3c

    .line 169
    .line 170
    move-object v0, v1

    .line 171
    move-object v1, v13

    .line 172
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 173
    .line 174
    .line 175
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object v0
.end method
