.class public final synthetic Lcom/apple/applemediaservices/onboardingkit/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lw0/n4;

.field public final synthetic c:Loi/a;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lw0/n4;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/applemediaservices/onboardingkit/p;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/applemediaservices/onboardingkit/p;->b:Lw0/n4;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/applemediaservices/onboardingkit/p;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/applemediaservices/onboardingkit/p;->c:Loi/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/applemediaservices/onboardingkit/p;->a:LNj/G;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/applemediaservices/onboardingkit/p;->b:Lw0/n4;

    .line 6
    .line 7
    invoke-static {v1, p0, v0}, Lcom/apple/applemediaservices/onboardingkit/PrivacySplashKt$PrivacySplashDialog$1;->a(LNj/G;Lw0/n4;Loi/a;)Lkotlin/Unit;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
