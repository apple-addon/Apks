.class public final synthetic Lcom/apple/applemediaservices/onboardingkit/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LO0/i;

.field public final synthetic c:LO0/c;

.field public final synthetic d:Lm1/k;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(JLO0/i;LO0/c;Lm1/k;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/applemediaservices/onboardingkit/c;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/c;->b:LO0/i;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/applemediaservices/onboardingkit/c;->c:LO0/c;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/applemediaservices/onboardingkit/c;->d:Lm1/k;

    .line 11
    .line 12
    iput p6, p0, Lcom/apple/applemediaservices/onboardingkit/c;->e:I

    .line 13
    .line 14
    iput p7, p0, Lcom/apple/applemediaservices/onboardingkit/c;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v8

    .line 10
    iget v5, p0, Lcom/apple/applemediaservices/onboardingkit/c;->e:I

    .line 11
    .line 12
    iget v6, p0, Lcom/apple/applemediaservices/onboardingkit/c;->f:I

    .line 13
    .line 14
    iget-wide v0, p0, Lcom/apple/applemediaservices/onboardingkit/c;->a:J

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/applemediaservices/onboardingkit/c;->b:LO0/i;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/applemediaservices/onboardingkit/c;->c:LO0/c;

    .line 19
    .line 20
    iget-object v4, p0, Lcom/apple/applemediaservices/onboardingkit/c;->d:Lm1/k;

    .line 21
    .line 22
    invoke-static/range {v0 .. v8}, Lcom/apple/applemediaservices/onboardingkit/PrivacyIconKt;->a(JLO0/i;LO0/c;Lm1/k;IILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
