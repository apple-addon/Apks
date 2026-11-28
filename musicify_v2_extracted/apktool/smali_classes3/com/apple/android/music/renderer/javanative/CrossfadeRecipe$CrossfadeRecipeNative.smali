.class public Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNative;
.super Lcom/apple/android/music/renderer/javanative/BaseRecipe;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CrossfadeRecipeNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CrossfadeRecipe"
    }
.end annotation


# direct methods
.method public constructor <init>(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->begin()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p3}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;->get()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNative;->end()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v0, v1}, Lcom/apple/android/music/renderer/javanative/RangeFloat;->createSRef(FF)Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/renderer/javanative/BaseRecipe;-><init>(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V

    .line 22
    .line 23
    .line 24
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/renderer/javanative/CrossfadeRecipe$CrossfadeRecipeNative;->allocate(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private native allocate(FLcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;)V
    .param p1    # F
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method


# virtual methods
.method public native followLevel()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "followLevel"
        }
    .end annotation
.end method

.method public native followTime()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "followTime"
        }
    .end annotation
.end method

.method public native leadLevel()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "leadLevel"
        }
    .end annotation
.end method

.method public native leadTime()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "leadTime"
        }
    .end annotation
.end method
