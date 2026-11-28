.class public final Lxh/D;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lm1/N0;",
        "LO1/a;",
        "Lm1/b0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LO0/i;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:LH0/h;

.field public final synthetic h:LO1/c;

.field public final synthetic j:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH0/h;LH0/h;LH0/h;LO0/i;JJLH0/h;LO1/c;Loi/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/D;->a:LH0/h;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/D;->b:LH0/h;

    .line 4
    .line 5
    iput-object p3, p0, Lxh/D;->c:LH0/h;

    .line 6
    .line 7
    iput-object p4, p0, Lxh/D;->d:LO0/i;

    .line 8
    .line 9
    iput-wide p5, p0, Lxh/D;->e:J

    .line 10
    .line 11
    iput-wide p7, p0, Lxh/D;->f:J

    .line 12
    .line 13
    iput-object p9, p0, Lxh/D;->g:LH0/h;

    .line 14
    .line 15
    iput-object p10, p0, Lxh/D;->h:LO1/c;

    .line 16
    .line 17
    iput-object p11, p0, Lxh/D;->j:Loi/a;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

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
    iget-wide v3, v2, LO1/a;->a:J

    .line 12
    .line 13
    const-string v2, "$this$SubcomposeLayout"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v3, v4}, LO1/a;->h(J)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-static {v3, v4}, LO1/a;->g(J)I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    const/4 v6, 0x0

    .line 27
    const/16 v9, 0xa

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    invoke-static/range {v3 .. v9}, LO1/a;->a(JIIIII)J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    sget-object v3, Lxh/O;->Sheet:Lxh/O;

    .line 37
    .line 38
    new-instance v4, Lxh/C;

    .line 39
    .line 40
    iget-object v7, v0, Lxh/D;->c:LH0/h;

    .line 41
    .line 42
    invoke-direct {v4, v7, v10}, Lxh/C;-><init>(LH0/h;I)V

    .line 43
    .line 44
    .line 45
    new-instance v7, LH0/h;

    .line 46
    .line 47
    const v8, -0x5b823862

    .line 48
    .line 49
    .line 50
    const/4 v12, 0x1

    .line 51
    invoke-direct {v7, v8, v4, v12}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v1, v3, v7}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Lm1/Z;

    .line 64
    .line 65
    invoke-interface {v3, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v7, v0, Lxh/D;->a:LH0/h;

    .line 70
    .line 71
    if-eqz v7, :cond_0

    .line 72
    .line 73
    sget-object v8, Lxh/O;->TopBar:Lxh/O;

    .line 74
    .line 75
    invoke-interface {v1, v8, v7}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Lm1/Z;

    .line 84
    .line 85
    invoke-interface {v7, v5, v6}, Lm1/Z;->z(J)Lm1/y0;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    :goto_0
    move-object v13, v7

    .line 90
    goto :goto_1

    .line 91
    :cond_0
    const/4 v7, 0x0

    .line 92
    goto :goto_0

    .line 93
    :goto_1
    if-eqz v13, :cond_1

    .line 94
    .line 95
    iget v7, v13, Lm1/y0;->b:I

    .line 96
    .line 97
    move/from16 v22, v7

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_1
    move/from16 v22, v4

    .line 101
    .line 102
    :goto_2
    const/4 v7, 0x0

    .line 103
    const/4 v11, 0x7

    .line 104
    const/4 v8, 0x0

    .line 105
    const/4 v9, 0x0

    .line 106
    invoke-static/range {v5 .. v11}, LO1/a;->a(JIIIII)J

    .line 107
    .line 108
    .line 109
    move-result-wide v7

    .line 110
    sget-object v9, Lxh/O;->Body:Lxh/O;

    .line 111
    .line 112
    new-instance v14, Lxh/B;

    .line 113
    .line 114
    iget-object v11, v0, Lxh/D;->g:LH0/h;

    .line 115
    .line 116
    iget-object v15, v0, Lxh/D;->h:LO1/c;

    .line 117
    .line 118
    move-object/from16 v21, v15

    .line 119
    .line 120
    iget-object v15, v0, Lxh/D;->d:LO0/i;

    .line 121
    .line 122
    move-wide/from16 v23, v5

    .line 123
    .line 124
    iget-wide v4, v0, Lxh/D;->e:J

    .line 125
    .line 126
    move-object v6, v13

    .line 127
    iget-wide v12, v0, Lxh/D;->f:J

    .line 128
    .line 129
    move-wide/from16 v16, v4

    .line 130
    .line 131
    move-object/from16 v20, v11

    .line 132
    .line 133
    move-wide/from16 v18, v12

    .line 134
    .line 135
    invoke-direct/range {v14 .. v22}, Lxh/B;-><init>(LO0/i;JJLH0/h;LO1/c;I)V

    .line 136
    .line 137
    .line 138
    new-instance v4, LH0/h;

    .line 139
    .line 140
    const v5, -0x22374697

    .line 141
    .line 142
    .line 143
    const/4 v11, 0x1

    .line 144
    invoke-direct {v4, v5, v14, v11}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v1, v9, v4}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    const/4 v5, 0x0

    .line 152
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Lm1/Z;

    .line 157
    .line 158
    invoke-interface {v4, v7, v8}, Lm1/Z;->z(J)Lm1/y0;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    sget-object v4, Lxh/O;->Snackbar:Lxh/O;

    .line 163
    .line 164
    iget-object v7, v0, Lxh/D;->b:LH0/h;

    .line 165
    .line 166
    invoke-interface {v1, v4, v7}, Lm1/N0;->S(Ljava/lang/Object;Loi/p;)Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    check-cast v4, Lm1/Z;

    .line 175
    .line 176
    move-wide/from16 v7, v23

    .line 177
    .line 178
    invoke-interface {v4, v7, v8}, Lm1/Z;->z(J)Lm1/y0;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    new-instance v5, Lxh/z;

    .line 183
    .line 184
    iget-object v0, v0, Lxh/D;->j:Loi/a;

    .line 185
    .line 186
    move v7, v2

    .line 187
    move-object v8, v3

    .line 188
    move-object v12, v6

    .line 189
    move-object v6, v0

    .line 190
    invoke-direct/range {v5 .. v12}, Lxh/z;-><init>(Loi/a;ILm1/y0;Lm1/y0;ILm1/y0;Lm1/y0;)V

    .line 191
    .line 192
    .line 193
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 194
    .line 195
    invoke-interface {v1, v7, v10, v0, v5}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    return-object v0
.end method
