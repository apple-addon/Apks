.class public final Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0006\u001a\u0004\u0008\n\u0010\u0008R\u0017\u0010\u000b\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0006\u001a\u0004\u0008\u000c\u0010\u0008R\u0017\u0010\r\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0006\u001a\u0004\u0008\u000e\u0010\u0008\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;",
        "",
        "<init>",
        "()V",
        "LO1/f;",
        "platterSize",
        "F",
        "getPlatterSize-D9Ej5fM",
        "()F",
        "iconSize",
        "getIconSize-D9Ej5fM",
        "verticalPadding",
        "getVerticalPadding-D9Ej5fM",
        "iconPadding",
        "getIconPadding-D9Ej5fM",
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


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

.field private static final iconPadding:F

.field private static final iconSize:F

.field private static final platterSize:F

.field private static final verticalPadding:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;

    .line 7
    .line 8
    const/16 v0, 0x1e

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->platterSize:F

    .line 12
    .line 13
    const/16 v0, 0x18

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->iconSize:F

    .line 17
    .line 18
    const/4 v0, 0x7

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->verticalPadding:F

    .line 21
    .line 22
    const/16 v0, 0xd

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    sput v0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->iconPadding:F

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getIconPadding-D9Ej5fM()F
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->iconPadding:F

    .line 2
    .line 3
    return p0
.end method

.method public final getIconSize-D9Ej5fM()F
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->iconSize:F

    .line 2
    .line 3
    return p0
.end method

.method public final getPlatterSize-D9Ej5fM()F
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->platterSize:F

    .line 2
    .line 3
    return p0
.end method

.method public final getVerticalPadding-D9Ej5fM()F
    .locals 0

    .line 1
    sget p0, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopButtonStyle;->verticalPadding:F

    .line 2
    .line 3
    return p0
.end method
