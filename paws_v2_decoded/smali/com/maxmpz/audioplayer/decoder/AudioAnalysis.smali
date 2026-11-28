.class public Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/String;

.field public B:J

.field public X:J

.field public x:J

.field public y:F

.field public final А:Lׅ/s9;

.field public final В:Ljava/lang/Object;

.field public К:[B

.field public Х:[I

.field public у:[D

.field public х:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lׅ/s9;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->В:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А:Lׅ/s9;

    .line 12
    .line 13
    invoke-static {}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->native_create()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B:J

    .line 18
    .line 19
    return-void
.end method

.method private native native_analyze(JLjava/lang/String;III)I
.end method

.method private static native native_cancel(J)V
.end method

.method private static native native_create()J
.end method

.method private static native native_release(J)V
.end method

.method private onOpened(Ljava/lang/String;Ljava/lang/String;[IJJF)V
    .locals 0
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->A:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->х:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->Х:[I

    .line 6
    .line 7
    iput-wide p4, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->X:J

    .line 8
    .line 9
    iput-wide p6, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->x:J

    .line 10
    .line 11
    iput p8, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->y:F

    .line 12
    .line 13
    iget-object p1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А:Lׅ/s9;

    .line 14
    .line 15
    check-cast p1, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x5

    .line 20
    aget p2, p3, p2

    .line 21
    .line 22
    and-int/lit8 p2, p2, 0x2

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    new-instance p2, Lׅ/Н;

    .line 27
    .line 28
    const/16 p3, 0x9

    .line 29
    .line 30
    invoke-direct {p2, p3, p1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method private onProgress(I)V
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->А:Lׅ/s9;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;

    .line 4
    .line 5
    new-instance v1, Lׅ/s0;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-direct {v1, p1, v2, v0}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private onResult([D[B)V
    .locals 0
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->у:[D

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->К:[B

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-eqz v5, :cond_0

    .line 11
    .line 12
    invoke-static {v1, v2}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->native_cancel(J)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public final А()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->В:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-eqz v5, :cond_0

    .line 11
    .line 12
    invoke-static {v1, v2}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->native_release(J)V

    .line 13
    .line 14
    .line 15
    iput-wide v3, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B:J

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public final В(Ljava/lang/String;III)I
    .locals 7

    .line 1
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v3, p1

    .line 5
    move v4, p2

    .line 6
    move v5, p3

    .line 7
    move v6, p4

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->native_analyze(JLjava/lang/String;III)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method
