.class public final Lcom/apple/mediaservices/amsuikit/pageview/controls/AppleTextFieldColorsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Lw0/u5;",
        "appleTextFieldColors",
        "(Lz0/n;I)Lw0/u5;",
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
.method public static final appleTextFieldColors(Lz0/n;I)Lw0/u5;
    .locals 38

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, 0x4c20a8a3    # 4.2115724E7f

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lw0/B5;->a:Lw0/B5;

    .line 10
    .line 11
    sget-wide v5, LV0/y;->h:J

    .line 12
    .line 13
    sget-object v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 14
    .line 15
    const/4 v2, 0x6

    .line 16
    invoke-virtual {v1, v0, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    .line 25
    .line 26
    .line 27
    move-result-wide v15

    .line 28
    sget-wide v3, LV0/y;->c:J

    .line 29
    .line 30
    const/high16 v7, 0x3f000000    # 0.5f

    .line 31
    .line 32
    invoke-static {v3, v4, v7}, LV0/y;->b(JF)J

    .line 33
    .line 34
    .line 35
    move-result-wide v17

    .line 36
    const v7, 0x3e99999a    # 0.3f

    .line 37
    .line 38
    .line 39
    invoke-static {v3, v4, v7}, LV0/y;->b(JF)J

    .line 40
    .line 41
    .line 42
    move-result-wide v19

    .line 43
    invoke-virtual {v1, v0, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemRed-0d7_KjU()J

    .line 52
    .line 53
    .line 54
    move-result-wide v21

    .line 55
    const-wide/16 v31, 0x0

    .line 56
    .line 57
    const-wide/16 v33, 0x0

    .line 58
    .line 59
    const-wide/16 v1, 0x0

    .line 60
    .line 61
    const-wide/16 v3, 0x0

    .line 62
    .line 63
    const-wide/16 v13, 0x0

    .line 64
    .line 65
    const-wide/16 v23, 0x0

    .line 66
    .line 67
    const-wide/16 v25, 0x0

    .line 68
    .line 69
    const-wide/16 v27, 0x0

    .line 70
    .line 71
    const-wide/16 v29, 0x0

    .line 72
    .line 73
    const v36, 0x7fff870f

    .line 74
    .line 75
    .line 76
    const/16 v37, 0xfff

    .line 77
    .line 78
    move-wide v7, v5

    .line 79
    move-wide v9, v5

    .line 80
    move-wide v11, v5

    .line 81
    move-object/from16 v35, v0

    .line 82
    .line 83
    invoke-static/range {v1 .. v37}, Lw0/B5;->d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface/range {p0 .. p0}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    return-object v0
.end method
