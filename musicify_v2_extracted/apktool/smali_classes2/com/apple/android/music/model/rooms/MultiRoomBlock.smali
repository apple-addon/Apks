.class public interface abstract annotation Lcom/apple/android/music/model/rooms/MultiRoomBlock;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final BUTTON_BUTTON:I = 0xe

.field public static final BUTTON_LINK:I = 0xd

.field public static final DEFAULT:I = 0x5
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Default"
    .end annotation
.end field

.field public static final DEFAULT_COPY:I = 0x6
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "Default+Copy"
        }
        value = "Default+ShortCopy"
    .end annotation
.end field

.field public static final EXCLUSIVE:I = 0x7
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Exclusive"
    .end annotation
.end field

.field public static final EXCLUSIVE_COPY:I = 0x8
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "Exclusive+Copy"
        }
        value = "Exclusive+ShortCopy"
    .end annotation
.end field

.field public static final GRID:I = 0x3
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Grid"
    .end annotation
.end field

.field public static final GRID_COPY:I = 0x4
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "Grid+Copy"
        }
        value = "Grid+ShortCopy"
    .end annotation
.end field

.field public static final PAGE_DESCRIPTION:I = 0xc

.field public static final PAGE_HEADER:I = 0xa

.field public static final SMALL_STACK:I = 0x9
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SmallStack"
    .end annotation
.end field

.field public static final SPOTLIGHT:I = 0x1
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Spotlight"
    .end annotation
.end field

.field public static final SPOTLIGHT_COPY:I = 0x2
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "Spotlight+Copy"
        }
        value = "Spotlight+ShortCopy"
    .end annotation
.end field

.field public static final TEXT:I = 0xf
