.class public final Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$FlowScaffold"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget v1, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 43
    .line 44
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->y1()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const-string v4, ""

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    const v3, 0x7e9ac779

    .line 55
    .line 56
    .line 57
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->x1()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-nez v3, :cond_2

    .line 65
    .line 66
    move-object v3, v4

    .line 67
    :cond_2
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const v5, 0x7f14017d

    .line 72
    .line 73
    .line 74
    invoke-static {v5, v3, v2}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v2}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    const v3, 0x7e9cbb1b

    .line 83
    .line 84
    .line 85
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    if-eqz v3, :cond_4

    .line 93
    .line 94
    const-string v5, "key_intent_contact_display_name"

    .line 95
    .line 96
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    if-nez v3, :cond_5

    .line 101
    .line 102
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->x1()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    :cond_5
    if-nez v3, :cond_6

    .line 107
    .line 108
    move-object v3, v4

    .line 109
    :cond_6
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    const v5, 0x7f1404a7

    .line 114
    .line 115
    .line 116
    invoke-static {v5, v3, v2}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-interface {v2}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    :goto_1
    const/4 v5, 0x0

    .line 124
    const/4 v6, 0x0

    .line 125
    invoke-static {v5, v6, v3, v2}, La9/u;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 129
    .line 130
    const v5, 0x7f0700e6

    .line 131
    .line 132
    .line 133
    invoke-static {v2, v5}, LE1/M;->f(Lz0/n;I)F

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    const v7, 0x7f07050d

    .line 138
    .line 139
    .line 140
    invoke-static {v2, v7}, LE1/M;->f(Lz0/n;I)F

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    invoke-static {v3, v5, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->x1()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    if-nez v5, :cond_7

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    move-object v4, v5

    .line 156
    :goto_2
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 157
    .line 158
    invoke-interface {v2, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    check-cast v5, Lbc/g;

    .line 163
    .line 164
    iget-object v5, v5, Lbc/g;->n:Lg8/a;

    .line 165
    .line 166
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 167
    .line 168
    .line 169
    move-result-object v22

    .line 170
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 171
    .line 172
    invoke-interface {v2, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    check-cast v5, Lbc/a;

    .line 177
    .line 178
    iget-wide v7, v5, Lbc/a;->z:J

    .line 179
    .line 180
    const/16 v25, 0x0

    .line 181
    .line 182
    const v26, 0x1fff8

    .line 183
    .line 184
    .line 185
    move-object v5, v6

    .line 186
    move-wide v8, v7

    .line 187
    const-wide/16 v6, 0x0

    .line 188
    .line 189
    move-object/from16 v23, v2

    .line 190
    .line 191
    move-object v2, v4

    .line 192
    move-wide/from16 v28, v8

    .line 193
    .line 194
    move-object v9, v5

    .line 195
    move-wide/from16 v4, v28

    .line 196
    .line 197
    const/4 v8, 0x0

    .line 198
    move-object v10, v9

    .line 199
    const/4 v9, 0x0

    .line 200
    move-object v11, v10

    .line 201
    const/4 v10, 0x0

    .line 202
    move-object v13, v11

    .line 203
    const-wide/16 v11, 0x0

    .line 204
    .line 205
    move-object v14, v13

    .line 206
    const/4 v13, 0x0

    .line 207
    move-object v15, v14

    .line 208
    const/4 v14, 0x0

    .line 209
    move-object/from16 v17, v15

    .line 210
    .line 211
    const-wide/16 v15, 0x0

    .line 212
    .line 213
    move-object/from16 v18, v17

    .line 214
    .line 215
    const/16 v17, 0x0

    .line 216
    .line 217
    move-object/from16 v19, v18

    .line 218
    .line 219
    const/16 v18, 0x0

    .line 220
    .line 221
    move-object/from16 v20, v19

    .line 222
    .line 223
    const/16 v19, 0x0

    .line 224
    .line 225
    move-object/from16 v21, v20

    .line 226
    .line 227
    const/16 v20, 0x0

    .line 228
    .line 229
    move-object/from16 v24, v21

    .line 230
    .line 231
    const/16 v21, 0x0

    .line 232
    .line 233
    move-object/from16 v27, v24

    .line 234
    .line 235
    const/16 v24, 0x0

    .line 236
    .line 237
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 238
    .line 239
    .line 240
    move-object/from16 v2, v23

    .line 241
    .line 242
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->y1()Z

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    if-nez v3, :cond_8

    .line 247
    .line 248
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/l;

    .line 249
    .line 250
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment$a;->b:Lz0/t0;

    .line 251
    .line 252
    invoke-direct {v3, v1, v0}, Lcom/apple/android/music/icloud2/fragment/l;-><init>(Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;Lz0/t0;)V

    .line 253
    .line 254
    .line 255
    const v0, -0x2962dbba

    .line 256
    .line 257
    .line 258
    const/4 v1, 0x1

    .line 259
    invoke-static {v0, v1, v3, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    const/16 v3, 0x30

    .line 264
    .line 265
    const/4 v5, 0x0

    .line 266
    invoke-static {v5, v0, v2, v3, v1}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 267
    .line 268
    .line 269
    :cond_8
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 270
    .line 271
    return-object v0
.end method
