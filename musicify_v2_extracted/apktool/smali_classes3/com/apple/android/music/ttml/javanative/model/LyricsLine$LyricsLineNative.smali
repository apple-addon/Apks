.class public Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;
.super Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/LyricsLine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LyricsLineNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LyricsLine"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    invoke-direct {v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;-><init>()V

    invoke-direct {p0, p1, v0, p2, p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;-><init>(Ljava/lang/String;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;II)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;II)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p3, p4}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;-><init>(II)V

    return-void
.end method


# virtual methods
.method public getBackgroundWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object p0

    return-object p0
.end method

.method public native getBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getHtmlBackgroundVocalsLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getHtmlLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getHtmlPronunciationBackgroundVocalsLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getHtmlPronunciationLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getHtmlTranslatedBackgroundVocalsLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getHtmlTranslationLineText()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getKeepParenthesis()Z
.end method

.method public native getLineId()I
.end method

.method public getPronunciationBackgroundWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getPronunciationBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object p0

    return-object p0
.end method

.method public native getPronunciationBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getPronunciationWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public getTranslatedBackgroundWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getTranslatedBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    move-result-object p0

    return-object p0
.end method

.method public native getTranslatedBackgroundWords(Z)Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getWords()Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
