.class public final Lcom/apple/android/music/data/subscription/ChannelInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\n\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/data/subscription/ChannelInfo;",
        "",
        "<init>",
        "()V",
        "isChannelFundedSubscription",
        "",
        "()Z",
        "carrierName",
        "",
        "getCarrierName",
        "()Ljava/lang/String;",
        "providerName",
        "getProviderName",
        "partnerSpecificLink",
        "getPartnerSpecificLink",
        "SV_DataModel_release"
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
.field private final carrierName:Ljava/lang/String;

.field private final isChannelFundedSubscription:Z

.field private final partnerSpecificLink:Ljava/lang/String;

.field private final providerName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getCarrierName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/ChannelInfo;->carrierName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPartnerSpecificLink()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/ChannelInfo;->partnerSpecificLink:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/ChannelInfo;->providerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isChannelFundedSubscription()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/ChannelInfo;->isChannelFundedSubscription:Z

    .line 2
    .line 3
    return p0
.end method
