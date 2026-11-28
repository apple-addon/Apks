.class public final Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aE\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a1\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000cH\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LO0/i;",
        "modifier",
        "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
        "privacyBundle",
        "",
        "showSplash",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "onDismiss",
        "PrivacyLinkWithDialog",
        "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V",
        "Lz0/t0;",
        "showDialog",
        "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V",
        "PrivacyLinkPreview",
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
.method private static final PrivacyLinkPreview(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x5796ea43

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
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkWithModalKt;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkWithModalKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacyLinkWithModalKt;->getLambda$983024410$onboardingkit_ui_tvRelease()Loi/p;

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
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/h;

    .line 42
    .line 43
    invoke-direct {v0, p1}, Lcom/apple/applemediaservices/onboardingkit/h;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method private static final PrivacyLinkPreview$lambda$8(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v1, p1

    move/from16 v8, p4

    const-string v0, "privacyBundle"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x4165cbb

    move-object/from16 v2, p3

    .line 7
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v5

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    or-int/lit8 v2, v8, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v8, 0x6

    if-nez v2, :cond_2

    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v8

    goto :goto_1

    :cond_2
    move v2, v8

    :goto_1
    and-int/lit8 v3, p5, 0x2

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v8, 0x30

    if-nez v3, :cond_5

    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x20

    goto :goto_2

    :cond_4
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_5
    :goto_3
    and-int/lit16 v3, v8, 0x180

    const/16 v4, 0x100

    if-nez v3, :cond_8

    and-int/lit8 v3, p5, 0x4

    if-nez v3, :cond_6

    move-object/from16 v3, p2

    invoke-virtual {v5, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    move v6, v4

    goto :goto_4

    :cond_6
    move-object/from16 v3, p2

    :cond_7
    const/16 v6, 0x80

    :goto_4
    or-int/2addr v2, v6

    goto :goto_5

    :cond_8
    move-object/from16 v3, p2

    :goto_5
    and-int/lit16 v6, v2, 0x93

    const/16 v7, 0x92

    if-ne v6, v7, :cond_a

    invoke-virtual {v5}, Lz0/q;->j()Z

    move-result v6

    if-nez v6, :cond_9

    goto :goto_6

    .line 8
    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    move-object v1, p0

    goto/16 :goto_b

    .line 9
    :cond_a
    :goto_6
    invoke-virtual {v5}, Lz0/q;->z0()V

    and-int/lit8 v6, v8, 0x1

    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    const/4 v9, 0x0

    if-eqz v6, :cond_d

    invoke-virtual {v5}, Lz0/q;->g0()Z

    move-result v6

    if-eqz v6, :cond_b

    goto :goto_7

    .line 10
    :cond_b
    invoke-virtual {v5}, Lz0/q;->I()V

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_c

    and-int/lit16 v2, v2, -0x381

    :cond_c
    move-object v0, p0

    move-object p0, v3

    goto :goto_8

    :cond_d
    :goto_7
    if-eqz v0, :cond_e

    .line 11
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    :cond_e
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_c

    .line 12
    new-array v0, v9, [Ljava/lang/Object;

    const v3, 0x6e3c21fe

    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 13
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v7, :cond_f

    .line 14
    new-instance v3, LJ0/b;

    const/4 v6, 0x2

    invoke-direct {v3, v6}, LJ0/b;-><init>(I)V

    .line 15
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 16
    :cond_f
    check-cast v3, Loi/a;

    .line 17
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    const/16 v6, 0x30

    .line 18
    invoke-static {v0, v3, v5, v6}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz0/t0;

    and-int/lit16 v2, v2, -0x381

    move-object v14, v0

    move-object v0, p0

    move-object p0, v14

    :goto_8
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 19
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const v6, 0x4c5de2

    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    and-int/lit16 v10, v2, 0x380

    xor-int/lit16 v10, v10, 0x180

    const/4 v11, 0x1

    if-le v10, v4, :cond_10

    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_11

    :cond_10
    and-int/lit16 v12, v2, 0x180

    if-ne v12, v4, :cond_12

    :cond_11
    move v12, v11

    goto :goto_9

    :cond_12
    move v12, v9

    .line 20
    :goto_9
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_13

    if-ne v13, v7, :cond_14

    .line 21
    :cond_13
    new-instance v13, LUa/U;

    const/4 v12, 0x1

    invoke-direct {v13, p0, v12}, LUa/U;-><init>(Lz0/t0;I)V

    .line 22
    invoke-virtual {v5, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 23
    :cond_14
    check-cast v13, Loi/a;

    .line 24
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 25
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    if-le v10, v4, :cond_15

    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_17

    :cond_15
    and-int/lit16 v6, v2, 0x180

    if-ne v6, v4, :cond_16

    goto :goto_a

    :cond_16
    move v11, v9

    .line 26
    :cond_17
    :goto_a
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v11, :cond_18

    if-ne v4, v7, :cond_19

    .line 27
    :cond_18
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/W0;

    const/4 v6, 0x1

    invoke-direct {v4, p0, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/W0;-><init>(Lz0/t0;I)V

    .line 28
    invoke-virtual {v5, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 29
    :cond_19
    check-cast v4, Loi/a;

    .line 30
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    and-int/lit8 v6, v2, 0x7e

    const/4 v7, 0x0

    move v2, v3

    move-object v3, v13

    .line 31
    invoke-static/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V

    move-object v3, p0

    move-object v1, v0

    :goto_b
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    move-result-object p0

    if-eqz p0, :cond_1a

    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/f;

    move-object/from16 v2, p1

    move/from16 v5, p5

    move v4, v8

    invoke-direct/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/f;-><init>(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;II)V

    .line 32
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    :cond_1a
    return-void
.end method

.method public static final PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v7, p4

    move/from16 v8, p6

    const-string v1, "privacyBundle"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onClick"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onDismiss"

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v1, -0x422c7598

    move-object/from16 v3, p5

    .line 1
    invoke-interface {v3, v1}, Lz0/n;->i(I)Lz0/q;

    move-result-object v3

    and-int/lit8 v1, p7, 0x1

    if-eqz v1, :cond_0

    or-int/lit8 v4, v8, 0x6

    move v5, v4

    goto :goto_1

    :cond_0
    and-int/lit8 v4, v8, 0x6

    if-nez v4, :cond_2

    invoke-virtual {v3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_0

    :cond_1
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v8

    goto :goto_1

    :cond_2
    move v5, v8

    :goto_1
    and-int/lit8 v9, p7, 0x2

    if-eqz v9, :cond_3

    or-int/lit8 v5, v5, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v9, v8, 0x30

    if-nez v9, :cond_5

    invoke-virtual {v3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/16 v9, 0x20

    goto :goto_2

    :cond_4
    const/16 v9, 0x10

    :goto_2
    or-int/2addr v5, v9

    :cond_5
    :goto_3
    and-int/lit8 v9, p7, 0x4

    if-eqz v9, :cond_6

    or-int/lit16 v5, v5, 0x180

    goto :goto_5

    :cond_6
    and-int/lit16 v9, v8, 0x180

    if-nez v9, :cond_8

    invoke-virtual {v3, p2}, Lz0/q;->c(Z)Z

    move-result v9

    if-eqz v9, :cond_7

    const/16 v9, 0x100

    goto :goto_4

    :cond_7
    const/16 v9, 0x80

    :goto_4
    or-int/2addr v5, v9

    :cond_8
    :goto_5
    and-int/lit8 v9, p7, 0x8

    if-eqz v9, :cond_9

    or-int/lit16 v5, v5, 0xc00

    goto :goto_7

    :cond_9
    and-int/lit16 v9, v8, 0xc00

    if-nez v9, :cond_b

    invoke-virtual {v3, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    const/16 v9, 0x800

    goto :goto_6

    :cond_a
    const/16 v9, 0x400

    :goto_6
    or-int/2addr v5, v9

    :cond_b
    :goto_7
    and-int/lit8 v9, p7, 0x10

    if-eqz v9, :cond_d

    or-int/lit16 v5, v5, 0x6000

    :cond_c
    :goto_8
    move v9, v5

    goto :goto_a

    :cond_d
    and-int/lit16 v9, v8, 0x6000

    if-nez v9, :cond_c

    invoke-virtual {v3, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_e

    const/16 v9, 0x4000

    goto :goto_9

    :cond_e
    const/16 v9, 0x2000

    :goto_9
    or-int/2addr v5, v9

    goto :goto_8

    :goto_a
    and-int/lit16 v5, v9, 0x2493

    const/16 v10, 0x2492

    if-ne v5, v10, :cond_10

    invoke-virtual {v3}, Lz0/q;->j()Z

    move-result v5

    if-nez v5, :cond_f

    goto :goto_b

    .line 2
    :cond_f
    invoke-virtual {v3}, Lz0/q;->I()V

    move-object v1, p0

    goto :goto_d

    :cond_10
    :goto_b
    if-eqz v1, :cond_11

    .line 3
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    goto :goto_c

    :cond_11
    move-object v1, p0

    :goto_c
    shr-int/lit8 v4, v9, 0x3

    and-int/lit8 v10, v4, 0xe

    shl-int/lit8 v5, v9, 0x3

    and-int/lit8 v5, v5, 0x70

    or-int/2addr v5, v10

    and-int/lit16 v4, v4, 0x380

    or-int/2addr v4, v5

    const/4 v5, 0x0

    move-object v0, p1

    move-object v2, p3

    .line 4
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkKt;->PrivacyLink(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V

    move-object v11, v1

    if-eqz p2, :cond_12

    shr-int/lit8 v0, v9, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int v4, v10, v0

    const/4 v5, 0x2

    const/4 v1, 0x0

    move-object v0, p1

    move-object v2, v7

    .line 5
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PrivacySplashDialog(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V

    :cond_12
    move-object v1, v11

    :goto_d
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    move-result-object v9

    if-eqz v9, :cond_13

    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/g;

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    move-object/from16 v5, p4

    move/from16 v7, p7

    move v6, v8

    invoke-direct/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/g;-><init>(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;II)V

    .line 6
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    :cond_13
    return-void
.end method

.method private static final PrivacyLinkWithDialog$lambda$0(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;IILz0/n;I)Lkotlin/Unit;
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
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final PrivacyLinkWithDialog$lambda$2$lambda$1()Lz0/t0;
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

.method private static final PrivacyLinkWithDialog$lambda$4$lambda$3(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final PrivacyLinkWithDialog$lambda$6$lambda$5(Lz0/t0;)Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final PrivacyLinkWithDialog$lambda$7(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static synthetic a(Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog$lambda$6$lambda$5(Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lz0/t0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog$lambda$4$lambda$3(Lz0/t0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog$lambda$7(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkPreview$lambda$8(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog$lambda$0(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Lz0/t0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->PrivacyLinkWithDialog$lambda$2$lambda$1()Lz0/t0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
