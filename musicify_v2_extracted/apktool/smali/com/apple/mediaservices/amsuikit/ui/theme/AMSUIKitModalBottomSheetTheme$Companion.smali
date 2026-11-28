.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "isTablet",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;",
        "default",
        "(ZLz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final default(ZLz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;
    .locals 9

    .line 1
    const p0, -0x5fedf76d

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const/16 p0, 0x18

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;

    .line 14
    .line 15
    const/16 p1, 0x334

    .line 16
    .line 17
    int-to-float v6, p1

    .line 18
    const/16 p1, 0x26c

    .line 19
    .line 20
    int-to-float v4, p1

    .line 21
    const/16 p1, 0x208

    .line 22
    .line 23
    int-to-float v3, p1

    .line 24
    const/16 p1, 0x2c

    .line 25
    .line 26
    int-to-float v7, p1

    .line 27
    new-instance v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    move v5, v3

    .line 31
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;-><init>(FFFFFLkotlin/jvm/internal/g;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v1, v2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$Tablet;-><init>(Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$DialogSize;)V

    .line 35
    .line 36
    .line 37
    int-to-float p0, p0

    .line 38
    invoke-static {p0}, La0/h;->a(F)La0/g;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v3, 0x0

    .line 44
    const/4 v4, 0x4

    .line 45
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;-><init>(Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode;LV0/f0;FILkotlin/jvm/internal/g;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p2}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 53
    .line 54
    sget-object v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode$NotTablet;

    .line 55
    .line 56
    int-to-float p0, p0

    .line 57
    invoke-static {p0}, La0/h;->a(F)La0/g;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x4

    .line 64
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;-><init>(Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme$TabletMode;LV0/f0;FILkotlin/jvm/internal/g;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p2}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    return-object v1
.end method
