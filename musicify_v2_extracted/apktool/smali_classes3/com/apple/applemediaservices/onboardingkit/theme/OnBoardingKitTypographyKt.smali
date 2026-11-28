.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001d\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0002\u0010\u0003\u001a\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lz0/O0;",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
        "LocalOnBoardingKitTypography",
        "Lz0/O0;",
        "getLocalOnBoardingKitTypography",
        "()Lz0/O0;",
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


# static fields
.field private static final LocalOnBoardingKitTypography:Lz0/O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/O0<",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb9/g;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lb9/g;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;->LocalOnBoardingKitTypography:Lz0/O0;

    .line 13
    .line 14
    return-void
.end method

.method private static final LocalOnBoardingKitTypography$lambda$0()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "OnboardingKitTypography not provided"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public static synthetic a()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;->LocalOnBoardingKitTypography$lambda$0()Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final getLocalOnBoardingKitTypography()Lz0/O0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/O0<",
            "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypographyKt;->LocalOnBoardingKitTypography:Lz0/O0;

    .line 2
    .line 3
    return-object v0
.end method
