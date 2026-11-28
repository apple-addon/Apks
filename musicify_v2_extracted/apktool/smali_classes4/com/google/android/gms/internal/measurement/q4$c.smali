.class public final Lcom/google/android/gms/internal/measurement/q4$c;
.super Lcom/google/android/gms/internal/measurement/q4$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/internal/measurement/q4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# virtual methods
.method public final a(JLjava/lang/Object;)D
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/q4$b;->k(JLjava/lang/Object;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public final c(Ljava/lang/Object;JB)V
    .locals 0

    .line 1
    sget-boolean p0, Lcom/google/android/gms/internal/measurement/q4;->g:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, p2, p3, p4}, Lcom/google/android/gms/internal/measurement/q4;->g(Ljava/lang/Object;JB)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {p1, p2, p3, p4}, Lcom/google/android/gms/internal/measurement/q4;->h(Ljava/lang/Object;JB)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final d(Ljava/lang/Object;JD)V
    .locals 0

    .line 1
    invoke-static {p4, p5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2
    .line 3
    .line 4
    move-result-wide p4

    .line 5
    invoke-virtual/range {p0 .. p5}, Lcom/google/android/gms/internal/measurement/q4$b;->f(Ljava/lang/Object;JJ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final e(Ljava/lang/Object;JF)V
    .locals 0

    .line 1
    invoke-static {p4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    invoke-virtual {p0, p4, p2, p3, p1}, Lcom/google/android/gms/internal/measurement/q4$b;->b(IJLjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g(ZJLjava/lang/Object;)V
    .locals 0

    .line 1
    sget-boolean p0, Lcom/google/android/gms/internal/measurement/q4;->g:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    int-to-byte p0, p1

    .line 6
    invoke-static {p4, p2, p3, p0}, Lcom/google/android/gms/internal/measurement/q4;->g(Ljava/lang/Object;JB)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    int-to-byte p0, p1

    .line 11
    invoke-static {p4, p2, p3, p0}, Lcom/google/android/gms/internal/measurement/q4;->h(Ljava/lang/Object;JB)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final h(JLjava/lang/Object;)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final i(JLjava/lang/Object;)Z
    .locals 7

    .line 1
    sget-boolean p0, Lcom/google/android/gms/internal/measurement/q4;->g:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x3

    .line 6
    const-wide/16 v3, 0x3

    .line 7
    .line 8
    const-wide/16 v5, -0x4

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    and-long/2addr v5, p1

    .line 13
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 14
    .line 15
    invoke-virtual {p0, v5, v6, p3}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    not-long p1, p1

    .line 20
    and-long/2addr p1, v3

    .line 21
    shl-long/2addr p1, v2

    .line 22
    long-to-int p1, p1

    .line 23
    ushr-int/2addr p0, p1

    .line 24
    int-to-byte p0, p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    return v1

    .line 28
    :cond_0
    return v0

    .line 29
    :cond_1
    and-long/2addr v5, p1

    .line 30
    sget-object p0, Lcom/google/android/gms/internal/measurement/q4;->c:Lcom/google/android/gms/internal/measurement/q4$b;

    .line 31
    .line 32
    invoke-virtual {p0, v5, v6, p3}, Lcom/google/android/gms/internal/measurement/q4$b;->j(JLjava/lang/Object;)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    and-long/2addr p1, v3

    .line 37
    shl-long/2addr p1, v2

    .line 38
    long-to-int p1, p1

    .line 39
    ushr-int/2addr p0, p1

    .line 40
    int-to-byte p0, p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    return v1

    .line 44
    :cond_2
    return v0
.end method
