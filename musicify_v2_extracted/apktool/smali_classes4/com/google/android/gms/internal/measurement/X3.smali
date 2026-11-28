.class public final Lcom/google/android/gms/internal/measurement/X3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/f4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/measurement/f4<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/google/android/gms/internal/measurement/T3;

.field public final b:Z


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/T3;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 5
    .line 6
    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/X3;->b:Z

    .line 7
    .line 8
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/X3;->a:Lcom/google/android/gms/internal/measurement/T3;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/android/gms/internal/measurement/t3;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/X3;->a:Lcom/google/android/gms/internal/measurement/T3;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/t3;->l(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/T3;->b()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t3$b;->j()Lcom/google/android/gms/internal/measurement/t3;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m3;->f()Z

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    move-object p0, p1

    .line 2
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/o4;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/o4;->e:Z

    .line 12
    .line 13
    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 14
    .line 15
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m3;->e()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final d(Lcom/google/android/gms/internal/measurement/t3;)I
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/o4;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-boolean p0, p0, Lcom/google/android/gms/internal/measurement/X3;->b:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 12
    .line 13
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 14
    .line 15
    mul-int/lit8 v0, v0, 0x35

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/m3;->a:Lcom/google/android/gms/internal/measurement/i4;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g4;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    add-int/2addr p0, v0

    .line 24
    return p0

    .line 25
    :cond_0
    return v0
.end method

.method public final e(Lcom/google/android/gms/internal/measurement/Q2;)I
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3;

    .line 3
    .line 4
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 5
    .line 6
    iget v1, v0, Lcom/google/android/gms/internal/measurement/o4;->d:I

    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    move v1, v3

    .line 14
    move v2, v1

    .line 15
    :goto_0
    iget v4, v0, Lcom/google/android/gms/internal/measurement/o4;->a:I

    .line 16
    .line 17
    if-ge v2, v4, :cond_1

    .line 18
    .line 19
    iget-object v4, v0, Lcom/google/android/gms/internal/measurement/o4;->b:[I

    .line 20
    .line 21
    aget v4, v4, v2

    .line 22
    .line 23
    const/4 v5, 0x3

    .line 24
    ushr-int/2addr v4, v5

    .line 25
    iget-object v6, v0, Lcom/google/android/gms/internal/measurement/o4;->c:[Ljava/lang/Object;

    .line 26
    .line 27
    aget-object v6, v6, v2

    .line 28
    .line 29
    check-cast v6, Lcom/google/android/gms/internal/measurement/X2;

    .line 30
    .line 31
    const/16 v7, 0x8

    .line 32
    .line 33
    invoke-static {v7}, Lcom/google/android/gms/internal/measurement/e3;->m1(I)I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    shl-int/lit8 v7, v7, 0x1

    .line 38
    .line 39
    const/4 v8, 0x2

    .line 40
    invoke-static {v8, v4}, Lcom/google/android/gms/internal/measurement/e3;->n1(II)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    add-int/2addr v4, v7

    .line 45
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/e3;->j1(ILcom/google/android/gms/internal/measurement/X2;)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    add-int/2addr v5, v4

    .line 50
    add-int/2addr v1, v5

    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iput v1, v0, Lcom/google/android/gms/internal/measurement/o4;->d:I

    .line 55
    .line 56
    :goto_1
    iget-boolean p0, p0, Lcom/google/android/gms/internal/measurement/X3;->b:Z

    .line 57
    .line 58
    if-eqz p0, :cond_4

    .line 59
    .line 60
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 61
    .line 62
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 63
    .line 64
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/m3;->a:Lcom/google/android/gms/internal/measurement/i4;

    .line 65
    .line 66
    iget p1, p0, Lcom/google/android/gms/internal/measurement/g4;->b:I

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    if-gtz p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/g4;->f()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_2

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Ljava/util/Map$Entry;

    .line 91
    .line 92
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/m3;->a(Ljava/util/Map$Entry;)I

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_3
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/measurement/g4;->b(I)Lcom/google/android/gms/internal/measurement/j4;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/m3;->a(Ljava/util/Map$Entry;)I

    .line 101
    .line 102
    .line 103
    throw v0

    .line 104
    :cond_4
    :goto_2
    return v1
.end method

.method public final f(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/D4;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/android/gms/internal/measurement/D4;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object p0, p1

    .line 2
    check-cast p0, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/m3;->d()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3;

    .line 17
    .line 18
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    :goto_0
    iget v0, p0, Lcom/google/android/gms/internal/measurement/o4;->a:I

    .line 28
    .line 29
    if-ge p1, v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/o4;->b:[I

    .line 32
    .line 33
    aget v0, v0, p1

    .line 34
    .line 35
    ushr-int/lit8 v0, v0, 0x3

    .line 36
    .line 37
    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/o4;->c:[Ljava/lang/Object;

    .line 38
    .line 39
    aget-object v1, v1, p1

    .line 40
    .line 41
    move-object v2, p2

    .line 42
    check-cast v2, Lcom/google/android/gms/internal/measurement/g3;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    instance-of v3, v1, Lcom/google/android/gms/internal/measurement/X2;

    .line 48
    .line 49
    const/4 v4, 0x4

    .line 50
    const/4 v5, 0x2

    .line 51
    const/4 v6, 0x3

    .line 52
    const/4 v7, 0x1

    .line 53
    iget-object v2, v2, Lcom/google/android/gms/internal/measurement/g3;->a:Lcom/google/android/gms/internal/measurement/e3$a;

    .line 54
    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    check-cast v1, Lcom/google/android/gms/internal/measurement/X2;

    .line 58
    .line 59
    invoke-virtual {v2, v7, v6}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v6, v1}, Lcom/google/android/gms/internal/measurement/e3$a;->v1(ILcom/google/android/gms/internal/measurement/X2;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v7, v4}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    check-cast v1, Lcom/google/android/gms/internal/measurement/T3;

    .line 73
    .line 74
    invoke-virtual {v2, v7, v6}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v5, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->G1(II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v6, v5}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v1}, Lcom/google/android/gms/internal/measurement/T3;->c()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/measurement/e3$a;->E1(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1, v2}, Lcom/google/android/gms/internal/measurement/T3;->f(Lcom/google/android/gms/internal/measurement/e3$a;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v7, v4}, Lcom/google/android/gms/internal/measurement/e3$a;->F1(II)V

    .line 94
    .line 95
    .line 96
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    return-void

    .line 100
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    check-cast p0, Ljava/util/Map$Entry;

    .line 105
    .line 106
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Lcom/google/android/gms/internal/measurement/o3;

    .line 111
    .line 112
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/o3;->c()Lcom/google/android/gms/internal/measurement/B4;

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x0

    .line 116
    throw p0
.end method

.method public final g(Ljava/lang/Object;[BIILcom/google/android/gms/internal/measurement/W2;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/android/gms/internal/measurement/W2;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move/from16 v3, p4

    .line 4
    .line 5
    move-object/from16 v5, p5

    .line 6
    .line 7
    const/4 v6, 0x3

    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3;

    .line 11
    .line 12
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 13
    .line 14
    sget-object v4, Lcom/google/android/gms/internal/measurement/o4;->f:Lcom/google/android/gms/internal/measurement/o4;

    .line 15
    .line 16
    if-ne v2, v4, :cond_0

    .line 17
    .line 18
    new-instance v2, Lcom/google/android/gms/internal/measurement/o4;

    .line 19
    .line 20
    invoke-direct {v2}, Lcom/google/android/gms/internal/measurement/o4;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v2, v0, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 24
    .line 25
    :cond_0
    move-object v4, v2

    .line 26
    move-object/from16 v0, p1

    .line 27
    .line 28
    check-cast v0, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3$d;->t()Lcom/google/android/gms/internal/measurement/m3;

    .line 31
    .line 32
    .line 33
    move/from16 v0, p3

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v0, v3, :cond_a

    .line 37
    .line 38
    move-object v8, v2

    .line 39
    invoke-static {v1, v0, v5}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget v0, v5, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 44
    .line 45
    const/16 v9, 0xb

    .line 46
    .line 47
    move-object/from16 v10, p0

    .line 48
    .line 49
    iget-object v11, v10, Lcom/google/android/gms/internal/measurement/X3;->a:Lcom/google/android/gms/internal/measurement/T3;

    .line 50
    .line 51
    const/4 v12, 0x2

    .line 52
    iget-object v13, v5, Lcom/google/android/gms/internal/measurement/W2;->d:Lcom/google/android/gms/internal/measurement/h3;

    .line 53
    .line 54
    if-eq v0, v9, :cond_3

    .line 55
    .line 56
    and-int/lit8 v9, v0, 0x7

    .line 57
    .line 58
    if-ne v9, v12, :cond_2

    .line 59
    .line 60
    ushr-int/lit8 v8, v0, 0x3

    .line 61
    .line 62
    invoke-virtual {v13, v11, v8}, Lcom/google/android/gms/internal/measurement/h3;->a(Lcom/google/android/gms/internal/measurement/T3;I)Lcom/google/android/gms/internal/measurement/t3$f;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    if-nez v8, :cond_1

    .line 67
    .line 68
    invoke-static/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/T2;->c(I[BIILcom/google/android/gms/internal/measurement/o4;Lcom/google/android/gms/internal/measurement/W2;)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    :goto_1
    move-object v2, v8

    .line 73
    goto :goto_0

    .line 74
    :cond_1
    sget-object v0, Lcom/google/android/gms/internal/measurement/d4;->c:Lcom/google/android/gms/internal/measurement/d4;

    .line 75
    .line 76
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    invoke-static {v0, v1, v2, v3, v5}, Lcom/google/android/gms/internal/measurement/T2;->a(I[BIILcom/google/android/gms/internal/measurement/W2;)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    const/4 v0, 0x0

    .line 88
    const/4 v9, 0x0

    .line 89
    :goto_2
    if-ge v2, v3, :cond_8

    .line 90
    .line 91
    invoke-static {v1, v2, v5}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    iget v14, v5, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 96
    .line 97
    ushr-int/lit8 v15, v14, 0x3

    .line 98
    .line 99
    and-int/lit8 v7, v14, 0x7

    .line 100
    .line 101
    if-eq v15, v12, :cond_6

    .line 102
    .line 103
    if-eq v15, v6, :cond_4

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_4
    if-nez v8, :cond_5

    .line 107
    .line 108
    if-ne v7, v12, :cond_7

    .line 109
    .line 110
    invoke-static {v1, v2, v5}, Lcom/google/android/gms/internal/measurement/T2;->g([BILcom/google/android/gms/internal/measurement/W2;)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/W2;->c:Ljava/lang/Object;

    .line 115
    .line 116
    move-object v9, v7

    .line 117
    check-cast v9, Lcom/google/android/gms/internal/measurement/X2;

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    sget-object v0, Lcom/google/android/gms/internal/measurement/d4;->c:Lcom/google/android/gms/internal/measurement/d4;

    .line 121
    .line 122
    new-instance v0, Ljava/lang/NoSuchMethodError;

    .line 123
    .line 124
    invoke-direct {v0}, Ljava/lang/NoSuchMethodError;-><init>()V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_6
    if-nez v7, :cond_7

    .line 129
    .line 130
    invoke-static {v1, v2, v5}, Lcom/google/android/gms/internal/measurement/T2;->j([BILcom/google/android/gms/internal/measurement/W2;)I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    iget v0, v5, Lcom/google/android/gms/internal/measurement/W2;->a:I

    .line 135
    .line 136
    invoke-virtual {v13, v11, v0}, Lcom/google/android/gms/internal/measurement/h3;->a(Lcom/google/android/gms/internal/measurement/T3;I)Lcom/google/android/gms/internal/measurement/t3$f;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    goto :goto_2

    .line 141
    :cond_7
    :goto_3
    const/16 v7, 0xc

    .line 142
    .line 143
    if-eq v14, v7, :cond_8

    .line 144
    .line 145
    invoke-static {v14, v1, v2, v3, v5}, Lcom/google/android/gms/internal/measurement/T2;->a(I[BIILcom/google/android/gms/internal/measurement/W2;)I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    goto :goto_2

    .line 150
    :cond_8
    if-eqz v9, :cond_9

    .line 151
    .line 152
    shl-int/2addr v0, v6

    .line 153
    or-int/2addr v0, v12

    .line 154
    invoke-virtual {v4, v0, v9}, Lcom/google/android/gms/internal/measurement/o4;->c(ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_9
    move v0, v2

    .line 158
    goto :goto_1

    .line 159
    :cond_a
    if-ne v0, v3, :cond_b

    .line 160
    .line 161
    return-void

    .line 162
    :cond_b
    invoke-static {}, Lcom/google/android/gms/internal/measurement/B3;->c()Lcom/google/android/gms/internal/measurement/B3;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    throw v0
.end method

.method public final h(Lcom/google/android/gms/internal/measurement/t3;Lcom/google/android/gms/internal/measurement/t3;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 2
    .line 3
    iget-object v1, p2, Lcom/google/android/gms/internal/measurement/t3;->zzb:Lcom/google/android/gms/internal/measurement/o4;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/o4;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    iget-boolean p0, p0, Lcom/google/android/gms/internal/measurement/X3;->b:Z

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    check-cast p1, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 18
    .line 19
    iget-object p0, p1, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 20
    .line 21
    check-cast p2, Lcom/google/android/gms/internal/measurement/t3$d;

    .line 22
    .line 23
    iget-object p1, p2, Lcom/google/android/gms/internal/measurement/t3$d;->zzc:Lcom/google/android/gms/internal/measurement/m3;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/measurement/m3;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_1
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h4;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Lcom/google/android/gms/internal/measurement/X3;->b:Z

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    sget-object p0, Lcom/google/android/gms/internal/measurement/j3;->a:Lcom/google/android/gms/internal/measurement/k3;

    .line 9
    .line 10
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/h4;->b(Lcom/google/android/gms/internal/measurement/k3;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
