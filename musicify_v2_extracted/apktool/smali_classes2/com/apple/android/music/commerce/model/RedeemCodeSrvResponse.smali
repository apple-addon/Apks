.class public final Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;
.super Lcom/apple/android/music/commerce/model/CommerceBaseResponse;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u0007\"\u0004\u0008\u000c\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u0007\"\u0004\u0008\u000f\u0010\t\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;",
        "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
        "<init>",
        "()V",
        "customizedThankYouPageURL",
        "",
        "getCustomizedThankYouPageURL",
        "()Ljava/lang/String;",
        "setCustomizedThankYouPageURL",
        "(Ljava/lang/String;)V",
        "postRedemptionRedirectURL",
        "getPostRedemptionRedirectURL",
        "setPostRedemptionRedirectURL",
        "userPresentableErrorMessage",
        "getUserPresentableErrorMessage",
        "setUserPresentableErrorMessage",
        "Companion",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;


# instance fields
.field private customizedThankYouPageURL:Ljava/lang/String;

.field private postRedemptionRedirectURL:Ljava/lang/String;

.field private userPresentableErrorMessage:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->Companion:Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getCustomizedThankYouPageURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPostRedemptionRedirectURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserPresentableErrorMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setCustomizedThankYouPageURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->customizedThankYouPageURL:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPostRedemptionRedirectURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->postRedemptionRedirectURL:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setUserPresentableErrorMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->userPresentableErrorMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
