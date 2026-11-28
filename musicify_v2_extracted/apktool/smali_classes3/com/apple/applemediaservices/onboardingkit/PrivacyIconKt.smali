.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a5\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "LV0/y;",
        "color",
        "LO0/i;",
        "modifier",
        "LO0/c;",
        "alignment",
        "Lm1/k;",
        "contentScale",
        "",
        "PrivacyIcon-euL9pac",
        "(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V",
        "PrivacyIcon",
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
.method public static final PrivacyIcon-euL9pac(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V
    .locals 17

    .line 1
    move-wide/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p6

    .line 4
    .line 5
    const v0, -0x4a4934de

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p5

    .line 9
    .line 10
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v0, p7, 0x1

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    or-int/lit8 v0, v6, 0x6

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v0, v6, 0x6

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v14, v1, v2}, Lz0/q;->f(J)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x2

    .line 34
    :goto_0
    or-int/2addr v0, v6

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move v0, v6

    .line 37
    :goto_1
    and-int/lit8 v3, p7, 0x2

    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    or-int/lit8 v0, v0, 0x30

    .line 42
    .line 43
    :cond_3
    move-object/from16 v4, p2

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_4
    and-int/lit8 v4, v6, 0x30

    .line 47
    .line 48
    if-nez v4, :cond_3

    .line 49
    .line 50
    move-object/from16 v4, p2

    .line 51
    .line 52
    invoke-virtual {v14, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_5

    .line 57
    .line 58
    const/16 v5, 0x20

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_5
    const/16 v5, 0x10

    .line 62
    .line 63
    :goto_2
    or-int/2addr v0, v5

    .line 64
    :goto_3
    and-int/lit8 v5, p7, 0x4

    .line 65
    .line 66
    if-eqz v5, :cond_7

    .line 67
    .line 68
    or-int/lit16 v0, v0, 0x180

    .line 69
    .line 70
    :cond_6
    move-object/from16 v7, p3

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_7
    and-int/lit16 v7, v6, 0x180

    .line 74
    .line 75
    if-nez v7, :cond_6

    .line 76
    .line 77
    move-object/from16 v7, p3

    .line 78
    .line 79
    invoke-virtual {v14, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    if-eqz v8, :cond_8

    .line 84
    .line 85
    const/16 v8, 0x100

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_8
    const/16 v8, 0x80

    .line 89
    .line 90
    :goto_4
    or-int/2addr v0, v8

    .line 91
    :goto_5
    and-int/lit8 v8, p7, 0x8

    .line 92
    .line 93
    if-eqz v8, :cond_a

    .line 94
    .line 95
    or-int/lit16 v0, v0, 0xc00

    .line 96
    .line 97
    :cond_9
    move-object/from16 v9, p4

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_a
    and-int/lit16 v9, v6, 0xc00

    .line 101
    .line 102
    if-nez v9, :cond_9

    .line 103
    .line 104
    move-object/from16 v9, p4

    .line 105
    .line 106
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    if-eqz v10, :cond_b

    .line 111
    .line 112
    const/16 v10, 0x800

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_b
    const/16 v10, 0x400

    .line 116
    .line 117
    :goto_6
    or-int/2addr v0, v10

    .line 118
    :goto_7
    and-int/lit16 v10, v0, 0x493

    .line 119
    .line 120
    const/16 v11, 0x492

    .line 121
    .line 122
    if-ne v10, v11, :cond_d

    .line 123
    .line 124
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    if-nez v10, :cond_c

    .line 129
    .line 130
    goto :goto_8

    .line 131
    :cond_c
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 132
    .line 133
    .line 134
    move-object v3, v4

    .line 135
    move-object v4, v7

    .line 136
    move-object v5, v9

    .line 137
    goto :goto_c

    .line 138
    :cond_d
    :goto_8
    if-eqz v3, :cond_e

    .line 139
    .line 140
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_e
    move-object v3, v4

    .line 144
    :goto_9
    if-eqz v5, :cond_f

    .line 145
    .line 146
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 147
    .line 148
    move-object v10, v4

    .line 149
    goto :goto_a

    .line 150
    :cond_f
    move-object v10, v7

    .line 151
    :goto_a
    if-eqz v8, :cond_10

    .line 152
    .line 153
    sget-object v4, Lm1/k$a;->b:Lm1/k$a$e;

    .line 154
    .line 155
    move-object v11, v4

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    move-object v11, v9

    .line 158
    :goto_b
    sget v4, Lcom/apple/applemediaservices/onboardingkit/assets/R$drawable;->ic_privacy_icon:I

    .line 159
    .line 160
    const/4 v5, 0x0

    .line 161
    invoke-static {v4, v14, v5}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    new-instance v13, LV0/r;

    .line 166
    .line 167
    const/4 v4, 0x5

    .line 168
    invoke-direct {v13, v1, v2, v4}, LV0/r;-><init>(JI)V

    .line 169
    .line 170
    .line 171
    shl-int/lit8 v0, v0, 0x3

    .line 172
    .line 173
    and-int/lit16 v4, v0, 0x380

    .line 174
    .line 175
    const/16 v5, 0x38

    .line 176
    .line 177
    or-int/2addr v4, v5

    .line 178
    and-int/lit16 v5, v0, 0x1c00

    .line 179
    .line 180
    or-int/2addr v4, v5

    .line 181
    const v5, 0xe000

    .line 182
    .line 183
    .line 184
    and-int/2addr v0, v5

    .line 185
    or-int v15, v4, v0

    .line 186
    .line 187
    const-string v8, "Privacy Icon"

    .line 188
    .line 189
    const/4 v12, 0x0

    .line 190
    const/16 v16, 0x20

    .line 191
    .line 192
    move-object v9, v3

    .line 193
    invoke-static/range {v7 .. v16}, LK/A0;->a(LZ0/c;Ljava/lang/String;LO0/i;LO0/c;Lm1/k;FLV0/r;Lz0/n;II)V

    .line 194
    .line 195
    .line 196
    move-object v3, v9

    .line 197
    move-object v4, v10

    .line 198
    move-object v5, v11

    .line 199
    :goto_c
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    if-eqz v8, :cond_11

    .line 204
    .line 205
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/c;

    .line 206
    .line 207
    move/from16 v7, p7

    .line 208
    .line 209
    invoke-direct/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/c;-><init>(JLO0/i;LO0/c;Lm1/k;II)V

    .line 210
    .line 211
    .line 212
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 213
    .line 214
    :cond_11
    return-void
.end method

.method private static final PrivacyIcon_euL9pac$lambda$0(JLO0/i;LO0/c;Lm1/k;IILz0/n;I)Lkotlin/Unit;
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
    move-wide v0, p0

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-static/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;->PrivacyIcon-euL9pac(JLO0/i;LO0/c;Lm1/k;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a(JLO0/i;LO0/c;Lm1/k;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;->PrivacyIcon_euL9pac$lambda$0(JLO0/i;LO0/c;Lm1/k;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
