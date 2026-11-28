.class public Lcom/apple/android/music/ttml/javanative/model/LyricsSection$LyricsSectionNative;
.super Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/ttml/javanative/model/LyricsSection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LyricsSectionNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "LyricsSection"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/ttml/javanative/model/LyricsTiming;-><init>(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getLines()Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
