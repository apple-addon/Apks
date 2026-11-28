.class public final Lla/C;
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
.field public final synthetic a:Lla/d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LU0/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lla/d;Ljava/lang/String;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lla/d;",
            "Ljava/lang/String;",
            "Lz0/t0<",
            "LU0/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/C;->a:Lla/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/C;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lla/C;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x1

    .line 5
    move-object/from16 v8, p1

    .line 6
    .line 7
    check-cast v8, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    check-cast v3, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    and-int/lit8 v3, v3, 0x3

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    if-ne v3, v4, :cond_1

    .line 21
    .line 22
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v8}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_1
    :goto_0
    sget-object v3, LBa/C;->a:LBa/C;

    .line 35
    .line 36
    const v4, 0x4f1f6c97

    .line 37
    .line 38
    .line 39
    invoke-interface {v8, v4}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 47
    .line 48
    if-ne v4, v5, :cond_2

    .line 49
    .line 50
    new-instance v4, Lcom/apple/android/music/ui/modal/W;

    .line 51
    .line 52
    iget-object v6, v0, Lla/C;->c:Lz0/t0;

    .line 53
    .line 54
    invoke-direct {v4, v6, v2}, Lcom/apple/android/music/ui/modal/W;-><init>(Lz0/t0;I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    check-cast v4, Loi/l;

    .line 61
    .line 62
    invoke-interface {v8}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    sget v6, Lla/I;->a:F

    .line 66
    .line 67
    const v6, 0x3761c2e8

    .line 68
    .line 69
    .line 70
    invoke-interface {v8, v6}, Lz0/n;->P(I)V

    .line 71
    .line 72
    .line 73
    iget-object v6, v0, Lla/C;->a:Lla/d;

    .line 74
    .line 75
    invoke-static {v6, v8}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 80
    .line 81
    invoke-interface {v8, v9}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    check-cast v9, Landroid/content/res/Resources;

    .line 86
    .line 87
    iget-object v0, v0, Lla/C;->b:Ljava/lang/String;

    .line 88
    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    move v0, v2

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    const/4 v0, 0x0

    .line 94
    :goto_1
    const v10, 0x1fd4f59a

    .line 95
    .line 96
    .line 97
    invoke-interface {v8, v10}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v8, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    invoke-interface {v8, v0}, Lz0/n;->c(Z)Z

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    or-int/2addr v10, v11

    .line 109
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    if-nez v10, :cond_4

    .line 114
    .line 115
    if-ne v11, v5, :cond_6

    .line 116
    .line 117
    :cond_4
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    const-string v11, "getString(...)"

    .line 122
    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    new-instance v12, LBa/C$d;

    .line 126
    .line 127
    const v0, 0x7f1407ab

    .line 128
    .line 129
    .line 130
    invoke-virtual {v9, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v13

    .line 134
    invoke-static {v13, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    new-instance v0, Lk8/b1;

    .line 138
    .line 139
    invoke-direct {v0, v4, v2}, Lk8/b1;-><init>(Loi/l;I)V

    .line 140
    .line 141
    .line 142
    new-instance v2, LCk/D;

    .line 143
    .line 144
    const/4 v4, 0x6

    .line 145
    invoke-direct {v2, v7, v4}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    const/4 v15, 0x0

    .line 149
    const/16 v18, 0x4

    .line 150
    .line 151
    const v14, 0x7f0805e2

    .line 152
    .line 153
    .line 154
    move-object/from16 v16, v0

    .line 155
    .line 156
    move-object/from16 v17, v2

    .line 157
    .line 158
    invoke-direct/range {v12 .. v18}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v10, v12}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    :cond_5
    new-instance v13, LBa/C$d;

    .line 165
    .line 166
    const v0, 0x7f1409a4

    .line 167
    .line 168
    .line 169
    invoke-virtual {v9, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v14

    .line 173
    invoke-static {v14, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v0, LK/b;

    .line 177
    .line 178
    invoke-direct {v0, v7, v1}, LK/b;-><init>(Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    const v15, 0x7f0804d5

    .line 182
    .line 183
    .line 184
    const/16 v19, 0xc

    .line 185
    .line 186
    const/16 v16, 0x0

    .line 187
    .line 188
    const/16 v17, 0x0

    .line 189
    .line 190
    move-object/from16 v18, v0

    .line 191
    .line 192
    invoke-direct/range {v13 .. v19}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v10, v13}, Lci/b;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    invoke-static {v10}, LBd/c;->d(Lci/b;)Lci/b;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    invoke-interface {v8, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_6
    move-object v4, v11

    .line 206
    check-cast v4, Ljava/util/List;

    .line 207
    .line 208
    invoke-interface {v8}, Lz0/n;->J()V

    .line 209
    .line 210
    .line 211
    invoke-interface {v8}, Lz0/n;->J()V

    .line 212
    .line 213
    .line 214
    const v0, 0x4f1f8361

    .line 215
    .line 216
    .line 217
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v8, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    if-nez v0, :cond_7

    .line 229
    .line 230
    if-ne v2, v5, :cond_8

    .line 231
    .line 232
    :cond_7
    new-instance v2, Lbb/b;

    .line 233
    .line 234
    invoke-direct {v2, v6, v1}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_8
    move-object v5, v2

    .line 241
    check-cast v5, Loi/a;

    .line 242
    .line 243
    invoke-interface {v8}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    const/16 v9, 0x6000

    .line 247
    .line 248
    const/16 v10, 0xc

    .line 249
    .line 250
    const/4 v6, 0x0

    .line 251
    const/4 v7, 0x0

    .line 252
    invoke-virtual/range {v3 .. v10}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 253
    .line 254
    .line 255
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    return-object v0
.end method
