.class public final Lׅ/hv;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Lׅ/c31;

.field public А:I

.field public final В:Lׅ/of;


# direct methods
.method public constructor <init>(Lׅ/of;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/hv;->В:Lׅ/of;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 13

    .line 1
    const-string v1, ""

    .line 2
    .line 3
    const-string v2, "DpVolumeCompensation"

    .line 4
    .line 5
    if-gtz p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v3, p0, Lׅ/hv;->А:I

    .line 13
    .line 14
    if-ne v3, p1, :cond_1

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/hv;->В()V

    .line 20
    .line 21
    .line 22
    :cond_2
    :try_start_0
    iget-object v0, p0, Lׅ/hv;->B:Lׅ/c31;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 23
    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    :try_start_1
    new-instance v0, Landroid/media/audiofx/DynamicsProcessing$Config$Builder;

    .line 27
    .line 28
    new-instance v3, Landroid/media/audiofx/DynamicsProcessing$Config$Builder;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x2

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v11, 0x0

    .line 38
    const/4 v12, 0x0

    .line 39
    invoke-direct/range {v3 .. v12}, Landroid/media/audiofx/DynamicsProcessing$Config$Builder;-><init>(IIZIZIZIZ)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Landroid/media/audiofx/DynamicsProcessing$Config$Builder;->build()Landroid/media/audiofx/DynamicsProcessing$Config;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v3, Lׅ/c31;

    .line 47
    .line 48
    invoke-direct {v3, p1, v0}, Lׅ/c31;-><init>(ILandroid/media/audiofx/DynamicsProcessing$Config;)V

    .line 49
    .line 50
    .line 51
    iput-object v3, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 52
    .line 53
    iput p1, p0, Lׅ/hv;->А:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p1, v0

    .line 58
    :try_start_2
    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    move-object p1, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    iget-object p1, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 66
    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    iget-object p1, p1, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 70
    .line 71
    if-nez p1, :cond_4

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    const/4 v0, 0x1

    .line 75
    invoke-static {p1, v0}, Lcom/maxmpz/equalizer/eq/PeqNativeUtils;->setEnabled(Ljava/lang/Object;Z)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    invoke-static {p1}, Lׅ/c31;->В(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :goto_1
    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :cond_5
    :goto_2
    return-void
.end method

.method public final А(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/hv;->В:Lׅ/of;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/of;->B:Lׅ/ju;

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/ju;->О:Lׅ/m31;

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/m31;->Н:Lׅ/pz0;

    .line 12
    .line 13
    iget v2, v2, Lׅ/pz0;->B:I

    .line 14
    .line 15
    invoke-virtual {v1, v2, p1}, Lׅ/of;->А(II)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 24
    .line 25
    .line 26
    cmpg-float v1, v1, v2

    .line 27
    .line 28
    if-gtz v1, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    cmpg-float v2, p1, v1

    .line 32
    .line 33
    if-gtz v2, :cond_1

    .line 34
    .line 35
    const/high16 v2, -0x39ea0000    # -9600.0f

    .line 36
    .line 37
    cmpl-float v3, p1, v2

    .line 38
    .line 39
    if-ltz v3, :cond_1

    .line 40
    .line 41
    cmpg-float v2, p1, v2

    .line 42
    .line 43
    if-gtz v2, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    neg-float p1, p1

    .line 47
    const/high16 v1, 0x42c80000    # 100.0f

    .line 48
    .line 49
    div-float v1, p1, v1

    .line 50
    .line 51
    :goto_0
    const/4 p1, 0x0

    .line 52
    :goto_1
    :try_start_0
    iget v2, v0, Lׅ/c31;->B:I

    .line 53
    .line 54
    if-ge p1, v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0, p1, v1}, Lׅ/c31;->A(IF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    add-int/lit8 p1, p1, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 v0, 0x0

    .line 68
    const-string v1, "DpVolumeCompensation"

    .line 69
    .line 70
    invoke-static {v1, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 71
    .line 72
    .line 73
    :cond_1
    return-void
.end method

.method public final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, v0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/media/audiofx/AudioEffect;->release()V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lׅ/c31;->В:Landroid/media/audiofx/AudioEffect;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    const-string v2, "DpVolumeCompensation"

    .line 18
    .line 19
    const-string v3, ""

    .line 20
    .line 21
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 22
    .line 23
    .line 24
    :cond_0
    :goto_0
    iput-object v1, p0, Lׅ/hv;->B:Lׅ/c31;

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lׅ/hv;->А:I

    .line 28
    .line 29
    return-void
.end method
