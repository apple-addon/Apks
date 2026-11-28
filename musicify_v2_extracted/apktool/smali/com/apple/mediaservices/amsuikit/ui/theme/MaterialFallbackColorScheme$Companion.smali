.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;",
        "",
        "<init>",
        "()V",
        "default",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;",
        "appleColorScheme",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;",
        "darkTheme",
        "",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final default(Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;Z)Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;
    .locals 18

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "appleColorScheme"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const v3, 0x3f75c28f    # 0.96f

    .line 12
    .line 13
    .line 14
    const v4, 0x3f7ae148    # 0.98f

    .line 15
    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    new-instance v5, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray6-0d7_KjU()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 26
    .line 27
    .line 28
    move-result-wide v6

    .line 29
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray5-0d7_KjU()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 34
    .line 35
    .line 36
    move-result-wide v8

    .line 37
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray4-0d7_KjU()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 42
    .line 43
    .line 44
    move-result-wide v10

    .line 45
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray3-0d7_KjU()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 50
    .line 51
    .line 52
    move-result-wide v12

    .line 53
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray6-0d7_KjU()J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    invoke-static {v0, v1, v3}, LV0/y;->b(JF)J

    .line 58
    .line 59
    .line 60
    move-result-wide v14

    .line 61
    const/16 v16, 0x0

    .line 62
    .line 63
    invoke-direct/range {v5 .. v16}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;-><init>(JJJJJLkotlin/jvm/internal/g;)V

    .line 64
    .line 65
    .line 66
    return-object v5

    .line 67
    :cond_0
    if-nez v0, :cond_1

    .line 68
    .line 69
    new-instance v6, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray6-0d7_KjU()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 76
    .line 77
    .line 78
    move-result-wide v7

    .line 79
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray2-0d7_KjU()J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    invoke-static {v0, v1, v4}, LV0/y;->b(JF)J

    .line 84
    .line 85
    .line 86
    move-result-wide v9

    .line 87
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray3-0d7_KjU()J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    invoke-static {v0, v1, v3}, LV0/y;->b(JF)J

    .line 92
    .line 93
    .line 94
    move-result-wide v11

    .line 95
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray-0d7_KjU()J

    .line 96
    .line 97
    .line 98
    move-result-wide v0

    .line 99
    invoke-static {v0, v1, v3}, LV0/y;->b(JF)J

    .line 100
    .line 101
    .line 102
    move-result-wide v13

    .line 103
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemGray6-0d7_KjU()J

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    invoke-static {v0, v1, v3}, LV0/y;->b(JF)J

    .line 108
    .line 109
    .line 110
    move-result-wide v15

    .line 111
    const/16 v17, 0x0

    .line 112
    .line 113
    invoke-direct/range {v6 .. v17}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;-><init>(JJJJJLkotlin/jvm/internal/g;)V

    .line 114
    .line 115
    .line 116
    return-object v6

    .line 117
    :cond_1
    new-instance v0, Lai/n;

    .line 118
    .line 119
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 120
    .line 121
    .line 122
    throw v0
.end method
