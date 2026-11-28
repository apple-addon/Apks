.class public Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<LyricsAgent::Ptr>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "Lyrics/model/LyricsAgent.hpp"
    }
    link = {
        "androidappmusic"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;->allocate()V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public varargs constructor <init>([Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;->put([Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;)Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;

    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native get(J)Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator[]"
        }
    .end annotation
.end method

.method public native isEmpty()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "empty"
        }
    .end annotation
.end method

.method public native pushBack(Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;)V
    .param p1    # Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public varargs put([Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;)Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    invoke-virtual {p0, v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgentVector;->pushBack(Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentPtr;)V

    .line 8
    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object p0
.end method

.method public native size()J
.end method
