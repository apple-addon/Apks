.class final Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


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
        "Loi/q<",
        "LS/A;",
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
.field final synthetic $privacyBundle:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;


# direct methods
.method public constructor <init>(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;->$privacyBundle:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/A;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;->invoke(LS/A;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/A;Lz0/n;I)V
    .locals 2

    const-string v0, "$this$PrivacyModalBottomSheet"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr p3, v0

    :cond_1
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_3

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    .line 2
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    :cond_3
    :goto_1
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$2;->$privacyBundle:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    and-int/lit8 p3, p3, 0xe

    invoke-static {p1, p0, p2, p3}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt;->access$Content(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V

    return-void
.end method
