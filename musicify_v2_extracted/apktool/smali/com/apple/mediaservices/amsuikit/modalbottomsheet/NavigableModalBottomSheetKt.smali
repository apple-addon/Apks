.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a{\u0010\r\u001a\u00020\u0006\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082$\u0010\u000c\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\nH\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001aa\u0010\u0017\u001a\u00020\u0006\"\u000e\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00028\u00002\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u00020\u0006\"\u000e\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0013\u001a\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0015H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u0015\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006!\u00b2\u0006\u000e\u0010\u001f\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010 \u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "PageState",
        "R",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;",
        "state",
        "Lkotlin/Function0;",
        "onModalDismiss",
        "",
        "onClose",
        "LO0/i;",
        "modifier",
        "Lkotlin/Function2;",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope;",
        "pageView",
        "NavigableModalBottomSheet",
        "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V",
        "",
        "LI/b0;",
        "",
        "sheetState",
        "currentPage",
        "onBackPressed",
        "Lkotlin/Function1;",
        "pageContent",
        "ModalBottomSheetNavigation",
        "(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V",
        "NavigationSheet",
        "(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V",
        "makeSheetState",
        "(Lz0/n;I)LI/b0;",
        "NavigableModalBottomSheetPreview",
        "(Lz0/n;I)V",
        "initialState",
        "isDone",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final ModalBottomSheetNavigation(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<PageState::",
            "Ljava/lang/Comparable<",
            "-TPageState;>;>(",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;TPageState;",
            "LO0/i;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "sheetState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currentPage"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onBackPressed"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pageContent"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x6303883d

    .line 22
    .line 23
    .line 24
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    and-int/lit8 p5, p7, 0x1

    .line 29
    .line 30
    if-eqz p5, :cond_0

    .line 31
    .line 32
    or-int/lit8 p5, p6, 0x6

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_0
    and-int/lit8 p5, p6, 0x6

    .line 36
    .line 37
    if-nez p5, :cond_3

    .line 38
    .line 39
    and-int/lit8 p5, p6, 0x8

    .line 40
    .line 41
    if-nez p5, :cond_1

    .line 42
    .line 43
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p5

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p5

    .line 52
    :goto_0
    if-eqz p5, :cond_2

    .line 53
    .line 54
    const/4 p5, 0x4

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/4 p5, 0x2

    .line 57
    :goto_1
    or-int/2addr p5, p6

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    move p5, p6

    .line 60
    :goto_2
    and-int/lit8 v0, p7, 0x2

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    or-int/lit8 p5, p5, 0x30

    .line 65
    .line 66
    goto :goto_5

    .line 67
    :cond_4
    and-int/lit8 v0, p6, 0x30

    .line 68
    .line 69
    if-nez v0, :cond_7

    .line 70
    .line 71
    and-int/lit8 v0, p6, 0x40

    .line 72
    .line 73
    if-nez v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    goto :goto_3

    .line 80
    :cond_5
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    :goto_3
    if-eqz v0, :cond_6

    .line 85
    .line 86
    const/16 v0, 0x20

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/16 v0, 0x10

    .line 90
    .line 91
    :goto_4
    or-int/2addr p5, v0

    .line 92
    :cond_7
    :goto_5
    and-int/lit8 v0, p7, 0x4

    .line 93
    .line 94
    if-eqz v0, :cond_8

    .line 95
    .line 96
    or-int/lit16 p5, p5, 0x180

    .line 97
    .line 98
    goto :goto_7

    .line 99
    :cond_8
    and-int/lit16 v1, p6, 0x180

    .line 100
    .line 101
    if-nez v1, :cond_a

    .line 102
    .line 103
    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_9

    .line 108
    .line 109
    const/16 v1, 0x100

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_9
    const/16 v1, 0x80

    .line 113
    .line 114
    :goto_6
    or-int/2addr p5, v1

    .line 115
    :cond_a
    :goto_7
    and-int/lit8 v1, p7, 0x8

    .line 116
    .line 117
    const/16 v2, 0x800

    .line 118
    .line 119
    if-eqz v1, :cond_b

    .line 120
    .line 121
    or-int/lit16 p5, p5, 0xc00

    .line 122
    .line 123
    goto :goto_9

    .line 124
    :cond_b
    and-int/lit16 v1, p6, 0xc00

    .line 125
    .line 126
    if-nez v1, :cond_d

    .line 127
    .line 128
    invoke-virtual {v5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_c

    .line 133
    .line 134
    move v1, v2

    .line 135
    goto :goto_8

    .line 136
    :cond_c
    const/16 v1, 0x400

    .line 137
    .line 138
    :goto_8
    or-int/2addr p5, v1

    .line 139
    :cond_d
    :goto_9
    and-int/lit8 v1, p7, 0x10

    .line 140
    .line 141
    if-eqz v1, :cond_e

    .line 142
    .line 143
    or-int/lit16 p5, p5, 0x6000

    .line 144
    .line 145
    goto :goto_b

    .line 146
    :cond_e
    and-int/lit16 v1, p6, 0x6000

    .line 147
    .line 148
    if-nez v1, :cond_10

    .line 149
    .line 150
    invoke-virtual {v5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_f

    .line 155
    .line 156
    const/16 v1, 0x4000

    .line 157
    .line 158
    goto :goto_a

    .line 159
    :cond_f
    const/16 v1, 0x2000

    .line 160
    .line 161
    :goto_a
    or-int/2addr p5, v1

    .line 162
    :cond_10
    :goto_b
    and-int/lit16 v1, p5, 0x2493

    .line 163
    .line 164
    const/16 v3, 0x2492

    .line 165
    .line 166
    if-ne v1, v3, :cond_12

    .line 167
    .line 168
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_11

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_11
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 176
    .line 177
    .line 178
    move-object v1, p0

    .line 179
    goto :goto_e

    .line 180
    :cond_12
    :goto_c
    if-eqz v0, :cond_13

    .line 181
    .line 182
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 183
    .line 184
    :cond_13
    move-object v3, p2

    .line 185
    const p2, 0x4c5de2

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5, p2}, Lz0/q;->P(I)V

    .line 189
    .line 190
    .line 191
    and-int/lit16 p2, p5, 0x1c00

    .line 192
    .line 193
    const/4 v0, 0x0

    .line 194
    const/4 v1, 0x1

    .line 195
    if-ne p2, v2, :cond_14

    .line 196
    .line 197
    move p2, v1

    .line 198
    goto :goto_d

    .line 199
    :cond_14
    move p2, v0

    .line 200
    :goto_d
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    if-nez p2, :cond_15

    .line 205
    .line 206
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 207
    .line 208
    if-ne v2, p2, :cond_16

    .line 209
    .line 210
    :cond_15
    new-instance v2, Lcb/t0;

    .line 211
    .line 212
    const/4 p2, 0x1

    .line 213
    invoke-direct {v2, p2, p3}, Lcb/t0;-><init>(ILoi/a;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_16
    check-cast v2, Loi/a;

    .line 220
    .line 221
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    new-instance p2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;

    .line 225
    .line 226
    invoke-direct {p2, p1, p5, p4}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$ModalBottomSheetNavigation$2;-><init>(Ljava/lang/Comparable;ILoi/q;)V

    .line 227
    .line 228
    .line 229
    const v0, 0x701d5c63

    .line 230
    .line 231
    .line 232
    invoke-static {v0, v1, p2, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    and-int/lit8 p2, p5, 0xe

    .line 237
    .line 238
    const/16 v0, 0xc00

    .line 239
    .line 240
    or-int/2addr p2, v0

    .line 241
    and-int/lit16 p5, p5, 0x380

    .line 242
    .line 243
    or-int v6, p2, p5

    .line 244
    .line 245
    const/4 v7, 0x0

    .line 246
    move-object v1, p0

    .line 247
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->BottomSheet(LI/b0;Loi/a;LO0/i;Loi/p;Lz0/n;II)V

    .line 248
    .line 249
    .line 250
    move-object p2, v3

    .line 251
    :goto_e
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-eqz v0, :cond_17

    .line 256
    .line 257
    new-instance p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/k;

    .line 258
    .line 259
    move-object p5, p4

    .line 260
    move-object p4, p3

    .line 261
    move-object p3, p2

    .line 262
    move-object p2, p1

    .line 263
    move-object p1, v1

    .line 264
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/k;-><init>(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;II)V

    .line 265
    .line 266
    .line 267
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 268
    .line 269
    :cond_17
    return-void
.end method

.method private static final ModalBottomSheetNavigation$lambda$3$lambda$2(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final ModalBottomSheetNavigation$lambda$4(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 8

    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->ModalBottomSheetNavigation(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method public static final NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<PageState:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState<",
            "TPageState;TR;>;",
            "Loi/a<",
            "+TR;>;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "Loi/r<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetScope<",
            "TPageState;TR;>;-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onModalDismiss"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onClose"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "pageView"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x3552636b

    .line 22
    .line 23
    .line 24
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    and-int/lit8 v0, p7, 0x1

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    or-int/lit8 v0, p6, 0x6

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    and-int/lit8 v0, p6, 0x6

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v0, 0x2

    .line 48
    :goto_0
    or-int/2addr v0, p6

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v0, p6

    .line 51
    :goto_1
    and-int/lit8 v1, p7, 0x2

    .line 52
    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    or-int/lit8 v0, v0, 0x30

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_3
    and-int/lit8 v1, p6, 0x30

    .line 59
    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    const/16 v1, 0x20

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const/16 v1, 0x10

    .line 72
    .line 73
    :goto_2
    or-int/2addr v0, v1

    .line 74
    :cond_5
    :goto_3
    and-int/lit8 v1, p7, 0x4

    .line 75
    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    or-int/lit16 v0, v0, 0x180

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_6
    and-int/lit16 v1, p6, 0x180

    .line 82
    .line 83
    if-nez v1, :cond_8

    .line 84
    .line 85
    invoke-virtual {p5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_7

    .line 90
    .line 91
    const/16 v1, 0x100

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_7
    const/16 v1, 0x80

    .line 95
    .line 96
    :goto_4
    or-int/2addr v0, v1

    .line 97
    :cond_8
    :goto_5
    and-int/lit8 v1, p7, 0x8

    .line 98
    .line 99
    if-eqz v1, :cond_9

    .line 100
    .line 101
    or-int/lit16 v0, v0, 0xc00

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_9
    and-int/lit16 v2, p6, 0xc00

    .line 105
    .line 106
    if-nez v2, :cond_b

    .line 107
    .line 108
    invoke-virtual {p5, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_a

    .line 113
    .line 114
    const/16 v2, 0x800

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_a
    const/16 v2, 0x400

    .line 118
    .line 119
    :goto_6
    or-int/2addr v0, v2

    .line 120
    :cond_b
    :goto_7
    and-int/lit8 v2, p7, 0x10

    .line 121
    .line 122
    if-eqz v2, :cond_c

    .line 123
    .line 124
    or-int/lit16 v0, v0, 0x6000

    .line 125
    .line 126
    goto :goto_9

    .line 127
    :cond_c
    and-int/lit16 v2, p6, 0x6000

    .line 128
    .line 129
    if-nez v2, :cond_e

    .line 130
    .line 131
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_d

    .line 136
    .line 137
    const/16 v2, 0x4000

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_d
    const/16 v2, 0x2000

    .line 141
    .line 142
    :goto_8
    or-int/2addr v0, v2

    .line 143
    :cond_e
    :goto_9
    and-int/lit16 v0, v0, 0x2493

    .line 144
    .line 145
    const/16 v2, 0x2492

    .line 146
    .line 147
    if-ne v0, v2, :cond_10

    .line 148
    .line 149
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-nez v0, :cond_f

    .line 154
    .line 155
    goto :goto_a

    .line 156
    :cond_f
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 157
    .line 158
    .line 159
    move-object v4, p3

    .line 160
    goto :goto_b

    .line 161
    :cond_10
    :goto_a
    if-eqz v1, :cond_11

    .line 162
    .line 163
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 164
    .line 165
    :cond_11
    move-object v4, p3

    .line 166
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;->getModals()Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object p3

    .line 170
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 171
    .line 172
    .line 173
    move-result p3

    .line 174
    if-eqz p3, :cond_12

    .line 175
    .line 176
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 177
    .line 178
    .line 179
    move-result-object p3

    .line 180
    if-eqz p3, :cond_13

    .line 181
    .line 182
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;

    .line 183
    .line 184
    move-object v1, p0

    .line 185
    move-object v2, p1

    .line 186
    move-object v3, p2

    .line 187
    move-object v5, p4

    .line 188
    move v6, p6

    .line 189
    move v7, p7

    .line 190
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/h;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;II)V

    .line 191
    .line 192
    .line 193
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 194
    .line 195
    return-void

    .line 196
    :cond_12
    const/4 p3, 0x0

    .line 197
    invoke-static {p5, p3}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->makeSheetState(Lz0/n;I)LI/b0;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;

    .line 202
    .line 203
    move-object v1, p0

    .line 204
    move-object v5, p1

    .line 205
    move-object v3, p2

    .line 206
    move-object v6, p4

    .line 207
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheet$2;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;LI/b0;Loi/a;LO0/i;Loi/a;Loi/r;)V

    .line 208
    .line 209
    .line 210
    const p3, 0xd4a353f

    .line 211
    .line 212
    .line 213
    const/4 v1, 0x1

    .line 214
    invoke-static {p3, v1, v0, p5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 215
    .line 216
    .line 217
    move-result-object p3

    .line 218
    const/16 v0, 0x30

    .line 219
    .line 220
    invoke-static {v2, p3, p5, v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->ModalDialogForBottomSheet(LI/b0;Loi/p;Lz0/n;I)V

    .line 221
    .line 222
    .line 223
    :goto_b
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    if-eqz p3, :cond_13

    .line 228
    .line 229
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/i;

    .line 230
    .line 231
    move-object v1, p0

    .line 232
    move-object v2, p1

    .line 233
    move-object v3, p2

    .line 234
    move-object v5, p4

    .line 235
    move v6, p6

    .line 236
    move v7, p7

    .line 237
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/i;-><init>(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;II)V

    .line 238
    .line 239
    .line 240
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 241
    .line 242
    :cond_13
    return-void
.end method

.method private static final NavigableModalBottomSheet$lambda$0(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;
    .locals 8

    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final NavigableModalBottomSheet$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;
    .locals 8

    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 2
    .line 3
    invoke-static {p5}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final NavigableModalBottomSheetPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x6ed2544d

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1;

    .line 22
    .line 23
    const v0, 0x12c8cc11

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v0, v1, p0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/high16 v10, 0xc00000

    .line 38
    .line 39
    const/16 v11, 0x7f

    .line 40
    .line 41
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/j;

    .line 51
    .line 52
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/j;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method private static final NavigableModalBottomSheetPreview$lambda$15(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheetPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final NavigationSheet(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<PageState::",
            "Ljava/lang/Comparable<",
            "-TPageState;>;>(TPageState;",
            "Loi/q<",
            "-TPageState;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "currentPage"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pageContent"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x1fecd736

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    and-int/lit8 p2, p3, 0x6

    .line 19
    .line 20
    if-nez p2, :cond_2

    .line 21
    .line 22
    and-int/lit8 p2, p3, 0x8

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    :goto_0
    if-eqz p2, :cond_1

    .line 36
    .line 37
    const/4 p2, 0x4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p2, 0x2

    .line 40
    :goto_1
    or-int/2addr p2, p3

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move p2, p3

    .line 43
    :goto_2
    and-int/lit8 v0, p3, 0x30

    .line 44
    .line 45
    if-nez v0, :cond_4

    .line 46
    .line 47
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    const/16 v0, 0x20

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/16 v0, 0x10

    .line 57
    .line 58
    :goto_3
    or-int/2addr p2, v0

    .line 59
    :cond_4
    and-int/lit8 v0, p2, 0x13

    .line 60
    .line 61
    const/16 v1, 0x12

    .line 62
    .line 63
    if-ne v0, v1, :cond_6

    .line 64
    .line 65
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    move-object v1, p0

    .line 76
    goto :goto_5

    .line 77
    :cond_6
    :goto_4
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 78
    .line 79
    const/high16 v1, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-static {v0, v1}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    const v0, 0x6e3c21fe

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, v0}, Lz0/q;->P(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 96
    .line 97
    if-ne v0, v1, :cond_7

    .line 98
    .line 99
    new-instance v0, LQ7/c;

    .line 100
    .line 101
    const/4 v1, 0x1

    .line 102
    invoke-direct {v0, v1}, LQ7/c;-><init>(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    move-object v3, v0

    .line 109
    check-cast v3, Loi/p;

    .line 110
    .line 111
    const/4 v0, 0x0

    .line 112
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 113
    .line 114
    .line 115
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigationSheet$2;

    .line 116
    .line 117
    invoke-direct {v0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$NavigationSheet$2;-><init>(Loi/q;I)V

    .line 118
    .line 119
    .line 120
    const v1, 0x15e5f166

    .line 121
    .line 122
    .line 123
    const/4 v4, 0x1

    .line 124
    invoke-static {v1, v4, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    and-int/lit8 v0, p2, 0x8

    .line 129
    .line 130
    or-int/lit16 v0, v0, 0x61b0

    .line 131
    .line 132
    and-int/lit8 p2, p2, 0xe

    .line 133
    .line 134
    or-int v7, v0, p2

    .line 135
    .line 136
    const/16 v8, 0x8

    .line 137
    .line 138
    const/4 v4, 0x0

    .line 139
    move-object v1, p0

    .line 140
    invoke-static/range {v1 .. v8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimatedPageContentKt;->AnimatedPageContent(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V

    .line 141
    .line 142
    .line 143
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    if-eqz p0, :cond_8

    .line 148
    .line 149
    new-instance p2, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/l;

    .line 150
    .line 151
    const/4 v0, 0x0

    .line 152
    invoke-direct {p2, p3, v0, v1, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 156
    .line 157
    :cond_8
    return-void
.end method

.method private static final NavigationSheet$lambda$6$lambda$5(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
    .locals 1

    .line 1
    const-string v0, "initialState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetState"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-gez p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;->INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;

    .line 21
    .line 22
    return-object p0
.end method

.method private static final NavigationSheet$lambda$7(Ljava/lang/Comparable;Loi/q;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigationSheet(Ljava/lang/Comparable;Loi/q;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->makeSheetState$lambda$9$lambda$8()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$makeSheetState$lambda$11(Lz0/t0;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->makeSheetState$lambda$11(Lz0/t0;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->ModalBottomSheetNavigation$lambda$4(LI/b0;Ljava/lang/Comparable;LO0/i;Loi/a;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/Comparable;Loi/q;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigationSheet$lambda$7(Ljava/lang/Comparable;Loi/q;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet$lambda$0(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheet$lambda$1(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Loi/a;Loi/a;LO0/i;Loi/r;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigableModalBottomSheetPreview$lambda$15(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->NavigationSheet$lambda$6$lambda$5(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->ModalBottomSheetNavigation$lambda$3$lambda$2(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final makeSheetState(Lz0/n;I)LI/b0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/n;",
            "I)",
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    const p1, -0x602db3c7

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    new-array p1, p1, [Ljava/lang/Object;

    .line 9
    .line 10
    const v0, 0x6e3c21fe

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 21
    .line 22
    if-ne v1, v2, :cond_0

    .line 23
    .line 24
    new-instance v1, LV/b0;

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v1, v3}, LV/b0;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    check-cast v1, Loi/a;

    .line 34
    .line 35
    invoke-interface {p0}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    const/16 v3, 0x30

    .line 39
    .line 40
    invoke-static {p1, v1, p0, v3}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lz0/t0;

    .line 45
    .line 46
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-ne v0, v2, :cond_1

    .line 54
    .line 55
    new-instance v0, LI/b0;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt;->makeSheetState$lambda$10(Lz0/t0;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-direct {v0, v1}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, LI/b0;->I(Ljava/lang/Boolean;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p0, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    check-cast v0, LI/b0;

    .line 77
    .line 78
    invoke-interface {p0}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    iget-object v1, v0, LI/b0;->c:Lz0/C0;

    .line 82
    .line 83
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const v3, -0x615d173a

    .line 88
    .line 89
    .line 90
    invoke-interface {p0, v3}, Lz0/n;->P(I)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p0, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-interface {p0, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    or-int/2addr v3, v4

    .line 102
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    if-nez v3, :cond_2

    .line 107
    .line 108
    if-ne v4, v2, :cond_3

    .line 109
    .line 110
    :cond_2
    new-instance v4, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$makeSheetState$1$1;

    .line 111
    .line 112
    const/4 v2, 0x0

    .line 113
    invoke-direct {v4, v0, p1, v2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/NavigableModalBottomSheetKt$makeSheetState$1$1;-><init>(LI/b0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p0, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_3
    check-cast v4, Loi/p;

    .line 120
    .line 121
    invoke-interface {p0}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    invoke-static {v1, v4, p0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p0}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    return-object v0
.end method

.method private static final makeSheetState$lambda$10(Lz0/t0;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final makeSheetState$lambda$11(Lz0/t0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static final makeSheetState$lambda$9$lambda$8()Lz0/t0;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
