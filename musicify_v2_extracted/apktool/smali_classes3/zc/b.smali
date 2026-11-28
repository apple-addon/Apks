.class public final synthetic Lzc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

.field public final synthetic b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

.field public final synthetic c:Z

.field public final synthetic d:Loi/p;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzc/b;->a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 5
    .line 6
    iput-object p2, p0, Lzc/b;->b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 7
    .line 8
    iput-boolean p3, p0, Lzc/b;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lzc/b;->d:Loi/p;

    .line 11
    .line 12
    iput p5, p0, Lzc/b;->e:I

    .line 13
    .line 14
    iput p6, p0, Lzc/b;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    iget-object v0, p0, Lzc/b;->a:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 11
    .line 12
    iget-object v1, p0, Lzc/b;->b:Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 13
    .line 14
    iget-object v3, p0, Lzc/b;->d:Loi/p;

    .line 15
    .line 16
    iget v4, p0, Lzc/b;->e:I

    .line 17
    .line 18
    iget v5, p0, Lzc/b;->f:I

    .line 19
    .line 20
    iget-boolean v2, p0, Lzc/b;->c:Z

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->a(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;IILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
