.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$DefaultImpls;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultImpls"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static getRgbHexString(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;)Ljava/lang/String;
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;->getColor-0d7_KjU()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getDarkColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;->getColorName()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    aget p0, v1, p0

    .line 35
    .line 36
    packed-switch p0, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    new-instance p0, Lai/n;

    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :pswitch_0
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundTertiary-0d7_KjU()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    goto :goto_0

    .line 50
    :pswitch_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundTertiary-0d7_KjU()J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    goto :goto_0

    .line 55
    :pswitch_2
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    goto :goto_0

    .line 60
    :pswitch_3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 61
    .line 62
    .line 63
    move-result-wide v0

    .line 64
    goto :goto_0

    .line 65
    :pswitch_4
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    goto :goto_0

    .line 70
    :pswitch_5
    sget p0, LV0/y;->j:I

    .line 71
    .line 72
    sget-wide v0, LV0/y;->h:J

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :pswitch_6
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBlue-0d7_KjU()J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    goto :goto_0

    .line 80
    :pswitch_7
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundPrimary-0d7_KjU()J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    goto :goto_0

    .line 85
    :pswitch_8
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundPrimary-0d7_KjU()J

    .line 86
    .line 87
    .line 88
    move-result-wide v0

    .line 89
    :goto_0
    invoke-static {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColorKt;->toAMSCoreRGBHex-8_81llA(J)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_1
    new-instance p0, Lai/n;

    .line 95
    .line 96
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static toAndroidColor-WaAFU9c(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor;Lz0/n;I)J
    .locals 2

    .line 1
    const p2, -0x2705a09d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    instance-of p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Color;->getColor-0d7_KjU()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    instance-of p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 23
    .line 24
    const/4 v0, 0x6

    .line 25
    invoke-virtual {p2, p1, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$Name;->getColorName()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor$ColorName;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitColor$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    aget p0, v0, p0

    .line 46
    .line 47
    packed-switch p0, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    new-instance p0, Lai/n;

    .line 51
    .line 52
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :pswitch_0
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundTertiary-0d7_KjU()J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    goto :goto_0

    .line 61
    :pswitch_1
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundTertiary-0d7_KjU()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    goto :goto_0

    .line 66
    :pswitch_2
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    goto :goto_0

    .line 71
    :pswitch_3
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    goto :goto_0

    .line 76
    :pswitch_4
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundSecondary-0d7_KjU()J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    goto :goto_0

    .line 81
    :pswitch_5
    sget-wide v0, LV0/y;->h:J

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :pswitch_6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBlue-0d7_KjU()J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    goto :goto_0

    .line 89
    :pswitch_7
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundPrimary-0d7_KjU()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    goto :goto_0

    .line 94
    :pswitch_8
    invoke-virtual {p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBackgroundPrimary-0d7_KjU()J

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 99
    .line 100
    .line 101
    return-wide v0

    .line 102
    :cond_1
    new-instance p0, Lai/n;

    .line 103
    .line 104
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 105
    .line 106
    .line 107
    throw p0

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
