.class public final synthetic Lq0/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lq0/E0;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLq0/E0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lq0/P0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lq0/P0;->b:Lq0/E0;

    .line 7
    .line 8
    iput-object p4, p0, Lq0/P0;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    move-object/from16 v9, p1

    .line 5
    .line 6
    check-cast v9, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    check-cast v2, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    and-int/lit8 v3, v2, 0x3

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v3, v1, :cond_0

    .line 20
    .line 21
    move v3, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    :goto_0
    and-int/2addr v2, v4

    .line 25
    invoke-interface {v9, v2, v3}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_4

    .line 30
    .line 31
    sget v2, Lq0/k;->a:F

    .line 32
    .line 33
    sget-wide v11, LV0/y;->h:J

    .line 34
    .line 35
    sget-object v2, Lq0/p;->a:Lz0/E1;

    .line 36
    .line 37
    invoke-interface {v9, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lq0/o;

    .line 42
    .line 43
    invoke-virtual {v3}, Lq0/o;->a()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    sget-object v3, Lq0/x;->a:Lz0/T;

    .line 48
    .line 49
    invoke-interface {v9, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, LV0/y;

    .line 54
    .line 55
    iget-wide v7, v3, LV0/y;->a:J

    .line 56
    .line 57
    invoke-interface {v9, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lq0/o;

    .line 62
    .line 63
    invoke-virtual {v2}, Lq0/o;->d()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_1

    .line 68
    .line 69
    invoke-static {v7, v8}, LF3/m;->D(J)F

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-static {v7, v8}, LF3/m;->D(J)F

    .line 74
    .line 75
    .line 76
    :goto_1
    const v2, 0x3ec28f5c    # 0.38f

    .line 77
    .line 78
    .line 79
    invoke-static {v5, v6, v2}, LV0/y;->b(JF)J

    .line 80
    .line 81
    .line 82
    move-result-wide v17

    .line 83
    new-instance v6, Lq0/y;

    .line 84
    .line 85
    iget-wide v13, v0, Lq0/P0;->a:J

    .line 86
    .line 87
    move-wide v15, v11

    .line 88
    move-object v10, v6

    .line 89
    invoke-direct/range {v10 .. v18}, Lq0/y;-><init>(JJJJ)V

    .line 90
    .line 91
    .line 92
    iget-object v2, v0, Lq0/P0;->b:Lq0/E0;

    .line 93
    .line 94
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-nez v3, :cond_2

    .line 103
    .line 104
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-ne v5, v3, :cond_3

    .line 107
    .line 108
    :cond_2
    new-instance v5, LK/b;

    .line 109
    .line 110
    const/4 v3, 0x5

    .line 111
    invoke-direct {v5, v2, v3}, LK/b;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v9, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    move-object v2, v5

    .line 118
    check-cast v2, Loi/a;

    .line 119
    .line 120
    new-instance v3, LAa/j;

    .line 121
    .line 122
    iget-object v0, v0, Lq0/P0;->c:Ljava/lang/String;

    .line 123
    .line 124
    invoke-direct {v3, v0, v1}, LAa/j;-><init>(Ljava/lang/Object;I)V

    .line 125
    .line 126
    .line 127
    const v0, -0x3761b3ed

    .line 128
    .line 129
    .line 130
    invoke-static {v0, v4, v3, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 135
    .line 136
    sget-object v0, Lq0/D0;->a:Lz0/E1;

    .line 137
    .line 138
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Lq0/C0;

    .line 143
    .line 144
    iget-object v5, v0, Lq0/C0;->a:La0/g;

    .line 145
    .line 146
    sget-object v7, Lq0/k;->c:LS/T0;

    .line 147
    .line 148
    const/high16 v10, 0x30000000

    .line 149
    .line 150
    const/4 v4, 0x0

    .line 151
    invoke-static/range {v2 .. v10}, Lq0/n;->a(Loi/a;LO0/i;LR6/b;LV0/f0;Lq0/y;LS/R0;LH0/h;Lz0/n;I)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_4
    invoke-interface {v9}, Lz0/n;->I()V

    .line 156
    .line 157
    .line 158
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object v0
.end method
