.class public final Lpb/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:J

.field public final l:J

.field public final m:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZJJJJJJJJJJ)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "method"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lpb/a;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lpb/a;->b:Ljava/lang/String;

    .line 17
    .line 18
    iput-boolean p3, p0, Lpb/a;->c:Z

    .line 19
    .line 20
    iput-wide p4, p0, Lpb/a;->d:J

    .line 21
    .line 22
    iput-wide p6, p0, Lpb/a;->e:J

    .line 23
    .line 24
    iput-wide p8, p0, Lpb/a;->f:J

    .line 25
    .line 26
    iput-wide p10, p0, Lpb/a;->g:J

    .line 27
    .line 28
    iput-wide p12, p0, Lpb/a;->h:J

    .line 29
    .line 30
    move-wide p1, p14

    .line 31
    iput-wide p1, p0, Lpb/a;->i:J

    .line 32
    .line 33
    move-wide/from16 p1, p16

    .line 34
    .line 35
    iput-wide p1, p0, Lpb/a;->j:J

    .line 36
    .line 37
    move-wide/from16 p1, p18

    .line 38
    .line 39
    iput-wide p1, p0, Lpb/a;->k:J

    .line 40
    .line 41
    move-wide/from16 p1, p20

    .line 42
    .line 43
    iput-wide p1, p0, Lpb/a;->l:J

    .line 44
    .line 45
    move-wide/from16 p1, p22

    .line 46
    .line 47
    iput-wide p1, p0, Lpb/a;->m:J

    .line 48
    .line 49
    return-void
.end method

.method public static a(JJ)J
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    cmp-long v0, p2, v0

    .line 8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    sub-long/2addr p0, p2

    .line 12
    return-wide p0

    .line 13
    :cond_0
    const-wide/16 p0, -0x1

    .line 14
    .line 15
    return-wide p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lpb/a;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lpb/a;

    .line 12
    .line 13
    iget-object v0, p1, Lpb/a;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p0, Lpb/a;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lpb/a;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v1, p1, Lpb/a;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_3
    iget-boolean v0, p0, Lpb/a;->c:Z

    .line 38
    .line 39
    iget-boolean v1, p1, Lpb/a;->c:Z

    .line 40
    .line 41
    if-eq v0, v1, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    iget-wide v0, p0, Lpb/a;->d:J

    .line 45
    .line 46
    iget-wide v2, p1, Lpb/a;->d:J

    .line 47
    .line 48
    cmp-long v0, v0, v2

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_5
    iget-wide v0, p0, Lpb/a;->e:J

    .line 54
    .line 55
    iget-wide v2, p1, Lpb/a;->e:J

    .line 56
    .line 57
    cmp-long v0, v0, v2

    .line 58
    .line 59
    if-eqz v0, :cond_6

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_6
    iget-wide v0, p0, Lpb/a;->f:J

    .line 63
    .line 64
    iget-wide v2, p1, Lpb/a;->f:J

    .line 65
    .line 66
    cmp-long v0, v0, v2

    .line 67
    .line 68
    if-eqz v0, :cond_7

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_7
    iget-wide v0, p0, Lpb/a;->g:J

    .line 72
    .line 73
    iget-wide v2, p1, Lpb/a;->g:J

    .line 74
    .line 75
    cmp-long v0, v0, v2

    .line 76
    .line 77
    if-eqz v0, :cond_8

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_8
    iget-wide v0, p0, Lpb/a;->h:J

    .line 81
    .line 82
    iget-wide v2, p1, Lpb/a;->h:J

    .line 83
    .line 84
    cmp-long v0, v0, v2

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_9
    iget-wide v0, p0, Lpb/a;->i:J

    .line 90
    .line 91
    iget-wide v2, p1, Lpb/a;->i:J

    .line 92
    .line 93
    cmp-long v0, v0, v2

    .line 94
    .line 95
    if-eqz v0, :cond_a

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_a
    iget-wide v0, p0, Lpb/a;->j:J

    .line 99
    .line 100
    iget-wide v2, p1, Lpb/a;->j:J

    .line 101
    .line 102
    cmp-long v0, v0, v2

    .line 103
    .line 104
    if-eqz v0, :cond_b

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_b
    iget-wide v0, p0, Lpb/a;->k:J

    .line 108
    .line 109
    iget-wide v2, p1, Lpb/a;->k:J

    .line 110
    .line 111
    cmp-long v0, v0, v2

    .line 112
    .line 113
    if-eqz v0, :cond_c

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_c
    iget-wide v0, p0, Lpb/a;->l:J

    .line 117
    .line 118
    iget-wide v2, p1, Lpb/a;->l:J

    .line 119
    .line 120
    cmp-long v0, v0, v2

    .line 121
    .line 122
    if-eqz v0, :cond_d

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_d
    iget-wide v0, p0, Lpb/a;->m:J

    .line 126
    .line 127
    iget-wide p0, p1, Lpb/a;->m:J

    .line 128
    .line 129
    cmp-long p0, v0, p0

    .line 130
    .line 131
    if-eqz p0, :cond_e

    .line 132
    .line 133
    :goto_0
    const/4 p0, 0x0

    .line 134
    return p0

    .line 135
    :cond_e
    :goto_1
    const/4 p0, 0x1

    .line 136
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lpb/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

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
    iget-object v2, p0, Lpb/a;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lpb/a;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Lpb/a;->d:J

    .line 23
    .line 24
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Lpb/a;->e:J

    .line 29
    .line 30
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Lpb/a;->f:J

    .line 35
    .line 36
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Lpb/a;->g:J

    .line 41
    .line 42
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-wide v2, p0, Lpb/a;->h:J

    .line 47
    .line 48
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Lpb/a;->i:J

    .line 53
    .line 54
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Lpb/a;->j:J

    .line 59
    .line 60
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Lpb/a;->k:J

    .line 65
    .line 66
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget-wide v2, p0, Lpb/a;->l:J

    .line 71
    .line 72
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iget-wide v2, p0, Lpb/a;->m:J

    .line 77
    .line 78
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget-wide v0, p0, Lpb/a;->f:J

    .line 2
    .line 3
    iget-wide v2, p0, Lpb/a;->e:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2, v3}, Lpb/a;->a(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lpb/a;->h:J

    .line 10
    .line 11
    iget-wide v4, p0, Lpb/a;->g:J

    .line 12
    .line 13
    invoke-static {v2, v3, v4, v5}, Lpb/a;->a(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iget-wide v4, p0, Lpb/a;->j:J

    .line 18
    .line 19
    iget-wide v6, p0, Lpb/a;->i:J

    .line 20
    .line 21
    invoke-static {v4, v5, v6, v7}, Lpb/a;->a(JJ)J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    iget-wide v6, p0, Lpb/a;->l:J

    .line 26
    .line 27
    iget-wide v8, p0, Lpb/a;->k:J

    .line 28
    .line 29
    invoke-static {v6, v7, v8, v9}, Lpb/a;->a(JJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    iget-wide v10, p0, Lpb/a;->m:J

    .line 34
    .line 35
    invoke-static {v10, v11, v6, v7}, Lpb/a;->a(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v6

    .line 39
    iget-wide v12, p0, Lpb/a;->d:J

    .line 40
    .line 41
    invoke-static {v10, v11, v12, v13}, Lpb/a;->a(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v10

    .line 45
    const-string p0, " dnsTimeMs: "

    .line 46
    .line 47
    const-string v12, ", connectTimeMs: "

    .line 48
    .line 49
    invoke-static {v0, v1, p0, v12}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, ", sslNegotiationTime: "

    .line 57
    .line 58
    const-string v1, ", requestTimeMs: "

    .line 59
    .line 60
    invoke-static {p0, v0, v4, v5, v1}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v0, ", totalTimeMs: "

    .line 67
    .line 68
    const-string v1, ", serviceTimingApp: "

    .line 69
    .line 70
    invoke-static {p0, v0, v6, v7, v1}, LJ3/B;->c(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method
