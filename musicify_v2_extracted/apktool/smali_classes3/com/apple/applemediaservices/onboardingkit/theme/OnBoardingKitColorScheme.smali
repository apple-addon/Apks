.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\n\u001a\u0004\u0008\r\u0010\u000cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\n\u001a\u0004\u0008\u000e\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\n\u001a\u0004\u0008\u000f\u0010\u000cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\n\u001a\u0004\u0008\u0010\u0010\u000c\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;",
        "",
        "LV0/y;",
        "accentColor",
        "systemGray",
        "secondarySystemBackground",
        "tertiarySystemBackground",
        "textColor",
        "<init>",
        "(JJJJJLkotlin/jvm/internal/g;)V",
        "J",
        "getAccentColor-0d7_KjU",
        "()J",
        "getSystemGray-0d7_KjU",
        "getSecondarySystemBackground-0d7_KjU",
        "getTertiarySystemBackground-0d7_KjU",
        "getTextColor-0d7_KjU",
        "Companion",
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

.field public static final Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;


# instance fields
.field private final accentColor:J

.field private final secondarySystemBackground:J

.field private final systemGray:J

.field private final tertiarySystemBackground:J

.field private final textColor:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(JJJJJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->accentColor:J

    .line 4
    iput-wide p3, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->systemGray:J

    .line 5
    iput-wide p5, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->secondarySystemBackground:J

    .line 6
    iput-wide p7, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->tertiarySystemBackground:J

    .line 7
    iput-wide p9, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->textColor:J

    return-void
.end method

.method public synthetic constructor <init>(JJJJJLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p10}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;-><init>(JJJJJ)V

    return-void
.end method


# virtual methods
.method public final getAccentColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->accentColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getSecondarySystemBackground-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->secondarySystemBackground:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getSystemGray-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->systemGray:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getTertiarySystemBackground-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->tertiarySystemBackground:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getTextColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;->textColor:J

    .line 2
    .line 3
    return-wide v0
.end method
