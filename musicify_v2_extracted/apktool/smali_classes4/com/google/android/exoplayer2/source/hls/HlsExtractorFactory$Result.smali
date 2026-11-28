.class public final Lcom/google/android/exoplayer2/source/hls/HlsExtractorFactory$Result;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/source/hls/HlsExtractorFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation


# instance fields
.field public final extractor:Lcom/google/android/exoplayer2/extractor/Extractor;

.field public final isPackedAudioExtractor:Z

.field public final isReusable:Z


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/extractor/Extractor;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/exoplayer2/source/hls/HlsExtractorFactory$Result;->extractor:Lcom/google/android/exoplayer2/extractor/Extractor;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/google/android/exoplayer2/source/hls/HlsExtractorFactory$Result;->isPackedAudioExtractor:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/google/android/exoplayer2/source/hls/HlsExtractorFactory$Result;->isReusable:Z

    .line 9
    .line 10
    return-void
.end method
