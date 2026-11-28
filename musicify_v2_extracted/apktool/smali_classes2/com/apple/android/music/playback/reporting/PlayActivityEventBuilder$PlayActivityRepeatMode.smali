.class public interface abstract annotation Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$PlayActivityRepeatMode;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "PlayActivityRepeatMode"
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final REPEAT_ALL:I = 0x3

.field public static final REPEAT_OFF:I = 0x1

.field public static final REPEAT_ONE:I = 0x2

.field public static final REPEAT_UNKNOWN:I
