.class public final Lcom/maxmpz/audioplayer/scanner/ModTagReader;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/ModTagReader;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/audioplayer/scanner/ModTagReader;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native native_begin_metrics()V
.end method

.method public static final native native_dump_metrics()Ljava/lang/String;
.end method

.method public static final native native_scan_file(Lcom/maxmpz/audioplayer/scanner/TagReader;JLjava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I
.end method
