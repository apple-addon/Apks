.class public Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/LyricsController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LyricsControllerNative"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative$OnLineEventCallback;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LyricsController"
    }
.end annotation


# static fields
.field public static mVisualState:Lcom/apple/android/music/ttml/g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native instance()Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native DO_NOT_USE___UNIT_TEST_ONLY___parseTTML(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native addLineEventCallback(Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative$OnLineEventCallback;)V
    .param p1    # Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative$OnLineEventCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native getLinesAtPosition(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;
    .param p1    # Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public getVisualState()Lcom/apple/android/music/ttml/g;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->mVisualState:Lcom/apple/android/music/ttml/g;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/apple/android/music/ttml/g;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/ttml/g;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object p0, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->mVisualState:Lcom/apple/android/music/ttml/g;

    .line 11
    .line 12
    :cond_0
    sget-object p0, Lcom/apple/android/music/ttml/javanative/LyricsController$LyricsControllerNative;->mVisualState:Lcom/apple/android/music/ttml/g;

    .line 13
    .line 14
    return-object p0
.end method

.method public native processEvents(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)J
    .param p1    # Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method

.method public native removeLineEventCallbacks()V
.end method

.method public native suggestLineOffset(I)V
.end method
