.class public final LNj/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LNj/u0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final b(Landroid/content/Context;)LO1/e;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    .line 10
    .line 11
    new-instance v1, LO1/e;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 22
    .line 23
    invoke-static {v0}, LP1/b;->a(F)LP1/a;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    new-instance v2, LO1/o;

    .line 30
    .line 31
    invoke-direct {v2, v0}, LO1/o;-><init>(F)V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-direct {v1, p0, v0, v2}, LO1/e;-><init>(FFLP1/a;)V

    .line 35
    .line 36
    .line 37
    return-object v1
.end method

.method public static c()LNj/t0;
    .locals 2

    .line 1
    new-instance v0, LNj/t0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LNj/t0;-><init>(LNj/r0;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static final d(II)J
    .locals 4

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "start and end cannot be negative. [start: "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", end: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 v1, 0x5d

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LF1/a;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    int-to-long v0, p0

    .line 37
    const/16 p0, 0x20

    .line 38
    .line 39
    shl-long/2addr v0, p0

    .line 40
    int-to-long p0, p1

    .line 41
    const-wide v2, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr p0, v2

    .line 47
    or-long/2addr p0, v0

    .line 48
    sget v0, Lz1/W;->c:I

    .line 49
    .line 50
    return-wide p0
.end method

.method public static final e(Lei/e;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    .line 1
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNj/r0;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public static f(LNj/r0;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, LL0/a;->c(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-interface {p0, p1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final g(LNj/r0;Lgi/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 3
    .line 4
    .line 5
    invoke-interface {p0, p1}, LNj/r0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public static final h(IJ)J
    .locals 5

    .line 1
    sget v0, Lz1/W;->c:I

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    shr-long v0, p1, v0

    .line 6
    .line 7
    long-to-int v0, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-gez v0, :cond_0

    .line 10
    .line 11
    move v2, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v0

    .line 14
    :goto_0
    if-le v2, p0, :cond_1

    .line 15
    .line 16
    move v2, p0

    .line 17
    :cond_1
    const-wide v3, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v3, p1

    .line 23
    long-to-int v3, v3

    .line 24
    if-gez v3, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move v1, v3

    .line 28
    :goto_1
    if-le v1, p0, :cond_3

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move p0, v1

    .line 32
    :goto_2
    if-ne v2, v0, :cond_5

    .line 33
    .line 34
    if-eq p0, v3, :cond_4

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_4
    return-wide p1

    .line 38
    :cond_5
    :goto_3
    invoke-static {v2, p0}, LNj/u0;->d(II)J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    return-wide p0
.end method

.method public static final i(Lei/e;)V
    .locals 1

    .line 1
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNj/r0;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, LNj/r0;->isActive()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p0}, LNj/r0;->i()Ljava/util/concurrent/CancellationException;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public static j(Ljava/util/ArrayList;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_4

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lt4/o;

    .line 18
    .line 19
    iget-object v2, v2, Lt4/o;->a:Lt4/l;

    .line 20
    .line 21
    iget-object v2, v2, Lt4/l;->g:Lz3/r;

    .line 22
    .line 23
    iget-object v2, v2, Lz3/r;->o:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v2}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const-string p0, "video/mp4"

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    invoke-static {v2}, Lz3/A;->i(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {v2}, Lz3/A;->k(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    const-string v3, "image/heic"

    .line 49
    .line 50
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    const-string v1, "image/heif"

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const-string v3, "image/avif"

    .line 60
    .line 61
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    move-object v1, v3

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    if-eqz v0, :cond_5

    .line 70
    .line 71
    const-string p0, "audio/mp4"

    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_5
    if-eqz v1, :cond_6

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_6
    const-string p0, "application/mp4"

    .line 78
    .line 79
    return-object p0
.end method

.method public static final k(Lei/e;)LNj/r0;
    .locals 3

    .line 1
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LNj/r0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "Current context doesn\'t contain Job in it: "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method

.method public static l(LNj/r0;LNj/w0;)LNj/a0;
    .locals 9

    .line 1
    instance-of v0, p0, LNj/x0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, LNj/x0;

    .line 7
    .line 8
    invoke-virtual {p0, v1, p1}, LNj/x0;->k0(ZLNj/w0;)LNj/a0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p1}, LNj/w0;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    new-instance v2, LNj/v0;

    .line 18
    .line 19
    const-class v5, LNj/w0;

    .line 20
    .line 21
    const-string v6, "invoke"

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    const-string v7, "invoke(Ljava/lang/Throwable;)V"

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    move-object v4, p1

    .line 28
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v0, v1, v2}, LNj/r0;->S(ZZLNj/v0;)LNj/a0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static final m(Lei/e;)Z
    .locals 1

    .line 1
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNj/r0;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, LNj/r0;->isActive()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final n(LS/W0;IIIIILm1/d0;Ljava/util/List;[Lm1/y0;II[II)Lm1/b0;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p7

    .line 10
    .line 11
    move/from16 v10, p10

    .line 12
    .line 13
    int-to-long v5, v3

    .line 14
    sub-int v7, v10, p9

    .line 15
    .line 16
    new-array v8, v7, [I

    .line 17
    .line 18
    move/from16 v12, p9

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v13, 0x0

    .line 22
    const/4 v14, 0x0

    .line 23
    const/4 v15, 0x0

    .line 24
    const/16 v16, 0x0

    .line 25
    .line 26
    const/16 v17, 0x0

    .line 27
    .line 28
    const/16 v18, 0x0

    .line 29
    .line 30
    :goto_0
    const/16 v19, 0x0

    .line 31
    .line 32
    const/16 v20, 0x1

    .line 33
    .line 34
    if-ge v12, v10, :cond_9

    .line 35
    .line 36
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v21

    .line 40
    move-object/from16 v11, v21

    .line 41
    .line 42
    check-cast v11, Lm1/Z;

    .line 43
    .line 44
    move-wide/from16 v22, v5

    .line 45
    .line 46
    invoke-static {v11}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-static {v5}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v14, :cond_3

    .line 55
    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    iget-object v5, v5, LS/X0;->c:LS/F;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    move-object/from16 v5, v19

    .line 62
    .line 63
    :goto_1
    if-eqz v5, :cond_1

    .line 64
    .line 65
    instance-of v5, v5, LS/F$a;

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const/4 v5, 0x0

    .line 69
    :goto_2
    if-eqz v5, :cond_2

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_2
    const/4 v14, 0x0

    .line 73
    goto :goto_4

    .line 74
    :cond_3
    :goto_3
    move/from16 v14, v20

    .line 75
    .line 76
    :goto_4
    cmpl-float v5, v6, v18

    .line 77
    .line 78
    if-lez v5, :cond_4

    .line 79
    .line 80
    add-float v17, v17, v6

    .line 81
    .line 82
    add-int/lit8 v13, v13, 0x1

    .line 83
    .line 84
    move/from16 v21, v12

    .line 85
    .line 86
    goto :goto_8

    .line 87
    :cond_4
    sub-int v5, v1, v15

    .line 88
    .line 89
    aget-object v6, p8, v12

    .line 90
    .line 91
    move/from16 v16, v5

    .line 92
    .line 93
    if-nez v6, :cond_7

    .line 94
    .line 95
    const v5, 0x7fffffff

    .line 96
    .line 97
    .line 98
    if-ne v1, v5, :cond_5

    .line 99
    .line 100
    move/from16 v21, v12

    .line 101
    .line 102
    move/from16 v24, v13

    .line 103
    .line 104
    const v5, 0x7fffffff

    .line 105
    .line 106
    .line 107
    :goto_5
    const/4 v6, 0x0

    .line 108
    goto :goto_6

    .line 109
    :cond_5
    move/from16 v21, v12

    .line 110
    .line 111
    move/from16 v24, v13

    .line 112
    .line 113
    if-gez v16, :cond_6

    .line 114
    .line 115
    const/4 v5, 0x0

    .line 116
    goto :goto_5

    .line 117
    :cond_6
    move/from16 v5, v16

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :goto_6
    invoke-interface {v0, v6, v5, v2, v6}, LS/W0;->c(IIIZ)J

    .line 121
    .line 122
    .line 123
    move-result-wide v12

    .line 124
    invoke-interface {v11, v12, v13}, Lm1/Z;->z(J)Lm1/y0;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    goto :goto_7

    .line 129
    :cond_7
    move/from16 v21, v12

    .line 130
    .line 131
    move/from16 v24, v13

    .line 132
    .line 133
    :goto_7
    invoke-interface {v0, v6}, LS/W0;->d(Lm1/y0;)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    invoke-interface {v0, v6}, LS/W0;->a(Lm1/y0;)I

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    sub-int v12, v21, p9

    .line 142
    .line 143
    aput v5, v8, v12

    .line 144
    .line 145
    sub-int v12, v16, v5

    .line 146
    .line 147
    if-gez v12, :cond_8

    .line 148
    .line 149
    const/4 v12, 0x0

    .line 150
    :cond_8
    invoke-static {v3, v12}, Ljava/lang/Math;->min(II)I

    .line 151
    .line 152
    .line 153
    move-result v16

    .line 154
    add-int v5, v5, v16

    .line 155
    .line 156
    add-int/2addr v15, v5

    .line 157
    invoke-static {v9, v11}, Ljava/lang/Math;->max(II)I

    .line 158
    .line 159
    .line 160
    move-result v9

    .line 161
    aput-object v6, p8, v21

    .line 162
    .line 163
    move/from16 v13, v24

    .line 164
    .line 165
    :goto_8
    add-int/lit8 v12, v21, 0x1

    .line 166
    .line 167
    move-wide/from16 v5, v22

    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_9
    move-wide/from16 v22, v5

    .line 172
    .line 173
    move/from16 v24, v13

    .line 174
    .line 175
    if-nez v24, :cond_a

    .line 176
    .line 177
    sub-int v15, v15, v16

    .line 178
    .line 179
    const/4 v6, 0x0

    .line 180
    goto/16 :goto_11

    .line 181
    .line 182
    :cond_a
    const v5, 0x7fffffff

    .line 183
    .line 184
    .line 185
    if-eq v1, v5, :cond_b

    .line 186
    .line 187
    move v3, v1

    .line 188
    goto :goto_9

    .line 189
    :cond_b
    move/from16 v3, p1

    .line 190
    .line 191
    :goto_9
    add-int/lit8 v13, v24, -0x1

    .line 192
    .line 193
    int-to-long v5, v13

    .line 194
    mul-long v5, v5, v22

    .line 195
    .line 196
    sub-int/2addr v3, v15

    .line 197
    int-to-long v11, v3

    .line 198
    sub-long/2addr v11, v5

    .line 199
    const-wide/16 v22, 0x0

    .line 200
    .line 201
    cmp-long v3, v11, v22

    .line 202
    .line 203
    if-gez v3, :cond_c

    .line 204
    .line 205
    move-wide/from16 v11, v22

    .line 206
    .line 207
    :cond_c
    long-to-float v3, v11

    .line 208
    div-float v3, v3, v17

    .line 209
    .line 210
    move/from16 v13, p9

    .line 211
    .line 212
    :goto_a
    if-ge v13, v10, :cond_d

    .line 213
    .line 214
    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v16

    .line 218
    check-cast v16, Lm1/Z;

    .line 219
    .line 220
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 221
    .line 222
    .line 223
    move-result-object v16

    .line 224
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 225
    .line 226
    .line 227
    move-result v16

    .line 228
    mul-float v16, v16, v3

    .line 229
    .line 230
    invoke-static/range {v16 .. v16}, Ljava/lang/Math;->round(F)I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    move-wide/from16 v16, v5

    .line 235
    .line 236
    int-to-long v5, v1

    .line 237
    sub-long/2addr v11, v5

    .line 238
    add-int/lit8 v13, v13, 0x1

    .line 239
    .line 240
    move/from16 v1, p3

    .line 241
    .line 242
    move-wide/from16 v5, v16

    .line 243
    .line 244
    goto :goto_a

    .line 245
    :cond_d
    move-wide/from16 v16, v5

    .line 246
    .line 247
    move/from16 v1, p9

    .line 248
    .line 249
    const/4 v6, 0x0

    .line 250
    :goto_b
    if-ge v1, v10, :cond_14

    .line 251
    .line 252
    aget-object v5, p8, v1

    .line 253
    .line 254
    if-nez v5, :cond_13

    .line 255
    .line 256
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    check-cast v5, Lm1/Z;

    .line 261
    .line 262
    invoke-static {v5}, Lcom/apple/android/music/library3/X0;->d(Lm1/u;)LS/X0;

    .line 263
    .line 264
    .line 265
    move-result-object v13

    .line 266
    invoke-static {v13}, Lcom/apple/android/music/library3/X0;->e(LS/X0;)F

    .line 267
    .line 268
    .line 269
    move-result v21

    .line 270
    cmpl-float v22, v21, v18

    .line 271
    .line 272
    if-lez v22, :cond_e

    .line 273
    .line 274
    move/from16 v22, v20

    .line 275
    .line 276
    goto :goto_c

    .line 277
    :cond_e
    const/16 v22, 0x0

    .line 278
    .line 279
    :goto_c
    if-nez v22, :cond_f

    .line 280
    .line 281
    const-string v22, "All weights <= 0 should have placeables"

    .line 282
    .line 283
    invoke-static/range {v22 .. v22}, LT/a;->b(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    :cond_f
    move/from16 v22, v1

    .line 287
    .line 288
    invoke-static {v11, v12}, Ljava/lang/Long;->signum(J)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    move/from16 p5, v3

    .line 293
    .line 294
    int-to-long v3, v1

    .line 295
    sub-long/2addr v11, v3

    .line 296
    mul-float v3, p5, v21

    .line 297
    .line 298
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    add-int/2addr v3, v1

    .line 303
    const/4 v1, 0x0

    .line 304
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 305
    .line 306
    .line 307
    move-result v3

    .line 308
    if-eqz v13, :cond_10

    .line 309
    .line 310
    iget-boolean v4, v13, LS/X0;->b:Z

    .line 311
    .line 312
    goto :goto_d

    .line 313
    :cond_10
    move/from16 v4, v20

    .line 314
    .line 315
    :goto_d
    if-eqz v4, :cond_11

    .line 316
    .line 317
    const v4, 0x7fffffff

    .line 318
    .line 319
    .line 320
    if-eq v3, v4, :cond_12

    .line 321
    .line 322
    move v13, v3

    .line 323
    :goto_e
    move/from16 v1, v20

    .line 324
    .line 325
    goto :goto_f

    .line 326
    :cond_11
    const v4, 0x7fffffff

    .line 327
    .line 328
    .line 329
    :cond_12
    move v13, v1

    .line 330
    goto :goto_e

    .line 331
    :goto_f
    invoke-interface {v0, v13, v3, v2, v1}, LS/W0;->c(IIIZ)J

    .line 332
    .line 333
    .line 334
    move-result-wide v3

    .line 335
    invoke-interface {v5, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-interface {v0, v3}, LS/W0;->d(Lm1/y0;)I

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    invoke-interface {v0, v3}, LS/W0;->a(Lm1/y0;)I

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    sub-int v13, v22, p9

    .line 348
    .line 349
    aput v4, v8, v13

    .line 350
    .line 351
    add-int/2addr v6, v4

    .line 352
    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    .line 353
    .line 354
    .line 355
    move-result v4

    .line 356
    aput-object v3, p8, v22

    .line 357
    .line 358
    move v9, v4

    .line 359
    goto :goto_10

    .line 360
    :cond_13
    move/from16 v22, v1

    .line 361
    .line 362
    move/from16 p5, v3

    .line 363
    .line 364
    move/from16 v1, v20

    .line 365
    .line 366
    :goto_10
    add-int/lit8 v3, v22, 0x1

    .line 367
    .line 368
    move-object/from16 v4, p7

    .line 369
    .line 370
    move/from16 v20, v1

    .line 371
    .line 372
    move v1, v3

    .line 373
    move/from16 v3, p5

    .line 374
    .line 375
    goto :goto_b

    .line 376
    :cond_14
    int-to-long v1, v6

    .line 377
    add-long v1, v1, v16

    .line 378
    .line 379
    long-to-int v6, v1

    .line 380
    sub-int v1, p3, v15

    .line 381
    .line 382
    if-gez v6, :cond_15

    .line 383
    .line 384
    const/4 v6, 0x0

    .line 385
    :cond_15
    if-le v6, v1, :cond_16

    .line 386
    .line 387
    move v6, v1

    .line 388
    :cond_16
    :goto_11
    if-eqz v14, :cond_1e

    .line 389
    .line 390
    move/from16 v3, p9

    .line 391
    .line 392
    const/4 v1, 0x0

    .line 393
    const/4 v2, 0x0

    .line 394
    :goto_12
    if-ge v3, v10, :cond_1d

    .line 395
    .line 396
    aget-object v4, p8, v3

    .line 397
    .line 398
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    invoke-interface {v4}, Lm1/e0;->d()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    instance-of v11, v5, LS/X0;

    .line 406
    .line 407
    if-eqz v11, :cond_17

    .line 408
    .line 409
    check-cast v5, LS/X0;

    .line 410
    .line 411
    goto :goto_13

    .line 412
    :cond_17
    move-object/from16 v5, v19

    .line 413
    .line 414
    :goto_13
    if-eqz v5, :cond_18

    .line 415
    .line 416
    iget-object v5, v5, LS/X0;->c:LS/F;

    .line 417
    .line 418
    goto :goto_14

    .line 419
    :cond_18
    move-object/from16 v5, v19

    .line 420
    .line 421
    :goto_14
    if-eqz v5, :cond_19

    .line 422
    .line 423
    invoke-virtual {v5, v4}, LS/F;->b(Lm1/y0;)Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    goto :goto_15

    .line 428
    :cond_19
    move-object/from16 v5, v19

    .line 429
    .line 430
    :goto_15
    if-eqz v5, :cond_1c

    .line 431
    .line 432
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 433
    .line 434
    .line 435
    move-result v11

    .line 436
    invoke-interface {v0, v4}, LS/W0;->a(Lm1/y0;)I

    .line 437
    .line 438
    .line 439
    move-result v4

    .line 440
    const/high16 v12, -0x80000000

    .line 441
    .line 442
    if-eq v11, v12, :cond_1a

    .line 443
    .line 444
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 445
    .line 446
    .line 447
    move-result v5

    .line 448
    goto :goto_16

    .line 449
    :cond_1a
    const/4 v5, 0x0

    .line 450
    :goto_16
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    if-eq v11, v12, :cond_1b

    .line 455
    .line 456
    goto :goto_17

    .line 457
    :cond_1b
    move v11, v4

    .line 458
    :goto_17
    sub-int/2addr v4, v11

    .line 459
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    :cond_1c
    add-int/lit8 v3, v3, 0x1

    .line 464
    .line 465
    goto :goto_12

    .line 466
    :cond_1d
    move v3, v1

    .line 467
    goto :goto_18

    .line 468
    :cond_1e
    const/4 v2, 0x0

    .line 469
    const/4 v3, 0x0

    .line 470
    :goto_18
    add-int/2addr v15, v6

    .line 471
    if-gez v15, :cond_1f

    .line 472
    .line 473
    const/4 v11, 0x0

    .line 474
    :goto_19
    move/from16 v1, p1

    .line 475
    .line 476
    goto :goto_1a

    .line 477
    :cond_1f
    move v11, v15

    .line 478
    goto :goto_19

    .line 479
    :goto_1a
    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    .line 480
    .line 481
    .line 482
    move-result v5

    .line 483
    add-int/2addr v2, v3

    .line 484
    move/from16 v1, p2

    .line 485
    .line 486
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 487
    .line 488
    .line 489
    move-result v1

    .line 490
    invoke-static {v9, v1}, Ljava/lang/Math;->max(II)I

    .line 491
    .line 492
    .line 493
    move-result v6

    .line 494
    new-array v4, v7, [I

    .line 495
    .line 496
    move-object/from16 v2, p6

    .line 497
    .line 498
    invoke-interface {v0, v5, v8, v4, v2}, LS/W0;->b(I[I[ILm1/d0;)V

    .line 499
    .line 500
    .line 501
    move-object/from16 v1, p8

    .line 502
    .line 503
    move/from16 v9, p9

    .line 504
    .line 505
    move-object/from16 v7, p11

    .line 506
    .line 507
    move/from16 v8, p12

    .line 508
    .line 509
    invoke-interface/range {v0 .. v10}, LS/W0;->e([Lm1/y0;Lm1/d0;I[III[IIII)Lm1/b0;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    return-object v0
.end method

.method public static final o(JLjava/lang/CharSequence;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lz1/W;->g(J)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Lz1/W;->f(J)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-interface {p2, v0, p0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final p(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
    .locals 1

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LNj/u0;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->Y()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/m5;->b:Lcom/google/android/gms/internal/measurement/m5;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m5;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/android/gms/internal/measurement/q5;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/q5;->a()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method
