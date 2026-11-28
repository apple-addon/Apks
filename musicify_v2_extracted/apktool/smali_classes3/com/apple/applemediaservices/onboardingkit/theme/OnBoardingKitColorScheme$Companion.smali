.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "preview$onboardingkit_ui_tvRelease",
        "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "preview",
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
    invoke-direct {p0}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final preview$onboardingkit_ui_tvRelease(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;
    .locals 12

    .line 1
    const p0, -0x5e01bef8

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getSystemBlue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getSystemGray()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getLight_secondary_background()J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorSchemeKt;->getLight_tertiary_background()J

    .line 22
    .line 23
    .line 24
    move-result-wide v7

    .line 25
    sget-wide v9, LV0/y;->b:J

    .line 26
    .line 27
    const/4 v11, 0x0

    .line 28
    invoke-direct/range {v0 .. v11}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;-><init>(JJJJJLkotlin/jvm/internal/g;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method
