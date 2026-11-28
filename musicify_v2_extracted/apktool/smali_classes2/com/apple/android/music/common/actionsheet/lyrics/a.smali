.class public final Lcom/apple/android/music/common/actionsheet/lyrics/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getKeepParenthesis()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlBackgroundVocalsLineText()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v1, "("

    .line 34
    .line 35
    const-string v2, ")"

    .line 36
    .line 37
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_0
    const-string v1, " "

    .line 42
    .line 43
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getHtmlLineText()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
