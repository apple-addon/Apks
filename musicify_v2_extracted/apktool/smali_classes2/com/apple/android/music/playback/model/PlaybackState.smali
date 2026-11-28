.class public interface abstract annotation Lcom/apple/android/music/playback/model/PlaybackState;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final PAUSED:I = 0x2

.field public static final PLAYING:I = 0x1

.field public static final STOPPED:I = 0x0

.field public static final UNKNOWN:I = 0x3
