.class public Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/SongInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SongInfoPtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<SongInfo>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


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

.method public static create(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->createSharedPtr(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static native createSharedPtr(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;
    .param p0    # Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "std::make_shared<SongInfo>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;
.end method
