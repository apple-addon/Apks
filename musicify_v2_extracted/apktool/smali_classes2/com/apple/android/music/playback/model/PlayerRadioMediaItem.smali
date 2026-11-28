.class public interface abstract Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/PlayerMediaItem;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;
    }
.end annotation


# virtual methods
.method public abstract getMediaItem([Ljava/lang/String;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
.end method

.method public abstract getStoreItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;
.end method

.method public abstract getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;
.end method

.method public abstract isExplicitStation()Z
.end method
