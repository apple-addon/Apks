.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u001b\u0010\n\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u000f\u0010\u000c\u001a\u00020\u0005H\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
        "privacyBundle",
        "Lw0/n4;",
        "sheetState",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "PrivacySplashDialog",
        "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V",
        "LS/A;",
        "Content",
        "(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V",
        "PreviewDialogSplash",
        "(Lz0/n;I)V",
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
.method private static final Content(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, -0x548e9d40

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    or-int/2addr v0, p3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p3

    .line 25
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 26
    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v0, v2

    .line 41
    :cond_3
    and-int/lit8 v2, v0, 0x13

    .line 42
    .line 43
    const/16 v3, 0x12

    .line 44
    .line 45
    if-ne v2, v3, :cond_5

    .line 46
    .line 47
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_5
    :goto_3
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 59
    .line 60
    const/high16 v3, 0x3f800000    # 1.0f

    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    invoke-interface {p0, v3, v4}, LS/A;->a(FZ)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {p2}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v3, v5, v4, v4}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    sget-object v5, LS/e;->c:LS/e$l;

    .line 76
    .line 77
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 78
    .line 79
    const/4 v7, 0x0

    .line 80
    invoke-static {v5, v6, p2, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    iget-wide v8, p2, Lz0/q;->T:J

    .line 85
    .line 86
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-static {v3, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 99
    .line 100
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 104
    .line 105
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 106
    .line 107
    .line 108
    iget-boolean v10, p2, Lz0/q;->S:Z

    .line 109
    .line 110
    if-eqz v10, :cond_6

    .line 111
    .line 112
    invoke-virtual {p2, v9}, Lz0/q;->H(Loi/a;)V

    .line 113
    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 117
    .line 118
    .line 119
    :goto_4
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 120
    .line 121
    invoke-static {v5, v9, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 125
    .line 126
    invoke-static {v8, v5, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 134
    .line 135
    invoke-static {p2, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 136
    .line 137
    .line 138
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 139
    .line 140
    invoke-static {p2, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 141
    .line 142
    .line 143
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 144
    .line 145
    invoke-static {v3, v5, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v3, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 149
    .line 150
    const/4 v5, 0x6

    .line 151
    invoke-virtual {v3, p2, v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {v3}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->getHorizontalMargins-D9Ej5fM()F

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    const/4 v5, 0x0

    .line 160
    invoke-static {v2, v3, v5, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    and-int/lit8 v0, v0, 0x70

    .line 165
    .line 166
    invoke-static {v1, p1, p2, v0, v7}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->PrivacySplashContent(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 170
    .line 171
    .line 172
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    if-eqz p2, :cond_7

    .line 177
    .line 178
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/m;

    .line 179
    .line 180
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/applemediaservices/onboardingkit/m;-><init>(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;I)V

    .line 181
    .line 182
    .line 183
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 184
    .line 185
    :cond_7
    return-void
.end method

.method private static final Content$lambda$2(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p0, p1, p3, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->Content(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final PreviewDialogSplash(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0xe5a93fe

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v4}, Lz0/q;->j()Z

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
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt;->getLambda$2031317529$onboardingkit_ui_tvRelease()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    const/16 v5, 0x180

    .line 30
    .line 31
    const/4 v6, 0x3

    .line 32
    invoke-static/range {v1 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->PreviewOnboardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V

    .line 33
    .line 34
    .line 35
    :goto_1
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/o;

    .line 42
    .line 43
    invoke-direct {v0, p1}, Lcom/apple/applemediaservices/onboardingkit/o;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method private static final PreviewDialogSplash$lambda$3(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PreviewDialogSplash(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final PrivacySplashDialog(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
            "Lw0/n4;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x6

    .line 3
    const-string v2, "privacyBundle"

    .line 4
    .line 5
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "onDismissRequest"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v2, -0x1c526d3e

    .line 14
    .line 15
    .line 16
    invoke-interface {p3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    const/4 p3, 0x1

    .line 21
    and-int/lit8 v2, p5, 0x1

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    or-int/lit8 v2, p4, 0x6

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v2, p4, 0x6

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    move v2, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v2, v3

    .line 42
    :goto_0
    or-int/2addr v2, p4

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v2, p4

    .line 45
    :goto_1
    and-int/lit8 v4, p4, 0x30

    .line 46
    .line 47
    if-nez v4, :cond_4

    .line 48
    .line 49
    and-int/lit8 v4, p5, 0x2

    .line 50
    .line 51
    if-nez v4, :cond_3

    .line 52
    .line 53
    invoke-virtual {v7, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    const/16 v4, 0x20

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/16 v4, 0x10

    .line 63
    .line 64
    :goto_2
    or-int/2addr v2, v4

    .line 65
    :cond_4
    and-int/2addr v0, p5

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    or-int/lit16 v2, v2, 0x180

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_5
    and-int/lit16 v0, p4, 0x180

    .line 72
    .line 73
    if-nez v0, :cond_7

    .line 74
    .line 75
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_6

    .line 80
    .line 81
    const/16 v0, 0x100

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_6
    const/16 v0, 0x80

    .line 85
    .line 86
    :goto_3
    or-int/2addr v2, v0

    .line 87
    :cond_7
    :goto_4
    and-int/lit16 v0, v2, 0x93

    .line 88
    .line 89
    const/16 v4, 0x92

    .line 90
    .line 91
    if-ne v0, v4, :cond_9

    .line 92
    .line 93
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_8

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 101
    .line 102
    .line 103
    move-object p3, p2

    .line 104
    move-object p2, p1

    .line 105
    goto :goto_9

    .line 106
    :cond_9
    :goto_5
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 107
    .line 108
    .line 109
    and-int/lit8 v0, p4, 0x1

    .line 110
    .line 111
    if-eqz v0, :cond_c

    .line 112
    .line 113
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_a

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_a
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 121
    .line 122
    .line 123
    and-int/lit8 v0, p5, 0x2

    .line 124
    .line 125
    if-eqz v0, :cond_b

    .line 126
    .line 127
    :goto_6
    and-int/lit8 v2, v2, -0x71

    .line 128
    .line 129
    :cond_b
    move-object v5, p1

    .line 130
    goto :goto_8

    .line 131
    :cond_c
    :goto_7
    and-int/lit8 v0, p5, 0x2

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    invoke-static {p3, v7, v1, v3}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    goto :goto_6

    .line 140
    :goto_8
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 148
    .line 149
    if-ne p1, v0, :cond_d

    .line 150
    .line 151
    sget-object p1, Lz0/V;->a:Lz0/S;

    .line 152
    .line 153
    invoke-virtual {v7}, Lz0/q;->p()Lei/e;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-static {p1, v7}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :cond_d
    check-cast p1, LNj/G;

    .line 162
    .line 163
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;

    .line 164
    .line 165
    invoke-direct {v0, p1, v5, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;-><init>(LNj/G;Lw0/n4;Loi/a;)V

    .line 166
    .line 167
    .line 168
    const p1, 0x53ebc37f

    .line 169
    .line 170
    .line 171
    invoke-static {p1, p3, v0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    new-instance p1, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;

    .line 176
    .line 177
    invoke-direct {p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;-><init>(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;)V

    .line 178
    .line 179
    .line 180
    const v0, -0x6aad616f

    .line 181
    .line 182
    .line 183
    invoke-static {v0, p3, p1, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    shr-int/lit8 p1, v2, 0x6

    .line 188
    .line 189
    and-int/lit8 p1, p1, 0xe

    .line 190
    .line 191
    or-int/lit16 p1, p1, 0xc30

    .line 192
    .line 193
    shl-int/lit8 p3, v2, 0x3

    .line 194
    .line 195
    and-int/lit16 p3, p3, 0x380

    .line 196
    .line 197
    or-int v8, p1, p3

    .line 198
    .line 199
    const/4 v9, 0x0

    .line 200
    move-object v3, p2

    .line 201
    invoke-static/range {v3 .. v9}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->PrivacyModalBottomSheet(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V

    .line 202
    .line 203
    .line 204
    move-object p3, v3

    .line 205
    move-object p2, v5

    .line 206
    :goto_9
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_e

    .line 211
    .line 212
    move-object p1, p0

    .line 213
    new-instance p0, Lcom/apple/applemediaservices/onboardingkit/n;

    .line 214
    .line 215
    invoke-direct/range {p0 .. p5}, Lcom/apple/applemediaservices/onboardingkit/n;-><init>(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;II)V

    .line 216
    .line 217
    .line 218
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 219
    .line 220
    :cond_e
    return-void
.end method

.method private static final PrivacySplashDialog$lambda$0(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;IILz0/n;I)Lkotlin/Unit;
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
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PrivacySplashDialog(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static synthetic a(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->Content$lambda$2(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$Content(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->Content(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PreviewDialogSplash$lambda$3(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PrivacySplashDialog$lambda$0(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
