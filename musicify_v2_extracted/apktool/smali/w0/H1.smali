.class public final Lw0/H1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:J


# direct methods
.method public constructor <init>(JJJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lw0/H1;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, Lw0/H1;->b:J

    .line 7
    .line 8
    iput-wide p5, p0, Lw0/H1;->c:J

    .line 9
    .line 10
    iput-wide p7, p0, Lw0/H1;->d:J

    .line 11
    .line 12
    return-void
.end method

.method public static a(Lw0/H1;JJJI)Lw0/H1;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    and-int/lit8 v1, p7, 0x1

    .line 4
    .line 5
    iget-wide v2, v0, Lw0/H1;->a:J

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-wide v4, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v4, p1

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, p7, 0x2

    .line 14
    .line 15
    iget-wide v6, v0, Lw0/H1;->b:J

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    move-wide v8, v6

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v8, p3

    .line 22
    .line 23
    :goto_1
    and-int/lit8 v1, p7, 0x8

    .line 24
    .line 25
    iget-wide v10, v0, Lw0/H1;->d:J

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    move-wide v12, v10

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-wide/from16 v12, p5

    .line 32
    .line 33
    :goto_2
    const-wide/16 v14, 0x10

    .line 34
    .line 35
    cmp-long v1, v4, v14

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    move-wide/from16 v17, v4

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    move-wide/from16 v17, v2

    .line 43
    .line 44
    :goto_3
    cmp-long v1, v8, v14

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    move-wide/from16 v19, v8

    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_4
    move-wide/from16 v19, v6

    .line 52
    .line 53
    :goto_4
    cmp-long v1, v12, v14

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    move-wide/from16 v23, v12

    .line 58
    .line 59
    goto :goto_5

    .line 60
    :cond_5
    move-wide/from16 v23, v10

    .line 61
    .line 62
    :goto_5
    new-instance v16, Lw0/H1;

    .line 63
    .line 64
    iget-wide v0, v0, Lw0/H1;->c:J

    .line 65
    .line 66
    move-wide/from16 v21, v0

    .line 67
    .line 68
    invoke-direct/range {v16 .. v24}, Lw0/H1;-><init>(JJJJ)V

    .line 69
    .line 70
    .line 71
    return-object v16
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    instance-of v2, p1, Lw0/H1;

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    check-cast p1, Lw0/H1;

    .line 14
    .line 15
    iget-wide v2, p1, Lw0/H1;->a:J

    .line 16
    .line 17
    iget-wide v4, p0, Lw0/H1;->a:J

    .line 18
    .line 19
    invoke-static {v4, v5, v2, v3}, LV0/y;->c(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    iget-wide v2, p0, Lw0/H1;->b:J

    .line 27
    .line 28
    iget-wide v4, p1, Lw0/H1;->b:J

    .line 29
    .line 30
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    return v1

    .line 37
    :cond_3
    iget-wide v2, p0, Lw0/H1;->c:J

    .line 38
    .line 39
    iget-wide v4, p1, Lw0/H1;->c:J

    .line 40
    .line 41
    invoke-static {v2, v3, v4, v5}, LV0/y;->c(JJ)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_4

    .line 46
    .line 47
    return v1

    .line 48
    :cond_4
    iget-wide v2, p0, Lw0/H1;->d:J

    .line 49
    .line 50
    iget-wide p0, p1, Lw0/H1;->d:J

    .line 51
    .line 52
    invoke-static {v2, v3, p0, p1}, LV0/y;->c(JJ)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_5

    .line 57
    .line 58
    return v1

    .line 59
    :cond_5
    return v0

    .line 60
    :cond_6
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Lw0/H1;->a:J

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
    iget-wide v2, p0, Lw0/H1;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-wide v2, p0, Lw0/H1;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v1, p0, Lw0/H1;->d:J

    .line 25
    .line 26
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    add-int/2addr p0, v0

    .line 31
    return p0
.end method
