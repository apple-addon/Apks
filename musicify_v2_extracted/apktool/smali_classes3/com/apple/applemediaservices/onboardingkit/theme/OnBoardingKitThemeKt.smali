.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\r\u001a1\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "colorScheme",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
        "typography",
        "",
        "isTablet",
        "Lkotlin/Function0;",
        "",
        "content",
        "OnBoardingKitTheme",
        "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
        "constants",
        "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V",
        "PreviewOnboardingKitTheme",
        "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V",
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
.method public static final OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string v0, "colorScheme"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typography"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constants"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "content"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, -0x43a52d5

    .line 10
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object p4

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p5, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p4, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {p4}, Lz0/q;->j()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    .line 11
    :cond_8
    invoke-virtual {p4}, Lz0/q;->I()V

    goto :goto_6

    .line 12
    :cond_9
    :goto_5
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;->getLocalOnBoardingKitTypography()Lz0/O0;

    move-result-object v1

    .line 13
    invoke-virtual {v1, p1}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v1

    .line 14
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getLocalOnBoardingKitColorScheme()Lz0/O0;

    move-result-object v2

    .line 15
    invoke-virtual {v2, p0}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v2

    .line 16
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstantsKt;->getLocalOnBoardingKitConstants()Lz0/O0;

    move-result-object v3

    .line 17
    invoke-virtual {v3, p2}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    move-result-object v3

    .line 18
    filled-new-array {v1, v2, v3}, [Lz0/P0;

    move-result-object v1

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0x70

    const/16 v2, 0x8

    or-int/2addr v0, v2

    .line 19
    invoke-static {v1, p3, p4, v0}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    :goto_6
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    move-result-object p4

    if-eqz p4, :cond_a

    new-instance v0, Lzc/c;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lzc/c;-><init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;I)V

    .line 20
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    :cond_a
    return-void
.end method

.method public static final OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
            "Z",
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

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v3, p3

    move/from16 v6, p5

    const-string v2, "colorScheme"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "typography"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "content"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, -0x762bfb3f

    move-object/from16 v4, p4

    .line 1
    invoke-interface {v4, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v14

    and-int/lit8 v2, p6, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, v6, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v6, 0x6

    if-nez v2, :cond_2

    invoke-virtual {v14, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v6

    goto :goto_1

    :cond_2
    move v2, v6

    :goto_1
    and-int/lit8 v4, p6, 0x2

    if-eqz v4, :cond_3

    or-int/lit8 v2, v2, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v4, v6, 0x30

    if-nez v4, :cond_5

    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_2

    :cond_4
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v2, v4

    :cond_5
    :goto_3
    and-int/lit16 v4, v6, 0x180

    if-nez v4, :cond_8

    and-int/lit8 v4, p6, 0x4

    if-nez v4, :cond_6

    move/from16 v4, p2

    invoke-virtual {v14, v4}, Lz0/q;->c(Z)Z

    move-result v5

    if-eqz v5, :cond_7

    const/16 v5, 0x100

    goto :goto_4

    :cond_6
    move/from16 v4, p2

    :cond_7
    const/16 v5, 0x80

    :goto_4
    or-int/2addr v2, v5

    goto :goto_5

    :cond_8
    move/from16 v4, p2

    :goto_5
    and-int/lit8 v5, p6, 0x8

    if-eqz v5, :cond_9

    or-int/lit16 v2, v2, 0xc00

    goto :goto_7

    :cond_9
    and-int/lit16 v5, v6, 0xc00

    if-nez v5, :cond_b

    invoke-virtual {v14, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    const/16 v5, 0x800

    goto :goto_6

    :cond_a
    const/16 v5, 0x400

    :goto_6
    or-int/2addr v2, v5

    :cond_b
    :goto_7
    and-int/lit16 v5, v2, 0x493

    const/16 v7, 0x492

    if-ne v5, v7, :cond_d

    invoke-virtual {v14}, Lz0/q;->j()Z

    move-result v5

    if-nez v5, :cond_c

    goto :goto_8

    .line 2
    :cond_c
    invoke-virtual {v14}, Lz0/q;->I()V

    move v3, v4

    goto :goto_c

    .line 3
    :cond_d
    :goto_8
    invoke-virtual {v14}, Lz0/q;->z0()V

    and-int/lit8 v5, v6, 0x1

    if-eqz v5, :cond_10

    invoke-virtual {v14}, Lz0/q;->g0()Z

    move-result v5

    if-eqz v5, :cond_e

    goto :goto_a

    .line 4
    :cond_e
    invoke-virtual {v14}, Lz0/q;->I()V

    and-int/lit8 v5, p6, 0x4

    if-eqz v5, :cond_f

    :goto_9
    and-int/lit16 v2, v2, -0x381

    :cond_f
    move v8, v4

    goto :goto_b

    :cond_10
    :goto_a
    and-int/lit8 v5, p6, 0x4

    if-eqz v5, :cond_f

    .line 5
    sget-object v4, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 6
    invoke-virtual {v14, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/Context;

    .line 7
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    sget v5, Lcom/apple/applemediaservices/onboardingkit/ui/R$bool;->isTabletLayout:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v4

    goto :goto_9

    :goto_b
    invoke-virtual {v14}, Lz0/q;->Z()V

    .line 8
    sget-object v7, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;->Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;

    shr-int/lit8 v4, v2, 0x6

    and-int/lit8 v4, v4, 0xe

    const/high16 v5, 0x180000

    or-int v15, v4, v5

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x3e

    invoke-virtual/range {v7 .. v16}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$Companion;->invoke-ZUYZQmM(ZFFLcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants$TabletMode;LV0/f0;LS/t1;Lz0/n;II)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    move-result-object v4

    and-int/lit16 v5, v2, 0x1c7e

    move-object v2, v4

    move-object v4, v14

    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V

    move v3, v8

    :goto_c
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_11

    new-instance v0, Lzc/b;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    move v5, v6

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lzc/b;-><init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;II)V

    .line 9
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_11
    return-void
.end method

.method private static final OnBoardingKitTheme$lambda$0(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;IILz0/n;I)Lkotlin/Unit;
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
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final OnBoardingKitTheme$lambda$1(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 6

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
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p5

    .line 12
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static final PreviewOnboardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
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
    const-string v0, "content"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x68c922b7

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
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit8 v0, p4, 0x30

    .line 34
    .line 35
    if-nez v0, :cond_3

    .line 36
    .line 37
    and-int/lit8 v0, p5, 0x2

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const/16 v0, 0x20

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v0, 0x10

    .line 51
    .line 52
    :goto_2
    or-int/2addr p3, v0

    .line 53
    :cond_3
    and-int/lit8 v0, p5, 0x4

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    or-int/lit16 p3, p3, 0x180

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_4
    and-int/lit16 v0, p4, 0x180

    .line 61
    .line 62
    if-nez v0, :cond_6

    .line 63
    .line 64
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    const/16 v0, 0x100

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_5
    const/16 v0, 0x80

    .line 74
    .line 75
    :goto_3
    or-int/2addr p3, v0

    .line 76
    :cond_6
    :goto_4
    and-int/lit16 v0, p3, 0x93

    .line 77
    .line 78
    const/16 v1, 0x92

    .line 79
    .line 80
    if-ne v0, v1, :cond_8

    .line 81
    .line 82
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_7

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_7
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 90
    .line 91
    .line 92
    move-object p3, p2

    .line 93
    move-object p2, p1

    .line 94
    move-object p1, p0

    .line 95
    goto :goto_9

    .line 96
    :cond_8
    :goto_5
    invoke-virtual {v5}, Lz0/q;->z0()V

    .line 97
    .line 98
    .line 99
    and-int/lit8 v0, p4, 0x1

    .line 100
    .line 101
    if-eqz v0, :cond_c

    .line 102
    .line 103
    invoke-virtual {v5}, Lz0/q;->g0()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_9

    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_9
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 111
    .line 112
    .line 113
    and-int/lit8 v0, p5, 0x1

    .line 114
    .line 115
    if-eqz v0, :cond_a

    .line 116
    .line 117
    and-int/lit8 p3, p3, -0xf

    .line 118
    .line 119
    :cond_a
    and-int/lit8 v0, p5, 0x2

    .line 120
    .line 121
    if-eqz v0, :cond_b

    .line 122
    .line 123
    :goto_6
    and-int/lit8 p3, p3, -0x71

    .line 124
    .line 125
    :cond_b
    move-object v1, p0

    .line 126
    move-object v2, p1

    .line 127
    goto :goto_8

    .line 128
    :cond_c
    :goto_7
    and-int/lit8 v0, p5, 0x1

    .line 129
    .line 130
    const/4 v1, 0x6

    .line 131
    if-eqz v0, :cond_d

    .line 132
    .line 133
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;

    .line 134
    .line 135
    invoke-virtual {p0, v5, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;->preview$onboardingkit_ui_tvRelease(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    and-int/lit8 p3, p3, -0xf

    .line 140
    .line 141
    :cond_d
    and-int/lit8 v0, p5, 0x2

    .line 142
    .line 143
    if-eqz v0, :cond_b

    .line 144
    .line 145
    sget-object p1, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;

    .line 146
    .line 147
    invoke-virtual {p1, v5, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;->preview$onboardingkit_ui_tvRelease(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    goto :goto_6

    .line 152
    :goto_8
    invoke-virtual {v5}, Lz0/q;->Z()V

    .line 153
    .line 154
    .line 155
    and-int/lit8 p0, p3, 0x7e

    .line 156
    .line 157
    shl-int/lit8 p1, p3, 0x3

    .line 158
    .line 159
    and-int/lit16 p1, p1, 0x1c00

    .line 160
    .line 161
    or-int v6, p0, p1

    .line 162
    .line 163
    const/4 v7, 0x4

    .line 164
    const/4 v3, 0x0

    .line 165
    move-object v4, p2

    .line 166
    invoke-static/range {v1 .. v7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V

    .line 167
    .line 168
    .line 169
    move-object p3, v4

    .line 170
    move-object p1, v1

    .line 171
    move-object p2, v2

    .line 172
    :goto_9
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    if-eqz v0, :cond_e

    .line 177
    .line 178
    new-instance p0, Lzc/a;

    .line 179
    .line 180
    invoke-direct/range {p0 .. p5}, Lzc/a;-><init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;II)V

    .line 181
    .line 182
    .line 183
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 184
    .line 185
    :cond_e
    return-void
.end method

.method private static final PreviewOnboardingKitTheme$lambda$2(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->PreviewOnboardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme$lambda$0(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->PreviewOnboardingKitTheme$lambda$2(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme$lambda$1(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
