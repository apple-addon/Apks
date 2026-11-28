.class public final synthetic LUb/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/Map;

.field public final synthetic e:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;IILjava/util/Map;Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUb/i;->a:Ljava/util/List;

    .line 5
    .line 6
    iput p2, p0, LUb/i;->b:I

    .line 7
    .line 8
    iput p3, p0, LUb/i;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LUb/i;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, LUb/i;->e:Lz0/r0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lm1/N0;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, LO1/a;

    .line 10
    .line 11
    const-string v3, "$this$SubcomposeLayout"

    .line 12
    .line 13
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, LUb/n;

    .line 17
    .line 18
    iget-object v5, v0, LUb/i;->a:Ljava/util/List;

    .line 19
    .line 20
    iget v6, v0, LUb/i;->b:I

    .line 21
    .line 22
    iget v7, v0, LUb/i;->c:I

    .line 23
    .line 24
    iget-object v8, v0, LUb/i;->d:Ljava/util/Map;

    .line 25
    .line 26
    invoke-direct {v3, v5, v6, v7, v8}, LUb/n;-><init>(Ljava/util/List;IILjava/util/Map;)V

    .line 27
    .line 28
    .line 29
    new-instance v4, LH0/h;

    .line 30
    .line 31
    const v9, 0x28990327

    .line 32
    .line 33
    .line 34
    const/4 v10, 0x1

    .line 35
    invoke-direct {v4, v9, v3, v10}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    const-string v3, "measuredText"

    .line 39
    .line 40
    invoke-interface {v1, v3, v4}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Ljava/lang/Iterable;

    .line 45
    .line 46
    new-instance v4, Ljava/util/ArrayList;

    .line 47
    .line 48
    const/16 v11, 0xa

    .line 49
    .line 50
    invoke-static {v3, v11}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 51
    .line 52
    .line 53
    move-result v9

    .line 54
    invoke-direct {v4, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    if-eqz v9, :cond_0

    .line 66
    .line 67
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    check-cast v9, Lm1/Z;

    .line 72
    .line 73
    iget-wide v12, v2, LO1/a;->a:J

    .line 74
    .line 75
    invoke-interface {v9, v12, v13}, Lm1/Z;->z(J)Lm1/y0;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, Lm1/y0;

    .line 88
    .line 89
    if-eqz v3, :cond_1

    .line 90
    .line 91
    iget v3, v3, Lm1/y0;->b:I

    .line 92
    .line 93
    :goto_1
    move/from16 v16, v3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_1
    const/4 v3, 0x0

    .line 97
    goto :goto_1

    .line 98
    :goto_2
    new-instance v4, LUb/m;

    .line 99
    .line 100
    iget-object v9, v0, LUb/i;->e:Lz0/r0;

    .line 101
    .line 102
    invoke-direct/range {v4 .. v9}, LUb/m;-><init>(Ljava/util/List;IILjava/util/Map;Lz0/r0;)V

    .line 103
    .line 104
    .line 105
    new-instance v0, LH0/h;

    .line 106
    .line 107
    const v3, -0x33f28a7c    # -3.708264E7f

    .line 108
    .line 109
    .line 110
    invoke-direct {v0, v3, v4, v10}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 111
    .line 112
    .line 113
    const-string v3, "animatedText"

    .line 114
    .line 115
    invoke-interface {v1, v3, v0}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Ljava/lang/Iterable;

    .line 120
    .line 121
    new-instance v3, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-static {v0, v11}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-eqz v4, :cond_3

    .line 139
    .line 140
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    check-cast v4, Lm1/Z;

    .line 145
    .line 146
    if-lez v16, :cond_2

    .line 147
    .line 148
    iget-wide v12, v2, LO1/a;->a:J

    .line 149
    .line 150
    const/4 v14, 0x0

    .line 151
    const/4 v15, 0x0

    .line 152
    const/16 v18, 0x3

    .line 153
    .line 154
    move/from16 v17, v16

    .line 155
    .line 156
    invoke-static/range {v12 .. v18}, LO1/a;->a(JIIIII)J

    .line 157
    .line 158
    .line 159
    move-result-wide v5

    .line 160
    move/from16 v7, v16

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_2
    move/from16 v7, v16

    .line 164
    .line 165
    iget-wide v5, v2, LO1/a;->a:J

    .line 166
    .line 167
    :goto_4
    invoke-interface {v4, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move/from16 v16, v7

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_3
    move/from16 v7, v16

    .line 178
    .line 179
    iget-wide v4, v2, LO1/a;->a:J

    .line 180
    .line 181
    invoke-static {v4, v5}, LO1/a;->h(J)I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    new-instance v2, LS/o1;

    .line 186
    .line 187
    const/4 v4, 0x1

    .line 188
    invoke-direct {v2, v3, v4}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 192
    .line 193
    invoke-interface {v1, v0, v7, v3, v2}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    return-object v0
.end method
