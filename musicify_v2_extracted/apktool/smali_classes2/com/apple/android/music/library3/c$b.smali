.class public final Lcom/apple/android/music/library3/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/library3/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library3/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library3/c$b;->a:Lcom/apple/android/music/library3/c$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LS/b1;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "$this$Button"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v0, v2, 0x11

    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    :goto_0
    const v0, -0x51d2899

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    sget-object v0, LQb/a;->a:LQb/a;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {}, LQb/a;->k()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const v2, -0x5b667955

    .line 56
    .line 57
    .line 58
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 59
    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    const v0, 0x7f140a15

    .line 64
    .line 65
    .line 66
    invoke-static {v1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v1}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_2
    invoke-interface {v1}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sget-object v2, Lja/a1;->o:LO2/e$a;

    .line 91
    .line 92
    const-string v3, ""

    .line 93
    .line 94
    invoke-virtual {v0, v2, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const/16 v2, 0x30

    .line 99
    .line 100
    invoke-static {v0, v3, v1, v2}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 109
    .line 110
    sget-object v6, Lja/a1;->u:LO2/e$a;

    .line 111
    .line 112
    invoke-virtual {v4, v6, v5}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static {v4, v5, v1, v2}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    sget-object v6, Lja/a1;->p:LO2/e$a;

    .line 125
    .line 126
    invoke-virtual {v5, v6, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-static {v5, v3, v1, v2}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-eqz v3, :cond_4

    .line 145
    .line 146
    const v0, -0x1161084b

    .line 147
    .line 148
    .line 149
    invoke-interface {v1, v0}, Lz0/n;->P(I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-nez v2, :cond_3

    .line 163
    .line 164
    const v0, 0x7f14040d

    .line 165
    .line 166
    .line 167
    invoke-static {v1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    :cond_3
    invoke-interface {v1}, Lz0/n;->J()V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_4
    const v2, -0x115faa55

    .line 176
    .line 177
    .line 178
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-nez v2, :cond_5

    .line 192
    .line 193
    const v0, 0x7f14040e

    .line 194
    .line 195
    .line 196
    invoke-static {v1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :cond_5
    invoke-interface {v1}, Lz0/n;->J()V

    .line 201
    .line 202
    .line 203
    :goto_1
    invoke-interface {v1}, Lz0/n;->J()V

    .line 204
    .line 205
    .line 206
    :goto_2
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 207
    .line 208
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    check-cast v2, Lbc/g;

    .line 213
    .line 214
    iget-object v2, v2, Lbc/g;->n:Lg8/a;

    .line 215
    .line 216
    invoke-virtual {v2, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 217
    .line 218
    .line 219
    move-result-object v21

    .line 220
    const/16 v24, 0x0

    .line 221
    .line 222
    const v25, 0x1fffe

    .line 223
    .line 224
    .line 225
    const/4 v2, 0x0

    .line 226
    const-wide/16 v3, 0x0

    .line 227
    .line 228
    const-wide/16 v5, 0x0

    .line 229
    .line 230
    const/4 v7, 0x0

    .line 231
    const/4 v8, 0x0

    .line 232
    const/4 v9, 0x0

    .line 233
    const-wide/16 v10, 0x0

    .line 234
    .line 235
    const/4 v12, 0x0

    .line 236
    const/4 v13, 0x0

    .line 237
    const-wide/16 v14, 0x0

    .line 238
    .line 239
    const/16 v16, 0x0

    .line 240
    .line 241
    const/16 v17, 0x0

    .line 242
    .line 243
    const/16 v18, 0x0

    .line 244
    .line 245
    const/16 v19, 0x0

    .line 246
    .line 247
    const/16 v20, 0x0

    .line 248
    .line 249
    const/16 v23, 0x0

    .line 250
    .line 251
    move-object/from16 v22, v1

    .line 252
    .line 253
    move-object v1, v0

    .line 254
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 255
    .line 256
    .line 257
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object v0
.end method
