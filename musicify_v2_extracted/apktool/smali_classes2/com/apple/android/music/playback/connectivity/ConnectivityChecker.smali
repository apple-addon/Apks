.class public interface abstract Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\u0008f\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H&J\u0008\u0010\u0004\u001a\u00020\u0003H&J\u0008\u0010\u0005\u001a\u00020\u0003H&J\u0008\u0010\u0006\u001a\u00020\u0003H&J\u0008\u0010\u0007\u001a\u00020\u0008H&\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;",
        "",
        "isConnectedToInternet",
        "",
        "isWifiConnected",
        "isMobileConnected",
        "isCellularAvailable",
        "getNetworkType",
        "",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getNetworkType()Ljava/lang/String;
.end method

.method public abstract isCellularAvailable()Z
.end method

.method public abstract isConnectedToInternet()Z
.end method

.method public abstract isMobileConnected()Z
.end method

.method public abstract isWifiConnected()Z
.end method
