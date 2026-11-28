.class public final LH4/c$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH4/c$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:LZ3/p;

.field public final b:LZ3/M;

.field public final c:LH4/d;

.field public final d:Lz3/r;

.field public final e:I

.field public f:J

.field public g:I

.field public h:J


# direct methods
.method public constructor <init>(LZ3/p;LZ3/M;LH4/d;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH4/c$c;->a:LZ3/p;

    .line 5
    .line 6
    iput-object p2, p0, LH4/c$c;->b:LZ3/M;

    .line 7
    .line 8
    iput-object p3, p0, LH4/c$c;->c:LH4/d;

    .line 9
    .line 10
    iget p1, p3, LH4/d;->d:I

    .line 11
    .line 12
    iget p2, p3, LH4/d;->a:I

    .line 13
    .line 14
    mul-int/2addr p1, p2

    .line 15
    div-int/lit8 p1, p1, 0x8

    .line 16
    .line 17
    iget v0, p3, LH4/d;->c:I

    .line 18
    .line 19
    if-ne v0, p1, :cond_0

    .line 20
    .line 21
    iget p3, p3, LH4/d;->b:I

    .line 22
    .line 23
    mul-int v0, p3, p1

    .line 24
    .line 25
    mul-int/lit8 v1, v0, 0x8

    .line 26
    .line 27
    div-int/lit8 v0, v0, 0xa

    .line 28
    .line 29
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, LH4/c$c;->e:I

    .line 34
    .line 35
    new-instance v0, Lz3/r$a;

    .line 36
    .line 37
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "audio/wav"

    .line 41
    .line 42
    invoke-static {v2}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-object v2, v0, Lz3/r$a;->m:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {p4}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    iput-object p4, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 53
    .line 54
    iput v1, v0, Lz3/r$a;->h:I

    .line 55
    .line 56
    iput v1, v0, Lz3/r$a;->i:I

    .line 57
    .line 58
    iput p1, v0, Lz3/r$a;->o:I

    .line 59
    .line 60
    iput p2, v0, Lz3/r$a;->F:I

    .line 61
    .line 62
    iput p3, v0, Lz3/r$a;->G:I

    .line 63
    .line 64
    iput p5, v0, Lz3/r$a;->H:I

    .line 65
    .line 66
    new-instance p1, Lz3/r;

    .line 67
    .line 68
    invoke-direct {p1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, LH4/c$c;->d:Lz3/r;

    .line 72
    .line 73
    return-void

    .line 74
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string p2, "Expected block size: "

    .line 77
    .line 78
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string p1, "; got: "

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const/4 p1, 0x0

    .line 97
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    throw p0
.end method


# virtual methods
.method public final a(LZ3/j;J)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p2

    .line 4
    .line 5
    :goto_0
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    const/4 v6, 0x1

    .line 10
    if-lez v5, :cond_1

    .line 11
    .line 12
    iget v7, v0, LH4/c$c;->g:I

    .line 13
    .line 14
    iget v8, v0, LH4/c$c;->e:I

    .line 15
    .line 16
    if-ge v7, v8, :cond_1

    .line 17
    .line 18
    sub-int/2addr v8, v7

    .line 19
    int-to-long v7, v8

    .line 20
    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v7

    .line 24
    long-to-int v5, v7

    .line 25
    iget-object v7, v0, LH4/c$c;->b:LZ3/M;

    .line 26
    .line 27
    move-object/from16 v8, p1

    .line 28
    .line 29
    invoke-interface {v7, v8, v5, v6}, LZ3/M;->a(Lz3/m;IZ)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, -0x1

    .line 34
    if-ne v5, v6, :cond_0

    .line 35
    .line 36
    move-wide v1, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget v3, v0, LH4/c$c;->g:I

    .line 39
    .line 40
    add-int/2addr v3, v5

    .line 41
    iput v3, v0, LH4/c$c;->g:I

    .line 42
    .line 43
    int-to-long v3, v5

    .line 44
    sub-long/2addr v1, v3

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, v0, LH4/c$c;->c:LH4/d;

    .line 47
    .line 48
    iget v2, v0, LH4/c$c;->g:I

    .line 49
    .line 50
    iget v3, v1, LH4/d;->c:I

    .line 51
    .line 52
    div-int/2addr v2, v3

    .line 53
    if-lez v2, :cond_2

    .line 54
    .line 55
    iget-wide v7, v0, LH4/c$c;->f:J

    .line 56
    .line 57
    iget-wide v9, v0, LH4/c$c;->h:J

    .line 58
    .line 59
    iget v1, v1, LH4/d;->b:I

    .line 60
    .line 61
    int-to-long v13, v1

    .line 62
    sget v1, LC3/d0;->a:I

    .line 63
    .line 64
    sget-object v15, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 65
    .line 66
    const-wide/32 v11, 0xf4240

    .line 67
    .line 68
    .line 69
    invoke-static/range {v9 .. v15}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v9

    .line 73
    add-long v12, v7, v9

    .line 74
    .line 75
    mul-int v15, v2, v3

    .line 76
    .line 77
    iget v1, v0, LH4/c$c;->g:I

    .line 78
    .line 79
    sub-int v16, v1, v15

    .line 80
    .line 81
    const/16 v17, 0x0

    .line 82
    .line 83
    iget-object v11, v0, LH4/c$c;->b:LZ3/M;

    .line 84
    .line 85
    const/4 v14, 0x1

    .line 86
    invoke-interface/range {v11 .. v17}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 87
    .line 88
    .line 89
    move/from16 v1, v16

    .line 90
    .line 91
    iget-wide v3, v0, LH4/c$c;->h:J

    .line 92
    .line 93
    int-to-long v7, v2

    .line 94
    add-long/2addr v3, v7

    .line 95
    iput-wide v3, v0, LH4/c$c;->h:J

    .line 96
    .line 97
    iput v1, v0, LH4/c$c;->g:I

    .line 98
    .line 99
    :cond_2
    if-gtz v5, :cond_3

    .line 100
    .line 101
    return v6

    .line 102
    :cond_3
    const/4 v0, 0x0

    .line 103
    return v0
.end method

.method public final init(IJ)V
    .locals 7

    .line 1
    new-instance v0, LH4/f;

    .line 2
    .line 3
    int-to-long v3, p1

    .line 4
    iget-object v1, p0, LH4/c$c;->c:LH4/d;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    move-wide v5, p2

    .line 8
    invoke-direct/range {v0 .. v6}, LH4/f;-><init>(LH4/d;IJJ)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LH4/c$c;->a:LZ3/p;

    .line 12
    .line 13
    invoke-interface {p1, v0}, LZ3/p;->b(LZ3/F;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LH4/c$c;->b:LZ3/M;

    .line 17
    .line 18
    iget-object p0, p0, LH4/c$c;->d:Lz3/r;

    .line 19
    .line 20
    invoke-interface {p1, p0}, LZ3/M;->f(Lz3/r;)V

    .line 21
    .line 22
    .line 23
    iget-wide p2, v0, LH4/f;->e:J

    .line 24
    .line 25
    invoke-interface {p1, p2, p3}, LZ3/M;->g(J)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final reset(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LH4/c$c;->f:J

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, LH4/c$c;->g:I

    .line 5
    .line 6
    const-wide/16 p1, 0x0

    .line 7
    .line 8
    iput-wide p1, p0, LH4/c$c;->h:J

    .line 9
    .line 10
    return-void
.end method
