.class public final Lla/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lla/u0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lla/u0;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    check-cast v8, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 33
    .line 34
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-object v2, LS/e;->a:LS/e$k;

    .line 37
    .line 38
    const/16 v3, 0x30

    .line 39
    .line 40
    invoke-static {v2, v1, v8, v3}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v8}, Lz0/n;->m()J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {v8}, Lz0/n;->q()Lz0/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v11, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 61
    .line 62
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 66
    .line 67
    invoke-interface {v8}, Lz0/n;->k()Lz0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    if-eqz v6, :cond_3

    .line 72
    .line 73
    invoke-interface {v8}, Lz0/n;->G()V

    .line 74
    .line 75
    .line 76
    invoke-interface {v8}, Lz0/n;->g()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_2

    .line 81
    .line 82
    invoke-interface {v8, v5}, Lz0/n;->H(Loi/a;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-interface {v8}, Lz0/n;->r()V

    .line 87
    .line 88
    .line 89
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 90
    .line 91
    invoke-static {v1, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 95
    .line 96
    invoke-static {v3, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 104
    .line 105
    invoke-static {v8, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 106
    .line 107
    .line 108
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 109
    .line 110
    invoke-static {v8, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 111
    .line 112
    .line 113
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 114
    .line 115
    invoke-static {v4, v1, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    const v1, 0x7f08041c

    .line 119
    .line 120
    .line 121
    const/4 v2, 0x6

    .line 122
    invoke-static {v1, v8, v2}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    sget-object v5, Lm1/k$a;->b:Lm1/k$a$e;

    .line 127
    .line 128
    new-instance v7, LV0/r;

    .line 129
    .line 130
    const/4 v2, 0x5

    .line 131
    iget-wide v12, v0, Lla/u0;->a:J

    .line 132
    .line 133
    invoke-direct {v7, v12, v13, v2}, LV0/r;-><init>(JI)V

    .line 134
    .line 135
    .line 136
    const/16 v9, 0x6038

    .line 137
    .line 138
    const/16 v10, 0x2c

    .line 139
    .line 140
    const/4 v2, 0x0

    .line 141
    const/4 v3, 0x0

    .line 142
    const/4 v4, 0x0

    .line 143
    const/4 v6, 0x0

    .line 144
    invoke-static/range {v1 .. v10}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 145
    .line 146
    .line 147
    sget v1, Lla/F1;->d:F

    .line 148
    .line 149
    invoke-static {v11, v1}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-static {v1, v8}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 157
    .line 158
    invoke-interface {v8, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Lbc/g;

    .line 163
    .line 164
    iget-object v1, v1, Lbc/g;->J:Lg8/a;

    .line 165
    .line 166
    invoke-virtual {v1, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 167
    .line 168
    .line 169
    move-result-object v20

    .line 170
    const/16 v23, 0x0

    .line 171
    .line 172
    const v24, 0x1fffa

    .line 173
    .line 174
    .line 175
    iget-object v0, v0, Lla/u0;->b:Ljava/lang/String;

    .line 176
    .line 177
    const/4 v1, 0x0

    .line 178
    const-wide/16 v4, 0x0

    .line 179
    .line 180
    const/4 v6, 0x0

    .line 181
    const/4 v7, 0x0

    .line 182
    move-object/from16 v21, v8

    .line 183
    .line 184
    const/4 v8, 0x0

    .line 185
    const-wide/16 v9, 0x0

    .line 186
    .line 187
    const/4 v11, 0x0

    .line 188
    move-wide v2, v12

    .line 189
    const/4 v12, 0x0

    .line 190
    const-wide/16 v13, 0x0

    .line 191
    .line 192
    const/4 v15, 0x0

    .line 193
    const/16 v16, 0x0

    .line 194
    .line 195
    const/16 v17, 0x0

    .line 196
    .line 197
    const/16 v18, 0x0

    .line 198
    .line 199
    const/16 v19, 0x0

    .line 200
    .line 201
    const/16 v22, 0x0

    .line 202
    .line 203
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 204
    .line 205
    .line 206
    invoke-interface/range {v21 .. v21}, Lz0/n;->u()V

    .line 207
    .line 208
    .line 209
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object v0

    .line 212
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 213
    .line 214
    .line 215
    const/4 v0, 0x0

    .line 216
    throw v0
.end method
