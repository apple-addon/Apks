.class public Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/TTMLParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "TTMLParserNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "TTMLParser"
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
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/TTMLParser$TTMLParserNative;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public native songInfoFromTTML(Ljava/lang/String;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
