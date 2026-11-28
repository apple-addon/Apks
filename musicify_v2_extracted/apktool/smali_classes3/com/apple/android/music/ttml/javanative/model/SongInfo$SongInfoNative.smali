.class public Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/SongInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SongInfoNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "SongInfo"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->allocate(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V
    .param p1    # Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
.end method


# virtual methods
.method public native generateLegacyLyricsLines()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native generateLegacyLyricsLines(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native generateLegacyLyricsLinesTranslations(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native generateLegacyLyricsLinesTranslations(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getAdamId()J
.end method

.method public native getAgent(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getAgents()Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public getAvailableTiming()LDk/a;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getTiming()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, LDk/a;->values()[LDk/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    long-to-int v0, v0

    .line 10
    aget-object p0, p0, v0

    .line 11
    .line 12
    return-object p0
.end method

.method public native getDuration()I
.end method

.method public native getLanguage()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getLyricsId()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getPronunciationLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getQueueId()J
.end method

.method public native getScript()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getScriptLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getSongwriter(Ljava/lang/String;J)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getSongwriters(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getTiming()J
.end method

.method public native getTranslation()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getTranslationLanguages()Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native hasPronunciation(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native hasScript(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native hasTranslation(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native isPronunciationAutomaticallyCreated()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native isTranslationAutomaticallyCreated()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setAdamId(J)V
.end method

.method public native setLanguage(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setLyricsId(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setPronunciation(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setQueueId(J)V
.end method

.method public native setScript(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setTranslation(Ljava/lang/String;)Z
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native stringVectorToString(Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;)Ljava/lang/String;
    .param p1    # Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method
