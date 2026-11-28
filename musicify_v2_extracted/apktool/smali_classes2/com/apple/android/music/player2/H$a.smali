.class public final Lcom/apple/android/music/player2/H$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player2/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:F

.field public final b:F

.field public final c:J

.field public final d:J

.field public final e:LV0/y;

.field public final f:LV0/y;


# direct methods
.method public constructor <init>(FFJJLV0/y;LV0/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player2/H$a;->a:F

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player2/H$a;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/player2/H$a;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lcom/apple/android/music/player2/H$a;->d:J

    .line 11
    .line 12
    iput-object p7, p0, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 13
    .line 14
    iput-object p8, p0, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/player2/H$a;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/player2/H$a;

    .line 10
    .line 11
    iget v0, p1, Lcom/apple/android/music/player2/H$a;->a:F

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/player2/H$a;->a:F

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
    iget v0, p0, Lcom/apple/android/music/player2/H$a;->b:F

    .line 23
    .line 24
    iget v1, p1, Lcom/apple/android/music/player2/H$a;->b:F

    .line 25
    .line 26
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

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
    iget-wide v0, p0, Lcom/apple/android/music/player2/H$a;->c:J

    .line 34
    .line 35
    iget-wide v2, p1, Lcom/apple/android/music/player2/H$a;->c:J

    .line 36
    .line 37
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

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
    iget-wide v0, p0, Lcom/apple/android/music/player2/H$a;->d:J

    .line 45
    .line 46
    iget-wide v2, p1, Lcom/apple/android/music/player2/H$a;->d:J

    .line 47
    .line 48
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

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
    iget-object v0, p0, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 56
    .line 57
    iget-object v1, p1, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, LV0/y;->equals(Ljava/lang/Object;)Z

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
    iget-object p0, p0, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 67
    .line 68
    iget-object p1, p1, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LV0/y;->equals(Ljava/lang/Object;)Z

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
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/player2/H$a;->a:F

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
    iget v2, p0, Lcom/apple/android/music/player2/H$a;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sget v2, LV0/y;->j:I

    .line 17
    .line 18
    iget-wide v2, p0, Lcom/apple/android/music/player2/H$a;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Lcom/apple/android/music/player2/H$a;->d:J

    .line 25
    .line 26
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v2, 0x0

    .line 31
    iget-object v3, p0, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 32
    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    move v3, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-wide v3, v3, LV0/y;->a:J

    .line 38
    .line 39
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_0
    add-int/2addr v0, v3

    .line 44
    mul-int/2addr v0, v1

    .line 45
    iget-object p0, p0, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 46
    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-wide v1, p0, LV0/y;->a:J

    .line 51
    .line 52
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :goto_1
    add-int/2addr v0, v2

    .line 57
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/player2/H$a;->a:F

    .line 2
    .line 3
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/apple/android/music/player2/H$a;->b:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v2, p0, Lcom/apple/android/music/player2/H$a;->c:J

    .line 14
    .line 15
    invoke-static {v2, v3}, LV0/y;->i(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-wide v3, p0, Lcom/apple/android/music/player2/H$a;->d:J

    .line 20
    .line 21
    invoke-static {v3, v4}, LV0/y;->i(J)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "Style(sizeContainer="

    .line 26
    .line 27
    const-string v5, ", sizeIcon="

    .line 28
    .line 29
    const-string v6, ", iconTintColor="

    .line 30
    .line 31
    invoke-static {v4, v0, v5, v1, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, ", iconTintColorDisabled="

    .line 36
    .line 37
    const-string v4, ", backgroundColor="

    .line 38
    .line 39
    invoke-static {v0, v2, v1, v3, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/player2/H$a;->e:LV0/y;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, ", backgroundColorDisabled="

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/player2/H$a;->f:LV0/y;

    .line 53
    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, ")"

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
