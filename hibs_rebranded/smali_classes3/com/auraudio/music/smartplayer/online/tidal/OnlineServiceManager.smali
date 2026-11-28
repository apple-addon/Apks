.class public interface abstract Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;
    }
.end annotation


# static fields
.field public static final STATUS_NO_ERROR:I = 0x0

.field public static final STATUS_UNKNOWN_ERROR:I = -0x14d


# virtual methods
.method public abstract isLogin()Z
.end method

.method public abstract login(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;)V
.end method
