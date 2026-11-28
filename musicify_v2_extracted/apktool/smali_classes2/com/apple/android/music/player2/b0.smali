.class public final Lcom/apple/android/music/player2/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lw0/M4;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLz0/D1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lz0/D1<",
            "LO1/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player2/b0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/b0;->b:Lz0/D1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lw0/M4;

    .line 6
    .line 7
    move-object/from16 v5, p2

    .line 8
    .line 9
    check-cast v5, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "sliderState"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v3, v2, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    and-int/lit8 v3, v2, 0x8

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v5, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_1

    .line 42
    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v2, v3

    .line 47
    :cond_2
    move/from16 v24, v2

    .line 48
    .line 49
    and-int/lit8 v2, v24, 0x13

    .line 50
    .line 51
    const/16 v3, 0x12

    .line 52
    .line 53
    if-ne v2, v3, :cond_4

    .line 54
    .line 55
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-interface {v5}, Lz0/n;->I()V

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    :goto_2
    iget-object v2, v0, Lcom/apple/android/music/player2/b0;->b:Lz0/D1;

    .line 67
    .line 68
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, LO1/f;

    .line 73
    .line 74
    iget v2, v2, LO1/f;->a:F

    .line 75
    .line 76
    sget-object v3, Lw0/y4;->a:Lw0/y4;

    .line 77
    .line 78
    move v4, v2

    .line 79
    sget-wide v2, LV0/y;->h:J

    .line 80
    .line 81
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 82
    .line 83
    invoke-interface {v5, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    check-cast v7, Lbc/a;

    .line 88
    .line 89
    iget-wide v7, v7, Lbc/a;->z:J

    .line 90
    .line 91
    invoke-interface {v5, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    check-cast v9, Lbc/a;

    .line 96
    .line 97
    iget-wide v9, v9, Lbc/a;->A:J

    .line 98
    .line 99
    invoke-interface {v5, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    check-cast v11, Lbc/a;

    .line 104
    .line 105
    iget-wide v14, v11, Lbc/a;->C:J

    .line 106
    .line 107
    invoke-interface {v5, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Lbc/a;

    .line 112
    .line 113
    iget-wide v11, v6, Lbc/a;->E:J

    .line 114
    .line 115
    const-wide/16 v16, 0x0

    .line 116
    .line 117
    const/16 v23, 0x294

    .line 118
    .line 119
    move-object/from16 v22, v5

    .line 120
    .line 121
    move-wide/from16 v26, v7

    .line 122
    .line 123
    move v8, v4

    .line 124
    move-wide/from16 v4, v26

    .line 125
    .line 126
    const-wide/16 v6, 0x0

    .line 127
    .line 128
    move-wide/from16 v18, v11

    .line 129
    .line 130
    move v12, v8

    .line 131
    move-wide v8, v9

    .line 132
    const-wide/16 v10, 0x0

    .line 133
    .line 134
    const-wide/16 v20, 0x0

    .line 135
    .line 136
    move/from16 v25, v12

    .line 137
    .line 138
    move-wide v12, v2

    .line 139
    invoke-static/range {v2 .. v23}, Lw0/y4;->e(JJJJJJJJJJLz0/n;I)Lw0/r4;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    shl-int/lit8 v2, v24, 0x3

    .line 144
    .line 145
    and-int/lit8 v2, v2, 0x70

    .line 146
    .line 147
    const/16 v4, 0x40

    .line 148
    .line 149
    or-int v6, v4, v2

    .line 150
    .line 151
    const/4 v2, 0x0

    .line 152
    iget-boolean v4, v0, Lcom/apple/android/music/player2/b0;->a:Z

    .line 153
    .line 154
    move-object/from16 v5, v22

    .line 155
    .line 156
    move/from16 v0, v25

    .line 157
    .line 158
    invoke-static/range {v0 .. v6}, LSb/i3;->a(FLw0/M4;LO0/i$a;Lw0/r4;ZLz0/n;I)V

    .line 159
    .line 160
    .line 161
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object v0
.end method
