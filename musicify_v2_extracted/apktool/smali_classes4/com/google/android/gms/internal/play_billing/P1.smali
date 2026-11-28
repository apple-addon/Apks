.class public final Lcom/google/android/gms/internal/play_billing/P1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/T1;


# instance fields
.field public final a:Lcom/google/android/gms/internal/play_billing/L1;

.field public final b:Z


# direct methods
.method public constructor <init>(LGj/r;Lcom/google/android/gms/internal/play_billing/L1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of p1, p2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 5
    .line 6
    iput-boolean p1, p0, Lcom/google/android/gms/internal/play_billing/P1;->b:Z

    .line 7
    .line 8
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/P1;->a:Lcom/google/android/gms/internal/play_billing/L1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    move-object p0, p1

    .line 2
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/f2;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/f2;->e:Z

    .line 12
    .line 13
    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 14
    .line 15
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->c()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/U1;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/P1;->b:Z

    .line 5
    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    check-cast p2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 9
    .line 10
    iget-object p0, p2, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    throw p0

    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 2
    .line 3
    iget-object v1, p2, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/f2;->equals(Ljava/lang/Object;)Z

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
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/P1;->b:Z

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 18
    .line 19
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 20
    .line 21
    check-cast p2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 22
    .line 23
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/h1;->equals(Ljava/lang/Object;)Z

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

.method public final d()Lcom/google/android/gms/internal/play_billing/p1;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/P1;->a:Lcom/google/android/gms/internal/play_billing/L1;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/p1;->o()Lcom/google/android/gms/internal/play_billing/p1;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p0}, Lcom/google/android/gms/internal/play_billing/L1;->m()Lcom/google/android/gms/internal/play_billing/l1;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/l1;->c()Lcom/google/android/gms/internal/play_billing/p1;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final e(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 2
    .line 3
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->e()Z

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object p0, p1

    .line 2
    check-cast p0, Lcom/google/android/gms/internal/play_billing/m1;

    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->b()Ljava/util/Iterator;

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
    check-cast p1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 17
    .line 18
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    :goto_0
    iget v0, p0, Lcom/google/android/gms/internal/play_billing/f2;->a:I

    .line 22
    .line 23
    if-ge p1, v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/f2;->b:[I

    .line 26
    .line 27
    aget v0, v0, p1

    .line 28
    .line 29
    ushr-int/lit8 v0, v0, 0x3

    .line 30
    .line 31
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/f2;->c:[Ljava/lang/Object;

    .line 32
    .line 33
    aget-object v1, v1, p1

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    instance-of v2, v1, Lcom/google/android/gms/internal/play_billing/U0;

    .line 39
    .line 40
    iget-object v3, p2, Lcom/google/android/gms/internal/play_billing/Y0;->a:Lcom/google/android/gms/internal/play_billing/W0;

    .line 41
    .line 42
    const/16 v4, 0xc

    .line 43
    .line 44
    const/4 v5, 0x2

    .line 45
    const/16 v6, 0xb

    .line 46
    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    check-cast v1, Lcom/google/android/gms/internal/play_billing/U0;

    .line 50
    .line 51
    invoke-virtual {v3, v6}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v5, v0}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x3

    .line 58
    invoke-virtual {v3, v0, v1}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    check-cast v1, Lcom/google/android/gms/internal/play_billing/L1;

    .line 66
    .line 67
    invoke-virtual {v3, v6}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v5, v0}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 71
    .line 72
    .line 73
    const/16 v0, 0x1a

    .line 74
    .line 75
    invoke-virtual {v3, v0}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/play_billing/W0;->n(Lcom/google/android/gms/internal/play_billing/L1;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 82
    .line 83
    .line 84
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    return-void

    .line 88
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Ljava/util/Map$Entry;

    .line 93
    .line 94
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/google/android/gms/internal/play_billing/g1;

    .line 99
    .line 100
    invoke-interface {p0}, Lcom/google/android/gms/internal/play_billing/g1;->c()Lcom/google/android/gms/internal/play_billing/s2;

    .line 101
    .line 102
    .line 103
    const/4 p0, 0x0

    .line 104
    throw p0
.end method

.method public final g(Lcom/google/android/gms/internal/play_billing/p1;)I
    .locals 8

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/f2;->d:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-ne v1, v2, :cond_1

    .line 8
    .line 9
    move v1, v3

    .line 10
    move v2, v1

    .line 11
    :goto_0
    iget v4, v0, Lcom/google/android/gms/internal/play_billing/f2;->a:I

    .line 12
    .line 13
    if-ge v2, v4, :cond_0

    .line 14
    .line 15
    iget-object v4, v0, Lcom/google/android/gms/internal/play_billing/f2;->b:[I

    .line 16
    .line 17
    aget v4, v4, v2

    .line 18
    .line 19
    ushr-int/lit8 v4, v4, 0x3

    .line 20
    .line 21
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/f2;->c:[Ljava/lang/Object;

    .line 22
    .line 23
    aget-object v5, v5, v2

    .line 24
    .line 25
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 26
    .line 27
    const/16 v6, 0x8

    .line 28
    .line 29
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    add-int/2addr v6, v6

    .line 34
    const/16 v7, 0x10

    .line 35
    .line 36
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    add-int/2addr v4, v7

    .line 45
    const/16 v7, 0x18

    .line 46
    .line 47
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    invoke-static {v5, v5, v7}, LC3/k;->a(III)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    add-int/2addr v6, v4

    .line 60
    add-int/2addr v6, v5

    .line 61
    add-int/2addr v1, v6

    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iput v1, v0, Lcom/google/android/gms/internal/play_billing/f2;->d:I

    .line 66
    .line 67
    :cond_1
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/P1;->b:Z

    .line 68
    .line 69
    if-eqz p0, :cond_4

    .line 70
    .line 71
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 72
    .line 73
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 74
    .line 75
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 76
    .line 77
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/Z1;->b:I

    .line 78
    .line 79
    const/4 v0, 0x0

    .line 80
    if-gtz p1, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->b()Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_2

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Ljava/util/Map$Entry;

    .line 102
    .line 103
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/h1;->g(Ljava/util/Map$Entry;)I

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_3
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/play_billing/Z1;->d(I)Lcom/google/android/gms/internal/play_billing/W1;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/h1;->g(Ljava/util/Map$Entry;)I

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :cond_4
    :goto_1
    return v1
.end method

.method public final h(Lcom/google/android/gms/internal/play_billing/p1;)I
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/f2;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/P1;->b:Z

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 12
    .line 13
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 14
    .line 15
    mul-int/lit8 v0, v0, 0x35

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->hashCode()I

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

.method public final i(Ljava/lang/Object;[BIILcom/google/android/gms/internal/play_billing/N0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object p0, p1

    .line 2
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 3
    .line 4
    iget-object p2, p0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 5
    .line 6
    sget-object p3, Lcom/google/android/gms/internal/play_billing/f2;->f:Lcom/google/android/gms/internal/play_billing/f2;

    .line 7
    .line 8
    if-eq p2, p3, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f2;->b()Lcom/google/android/gms/internal/play_billing/f2;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 16
    .line 17
    :goto_0
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method
