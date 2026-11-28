.class public final LSb/V$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LSb/V;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:F

.field public final b:Lg8/a;

.field public final c:Lg8/a;

.field public final d:F

.field public final e:F

.field public final f:F


# direct methods
.method public constructor <init>(FLg8/a;Lg8/a;FFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/V$a;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/V$a;->b:Lg8/a;

    .line 7
    .line 8
    iput-object p3, p0, LSb/V$a;->c:Lg8/a;

    .line 9
    .line 10
    iput p4, p0, LSb/V$a;->d:F

    .line 11
    .line 12
    iput p5, p0, LSb/V$a;->e:F

    .line 13
    .line 14
    iput p6, p0, LSb/V$a;->f:F

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LSb/V$a;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, LSb/V$a;

    .line 10
    .line 11
    iget v0, p1, LSb/V$a;->a:F

    .line 12
    .line 13
    iget v1, p0, LSb/V$a;->a:F

    .line 14
    .line 15
    invoke-static {v1, v0}, LO1/f;->e(FF)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget-object v0, p0, LSb/V$a;->b:Lg8/a;

    .line 23
    .line 24
    iget-object v1, p1, LSb/V$a;->b:Lg8/a;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lg8/a;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    iget-object v0, p0, LSb/V$a;->c:Lg8/a;

    .line 34
    .line 35
    iget-object v1, p1, LSb/V$a;->c:Lg8/a;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lg8/a;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    iget v0, p0, LSb/V$a;->d:F

    .line 45
    .line 46
    iget v1, p1, LSb/V$a;->d:F

    .line 47
    .line 48
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_5

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_5
    iget v0, p0, LSb/V$a;->e:F

    .line 56
    .line 57
    iget v1, p1, LSb/V$a;->e:F

    .line 58
    .line 59
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_6

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_6
    iget p0, p0, LSb/V$a;->f:F

    .line 67
    .line 68
    iget p1, p1, LSb/V$a;->f:F

    .line 69
    .line 70
    invoke-static {p0, p1}, LO1/f;->e(FF)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_7

    .line 75
    .line 76
    :goto_0
    const/4 p0, 0x0

    .line 77
    return p0

    .line 78
    :cond_7
    :goto_1
    const/4 p0, 0x1

    .line 79
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, LSb/V$a;->a:F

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
    iget-object v2, p0, LSb/V$a;->b:Lg8/a;

    .line 11
    .line 12
    invoke-virtual {v2}, Lg8/a;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, LSb/V$a;->c:Lg8/a;

    .line 19
    .line 20
    invoke-virtual {v0}, Lg8/a;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget v2, p0, LSb/V$a;->d:F

    .line 27
    .line 28
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget v2, p0, LSb/V$a;->e:F

    .line 33
    .line 34
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget p0, p0, LSb/V$a;->f:F

    .line 39
    .line 40
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    add-int/2addr p0, v0

    .line 45
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget v0, p0, LSb/V$a;->a:F

    .line 2
    .line 3
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, LSb/V$a;->d:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, LSb/V$a;->e:F

    .line 14
    .line 15
    invoke-static {v2}, LO1/f;->g(F)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget v3, p0, LSb/V$a;->f:F

    .line 20
    .line 21
    invoke-static {v3}, LO1/f;->g(F)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "Size(badgeSize="

    .line 26
    .line 27
    const-string v5, ", monthFontInfo="

    .line 28
    .line 29
    invoke-static {v4, v0, v5}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v4, p0, LSb/V$a;->b:Lg8/a;

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v4, ", dayFontInfo="

    .line 39
    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LSb/V$a;->c:Lg8/a;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p0, ", cornerRadius="

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p0, ", topPadding="

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p0, ", bottomPadding="

    .line 62
    .line 63
    const-string v1, ")"

    .line 64
    .line 65
    invoke-static {v0, v2, p0, v3, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method
