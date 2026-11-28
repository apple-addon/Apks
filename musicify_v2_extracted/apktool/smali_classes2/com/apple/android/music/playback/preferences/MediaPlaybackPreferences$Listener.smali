.class public interface abstract Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onAssetCacheSizeChanged()V
.end method

.method public abstract onAudioQualityChanged()V
.end method

.method public abstract onContentRestrictionPreferencesChanged()V
.end method

.method public abstract onVolumeNormalizationChanged()V
.end method
