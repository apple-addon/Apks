.class public interface abstract Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;
    }
.end annotation


# direct methods
.method public static getKnownClientIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getKnownClientIdentifiers()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public getAccountClientIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->getClientIdentifierAppStore()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getBundleIdentifierForMetrics()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getIdentifier()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract getIdentifier()Ljava/lang/String;
.end method

.method public getMediaAPIClientIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getIdentifier()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getVersion()Ljava/lang/String;
.end method
