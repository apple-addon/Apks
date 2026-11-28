.class public Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;
.super Lׅ/jg0;
.source "_"

# interfaces
.implements Lׅ/hg0;


# instance fields
.field public K:I

.field public x:I

.field public y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lׅ/p20;->O1:Lׅ/pt1;

    .line 5
    .line 6
    iget p1, p1, Lׅ/zf0;->А:I

    .line 7
    .line 8
    and-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 11
    .line 12
    sget-object p1, Lׅ/p20;->P1:Lׅ/pt1;

    .line 13
    .line 14
    iget p1, p1, Lׅ/zf0;->А:I

    .line 15
    .line 16
    and-int/lit8 p1, p1, 0xf

    .line 17
    .line 18
    iput p1, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->y:I

    .line 19
    .line 20
    sget-object p1, Lׅ/p20;->Q1:Lׅ/pt1;

    .line 21
    .line 22
    iget p1, p1, Lׅ/zf0;->А:I

    .line 23
    .line 24
    iput p1, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final y()V
    .locals 0

    .line 1
    return-void
.end method

.method public final А()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f02033b

    .line 6
    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    const v0, 0x7f020339

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final В(Lׅ/d51;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->у(Lׅ/d51;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final Х(ILׅ/d51;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->у(Lׅ/d51;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final у(Lׅ/d51;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->O1:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 8
    .line 9
    sget-object v0, Lׅ/p20;->P1:Lׅ/pt1;

    .line 10
    .line 11
    iget v0, v0, Lׅ/zf0;->А:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, 0xf

    .line 14
    .line 15
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->y:I

    .line 16
    .line 17
    sget-object v0, Lׅ/p20;->Q1:Lׅ/pt1;

    .line 18
    .line 19
    iget v0, v0, Lׅ/zf0;->А:I

    .line 20
    .line 21
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    .line 22
    .line 23
    iget v0, p0, Lׅ/jg0;->A:I

    .line 24
    .line 25
    const/16 v2, 0x1000

    .line 26
    .line 27
    const/16 v3, 0x8

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, Lׅ/ww0;->A(IIII)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 34
    .line 35
    iget v2, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->y:I

    .line 36
    .line 37
    shl-int/2addr v2, v3

    .line 38
    and-int/lit16 v2, v2, 0xf00

    .line 39
    .line 40
    or-int/2addr v1, v2

    .line 41
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    iget v1, p0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    .line 45
    .line 46
    int-to-float v1, v1

    .line 47
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 48
    .line 49
    div-float/2addr v1, v2

    .line 50
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putFloat(F)Ljava/nio/ByteBuffer;

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v0}, Lׅ/d51;->B(Ljava/nio/ByteBuffer;)Z

    .line 54
    .line 55
    .line 56
    return-void
.end method
