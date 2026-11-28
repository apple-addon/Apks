.class public final Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\t\u001a\u0004\u0008\u000c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\t\u001a\u0004\u0008\r\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\t\u001a\u0004\u0008\u000e\u0010\u000b\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;",
        "",
        "Lz1/X;",
        "linkTextStyle",
        "bodyStyle",
        "footnotePrimary",
        "headerStyle",
        "<init>",
        "(Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V",
        "Lz1/X;",
        "getLinkTextStyle",
        "()Lz1/X;",
        "getBodyStyle",
        "getFootnotePrimary",
        "getHeaderStyle",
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

.field public static final Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;


# instance fields
.field private final bodyStyle:Lz1/X;

.field private final footnotePrimary:Lz1/X;

.field private final headerStyle:Lz1/X;

.field private final linkTextStyle:Lz1/X;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->Companion:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V
    .locals 1

    .line 1
    const-string v0, "linkTextStyle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bodyStyle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "footnotePrimary"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "headerStyle"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->linkTextStyle:Lz1/X;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->bodyStyle:Lz1/X;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->footnotePrimary:Lz1/X;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->headerStyle:Lz1/X;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final getBodyStyle()Lz1/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->bodyStyle:Lz1/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFootnotePrimary()Lz1/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->footnotePrimary:Lz1/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHeaderStyle()Lz1/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->headerStyle:Lz1/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLinkTextStyle()Lz1/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;->linkTextStyle:Lz1/X;

    .line 2
    .line 3
    return-object p0
.end method
