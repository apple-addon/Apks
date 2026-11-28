.class public final Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "errorText",
        "LO0/i;",
        "modifier",
        "",
        "SMSInputError",
        "(Ljava/lang/String;LO0/i;Lz0/n;I)V",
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
.method public static final SMSInputError(Ljava/lang/String;LO0/i;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "modifier"

    .line 8
    .line 9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v3, -0x4eeac1c

    .line 13
    .line 14
    .line 15
    move-object/from16 v4, p2

    .line 16
    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    and-int/lit8 v4, v2, 0x6

    .line 22
    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    const/4 v4, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v4, 0x2

    .line 34
    :goto_0
    or-int/2addr v4, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v4, v2

    .line 37
    :goto_1
    and-int/lit8 v5, v2, 0x30

    .line 38
    .line 39
    if-nez v5, :cond_3

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr v4, v5

    .line 53
    :cond_3
    and-int/lit8 v5, v4, 0x13

    .line 54
    .line 55
    const/16 v6, 0x12

    .line 56
    .line 57
    if-ne v5, v6, :cond_5

    .line 58
    .line 59
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 67
    .line 68
    .line 69
    move-object/from16 v21, v3

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    :goto_3
    if-nez v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-eqz v3, :cond_7

    .line 79
    .line 80
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;

    .line 81
    .line 82
    invoke-direct {v4, v2, v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;-><init>(ILO0/i;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 86
    .line 87
    return-void

    .line 88
    :cond_6
    const/16 v5, 0xf

    .line 89
    .line 90
    int-to-float v5, v5

    .line 91
    const/16 v6, 0xa

    .line 92
    .line 93
    int-to-float v6, v6

    .line 94
    const/4 v7, 0x0

    .line 95
    int-to-float v7, v7

    .line 96
    invoke-static {v1, v5, v6, v5, v7}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    sget-object v6, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 101
    .line 102
    const/4 v7, 0x6

    .line 103
    invoke-virtual {v6, v3, v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-virtual {v8}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    invoke-virtual {v8}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemRed-0d7_KjU()J

    .line 112
    .line 113
    .line 114
    move-result-wide v8

    .line 115
    invoke-virtual {v6, v3, v7}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getSubhead()Lz1/X;

    .line 120
    .line 121
    .line 122
    move-result-object v20

    .line 123
    and-int/lit8 v22, v4, 0xe

    .line 124
    .line 125
    const/16 v18, 0x0

    .line 126
    .line 127
    const/16 v19, 0x0

    .line 128
    .line 129
    move-object v1, v5

    .line 130
    const-wide/16 v4, 0x0

    .line 131
    .line 132
    const/4 v6, 0x0

    .line 133
    const/4 v7, 0x0

    .line 134
    move-object/from16 v21, v3

    .line 135
    .line 136
    move-wide v2, v8

    .line 137
    const/4 v8, 0x0

    .line 138
    const-wide/16 v9, 0x0

    .line 139
    .line 140
    const/4 v11, 0x0

    .line 141
    const/4 v12, 0x0

    .line 142
    const-wide/16 v13, 0x0

    .line 143
    .line 144
    const/4 v15, 0x0

    .line 145
    const/16 v16, 0x0

    .line 146
    .line 147
    const/16 v17, 0x0

    .line 148
    .line 149
    const/16 v23, 0x0

    .line 150
    .line 151
    const v24, 0x1fff8

    .line 152
    .line 153
    .line 154
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 155
    .line 156
    .line 157
    :goto_4
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    if-eqz v1, :cond_7

    .line 162
    .line 163
    new-instance v2, LTa/V;

    .line 164
    .line 165
    const/4 v3, 0x2

    .line 166
    move-object/from16 v4, p1

    .line 167
    .line 168
    move/from16 v5, p3

    .line 169
    .line 170
    invoke-direct {v2, v0, v4, v5, v3}, LTa/V;-><init>(Ljava/io/Serializable;Ljava/lang/Object;II)V

    .line 171
    .line 172
    .line 173
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 174
    .line 175
    :cond_7
    return-void
.end method

.method private static final SMSInputError$lambda$0(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final SMSInputError$lambda$1(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p0, p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError$lambda$1(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->SMSInputError$lambda$0(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
