.class public abstract Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative$OnLineEventCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OnLineEventCallback"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative$OnLineEventCallback;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public abstract call(JLcom/apple/android/music/ttml/javanative/model/LyricsLineVector;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;J)V
    .param p3    # Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p6    # Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p7    # Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method
