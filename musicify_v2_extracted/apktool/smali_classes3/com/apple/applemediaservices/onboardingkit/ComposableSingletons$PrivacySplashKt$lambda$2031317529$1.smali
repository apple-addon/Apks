.class final Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt;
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


# static fields
.field public static final INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;->INSTANCE:Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;->invoke$lambda$1$lambda$0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final invoke$lambda$1$lambda$0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/applemediaservices/onboardingkit/ComposableSingletons$PrivacySplashKt$lambda$2031317529$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 6

    and-int/lit8 p0, p2, 0x3

    const/4 p2, 0x2

    if-ne p0, p2, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;->Companion:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;

    invoke-virtual {p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle$Companion;->getAll()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    const p0, 0x6e3c21fe

    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 3
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object p0

    .line 4
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne p0, p2, :cond_2

    .line 5
    new-instance p0, Lcom/apple/applemediaservices/onboardingkit/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 7
    :cond_2
    move-object v2, p0

    check-cast v2, Loi/a;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v5, 0x2

    const/4 v1, 0x0

    const/16 v4, 0x180

    move-object v3, p1

    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->PrivacySplashDialog(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V

    return-void
.end method
