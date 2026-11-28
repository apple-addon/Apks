.class public interface abstract annotation Lcom/apple/android/music/playback/model/PlaybackSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final CACHED:Ljava/lang/String; = "cached"

.field public static final CACHE_WITH_MINISINF:Ljava/lang/String; = "cached-mini-sinf"

.field public static final DOWNLOADED:Ljava/lang/String; = "downloaded"

.field public static final HLS_PROGRESSIVE_DOWNLOAD:Ljava/lang/String; = "hls-progressive-download"

.field public static final HLS_STREAMING:Ljava/lang/String; = "hls-streaming"

.field public static final M3U_STREAMING:Ljava/lang/String; = "m3u-streaming"

.field public static final PLS_STREAMING:Ljava/lang/String; = "pls-streaming"

.field public static final PROGRESSIVE_DOWNLOAD:Ljava/lang/String; = "progressive-download"

.field public static final PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Ljava/lang/String; = "progressive-download-mini-sinf"

.field public static final UNKNOWN:Ljava/lang/String; = "unknown"

.field public static final URL_STREAMING:Ljava/lang/String; = "url-streaming"
