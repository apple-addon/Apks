.class public final synthetic Lcom/apple/applemediaservices/onboardingkit/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Loi/p;

.field public final synthetic c:Lw0/n4;

.field public final synthetic d:Loi/q;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Loi/a;Loi/p;Lw0/n4;Loi/q;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/i;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/i;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/i;->c:Lw0/n4;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/applemediaservices/onboardingkit/i;->d:Loi/q;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/applemediaservices/onboardingkit/i;->e:I

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/applemediaservices/onboardingkit/i;->f:I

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
    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/i;->a:Loi/a;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/applemediaservices/onboardingkit/i;->b:Loi/p;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/applemediaservices/onboardingkit/i;->d:Loi/q;

    .line 15
    .line 16
    iget v4, p0, Lcom/apple/applemediaservices/onboardingkit/i;->e:I

    .line 17
    .line 18
    iget v5, p0, Lcom/apple/applemediaservices/onboardingkit/i;->f:I

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/applemediaservices/onboardingkit/i;->c:Lw0/n4;

    .line 21
    .line 22
    invoke-static/range {v0 .. v7}, Lcom/apple/applemediaservices/onboardingkit/PrivacyModalBottomSheetKt;->b(Loi/a;Loi/p;Lw0/n4;Loi/q;IILz0/n;I)Lkotlin/Unit;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
