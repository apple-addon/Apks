.class public final Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a\'\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a;\u0010\u0010\u001a\u00020\u00032\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a1\u0010\u0014\u001a\u00020\u00032\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "LV0/y;",
        "tint",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "ModalTopBar-3J-VO9M",
        "(JLoi/a;Lz0/n;II)V",
        "ModalTopBar",
        "LO0/i;",
        "modifier",
        "color",
        "LO1/f;",
        "padding",
        "content",
        "ModalTopBarButtonSurface-BazWgJc",
        "(LO0/i;JFLoi/p;Lz0/n;II)V",
        "ModalTopBarButtonSurface",
        "onClick",
        "CloseButton-3IgeMak",
        "(LO0/i;JLoi/a;Lz0/n;II)V",
        "CloseButton",
        "TopBarPreview",
        "(Lz0/n;I)V",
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
.method private static final CloseButton-3IgeMak(LO0/i;JLoi/a;Lz0/n;II)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "J",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move/from16 v5, p5

    .line 4
    .line 5
    const v0, 0x13187ea1

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p4

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v11

    .line 14
    and-int/lit8 v0, p6, 0x1

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    or-int/lit8 v1, v5, 0x6

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v1, v5, 0x6

    .line 22
    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {v11, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    :goto_0
    or-int/2addr v1, v5

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move v1, v5

    .line 37
    :goto_1
    and-int/lit8 v2, v5, 0x30

    .line 38
    .line 39
    if-nez v2, :cond_5

    .line 40
    .line 41
    and-int/lit8 v2, p6, 0x2

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    move-wide v2, p1

    .line 46
    invoke-virtual {v11, v2, v3}, Lz0/q;->f(J)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_4

    .line 51
    .line 52
    const/16 v6, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    move-wide v2, p1

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v6

    .line 59
    goto :goto_3

    .line 60
    :cond_5
    move-wide v2, p1

    .line 61
    :goto_3
    and-int/lit8 v6, p6, 0x4

    .line 62
    .line 63
    if-eqz v6, :cond_6

    .line 64
    .line 65
    or-int/lit16 v1, v1, 0x180

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v5, 0x180

    .line 69
    .line 70
    if-nez v6, :cond_8

    .line 71
    .line 72
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-eqz v6, :cond_7

    .line 77
    .line 78
    const/16 v6, 0x100

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v6, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v1, v6

    .line 84
    :cond_8
    :goto_5
    and-int/lit16 v1, v1, 0x93

    .line 85
    .line 86
    const/16 v6, 0x92

    .line 87
    .line 88
    if-ne v1, v6, :cond_a

    .line 89
    .line 90
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 95
    .line 96
    goto :goto_7

    .line 97
    :cond_9
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 98
    .line 99
    .line 100
    :goto_6
    move-object v1, p0

    .line 101
    goto :goto_a

    .line 102
    :cond_a
    :goto_7
    invoke-virtual {v11}, Lz0/q;->z0()V

    .line 103
    .line 104
    .line 105
    and-int/lit8 v1, v5, 0x1

    .line 106
    .line 107
    if-eqz v1, :cond_c

    .line 108
    .line 109
    invoke-virtual {v11}, Lz0/q;->g0()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_b

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_b
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 117
    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_c
    :goto_8
    if-eqz v0, :cond_d

    .line 121
    .line 122
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 123
    .line 124
    :cond_d
    and-int/lit8 v0, p6, 0x2

    .line 125
    .line 126
    if-eqz v0, :cond_e

    .line 127
    .line 128
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 129
    .line 130
    const/4 v1, 0x6

    .line 131
    invoke-virtual {v0, v11, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getFillPrimary-0d7_KjU()J

    .line 140
    .line 141
    .line 142
    move-result-wide v0

    .line 143
    move-wide v2, v0

    .line 144
    :cond_e
    :goto_9
    invoke-virtual {v11}, Lz0/q;->Z()V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->getPlatterSize-D9Ej5fM()F

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-static {p0, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;

    .line 158
    .line 159
    invoke-direct {v0, v4, v2, v3}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$CloseButton$1;-><init>(Loi/a;J)V

    .line 160
    .line 161
    .line 162
    const v1, 0x2a5dd301

    .line 163
    .line 164
    .line 165
    const/4 v7, 0x1

    .line 166
    invoke-static {v1, v7, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    const-wide/16 v7, 0x0

    .line 171
    .line 172
    const/4 v9, 0x0

    .line 173
    const/16 v12, 0xc00

    .line 174
    .line 175
    const/4 v13, 0x6

    .line 176
    invoke-static/range {v6 .. v13}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBarButtonSurface-BazWgJc(LO0/i;JFLoi/p;Lz0/n;II)V

    .line 177
    .line 178
    .line 179
    goto :goto_6

    .line 180
    :goto_a
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    if-eqz p0, :cond_f

    .line 185
    .line 186
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/F;

    .line 187
    .line 188
    move/from16 v6, p6

    .line 189
    .line 190
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/F;-><init>(LO0/i;JLoi/a;II)V

    .line 191
    .line 192
    .line 193
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 194
    .line 195
    :cond_f
    return-void
.end method

.method private static final CloseButton_3IgeMak$lambda$3(LO0/i;JLoi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move v6, p5

    .line 11
    move-object v4, p6

    .line 12
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->CloseButton-3IgeMak(LO0/i;JLoi/a;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static final ModalTopBar-3J-VO9M(JLoi/a;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "onDismissRequest"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x769f4081

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    and-int/lit8 p3, p4, 0x6

    .line 14
    .line 15
    if-nez p3, :cond_1

    .line 16
    .line 17
    and-int/lit8 p3, p5, 0x1

    .line 18
    .line 19
    if-nez p3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v5, p0, p1}, Lz0/q;->f(J)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x2

    .line 30
    :goto_0
    or-int/2addr p3, p4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move p3, p4

    .line 33
    :goto_1
    and-int/lit8 v0, p5, 0x2

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    or-int/lit8 p3, p3, 0x30

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_2
    and-int/lit8 v0, p4, 0x30

    .line 41
    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    const/16 v0, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    const/16 v0, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr p3, v0

    .line 56
    :cond_4
    :goto_3
    and-int/lit8 v0, p3, 0x13

    .line 57
    .line 58
    const/16 v1, 0x12

    .line 59
    .line 60
    if-ne v0, v1, :cond_6

    .line 61
    .line 62
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_5

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_5
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object p3, p2

    .line 73
    move-wide p1, p0

    .line 74
    goto/16 :goto_9

    .line 75
    .line 76
    :cond_6
    :goto_4
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 77
    .line 78
    .line 79
    and-int/lit8 v0, p4, 0x1

    .line 80
    .line 81
    if-eqz v0, :cond_9

    .line 82
    .line 83
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    goto :goto_6

    .line 90
    :cond_7
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 91
    .line 92
    .line 93
    and-int/lit8 v0, p5, 0x1

    .line 94
    .line 95
    if-eqz v0, :cond_8

    .line 96
    .line 97
    :goto_5
    and-int/lit8 p3, p3, -0xf

    .line 98
    .line 99
    :cond_8
    move-wide v2, p0

    .line 100
    goto :goto_7

    .line 101
    :cond_9
    :goto_6
    and-int/lit8 v0, p5, 0x1

    .line 102
    .line 103
    if-eqz v0, :cond_8

    .line 104
    .line 105
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 106
    .line 107
    const/4 p1, 0x6

    .line 108
    invoke-virtual {p0, v5, p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getTintColor-0d7_KjU()J

    .line 113
    .line 114
    .line 115
    move-result-wide p0

    .line 116
    goto :goto_5

    .line 117
    :goto_7
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 118
    .line 119
    .line 120
    sget-object p0, LO0/c$a;->o:LO0/e$a;

    .line 121
    .line 122
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 123
    .line 124
    const/high16 v0, 0x3f800000    # 1.0f

    .line 125
    .line 126
    invoke-static {p1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    sget-object v0, LS/e;->c:LS/e$l;

    .line 131
    .line 132
    const/16 v1, 0x30

    .line 133
    .line 134
    invoke-static {v0, p0, v5, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    iget-wide v0, v5, Lz0/q;->T:J

    .line 139
    .line 140
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {p1, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 153
    .line 154
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 158
    .line 159
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 160
    .line 161
    .line 162
    iget-boolean v6, v5, Lz0/q;->S:Z

    .line 163
    .line 164
    if-eqz v6, :cond_a

    .line 165
    .line 166
    invoke-virtual {v5, v4}, Lz0/q;->H(Loi/a;)V

    .line 167
    .line 168
    .line 169
    goto :goto_8

    .line 170
    :cond_a
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 171
    .line 172
    .line 173
    :goto_8
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 174
    .line 175
    invoke-static {p0, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 179
    .line 180
    invoke-static {v1, p0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 181
    .line 182
    .line 183
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 188
    .line 189
    invoke-static {v5, p0, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 190
    .line 191
    .line 192
    sget-object p0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 193
    .line 194
    invoke-static {v5, p0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 195
    .line 196
    .line 197
    sget-object p0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 198
    .line 199
    invoke-static {p1, p0, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 200
    .line 201
    .line 202
    shl-int/lit8 p0, p3, 0x3

    .line 203
    .line 204
    and-int/lit16 v6, p0, 0x3f0

    .line 205
    .line 206
    const/4 v7, 0x1

    .line 207
    const/4 v1, 0x0

    .line 208
    move-object v4, p2

    .line 209
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->CloseButton-3IgeMak(LO0/i;JLoi/a;Lz0/n;II)V

    .line 210
    .line 211
    .line 212
    move-object p3, v4

    .line 213
    const/4 p0, 0x1

    .line 214
    invoke-virtual {v5, p0}, Lz0/q;->Y(Z)V

    .line 215
    .line 216
    .line 217
    move-wide p1, v2

    .line 218
    :goto_9
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    if-eqz v0, :cond_b

    .line 223
    .line 224
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/components/E;

    .line 225
    .line 226
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/ui/components/E;-><init>(JLoi/a;II)V

    .line 227
    .line 228
    .line 229
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 230
    .line 231
    :cond_b
    return-void
.end method

.method public static final ModalTopBarButtonSurface-BazWgJc(LO0/i;JFLoi/p;Lz0/n;II)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "JF",
            "Loi/p<",
            "-",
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
    move-object/from16 v5, p4

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const-string v0, "content"

    .line 6
    .line 7
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, -0x4948bce6

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p5

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    and-int/lit8 v1, p7, 0x1

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    or-int/lit8 v2, v6, 0x6

    .line 24
    .line 25
    move v3, v2

    .line 26
    move-object/from16 v2, p0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v2, v6, 0x6

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    move-object/from16 v2, p0

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    const/4 v3, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v3, 0x2

    .line 44
    :goto_0
    or-int/2addr v3, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object/from16 v2, p0

    .line 47
    .line 48
    move v3, v6

    .line 49
    :goto_1
    and-int/lit8 v4, v6, 0x30

    .line 50
    .line 51
    if-nez v4, :cond_4

    .line 52
    .line 53
    and-int/lit8 v4, p7, 0x2

    .line 54
    .line 55
    move-wide/from16 v7, p1

    .line 56
    .line 57
    if-nez v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0, v7, v8}, Lz0/q;->f(J)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    const/16 v4, 0x20

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    const/16 v4, 0x10

    .line 69
    .line 70
    :goto_2
    or-int/2addr v3, v4

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    move-wide/from16 v7, p1

    .line 73
    .line 74
    :goto_3
    and-int/lit8 v4, p7, 0x4

    .line 75
    .line 76
    if-eqz v4, :cond_6

    .line 77
    .line 78
    or-int/lit16 v3, v3, 0x180

    .line 79
    .line 80
    :cond_5
    move/from16 v9, p3

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_6
    and-int/lit16 v9, v6, 0x180

    .line 84
    .line 85
    if-nez v9, :cond_5

    .line 86
    .line 87
    move/from16 v9, p3

    .line 88
    .line 89
    invoke-virtual {v0, v9}, Lz0/q;->d(F)Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_7

    .line 94
    .line 95
    const/16 v10, 0x100

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :cond_7
    const/16 v10, 0x80

    .line 99
    .line 100
    :goto_4
    or-int/2addr v3, v10

    .line 101
    :goto_5
    and-int/lit8 v10, p7, 0x8

    .line 102
    .line 103
    if-eqz v10, :cond_8

    .line 104
    .line 105
    or-int/lit16 v3, v3, 0xc00

    .line 106
    .line 107
    goto :goto_7

    .line 108
    :cond_8
    and-int/lit16 v10, v6, 0xc00

    .line 109
    .line 110
    if-nez v10, :cond_a

    .line 111
    .line 112
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-eqz v10, :cond_9

    .line 117
    .line 118
    const/16 v10, 0x800

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_9
    const/16 v10, 0x400

    .line 122
    .line 123
    :goto_6
    or-int/2addr v3, v10

    .line 124
    :cond_a
    :goto_7
    and-int/lit16 v10, v3, 0x493

    .line 125
    .line 126
    const/16 v11, 0x492

    .line 127
    .line 128
    if-ne v10, v11, :cond_c

    .line 129
    .line 130
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    if-nez v10, :cond_b

    .line 135
    .line 136
    goto :goto_8

    .line 137
    :cond_b
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 138
    .line 139
    .line 140
    move-object/from16 v17, v0

    .line 141
    .line 142
    move-object v1, v2

    .line 143
    move-wide v2, v7

    .line 144
    move v4, v9

    .line 145
    goto/16 :goto_c

    .line 146
    .line 147
    :cond_c
    :goto_8
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 148
    .line 149
    .line 150
    and-int/lit8 v10, v6, 0x1

    .line 151
    .line 152
    sget-object v11, LO0/i$a;->a:LO0/i$a;

    .line 153
    .line 154
    if-eqz v10, :cond_f

    .line 155
    .line 156
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    if-eqz v10, :cond_d

    .line 161
    .line 162
    goto :goto_a

    .line 163
    :cond_d
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 164
    .line 165
    .line 166
    and-int/lit8 v1, p7, 0x2

    .line 167
    .line 168
    if-eqz v1, :cond_e

    .line 169
    .line 170
    and-int/lit8 v3, v3, -0x71

    .line 171
    .line 172
    :cond_e
    move v1, v9

    .line 173
    :goto_9
    move-wide v9, v7

    .line 174
    goto :goto_b

    .line 175
    :cond_f
    :goto_a
    if-eqz v1, :cond_10

    .line 176
    .line 177
    move-object v2, v11

    .line 178
    :cond_10
    and-int/lit8 v1, p7, 0x2

    .line 179
    .line 180
    if-eqz v1, :cond_11

    .line 181
    .line 182
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 183
    .line 184
    const/4 v7, 0x6

    .line 185
    invoke-virtual {v1, v0, v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getMaterialFallbackColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;->getUltraThin-0d7_KjU()J

    .line 194
    .line 195
    .line 196
    move-result-wide v7

    .line 197
    and-int/lit8 v3, v3, -0x71

    .line 198
    .line 199
    :cond_11
    if-eqz v4, :cond_e

    .line 200
    .line 201
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    .line 202
    .line 203
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->getIconPadding-D9Ej5fM()F

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    goto :goto_9

    .line 208
    :goto_b
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 209
    .line 210
    .line 211
    invoke-static {v11, v1}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    sget-object v8, La0/h;->a:La0/g;

    .line 216
    .line 217
    invoke-static {v4, v8}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-interface {v4, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v7

    .line 225
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$ModalTopBarButtonSurface$1;

    .line 226
    .line 227
    invoke-direct {v4, v5}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt$ModalTopBarButtonSurface$1;-><init>(Loi/p;)V

    .line 228
    .line 229
    .line 230
    const v11, -0x6cae8b21

    .line 231
    .line 232
    .line 233
    const/4 v12, 0x1

    .line 234
    invoke-static {v11, v12, v4, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 235
    .line 236
    .line 237
    move-result-object v16

    .line 238
    shl-int/lit8 v3, v3, 0x3

    .line 239
    .line 240
    and-int/lit16 v3, v3, 0x380

    .line 241
    .line 242
    const/high16 v4, 0xc00000

    .line 243
    .line 244
    or-int v18, v3, v4

    .line 245
    .line 246
    const/4 v14, 0x0

    .line 247
    const/4 v15, 0x0

    .line 248
    const-wide/16 v11, 0x0

    .line 249
    .line 250
    const/4 v13, 0x0

    .line 251
    const/16 v19, 0x78

    .line 252
    .line 253
    move-object/from16 v17, v0

    .line 254
    .line 255
    invoke-static/range {v7 .. v19}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 256
    .line 257
    .line 258
    move v4, v1

    .line 259
    move-object v1, v2

    .line 260
    move-wide v2, v9

    .line 261
    :goto_c
    invoke-virtual/range {v17 .. v17}, Lz0/q;->a0()Lz0/S0;

    .line 262
    .line 263
    .line 264
    move-result-object v8

    .line 265
    if-eqz v8, :cond_12

    .line 266
    .line 267
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/D;

    .line 268
    .line 269
    move/from16 v7, p7

    .line 270
    .line 271
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/components/D;-><init>(LO0/i;JFLoi/p;II)V

    .line 272
    .line 273
    .line 274
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 275
    .line 276
    :cond_12
    return-void
.end method

.method private static final ModalTopBarButtonSurface_BazWgJc$lambda$2(LO0/i;JFLoi/p;IILz0/n;I)Lkotlin/Unit;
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
    move-wide v1, p1

    .line 9
    move v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBarButtonSurface-BazWgJc(LO0/i;JFLoi/p;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final ModalTopBar_3J_VO9M$lambda$1(JLoi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v4

    .line 7
    move-wide v0, p0

    .line 8
    move-object v2, p2

    .line 9
    move v5, p4

    .line 10
    move-object v3, p5

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBar-3J-VO9M(JLoi/a;Lz0/n;II)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public static final TopBarPreview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x66ea2559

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
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$ModalTopBarKt;->getLambda$-1700862869$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/K;

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/K;-><init>(II)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method private static final TopBarPreview$lambda$4(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->TopBarPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(JLoi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBar_3J_VO9M$lambda$1(JLoi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LO0/i;JLoi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->CloseButton_3IgeMak$lambda$3(LO0/i;JLoi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->TopBarPreview$lambda$4(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(LO0/i;JFLoi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBarButtonSurface_BazWgJc$lambda$2(LO0/i;JFLoi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
