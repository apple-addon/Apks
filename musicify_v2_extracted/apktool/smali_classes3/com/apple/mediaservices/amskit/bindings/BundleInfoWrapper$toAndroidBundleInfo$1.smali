.class public final Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AndroidBundleInfo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->toAndroidBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016J\u0008\u0010\u0004\u001a\u00020\u0003H\u0016J\u0008\u0010\u0005\u001a\u00020\u0003H\u0016J\u0008\u0010\u0006\u001a\u00020\u0003H\u0016J\u0008\u0010\u0007\u001a\u00020\u0003H\u0016J\u0008\u0010\u0008\u001a\u00020\u0003H\u0016J\u0008\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"
    }
    d2 = {
        "com/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "getIdentifier",
        "",
        "getBundleIdentifierForMetrics",
        "getMediaAPIClientIdentifier",
        "getName",
        "getVersion",
        "getAccountClientIdentifier",
        "getBagProfile",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;",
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
.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAccountClientIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getAccountClientIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getBagProfile()Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->getVersion()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public getBundleIdentifierForMetrics()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getBundleIdentifierForMetrics()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getMediaAPIClientIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getMediaAPIClientIdentifier()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$toAndroidBundleInfo$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getVersion()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
