.class public final synthetic Lcom/apple/applemediaservices/onboardingkit/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/f;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/f;->b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/f;->c:Lz0/t0;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/applemediaservices/onboardingkit/f;->d:I

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/applemediaservices/onboardingkit/f;->e:I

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
    iget-object v1, p0, Lcom/apple/applemediaservices/onboardingkit/f;->b:Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;

    .line 11
    .line 12
    iget v3, p0, Lcom/apple/applemediaservices/onboardingkit/f;->d:I

    .line 13
    .line 14
    iget v4, p0, Lcom/apple/applemediaservices/onboardingkit/f;->e:I

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/f;->a:LO0/i;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/applemediaservices/onboardingkit/f;->c:Lz0/t0;

    .line 19
    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->c(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;IILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
