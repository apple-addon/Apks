.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "darkTheme",
        "Lvi/n;",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;",
        "LV0/y;",
        "tintProperty",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
        "default",
        "(ZLvi/n;Lz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
        "tintColor",
        "default-iJQMabo",
        "(ZJLz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final default(ZLvi/n;Lz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lvi/n<",
            "Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;",
            "LV0/y;",
            ">;",
            "Lz0/n;",
            "II)",
            "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;"
        }
    .end annotation

    .line 1
    const v0, 0x622e20b0

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p5, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {p3}, LB3/h;->m(Lz0/n;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    :cond_0
    move v1, p1

    .line 16
    and-int/lit8 p1, p5, 0x2

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    sget-object p2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;

    .line 21
    .line 22
    :cond_1
    const/4 p1, 0x1

    .line 23
    if-ne v1, p1, :cond_2

    .line 24
    .line 25
    sget-object p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getDarkColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p2, p1}, Lvi/n;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, LV0/y;

    .line 36
    .line 37
    iget-wide p1, p1, LV0/y;->a:J

    .line 38
    .line 39
    :goto_0
    move-wide v2, p1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    if-nez v1, :cond_3

    .line 42
    .line 43
    sget-object p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getLightColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-interface {p2, p1}, Lvi/n;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, LV0/y;

    .line 54
    .line 55
    iget-wide p1, p1, LV0/y;->a:J

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :goto_1
    and-int/lit16 v5, p4, 0x38e

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    move-object v0, p0

    .line 62
    move-object v4, p3

    .line 63
    invoke-virtual/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;->default-iJQMabo(ZJLz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {v4}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_3
    new-instance p0, Lai/n;

    .line 72
    .line 73
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p0
.end method

.method public final default-iJQMabo(ZJLz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
    .locals 12

    .line 1
    const p0, 0x39f2a070

    .line 2
    .line 3
    .line 4
    move-object/from16 v0, p4

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    and-int/lit8 v1, p6, 0x1

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-static {v0}, LB3/h;->m(Lz0/n;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    :cond_0
    if-ne p1, p0, :cond_1

    .line 19
    .line 20
    new-instance v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 21
    .line 22
    sget-object p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getDarkColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    sget-object v3, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getDarkColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v3, p1, p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;->default(Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;Z)Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const-wide/16 v6, 0x0

    .line 39
    .line 40
    const/4 v8, 0x1

    .line 41
    const/16 v9, 0x8

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    move-wide v4, p2

    .line 45
    invoke-direct/range {v1 .. v10}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;-><init>(Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;JJZILkotlin/jvm/internal/g;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    if-nez p1, :cond_2

    .line 50
    .line 51
    new-instance v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 52
    .line 53
    sget-object p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getLightColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget-object p1, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme$Companion;->getLightColors()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {p1, p0, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme$Companion;->default(Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;Z)Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    const-wide/16 v7, 0x0

    .line 71
    .line 72
    const/4 v9, 0x0

    .line 73
    const/16 v10, 0x8

    .line 74
    .line 75
    const/4 v11, 0x0

    .line 76
    move-wide v5, p2

    .line 77
    invoke-direct/range {v2 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;-><init>(Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/MaterialFallbackColorScheme;JJZILkotlin/jvm/internal/g;)V

    .line 78
    .line 79
    .line 80
    move-object v1, v2

    .line 81
    :goto_0
    invoke-interface {v0}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_2
    new-instance p0, Lai/n;

    .line 86
    .line 87
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p0
.end method
