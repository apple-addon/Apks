.class public final synthetic Lcom/apple/applemediaservices/onboardingkit/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/l;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/l;->b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/applemediaservices/onboardingkit/l;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/applemediaservices/onboardingkit/l;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v5

    .line 10
    iget-object v1, p0, Lcom/apple/applemediaservices/onboardingkit/l;->b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 11
    .line 12
    iget v2, p0, Lcom/apple/applemediaservices/onboardingkit/l;->c:I

    .line 13
    .line 14
    iget v3, p0, Lcom/apple/applemediaservices/onboardingkit/l;->d:I

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/l;->a:LO0/i;

    .line 17
    .line 18
    invoke-static/range {v0 .. v5}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashContentKt;->b(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;IILz0/n;I)Lkotlin/Unit;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
