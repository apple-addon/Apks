.class public interface abstract Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/PluginDownloadHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "DspOnlineDataGetLisenter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;
    }
.end annotation


# virtual methods
.method public abstract onFailedOnline(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V
.end method

.method public abstract onSuccessLocal(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onSuccessOnline(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method
