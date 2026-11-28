.class public final Ls7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final g:F

.field public static final h:F


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:I

.field public final e:J

.field public final f:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide/high16 v0, 0x3fe8000000000000L    # 0.75

    .line 2
    .line 3
    double-to-float v0, v0

    .line 4
    sput v0, Ls7/b;->g:F

    .line 5
    .line 6
    const/16 v0, 0x14

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Ls7/b;->h:F

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(JJJIJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls7/b;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, Ls7/b;->b:J

    .line 7
    .line 8
    iput-wide p5, p0, Ls7/b;->c:J

    .line 9
    .line 10
    iput p7, p0, Ls7/b;->d:I

    .line 11
    .line 12
    iput-wide p8, p0, Ls7/b;->e:J

    .line 13
    .line 14
    iput-wide p10, p0, Ls7/b;->f:J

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
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Ls7/b;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Ls7/b;

    .line 10
    .line 11
    iget-wide v0, p1, Ls7/b;->a:J

    .line 12
    .line 13
    iget-wide v2, p0, Ls7/b;->a:J

    .line 14
    .line 15
    invoke-static {v2, v3, v0, v1}, LV0/y;->c(JJ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_2
    iget-wide v0, p0, Ls7/b;->b:J

    .line 23
    .line 24
    iget-wide v2, p1, Ls7/b;->b:J

    .line 25
    .line 26
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    iget-wide v0, p0, Ls7/b;->c:J

    .line 34
    .line 35
    iget-wide v2, p1, Ls7/b;->c:J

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
    goto :goto_1

    .line 44
    :cond_4
    sget v0, Ls7/b;->g:F

    .line 45
    .line 46
    invoke-static {v0, v0}, LO1/f;->e(FF)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_5

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_5
    iget v0, p0, Ls7/b;->d:I

    .line 54
    .line 55
    iget v1, p1, Ls7/b;->d:I

    .line 56
    .line 57
    if-ne v0, v1, :cond_9

    .line 58
    .line 59
    sget v0, Ls7/b;->h:F

    .line 60
    .line 61
    invoke-static {v0, v0}, LO1/f;->e(FF)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_6

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_6
    iget-wide v0, p0, Ls7/b;->e:J

    .line 69
    .line 70
    iget-wide v2, p1, Ls7/b;->e:J

    .line 71
    .line 72
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_7

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_7
    iget-wide v0, p0, Ls7/b;->f:J

    .line 80
    .line 81
    iget-wide p0, p1, Ls7/b;->f:J

    .line 82
    .line 83
    invoke-static {v0, v1, p0, p1}, LV0/y;->c(JJ)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_8

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_8
    :goto_0
    const/4 p0, 0x1

    .line 91
    return p0

    .line 92
    :cond_9
    :goto_1
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Ls7/b;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-wide v2, p0, Ls7/b;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-wide v2, p0, Ls7/b;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sget v2, Ls7/b;->g:F

    .line 25
    .line 26
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget v2, p0, Ls7/b;->d:I

    .line 31
    .line 32
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sget v2, Ls7/b;->h:F

    .line 37
    .line 38
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-wide v2, p0, Ls7/b;->e:J

    .line 43
    .line 44
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-wide v1, p0, Ls7/b;->f:J

    .line 49
    .line 50
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    add-int/2addr p0, v0

    .line 55
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 10

    .line 1
    iget-wide v0, p0, Ls7/b;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Ls7/b;->b:J

    .line 8
    .line 9
    invoke-static {v1, v2}, LV0/y;->i(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-wide v2, p0, Ls7/b;->c:J

    .line 14
    .line 15
    invoke-static {v2, v3}, LV0/y;->i(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget v3, Ls7/b;->g:F

    .line 20
    .line 21
    invoke-static {v3}, LO1/f;->g(F)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget v4, p0, Ls7/b;->d:I

    .line 26
    .line 27
    invoke-static {v4}, LV0/q;->b(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    sget v5, Ls7/b;->h:F

    .line 32
    .line 33
    invoke-static {v5}, LO1/f;->g(F)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iget-wide v6, p0, Ls7/b;->e:J

    .line 38
    .line 39
    invoke-static {v6, v7}, LV0/y;->i(J)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-wide v7, p0, Ls7/b;->f:J

    .line 44
    .line 45
    invoke-static {v7, v8}, LV0/y;->i(J)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string v7, "CollectionActionButtonStyle(baseFillColor="

    .line 50
    .line 51
    const-string v8, ", topFillColor="

    .line 52
    .line 53
    const-string v9, ", strokeColor="

    .line 54
    .line 55
    invoke-static {v7, v0, v8, v1, v9}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, ", strokeWidth="

    .line 60
    .line 61
    const-string v7, ", blendMode="

    .line 62
    .line 63
    invoke-static {v0, v2, v1, v3, v7}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v1, ", blurRadius="

    .line 67
    .line 68
    const-string v2, ", contentTintColor="

    .line 69
    .line 70
    invoke-static {v0, v4, v1, v5, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v1, ", contentTrackColor="

    .line 74
    .line 75
    const-string v2, ")"

    .line 76
    .line 77
    invoke-static {v0, v6, v1, p0, v2}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method
