.class public final synthetic Lzc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

.field public final synthetic b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

.field public final synthetic c:Loi/p;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzc/a;->a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 5
    .line 6
    iput-object p2, p0, Lzc/a;->b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 7
    .line 8
    iput-object p3, p0, Lzc/a;->c:Loi/p;

    .line 9
    .line 10
    iput p4, p0, Lzc/a;->d:I

    .line 11
    .line 12
    iput p5, p0, Lzc/a;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v6

    .line 10
    iget-object v2, p0, Lzc/a;->c:Loi/p;

    .line 11
    .line 12
    iget v3, p0, Lzc/a;->d:I

    .line 13
    .line 14
    iget v4, p0, Lzc/a;->e:I

    .line 15
    .line 16
    iget-object v0, p0, Lzc/a;->a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 17
    .line 18
    iget-object v1, p0, Lzc/a;->b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 19
    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->b(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
