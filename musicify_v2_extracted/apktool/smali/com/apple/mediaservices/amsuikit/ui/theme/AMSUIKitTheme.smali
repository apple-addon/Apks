.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\u000c8G\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108G\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;",
        "getModalBottomSheetTheme",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;",
        "modalBottomSheetTheme",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "getConstants",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "constants",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
        "getColorScheme",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;",
        "colorScheme",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;",
        "getTypography",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;",
        "typography",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;",
        "getWebContainerTheme",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;",
        "webContainerTheme",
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

.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 7
    .line 8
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
.method public final getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIKitColorScheme()Lz0/O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getConstants(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIKitConstants()Lz0/O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getModalBottomSheetTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIKitModalBottomSheetTheme()Lz0/O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIKitTypograpy()Lz0/O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getWebContainerTheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->getLocalAMSUIWebContainerTheme()Lz0/O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    .line 10
    .line 11
    return-object p0
.end method
