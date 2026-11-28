.class public final Lq0/F;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lq0/F;->a:F

    .line 5
    .line 6
    iput p2, p0, Lq0/F;->b:F

    .line 7
    .line 8
    iput p3, p0, Lq0/F;->c:F

    .line 9
    .line 10
    iput p4, p0, Lq0/F;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lq0/F;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, Lq0/F;

    .line 11
    .line 12
    iget v0, p1, Lq0/F;->a:F

    .line 13
    .line 14
    iget v1, p0, Lq0/F;->a:F

    .line 15
    .line 16
    invoke-static {v1, v0}, LO1/f;->e(FF)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    iget v0, p0, Lq0/F;->b:F

    .line 24
    .line 25
    iget v1, p1, Lq0/F;->b:F

    .line 26
    .line 27
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    iget v0, p0, Lq0/F;->c:F

    .line 35
    .line 36
    iget v1, p1, Lq0/F;->c:F

    .line 37
    .line 38
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    :goto_0
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_4
    iget p0, p0, Lq0/F;->d:F

    .line 47
    .line 48
    iget p1, p1, Lq0/F;->d:F

    .line 49
    .line 50
    invoke-static {p0, p1}, LO1/f;->e(FF)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lq0/F;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lq0/F;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, Lq0/F;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget p0, p0, Lq0/F;->d:F

    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/2addr p0, v0

    .line 29
    return p0
.end method
