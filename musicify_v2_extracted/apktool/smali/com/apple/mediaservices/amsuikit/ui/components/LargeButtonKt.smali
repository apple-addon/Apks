.class public final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\u001aY\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001aO\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u0012\u001a3\u0010\u0016\u001a\u00020\u000c2\u000e\u0008\u0002\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000c0\u0014H\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0019\u00a8\u0006\u001d\u00b2\u0006\u000e\u0010\u001c\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "",
        "text",
        "LO0/i;",
        "modifier",
        "subline",
        "",
        "enabled",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
        "buttonStyle",
        "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
        "isLoading",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "LargeButton",
        "(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V",
        "hasSubline",
        "content",
        "(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V",
        "header",
        "Lkotlin/Function1;",
        "block",
        "ForAllButtonStyles",
        "(Loi/p;Loi/q;Lz0/n;II)V",
        "LargeButtonPreview",
        "(Lz0/n;I)V",
        "LargeButtonDisabledPreview",
        "LargeButtonLoadingPreview",
        "withSubText",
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
.method private static final ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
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
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const v3, -0x411e03ea

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v12

    .line 16
    and-int/lit8 v3, v2, 0x1

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    or-int/lit8 v4, v1, 0x6

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v4, v1, 0x6

    .line 24
    .line 25
    if-nez v4, :cond_2

    .line 26
    .line 27
    invoke-virtual {v12, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/4 v4, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v4, 0x2

    .line 36
    :goto_0
    or-int/2addr v4, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v4, v1

    .line 39
    :goto_1
    and-int/lit8 v5, v2, 0x2

    .line 40
    .line 41
    if-eqz v5, :cond_3

    .line 42
    .line 43
    or-int/lit8 v4, v4, 0x30

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    and-int/lit8 v5, v1, 0x30

    .line 47
    .line 48
    if-nez v5, :cond_5

    .line 49
    .line 50
    invoke-virtual {v12, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_4

    .line 55
    .line 56
    const/16 v5, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    const/16 v5, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v4, v5

    .line 62
    :cond_5
    :goto_3
    and-int/lit8 v4, v4, 0x13

    .line 63
    .line 64
    const/16 v5, 0x12

    .line 65
    .line 66
    if-ne v4, v5, :cond_7

    .line 67
    .line 68
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_6

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_6
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 76
    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_7
    :goto_4
    if-eqz v3, :cond_8

    .line 80
    .line 81
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->getLambda$1880649243$AMSUIKit_release()Loi/p;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    :cond_8
    new-instance v3, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;

    .line 88
    .line 89
    invoke-direct {v3, p0, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$ForAllButtonStyles$1;-><init>(Loi/p;Loi/q;)V

    .line 90
    .line 91
    .line 92
    const v4, 0x60d66fda

    .line 93
    .line 94
    .line 95
    const/4 v5, 0x1

    .line 96
    invoke-static {v4, v5, v3, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    const/4 v9, 0x0

    .line 101
    const/4 v10, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const/high16 v13, 0xc00000

    .line 108
    .line 109
    const/16 v14, 0x7f

    .line 110
    .line 111
    invoke-static/range {v4 .. v14}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 112
    .line 113
    .line 114
    :goto_5
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    if-eqz v3, :cond_9

    .line 119
    .line 120
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/y;

    .line 121
    .line 122
    invoke-direct {v4, p0, v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/y;-><init>(Loi/p;Loi/q;II)V

    .line 123
    .line 124
    .line 125
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 126
    .line 127
    :cond_9
    return-void
.end method

.method private static final ForAllButtonStyles$lambda$4(Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p0, p1, p4, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LO0/i;",
            "Ljava/lang/String;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p4

    move-object/from16 v7, p6

    move/from16 v8, p8

    const-string v2, "text"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onClick"

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v2, -0x5862bb2b

    move-object/from16 v3, p7

    .line 1
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    move-result-object v15

    and-int/lit8 v2, p9, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, v8, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v8, 0x6

    if-nez v2, :cond_2

    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit8 v3, p9, 0x2

    if-eqz v3, :cond_4

    or-int/lit8 v2, v2, 0x30

    :cond_3
    move-object/from16 v4, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v4, v8, 0x30

    if-nez v4, :cond_3

    move-object/from16 v4, p1

    invoke-virtual {v15, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x20

    goto :goto_2

    :cond_5
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v2, v5

    :goto_3
    and-int/lit8 v5, p9, 0x4

    if-eqz v5, :cond_7

    or-int/lit16 v2, v2, 0x180

    :cond_6
    move-object/from16 v6, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v6, v8, 0x180

    if-nez v6, :cond_6

    move-object/from16 v6, p2

    invoke-virtual {v15, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8

    const/16 v9, 0x100

    goto :goto_4

    :cond_8
    const/16 v9, 0x80

    :goto_4
    or-int/2addr v2, v9

    :goto_5
    and-int/lit8 v9, p9, 0x8

    if-eqz v9, :cond_a

    or-int/lit16 v2, v2, 0xc00

    :cond_9
    move/from16 v10, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v10, v8, 0xc00

    if-nez v10, :cond_9

    move/from16 v10, p3

    invoke-virtual {v15, v10}, Lz0/q;->c(Z)Z

    move-result v11

    if-eqz v11, :cond_b

    const/16 v11, 0x800

    goto :goto_6

    :cond_b
    const/16 v11, 0x400

    :goto_6
    or-int/2addr v2, v11

    :goto_7
    and-int/lit8 v11, p9, 0x10

    if-eqz v11, :cond_c

    or-int/lit16 v2, v2, 0x6000

    goto :goto_a

    :cond_c
    and-int/lit16 v12, v8, 0x6000

    if-nez v12, :cond_f

    const v12, 0x8000

    and-int/2addr v12, v8

    if-nez v12, :cond_d

    invoke-virtual {v15, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    goto :goto_8

    :cond_d
    invoke-virtual {v15, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    :goto_8
    if-eqz v12, :cond_e

    const/16 v12, 0x4000

    goto :goto_9

    :cond_e
    const/16 v12, 0x2000

    :goto_9
    or-int/2addr v2, v12

    :cond_f
    :goto_a
    and-int/lit8 v12, p9, 0x20

    const/high16 v14, 0x30000

    if-eqz v12, :cond_11

    or-int/2addr v2, v14

    :cond_10
    move/from16 p7, v14

    goto :goto_e

    :cond_11
    and-int v16, v8, v14

    if-nez v16, :cond_10

    if-nez p5, :cond_12

    const/16 v16, -0x1

    :goto_b
    move/from16 p7, v14

    move/from16 v14, v16

    goto :goto_c

    :cond_12
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Enum;->ordinal()I

    move-result v16

    goto :goto_b

    :goto_c
    invoke-virtual {v15, v14}, Lz0/q;->e(I)Z

    move-result v14

    if-eqz v14, :cond_13

    const/high16 v14, 0x20000

    goto :goto_d

    :cond_13
    const/high16 v14, 0x10000

    :goto_d
    or-int/2addr v2, v14

    :goto_e
    and-int/lit8 v14, p9, 0x40

    const/high16 v17, 0x180000

    if-eqz v14, :cond_14

    or-int v2, v2, v17

    goto :goto_10

    :cond_14
    and-int v14, v8, v17

    if-nez v14, :cond_16

    invoke-virtual {v15, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_15

    const/high16 v14, 0x100000

    goto :goto_f

    :cond_15
    const/high16 v14, 0x80000

    :goto_f
    or-int/2addr v2, v14

    :cond_16
    :goto_10
    const v14, 0x92493

    and-int/2addr v14, v2

    const v13, 0x92492

    if-ne v14, v13, :cond_18

    invoke-virtual {v15}, Lz0/q;->j()Z

    move-result v13

    if-nez v13, :cond_17

    goto :goto_11

    .line 2
    :cond_17
    invoke-virtual {v15}, Lz0/q;->I()V

    move-object v5, v0

    move-object v2, v4

    move-object v3, v6

    move v4, v10

    move-object/from16 v6, p5

    goto/16 :goto_17

    :cond_18
    :goto_11
    if-eqz v3, :cond_19

    .line 3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    goto :goto_12

    :cond_19
    move-object v3, v4

    :goto_12
    if-eqz v5, :cond_1a

    const/4 v4, 0x0

    move-object v6, v4

    :cond_1a
    const/4 v4, 0x1

    if-eqz v9, :cond_1b

    move v10, v4

    :cond_1b
    if-eqz v11, :cond_1c

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;

    :cond_1c
    if-eqz v12, :cond_1d

    .line 5
    sget-object v5, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->NotLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    goto :goto_13

    :cond_1d
    move-object/from16 v5, p5

    .line 6
    :goto_13
    new-instance v9, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;

    invoke-direct {v9, v0, v1, v6}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$buttonContent$1;-><init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Ljava/lang/String;Ljava/lang/String;)V

    const v11, 0x79ef94ed

    invoke-static {v11, v4, v9, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v9

    const/4 v11, 0x0

    if-nez v6, :cond_1e

    move v12, v4

    goto :goto_14

    :cond_1e
    move v12, v11

    :goto_14
    const v13, -0x615d173a

    .line 7
    invoke-virtual {v15, v13}, Lz0/q;->P(I)V

    const/high16 v13, 0x70000

    and-int/2addr v13, v2

    const/high16 v14, 0x20000

    if-ne v13, v14, :cond_1f

    move v13, v4

    goto :goto_15

    :cond_1f
    move v13, v11

    :goto_15
    const/high16 v14, 0x380000

    and-int/2addr v14, v2

    const/high16 v4, 0x100000

    if-ne v14, v4, :cond_20

    const/4 v4, 0x1

    goto :goto_16

    :cond_20
    move v4, v11

    :goto_16
    or-int/2addr v4, v13

    .line 8
    invoke-virtual {v15}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v13

    if-nez v4, :cond_21

    .line 9
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v13, v4, :cond_22

    .line 10
    :cond_21
    new-instance v13, LSb/K;

    const/4 v4, 0x3

    invoke-direct {v13, v5, v4, v7}, LSb/K;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    invoke-virtual {v15, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 12
    :cond_22
    check-cast v13, Loi/a;

    .line 13
    invoke-virtual {v15, v11}, Lz0/q;->Y(Z)V

    .line 14
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;

    invoke-direct {v4, v5, v9, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$2;-><init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/q;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;)V

    const v9, -0x681ef9ee

    const/4 v11, 0x1

    invoke-static {v9, v11, v4, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v14

    and-int/lit8 v4, v2, 0x70

    or-int v4, v4, p7

    shr-int/lit8 v2, v2, 0x3

    and-int/lit16 v9, v2, 0x380

    or-int/2addr v4, v9

    and-int/lit16 v2, v2, 0x1c00

    or-int v16, v4, v2

    const/16 v17, 0x0

    move v11, v10

    move v9, v12

    move-object v12, v0

    move-object v10, v3

    .line 15
    invoke-static/range {v9 .. v17}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V

    move-object v3, v6

    move-object v2, v10

    move v4, v11

    move-object v6, v5

    move-object v5, v12

    :goto_17
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    move-result-object v10

    if-eqz v10, :cond_23

    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/v;

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/v;-><init>(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;II)V

    .line 16
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    :cond_23
    return-void
.end method

.method private static final LargeButton(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LO0/i;",
            "Z",
            "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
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

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p3

    move-object/from16 v6, p5

    move/from16 v7, p7

    const v3, 0x634cb137

    move-object/from16 v4, p6

    .line 17
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v3

    and-int/lit8 v4, p8, 0x1

    if-eqz v4, :cond_0

    or-int/lit8 v4, v7, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v4, v7, 0x6

    if-nez v4, :cond_2

    invoke-virtual {v3, v1}, Lz0/q;->c(Z)Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v7

    goto :goto_1

    :cond_2
    move v4, v7

    :goto_1
    and-int/lit8 v5, p8, 0x2

    const/16 v8, 0x10

    if-eqz v5, :cond_3

    or-int/lit8 v4, v4, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v5, v7, 0x30

    if-nez v5, :cond_5

    invoke-virtual {v3, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x20

    goto :goto_2

    :cond_4
    move v5, v8

    :goto_2
    or-int/2addr v4, v5

    :cond_5
    :goto_3
    and-int/lit8 v5, p8, 0x4

    if-eqz v5, :cond_7

    or-int/lit16 v4, v4, 0x180

    :cond_6
    move/from16 v9, p2

    goto :goto_5

    :cond_7
    and-int/lit16 v9, v7, 0x180

    if-nez v9, :cond_6

    move/from16 v9, p2

    invoke-virtual {v3, v9}, Lz0/q;->c(Z)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x100

    goto :goto_4

    :cond_8
    const/16 v10, 0x80

    :goto_4
    or-int/2addr v4, v10

    :goto_5
    and-int/lit8 v10, p8, 0x8

    if-eqz v10, :cond_9

    or-int/lit16 v4, v4, 0xc00

    goto :goto_8

    :cond_9
    and-int/lit16 v11, v7, 0xc00

    if-nez v11, :cond_c

    and-int/lit16 v11, v7, 0x1000

    if-nez v11, :cond_a

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v11

    goto :goto_6

    :cond_a
    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v11

    :goto_6
    if-eqz v11, :cond_b

    const/16 v11, 0x800

    goto :goto_7

    :cond_b
    const/16 v11, 0x400

    :goto_7
    or-int/2addr v4, v11

    :cond_c
    :goto_8
    and-int/lit8 v11, p8, 0x10

    if-eqz v11, :cond_e

    or-int/lit16 v4, v4, 0x6000

    :cond_d
    move-object/from16 v11, p4

    goto :goto_a

    :cond_e
    and-int/lit16 v11, v7, 0x6000

    if-nez v11, :cond_d

    move-object/from16 v11, p4

    invoke-virtual {v3, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_f

    const/16 v12, 0x4000

    goto :goto_9

    :cond_f
    const/16 v12, 0x2000

    :goto_9
    or-int/2addr v4, v12

    :goto_a
    and-int/lit8 v12, p8, 0x20

    const/high16 v13, 0x30000

    if-eqz v12, :cond_10

    or-int/2addr v4, v13

    goto :goto_c

    :cond_10
    and-int v12, v7, v13

    if-nez v12, :cond_12

    invoke-virtual {v3, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_11

    const/high16 v12, 0x20000

    goto :goto_b

    :cond_11
    const/high16 v12, 0x10000

    :goto_b
    or-int/2addr v4, v12

    :cond_12
    :goto_c
    const v12, 0x12493

    and-int/2addr v12, v4

    const v13, 0x12492

    if-ne v12, v13, :cond_14

    invoke-virtual {v3}, Lz0/q;->j()Z

    move-result v12

    if-nez v12, :cond_13

    goto :goto_e

    .line 18
    :cond_13
    invoke-virtual {v3}, Lz0/q;->I()V

    move-object/from16 v18, v3

    move v3, v9

    :goto_d
    move-object v4, v0

    goto/16 :goto_11

    :cond_14
    :goto_e
    const/4 v12, 0x1

    if-eqz v5, :cond_15

    move v9, v12

    :cond_15
    if-eqz v10, :cond_16

    .line 19
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle$BezeledFilled;

    :cond_16
    shr-int/lit8 v5, v4, 0x9

    const/16 v10, 0xe

    and-int/2addr v5, v10

    .line 20
    invoke-interface {v0, v3, v5}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;->getButtonColors(Lz0/n;I)Lw0/B;

    move-result-object v5

    int-to-float v13, v10

    .line 21
    invoke-static {v13}, La0/h;->a(F)La0/g;

    move-result-object v11

    if-eqz v1, :cond_17

    int-to-float v8, v8

    .line 22
    new-instance v14, LS/T0;

    invoke-direct {v14, v8, v13, v8, v13}, LS/T0;-><init>(FFFF)V

    :goto_f
    move-object v15, v14

    goto :goto_10

    :cond_17
    const/4 v13, 0x6

    int-to-float v13, v13

    int-to-float v8, v8

    .line 23
    new-instance v14, LS/T0;

    invoke-direct {v14, v8, v13, v8, v13}, LS/T0;-><init>(FFFF)V

    goto :goto_f

    .line 24
    :goto_10
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    const/16 v13, 0x168

    int-to-float v13, v13

    const/4 v14, 0x0

    invoke-static {v8, v14, v13, v12}, LS/f1;->t(LO0/i;FFI)LO0/i;

    move-result-object v8

    const/high16 v13, 0x3f800000    # 1.0f

    .line 25
    invoke-static {v8, v13}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v8

    int-to-float v13, v12

    .line 26
    invoke-static {v8, v13, v13}, LS/f1;->a(LO0/i;FF)LO0/i;

    move-result-object v8

    .line 27
    invoke-interface {v8, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    move-result-object v8

    .line 28
    new-instance v13, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;

    invoke-direct {v13, v6}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;-><init>(Loi/p;)V

    const v14, 0x46cf1f47

    invoke-static {v14, v12, v13, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v17

    shr-int/lit8 v12, v4, 0xc

    and-int/2addr v10, v12

    const/high16 v12, 0x301b0000

    or-int/2addr v10, v12

    and-int/lit16 v4, v4, 0x380

    or-int v19, v10, v4

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/4 v13, 0x0

    const/16 v20, 0x100

    move-object/from16 v18, v3

    move-object v12, v5

    move v10, v9

    move-object v9, v8

    move-object/from16 v8, p4

    .line 29
    invoke-static/range {v8 .. v20}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    move v3, v10

    goto :goto_d

    :goto_11
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    move-result-object v9

    if-eqz v9, :cond_18

    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/x;

    move-object/from16 v5, p4

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/ui/components/x;-><init>(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;II)V

    .line 30
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    :cond_18
    return-void
.end method

.method private static final LargeButton$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->NotLoading:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private static final LargeButton$lambda$2(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 11

    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    move-object/from16 v7, p6

    .line 15
    .line 16
    move/from16 v10, p8

    .line 17
    .line 18
    move-object/from16 v8, p9

    .line 19
    .line 20
    invoke-static/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method private static final LargeButton$lambda$3(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 10

    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v8

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    invoke-static/range {v1 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method private static final LargeButtonDisabledPreview(Lz0/n;I)V
    .locals 4

    .line 1
    const v0, -0x879550c

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->getLambda$1060591589$AMSUIKit_release()Loi/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/16 v3, 0x30

    .line 30
    .line 31
    invoke-static {v2, v0, p0, v3, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/e;

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-direct {v0, p1, v1}, Lcom/apple/applemediaservices/onboardingkit/e;-><init>(II)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method private static final LargeButtonDisabledPreview$lambda$6(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonDisabledPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final LargeButtonLoadingPreview(Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x6de168d6

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    new-array v1, v0, [Ljava/lang/Object;

    .line 23
    .line 24
    const v2, 0x6e3c21fe

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lz0/q;->P(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lz0/q;->A()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 35
    .line 36
    if-ne v3, v4, :cond_2

    .line 37
    .line 38
    new-instance v3, LJ0/b;

    .line 39
    .line 40
    const/4 v5, 0x3

    .line 41
    invoke-direct {v3, v5}, LJ0/b;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    check-cast v3, Loi/a;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 50
    .line 51
    .line 52
    const/16 v5, 0x30

    .line 53
    .line 54
    invoke-static {v1, v3, p0, v5}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lz0/r0;

    .line 59
    .line 60
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->getEntries()Lhi/a;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v1}, Lz0/r0;->p()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->getEntries()Lhi/a;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    rem-int/2addr v5, v6

    .line 77
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 82
    .line 83
    invoke-virtual {p0, v2}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lz0/q;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-ne v2, v4, :cond_3

    .line 91
    .line 92
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {p0, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    check-cast v2, Lz0/t0;

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 104
    .line 105
    .line 106
    new-instance v4, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;

    .line 107
    .line 108
    invoke-direct {v4, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$1;-><init>(Lz0/t0;)V

    .line 109
    .line 110
    .line 111
    const v5, -0x2fa4c43

    .line 112
    .line 113
    .line 114
    const/4 v6, 0x1

    .line 115
    invoke-static {v5, v6, v4, p0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    new-instance v5, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;

    .line 120
    .line 121
    invoke-direct {v5, v3, v1, v2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButtonLoadingPreview$2;-><init>(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Lz0/r0;Lz0/t0;)V

    .line 122
    .line 123
    .line 124
    const v1, 0x25ded9c5

    .line 125
    .line 126
    .line 127
    invoke-static {v1, v6, v5, p0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    const/16 v2, 0x36

    .line 132
    .line 133
    invoke-static {v4, v1, p0, v2, v0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V

    .line 134
    .line 135
    .line 136
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-eqz p0, :cond_4

    .line 141
    .line 142
    new-instance v0, Lcom/apple/android/music/player/H;

    .line 143
    .line 144
    const/4 v1, 0x1

    .line 145
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/player/H;-><init>(II)V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 149
    .line 150
    :cond_4
    return-void
.end method

.method private static final LargeButtonLoadingPreview$lambda$10(Lz0/t0;)Z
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

.method private static final LargeButtonLoadingPreview$lambda$11(Lz0/t0;Z)V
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

.method private static final LargeButtonLoadingPreview$lambda$12(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final LargeButtonLoadingPreview$lambda$8$lambda$7()Lz0/r0;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->getEntries()Lhi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;->LoadingInLine:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-instance v1, Lz0/A0;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Lz0/A0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method

.method private static final LargeButtonPreview(Lz0/n;I)V
    .locals 4

    .line 1
    const v0, 0x7c222158

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ComposableSingletons$LargeButtonKt;->getLambda$2028162889$AMSUIKit_release()Loi/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/16 v3, 0x30

    .line 30
    .line 31
    invoke-static {v2, v0, p0, v3, v1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles(Loi/p;Loi/q;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/w;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/w;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 46
    .line 47
    :cond_2
    return-void
.end method

.method private static final LargeButtonPreview$lambda$5(ILz0/n;I)Lkotlin/Unit;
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
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonDisabledPreview$lambda$6(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$LargeButtonLoadingPreview$lambda$10(Lz0/t0;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview$lambda$10(Lz0/t0;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$LargeButtonLoadingPreview$lambda$11(Lz0/t0;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview$lambda$11(Lz0/t0;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b()Lz0/r0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview$lambda$8$lambda$7()Lz0/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonPreview$lambda$5(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->ForAllButtonStyles$lambda$4(Loi/p;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButtonLoadingPreview$lambda$12(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton$lambda$3(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton$lambda$2(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
