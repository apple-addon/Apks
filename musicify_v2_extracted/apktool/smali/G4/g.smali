.class public final LG4/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LG4/h;

.field public final b:LC3/K;

.field public final c:LC3/K;

.field public final d:LC3/I;

.field public e:LZ3/p;

.field public f:J

.field public g:J

.field public h:Z

.field public i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG4/h;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const-string v2, "audio/mp4a-latm"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-direct {v0, v3, v2, v4, v1}, LG4/h;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LG4/g;->a:LG4/h;

    .line 15
    .line 16
    new-instance v0, LC3/K;

    .line 17
    .line 18
    const/16 v1, 0x800

    .line 19
    .line 20
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LG4/g;->b:LC3/K;

    .line 24
    .line 25
    const-wide/16 v0, -0x1

    .line 26
    .line 27
    iput-wide v0, p0, LG4/g;->g:J

    .line 28
    .line 29
    new-instance v0, LC3/K;

    .line 30
    .line 31
    const/16 v1, 0xa

    .line 32
    .line 33
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LG4/g;->c:LC3/K;

    .line 37
    .line 38
    new-instance v1, LC3/I;

    .line 39
    .line 40
    iget-object v0, v0, LC3/K;->a:[B

    .line 41
    .line 42
    array-length v2, v0

    .line 43
    invoke-direct {v1, v0, v2}, LC3/I;-><init>([BI)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, LG4/g;->d:LC3/I;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 3

    .line 1
    iput-object p1, p0, LG4/g;->e:LZ3/p;

    .line 2
    .line 3
    new-instance v0, LG4/K$c;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-direct {v0, v1, v2}, LG4/K$c;-><init>(II)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LG4/g;->a:LG4/h;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, LG4/h;->d(LZ3/p;LG4/K$c;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, LZ3/p;->endTracks()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LZ3/j;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    move v1, v0

    .line 5
    :goto_0
    iget-object v2, p0, LG4/g;->c:LC3/K;

    .line 6
    .line 7
    iget-object v3, v2, LC3/K;->a:[B

    .line 8
    .line 9
    const/16 v4, 0xa

    .line 10
    .line 11
    invoke-virtual {p1, v3, v0, v4, v0}, LZ3/j;->peekFully([BIIZ)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, LC3/K;->N(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, LC3/K;->D()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const v4, 0x494433

    .line 22
    .line 23
    .line 24
    if-eq v3, v4, :cond_5

    .line 25
    .line 26
    iput v0, p1, LZ3/j;->f:I

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, LZ3/j;->c(IZ)Z

    .line 29
    .line 30
    .line 31
    iget-wide v2, p0, LG4/g;->g:J

    .line 32
    .line 33
    const-wide/16 v4, -0x1

    .line 34
    .line 35
    cmp-long v0, v2, v4

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    int-to-long v2, v1

    .line 40
    iput-wide v2, p0, LG4/g;->g:J

    .line 41
    .line 42
    :cond_0
    const/4 v3, 0x0

    .line 43
    move v2, v1

    .line 44
    move v0, v3

    .line 45
    move v4, v0

    .line 46
    :cond_1
    iget-object v5, p0, LG4/g;->c:LC3/K;

    .line 47
    .line 48
    iget-object v6, v5, LC3/K;->a:[B

    .line 49
    .line 50
    const/4 v7, 0x2

    .line 51
    invoke-virtual {p1, v6, v3, v7, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v3}, LC3/K;->N(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5}, LC3/K;->H()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const v7, 0xfff6

    .line 62
    .line 63
    .line 64
    and-int/2addr v6, v7

    .line 65
    const v7, 0xfff0

    .line 66
    .line 67
    .line 68
    if-ne v6, v7, :cond_4

    .line 69
    .line 70
    const/4 v6, 0x1

    .line 71
    add-int/2addr v0, v6

    .line 72
    const/4 v7, 0x4

    .line 73
    if-lt v0, v7, :cond_2

    .line 74
    .line 75
    const/16 v8, 0xbc

    .line 76
    .line 77
    if-le v4, v8, :cond_2

    .line 78
    .line 79
    return v6

    .line 80
    :cond_2
    iget-object v5, v5, LC3/K;->a:[B

    .line 81
    .line 82
    invoke-virtual {p1, v5, v3, v7, v3}, LZ3/j;->peekFully([BIIZ)Z

    .line 83
    .line 84
    .line 85
    iget-object v5, p0, LG4/g;->d:LC3/I;

    .line 86
    .line 87
    const/16 v6, 0xe

    .line 88
    .line 89
    invoke-virtual {v5, v6}, LC3/I;->m(I)V

    .line 90
    .line 91
    .line 92
    const/16 v6, 0xd

    .line 93
    .line 94
    invoke-virtual {v5, v6}, LC3/I;->g(I)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    const/4 v6, 0x6

    .line 99
    if-gt v5, v6, :cond_3

    .line 100
    .line 101
    add-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    iput v3, p1, LZ3/j;->f:I

    .line 104
    .line 105
    invoke-virtual {p1, v2, v3}, LZ3/j;->c(IZ)Z

    .line 106
    .line 107
    .line 108
    :goto_1
    move v0, v3

    .line 109
    move v4, v0

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    add-int/lit8 v6, v5, -0x6

    .line 112
    .line 113
    invoke-virtual {p1, v6, v3}, LZ3/j;->c(IZ)Z

    .line 114
    .line 115
    .line 116
    add-int/2addr v4, v5

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 119
    .line 120
    iput v3, p1, LZ3/j;->f:I

    .line 121
    .line 122
    invoke-virtual {p1, v2, v3}, LZ3/j;->c(IZ)Z

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :goto_2
    sub-int v5, v2, v1

    .line 127
    .line 128
    const/16 v6, 0x2000

    .line 129
    .line 130
    if-lt v5, v6, :cond_1

    .line 131
    .line 132
    return v3

    .line 133
    :cond_5
    const/4 v3, 0x3

    .line 134
    invoke-virtual {v2, v3}, LC3/K;->O(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2}, LC3/K;->z()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    add-int/lit8 v3, v2, 0xa

    .line 142
    .line 143
    add-int/2addr v1, v3

    .line 144
    invoke-virtual {p1, v2, v0}, LZ3/j;->c(IZ)Z

    .line 145
    .line 146
    .line 147
    goto/16 :goto_0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p2, p0, LG4/g;->e:LZ3/p;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-object p2, p1

    .line 7
    check-cast p2, LZ3/j;

    .line 8
    .line 9
    iget-wide v0, p2, LZ3/j;->c:J

    .line 10
    .line 11
    iget-object p2, p0, LG4/g;->b:LC3/K;

    .line 12
    .line 13
    iget-object v0, p2, LC3/K;->a:[B

    .line 14
    .line 15
    const/16 v1, 0x800

    .line 16
    .line 17
    check-cast p1, LZ3/j;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p1, v0, v2, v1}, LZ3/j;->read([BII)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const/4 v0, -0x1

    .line 25
    const/4 v1, 0x1

    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    move v3, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v2

    .line 31
    :goto_0
    iget-boolean v4, p0, LG4/g;->i:Z

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object v4, p0, LG4/g;->e:LZ3/p;

    .line 37
    .line 38
    new-instance v5, LZ3/F$b;

    .line 39
    .line 40
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    invoke-direct {v5, v6, v7}, LZ3/F$b;-><init>(J)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v4, v5}, LZ3/p;->b(LZ3/F;)V

    .line 49
    .line 50
    .line 51
    iput-boolean v1, p0, LG4/g;->i:Z

    .line 52
    .line 53
    :goto_1
    if-eqz v3, :cond_2

    .line 54
    .line 55
    return v0

    .line 56
    :cond_2
    invoke-virtual {p2, v2}, LC3/K;->N(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, p1}, LC3/K;->M(I)V

    .line 60
    .line 61
    .line 62
    iget-boolean p1, p0, LG4/g;->h:Z

    .line 63
    .line 64
    iget-object v0, p0, LG4/g;->a:LG4/h;

    .line 65
    .line 66
    if-nez p1, :cond_3

    .line 67
    .line 68
    iget-wide v3, p0, LG4/g;->f:J

    .line 69
    .line 70
    iput-wide v3, v0, LG4/h;->u:J

    .line 71
    .line 72
    iput-boolean v1, p0, LG4/g;->h:Z

    .line 73
    .line 74
    :cond_3
    invoke-virtual {v0, p2}, LG4/h;->b(LC3/K;)V

    .line 75
    .line 76
    .line 77
    return v2
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LG4/g;->h:Z

    .line 3
    .line 4
    iget-object p1, p0, LG4/g;->a:LG4/h;

    .line 5
    .line 6
    invoke-virtual {p1}, LG4/h;->seek()V

    .line 7
    .line 8
    .line 9
    iput-wide p3, p0, LG4/g;->f:J

    .line 10
    .line 11
    return-void
.end method
