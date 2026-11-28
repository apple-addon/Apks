.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\u000c8G\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "getColorScheme",
        "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "colorScheme",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
        "getTypography",
        "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
        "typography",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
        "getConstants",
        "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;",
        "constants",
        "onboardingkit-ui_tvRelease"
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

.field public static final INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;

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
.method public final getColorScheme(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getLocalOnBoardingKitColorScheme()Lz0/O0;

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
    check-cast p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getConstants(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstantsKt;->getLocalOnBoardingKitConstants()Lz0/O0;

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
    check-cast p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getTypography(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;->getLocalOnBoardingKitTypography()Lz0/O0;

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
    check-cast p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 10
    .line 11
    return-object p0
.end method
