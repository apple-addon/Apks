.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0004\u00a8\u0006\u0006"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "PrivacyBottomSheetTopBar",
        "(Loi/a;Lz0/n;I)V",
        "xButton",
        "onboardingkit-ui_tvRelease"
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
.method public static final PrivacyBottomSheetTopBar(Loi/a;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onDismissRequest"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x26981ab6

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    and-int/lit8 v0, p2, 0x6

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, v1

    .line 27
    :goto_0
    or-int/2addr v0, p2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, p2

    .line 30
    :goto_1
    and-int/lit8 v2, v0, 0x3

    .line 31
    .line 32
    if-ne v2, v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    goto :goto_4

    .line 45
    :cond_3
    :goto_2
    sget-object v1, LO0/c$a;->o:LO0/e$a;

    .line 46
    .line 47
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 48
    .line 49
    const/4 v3, 0x6

    .line 50
    int-to-float v3, v3

    .line 51
    const/16 v4, 0xd

    .line 52
    .line 53
    int-to-float v4, v4

    .line 54
    invoke-static {v2, v4, v3}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const/high16 v3, 0x3f800000    # 1.0f

    .line 59
    .line 60
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    sget-object v3, LS/e;->c:LS/e$l;

    .line 65
    .line 66
    const/16 v4, 0x30

    .line 67
    .line 68
    invoke-static {v3, v1, p1, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-wide v3, p1, Lz0/q;->T:J

    .line 73
    .line 74
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 87
    .line 88
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 92
    .line 93
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 94
    .line 95
    .line 96
    iget-boolean v6, p1, Lz0/q;->S:Z

    .line 97
    .line 98
    if-eqz v6, :cond_4

    .line 99
    .line 100
    invoke-virtual {p1, v5}, Lz0/q;->H(Loi/a;)V

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 105
    .line 106
    .line 107
    :goto_3
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 108
    .line 109
    invoke-static {v1, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 110
    .line 111
    .line 112
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 113
    .line 114
    invoke-static {v4, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 122
    .line 123
    invoke-static {p1, v1, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 124
    .line 125
    .line 126
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 127
    .line 128
    invoke-static {p1, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 132
    .line 133
    invoke-static {v2, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 134
    .line 135
    .line 136
    and-int/lit8 v0, v0, 0xe

    .line 137
    .line 138
    invoke-static {p0, p1, v0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->xButton(Loi/a;Lz0/n;I)V

    .line 139
    .line 140
    .line 141
    const/4 v0, 0x1

    .line 142
    invoke-virtual {p1, v0}, Lz0/q;->Y(Z)V

    .line 143
    .line 144
    .line 145
    :goto_4
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-eqz p1, :cond_5

    .line 150
    .line 151
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;

    .line 152
    .line 153
    const/4 v1, 0x1

    .line 154
    invoke-direct {v0, p2, v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/V0;-><init>(IILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 158
    .line 159
    :cond_5
    return-void
.end method

.method private static final PrivacyBottomSheetTopBar$lambda$1(Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->PrivacyBottomSheetTopBar(Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(JLX0/e;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->xButton$lambda$5$lambda$4$lambda$3(JLX0/e;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->PrivacyBottomSheetTopBar$lambda$1(Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->xButton$lambda$6(Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final xButton(Loi/a;Lz0/n;I)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    move/from16 v7, p2

    .line 4
    .line 5
    const v0, 0x302ca8e6

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v15

    .line 14
    and-int/lit8 v0, v7, 0x6

    .line 15
    .line 16
    const/4 v1, 0x4

    .line 17
    const/4 v2, 0x2

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v15, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    move v0, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v2

    .line 29
    :goto_0
    or-int/2addr v0, v7

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v7

    .line 32
    :goto_1
    and-int/lit8 v0, v0, 0x3

    .line 33
    .line 34
    if-ne v0, v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v15}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v15}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    :goto_2
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 49
    .line 50
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 51
    .line 52
    const/4 v0, 0x7

    .line 53
    int-to-float v11, v0

    .line 54
    const/4 v10, 0x0

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v14, 0x5

    .line 57
    move v13, v11

    .line 58
    invoke-static/range {v9 .. v14}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const v2, 0x6e3c21fe

    .line 63
    .line 64
    .line 65
    invoke-virtual {v15, v2}, Lz0/q;->P(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-ne v2, v10, :cond_4

    .line 75
    .line 76
    invoke-static {v15}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_4
    check-cast v2, LQ/k;

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    invoke-virtual {v15, v11}, Lz0/q;->Y(Z)V

    .line 84
    .line 85
    .line 86
    const/16 v3, 0x14

    .line 87
    .line 88
    int-to-float v3, v3

    .line 89
    const-wide/16 v12, 0x0

    .line 90
    .line 91
    invoke-static {v3, v1, v12, v13, v11}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const/4 v3, 0x0

    .line 96
    const/4 v4, 0x0

    .line 97
    const/16 v6, 0x1c

    .line 98
    .line 99
    move-object/from16 v18, v2

    .line 100
    .line 101
    move-object v2, v1

    .line 102
    move-object/from16 v1, v18

    .line 103
    .line 104
    invoke-static/range {v0 .. v6}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v8, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget-wide v2, v15, Lz0/q;->T:J

    .line 113
    .line 114
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-static {v0, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 127
    .line 128
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 132
    .line 133
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 134
    .line 135
    .line 136
    iget-boolean v6, v15, Lz0/q;->S:Z

    .line 137
    .line 138
    if-eqz v6, :cond_5

    .line 139
    .line 140
    invoke-virtual {v15, v4}, Lz0/q;->H(Loi/a;)V

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 145
    .line 146
    .line 147
    :goto_3
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 148
    .line 149
    invoke-static {v1, v4, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 150
    .line 151
    .line 152
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 153
    .line 154
    invoke-static {v3, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 162
    .line 163
    invoke-static {v15, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 164
    .line 165
    .line 166
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 167
    .line 168
    invoke-static {v15, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 169
    .line 170
    .line 171
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 172
    .line 173
    invoke-static {v0, v1, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 174
    .line 175
    .line 176
    sget-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 177
    .line 178
    const/4 v1, 0x6

    .line 179
    invoke-virtual {v0, v15, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v2}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getTertiarySystemBackground-0d7_KjU()J

    .line 184
    .line 185
    .line 186
    move-result-wide v2

    .line 187
    const/16 v4, 0x1e

    .line 188
    .line 189
    int-to-float v4, v4

    .line 190
    invoke-static {v9, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    const v8, 0x4c5de2

    .line 195
    .line 196
    .line 197
    invoke-virtual {v15, v8}, Lz0/q;->P(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v15, v2, v3}, Lz0/q;->f(J)Z

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    if-nez v8, :cond_6

    .line 209
    .line 210
    if-ne v12, v10, :cond_7

    .line 211
    .line 212
    :cond_6
    new-instance v12, Lcom/apple/applemediaservices/onboardingkit/b;

    .line 213
    .line 214
    invoke-direct {v12, v2, v3}, Lcom/apple/applemediaservices/onboardingkit/b;-><init>(J)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v15, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_7
    check-cast v12, Loi/l;

    .line 221
    .line 222
    invoke-virtual {v15, v11}, Lz0/q;->Y(Z)V

    .line 223
    .line 224
    .line 225
    invoke-static {v6, v12, v15, v1}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 226
    .line 227
    .line 228
    sget v2, Lcom/apple/applemediaservices/onboardingkit/ui/R$drawable;->ic_player_exit:I

    .line 229
    .line 230
    invoke-static {v2, v15, v11}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    invoke-static {v9, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 235
    .line 236
    .line 237
    move-result-object v10

    .line 238
    invoke-virtual {v0, v15, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->getAccentColor-0d7_KjU()J

    .line 243
    .line 244
    .line 245
    move-result-wide v0

    .line 246
    new-instance v14, LV0/r;

    .line 247
    .line 248
    const/4 v2, 0x5

    .line 249
    invoke-direct {v14, v0, v1, v2}, LV0/r;-><init>(JI)V

    .line 250
    .line 251
    .line 252
    const/4 v12, 0x0

    .line 253
    const/4 v13, 0x0

    .line 254
    const-string v9, "Exit"

    .line 255
    .line 256
    const/4 v11, 0x0

    .line 257
    const/16 v16, 0x1b8

    .line 258
    .line 259
    const/16 v17, 0x38

    .line 260
    .line 261
    invoke-static/range {v8 .. v17}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 262
    .line 263
    .line 264
    const/4 v0, 0x1

    .line 265
    invoke-virtual {v15, v0}, Lz0/q;->Y(Z)V

    .line 266
    .line 267
    .line 268
    :goto_4
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    if-eqz v0, :cond_8

    .line 273
    .line 274
    new-instance v1, LV/p;

    .line 275
    .line 276
    const/4 v2, 0x1

    .line 277
    invoke-direct {v1, v7, v2, v5}, LV/p;-><init>(IILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 281
    .line 282
    :cond_8
    return-void
.end method

.method private static final xButton$lambda$5$lambda$4$lambda$3(JLX0/e;)Lkotlin/Unit;
    .locals 11

    .line 1
    const-string v0, "$this$Canvas"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v8, 0x0

    .line 7
    const/4 v9, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const-wide/16 v5, 0x0

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    const/16 v10, 0x7e

    .line 13
    .line 14
    move-wide v2, p0

    .line 15
    move-object v1, p2

    .line 16
    invoke-static/range {v1 .. v10}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final xButton$lambda$6(Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p2, p1}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->xButton(Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
