.class public Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/LyricsAgent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LyricsAgentNative"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;,
        Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LyricsAgent"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method

.method private native getNameTypes_()[I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getNameTypesAsInts"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdVector;
    .end annotation
.end method

.method private native getName_(J)Ljava/lang/String;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "LyricsAgent::NameType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getName"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method private native getType_()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "getType"
        }
    .end annotation
.end method


# virtual methods
.method public native getId()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public getName(Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-long v0, p1

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getName_(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public getNameTypes()[Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getNameTypes_()[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    new-array v0, v0, [Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p0

    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;->values()[Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$a;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    aget v3, p0, v1

    .line 17
    .line 18
    aget-object v2, v2, v3

    .line 19
    .line 20
    aput-object v2, v0, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-object v0
.end method

.method public getType()Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;->values()[Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/model/LyricsAgent$LyricsAgentNative;->getType_()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    long-to-int p0, v1

    .line 10
    aget-object p0, v0, p0

    .line 11
    .line 12
    return-object p0
.end method
