.class public abstract Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;
.super Lׅ/jg0;
.source "_"


# instance fields
.field public final H:Lׅ/c20;

.field public K:Z

.field public P:I

.field public final x:[F

.field public final y:[F

.field public Р:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;[FLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    array-length p1, p3

    .line 5
    new-array p1, p1, [F

    .line 6
    .line 7
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 8
    .line 9
    iput-object p3, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->y:[F

    .line 10
    .line 11
    sget-object p1, Lׅ/e51;->B:Lׅ/e51;

    .line 12
    .line 13
    invoke-virtual {p1, p4}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H:Lׅ/c20;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public H(Lׅ/d51;Z)V
    .locals 8

    .line 1
    const/4 v6, 0x0

    .line 2
    const/4 v7, 0x0

    .line 3
    iget v1, p0, Lׅ/jg0;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p1

    .line 9
    move v4, p2

    .line 10
    invoke-interface/range {v0 .. v7}, Lׅ/d51;->В(IIIIIII)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final K(Z)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P:I

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H:Lׅ/c20;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lׅ/d20;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Н(Lׅ/d20;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/d20;->apply()V

    .line 28
    .line 29
    .line 30
    iget p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 31
    .line 32
    iput p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P:I

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1
.end method

.method public P(Lׅ/d51;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_0

    .line 6
    .line 7
    add-int/lit8 v7, v0, 0x1

    .line 8
    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 12
    .line 13
    .line 14
    move-result v8

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x0

    .line 17
    iget v4, p0, Lׅ/jg0;->A:I

    .line 18
    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v3, p1

    .line 22
    invoke-interface/range {v3 .. v10}, Lׅ/d51;->В(IIIIIII)Z

    .line 23
    .line 24
    .line 25
    move v0, v7

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public final p(Lׅ/d51;IF)Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    if-lt p2, v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    if-gt p2, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р(Lׅ/d51;IF)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    monitor-exit p0

    .line 15
    return p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit p0

    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1
.end method

.method public final y()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public К()V
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "p"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    iget-object v4, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 15
    .line 16
    array-length v5, v4

    .line 17
    iget-object v6, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H:Lׅ/c20;

    .line 18
    .line 19
    if-ge v3, v5, :cond_0

    .line 20
    .line 21
    add-int/lit8 v5, v3, 0x1

    .line 22
    .line 23
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    iget-object v8, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->y:[F

    .line 31
    .line 32
    aget v8, v8, v3

    .line 33
    .line 34
    invoke-virtual {v6, v7, v8}, Lׅ/l20;->getFloat(Ljava/lang/String;F)F

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    aput v6, v4, v3

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 41
    .line 42
    .line 43
    move v3, v5

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-string v0, "enabled"

    .line 46
    .line 47
    invoke-virtual {v6, v0, v2}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 52
    .line 53
    iget v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 54
    .line 55
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P:I

    .line 56
    .line 57
    return-void
.end method

.method public Н(Lׅ/d20;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "p"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 14
    .line 15
    array-length v4, v3

    .line 16
    if-ge v2, v4, :cond_0

    .line 17
    .line 18
    add-int/lit8 v4, v2, 0x1

    .line 19
    .line 20
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    aget v2, v3, v2

    .line 28
    .line 29
    invoke-virtual {p1, v5, v2}, Lׅ/d20;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 33
    .line 34
    .line 35
    move v2, v4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string v0, "enabled"

    .line 38
    .line 39
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public Р(Lׅ/d51;IF)Z
    .locals 12

    .line 1
    add-int/lit8 v0, p2, -0x1

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 4
    .line 5
    aget v2, v1, v0

    .line 6
    .line 7
    cmpl-float v2, p3, v2

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget v2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    add-int/2addr v2, v3

    .line 15
    iput v2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 16
    .line 17
    aput p3, v1, v0

    .line 18
    .line 19
    invoke-static {p3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 20
    .line 21
    .line 22
    move-result v9

    .line 23
    const/4 v10, 0x0

    .line 24
    const/4 v11, 0x0

    .line 25
    iget v5, p0, Lׅ/jg0;->A:I

    .line 26
    .line 27
    const/4 v6, 0x2

    .line 28
    const/4 v7, 0x0

    .line 29
    move-object v4, p1

    .line 30
    move v8, p2

    .line 31
    invoke-interface/range {v4 .. v11}, Lׅ/d51;->В(IIIIIII)Z

    .line 32
    .line 33
    .line 34
    return v3

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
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
    monitor-enter p0

    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->К()V

    .line 7
    .line 8
    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 11
    .line 12
    invoke-virtual {p0, p2, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H(Lׅ/d51;Z)V

    .line 13
    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P(Lׅ/d51;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1

    .line 26
    :cond_0
    return-void
.end method

.method public final р(Lׅ/d51;Z)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 3
    .line 4
    if-eq v0, p2, :cond_1

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 7
    .line 8
    iget v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    add-int/2addr v0, v1

    .line 12
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H(Lׅ/d51;Z)V

    .line 15
    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P(Lׅ/d51;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit p0

    .line 26
    return v1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    monitor-exit p0

    .line 29
    return p1

    .line 30
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public final у(I)F
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 5
    .line 6
    array-length v2, v1

    .line 7
    if-gt p1, v2, :cond_0

    .line 8
    .line 9
    sub-int/2addr p1, v0

    .line 10
    aget p1, v1, p1

    .line 11
    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method
