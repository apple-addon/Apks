.class public Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;
.super Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/LyricsWord;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LyricsWordNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LyricsWord"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;-><init>(II)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsWord$LyricsWordNative;->allocate(Ljava/lang/String;II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Ljava/lang/String;II)V
.end method


# virtual methods
.method public native getHtmlLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getLyricsLine()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getWordId()I
.end method

.method public native isWhitespace()Z
.end method
