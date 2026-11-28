.class final Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PrivacySplashDialog(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $onDismissRequest:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $scope:LNj/G;

.field final synthetic $sheetState:Lw0/n4;


# direct methods
.method public constructor <init>(LNj/G;Lw0/n4;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lw0/n4;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$scope:LNj/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$sheetState:Lw0/n4;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$onDismissRequest:Loi/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LNj/G;Lw0/n4;Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->invoke$lambda$1$lambda$0(LNj/G;Lw0/n4;Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1$lambda$0(LNj/G;Lw0/n4;Loi/a;)Lkotlin/Unit;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1$1$1$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1$1$1$1;-><init>(Lw0/n4;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 3

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const p2, -0x6815fd56

    .line 3
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    iget-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$scope:LNj/G;

    invoke-interface {p1, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    move-result p2

    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$sheetState:Lw0/n4;

    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$onDismissRequest:Loi/a;

    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    .line 4
    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$scope:LNj/G;

    iget-object v1, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$sheetState:Lw0/n4;

    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->$onDismissRequest:Loi/a;

    .line 5
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_2

    .line 6
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, p2, :cond_3

    .line 7
    :cond_2
    new-instance v2, Lcom/apple/applemediaservices/onboardingkit/p;

    invoke-direct {v2, v0, v1, p0}, Lcom/apple/applemediaservices/onboardingkit/p;-><init>(LNj/G;Lw0/n4;Loi/a;)V

    .line 8
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 9
    :cond_3
    check-cast v2, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 p0, 0x0

    invoke-static {v2, p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->PrivacyBottomSheetTopBar(Loi/a;Lz0/n;I)V

    return-void
.end method
