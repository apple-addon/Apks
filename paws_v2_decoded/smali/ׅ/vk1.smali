.class public Lׅ/vk1;
.super Lׅ/ws;
.source "_"


# instance fields
.field public H:Z

.field public P:Ljava/lang/reflect/Method;

.field public Р:Z

.field public р:Ljava/lang/reflect/Method;


# virtual methods
.method public A(JZI)V
    .locals 4

    .line 1
    iget-boolean p1, p0, Lׅ/vk1;->Р:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 p2, 0x1c

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    if-ge p1, p2, :cond_1

    .line 12
    .line 13
    iput-boolean p4, p0, Lׅ/vk1;->Р:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object p2, p0, Lׅ/vk1;->P:Ljava/lang/reflect/Method;

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    iget-object p2, p0, Lׅ/vk1;->р:Ljava/lang/reflect/Method;

    .line 23
    .line 24
    if-nez p2, :cond_4

    .line 25
    .line 26
    :cond_2
    const/16 p2, 0x24

    .line 27
    .line 28
    const-class v1, Landroid/media/AudioManager;

    .line 29
    .line 30
    if-ge p1, p2, :cond_3

    .line 31
    .line 32
    :try_start_0
    const-string p1, "semIsFineVolumeSupported"

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {v1, p1, p2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v2, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 40
    .line 41
    invoke-virtual {p1, v2, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_6

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    :goto_0
    const-string p1, "semGetFineVolume"

    .line 57
    .line 58
    sget-object p2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 59
    .line 60
    new-array v2, p4, [Ljava/lang/Class;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    aput-object p2, v2, v3

    .line 64
    .line 65
    invoke-virtual {v1, p1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lׅ/vk1;->P:Ljava/lang/reflect/Method;

    .line 70
    .line 71
    const-string p1, "semSetFineVolume"

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    new-array v2, v2, [Ljava/lang/Class;

    .line 75
    .line 76
    aput-object p2, v2, v3

    .line 77
    .line 78
    aput-object p2, v2, p4

    .line 79
    .line 80
    const/4 v3, 0x2

    .line 81
    aput-object p2, v2, v3

    .line 82
    .line 83
    invoke-virtual {v1, p1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/vk1;->р:Ljava/lang/reflect/Method;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    :cond_4
    if-nez p3, :cond_5

    .line 90
    .line 91
    iget-object p1, v0, Lׅ/ju;->О:Lׅ/m31;

    .line 92
    .line 93
    iget-object p1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 94
    .line 95
    iget p1, p1, Lׅ/pz0;->B:I

    .line 96
    .line 97
    const/4 p2, 0x5

    .line 98
    if-eq p1, p2, :cond_5

    .line 99
    .line 100
    iget p1, v0, Lׅ/ju;->р:I

    .line 101
    .line 102
    const/16 p2, 0xf

    .line 103
    .line 104
    if-ne p1, p2, :cond_5

    .line 105
    .line 106
    const/16 p1, 0x96

    .line 107
    .line 108
    iput p1, v0, Lׅ/ju;->р:I

    .line 109
    .line 110
    iput-boolean p4, p0, Lׅ/vk1;->H:Z

    .line 111
    .line 112
    :cond_5
    :goto_1
    return-void

    .line 113
    :goto_2
    const-string p2, "Samsung28VolumeControllerHelper"

    .line 114
    .line 115
    const-string p3, ""

    .line 116
    .line 117
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 118
    .line 119
    .line 120
    :cond_6
    iput-boolean p4, p0, Lׅ/vk1;->Р:Z

    .line 121
    .line 122
    return-void
.end method

.method public final H(II)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/vk1;->р:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/of;->B:Lׅ/ju;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    new-array v2, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v3, v2, v4

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    aput-object p1, v2, v3

    .line 29
    .line 30
    const/4 p1, 0x2

    .line 31
    aput-object p2, v2, p1

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto :goto_0

    .line 39
    :catch_1
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_2
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    return-void

    .line 44
    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    .line 45
    .line 46
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    throw p2

    .line 50
    :goto_1
    new-instance p2, Ljava/lang/RuntimeException;

    .line 51
    .line 52
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw p2

    .line 56
    :goto_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 57
    .line 58
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw p2
.end method

.method public X()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 3
    .line 4
    return-void
.end method

.method public final x(II)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    div-int/lit8 v0, p1, 0xa

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lׅ/vk1;->H(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    const-string v1, "Samsung28VolumeControllerHelper"

    .line 13
    .line 14
    const-string v2, ""

    .line 15
    .line 16
    invoke-static {v1, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    .line 18
    .line 19
    move p1, v0

    .line 20
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/of;->x(II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final В(II[F)F
    .locals 12

    .line 1
    iget-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    div-int/lit8 v0, p2, 0xa

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    const/high16 p1, -0x39ea0000    # -9600.0f

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    array-length v1, p3

    .line 13
    if-lt v0, v1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_1
    invoke-super {p0, p1, v0, p3}, Lׅ/of;->В(II[F)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    float-to-double v1, v1

    .line 22
    rem-int/lit8 p2, p2, 0xa

    .line 23
    .line 24
    if-eqz p2, :cond_4

    .line 25
    .line 26
    const-wide v3, -0x3f3d400000000000L    # -9600.0

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    const-wide v5, 0x409f400000000000L    # 2000.0

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    const-wide/16 v7, 0x0

    .line 37
    .line 38
    const-wide/high16 v9, 0x4024000000000000L    # 10.0

    .line 39
    .line 40
    cmpg-double v11, v1, v3

    .line 41
    .line 42
    if-gtz v11, :cond_2

    .line 43
    .line 44
    move-wide v1, v7

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    div-double/2addr v1, v5

    .line 47
    invoke-static {v9, v10, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    :goto_0
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    array-length v3, p3

    .line 54
    if-ne v0, v3, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-super {p0, p1, v0, p3}, Lׅ/of;->В(II[F)F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    float-to-double v7, p1

    .line 62
    :goto_1
    div-double/2addr v7, v5

    .line 63
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 64
    .line 65
    .line 66
    move-result-wide v3

    .line 67
    sub-double/2addr v3, v1

    .line 68
    div-double/2addr v3, v9

    .line 69
    int-to-double p1, p2

    .line 70
    mul-double v3, v3, p1

    .line 71
    .line 72
    add-double/2addr v3, v1

    .line 73
    invoke-static {v3, v4}, Ljava/lang/Math;->log10(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide p1

    .line 77
    const-wide/high16 v0, 0x4034000000000000L    # 20.0

    .line 78
    .line 79
    mul-double p1, p1, v0

    .line 80
    .line 81
    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    .line 82
    .line 83
    mul-double v1, p1, v0

    .line 84
    .line 85
    :cond_4
    double-to-float p1, v1

    .line 86
    return p1

    .line 87
    :cond_5
    invoke-super {p0, p1, p2, p3}, Lׅ/of;->В(II[F)F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    return p1
.end method

.method public final К(Landroid/content/Intent;I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-ltz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/vk1;->Н()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/ws;->К(Landroid/content/Intent;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final Н()I
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/vk1;->P:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/of;->B:Lׅ/ju;

    .line 8
    .line 9
    iget-object v3, v3, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 10
    .line 11
    const/4 v4, 0x3

    .line 12
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/4 v5, 0x1

    .line 17
    new-array v5, v5, [Ljava/lang/Object;

    .line 18
    .line 19
    aput-object v4, v5, v1

    .line 20
    .line 21
    invoke-virtual {v0, v3, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :catch_1
    move-exception v0

    .line 29
    goto :goto_2

    .line 30
    :catch_2
    move-exception v0

    .line 31
    goto :goto_3

    .line 32
    :cond_0
    move-object v0, v2

    .line 33
    :goto_0
    instance-of v3, v0, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    move-object v2, v0

    .line 38
    check-cast v2, Ljava/lang/Integer;

    .line 39
    .line 40
    :cond_1
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    return v0

    .line 47
    :cond_2
    return v1

    .line 48
    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw v1

    .line 54
    :goto_2
    new-instance v1, Ljava/lang/RuntimeException;

    .line 55
    .line 56
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    throw v1

    .line 60
    :goto_3
    new-instance v1, Ljava/lang/RuntimeException;

    .line 61
    .line 62
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    throw v1
.end method

.method public final Х()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Lׅ/vk1;->Н()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    const-string v1, "Samsung28VolumeControllerHelper"

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, Lׅ/of;->Х()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public final у(I)I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/vk1;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    div-int/lit8 p1, p1, 0xa

    .line 6
    .line 7
    :cond_0
    return p1
.end method

.method public final х(IZ)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/of;->B:Lׅ/ju;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ju;->В:Landroid/media/AudioManager;

    .line 4
    .line 5
    iget-boolean v2, p0, Lׅ/vk1;->H:Z

    .line 6
    .line 7
    if-eqz v2, :cond_3

    .line 8
    .line 9
    and-int/lit8 v2, p1, 0x20

    .line 10
    .line 11
    const-string v3, ""

    .line 12
    .line 13
    const-string v4, "Samsung28VolumeControllerHelper"

    .line 14
    .line 15
    const/4 v5, 0x3

    .line 16
    if-nez v2, :cond_2

    .line 17
    .line 18
    and-int/lit16 v2, p1, 0x200

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v6, -0x1

    .line 30
    :goto_1
    :try_start_0
    invoke-virtual {v1, v5, v6, v2}, Landroid/media/AudioManager;->adjustStreamVolume(III)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catchall_0
    move-exception p2

    .line 35
    invoke-static {v4, v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_2
    :try_start_1
    invoke-virtual {p0}, Lׅ/vk1;->Н()I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    or-int/lit16 p1, p1, 0xa0

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, p2, p1, v2}, Lׅ/ju;->P(IILcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 46
    .line 47
    .line 48
    return p2

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    invoke-static {v4, v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v5}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_3
    invoke-super {p0, p1, p2}, Lׅ/of;->х(IZ)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1
.end method
