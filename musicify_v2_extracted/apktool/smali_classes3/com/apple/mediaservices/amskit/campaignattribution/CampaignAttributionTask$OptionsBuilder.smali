.class public final Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OptionsBuilder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B+\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0004\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;",
        "",
        "native",
        "Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V",
        "url",
        "Ljava/net/URL;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "ignoreMarketing",
        "",
        "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Z)V",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;",
        "build",
        "Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final native:Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V
    .locals 1

    const-string v0, "native"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;->native:Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Z)V
    .locals 1

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bagService"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;

    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURLKt;->toAMSURL(Ljava/net/URL;)Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    move-result-object p1

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    move-result-object p2

    if-nez p2, :cond_1

    :cond_0
    new-instance p2, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    invoke-direct {p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;-><init>()V

    .line 5
    :cond_1
    check-cast p3, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object p3

    .line 6
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Z)V

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;)V

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;->native:Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/Options;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "build(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/Options;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;->native:Lcom/apple/mediaservices/amskit/bindings/OptionsBuilder;

    .line 2
    .line 3
    return-object p0
.end method
