.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$root$1$1$testView$1;
.super Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt;->TestLargeTitleFunctionality(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBarKt$TestLargeTitleFunctionality$root$1$1$testView$1",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;",
        "",
        "Render",
        "(Lz0/n;I)V",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;)V
    .locals 6

    .line 1
    const/4 v4, 0x7

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->getParent$AMSUIKit_release()Lz0/t0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 20
    .line 21
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public Render(Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v4, p1

    .line 2
    .line 3
    const v0, 0x66c87f4b

    .line 4
    .line 5
    .line 6
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 10
    .line 11
    invoke-static {v4}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-static {v0, v1, v2, v2}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const/16 v1, 0x64

    .line 21
    .line 22
    int-to-float v7, v1

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v6, 0x0

    .line 26
    const/16 v10, 0xd

    .line 27
    .line 28
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LS/e;->c:LS/e$l;

    .line 33
    .line 34
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-static {v2, v3, v4, v5}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v4}, Lz0/n;->m()J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-static {v1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 58
    .line 59
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 63
    .line 64
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    if-eqz v8, :cond_2

    .line 69
    .line 70
    invoke-interface {v4}, Lz0/n;->G()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_0

    .line 78
    .line 79
    invoke-interface {v4, v7}, Lz0/n;->H(Loi/a;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-interface {v4}, Lz0/n;->r()V

    .line 84
    .line 85
    .line 86
    :goto_0
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 87
    .line 88
    invoke-static {v2, v7, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 89
    .line 90
    .line 91
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 92
    .line 93
    invoke-static {v6, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 101
    .line 102
    invoke-static {v4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 103
    .line 104
    .line 105
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 106
    .line 107
    invoke-static {v4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 108
    .line 109
    .line 110
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 111
    .line 112
    invoke-static {v1, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    const v1, -0x63465420

    .line 116
    .line 117
    .line 118
    invoke-interface {v4, v1}, Lz0/n;->P(I)V

    .line 119
    .line 120
    .line 121
    :goto_1
    const/16 v1, 0x1e

    .line 122
    .line 123
    if-ge v5, v1, :cond_1

    .line 124
    .line 125
    new-instance v1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    const-string v2, "Item "

    .line 128
    .line 129
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    add-int/lit8 v2, v5, 0x1

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 142
    .line 143
    const/4 v5, 0x6

    .line 144
    invoke-virtual {v3, v4, v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    .line 153
    .line 154
    .line 155
    move-result-wide v5

    .line 156
    const/high16 v3, 0x3f800000    # 1.0f

    .line 157
    .line 158
    invoke-static {v0, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    const/16 v7, 0x10

    .line 163
    .line 164
    int-to-float v7, v7

    .line 165
    const/16 v8, 0xc

    .line 166
    .line 167
    int-to-float v8, v8

    .line 168
    invoke-static {v3, v7, v8}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const/16 v20, 0x0

    .line 173
    .line 174
    const/16 v22, 0x30

    .line 175
    .line 176
    move-object v7, v0

    .line 177
    move-object v0, v1

    .line 178
    move-object v1, v3

    .line 179
    move-wide/from16 v27, v5

    .line 180
    .line 181
    move v6, v2

    .line 182
    move-wide/from16 v2, v27

    .line 183
    .line 184
    const-wide/16 v4, 0x0

    .line 185
    .line 186
    move v8, v6

    .line 187
    const/4 v6, 0x0

    .line 188
    move-object v9, v7

    .line 189
    const/4 v7, 0x0

    .line 190
    move v10, v8

    .line 191
    const/4 v8, 0x0

    .line 192
    move-object v11, v9

    .line 193
    move v12, v10

    .line 194
    const-wide/16 v9, 0x0

    .line 195
    .line 196
    move-object v13, v11

    .line 197
    const/4 v11, 0x0

    .line 198
    move v14, v12

    .line 199
    const/4 v12, 0x0

    .line 200
    move-object v15, v13

    .line 201
    move/from16 v16, v14

    .line 202
    .line 203
    const-wide/16 v13, 0x0

    .line 204
    .line 205
    move-object/from16 v17, v15

    .line 206
    .line 207
    const/4 v15, 0x0

    .line 208
    move/from16 v18, v16

    .line 209
    .line 210
    const/16 v16, 0x0

    .line 211
    .line 212
    move-object/from16 v19, v17

    .line 213
    .line 214
    const/16 v17, 0x0

    .line 215
    .line 216
    move/from16 v21, v18

    .line 217
    .line 218
    const/16 v18, 0x0

    .line 219
    .line 220
    move-object/from16 v23, v19

    .line 221
    .line 222
    const/16 v19, 0x0

    .line 223
    .line 224
    move-object/from16 v24, v23

    .line 225
    .line 226
    const/16 v23, 0x0

    .line 227
    .line 228
    move-object/from16 v25, v24

    .line 229
    .line 230
    const v24, 0x3fff8

    .line 231
    .line 232
    .line 233
    move/from16 v26, v21

    .line 234
    .line 235
    move-object/from16 v21, p1

    .line 236
    .line 237
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 238
    .line 239
    .line 240
    const/4 v1, 0x0

    .line 241
    const-wide/16 v2, 0x0

    .line 242
    .line 243
    const/4 v0, 0x0

    .line 244
    const/4 v5, 0x0

    .line 245
    const/4 v6, 0x7

    .line 246
    move-object/from16 v4, p1

    .line 247
    .line 248
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 249
    .line 250
    .line 251
    move-object/from16 v0, v25

    .line 252
    .line 253
    move/from16 v5, v26

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_1
    invoke-interface {v4}, Lz0/n;->J()V

    .line 258
    .line 259
    .line 260
    and-int/lit8 v0, p2, 0xe

    .line 261
    .line 262
    move-object/from16 v1, p0

    .line 263
    .line 264
    invoke-virtual {v1, v4, v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;->RenderSubViews(Lz0/n;I)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v4}, Lz0/n;->u()V

    .line 268
    .line 269
    .line 270
    invoke-interface {v4}, Lz0/n;->J()V

    .line 271
    .line 272
    .line 273
    return-void

    .line 274
    :cond_2
    invoke-static {}, LNj/K;->g()V

    .line 275
    .line 276
    .line 277
    const/4 v0, 0x0

    .line 278
    throw v0
.end method
