.class public final Lt4/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt4/d$b;,
        Lt4/d$a;
    }
.end annotation


# static fields
.field public static final O:[B

.field public static final P:Lz3/r;


# instance fields
.field public A:J

.field public B:Lt4/d$b;

.field public C:I

.field public D:I

.field public E:I

.field public F:Z

.field public G:Z

.field public H:LZ3/p;

.field public I:[LZ3/M;

.field public J:[LZ3/M;

.field public K:[I

.field public L:Z

.field public M:Z

.field public N:J

.field public final a:Lw4/n$a;

.field public final b:I

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lt4/d$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LC3/K;

.field public final f:LC3/K;

.field public final g:LC3/K;

.field public final h:[B

.field public final i:LC3/K;

.field public final j:LC3/U;

.field public final k:LNi/E;

.field public final l:LC3/K;

.field public final m:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "LD3/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Lt4/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final o:LD3/j;

.field public final p:LZ3/h;

.field public q:LUf/l0;

.field public r:I

.field public s:I

.field public t:J

.field public u:I

.field public v:LC3/K;

.field public w:J

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lt4/d;->O:[B

    .line 9
    .line 10
    new-instance v0, Lz3/r$a;

    .line 11
    .line 12
    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "application/x-emsg"

    .line 16
    .line 17
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v1, Lz3/r;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, Lt4/d;->P:Lz3/r;

    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        -0x5et
        0x39t
        0x4ft
        0x52t
        0x5at
        -0x65t
        0x4ft
        0x14t
        -0x5et
        0x44t
        0x6ct
        0x42t
        0x7ct
        0x64t
        -0x73t
        -0xct
    .end array-data
.end method

.method public constructor <init>(Lw4/n$a;ILC3/U;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt4/d;->a:Lw4/n$a;

    .line 5
    .line 6
    iput p2, p0, Lt4/d;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lt4/d;->j:LC3/U;

    .line 9
    .line 10
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lt4/d;->c:Ljava/util/List;

    .line 15
    .line 16
    new-instance p1, LNi/E;

    .line 17
    .line 18
    invoke-direct {p1}, LNi/E;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lt4/d;->k:LNi/E;

    .line 22
    .line 23
    new-instance p1, LC3/K;

    .line 24
    .line 25
    const/16 p2, 0x10

    .line 26
    .line 27
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lt4/d;->l:LC3/K;

    .line 31
    .line 32
    new-instance p1, LC3/K;

    .line 33
    .line 34
    sget-object p3, LD3/g;->a:[B

    .line 35
    .line 36
    invoke-direct {p1, p3}, LC3/K;-><init>([B)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lt4/d;->e:LC3/K;

    .line 40
    .line 41
    new-instance p1, LC3/K;

    .line 42
    .line 43
    const/4 p3, 0x6

    .line 44
    invoke-direct {p1, p3}, LC3/K;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lt4/d;->f:LC3/K;

    .line 48
    .line 49
    new-instance p1, LC3/K;

    .line 50
    .line 51
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lt4/d;->g:LC3/K;

    .line 55
    .line 56
    new-array p1, p2, [B

    .line 57
    .line 58
    iput-object p1, p0, Lt4/d;->h:[B

    .line 59
    .line 60
    new-instance p2, LC3/K;

    .line 61
    .line 62
    invoke-direct {p2, p1}, LC3/K;-><init>([B)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lt4/d;->i:LC3/K;

    .line 66
    .line 67
    new-instance p1, Ljava/util/ArrayDeque;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lt4/d;->m:Ljava/util/ArrayDeque;

    .line 73
    .line 74
    new-instance p1, Ljava/util/ArrayDeque;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lt4/d;->n:Ljava/util/ArrayDeque;

    .line 80
    .line 81
    new-instance p1, Landroid/util/SparseArray;

    .line 82
    .line 83
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, Lt4/d;->d:Landroid/util/SparseArray;

    .line 87
    .line 88
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 89
    .line 90
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 91
    .line 92
    iput-object p1, p0, Lt4/d;->q:LUf/l0;

    .line 93
    .line 94
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    iput-wide p1, p0, Lt4/d;->z:J

    .line 100
    .line 101
    iput-wide p1, p0, Lt4/d;->y:J

    .line 102
    .line 103
    iput-wide p1, p0, Lt4/d;->A:J

    .line 104
    .line 105
    sget-object p1, LZ3/p;->q:LZ3/p$a;

    .line 106
    .line 107
    iput-object p1, p0, Lt4/d;->H:LZ3/p;

    .line 108
    .line 109
    const/4 p1, 0x0

    .line 110
    new-array p2, p1, [LZ3/M;

    .line 111
    .line 112
    iput-object p2, p0, Lt4/d;->I:[LZ3/M;

    .line 113
    .line 114
    new-array p1, p1, [LZ3/M;

    .line 115
    .line 116
    iput-object p1, p0, Lt4/d;->J:[LZ3/M;

    .line 117
    .line 118
    const/4 p1, -0x1

    .line 119
    filled-new-array {p1}, [I

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, Lt4/d;->K:[I

    .line 124
    .line 125
    new-instance p1, LD3/j;

    .line 126
    .line 127
    new-instance p2, LC2/c;

    .line 128
    .line 129
    const/16 p3, 0xa

    .line 130
    .line 131
    invoke-direct {p2, p0, p3}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    invoke-direct {p1, p2}, LD3/j;-><init>(LD3/j$b;)V

    .line 135
    .line 136
    .line 137
    iput-object p1, p0, Lt4/d;->o:LD3/j;

    .line 138
    .line 139
    new-instance p1, LZ3/h;

    .line 140
    .line 141
    invoke-direct {p1}, LZ3/h;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object p1, p0, Lt4/d;->p:LZ3/h;

    .line 145
    .line 146
    const-wide/16 p1, -0x1

    .line 147
    .line 148
    iput-wide p1, p0, Lt4/d;->N:J

    .line 149
    .line 150
    return-void
.end method

.method public static g(Ljava/util/ArrayList;)Lz3/p;
    .locals 13

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v3, v1

    .line 8
    :goto_0
    if-ge v2, v0, :cond_4

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    check-cast v4, LD3/d$b;

    .line 15
    .line 16
    iget v5, v4, LD3/d;->a:I

    .line 17
    .line 18
    const v6, 0x70737368    # 3.013775E29f

    .line 19
    .line 20
    .line 21
    if-ne v5, v6, :cond_3

    .line 22
    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    new-instance v3, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v4, v4, LD3/d$b;->b:LC3/K;

    .line 31
    .line 32
    iget-object v9, v4, LC3/K;->a:[B

    .line 33
    .line 34
    invoke-static {v9}, Lt4/i;->c([B)Lt4/i$a;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    move-object v6, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object v4, v4, Lt4/i$a;->a:Ljava/util/UUID;

    .line 43
    .line 44
    move-object v6, v4

    .line 45
    :goto_1
    if-nez v6, :cond_2

    .line 46
    .line 47
    const-string v4, "Skipped pssh atom (failed to extract uuid)"

    .line 48
    .line 49
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    new-instance v5, Lz3/p$b;

    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    const/4 v12, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const-string v8, "video/mp4"

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    invoke-direct/range {v5 .. v12}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[B[B)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    if-nez v3, :cond_5

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_5
    new-instance p0, Lz3/p;

    .line 74
    .line 75
    invoke-direct {p0, v3}, Lz3/p;-><init>(Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    return-object p0
.end method

.method public static h(LC3/K;ILt4/n;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    add-int/lit8 p1, p1, 0x8

    .line 3
    .line 4
    invoke-virtual {p0, p1}, LC3/K;->N(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LC3/K;->m()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    sget-object v1, Lt4/b;->a:[B

    .line 12
    .line 13
    and-int/lit8 v1, p1, 0x1

    .line 14
    .line 15
    if-nez v1, :cond_3

    .line 16
    .line 17
    and-int/lit8 p1, p1, 0x2

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    move p1, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move p1, v1

    .line 25
    :goto_0
    invoke-virtual {p0}, LC3/K;->E()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    iget-object p0, p2, Lt4/n;->l:[Z

    .line 32
    .line 33
    iget p1, p2, Lt4/n;->e:I

    .line 34
    .line 35
    invoke-static {p0, v1, p1, v1}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget v3, p2, Lt4/n;->e:I

    .line 40
    .line 41
    if-ne v2, v3, :cond_2

    .line 42
    .line 43
    iget-object v3, p2, Lt4/n;->l:[Z

    .line 44
    .line 45
    invoke-static {v3, v1, v2, p1}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LC3/K;->a()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iget-object v2, p2, Lt4/n;->n:LC3/K;

    .line 53
    .line 54
    invoke-virtual {v2, p1}, LC3/K;->K(I)V

    .line 55
    .line 56
    .line 57
    iput-boolean v0, p2, Lt4/n;->k:Z

    .line 58
    .line 59
    iput-boolean v0, p2, Lt4/n;->o:Z

    .line 60
    .line 61
    iget-object p1, v2, LC3/K;->a:[B

    .line 62
    .line 63
    iget v0, v2, LC3/K;->c:I

    .line 64
    .line 65
    invoke-virtual {p0, p1, v1, v0}, LC3/K;->k([BII)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1}, LC3/K;->N(I)V

    .line 69
    .line 70
    .line 71
    iput-boolean v1, p2, Lt4/n;->o:Z

    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    const-string p0, "Senc sample count "

    .line 75
    .line 76
    const-string p1, " is different from fragment sample count"

    .line 77
    .line 78
    invoke-static {v2, p0, p1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget p1, p2, Lt4/n;->e:I

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const/4 p1, 0x0

    .line 92
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    throw p0

    .line 97
    :cond_3
    const-string p0, "Overriding TrackEncryptionBox parameters is unsupported."

    .line 98
    .line 99
    invoke-static {p0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    throw p0
.end method

.method public static i(JLC3/K;)Landroid/util/Pair;
    .locals 22
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, LC3/K;->m()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Lt4/b;->e(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x4

    .line 17
    invoke-virtual {v0, v2}, LC3/K;->O(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, LC3/K;->C()J

    .line 21
    .line 22
    .line 23
    move-result-wide v7

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, LC3/K;->C()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    invoke-virtual {v0}, LC3/K;->C()J

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    :goto_0
    add-long v5, v5, p0

    .line 35
    .line 36
    move-wide v10, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-virtual {v0}, LC3/K;->G()J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    invoke-virtual {v0}, LC3/K;->G()J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    sget v1, LC3/d0;->a:I

    .line 48
    .line 49
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 50
    .line 51
    const-wide/32 v5, 0xf4240

    .line 52
    .line 53
    .line 54
    invoke-static/range {v3 .. v9}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v12

    .line 58
    const/4 v1, 0x2

    .line 59
    invoke-virtual {v0, v1}, LC3/K;->O(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LC3/K;->H()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    new-array v14, v1, [I

    .line 67
    .line 68
    new-array v15, v1, [J

    .line 69
    .line 70
    new-array v5, v1, [J

    .line 71
    .line 72
    new-array v6, v1, [J

    .line 73
    .line 74
    const/4 v9, 0x0

    .line 75
    move-wide/from16 v16, v10

    .line 76
    .line 77
    move-wide/from16 v18, v12

    .line 78
    .line 79
    move v10, v9

    .line 80
    :goto_2
    if-ge v10, v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, LC3/K;->m()I

    .line 83
    .line 84
    .line 85
    move-result v9

    .line 86
    const/high16 v11, -0x80000000

    .line 87
    .line 88
    and-int/2addr v11, v9

    .line 89
    if-nez v11, :cond_1

    .line 90
    .line 91
    invoke-virtual {v0}, LC3/K;->C()J

    .line 92
    .line 93
    .line 94
    move-result-wide v20

    .line 95
    const v11, 0x7fffffff

    .line 96
    .line 97
    .line 98
    and-int/2addr v9, v11

    .line 99
    aput v9, v14, v10

    .line 100
    .line 101
    aput-wide v16, v15, v10

    .line 102
    .line 103
    aput-wide v18, v6, v10

    .line 104
    .line 105
    add-long v3, v3, v20

    .line 106
    .line 107
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 108
    .line 109
    move-object v11, v5

    .line 110
    move-object/from16 v18, v6

    .line 111
    .line 112
    const-wide/32 v5, 0xf4240

    .line 113
    .line 114
    .line 115
    move-object/from16 v2, v18

    .line 116
    .line 117
    invoke-static/range {v3 .. v9}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v5

    .line 121
    aget-wide v19, v2, v10

    .line 122
    .line 123
    sub-long v19, v5, v19

    .line 124
    .line 125
    aput-wide v19, v11, v10

    .line 126
    .line 127
    const/4 v9, 0x4

    .line 128
    invoke-virtual {v0, v9}, LC3/K;->O(I)V

    .line 129
    .line 130
    .line 131
    aget v9, v14, v10

    .line 132
    .line 133
    move/from16 p0, v1

    .line 134
    .line 135
    int-to-long v0, v9

    .line 136
    add-long v16, v16, v0

    .line 137
    .line 138
    add-int/lit8 v10, v10, 0x1

    .line 139
    .line 140
    move/from16 v1, p0

    .line 141
    .line 142
    move-object/from16 v0, p2

    .line 143
    .line 144
    move-wide/from16 v18, v5

    .line 145
    .line 146
    move-object v5, v11

    .line 147
    move-object v6, v2

    .line 148
    const/4 v2, 0x4

    .line 149
    goto :goto_2

    .line 150
    :cond_1
    const-string v0, "Unhandled indirect reference"

    .line 151
    .line 152
    const/4 v1, 0x0

    .line 153
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    throw v0

    .line 158
    :cond_2
    move-object v11, v5

    .line 159
    move-object v2, v6

    .line 160
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    new-instance v1, LZ3/g;

    .line 165
    .line 166
    invoke-direct {v1, v14, v15, v11, v2}, LZ3/g;-><init>([I[J[J[J)V

    .line 167
    .line 168
    .line 169
    invoke-static {v0, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    return-object v0
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 6

    .line 1
    iget v0, p0, Lt4/d;->b:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lw4/o;

    .line 8
    .line 9
    iget-object v2, p0, Lt4/d;->a:Lw4/n$a;

    .line 10
    .line 11
    invoke-direct {v1, p1, v2}, Lw4/o;-><init>(LZ3/p;Lw4/n$a;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v1

    .line 15
    :cond_0
    iput-object p1, p0, Lt4/d;->H:LZ3/p;

    .line 16
    .line 17
    invoke-virtual {p0}, Lt4/d;->f()V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x2

    .line 21
    new-array p1, p1, [LZ3/M;

    .line 22
    .line 23
    iput-object p1, p0, Lt4/d;->I:[LZ3/M;

    .line 24
    .line 25
    and-int/lit8 v0, v0, 0x4

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    const/16 v2, 0x64

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lt4/d;->H:LZ3/p;

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    invoke-interface {v0, v2, v3}, LZ3/p;->track(II)LZ3/M;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    aput-object v0, p1, v1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    const/16 v2, 0x65

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move p1, v1

    .line 46
    :goto_0
    iget-object v0, p0, Lt4/d;->I:[LZ3/M;

    .line 47
    .line 48
    invoke-static {v0, p1}, LC3/d0;->P([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, [LZ3/M;

    .line 53
    .line 54
    iput-object p1, p0, Lt4/d;->I:[LZ3/M;

    .line 55
    .line 56
    array-length v0, p1

    .line 57
    move v3, v1

    .line 58
    :goto_1
    if-ge v3, v0, :cond_2

    .line 59
    .line 60
    aget-object v4, p1, v3

    .line 61
    .line 62
    sget-object v5, Lt4/d;->P:Lz3/r;

    .line 63
    .line 64
    invoke-interface {v4, v5}, LZ3/M;->f(Lz3/r;)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v3, v3, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    iget-object p1, p0, Lt4/d;->c:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    new-array v0, v0, [LZ3/M;

    .line 77
    .line 78
    iput-object v0, p0, Lt4/d;->J:[LZ3/M;

    .line 79
    .line 80
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    new-array v0, v0, [I

    .line 85
    .line 86
    iput-object v0, p0, Lt4/d;->K:[I

    .line 87
    .line 88
    :goto_2
    iget-object v0, p0, Lt4/d;->J:[LZ3/M;

    .line 89
    .line 90
    array-length v0, v0

    .line 91
    if-ge v1, v0, :cond_3

    .line 92
    .line 93
    add-int/lit8 v0, v2, 0x1

    .line 94
    .line 95
    iget-object v3, p0, Lt4/d;->H:LZ3/p;

    .line 96
    .line 97
    const/4 v4, 0x3

    .line 98
    invoke-interface {v3, v2, v4}, LZ3/p;->track(II)LZ3/M;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Lz3/r;

    .line 107
    .line 108
    invoke-interface {v3, v4}, LZ3/M;->f(Lz3/r;)V

    .line 109
    .line 110
    .line 111
    iget-object v4, p0, Lt4/d;->J:[LZ3/M;

    .line 112
    .line 113
    aput-object v3, v4, v1

    .line 114
    .line 115
    iget-object v3, p0, Lt4/d;->K:[I

    .line 116
    .line 117
    aput v2, v3, v1

    .line 118
    .line 119
    add-int/lit8 v1, v1, 0x1

    .line 120
    .line 121
    move v2, v0

    .line 122
    goto :goto_2

    .line 123
    :cond_3
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, v0, v1}, Lt4/k;->b(LZ3/o;ZZ)LZ3/J;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 15
    .line 16
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 17
    .line 18
    :goto_0
    iput-object v2, p0, Lt4/d;->q:LUf/l0;

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 40
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "video/hevc"

    .line 6
    .line 7
    const-string v3, "video/avc"

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    :goto_0
    const/4 v7, 0x1

    .line 11
    :goto_1
    iget v8, v0, Lt4/d;->r:I

    .line 12
    .line 13
    iget-object v9, v0, Lt4/d;->m:Ljava/util/ArrayDeque;

    .line 14
    .line 15
    iget-object v10, v0, Lt4/d;->d:Landroid/util/SparseArray;

    .line 16
    .line 17
    iget-object v13, v0, Lt4/d;->o:LD3/j;

    .line 18
    .line 19
    iget-object v14, v0, Lt4/d;->i:LC3/K;

    .line 20
    .line 21
    iget-object v15, v0, Lt4/d;->p:LZ3/h;

    .line 22
    .line 23
    if-eqz v8, :cond_49

    .line 24
    .line 25
    iget-object v5, v0, Lt4/d;->n:Ljava/util/ArrayDeque;

    .line 26
    .line 27
    const/16 v19, 0x8

    .line 28
    .line 29
    iget-object v11, v0, Lt4/d;->j:LC3/U;

    .line 30
    .line 31
    iget v12, v0, Lt4/d;->b:I

    .line 32
    .line 33
    if-eq v8, v7, :cond_38

    .line 34
    .line 35
    const-wide v15, 0x7fffffffffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    if-eq v8, v4, :cond_33

    .line 41
    .line 42
    iget-object v8, v0, Lt4/d;->B:Lt4/d$b;

    .line 43
    .line 44
    if-nez v8, :cond_b

    .line 45
    .line 46
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    move/from16 v21, v4

    .line 51
    .line 52
    move/from16 v22, v7

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    :goto_2
    if-ge v7, v8, :cond_6

    .line 57
    .line 58
    invoke-virtual {v10, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v17

    .line 62
    move-object/from16 v9, v17

    .line 63
    .line 64
    check-cast v9, Lt4/d$b;

    .line 65
    .line 66
    iget-boolean v6, v9, Lt4/d$b;->m:Z

    .line 67
    .line 68
    move/from16 v17, v6

    .line 69
    .line 70
    if-nez v6, :cond_1

    .line 71
    .line 72
    iget v6, v9, Lt4/d$b;->f:I

    .line 73
    .line 74
    move/from16 v25, v7

    .line 75
    .line 76
    iget-object v7, v9, Lt4/d$b;->d:Lt4/o;

    .line 77
    .line 78
    iget v7, v7, Lt4/o;->b:I

    .line 79
    .line 80
    if-eq v6, v7, :cond_0

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_0
    move/from16 v26, v8

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_1
    move/from16 v25, v7

    .line 87
    .line 88
    :goto_3
    iget-object v6, v9, Lt4/d$b;->b:Lt4/n;

    .line 89
    .line 90
    if-eqz v17, :cond_2

    .line 91
    .line 92
    iget v7, v9, Lt4/d$b;->h:I

    .line 93
    .line 94
    move/from16 v26, v8

    .line 95
    .line 96
    iget v8, v6, Lt4/n;->d:I

    .line 97
    .line 98
    if-ne v7, v8, :cond_3

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_2
    move/from16 v26, v8

    .line 102
    .line 103
    :cond_3
    if-nez v17, :cond_4

    .line 104
    .line 105
    iget-object v6, v9, Lt4/d$b;->d:Lt4/o;

    .line 106
    .line 107
    iget-object v6, v6, Lt4/o;->c:[J

    .line 108
    .line 109
    iget v7, v9, Lt4/d$b;->f:I

    .line 110
    .line 111
    aget-wide v6, v6, v7

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    iget-object v6, v6, Lt4/n;->f:[J

    .line 115
    .line 116
    iget v7, v9, Lt4/d$b;->h:I

    .line 117
    .line 118
    aget-wide v6, v6, v7

    .line 119
    .line 120
    :goto_4
    cmp-long v8, v6, v15

    .line 121
    .line 122
    if-gez v8, :cond_5

    .line 123
    .line 124
    move-wide v15, v6

    .line 125
    move-object v4, v9

    .line 126
    :cond_5
    :goto_5
    add-int/lit8 v7, v25, 0x1

    .line 127
    .line 128
    move/from16 v8, v26

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    if-nez v4, :cond_8

    .line 132
    .line 133
    iget-wide v4, v0, Lt4/d;->w:J

    .line 134
    .line 135
    move-object v6, v1

    .line 136
    check-cast v6, LZ3/j;

    .line 137
    .line 138
    iget-wide v6, v6, LZ3/j;->d:J

    .line 139
    .line 140
    sub-long/2addr v4, v6

    .line 141
    long-to-int v4, v4

    .line 142
    if-ltz v4, :cond_7

    .line 143
    .line 144
    move-object v5, v1

    .line 145
    check-cast v5, LZ3/j;

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    invoke-virtual {v5, v4, v6}, LZ3/j;->h(IZ)Z

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Lt4/d;->f()V

    .line 152
    .line 153
    .line 154
    move/from16 v4, v21

    .line 155
    .line 156
    move/from16 v7, v22

    .line 157
    .line 158
    goto/16 :goto_1

    .line 159
    .line 160
    :cond_7
    const-string v0, "Offset to end of mdat was negative."

    .line 161
    .line 162
    const/4 v1, 0x0

    .line 163
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    throw v0

    .line 168
    :cond_8
    iget-boolean v6, v4, Lt4/d$b;->m:Z

    .line 169
    .line 170
    if-nez v6, :cond_9

    .line 171
    .line 172
    iget-object v6, v4, Lt4/d$b;->d:Lt4/o;

    .line 173
    .line 174
    iget-object v6, v6, Lt4/o;->c:[J

    .line 175
    .line 176
    iget v7, v4, Lt4/d$b;->f:I

    .line 177
    .line 178
    aget-wide v6, v6, v7

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_9
    iget-object v6, v4, Lt4/d$b;->b:Lt4/n;

    .line 182
    .line 183
    iget-object v6, v6, Lt4/n;->f:[J

    .line 184
    .line 185
    iget v7, v4, Lt4/d$b;->h:I

    .line 186
    .line 187
    aget-wide v6, v6, v7

    .line 188
    .line 189
    :goto_6
    move-object v8, v1

    .line 190
    check-cast v8, LZ3/j;

    .line 191
    .line 192
    iget-wide v8, v8, LZ3/j;->d:J

    .line 193
    .line 194
    sub-long/2addr v6, v8

    .line 195
    long-to-int v6, v6

    .line 196
    if-gez v6, :cond_a

    .line 197
    .line 198
    const-string v6, "Ignoring negative offset to sample data."

    .line 199
    .line 200
    invoke-static {v6}, LC3/x;->g(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const/4 v6, 0x0

    .line 204
    :cond_a
    move-object v7, v1

    .line 205
    check-cast v7, LZ3/j;

    .line 206
    .line 207
    const/4 v8, 0x0

    .line 208
    invoke-virtual {v7, v6, v8}, LZ3/j;->h(IZ)Z

    .line 209
    .line 210
    .line 211
    iput-object v4, v0, Lt4/d;->B:Lt4/d$b;

    .line 212
    .line 213
    move-object v8, v4

    .line 214
    goto :goto_7

    .line 215
    :cond_b
    move/from16 v21, v4

    .line 216
    .line 217
    move/from16 v22, v7

    .line 218
    .line 219
    :goto_7
    iget v4, v0, Lt4/d;->r:I

    .line 220
    .line 221
    iget-object v6, v8, Lt4/d$b;->a:LZ3/M;

    .line 222
    .line 223
    const/4 v7, 0x6

    .line 224
    const/4 v9, 0x4

    .line 225
    iget-object v10, v8, Lt4/d$b;->b:Lt4/n;

    .line 226
    .line 227
    const/4 v15, 0x3

    .line 228
    if-ne v4, v15, :cond_16

    .line 229
    .line 230
    iget-boolean v4, v8, Lt4/d$b;->m:Z

    .line 231
    .line 232
    if-nez v4, :cond_c

    .line 233
    .line 234
    iget-object v4, v8, Lt4/d$b;->d:Lt4/o;

    .line 235
    .line 236
    iget-object v4, v4, Lt4/o;->d:[I

    .line 237
    .line 238
    iget v15, v8, Lt4/d$b;->f:I

    .line 239
    .line 240
    aget v4, v4, v15

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_c
    iget-object v4, v10, Lt4/n;->h:[I

    .line 244
    .line 245
    iget v15, v8, Lt4/d$b;->f:I

    .line 246
    .line 247
    aget v4, v4, v15

    .line 248
    .line 249
    :goto_8
    iput v4, v0, Lt4/d;->C:I

    .line 250
    .line 251
    iget-object v4, v8, Lt4/d$b;->d:Lt4/o;

    .line 252
    .line 253
    iget-object v4, v4, Lt4/o;->a:Lt4/l;

    .line 254
    .line 255
    iget-object v4, v4, Lt4/l;->g:Lz3/r;

    .line 256
    .line 257
    iget-object v15, v4, Lz3/r;->o:Ljava/lang/String;

    .line 258
    .line 259
    invoke-static {v15, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v15

    .line 263
    if-eqz v15, :cond_e

    .line 264
    .line 265
    and-int/lit8 v4, v12, 0x40

    .line 266
    .line 267
    if-eqz v4, :cond_d

    .line 268
    .line 269
    :goto_9
    move/from16 v4, v22

    .line 270
    .line 271
    goto :goto_a

    .line 272
    :cond_d
    const/4 v4, 0x0

    .line 273
    goto :goto_a

    .line 274
    :cond_e
    iget-object v4, v4, Lz3/r;->o:Ljava/lang/String;

    .line 275
    .line 276
    invoke-static {v4, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    if-eqz v4, :cond_d

    .line 281
    .line 282
    and-int/lit16 v4, v12, 0x80

    .line 283
    .line 284
    if-eqz v4, :cond_d

    .line 285
    .line 286
    goto :goto_9

    .line 287
    :goto_a
    xor-int/lit8 v4, v4, 0x1

    .line 288
    .line 289
    iput-boolean v4, v0, Lt4/d;->F:Z

    .line 290
    .line 291
    iget v4, v8, Lt4/d$b;->f:I

    .line 292
    .line 293
    iget v12, v8, Lt4/d$b;->i:I

    .line 294
    .line 295
    if-ge v4, v12, :cond_13

    .line 296
    .line 297
    iget v2, v0, Lt4/d;->C:I

    .line 298
    .line 299
    check-cast v1, LZ3/j;

    .line 300
    .line 301
    const/4 v6, 0x0

    .line 302
    invoke-virtual {v1, v2, v6}, LZ3/j;->h(IZ)Z

    .line 303
    .line 304
    .line 305
    invoke-virtual {v8}, Lt4/d$b;->b()Lt4/m;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    if-nez v1, :cond_f

    .line 310
    .line 311
    goto :goto_b

    .line 312
    :cond_f
    iget-object v2, v10, Lt4/n;->n:LC3/K;

    .line 313
    .line 314
    iget v1, v1, Lt4/m;->d:I

    .line 315
    .line 316
    if-eqz v1, :cond_10

    .line 317
    .line 318
    invoke-virtual {v2, v1}, LC3/K;->O(I)V

    .line 319
    .line 320
    .line 321
    :cond_10
    iget v1, v8, Lt4/d$b;->f:I

    .line 322
    .line 323
    iget-boolean v3, v10, Lt4/n;->k:Z

    .line 324
    .line 325
    if-eqz v3, :cond_11

    .line 326
    .line 327
    iget-object v3, v10, Lt4/n;->l:[Z

    .line 328
    .line 329
    aget-boolean v1, v3, v1

    .line 330
    .line 331
    if-eqz v1, :cond_11

    .line 332
    .line 333
    invoke-virtual {v2}, LC3/K;->H()I

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    mul-int/2addr v1, v7

    .line 338
    invoke-virtual {v2, v1}, LC3/K;->O(I)V

    .line 339
    .line 340
    .line 341
    :cond_11
    :goto_b
    invoke-virtual {v8}, Lt4/d$b;->c()Z

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    if-nez v1, :cond_12

    .line 346
    .line 347
    const/4 v1, 0x0

    .line 348
    iput-object v1, v0, Lt4/d;->B:Lt4/d$b;

    .line 349
    .line 350
    :cond_12
    const/4 v15, 0x3

    .line 351
    iput v15, v0, Lt4/d;->r:I

    .line 352
    .line 353
    const/4 v4, 0x0

    .line 354
    return v4

    .line 355
    :cond_13
    const/4 v4, 0x0

    .line 356
    iget-object v12, v8, Lt4/d$b;->d:Lt4/o;

    .line 357
    .line 358
    iget-object v12, v12, Lt4/o;->a:Lt4/l;

    .line 359
    .line 360
    iget v12, v12, Lt4/l;->h:I

    .line 361
    .line 362
    move/from16 v15, v22

    .line 363
    .line 364
    if-ne v12, v15, :cond_14

    .line 365
    .line 366
    iget v12, v0, Lt4/d;->C:I

    .line 367
    .line 368
    add-int/lit8 v12, v12, -0x8

    .line 369
    .line 370
    iput v12, v0, Lt4/d;->C:I

    .line 371
    .line 372
    move-object v12, v1

    .line 373
    check-cast v12, LZ3/j;

    .line 374
    .line 375
    move/from16 v15, v19

    .line 376
    .line 377
    invoke-virtual {v12, v15, v4}, LZ3/j;->h(IZ)Z

    .line 378
    .line 379
    .line 380
    :cond_14
    iget-object v4, v8, Lt4/d$b;->d:Lt4/o;

    .line 381
    .line 382
    iget-object v4, v4, Lt4/o;->a:Lt4/l;

    .line 383
    .line 384
    iget-object v4, v4, Lt4/l;->g:Lz3/r;

    .line 385
    .line 386
    iget-object v4, v4, Lz3/r;->o:Ljava/lang/String;

    .line 387
    .line 388
    const-string v12, "audio/ac4"

    .line 389
    .line 390
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    if-eqz v4, :cond_15

    .line 395
    .line 396
    iget v4, v0, Lt4/d;->C:I

    .line 397
    .line 398
    const/4 v12, 0x7

    .line 399
    invoke-virtual {v8, v4, v12}, Lt4/d$b;->d(II)I

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    iput v4, v0, Lt4/d;->D:I

    .line 404
    .line 405
    iget v4, v0, Lt4/d;->C:I

    .line 406
    .line 407
    invoke-static {v4, v14}, LZ3/c;->a(ILC3/K;)V

    .line 408
    .line 409
    .line 410
    invoke-interface {v6, v12, v14}, LZ3/M;->b(ILC3/K;)V

    .line 411
    .line 412
    .line 413
    iget v4, v0, Lt4/d;->D:I

    .line 414
    .line 415
    add-int/2addr v4, v12

    .line 416
    iput v4, v0, Lt4/d;->D:I

    .line 417
    .line 418
    const/4 v12, 0x0

    .line 419
    goto :goto_c

    .line 420
    :cond_15
    iget v4, v0, Lt4/d;->C:I

    .line 421
    .line 422
    const/4 v12, 0x0

    .line 423
    invoke-virtual {v8, v4, v12}, Lt4/d$b;->d(II)I

    .line 424
    .line 425
    .line 426
    move-result v4

    .line 427
    iput v4, v0, Lt4/d;->D:I

    .line 428
    .line 429
    :goto_c
    iget v4, v0, Lt4/d;->C:I

    .line 430
    .line 431
    iget v14, v0, Lt4/d;->D:I

    .line 432
    .line 433
    add-int/2addr v4, v14

    .line 434
    iput v4, v0, Lt4/d;->C:I

    .line 435
    .line 436
    iput v9, v0, Lt4/d;->r:I

    .line 437
    .line 438
    iput v12, v0, Lt4/d;->E:I

    .line 439
    .line 440
    :cond_16
    iget-object v4, v8, Lt4/d$b;->d:Lt4/o;

    .line 441
    .line 442
    iget-boolean v12, v8, Lt4/d$b;->m:Z

    .line 443
    .line 444
    if-nez v12, :cond_17

    .line 445
    .line 446
    iget-object v10, v4, Lt4/o;->f:[J

    .line 447
    .line 448
    iget v12, v8, Lt4/d$b;->f:I

    .line 449
    .line 450
    aget-wide v14, v10, v12

    .line 451
    .line 452
    goto :goto_d

    .line 453
    :cond_17
    iget v12, v8, Lt4/d$b;->f:I

    .line 454
    .line 455
    iget-object v10, v10, Lt4/n;->i:[J

    .line 456
    .line 457
    aget-wide v14, v10, v12

    .line 458
    .line 459
    :goto_d
    if-eqz v11, :cond_18

    .line 460
    .line 461
    invoke-virtual {v11, v14, v15}, LC3/U;->a(J)J

    .line 462
    .line 463
    .line 464
    move-result-wide v14

    .line 465
    :cond_18
    iget-object v4, v4, Lt4/o;->a:Lt4/l;

    .line 466
    .line 467
    iget v10, v4, Lt4/l;->k:I

    .line 468
    .line 469
    if-eqz v10, :cond_2a

    .line 470
    .line 471
    iget-object v12, v0, Lt4/d;->f:LC3/K;

    .line 472
    .line 473
    iget-object v7, v12, LC3/K;->a:[B

    .line 474
    .line 475
    const/16 v24, 0x0

    .line 476
    .line 477
    aput-byte v24, v7, v24

    .line 478
    .line 479
    const/16 v22, 0x1

    .line 480
    .line 481
    aput-byte v24, v7, v22

    .line 482
    .line 483
    aput-byte v24, v7, v21

    .line 484
    .line 485
    rsub-int/lit8 v10, v10, 0x4

    .line 486
    .line 487
    :goto_e
    iget v9, v0, Lt4/d;->D:I

    .line 488
    .line 489
    move-object/from16 v17, v8

    .line 490
    .line 491
    iget v8, v0, Lt4/d;->C:I

    .line 492
    .line 493
    if-ge v9, v8, :cond_29

    .line 494
    .line 495
    iget v8, v0, Lt4/d;->E:I

    .line 496
    .line 497
    iget-object v9, v4, Lt4/l;->g:Lz3/r;

    .line 498
    .line 499
    if-nez v8, :cond_24

    .line 500
    .line 501
    iget-object v8, v0, Lt4/d;->J:[LZ3/M;

    .line 502
    .line 503
    array-length v8, v8

    .line 504
    move/from16 v19, v8

    .line 505
    .line 506
    iget v8, v4, Lt4/l;->k:I

    .line 507
    .line 508
    if-gtz v19, :cond_1a

    .line 509
    .line 510
    move-object/from16 v19, v4

    .line 511
    .line 512
    iget-boolean v4, v0, Lt4/d;->F:Z

    .line 513
    .line 514
    if-nez v4, :cond_19

    .line 515
    .line 516
    goto :goto_f

    .line 517
    :cond_19
    move/from16 v26, v8

    .line 518
    .line 519
    goto :goto_10

    .line 520
    :cond_1a
    move-object/from16 v19, v4

    .line 521
    .line 522
    :goto_f
    invoke-static {v9}, LD3/g;->e(Lz3/r;)I

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    move/from16 v25, v4

    .line 527
    .line 528
    add-int v4, v8, v25

    .line 529
    .line 530
    move/from16 v26, v8

    .line 531
    .line 532
    iget v8, v0, Lt4/d;->C:I

    .line 533
    .line 534
    move/from16 v27, v8

    .line 535
    .line 536
    iget v8, v0, Lt4/d;->D:I

    .line 537
    .line 538
    sub-int v8, v27, v8

    .line 539
    .line 540
    if-gt v4, v8, :cond_1b

    .line 541
    .line 542
    move/from16 v4, v25

    .line 543
    .line 544
    goto :goto_11

    .line 545
    :cond_1b
    :goto_10
    const/4 v4, 0x0

    .line 546
    :goto_11
    add-int v8, v26, v4

    .line 547
    .line 548
    move-object/from16 v32, v5

    .line 549
    .line 550
    move-object v5, v1

    .line 551
    check-cast v5, LZ3/j;

    .line 552
    .line 553
    move-object/from16 v33, v11

    .line 554
    .line 555
    const/4 v11, 0x0

    .line 556
    invoke-virtual {v5, v7, v10, v8, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 557
    .line 558
    .line 559
    invoke-virtual {v12, v11}, LC3/K;->N(I)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v12}, LC3/K;->m()I

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    if-ltz v5, :cond_23

    .line 567
    .line 568
    sub-int/2addr v5, v4

    .line 569
    iput v5, v0, Lt4/d;->E:I

    .line 570
    .line 571
    iget-object v5, v0, Lt4/d;->e:LC3/K;

    .line 572
    .line 573
    invoke-virtual {v5, v11}, LC3/K;->N(I)V

    .line 574
    .line 575
    .line 576
    const/4 v8, 0x4

    .line 577
    invoke-interface {v6, v8, v5}, LZ3/M;->b(ILC3/K;)V

    .line 578
    .line 579
    .line 580
    iget v5, v0, Lt4/d;->D:I

    .line 581
    .line 582
    add-int/2addr v5, v8

    .line 583
    iput v5, v0, Lt4/d;->D:I

    .line 584
    .line 585
    iget v5, v0, Lt4/d;->C:I

    .line 586
    .line 587
    add-int/2addr v5, v10

    .line 588
    iput v5, v0, Lt4/d;->C:I

    .line 589
    .line 590
    iget-object v5, v0, Lt4/d;->J:[LZ3/M;

    .line 591
    .line 592
    array-length v5, v5

    .line 593
    if-lez v5, :cond_20

    .line 594
    .line 595
    if-lez v4, :cond_20

    .line 596
    .line 597
    invoke-static {v9}, LD3/g;->c(Lz3/r;)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v5

    .line 601
    if-nez v5, :cond_1c

    .line 602
    .line 603
    goto :goto_15

    .line 604
    :cond_1c
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 605
    .line 606
    .line 607
    move-result v8

    .line 608
    sparse-switch v8, :sswitch_data_0

    .line 609
    .line 610
    .line 611
    :goto_12
    const/4 v5, -0x1

    .line 612
    goto :goto_13

    .line 613
    :sswitch_0
    const-string v8, "video/vvc"

    .line 614
    .line 615
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v5

    .line 619
    if-nez v5, :cond_1d

    .line 620
    .line 621
    goto :goto_12

    .line 622
    :cond_1d
    move/from16 v5, v21

    .line 623
    .line 624
    goto :goto_13

    .line 625
    :sswitch_1
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    move-result v5

    .line 629
    if-nez v5, :cond_1e

    .line 630
    .line 631
    goto :goto_12

    .line 632
    :cond_1e
    const/4 v5, 0x1

    .line 633
    goto :goto_13

    .line 634
    :sswitch_2
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 635
    .line 636
    .line 637
    move-result v5

    .line 638
    if-nez v5, :cond_1f

    .line 639
    .line 640
    goto :goto_12

    .line 641
    :cond_1f
    const/4 v5, 0x0

    .line 642
    :goto_13
    packed-switch v5, :pswitch_data_0

    .line 643
    .line 644
    .line 645
    goto :goto_15

    .line 646
    :pswitch_0
    const/4 v5, 0x5

    .line 647
    aget-byte v5, v7, v5

    .line 648
    .line 649
    and-int/lit16 v5, v5, 0xf8

    .line 650
    .line 651
    const/16 v23, 0x3

    .line 652
    .line 653
    shr-int/lit8 v5, v5, 0x3

    .line 654
    .line 655
    const/16 v8, 0x17

    .line 656
    .line 657
    if-ne v5, v8, :cond_20

    .line 658
    .line 659
    const/4 v11, 0x6

    .line 660
    goto :goto_14

    .line 661
    :pswitch_1
    const/16 v16, 0x4

    .line 662
    .line 663
    aget-byte v5, v7, v16

    .line 664
    .line 665
    and-int/lit8 v5, v5, 0x1f

    .line 666
    .line 667
    const/4 v11, 0x6

    .line 668
    if-ne v5, v11, :cond_21

    .line 669
    .line 670
    goto :goto_14

    .line 671
    :pswitch_2
    const/4 v11, 0x6

    .line 672
    const/16 v16, 0x4

    .line 673
    .line 674
    aget-byte v5, v7, v16

    .line 675
    .line 676
    and-int/lit8 v5, v5, 0x7e

    .line 677
    .line 678
    const/16 v22, 0x1

    .line 679
    .line 680
    shr-int/lit8 v5, v5, 0x1

    .line 681
    .line 682
    const/16 v8, 0x27

    .line 683
    .line 684
    if-ne v5, v8, :cond_21

    .line 685
    .line 686
    :goto_14
    const/4 v5, 0x1

    .line 687
    goto :goto_16

    .line 688
    :cond_20
    :goto_15
    const/4 v11, 0x6

    .line 689
    :cond_21
    const/4 v5, 0x0

    .line 690
    :goto_16
    iput-boolean v5, v0, Lt4/d;->G:Z

    .line 691
    .line 692
    invoke-interface {v6, v4, v12}, LZ3/M;->b(ILC3/K;)V

    .line 693
    .line 694
    .line 695
    iget v5, v0, Lt4/d;->D:I

    .line 696
    .line 697
    add-int/2addr v5, v4

    .line 698
    iput v5, v0, Lt4/d;->D:I

    .line 699
    .line 700
    if-lez v4, :cond_22

    .line 701
    .line 702
    iget-boolean v5, v0, Lt4/d;->F:Z

    .line 703
    .line 704
    if-nez v5, :cond_22

    .line 705
    .line 706
    invoke-static {v7, v4, v9}, LD3/g;->d([BILz3/r;)Z

    .line 707
    .line 708
    .line 709
    move-result v4

    .line 710
    if-eqz v4, :cond_22

    .line 711
    .line 712
    const/4 v4, 0x1

    .line 713
    iput-boolean v4, v0, Lt4/d;->F:Z

    .line 714
    .line 715
    :cond_22
    move-object/from16 v8, v17

    .line 716
    .line 717
    move-object/from16 v4, v19

    .line 718
    .line 719
    :goto_17
    move-object/from16 v5, v32

    .line 720
    .line 721
    move-object/from16 v11, v33

    .line 722
    .line 723
    goto/16 :goto_e

    .line 724
    .line 725
    :cond_23
    const-string v0, "Invalid NAL length"

    .line 726
    .line 727
    const/4 v1, 0x0

    .line 728
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    throw v0

    .line 733
    :cond_24
    move-object/from16 v19, v4

    .line 734
    .line 735
    move-object/from16 v32, v5

    .line 736
    .line 737
    move-object/from16 v33, v11

    .line 738
    .line 739
    const/4 v11, 0x6

    .line 740
    iget-boolean v4, v0, Lt4/d;->G:Z

    .line 741
    .line 742
    if-eqz v4, :cond_28

    .line 743
    .line 744
    iget-object v4, v0, Lt4/d;->g:LC3/K;

    .line 745
    .line 746
    invoke-virtual {v4, v8}, LC3/K;->K(I)V

    .line 747
    .line 748
    .line 749
    iget-object v5, v4, LC3/K;->a:[B

    .line 750
    .line 751
    iget v8, v0, Lt4/d;->E:I

    .line 752
    .line 753
    move-object v11, v1

    .line 754
    check-cast v11, LZ3/j;

    .line 755
    .line 756
    move-object/from16 v25, v2

    .line 757
    .line 758
    const/4 v2, 0x0

    .line 759
    invoke-virtual {v11, v5, v2, v8, v2}, LZ3/j;->readFully([BIIZ)Z

    .line 760
    .line 761
    .line 762
    iget v5, v0, Lt4/d;->E:I

    .line 763
    .line 764
    invoke-interface {v6, v5, v4}, LZ3/M;->b(ILC3/K;)V

    .line 765
    .line 766
    .line 767
    iget v5, v0, Lt4/d;->E:I

    .line 768
    .line 769
    iget-object v8, v4, LC3/K;->a:[B

    .line 770
    .line 771
    iget v11, v4, LC3/K;->c:I

    .line 772
    .line 773
    invoke-static {v8, v11}, LD3/g;->m([BI)I

    .line 774
    .line 775
    .line 776
    move-result v8

    .line 777
    invoke-virtual {v4, v2}, LC3/K;->N(I)V

    .line 778
    .line 779
    .line 780
    invoke-virtual {v4, v8}, LC3/K;->M(I)V

    .line 781
    .line 782
    .line 783
    iget v8, v9, Lz3/r;->q:I

    .line 784
    .line 785
    const/4 v9, -0x1

    .line 786
    if-ne v8, v9, :cond_25

    .line 787
    .line 788
    iget v8, v13, LD3/j;->e:I

    .line 789
    .line 790
    if-eqz v8, :cond_26

    .line 791
    .line 792
    invoke-virtual {v13, v2}, LD3/j;->c(I)V

    .line 793
    .line 794
    .line 795
    goto :goto_18

    .line 796
    :cond_25
    iget v2, v13, LD3/j;->e:I

    .line 797
    .line 798
    if-eq v2, v8, :cond_26

    .line 799
    .line 800
    invoke-virtual {v13, v8}, LD3/j;->c(I)V

    .line 801
    .line 802
    .line 803
    :cond_26
    :goto_18
    invoke-virtual {v13, v14, v15, v4}, LD3/j;->a(JLC3/K;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual/range {v17 .. v17}, Lt4/d$b;->a()I

    .line 807
    .line 808
    .line 809
    move-result v2

    .line 810
    const/16 v16, 0x4

    .line 811
    .line 812
    and-int/lit8 v2, v2, 0x4

    .line 813
    .line 814
    if-eqz v2, :cond_27

    .line 815
    .line 816
    const/4 v2, 0x0

    .line 817
    invoke-virtual {v13, v2}, LD3/j;->b(I)V

    .line 818
    .line 819
    .line 820
    goto :goto_19

    .line 821
    :cond_27
    const/4 v2, 0x0

    .line 822
    goto :goto_19

    .line 823
    :cond_28
    move-object/from16 v25, v2

    .line 824
    .line 825
    const/4 v2, 0x0

    .line 826
    const/16 v16, 0x4

    .line 827
    .line 828
    invoke-interface {v6, v1, v8, v2}, LZ3/M;->a(Lz3/m;IZ)I

    .line 829
    .line 830
    .line 831
    move-result v5

    .line 832
    :goto_19
    iget v2, v0, Lt4/d;->D:I

    .line 833
    .line 834
    add-int/2addr v2, v5

    .line 835
    iput v2, v0, Lt4/d;->D:I

    .line 836
    .line 837
    iget v2, v0, Lt4/d;->E:I

    .line 838
    .line 839
    sub-int/2addr v2, v5

    .line 840
    iput v2, v0, Lt4/d;->E:I

    .line 841
    .line 842
    move-object/from16 v8, v17

    .line 843
    .line 844
    move-object/from16 v4, v19

    .line 845
    .line 846
    move-object/from16 v2, v25

    .line 847
    .line 848
    goto/16 :goto_17

    .line 849
    .line 850
    :cond_29
    move-object/from16 v32, v5

    .line 851
    .line 852
    move-object/from16 v33, v11

    .line 853
    .line 854
    goto :goto_1b

    .line 855
    :cond_2a
    move-object/from16 v32, v5

    .line 856
    .line 857
    move-object/from16 v17, v8

    .line 858
    .line 859
    move-object/from16 v33, v11

    .line 860
    .line 861
    :goto_1a
    iget v2, v0, Lt4/d;->D:I

    .line 862
    .line 863
    iget v3, v0, Lt4/d;->C:I

    .line 864
    .line 865
    if-ge v2, v3, :cond_2b

    .line 866
    .line 867
    sub-int/2addr v3, v2

    .line 868
    const/4 v2, 0x0

    .line 869
    invoke-interface {v6, v1, v3, v2}, LZ3/M;->a(Lz3/m;IZ)I

    .line 870
    .line 871
    .line 872
    move-result v3

    .line 873
    iget v2, v0, Lt4/d;->D:I

    .line 874
    .line 875
    add-int/2addr v2, v3

    .line 876
    iput v2, v0, Lt4/d;->D:I

    .line 877
    .line 878
    goto :goto_1a

    .line 879
    :cond_2b
    :goto_1b
    invoke-virtual/range {v17 .. v17}, Lt4/d$b;->a()I

    .line 880
    .line 881
    .line 882
    move-result v1

    .line 883
    iget-boolean v2, v0, Lt4/d;->F:Z

    .line 884
    .line 885
    if-nez v2, :cond_2c

    .line 886
    .line 887
    const/high16 v2, 0x4000000

    .line 888
    .line 889
    or-int/2addr v1, v2

    .line 890
    :cond_2c
    move/from16 v28, v1

    .line 891
    .line 892
    invoke-virtual/range {v17 .. v17}, Lt4/d$b;->b()Lt4/m;

    .line 893
    .line 894
    .line 895
    move-result-object v1

    .line 896
    if-eqz v1, :cond_2d

    .line 897
    .line 898
    iget-object v1, v1, Lt4/m;->c:LZ3/M$a;

    .line 899
    .line 900
    move-object/from16 v31, v1

    .line 901
    .line 902
    goto :goto_1c

    .line 903
    :cond_2d
    const/16 v31, 0x0

    .line 904
    .line 905
    :goto_1c
    iget v1, v0, Lt4/d;->C:I

    .line 906
    .line 907
    const/16 v30, 0x0

    .line 908
    .line 909
    move/from16 v29, v1

    .line 910
    .line 911
    move-object/from16 v25, v6

    .line 912
    .line 913
    move-wide/from16 v26, v14

    .line 914
    .line 915
    invoke-interface/range {v25 .. v31}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 916
    .line 917
    .line 918
    :goto_1d
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 919
    .line 920
    .line 921
    move-result v1

    .line 922
    if-nez v1, :cond_31

    .line 923
    .line 924
    invoke-virtual/range {v32 .. v32}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 925
    .line 926
    .line 927
    move-result-object v1

    .line 928
    check-cast v1, Lt4/d$a;

    .line 929
    .line 930
    iget v2, v0, Lt4/d;->x:I

    .line 931
    .line 932
    iget v3, v1, Lt4/d$a;->c:I

    .line 933
    .line 934
    sub-int/2addr v2, v3

    .line 935
    iput v2, v0, Lt4/d;->x:I

    .line 936
    .line 937
    iget-boolean v2, v1, Lt4/d$a;->b:Z

    .line 938
    .line 939
    iget-wide v3, v1, Lt4/d$a;->a:J

    .line 940
    .line 941
    if-eqz v2, :cond_2e

    .line 942
    .line 943
    add-long v3, v3, v26

    .line 944
    .line 945
    :cond_2e
    move-object/from16 v2, v33

    .line 946
    .line 947
    if-eqz v33, :cond_2f

    .line 948
    .line 949
    invoke-virtual {v2, v3, v4}, LC3/U;->a(J)J

    .line 950
    .line 951
    .line 952
    move-result-wide v3

    .line 953
    :cond_2f
    move-wide v6, v3

    .line 954
    iget-object v3, v0, Lt4/d;->I:[LZ3/M;

    .line 955
    .line 956
    array-length v4, v3

    .line 957
    const/4 v12, 0x0

    .line 958
    :goto_1e
    if-ge v12, v4, :cond_30

    .line 959
    .line 960
    aget-object v5, v3, v12

    .line 961
    .line 962
    iget v10, v0, Lt4/d;->x:I

    .line 963
    .line 964
    const/4 v11, 0x0

    .line 965
    const/4 v8, 0x1

    .line 966
    iget v9, v1, Lt4/d$a;->c:I

    .line 967
    .line 968
    invoke-interface/range {v5 .. v11}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 969
    .line 970
    .line 971
    const/16 v22, 0x1

    .line 972
    .line 973
    add-int/lit8 v12, v12, 0x1

    .line 974
    .line 975
    goto :goto_1e

    .line 976
    :cond_30
    move-object/from16 v33, v2

    .line 977
    .line 978
    goto :goto_1d

    .line 979
    :cond_31
    invoke-virtual/range {v17 .. v17}, Lt4/d$b;->c()Z

    .line 980
    .line 981
    .line 982
    move-result v1

    .line 983
    if-nez v1, :cond_32

    .line 984
    .line 985
    const/4 v1, 0x0

    .line 986
    iput-object v1, v0, Lt4/d;->B:Lt4/d$b;

    .line 987
    .line 988
    :cond_32
    const/4 v15, 0x3

    .line 989
    iput v15, v0, Lt4/d;->r:I

    .line 990
    .line 991
    const/16 v24, 0x0

    .line 992
    .line 993
    return v24

    .line 994
    :cond_33
    move-object/from16 v25, v2

    .line 995
    .line 996
    move/from16 v21, v4

    .line 997
    .line 998
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 999
    .line 1000
    .line 1001
    move-result v2

    .line 1002
    const/4 v4, 0x0

    .line 1003
    const/4 v5, 0x0

    .line 1004
    :goto_1f
    if-ge v5, v2, :cond_35

    .line 1005
    .line 1006
    invoke-virtual {v10, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v6

    .line 1010
    check-cast v6, Lt4/d$b;

    .line 1011
    .line 1012
    iget-object v6, v6, Lt4/d$b;->b:Lt4/n;

    .line 1013
    .line 1014
    iget-boolean v7, v6, Lt4/n;->o:Z

    .line 1015
    .line 1016
    if-eqz v7, :cond_34

    .line 1017
    .line 1018
    iget-wide v6, v6, Lt4/n;->c:J

    .line 1019
    .line 1020
    cmp-long v8, v6, v15

    .line 1021
    .line 1022
    if-gez v8, :cond_34

    .line 1023
    .line 1024
    invoke-virtual {v10, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v4

    .line 1028
    check-cast v4, Lt4/d$b;

    .line 1029
    .line 1030
    move-wide v15, v6

    .line 1031
    :cond_34
    const/16 v22, 0x1

    .line 1032
    .line 1033
    add-int/lit8 v5, v5, 0x1

    .line 1034
    .line 1035
    goto :goto_1f

    .line 1036
    :cond_35
    if-nez v4, :cond_36

    .line 1037
    .line 1038
    const/4 v2, 0x3

    .line 1039
    iput v2, v0, Lt4/d;->r:I

    .line 1040
    .line 1041
    goto :goto_20

    .line 1042
    :cond_36
    move-object v2, v1

    .line 1043
    check-cast v2, LZ3/j;

    .line 1044
    .line 1045
    iget-wide v5, v2, LZ3/j;->d:J

    .line 1046
    .line 1047
    sub-long v5, v15, v5

    .line 1048
    .line 1049
    long-to-int v2, v5

    .line 1050
    if-ltz v2, :cond_37

    .line 1051
    .line 1052
    move-object v5, v1

    .line 1053
    check-cast v5, LZ3/j;

    .line 1054
    .line 1055
    const/4 v6, 0x0

    .line 1056
    invoke-virtual {v5, v2, v6}, LZ3/j;->h(IZ)Z

    .line 1057
    .line 1058
    .line 1059
    iget-object v2, v4, Lt4/d$b;->b:Lt4/n;

    .line 1060
    .line 1061
    iget-object v4, v2, Lt4/n;->n:LC3/K;

    .line 1062
    .line 1063
    iget-object v7, v4, LC3/K;->a:[B

    .line 1064
    .line 1065
    iget v8, v4, LC3/K;->c:I

    .line 1066
    .line 1067
    invoke-virtual {v5, v7, v6, v8, v6}, LZ3/j;->readFully([BIIZ)Z

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v4, v6}, LC3/K;->N(I)V

    .line 1071
    .line 1072
    .line 1073
    iput-boolean v6, v2, Lt4/n;->o:Z

    .line 1074
    .line 1075
    :goto_20
    move/from16 v4, v21

    .line 1076
    .line 1077
    :goto_21
    move-object/from16 v2, v25

    .line 1078
    .line 1079
    goto/16 :goto_0

    .line 1080
    .line 1081
    :cond_37
    const-string v0, "Offset to encryption data was negative."

    .line 1082
    .line 1083
    const/4 v1, 0x0

    .line 1084
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v0

    .line 1088
    throw v0

    .line 1089
    :cond_38
    move-object/from16 v25, v2

    .line 1090
    .line 1091
    move/from16 v21, v4

    .line 1092
    .line 1093
    move-object/from16 v32, v5

    .line 1094
    .line 1095
    move-object v2, v11

    .line 1096
    iget-wide v4, v0, Lt4/d;->t:J

    .line 1097
    .line 1098
    iget v6, v0, Lt4/d;->u:I

    .line 1099
    .line 1100
    int-to-long v6, v6

    .line 1101
    sub-long/2addr v4, v6

    .line 1102
    long-to-int v4, v4

    .line 1103
    iget-object v5, v0, Lt4/d;->v:LC3/K;

    .line 1104
    .line 1105
    if-eqz v5, :cond_47

    .line 1106
    .line 1107
    iget-object v6, v5, LC3/K;->a:[B

    .line 1108
    .line 1109
    move-object v7, v1

    .line 1110
    check-cast v7, LZ3/j;

    .line 1111
    .line 1112
    const/16 v8, 0x8

    .line 1113
    .line 1114
    const/4 v11, 0x0

    .line 1115
    invoke-virtual {v7, v6, v8, v4, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 1116
    .line 1117
    .line 1118
    new-instance v4, LD3/d$b;

    .line 1119
    .line 1120
    iget v6, v0, Lt4/d;->s:I

    .line 1121
    .line 1122
    invoke-direct {v4, v6, v5}, LD3/d$b;-><init>(ILC3/K;)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1126
    .line 1127
    .line 1128
    move-result v7

    .line 1129
    if-nez v7, :cond_39

    .line 1130
    .line 1131
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v2

    .line 1135
    check-cast v2, LD3/d$a;

    .line 1136
    .line 1137
    iget-object v2, v2, LD3/d$a;->c:Ljava/util/ArrayList;

    .line 1138
    .line 1139
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    goto :goto_24

    .line 1143
    :cond_39
    const v4, 0x73696478

    .line 1144
    .line 1145
    .line 1146
    if-ne v6, v4, :cond_3d

    .line 1147
    .line 1148
    move-object v2, v1

    .line 1149
    check-cast v2, LZ3/j;

    .line 1150
    .line 1151
    iget-wide v6, v2, LZ3/j;->d:J

    .line 1152
    .line 1153
    invoke-static {v6, v7, v5}, Lt4/d;->i(JLC3/K;)Landroid/util/Pair;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v4

    .line 1157
    iget-object v5, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1158
    .line 1159
    check-cast v5, LZ3/g;

    .line 1160
    .line 1161
    invoke-virtual {v15, v5}, LZ3/h;->a(LZ3/g;)V

    .line 1162
    .line 1163
    .line 1164
    iget-object v5, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 1165
    .line 1166
    check-cast v5, Ljava/lang/Long;

    .line 1167
    .line 1168
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 1169
    .line 1170
    .line 1171
    move-result-wide v5

    .line 1172
    iput-wide v5, v0, Lt4/d;->A:J

    .line 1173
    .line 1174
    iget-boolean v5, v0, Lt4/d;->M:Z

    .line 1175
    .line 1176
    iget-object v6, v15, LZ3/h;->a:Ljava/lang/Object;

    .line 1177
    .line 1178
    check-cast v6, Ljava/util/LinkedHashMap;

    .line 1179
    .line 1180
    if-nez v5, :cond_3b

    .line 1181
    .line 1182
    iget-object v5, v0, Lt4/d;->H:LZ3/p;

    .line 1183
    .line 1184
    invoke-interface {v6}, Ljava/util/Map;->size()I

    .line 1185
    .line 1186
    .line 1187
    move-result v7

    .line 1188
    const/4 v8, 0x1

    .line 1189
    if-ne v7, v8, :cond_3a

    .line 1190
    .line 1191
    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1192
    .line 1193
    check-cast v4, LZ3/F;

    .line 1194
    .line 1195
    goto :goto_22

    .line 1196
    :cond_3a
    invoke-virtual {v15}, LZ3/h;->b()LZ3/g;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v4

    .line 1200
    :goto_22
    invoke-interface {v5, v4}, LZ3/p;->b(LZ3/F;)V

    .line 1201
    .line 1202
    .line 1203
    iput-boolean v8, v0, Lt4/d;->L:Z

    .line 1204
    .line 1205
    goto :goto_23

    .line 1206
    :cond_3b
    const/4 v8, 0x1

    .line 1207
    :goto_23
    and-int/lit16 v4, v12, 0x100

    .line 1208
    .line 1209
    if-eqz v4, :cond_3c

    .line 1210
    .line 1211
    iget-boolean v4, v0, Lt4/d;->M:Z

    .line 1212
    .line 1213
    if-nez v4, :cond_3c

    .line 1214
    .line 1215
    invoke-interface {v6}, Ljava/util/Map;->size()I

    .line 1216
    .line 1217
    .line 1218
    move-result v4

    .line 1219
    if-le v4, v8, :cond_3c

    .line 1220
    .line 1221
    iget-wide v4, v2, LZ3/j;->d:J

    .line 1222
    .line 1223
    iput-wide v4, v0, Lt4/d;->N:J

    .line 1224
    .line 1225
    :cond_3c
    :goto_24
    move-object/from16 v23, v3

    .line 1226
    .line 1227
    goto/16 :goto_2a

    .line 1228
    .line 1229
    :cond_3d
    const v4, 0x656d7367

    .line 1230
    .line 1231
    .line 1232
    if-ne v6, v4, :cond_3c

    .line 1233
    .line 1234
    iget-object v4, v0, Lt4/d;->I:[LZ3/M;

    .line 1235
    .line 1236
    array-length v4, v4

    .line 1237
    if-nez v4, :cond_3e

    .line 1238
    .line 1239
    goto :goto_24

    .line 1240
    :cond_3e
    const/16 v15, 0x8

    .line 1241
    .line 1242
    invoke-virtual {v5, v15}, LC3/K;->N(I)V

    .line 1243
    .line 1244
    .line 1245
    invoke-virtual {v5}, LC3/K;->m()I

    .line 1246
    .line 1247
    .line 1248
    move-result v4

    .line 1249
    invoke-static {v4}, Lt4/b;->e(I)I

    .line 1250
    .line 1251
    .line 1252
    move-result v4

    .line 1253
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    if-eqz v4, :cond_40

    .line 1259
    .line 1260
    const/4 v15, 0x1

    .line 1261
    if-eq v4, v15, :cond_3f

    .line 1262
    .line 1263
    const-string v2, "Skipping unsupported emsg version: "

    .line 1264
    .line 1265
    invoke-static {v4, v2}, LA3/f;->f(ILjava/lang/String;)V

    .line 1266
    .line 1267
    .line 1268
    goto :goto_24

    .line 1269
    :cond_3f
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1270
    .line 1271
    .line 1272
    move-result-wide v12

    .line 1273
    invoke-virtual {v5}, LC3/K;->G()J

    .line 1274
    .line 1275
    .line 1276
    move-result-wide v8

    .line 1277
    sget-object v14, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1278
    .line 1279
    const-wide/32 v10, 0xf4240

    .line 1280
    .line 1281
    .line 1282
    invoke-static/range {v8 .. v14}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1283
    .line 1284
    .line 1285
    move-result-wide v15

    .line 1286
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1287
    .line 1288
    .line 1289
    move-result-wide v8

    .line 1290
    const-wide/16 v10, 0x3e8

    .line 1291
    .line 1292
    invoke-static/range {v8 .. v14}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1293
    .line 1294
    .line 1295
    move-result-wide v8

    .line 1296
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1297
    .line 1298
    .line 1299
    move-result-wide v10

    .line 1300
    invoke-virtual {v5}, LC3/K;->v()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v4

    .line 1304
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1305
    .line 1306
    .line 1307
    invoke-virtual {v5}, LC3/K;->v()Ljava/lang/String;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v12

    .line 1311
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1312
    .line 1313
    .line 1314
    move-wide/from16 v19, v6

    .line 1315
    .line 1316
    move-wide v13, v10

    .line 1317
    move-wide/from16 v10, v19

    .line 1318
    .line 1319
    :goto_25
    move-wide v6, v15

    .line 1320
    goto :goto_27

    .line 1321
    :cond_40
    invoke-virtual {v5}, LC3/K;->v()Ljava/lang/String;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v4

    .line 1325
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1326
    .line 1327
    .line 1328
    invoke-virtual {v5}, LC3/K;->v()Ljava/lang/String;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v12

    .line 1332
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1333
    .line 1334
    .line 1335
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1336
    .line 1337
    .line 1338
    move-result-wide v37

    .line 1339
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1340
    .line 1341
    .line 1342
    move-result-wide v33

    .line 1343
    sget-object v39, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1344
    .line 1345
    const-wide/32 v35, 0xf4240

    .line 1346
    .line 1347
    .line 1348
    invoke-static/range {v33 .. v39}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1349
    .line 1350
    .line 1351
    move-result-wide v8

    .line 1352
    iget-wide v10, v0, Lt4/d;->A:J

    .line 1353
    .line 1354
    cmp-long v13, v10, v6

    .line 1355
    .line 1356
    if-eqz v13, :cond_41

    .line 1357
    .line 1358
    add-long/2addr v10, v8

    .line 1359
    move-wide v15, v10

    .line 1360
    goto :goto_26

    .line 1361
    :cond_41
    move-wide v15, v6

    .line 1362
    :goto_26
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1363
    .line 1364
    .line 1365
    move-result-wide v33

    .line 1366
    const-wide/16 v35, 0x3e8

    .line 1367
    .line 1368
    invoke-static/range {v33 .. v39}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1369
    .line 1370
    .line 1371
    move-result-wide v10

    .line 1372
    invoke-virtual {v5}, LC3/K;->C()J

    .line 1373
    .line 1374
    .line 1375
    move-result-wide v13

    .line 1376
    move-wide/from16 v19, v10

    .line 1377
    .line 1378
    move-wide v10, v8

    .line 1379
    move-wide/from16 v8, v19

    .line 1380
    .line 1381
    move-wide/from16 v19, v6

    .line 1382
    .line 1383
    goto :goto_25

    .line 1384
    :goto_27
    invoke-virtual {v5}, LC3/K;->a()I

    .line 1385
    .line 1386
    .line 1387
    move-result v15

    .line 1388
    new-array v15, v15, [B

    .line 1389
    .line 1390
    invoke-virtual {v5}, LC3/K;->a()I

    .line 1391
    .line 1392
    .line 1393
    move-result v1

    .line 1394
    move-object/from16 v23, v3

    .line 1395
    .line 1396
    const/4 v3, 0x0

    .line 1397
    invoke-virtual {v5, v15, v3, v1}, LC3/K;->k([BII)V

    .line 1398
    .line 1399
    .line 1400
    new-instance v1, Lk4/a;

    .line 1401
    .line 1402
    new-instance v1, LC3/K;

    .line 1403
    .line 1404
    iget-object v3, v0, Lt4/d;->k:LNi/E;

    .line 1405
    .line 1406
    iget-object v5, v3, LNi/E;->b:Ljava/lang/Object;

    .line 1407
    .line 1408
    check-cast v5, Ljava/io/ByteArrayOutputStream;

    .line 1409
    .line 1410
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 1411
    .line 1412
    .line 1413
    iget-object v3, v3, LNi/E;->c:Ljava/lang/Object;

    .line 1414
    .line 1415
    check-cast v3, Ljava/io/DataOutputStream;

    .line 1416
    .line 1417
    :try_start_0
    invoke-virtual {v3, v4}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 1418
    .line 1419
    .line 1420
    const/4 v4, 0x0

    .line 1421
    invoke-virtual {v3, v4}, Ljava/io/DataOutputStream;->writeByte(I)V

    .line 1422
    .line 1423
    .line 1424
    invoke-virtual {v3, v12}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 1425
    .line 1426
    .line 1427
    invoke-virtual {v3, v4}, Ljava/io/DataOutputStream;->writeByte(I)V

    .line 1428
    .line 1429
    .line 1430
    invoke-virtual {v3, v8, v9}, Ljava/io/DataOutputStream;->writeLong(J)V

    .line 1431
    .line 1432
    .line 1433
    invoke-virtual {v3, v13, v14}, Ljava/io/DataOutputStream;->writeLong(J)V

    .line 1434
    .line 1435
    .line 1436
    invoke-virtual {v3, v15}, Ljava/io/OutputStream;->write([B)V

    .line 1437
    .line 1438
    .line 1439
    invoke-virtual {v3}, Ljava/io/DataOutputStream;->flush()V

    .line 1440
    .line 1441
    .line 1442
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 1443
    .line 1444
    .line 1445
    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1446
    invoke-direct {v1, v3}, LC3/K;-><init>([B)V

    .line 1447
    .line 1448
    .line 1449
    invoke-virtual {v1}, LC3/K;->a()I

    .line 1450
    .line 1451
    .line 1452
    move-result v3

    .line 1453
    iget-object v4, v0, Lt4/d;->I:[LZ3/M;

    .line 1454
    .line 1455
    array-length v5, v4

    .line 1456
    const/4 v8, 0x0

    .line 1457
    :goto_28
    if-ge v8, v5, :cond_42

    .line 1458
    .line 1459
    aget-object v9, v4, v8

    .line 1460
    .line 1461
    const/4 v12, 0x0

    .line 1462
    invoke-virtual {v1, v12}, LC3/K;->N(I)V

    .line 1463
    .line 1464
    .line 1465
    invoke-interface {v9, v3, v1}, LZ3/M;->b(ILC3/K;)V

    .line 1466
    .line 1467
    .line 1468
    const/4 v15, 0x1

    .line 1469
    add-int/2addr v8, v15

    .line 1470
    goto :goto_28

    .line 1471
    :cond_42
    const/4 v15, 0x1

    .line 1472
    cmp-long v1, v6, v19

    .line 1473
    .line 1474
    if-nez v1, :cond_43

    .line 1475
    .line 1476
    new-instance v1, Lt4/d$a;

    .line 1477
    .line 1478
    invoke-direct {v1, v3, v10, v11, v15}, Lt4/d$a;-><init>(IJZ)V

    .line 1479
    .line 1480
    .line 1481
    move-object/from16 v4, v32

    .line 1482
    .line 1483
    invoke-virtual {v4, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1484
    .line 1485
    .line 1486
    iget v1, v0, Lt4/d;->x:I

    .line 1487
    .line 1488
    add-int/2addr v1, v3

    .line 1489
    iput v1, v0, Lt4/d;->x:I

    .line 1490
    .line 1491
    goto :goto_2a

    .line 1492
    :cond_43
    move-object/from16 v4, v32

    .line 1493
    .line 1494
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1495
    .line 1496
    .line 1497
    move-result v1

    .line 1498
    if-nez v1, :cond_44

    .line 1499
    .line 1500
    new-instance v1, Lt4/d$a;

    .line 1501
    .line 1502
    const/4 v11, 0x0

    .line 1503
    invoke-direct {v1, v3, v6, v7, v11}, Lt4/d$a;-><init>(IJZ)V

    .line 1504
    .line 1505
    .line 1506
    invoke-virtual {v4, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1507
    .line 1508
    .line 1509
    iget v1, v0, Lt4/d;->x:I

    .line 1510
    .line 1511
    add-int/2addr v1, v3

    .line 1512
    iput v1, v0, Lt4/d;->x:I

    .line 1513
    .line 1514
    goto :goto_2a

    .line 1515
    :cond_44
    const/4 v11, 0x0

    .line 1516
    if-eqz v2, :cond_45

    .line 1517
    .line 1518
    invoke-virtual {v2}, LC3/U;->e()Z

    .line 1519
    .line 1520
    .line 1521
    move-result v1

    .line 1522
    if-nez v1, :cond_45

    .line 1523
    .line 1524
    new-instance v1, Lt4/d$a;

    .line 1525
    .line 1526
    invoke-direct {v1, v3, v6, v7, v11}, Lt4/d$a;-><init>(IJZ)V

    .line 1527
    .line 1528
    .line 1529
    invoke-virtual {v4, v1}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 1530
    .line 1531
    .line 1532
    iget v1, v0, Lt4/d;->x:I

    .line 1533
    .line 1534
    add-int/2addr v1, v3

    .line 1535
    iput v1, v0, Lt4/d;->x:I

    .line 1536
    .line 1537
    goto :goto_2a

    .line 1538
    :cond_45
    if-eqz v2, :cond_46

    .line 1539
    .line 1540
    invoke-virtual {v2, v6, v7}, LC3/U;->a(J)J

    .line 1541
    .line 1542
    .line 1543
    move-result-wide v6

    .line 1544
    :cond_46
    move-wide/from16 v34, v6

    .line 1545
    .line 1546
    iget-object v1, v0, Lt4/d;->I:[LZ3/M;

    .line 1547
    .line 1548
    array-length v2, v1

    .line 1549
    const/4 v4, 0x0

    .line 1550
    :goto_29
    if-ge v4, v2, :cond_48

    .line 1551
    .line 1552
    aget-object v33, v1, v4

    .line 1553
    .line 1554
    const/16 v39, 0x0

    .line 1555
    .line 1556
    const/16 v36, 0x1

    .line 1557
    .line 1558
    const/16 v38, 0x0

    .line 1559
    .line 1560
    move/from16 v37, v3

    .line 1561
    .line 1562
    invoke-interface/range {v33 .. v39}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 1563
    .line 1564
    .line 1565
    const/16 v22, 0x1

    .line 1566
    .line 1567
    add-int/lit8 v4, v4, 0x1

    .line 1568
    .line 1569
    goto :goto_29

    .line 1570
    :catch_0
    move-exception v0

    .line 1571
    new-instance v1, Ljava/lang/RuntimeException;

    .line 1572
    .line 1573
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 1574
    .line 1575
    .line 1576
    throw v1

    .line 1577
    :cond_47
    move-object/from16 v23, v3

    .line 1578
    .line 1579
    move-object/from16 v1, p1

    .line 1580
    .line 1581
    check-cast v1, LZ3/j;

    .line 1582
    .line 1583
    const/4 v2, 0x0

    .line 1584
    invoke-virtual {v1, v4, v2}, LZ3/j;->h(IZ)Z

    .line 1585
    .line 1586
    .line 1587
    :cond_48
    :goto_2a
    move-object/from16 v1, p1

    .line 1588
    .line 1589
    check-cast v1, LZ3/j;

    .line 1590
    .line 1591
    iget-wide v1, v1, LZ3/j;->d:J

    .line 1592
    .line 1593
    invoke-virtual {v0, v1, v2}, Lt4/d;->j(J)V

    .line 1594
    .line 1595
    .line 1596
    move-object/from16 v1, p1

    .line 1597
    .line 1598
    move/from16 v4, v21

    .line 1599
    .line 1600
    move-object/from16 v3, v23

    .line 1601
    .line 1602
    goto/16 :goto_21

    .line 1603
    .line 1604
    :cond_49
    move-object/from16 v25, v2

    .line 1605
    .line 1606
    move-object/from16 v23, v3

    .line 1607
    .line 1608
    move/from16 v21, v4

    .line 1609
    .line 1610
    iget v1, v0, Lt4/d;->u:I

    .line 1611
    .line 1612
    const-wide/16 v2, -0x1

    .line 1613
    .line 1614
    iget-object v4, v0, Lt4/d;->l:LC3/K;

    .line 1615
    .line 1616
    if-nez v1, :cond_4c

    .line 1617
    .line 1618
    iget-object v1, v4, LC3/K;->a:[B

    .line 1619
    .line 1620
    move-object/from16 v5, p1

    .line 1621
    .line 1622
    check-cast v5, LZ3/j;

    .line 1623
    .line 1624
    const/4 v6, 0x1

    .line 1625
    const/16 v8, 0x8

    .line 1626
    .line 1627
    const/4 v11, 0x0

    .line 1628
    invoke-virtual {v5, v1, v11, v8, v6}, LZ3/j;->readFully([BIIZ)Z

    .line 1629
    .line 1630
    .line 1631
    move-result v1

    .line 1632
    if-nez v1, :cond_4b

    .line 1633
    .line 1634
    iget-wide v4, v0, Lt4/d;->N:J

    .line 1635
    .line 1636
    cmp-long v1, v4, v2

    .line 1637
    .line 1638
    if-eqz v1, :cond_4a

    .line 1639
    .line 1640
    move-object/from16 v1, p2

    .line 1641
    .line 1642
    iput-wide v4, v1, LZ3/E;->a:J

    .line 1643
    .line 1644
    iput-wide v2, v0, Lt4/d;->N:J

    .line 1645
    .line 1646
    iget-object v1, v0, Lt4/d;->H:LZ3/p;

    .line 1647
    .line 1648
    invoke-virtual {v15}, LZ3/h;->b()LZ3/g;

    .line 1649
    .line 1650
    .line 1651
    move-result-object v2

    .line 1652
    invoke-interface {v1, v2}, LZ3/p;->b(LZ3/F;)V

    .line 1653
    .line 1654
    .line 1655
    iput-boolean v6, v0, Lt4/d;->M:Z

    .line 1656
    .line 1657
    return v6

    .line 1658
    :cond_4a
    const/4 v11, 0x0

    .line 1659
    invoke-virtual {v13, v11}, LD3/j;->b(I)V

    .line 1660
    .line 1661
    .line 1662
    const/16 v18, -0x1

    .line 1663
    .line 1664
    return v18

    .line 1665
    :cond_4b
    move-object/from16 v1, p2

    .line 1666
    .line 1667
    const/16 v8, 0x8

    .line 1668
    .line 1669
    const/4 v11, 0x0

    .line 1670
    const/16 v18, -0x1

    .line 1671
    .line 1672
    iput v8, v0, Lt4/d;->u:I

    .line 1673
    .line 1674
    invoke-virtual {v4, v11}, LC3/K;->N(I)V

    .line 1675
    .line 1676
    .line 1677
    invoke-virtual {v4}, LC3/K;->C()J

    .line 1678
    .line 1679
    .line 1680
    move-result-wide v5

    .line 1681
    iput-wide v5, v0, Lt4/d;->t:J

    .line 1682
    .line 1683
    invoke-virtual {v4}, LC3/K;->m()I

    .line 1684
    .line 1685
    .line 1686
    move-result v5

    .line 1687
    iput v5, v0, Lt4/d;->s:I

    .line 1688
    .line 1689
    goto :goto_2b

    .line 1690
    :cond_4c
    move-object/from16 v1, p2

    .line 1691
    .line 1692
    const/16 v18, -0x1

    .line 1693
    .line 1694
    :goto_2b
    iget-wide v5, v0, Lt4/d;->t:J

    .line 1695
    .line 1696
    const-wide/16 v7, 0x1

    .line 1697
    .line 1698
    cmp-long v7, v5, v7

    .line 1699
    .line 1700
    if-nez v7, :cond_4d

    .line 1701
    .line 1702
    iget-object v5, v4, LC3/K;->a:[B

    .line 1703
    .line 1704
    move-object/from16 v6, p1

    .line 1705
    .line 1706
    check-cast v6, LZ3/j;

    .line 1707
    .line 1708
    const/16 v8, 0x8

    .line 1709
    .line 1710
    const/4 v11, 0x0

    .line 1711
    invoke-virtual {v6, v5, v8, v8, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 1712
    .line 1713
    .line 1714
    iget v5, v0, Lt4/d;->u:I

    .line 1715
    .line 1716
    add-int/2addr v5, v8

    .line 1717
    iput v5, v0, Lt4/d;->u:I

    .line 1718
    .line 1719
    invoke-virtual {v4}, LC3/K;->G()J

    .line 1720
    .line 1721
    .line 1722
    move-result-wide v5

    .line 1723
    iput-wide v5, v0, Lt4/d;->t:J

    .line 1724
    .line 1725
    goto :goto_2c

    .line 1726
    :cond_4d
    const-wide/16 v7, 0x0

    .line 1727
    .line 1728
    cmp-long v5, v5, v7

    .line 1729
    .line 1730
    if-nez v5, :cond_4f

    .line 1731
    .line 1732
    move-object/from16 v5, p1

    .line 1733
    .line 1734
    check-cast v5, LZ3/j;

    .line 1735
    .line 1736
    iget-wide v5, v5, LZ3/j;->c:J

    .line 1737
    .line 1738
    cmp-long v7, v5, v2

    .line 1739
    .line 1740
    if-nez v7, :cond_4e

    .line 1741
    .line 1742
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 1743
    .line 1744
    .line 1745
    move-result v7

    .line 1746
    if-nez v7, :cond_4e

    .line 1747
    .line 1748
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 1749
    .line 1750
    .line 1751
    move-result-object v5

    .line 1752
    check-cast v5, LD3/d$a;

    .line 1753
    .line 1754
    iget-wide v5, v5, LD3/d$a;->b:J

    .line 1755
    .line 1756
    :cond_4e
    cmp-long v7, v5, v2

    .line 1757
    .line 1758
    if-eqz v7, :cond_4f

    .line 1759
    .line 1760
    move-object/from16 v7, p1

    .line 1761
    .line 1762
    check-cast v7, LZ3/j;

    .line 1763
    .line 1764
    iget-wide v7, v7, LZ3/j;->d:J

    .line 1765
    .line 1766
    sub-long/2addr v5, v7

    .line 1767
    iget v7, v0, Lt4/d;->u:I

    .line 1768
    .line 1769
    int-to-long v7, v7

    .line 1770
    add-long/2addr v5, v7

    .line 1771
    iput-wide v5, v0, Lt4/d;->t:J

    .line 1772
    .line 1773
    :cond_4f
    :goto_2c
    iget-wide v5, v0, Lt4/d;->t:J

    .line 1774
    .line 1775
    iget v7, v0, Lt4/d;->u:I

    .line 1776
    .line 1777
    int-to-long v11, v7

    .line 1778
    cmp-long v5, v5, v11

    .line 1779
    .line 1780
    if-gez v5, :cond_51

    .line 1781
    .line 1782
    iget v5, v0, Lt4/d;->s:I

    .line 1783
    .line 1784
    const v6, 0x66726565

    .line 1785
    .line 1786
    .line 1787
    if-ne v5, v6, :cond_50

    .line 1788
    .line 1789
    const/16 v8, 0x8

    .line 1790
    .line 1791
    if-ne v7, v8, :cond_50

    .line 1792
    .line 1793
    iput-wide v11, v0, Lt4/d;->t:J

    .line 1794
    .line 1795
    goto :goto_2d

    .line 1796
    :cond_50
    const-string v0, "Atom size less than header length (unsupported)."

    .line 1797
    .line 1798
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 1799
    .line 1800
    .line 1801
    move-result-object v0

    .line 1802
    throw v0

    .line 1803
    :cond_51
    :goto_2d
    iget-wide v5, v0, Lt4/d;->N:J

    .line 1804
    .line 1805
    cmp-long v2, v5, v2

    .line 1806
    .line 1807
    if-eqz v2, :cond_53

    .line 1808
    .line 1809
    iget v2, v0, Lt4/d;->s:I

    .line 1810
    .line 1811
    const v3, 0x73696478

    .line 1812
    .line 1813
    .line 1814
    if-ne v2, v3, :cond_52

    .line 1815
    .line 1816
    iget-wide v2, v0, Lt4/d;->t:J

    .line 1817
    .line 1818
    long-to-int v2, v2

    .line 1819
    invoke-virtual {v14, v2}, LC3/K;->K(I)V

    .line 1820
    .line 1821
    .line 1822
    iget-object v2, v4, LC3/K;->a:[B

    .line 1823
    .line 1824
    iget-object v3, v14, LC3/K;->a:[B

    .line 1825
    .line 1826
    const/16 v8, 0x8

    .line 1827
    .line 1828
    const/4 v11, 0x0

    .line 1829
    invoke-static {v2, v11, v3, v11, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1830
    .line 1831
    .line 1832
    iget-object v2, v14, LC3/K;->a:[B

    .line 1833
    .line 1834
    iget-wide v3, v0, Lt4/d;->t:J

    .line 1835
    .line 1836
    iget v5, v0, Lt4/d;->u:I

    .line 1837
    .line 1838
    int-to-long v5, v5

    .line 1839
    sub-long/2addr v3, v5

    .line 1840
    long-to-int v3, v3

    .line 1841
    move-object/from16 v4, p1

    .line 1842
    .line 1843
    check-cast v4, LZ3/j;

    .line 1844
    .line 1845
    const/16 v8, 0x8

    .line 1846
    .line 1847
    const/4 v11, 0x0

    .line 1848
    invoke-virtual {v4, v2, v8, v3, v11}, LZ3/j;->readFully([BIIZ)Z

    .line 1849
    .line 1850
    .line 1851
    move-object/from16 v2, p1

    .line 1852
    .line 1853
    check-cast v2, LZ3/j;

    .line 1854
    .line 1855
    invoke-virtual {v2}, LZ3/j;->getPeekPosition()J

    .line 1856
    .line 1857
    .line 1858
    move-result-wide v2

    .line 1859
    invoke-static {v2, v3, v14}, Lt4/d;->i(JLC3/K;)Landroid/util/Pair;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v2

    .line 1863
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 1864
    .line 1865
    check-cast v2, LZ3/g;

    .line 1866
    .line 1867
    invoke-virtual {v15, v2}, LZ3/h;->a(LZ3/g;)V

    .line 1868
    .line 1869
    .line 1870
    goto :goto_2e

    .line 1871
    :cond_52
    iget-wide v2, v0, Lt4/d;->t:J

    .line 1872
    .line 1873
    sub-long/2addr v2, v11

    .line 1874
    long-to-int v2, v2

    .line 1875
    move-object/from16 v3, p1

    .line 1876
    .line 1877
    check-cast v3, LZ3/j;

    .line 1878
    .line 1879
    const/4 v15, 0x1

    .line 1880
    invoke-virtual {v3, v2, v15}, LZ3/j;->h(IZ)Z

    .line 1881
    .line 1882
    .line 1883
    :goto_2e
    invoke-virtual {v0}, Lt4/d;->f()V

    .line 1884
    .line 1885
    .line 1886
    move/from16 v2, v21

    .line 1887
    .line 1888
    :goto_2f
    const/4 v11, 0x0

    .line 1889
    const/4 v15, 0x1

    .line 1890
    goto/16 :goto_35

    .line 1891
    .line 1892
    :cond_53
    move-object/from16 v2, p1

    .line 1893
    .line 1894
    check-cast v2, LZ3/j;

    .line 1895
    .line 1896
    iget-wide v2, v2, LZ3/j;->d:J

    .line 1897
    .line 1898
    int-to-long v5, v7

    .line 1899
    sub-long/2addr v2, v5

    .line 1900
    iget v5, v0, Lt4/d;->s:I

    .line 1901
    .line 1902
    const v6, 0x6d646174

    .line 1903
    .line 1904
    .line 1905
    const v7, 0x6d6f6f66

    .line 1906
    .line 1907
    .line 1908
    if-eq v5, v7, :cond_54

    .line 1909
    .line 1910
    if-ne v5, v6, :cond_55

    .line 1911
    .line 1912
    :cond_54
    iget-boolean v5, v0, Lt4/d;->L:Z

    .line 1913
    .line 1914
    if-nez v5, :cond_55

    .line 1915
    .line 1916
    iget-object v5, v0, Lt4/d;->H:LZ3/p;

    .line 1917
    .line 1918
    new-instance v8, LZ3/F$b;

    .line 1919
    .line 1920
    iget-wide v11, v0, Lt4/d;->z:J

    .line 1921
    .line 1922
    invoke-direct {v8, v11, v12, v2, v3}, LZ3/F$b;-><init>(JJ)V

    .line 1923
    .line 1924
    .line 1925
    invoke-interface {v5, v8}, LZ3/p;->b(LZ3/F;)V

    .line 1926
    .line 1927
    .line 1928
    const/4 v15, 0x1

    .line 1929
    iput-boolean v15, v0, Lt4/d;->L:Z

    .line 1930
    .line 1931
    :cond_55
    iget v5, v0, Lt4/d;->s:I

    .line 1932
    .line 1933
    if-ne v5, v7, :cond_56

    .line 1934
    .line 1935
    invoke-virtual {v10}, Landroid/util/SparseArray;->size()I

    .line 1936
    .line 1937
    .line 1938
    move-result v5

    .line 1939
    const/4 v8, 0x0

    .line 1940
    :goto_30
    if-ge v8, v5, :cond_56

    .line 1941
    .line 1942
    invoke-virtual {v10, v8}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v11

    .line 1946
    check-cast v11, Lt4/d$b;

    .line 1947
    .line 1948
    iget-object v11, v11, Lt4/d$b;->b:Lt4/n;

    .line 1949
    .line 1950
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1951
    .line 1952
    .line 1953
    iput-wide v2, v11, Lt4/n;->c:J

    .line 1954
    .line 1955
    iput-wide v2, v11, Lt4/n;->b:J

    .line 1956
    .line 1957
    const/16 v22, 0x1

    .line 1958
    .line 1959
    add-int/lit8 v8, v8, 0x1

    .line 1960
    .line 1961
    goto :goto_30

    .line 1962
    :cond_56
    iget v5, v0, Lt4/d;->s:I

    .line 1963
    .line 1964
    if-ne v5, v6, :cond_57

    .line 1965
    .line 1966
    const/4 v6, 0x0

    .line 1967
    iput-object v6, v0, Lt4/d;->B:Lt4/d$b;

    .line 1968
    .line 1969
    iget-wide v4, v0, Lt4/d;->t:J

    .line 1970
    .line 1971
    add-long/2addr v2, v4

    .line 1972
    iput-wide v2, v0, Lt4/d;->w:J

    .line 1973
    .line 1974
    move/from16 v2, v21

    .line 1975
    .line 1976
    iput v2, v0, Lt4/d;->r:I

    .line 1977
    .line 1978
    goto :goto_2f

    .line 1979
    :cond_57
    move/from16 v2, v21

    .line 1980
    .line 1981
    const v3, 0x6d6f6f76

    .line 1982
    .line 1983
    .line 1984
    const v6, 0x6d657461

    .line 1985
    .line 1986
    .line 1987
    if-eq v5, v3, :cond_58

    .line 1988
    .line 1989
    const v3, 0x7472616b

    .line 1990
    .line 1991
    .line 1992
    if-eq v5, v3, :cond_58

    .line 1993
    .line 1994
    const v3, 0x6d646961

    .line 1995
    .line 1996
    .line 1997
    if-eq v5, v3, :cond_58

    .line 1998
    .line 1999
    const v3, 0x6d696e66

    .line 2000
    .line 2001
    .line 2002
    if-eq v5, v3, :cond_58

    .line 2003
    .line 2004
    const v3, 0x7374626c

    .line 2005
    .line 2006
    .line 2007
    if-eq v5, v3, :cond_58

    .line 2008
    .line 2009
    if-eq v5, v7, :cond_58

    .line 2010
    .line 2011
    const v3, 0x74726166

    .line 2012
    .line 2013
    .line 2014
    if-eq v5, v3, :cond_58

    .line 2015
    .line 2016
    const v3, 0x6d766578

    .line 2017
    .line 2018
    .line 2019
    if-eq v5, v3, :cond_58

    .line 2020
    .line 2021
    const v3, 0x65647473

    .line 2022
    .line 2023
    .line 2024
    if-eq v5, v3, :cond_58

    .line 2025
    .line 2026
    if-ne v5, v6, :cond_59

    .line 2027
    .line 2028
    :cond_58
    const/4 v15, 0x1

    .line 2029
    goto/16 :goto_33

    .line 2030
    .line 2031
    :cond_59
    const v3, 0x68646c72    # 4.3148E24f

    .line 2032
    .line 2033
    .line 2034
    const-wide/32 v6, 0x7fffffff

    .line 2035
    .line 2036
    .line 2037
    if-eq v5, v3, :cond_5c

    .line 2038
    .line 2039
    const v3, 0x6d646864

    .line 2040
    .line 2041
    .line 2042
    if-eq v5, v3, :cond_5c

    .line 2043
    .line 2044
    const v3, 0x6d766864

    .line 2045
    .line 2046
    .line 2047
    if-eq v5, v3, :cond_5c

    .line 2048
    .line 2049
    const v3, 0x73696478

    .line 2050
    .line 2051
    .line 2052
    if-eq v5, v3, :cond_5c

    .line 2053
    .line 2054
    const v3, 0x73747364

    .line 2055
    .line 2056
    .line 2057
    if-eq v5, v3, :cond_5c

    .line 2058
    .line 2059
    const v3, 0x73747473

    .line 2060
    .line 2061
    .line 2062
    if-eq v5, v3, :cond_5c

    .line 2063
    .line 2064
    const v3, 0x63747473

    .line 2065
    .line 2066
    .line 2067
    if-eq v5, v3, :cond_5c

    .line 2068
    .line 2069
    const v3, 0x73747363

    .line 2070
    .line 2071
    .line 2072
    if-eq v5, v3, :cond_5c

    .line 2073
    .line 2074
    const v3, 0x7374737a

    .line 2075
    .line 2076
    .line 2077
    if-eq v5, v3, :cond_5c

    .line 2078
    .line 2079
    const v3, 0x73747a32

    .line 2080
    .line 2081
    .line 2082
    if-eq v5, v3, :cond_5c

    .line 2083
    .line 2084
    const v3, 0x7374636f

    .line 2085
    .line 2086
    .line 2087
    if-eq v5, v3, :cond_5c

    .line 2088
    .line 2089
    const v3, 0x636f3634

    .line 2090
    .line 2091
    .line 2092
    if-eq v5, v3, :cond_5c

    .line 2093
    .line 2094
    const v3, 0x73747373

    .line 2095
    .line 2096
    .line 2097
    if-eq v5, v3, :cond_5c

    .line 2098
    .line 2099
    const v3, 0x74666474

    .line 2100
    .line 2101
    .line 2102
    if-eq v5, v3, :cond_5c

    .line 2103
    .line 2104
    const v3, 0x74666864

    .line 2105
    .line 2106
    .line 2107
    if-eq v5, v3, :cond_5c

    .line 2108
    .line 2109
    const v3, 0x746b6864

    .line 2110
    .line 2111
    .line 2112
    if-eq v5, v3, :cond_5c

    .line 2113
    .line 2114
    const v3, 0x74726578

    .line 2115
    .line 2116
    .line 2117
    if-eq v5, v3, :cond_5c

    .line 2118
    .line 2119
    const v3, 0x7472756e

    .line 2120
    .line 2121
    .line 2122
    if-eq v5, v3, :cond_5c

    .line 2123
    .line 2124
    const v3, 0x70737368    # 3.013775E29f

    .line 2125
    .line 2126
    .line 2127
    if-eq v5, v3, :cond_5c

    .line 2128
    .line 2129
    const v3, 0x7361697a

    .line 2130
    .line 2131
    .line 2132
    if-eq v5, v3, :cond_5c

    .line 2133
    .line 2134
    const v3, 0x7361696f

    .line 2135
    .line 2136
    .line 2137
    if-eq v5, v3, :cond_5c

    .line 2138
    .line 2139
    const v3, 0x73656e63

    .line 2140
    .line 2141
    .line 2142
    if-eq v5, v3, :cond_5c

    .line 2143
    .line 2144
    const v3, 0x75756964

    .line 2145
    .line 2146
    .line 2147
    if-eq v5, v3, :cond_5c

    .line 2148
    .line 2149
    const v3, 0x73626770

    .line 2150
    .line 2151
    .line 2152
    if-eq v5, v3, :cond_5c

    .line 2153
    .line 2154
    const v3, 0x73677064

    .line 2155
    .line 2156
    .line 2157
    if-eq v5, v3, :cond_5c

    .line 2158
    .line 2159
    const v3, 0x656c7374

    .line 2160
    .line 2161
    .line 2162
    if-eq v5, v3, :cond_5c

    .line 2163
    .line 2164
    const v3, 0x6d656864

    .line 2165
    .line 2166
    .line 2167
    if-eq v5, v3, :cond_5c

    .line 2168
    .line 2169
    const v3, 0x656d7367

    .line 2170
    .line 2171
    .line 2172
    if-eq v5, v3, :cond_5c

    .line 2173
    .line 2174
    const v3, 0x75647461

    .line 2175
    .line 2176
    .line 2177
    if-eq v5, v3, :cond_5c

    .line 2178
    .line 2179
    const v3, 0x6b657973

    .line 2180
    .line 2181
    .line 2182
    if-eq v5, v3, :cond_5c

    .line 2183
    .line 2184
    const v3, 0x696c7374

    .line 2185
    .line 2186
    .line 2187
    if-ne v5, v3, :cond_5a

    .line 2188
    .line 2189
    goto :goto_32

    .line 2190
    :cond_5a
    iget-wide v3, v0, Lt4/d;->t:J

    .line 2191
    .line 2192
    cmp-long v3, v3, v6

    .line 2193
    .line 2194
    if-gtz v3, :cond_5b

    .line 2195
    .line 2196
    const/4 v6, 0x0

    .line 2197
    iput-object v6, v0, Lt4/d;->v:LC3/K;

    .line 2198
    .line 2199
    const/4 v15, 0x1

    .line 2200
    iput v15, v0, Lt4/d;->r:I

    .line 2201
    .line 2202
    :goto_31
    const/4 v11, 0x0

    .line 2203
    goto/16 :goto_35

    .line 2204
    .line 2205
    :cond_5b
    const-string v0, "Skipping atom with length > 2147483647 (unsupported)."

    .line 2206
    .line 2207
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v0

    .line 2211
    throw v0

    .line 2212
    :cond_5c
    :goto_32
    iget v3, v0, Lt4/d;->u:I

    .line 2213
    .line 2214
    const/16 v8, 0x8

    .line 2215
    .line 2216
    if-ne v3, v8, :cond_5e

    .line 2217
    .line 2218
    iget-wide v8, v0, Lt4/d;->t:J

    .line 2219
    .line 2220
    cmp-long v3, v8, v6

    .line 2221
    .line 2222
    if-gtz v3, :cond_5d

    .line 2223
    .line 2224
    new-instance v3, LC3/K;

    .line 2225
    .line 2226
    iget-wide v5, v0, Lt4/d;->t:J

    .line 2227
    .line 2228
    long-to-int v5, v5

    .line 2229
    invoke-direct {v3, v5}, LC3/K;-><init>(I)V

    .line 2230
    .line 2231
    .line 2232
    iget-object v4, v4, LC3/K;->a:[B

    .line 2233
    .line 2234
    iget-object v5, v3, LC3/K;->a:[B

    .line 2235
    .line 2236
    const/16 v8, 0x8

    .line 2237
    .line 2238
    const/4 v11, 0x0

    .line 2239
    invoke-static {v4, v11, v5, v11, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2240
    .line 2241
    .line 2242
    iput-object v3, v0, Lt4/d;->v:LC3/K;

    .line 2243
    .line 2244
    const/4 v15, 0x1

    .line 2245
    iput v15, v0, Lt4/d;->r:I

    .line 2246
    .line 2247
    goto :goto_31

    .line 2248
    :cond_5d
    const-string v0, "Leaf atom with length > 2147483647 (unsupported)."

    .line 2249
    .line 2250
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 2251
    .line 2252
    .line 2253
    move-result-object v0

    .line 2254
    throw v0

    .line 2255
    :cond_5e
    const-string v0, "Leaf atom defines extended atom size (unsupported)."

    .line 2256
    .line 2257
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 2258
    .line 2259
    .line 2260
    move-result-object v0

    .line 2261
    throw v0

    .line 2262
    :goto_33
    move-object/from16 v3, p1

    .line 2263
    .line 2264
    check-cast v3, LZ3/j;

    .line 2265
    .line 2266
    iget-wide v7, v3, LZ3/j;->d:J

    .line 2267
    .line 2268
    iget-wide v10, v0, Lt4/d;->t:J

    .line 2269
    .line 2270
    add-long/2addr v7, v10

    .line 2271
    const-wide/16 v12, 0x8

    .line 2272
    .line 2273
    sub-long/2addr v7, v12

    .line 2274
    iget v4, v0, Lt4/d;->u:I

    .line 2275
    .line 2276
    int-to-long v12, v4

    .line 2277
    cmp-long v4, v10, v12

    .line 2278
    .line 2279
    if-eqz v4, :cond_5f

    .line 2280
    .line 2281
    if-ne v5, v6, :cond_5f

    .line 2282
    .line 2283
    const/16 v4, 0x8

    .line 2284
    .line 2285
    invoke-virtual {v14, v4}, LC3/K;->K(I)V

    .line 2286
    .line 2287
    .line 2288
    iget-object v5, v14, LC3/K;->a:[B

    .line 2289
    .line 2290
    const/4 v11, 0x0

    .line 2291
    invoke-virtual {v3, v5, v11, v4, v11}, LZ3/j;->peekFully([BIIZ)Z

    .line 2292
    .line 2293
    .line 2294
    invoke-static {v14}, Lt4/b;->a(LC3/K;)V

    .line 2295
    .line 2296
    .line 2297
    iget v4, v14, LC3/K;->b:I

    .line 2298
    .line 2299
    invoke-virtual {v3, v4, v11}, LZ3/j;->h(IZ)Z

    .line 2300
    .line 2301
    .line 2302
    iput v11, v3, LZ3/j;->f:I

    .line 2303
    .line 2304
    goto :goto_34

    .line 2305
    :cond_5f
    const/4 v11, 0x0

    .line 2306
    :goto_34
    new-instance v3, LD3/d$a;

    .line 2307
    .line 2308
    iget v4, v0, Lt4/d;->s:I

    .line 2309
    .line 2310
    invoke-direct {v3, v4, v7, v8}, LD3/d$a;-><init>(IJ)V

    .line 2311
    .line 2312
    .line 2313
    invoke-virtual {v9, v3}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 2314
    .line 2315
    .line 2316
    iget-wide v3, v0, Lt4/d;->t:J

    .line 2317
    .line 2318
    iget v5, v0, Lt4/d;->u:I

    .line 2319
    .line 2320
    int-to-long v5, v5

    .line 2321
    cmp-long v3, v3, v5

    .line 2322
    .line 2323
    if-nez v3, :cond_60

    .line 2324
    .line 2325
    invoke-virtual {v0, v7, v8}, Lt4/d;->j(J)V

    .line 2326
    .line 2327
    .line 2328
    goto :goto_35

    .line 2329
    :cond_60
    invoke-virtual {v0}, Lt4/d;->f()V

    .line 2330
    .line 2331
    .line 2332
    :goto_35
    move-object/from16 v1, p1

    .line 2333
    .line 2334
    move v4, v2

    .line 2335
    move v7, v15

    .line 2336
    move-object/from16 v3, v23

    .line 2337
    .line 2338
    move-object/from16 v2, v25

    .line 2339
    .line 2340
    goto/16 :goto_1

    .line 2341
    .line 2342
    nop

    :sswitch_data_0
    .sparse-switch
        -0x63185e82 -> :sswitch_2
        0x4f62373a -> :sswitch_1
        0x4f62860f -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lt4/d;->q:LUf/l0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lt4/d;->r:I

    .line 3
    .line 4
    iput v0, p0, Lt4/d;->u:I

    .line 5
    .line 6
    return-void
.end method

.method public final j(J)V
    .locals 58
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    :cond_0
    :goto_0
    iget-object v7, v0, Lt4/d;->m:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v8

    .line 9
    if-nez v8, :cond_61

    .line 10
    .line 11
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    check-cast v8, LD3/d$a;

    .line 16
    .line 17
    iget-wide v8, v8, LD3/d$a;->b:J

    .line 18
    .line 19
    cmp-long v8, v8, p1

    .line 20
    .line 21
    if-nez v8, :cond_61

    .line 22
    .line 23
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    move-object v9, v8

    .line 28
    check-cast v9, LD3/d$a;

    .line 29
    .line 30
    iget v8, v9, LD3/d;->a:I

    .line 31
    .line 32
    iget-object v10, v0, Lt4/d;->d:Landroid/util/SparseArray;

    .line 33
    .line 34
    iget-object v11, v9, LD3/d$a;->c:Ljava/util/ArrayList;

    .line 35
    .line 36
    const v13, 0x6d6f6f76

    .line 37
    .line 38
    .line 39
    iget v14, v0, Lt4/d;->b:I

    .line 40
    .line 41
    const/16 v15, 0xc

    .line 42
    .line 43
    const/16 v18, 0x2

    .line 44
    .line 45
    const/16 v19, 0x10

    .line 46
    .line 47
    if-ne v8, v13, :cond_14

    .line 48
    .line 49
    invoke-static {v11}, Lt4/d;->g(Ljava/util/ArrayList;)Lz3/p;

    .line 50
    .line 51
    .line 52
    move-result-object v13

    .line 53
    const v7, 0x6d766578

    .line 54
    .line 55
    .line 56
    invoke-virtual {v9, v7}, LD3/d$a;->b(I)LD3/d$a;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    new-instance v8, Landroid/util/SparseArray;

    .line 64
    .line 65
    invoke-direct {v8}, Landroid/util/SparseArray;-><init>()V

    .line 66
    .line 67
    .line 68
    iget-object v7, v7, LD3/d$a;->c:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    const/4 v1, 0x0

    .line 75
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    const/16 v20, 0x4

    .line 81
    .line 82
    :goto_1
    if-ge v1, v11, :cond_4

    .line 83
    .line 84
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v16

    .line 88
    move-object/from16 v12, v16

    .line 89
    .line 90
    check-cast v12, LD3/d$b;

    .line 91
    .line 92
    const/16 v21, 0x0

    .line 93
    .line 94
    iget v2, v12, LD3/d;->a:I

    .line 95
    .line 96
    const/16 v22, 0x1

    .line 97
    .line 98
    const v6, 0x74726578

    .line 99
    .line 100
    .line 101
    iget-object v12, v12, LD3/d$b;->b:LC3/K;

    .line 102
    .line 103
    if-ne v2, v6, :cond_1

    .line 104
    .line 105
    invoke-virtual {v12, v15}, LC3/K;->N(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v12}, LC3/K;->m()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {v12}, LC3/K;->m()I

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    add-int/lit8 v6, v6, -0x1

    .line 117
    .line 118
    invoke-virtual {v12}, LC3/K;->m()I

    .line 119
    .line 120
    .line 121
    move-result v15

    .line 122
    invoke-virtual {v12}, LC3/K;->m()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-virtual {v12}, LC3/K;->m()I

    .line 127
    .line 128
    .line 129
    move-result v12

    .line 130
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    move/from16 v24, v1

    .line 135
    .line 136
    new-instance v1, Lt4/c;

    .line 137
    .line 138
    invoke-direct {v1, v6, v15, v3, v12}, Lt4/c;-><init>(IIII)V

    .line 139
    .line 140
    .line 141
    invoke-static {v2, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v2, Ljava/lang/Integer;

    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v1, Lt4/c;

    .line 156
    .line 157
    invoke-virtual {v8, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_1
    move/from16 v24, v1

    .line 162
    .line 163
    const v1, 0x6d656864

    .line 164
    .line 165
    .line 166
    if-ne v2, v1, :cond_3

    .line 167
    .line 168
    const/16 v1, 0x8

    .line 169
    .line 170
    invoke-virtual {v12, v1}, LC3/K;->N(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v12}, LC3/K;->m()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-static {v1}, Lt4/b;->e(I)I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-nez v1, :cond_2

    .line 182
    .line 183
    invoke-virtual {v12}, LC3/K;->C()J

    .line 184
    .line 185
    .line 186
    move-result-wide v1

    .line 187
    goto :goto_2

    .line 188
    :cond_2
    invoke-virtual {v12}, LC3/K;->G()J

    .line 189
    .line 190
    .line 191
    move-result-wide v1

    .line 192
    :goto_2
    move-wide v4, v1

    .line 193
    :cond_3
    :goto_3
    add-int/lit8 v1, v24, 0x1

    .line 194
    .line 195
    const/16 v15, 0xc

    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_4
    const/16 v21, 0x0

    .line 199
    .line 200
    const/16 v22, 0x1

    .line 201
    .line 202
    const v1, 0x6d657461

    .line 203
    .line 204
    .line 205
    invoke-virtual {v9, v1}, LD3/d$a;->b(I)LD3/d$a;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    if-eqz v1, :cond_5

    .line 210
    .line 211
    invoke-static {v1}, Lt4/b;->f(LD3/d$a;)Lz3/z;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    :goto_4
    move-object v2, v10

    .line 216
    goto :goto_5

    .line 217
    :cond_5
    const/4 v1, 0x0

    .line 218
    goto :goto_4

    .line 219
    :goto_5
    new-instance v10, LZ3/z;

    .line 220
    .line 221
    invoke-direct {v10}, LZ3/z;-><init>()V

    .line 222
    .line 223
    .line 224
    const v3, 0x75647461

    .line 225
    .line 226
    .line 227
    invoke-virtual {v9, v3}, LD3/d$a;->c(I)LD3/d$b;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    if-eqz v3, :cond_6

    .line 232
    .line 233
    invoke-static {v3}, Lt4/b;->j(LD3/d$b;)Lz3/z;

    .line 234
    .line 235
    .line 236
    move-result-object v12

    .line 237
    invoke-virtual {v10, v12}, LZ3/z;->b(Lz3/z;)V

    .line 238
    .line 239
    .line 240
    move-object v3, v12

    .line 241
    goto :goto_6

    .line 242
    :cond_6
    const/4 v3, 0x0

    .line 243
    :goto_6
    new-instance v6, Lz3/z;

    .line 244
    .line 245
    const v7, 0x6d766864

    .line 246
    .line 247
    .line 248
    invoke-virtual {v9, v7}, LD3/d$a;->c(I)LD3/d$b;

    .line 249
    .line 250
    .line 251
    move-result-object v7

    .line 252
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    iget-object v7, v7, LD3/d$b;->b:LC3/K;

    .line 256
    .line 257
    invoke-static {v7}, Lt4/b;->g(LC3/K;)LD3/f;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    move/from16 v11, v22

    .line 262
    .line 263
    new-array v12, v11, [Lz3/z$a;

    .line 264
    .line 265
    aput-object v7, v12, v21

    .line 266
    .line 267
    invoke-direct {v6, v12}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 268
    .line 269
    .line 270
    and-int/lit8 v7, v14, 0x10

    .line 271
    .line 272
    if-eqz v7, :cond_7

    .line 273
    .line 274
    const/4 v14, 0x1

    .line 275
    goto :goto_7

    .line 276
    :cond_7
    move/from16 v14, v21

    .line 277
    .line 278
    :goto_7
    new-instance v7, LC2/b;

    .line 279
    .line 280
    const/16 v11, 0x9

    .line 281
    .line 282
    invoke-direct {v7, v0, v11}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 283
    .line 284
    .line 285
    const/16 v17, 0x0

    .line 286
    .line 287
    const/4 v15, 0x0

    .line 288
    move-wide v11, v4

    .line 289
    move-object/from16 v16, v7

    .line 290
    .line 291
    invoke-static/range {v9 .. v17}, Lt4/b;->i(LD3/d$a;LZ3/z;JLz3/p;ZZLTf/e;Z)Ljava/util/ArrayList;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 300
    .line 301
    .line 302
    move-result v7

    .line 303
    if-nez v7, :cond_f

    .line 304
    .line 305
    invoke-static {v4}, LNj/u0;->j(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    move/from16 v9, v21

    .line 310
    .line 311
    :goto_8
    if-ge v9, v5, :cond_e

    .line 312
    .line 313
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v11

    .line 317
    check-cast v11, Lt4/o;

    .line 318
    .line 319
    iget-object v12, v11, Lt4/o;->a:Lt4/l;

    .line 320
    .line 321
    iget v13, v12, Lt4/l;->b:I

    .line 322
    .line 323
    const/4 v14, 0x3

    .line 324
    iget-object v15, v12, Lt4/l;->g:Lz3/r;

    .line 325
    .line 326
    if-ne v13, v14, :cond_a

    .line 327
    .line 328
    iget-object v13, v15, Lz3/r;->o:Ljava/lang/String;

    .line 329
    .line 330
    const-string v14, "application/x-mp4-cea-608"

    .line 331
    .line 332
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v13

    .line 336
    if-eqz v13, :cond_a

    .line 337
    .line 338
    iget-object v13, v0, Lt4/d;->K:[I

    .line 339
    .line 340
    array-length v13, v13

    .line 341
    if-lez v13, :cond_a

    .line 342
    .line 343
    move/from16 v13, v21

    .line 344
    .line 345
    :goto_9
    iget-object v14, v0, Lt4/d;->c:Ljava/util/List;

    .line 346
    .line 347
    move-object/from16 v16, v7

    .line 348
    .line 349
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 350
    .line 351
    .line 352
    move-result v7

    .line 353
    if-ge v13, v7, :cond_9

    .line 354
    .line 355
    invoke-interface {v14, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    check-cast v7, Lz3/r;

    .line 360
    .line 361
    iget-object v7, v7, Lz3/r;->d:Ljava/lang/String;

    .line 362
    .line 363
    iget-object v14, v15, Lz3/r;->d:Ljava/lang/String;

    .line 364
    .line 365
    invoke-static {v7, v14}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v7

    .line 369
    if-eqz v7, :cond_8

    .line 370
    .line 371
    iget-object v7, v0, Lt4/d;->K:[I

    .line 372
    .line 373
    aget v7, v7, v13

    .line 374
    .line 375
    goto :goto_a

    .line 376
    :cond_8
    const/16 v22, 0x1

    .line 377
    .line 378
    add-int/lit8 v13, v13, 0x1

    .line 379
    .line 380
    move-object/from16 v7, v16

    .line 381
    .line 382
    goto :goto_9

    .line 383
    :cond_9
    iget-object v7, v0, Lt4/d;->K:[I

    .line 384
    .line 385
    aget v7, v7, v21

    .line 386
    .line 387
    goto :goto_a

    .line 388
    :cond_a
    move-object/from16 v16, v7

    .line 389
    .line 390
    move v7, v9

    .line 391
    :goto_a
    iget-object v13, v0, Lt4/d;->H:LZ3/p;

    .line 392
    .line 393
    iget v14, v12, Lt4/l;->b:I

    .line 394
    .line 395
    invoke-interface {v13, v7, v14}, LZ3/p;->track(II)LZ3/M;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    move-object v13, v4

    .line 400
    move/from16 v17, v5

    .line 401
    .line 402
    iget-wide v4, v12, Lt4/l;->e:J

    .line 403
    .line 404
    invoke-interface {v7, v4, v5}, LZ3/M;->g(J)V

    .line 405
    .line 406
    .line 407
    move/from16 v24, v9

    .line 408
    .line 409
    invoke-virtual {v15}, Lz3/r;->a()Lz3/r$a;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    move-object/from16 v25, v13

    .line 414
    .line 415
    invoke-static/range {v16 .. v16}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v13

    .line 419
    iput-object v13, v9, Lz3/r$a;->m:Ljava/lang/String;

    .line 420
    .line 421
    const/4 v13, 0x1

    .line 422
    if-ne v14, v13, :cond_b

    .line 423
    .line 424
    iget v13, v10, LZ3/z;->a:I

    .line 425
    .line 426
    move-wide/from16 v26, v4

    .line 427
    .line 428
    const/4 v4, -0x1

    .line 429
    if-eq v13, v4, :cond_c

    .line 430
    .line 431
    iget v5, v10, LZ3/z;->b:I

    .line 432
    .line 433
    if-eq v5, v4, :cond_c

    .line 434
    .line 435
    iput v13, v9, Lz3/r$a;->I:I

    .line 436
    .line 437
    iput v5, v9, Lz3/r$a;->J:I

    .line 438
    .line 439
    goto :goto_b

    .line 440
    :cond_b
    move-wide/from16 v26, v4

    .line 441
    .line 442
    :cond_c
    :goto_b
    iget-object v4, v15, Lz3/r;->l:Lz3/z;

    .line 443
    .line 444
    filled-new-array {v3, v6}, [Lz3/z;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    invoke-static {v14, v1, v9, v4, v5}, Lt4/f;->f(ILz3/z;Lz3/r$a;Lz3/z;[Lz3/z;)V

    .line 449
    .line 450
    .line 451
    new-instance v4, Lt4/d$b;

    .line 452
    .line 453
    invoke-virtual {v8}, Landroid/util/SparseArray;->size()I

    .line 454
    .line 455
    .line 456
    move-result v5

    .line 457
    iget v12, v12, Lt4/l;->a:I

    .line 458
    .line 459
    const/4 v13, 0x1

    .line 460
    if-ne v5, v13, :cond_d

    .line 461
    .line 462
    move/from16 v5, v21

    .line 463
    .line 464
    invoke-virtual {v8, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v13

    .line 468
    check-cast v13, Lt4/c;

    .line 469
    .line 470
    goto :goto_c

    .line 471
    :cond_d
    invoke-virtual {v8, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v5

    .line 475
    move-object v13, v5

    .line 476
    check-cast v13, Lt4/c;

    .line 477
    .line 478
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 479
    .line 480
    .line 481
    :goto_c
    new-instance v5, Lz3/r;

    .line 482
    .line 483
    invoke-direct {v5, v9}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 484
    .line 485
    .line 486
    invoke-direct {v4, v7, v11, v13, v5}, Lt4/d$b;-><init>(LZ3/M;Lt4/o;Lt4/c;Lz3/r;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v2, v12, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    iget-wide v4, v0, Lt4/d;->z:J

    .line 493
    .line 494
    move-wide/from16 v11, v26

    .line 495
    .line 496
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 497
    .line 498
    .line 499
    move-result-wide v4

    .line 500
    iput-wide v4, v0, Lt4/d;->z:J

    .line 501
    .line 502
    const/16 v22, 0x1

    .line 503
    .line 504
    add-int/lit8 v9, v24, 0x1

    .line 505
    .line 506
    move-object/from16 v7, v16

    .line 507
    .line 508
    move/from16 v5, v17

    .line 509
    .line 510
    move-object/from16 v4, v25

    .line 511
    .line 512
    const/16 v21, 0x0

    .line 513
    .line 514
    goto/16 :goto_8

    .line 515
    .line 516
    :cond_e
    iget-object v1, v0, Lt4/d;->H:LZ3/p;

    .line 517
    .line 518
    invoke-interface {v1}, LZ3/p;->endTracks()V

    .line 519
    .line 520
    .line 521
    goto :goto_10

    .line 522
    :cond_f
    move-object/from16 v25, v4

    .line 523
    .line 524
    move/from16 v17, v5

    .line 525
    .line 526
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    move/from16 v3, v17

    .line 531
    .line 532
    if-ne v1, v3, :cond_10

    .line 533
    .line 534
    const/4 v1, 0x1

    .line 535
    goto :goto_d

    .line 536
    :cond_10
    const/4 v1, 0x0

    .line 537
    :goto_d
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 538
    .line 539
    .line 540
    const/4 v1, 0x0

    .line 541
    :goto_e
    if-ge v1, v3, :cond_12

    .line 542
    .line 543
    move-object/from16 v13, v25

    .line 544
    .line 545
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v4

    .line 549
    check-cast v4, Lt4/o;

    .line 550
    .line 551
    iget-object v5, v4, Lt4/o;->a:Lt4/l;

    .line 552
    .line 553
    iget v6, v5, Lt4/l;->a:I

    .line 554
    .line 555
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v6

    .line 559
    check-cast v6, Lt4/d$b;

    .line 560
    .line 561
    invoke-virtual {v8}, Landroid/util/SparseArray;->size()I

    .line 562
    .line 563
    .line 564
    move-result v7

    .line 565
    const/4 v11, 0x1

    .line 566
    if-ne v7, v11, :cond_11

    .line 567
    .line 568
    const/4 v7, 0x0

    .line 569
    invoke-virtual {v8, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v5

    .line 573
    check-cast v5, Lt4/c;

    .line 574
    .line 575
    goto :goto_f

    .line 576
    :cond_11
    iget v5, v5, Lt4/l;->a:I

    .line 577
    .line 578
    invoke-virtual {v8, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    check-cast v5, Lt4/c;

    .line 583
    .line 584
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 585
    .line 586
    .line 587
    :goto_f
    iput-object v4, v6, Lt4/d$b;->d:Lt4/o;

    .line 588
    .line 589
    iput-object v5, v6, Lt4/d$b;->e:Lt4/c;

    .line 590
    .line 591
    iget-object v4, v6, Lt4/d$b;->a:LZ3/M;

    .line 592
    .line 593
    iget-object v5, v6, Lt4/d$b;->j:Lz3/r;

    .line 594
    .line 595
    invoke-interface {v4, v5}, LZ3/M;->f(Lz3/r;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v6}, Lt4/d$b;->e()V

    .line 599
    .line 600
    .line 601
    const/16 v22, 0x1

    .line 602
    .line 603
    add-int/lit8 v1, v1, 0x1

    .line 604
    .line 605
    move-object/from16 v25, v13

    .line 606
    .line 607
    goto :goto_e

    .line 608
    :cond_12
    :goto_10
    move/from16 v10, v19

    .line 609
    .line 610
    move/from16 v15, v20

    .line 611
    .line 612
    const/16 v8, 0x8

    .line 613
    .line 614
    const/4 v13, 0x0

    .line 615
    :cond_13
    const/16 v22, 0x1

    .line 616
    .line 617
    goto/16 :goto_0

    .line 618
    .line 619
    :cond_14
    move-object v2, v10

    .line 620
    const/16 v20, 0x4

    .line 621
    .line 622
    const v1, 0x6d6f6f66

    .line 623
    .line 624
    .line 625
    if-ne v8, v1, :cond_60

    .line 626
    .line 627
    iget-object v1, v9, LD3/d$a;->d:Ljava/util/ArrayList;

    .line 628
    .line 629
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 630
    .line 631
    .line 632
    move-result v3

    .line 633
    const/4 v6, 0x0

    .line 634
    :goto_11
    if-ge v6, v3, :cond_5a

    .line 635
    .line 636
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v7

    .line 640
    check-cast v7, LD3/d$a;

    .line 641
    .line 642
    iget v8, v7, LD3/d;->a:I

    .line 643
    .line 644
    const v9, 0x74726166

    .line 645
    .line 646
    .line 647
    if-ne v8, v9, :cond_59

    .line 648
    .line 649
    const v8, 0x74666864

    .line 650
    .line 651
    .line 652
    invoke-virtual {v7, v8}, LD3/d$a;->c(I)LD3/d$b;

    .line 653
    .line 654
    .line 655
    move-result-object v8

    .line 656
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 657
    .line 658
    .line 659
    iget-object v8, v8, LD3/d$b;->b:LC3/K;

    .line 660
    .line 661
    const/16 v9, 0x8

    .line 662
    .line 663
    invoke-virtual {v8, v9}, LC3/K;->N(I)V

    .line 664
    .line 665
    .line 666
    invoke-virtual {v8}, LC3/K;->m()I

    .line 667
    .line 668
    .line 669
    move-result v9

    .line 670
    sget-object v10, Lt4/b;->a:[B

    .line 671
    .line 672
    invoke-virtual {v8}, LC3/K;->m()I

    .line 673
    .line 674
    .line 675
    move-result v10

    .line 676
    invoke-virtual {v2, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v10

    .line 680
    check-cast v10, Lt4/d$b;

    .line 681
    .line 682
    if-nez v10, :cond_15

    .line 683
    .line 684
    const/4 v10, 0x0

    .line 685
    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    goto :goto_17

    .line 691
    :cond_15
    const/16 v22, 0x1

    .line 692
    .line 693
    and-int/lit8 v12, v9, 0x1

    .line 694
    .line 695
    iget-object v13, v10, Lt4/d$b;->b:Lt4/n;

    .line 696
    .line 697
    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    if-eqz v12, :cond_16

    .line 703
    .line 704
    invoke-virtual {v8}, LC3/K;->G()J

    .line 705
    .line 706
    .line 707
    move-result-wide v4

    .line 708
    iput-wide v4, v13, Lt4/n;->b:J

    .line 709
    .line 710
    iput-wide v4, v13, Lt4/n;->c:J

    .line 711
    .line 712
    :cond_16
    iget-object v4, v10, Lt4/d$b;->e:Lt4/c;

    .line 713
    .line 714
    and-int/lit8 v5, v9, 0x2

    .line 715
    .line 716
    if-eqz v5, :cond_17

    .line 717
    .line 718
    invoke-virtual {v8}, LC3/K;->m()I

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    const/16 v22, 0x1

    .line 723
    .line 724
    add-int/lit8 v5, v5, -0x1

    .line 725
    .line 726
    :goto_12
    const/16 v23, 0x8

    .line 727
    .line 728
    goto :goto_13

    .line 729
    :cond_17
    iget v5, v4, Lt4/c;->a:I

    .line 730
    .line 731
    goto :goto_12

    .line 732
    :goto_13
    and-int/lit8 v12, v9, 0x8

    .line 733
    .line 734
    if-eqz v12, :cond_18

    .line 735
    .line 736
    invoke-virtual {v8}, LC3/K;->m()I

    .line 737
    .line 738
    .line 739
    move-result v12

    .line 740
    goto :goto_14

    .line 741
    :cond_18
    iget v12, v4, Lt4/c;->b:I

    .line 742
    .line 743
    :goto_14
    and-int/lit8 v15, v9, 0x10

    .line 744
    .line 745
    if-eqz v15, :cond_19

    .line 746
    .line 747
    invoke-virtual {v8}, LC3/K;->m()I

    .line 748
    .line 749
    .line 750
    move-result v15

    .line 751
    goto :goto_15

    .line 752
    :cond_19
    iget v15, v4, Lt4/c;->c:I

    .line 753
    .line 754
    :goto_15
    and-int/lit8 v9, v9, 0x20

    .line 755
    .line 756
    if-eqz v9, :cond_1a

    .line 757
    .line 758
    invoke-virtual {v8}, LC3/K;->m()I

    .line 759
    .line 760
    .line 761
    move-result v4

    .line 762
    goto :goto_16

    .line 763
    :cond_1a
    iget v4, v4, Lt4/c;->d:I

    .line 764
    .line 765
    :goto_16
    new-instance v8, Lt4/c;

    .line 766
    .line 767
    invoke-direct {v8, v5, v12, v15, v4}, Lt4/c;-><init>(IIII)V

    .line 768
    .line 769
    .line 770
    iput-object v8, v13, Lt4/n;->a:Lt4/c;

    .line 771
    .line 772
    :goto_17
    if-nez v10, :cond_1b

    .line 773
    .line 774
    move-object/from16 v27, v1

    .line 775
    .line 776
    move/from16 v26, v3

    .line 777
    .line 778
    move/from16 v33, v6

    .line 779
    .line 780
    move-object/from16 v43, v11

    .line 781
    .line 782
    move/from16 v49, v14

    .line 783
    .line 784
    move/from16 v10, v19

    .line 785
    .line 786
    move/from16 v15, v20

    .line 787
    .line 788
    const/16 v14, 0xc

    .line 789
    .line 790
    :goto_18
    const/16 v8, 0x8

    .line 791
    .line 792
    const/4 v13, 0x0

    .line 793
    const/16 v22, 0x1

    .line 794
    .line 795
    goto/16 :goto_43

    .line 796
    .line 797
    :cond_1b
    iget-object v4, v10, Lt4/d$b;->b:Lt4/n;

    .line 798
    .line 799
    iget-wide v8, v4, Lt4/n;->p:J

    .line 800
    .line 801
    iget-boolean v5, v4, Lt4/n;->q:Z

    .line 802
    .line 803
    invoke-virtual {v10}, Lt4/d$b;->e()V

    .line 804
    .line 805
    .line 806
    const/4 v13, 0x1

    .line 807
    iput-boolean v13, v10, Lt4/d$b;->m:Z

    .line 808
    .line 809
    const v12, 0x74666474

    .line 810
    .line 811
    .line 812
    invoke-virtual {v7, v12}, LD3/d$a;->c(I)LD3/d$b;

    .line 813
    .line 814
    .line 815
    move-result-object v12

    .line 816
    if-eqz v12, :cond_1d

    .line 817
    .line 818
    and-int/lit8 v15, v14, 0x2

    .line 819
    .line 820
    if-nez v15, :cond_1d

    .line 821
    .line 822
    iget-object v5, v12, LD3/d$b;->b:LC3/K;

    .line 823
    .line 824
    const/16 v9, 0x8

    .line 825
    .line 826
    invoke-virtual {v5, v9}, LC3/K;->N(I)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v5}, LC3/K;->m()I

    .line 830
    .line 831
    .line 832
    move-result v8

    .line 833
    invoke-static {v8}, Lt4/b;->e(I)I

    .line 834
    .line 835
    .line 836
    move-result v8

    .line 837
    if-ne v8, v13, :cond_1c

    .line 838
    .line 839
    invoke-virtual {v5}, LC3/K;->G()J

    .line 840
    .line 841
    .line 842
    move-result-wide v8

    .line 843
    goto :goto_19

    .line 844
    :cond_1c
    invoke-virtual {v5}, LC3/K;->C()J

    .line 845
    .line 846
    .line 847
    move-result-wide v8

    .line 848
    :goto_19
    iput-wide v8, v4, Lt4/n;->p:J

    .line 849
    .line 850
    iput-boolean v13, v4, Lt4/n;->q:Z

    .line 851
    .line 852
    goto :goto_1a

    .line 853
    :cond_1d
    iput-wide v8, v4, Lt4/n;->p:J

    .line 854
    .line 855
    iput-boolean v5, v4, Lt4/n;->q:Z

    .line 856
    .line 857
    :goto_1a
    iget-object v5, v7, LD3/d$a;->c:Ljava/util/ArrayList;

    .line 858
    .line 859
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 860
    .line 861
    .line 862
    move-result v8

    .line 863
    const/4 v9, 0x0

    .line 864
    const/4 v12, 0x0

    .line 865
    const/4 v13, 0x0

    .line 866
    :goto_1b
    const v15, 0x7472756e

    .line 867
    .line 868
    .line 869
    if-ge v9, v8, :cond_1f

    .line 870
    .line 871
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 872
    .line 873
    .line 874
    move-result-object v26

    .line 875
    move-object/from16 v27, v1

    .line 876
    .line 877
    move-object/from16 v1, v26

    .line 878
    .line 879
    check-cast v1, LD3/d$b;

    .line 880
    .line 881
    move/from16 v26, v3

    .line 882
    .line 883
    iget v3, v1, LD3/d;->a:I

    .line 884
    .line 885
    if-ne v3, v15, :cond_1e

    .line 886
    .line 887
    iget-object v1, v1, LD3/d$b;->b:LC3/K;

    .line 888
    .line 889
    const/16 v3, 0xc

    .line 890
    .line 891
    invoke-virtual {v1, v3}, LC3/K;->N(I)V

    .line 892
    .line 893
    .line 894
    invoke-virtual {v1}, LC3/K;->E()I

    .line 895
    .line 896
    .line 897
    move-result v1

    .line 898
    if-lez v1, :cond_1e

    .line 899
    .line 900
    add-int/2addr v13, v1

    .line 901
    const/16 v22, 0x1

    .line 902
    .line 903
    add-int/lit8 v12, v12, 0x1

    .line 904
    .line 905
    goto :goto_1c

    .line 906
    :cond_1e
    const/16 v22, 0x1

    .line 907
    .line 908
    :goto_1c
    add-int/lit8 v9, v9, 0x1

    .line 909
    .line 910
    move/from16 v3, v26

    .line 911
    .line 912
    move-object/from16 v1, v27

    .line 913
    .line 914
    goto :goto_1b

    .line 915
    :cond_1f
    move-object/from16 v27, v1

    .line 916
    .line 917
    move/from16 v26, v3

    .line 918
    .line 919
    const/4 v1, 0x0

    .line 920
    iput v1, v10, Lt4/d$b;->h:I

    .line 921
    .line 922
    iput v1, v10, Lt4/d$b;->g:I

    .line 923
    .line 924
    iput v1, v10, Lt4/d$b;->f:I

    .line 925
    .line 926
    iput v12, v4, Lt4/n;->d:I

    .line 927
    .line 928
    iput v13, v4, Lt4/n;->e:I

    .line 929
    .line 930
    iget-object v1, v4, Lt4/n;->g:[I

    .line 931
    .line 932
    array-length v1, v1

    .line 933
    if-ge v1, v12, :cond_20

    .line 934
    .line 935
    new-array v1, v12, [J

    .line 936
    .line 937
    iput-object v1, v4, Lt4/n;->f:[J

    .line 938
    .line 939
    new-array v1, v12, [I

    .line 940
    .line 941
    iput-object v1, v4, Lt4/n;->g:[I

    .line 942
    .line 943
    :cond_20
    iget-object v1, v4, Lt4/n;->h:[I

    .line 944
    .line 945
    array-length v1, v1

    .line 946
    if-ge v1, v13, :cond_21

    .line 947
    .line 948
    mul-int/lit8 v13, v13, 0x7d

    .line 949
    .line 950
    div-int/lit8 v13, v13, 0x64

    .line 951
    .line 952
    new-array v1, v13, [I

    .line 953
    .line 954
    iput-object v1, v4, Lt4/n;->h:[I

    .line 955
    .line 956
    new-array v1, v13, [J

    .line 957
    .line 958
    iput-object v1, v4, Lt4/n;->i:[J

    .line 959
    .line 960
    new-array v1, v13, [Z

    .line 961
    .line 962
    iput-object v1, v4, Lt4/n;->j:[Z

    .line 963
    .line 964
    new-array v1, v13, [Z

    .line 965
    .line 966
    iput-object v1, v4, Lt4/n;->l:[Z

    .line 967
    .line 968
    :cond_21
    const/4 v1, 0x0

    .line 969
    const/4 v3, 0x0

    .line 970
    const/4 v9, 0x0

    .line 971
    :goto_1d
    if-ge v1, v8, :cond_3a

    .line 972
    .line 973
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v28

    .line 977
    const-wide/16 v29, 0x0

    .line 978
    .line 979
    move-object/from16 v12, v28

    .line 980
    .line 981
    check-cast v12, LD3/d$b;

    .line 982
    .line 983
    iget v13, v12, LD3/d;->a:I

    .line 984
    .line 985
    if-ne v13, v15, :cond_39

    .line 986
    .line 987
    const/16 v22, 0x1

    .line 988
    .line 989
    add-int/lit8 v13, v3, 0x1

    .line 990
    .line 991
    iget-object v12, v12, LD3/d$b;->b:LC3/K;

    .line 992
    .line 993
    const/16 v15, 0x8

    .line 994
    .line 995
    invoke-virtual {v12, v15}, LC3/K;->N(I)V

    .line 996
    .line 997
    .line 998
    invoke-virtual {v12}, LC3/K;->m()I

    .line 999
    .line 1000
    .line 1001
    move-result v15

    .line 1002
    sget-object v31, Lt4/b;->a:[B

    .line 1003
    .line 1004
    move/from16 v31, v1

    .line 1005
    .line 1006
    iget-object v1, v10, Lt4/d$b;->d:Lt4/o;

    .line 1007
    .line 1008
    move/from16 v32, v3

    .line 1009
    .line 1010
    iget-object v3, v4, Lt4/n;->a:Lt4/c;

    .line 1011
    .line 1012
    sget v33, LC3/d0;->a:I

    .line 1013
    .line 1014
    move/from16 v33, v6

    .line 1015
    .line 1016
    iget-object v6, v4, Lt4/n;->g:[I

    .line 1017
    .line 1018
    invoke-virtual {v12}, LC3/K;->E()I

    .line 1019
    .line 1020
    .line 1021
    move-result v34

    .line 1022
    aput v34, v6, v32

    .line 1023
    .line 1024
    iget-object v6, v4, Lt4/n;->f:[J

    .line 1025
    .line 1026
    move/from16 v34, v8

    .line 1027
    .line 1028
    move/from16 v35, v9

    .line 1029
    .line 1030
    iget-wide v8, v4, Lt4/n;->b:J

    .line 1031
    .line 1032
    aput-wide v8, v6, v32

    .line 1033
    .line 1034
    const/16 v22, 0x1

    .line 1035
    .line 1036
    and-int/lit8 v36, v15, 0x1

    .line 1037
    .line 1038
    if-eqz v36, :cond_22

    .line 1039
    .line 1040
    move-object/from16 v36, v6

    .line 1041
    .line 1042
    invoke-virtual {v12}, LC3/K;->m()I

    .line 1043
    .line 1044
    .line 1045
    move-result v6

    .line 1046
    move-wide/from16 v37, v8

    .line 1047
    .line 1048
    int-to-long v8, v6

    .line 1049
    add-long v8, v37, v8

    .line 1050
    .line 1051
    aput-wide v8, v36, v32

    .line 1052
    .line 1053
    :cond_22
    and-int/lit8 v6, v15, 0x4

    .line 1054
    .line 1055
    if-eqz v6, :cond_23

    .line 1056
    .line 1057
    const/4 v6, 0x1

    .line 1058
    goto :goto_1e

    .line 1059
    :cond_23
    const/4 v6, 0x0

    .line 1060
    :goto_1e
    iget v8, v3, Lt4/c;->d:I

    .line 1061
    .line 1062
    if-eqz v6, :cond_24

    .line 1063
    .line 1064
    invoke-virtual {v12}, LC3/K;->m()I

    .line 1065
    .line 1066
    .line 1067
    move-result v8

    .line 1068
    :cond_24
    and-int/lit16 v9, v15, 0x100

    .line 1069
    .line 1070
    if-eqz v9, :cond_25

    .line 1071
    .line 1072
    const/4 v9, 0x1

    .line 1073
    goto :goto_1f

    .line 1074
    :cond_25
    const/4 v9, 0x0

    .line 1075
    :goto_1f
    move/from16 v36, v6

    .line 1076
    .line 1077
    and-int/lit16 v6, v15, 0x200

    .line 1078
    .line 1079
    if-eqz v6, :cond_26

    .line 1080
    .line 1081
    const/4 v6, 0x1

    .line 1082
    goto :goto_20

    .line 1083
    :cond_26
    const/4 v6, 0x0

    .line 1084
    :goto_20
    move/from16 v37, v6

    .line 1085
    .line 1086
    and-int/lit16 v6, v15, 0x400

    .line 1087
    .line 1088
    if-eqz v6, :cond_27

    .line 1089
    .line 1090
    const/4 v6, 0x1

    .line 1091
    goto :goto_21

    .line 1092
    :cond_27
    const/4 v6, 0x0

    .line 1093
    :goto_21
    and-int/lit16 v15, v15, 0x800

    .line 1094
    .line 1095
    if-eqz v15, :cond_28

    .line 1096
    .line 1097
    const/4 v15, 0x1

    .line 1098
    goto :goto_22

    .line 1099
    :cond_28
    const/4 v15, 0x0

    .line 1100
    :goto_22
    iget-object v1, v1, Lt4/o;->a:Lt4/l;

    .line 1101
    .line 1102
    move/from16 v38, v6

    .line 1103
    .line 1104
    iget-object v6, v1, Lt4/l;->i:[J

    .line 1105
    .line 1106
    move/from16 v39, v8

    .line 1107
    .line 1108
    if-eqz v6, :cond_29

    .line 1109
    .line 1110
    array-length v8, v6

    .line 1111
    move-object/from16 v40, v6

    .line 1112
    .line 1113
    const/4 v6, 0x1

    .line 1114
    if-ne v8, v6, :cond_29

    .line 1115
    .line 1116
    iget-object v6, v1, Lt4/l;->j:[J

    .line 1117
    .line 1118
    if-nez v6, :cond_2a

    .line 1119
    .line 1120
    :cond_29
    move/from16 v40, v9

    .line 1121
    .line 1122
    goto :goto_24

    .line 1123
    :cond_2a
    const/16 v21, 0x0

    .line 1124
    .line 1125
    aget-wide v41, v40, v21

    .line 1126
    .line 1127
    cmp-long v8, v41, v29

    .line 1128
    .line 1129
    if-nez v8, :cond_2b

    .line 1130
    .line 1131
    move/from16 v40, v9

    .line 1132
    .line 1133
    goto :goto_23

    .line 1134
    :cond_2b
    sget-object v47, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1135
    .line 1136
    const-wide/32 v43, 0xf4240

    .line 1137
    .line 1138
    .line 1139
    move/from16 v40, v9

    .line 1140
    .line 1141
    iget-wide v8, v1, Lt4/l;->d:J

    .line 1142
    .line 1143
    move-wide/from16 v45, v8

    .line 1144
    .line 1145
    invoke-static/range {v41 .. v47}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1146
    .line 1147
    .line 1148
    move-result-wide v8

    .line 1149
    aget-wide v43, v6, v21

    .line 1150
    .line 1151
    const-wide/32 v45, 0xf4240

    .line 1152
    .line 1153
    .line 1154
    move-wide/from16 v41, v8

    .line 1155
    .line 1156
    iget-wide v8, v1, Lt4/l;->c:J

    .line 1157
    .line 1158
    move-object/from16 v49, v47

    .line 1159
    .line 1160
    move-wide/from16 v47, v8

    .line 1161
    .line 1162
    invoke-static/range {v43 .. v49}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1163
    .line 1164
    .line 1165
    move-result-wide v8

    .line 1166
    add-long v8, v41, v8

    .line 1167
    .line 1168
    move-wide/from16 v41, v8

    .line 1169
    .line 1170
    iget-wide v8, v1, Lt4/l;->e:J

    .line 1171
    .line 1172
    cmp-long v8, v41, v8

    .line 1173
    .line 1174
    if-ltz v8, :cond_2c

    .line 1175
    .line 1176
    :goto_23
    aget-wide v8, v6, v21

    .line 1177
    .line 1178
    move-wide/from16 v29, v8

    .line 1179
    .line 1180
    :cond_2c
    :goto_24
    iget-object v6, v4, Lt4/n;->h:[I

    .line 1181
    .line 1182
    iget-object v8, v4, Lt4/n;->i:[J

    .line 1183
    .line 1184
    iget-object v9, v4, Lt4/n;->j:[Z

    .line 1185
    .line 1186
    move-object/from16 v41, v6

    .line 1187
    .line 1188
    iget v6, v1, Lt4/l;->b:I

    .line 1189
    .line 1190
    move-object/from16 v42, v8

    .line 1191
    .line 1192
    move/from16 v8, v18

    .line 1193
    .line 1194
    if-ne v6, v8, :cond_2d

    .line 1195
    .line 1196
    const/16 v22, 0x1

    .line 1197
    .line 1198
    and-int/lit8 v6, v14, 0x1

    .line 1199
    .line 1200
    if-eqz v6, :cond_2d

    .line 1201
    .line 1202
    const/4 v6, 0x1

    .line 1203
    goto :goto_25

    .line 1204
    :cond_2d
    const/4 v6, 0x0

    .line 1205
    :goto_25
    iget-object v8, v4, Lt4/n;->g:[I

    .line 1206
    .line 1207
    aget v8, v8, v32

    .line 1208
    .line 1209
    add-int v8, v35, v8

    .line 1210
    .line 1211
    move-object/from16 v43, v11

    .line 1212
    .line 1213
    move-object/from16 v44, v12

    .line 1214
    .line 1215
    iget-wide v11, v4, Lt4/n;->p:J

    .line 1216
    .line 1217
    move/from16 v45, v13

    .line 1218
    .line 1219
    move-wide v12, v11

    .line 1220
    move/from16 v11, v35

    .line 1221
    .line 1222
    :goto_26
    if-ge v11, v8, :cond_38

    .line 1223
    .line 1224
    if-eqz v40, :cond_2e

    .line 1225
    .line 1226
    invoke-virtual/range {v44 .. v44}, LC3/K;->m()I

    .line 1227
    .line 1228
    .line 1229
    move-result v32

    .line 1230
    move/from16 v46, v6

    .line 1231
    .line 1232
    move/from16 v6, v32

    .line 1233
    .line 1234
    :goto_27
    move/from16 v32, v8

    .line 1235
    .line 1236
    goto :goto_28

    .line 1237
    :cond_2e
    move/from16 v46, v6

    .line 1238
    .line 1239
    iget v6, v3, Lt4/c;->b:I

    .line 1240
    .line 1241
    goto :goto_27

    .line 1242
    :goto_28
    const-string v8, "Unexpected negative value: "

    .line 1243
    .line 1244
    if-ltz v6, :cond_37

    .line 1245
    .line 1246
    if-eqz v37, :cond_2f

    .line 1247
    .line 1248
    invoke-virtual/range {v44 .. v44}, LC3/K;->m()I

    .line 1249
    .line 1250
    .line 1251
    move-result v35

    .line 1252
    move-object/from16 v47, v9

    .line 1253
    .line 1254
    move/from16 v9, v35

    .line 1255
    .line 1256
    goto :goto_29

    .line 1257
    :cond_2f
    move-object/from16 v47, v9

    .line 1258
    .line 1259
    iget v9, v3, Lt4/c;->c:I

    .line 1260
    .line 1261
    :goto_29
    if-ltz v9, :cond_36

    .line 1262
    .line 1263
    if-eqz v38, :cond_30

    .line 1264
    .line 1265
    invoke-virtual/range {v44 .. v44}, LC3/K;->m()I

    .line 1266
    .line 1267
    .line 1268
    move-result v8

    .line 1269
    goto :goto_2a

    .line 1270
    :cond_30
    if-nez v11, :cond_31

    .line 1271
    .line 1272
    if-eqz v36, :cond_31

    .line 1273
    .line 1274
    move/from16 v8, v39

    .line 1275
    .line 1276
    goto :goto_2a

    .line 1277
    :cond_31
    iget v8, v3, Lt4/c;->d:I

    .line 1278
    .line 1279
    :goto_2a
    if-eqz v15, :cond_32

    .line 1280
    .line 1281
    invoke-virtual/range {v44 .. v44}, LC3/K;->m()I

    .line 1282
    .line 1283
    .line 1284
    move-result v35

    .line 1285
    move-object/from16 v48, v3

    .line 1286
    .line 1287
    move/from16 v3, v35

    .line 1288
    .line 1289
    :goto_2b
    move/from16 v49, v14

    .line 1290
    .line 1291
    move/from16 v50, v15

    .line 1292
    .line 1293
    goto :goto_2c

    .line 1294
    :cond_32
    move-object/from16 v48, v3

    .line 1295
    .line 1296
    const/4 v3, 0x0

    .line 1297
    goto :goto_2b

    .line 1298
    :goto_2c
    int-to-long v14, v3

    .line 1299
    add-long/2addr v14, v12

    .line 1300
    sub-long v51, v14, v29

    .line 1301
    .line 1302
    sget-object v57, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1303
    .line 1304
    const-wide/32 v53, 0xf4240

    .line 1305
    .line 1306
    .line 1307
    iget-wide v14, v1, Lt4/l;->c:J

    .line 1308
    .line 1309
    move-wide/from16 v55, v14

    .line 1310
    .line 1311
    invoke-static/range {v51 .. v57}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 1312
    .line 1313
    .line 1314
    move-result-wide v14

    .line 1315
    aput-wide v14, v42, v11

    .line 1316
    .line 1317
    iget-boolean v3, v4, Lt4/n;->q:Z

    .line 1318
    .line 1319
    if-nez v3, :cond_33

    .line 1320
    .line 1321
    iget-object v3, v10, Lt4/d$b;->d:Lt4/o;

    .line 1322
    .line 1323
    move-wide/from16 v51, v14

    .line 1324
    .line 1325
    iget-wide v14, v3, Lt4/o;->i:J

    .line 1326
    .line 1327
    add-long v14, v51, v14

    .line 1328
    .line 1329
    aput-wide v14, v42, v11

    .line 1330
    .line 1331
    :cond_33
    aput v9, v41, v11

    .line 1332
    .line 1333
    shr-int/lit8 v3, v8, 0x10

    .line 1334
    .line 1335
    const/16 v22, 0x1

    .line 1336
    .line 1337
    and-int/lit8 v3, v3, 0x1

    .line 1338
    .line 1339
    if-nez v3, :cond_35

    .line 1340
    .line 1341
    if-eqz v46, :cond_34

    .line 1342
    .line 1343
    if-nez v11, :cond_35

    .line 1344
    .line 1345
    :cond_34
    const/4 v3, 0x1

    .line 1346
    goto :goto_2d

    .line 1347
    :cond_35
    const/4 v3, 0x0

    .line 1348
    :goto_2d
    aput-boolean v3, v47, v11

    .line 1349
    .line 1350
    int-to-long v8, v6

    .line 1351
    add-long/2addr v12, v8

    .line 1352
    const/16 v22, 0x1

    .line 1353
    .line 1354
    add-int/lit8 v11, v11, 0x1

    .line 1355
    .line 1356
    move/from16 v8, v32

    .line 1357
    .line 1358
    move/from16 v6, v46

    .line 1359
    .line 1360
    move-object/from16 v9, v47

    .line 1361
    .line 1362
    move-object/from16 v3, v48

    .line 1363
    .line 1364
    move/from16 v14, v49

    .line 1365
    .line 1366
    move/from16 v15, v50

    .line 1367
    .line 1368
    goto/16 :goto_26

    .line 1369
    .line 1370
    :cond_36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1371
    .line 1372
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1373
    .line 1374
    .line 1375
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1376
    .line 1377
    .line 1378
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v0

    .line 1382
    const/4 v1, 0x0

    .line 1383
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v0

    .line 1387
    throw v0

    .line 1388
    :cond_37
    const/4 v1, 0x0

    .line 1389
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1390
    .line 1391
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1392
    .line 1393
    .line 1394
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1395
    .line 1396
    .line 1397
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1398
    .line 1399
    .line 1400
    move-result-object v0

    .line 1401
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v0

    .line 1405
    throw v0

    .line 1406
    :cond_38
    move/from16 v32, v8

    .line 1407
    .line 1408
    move/from16 v49, v14

    .line 1409
    .line 1410
    iput-wide v12, v4, Lt4/n;->p:J

    .line 1411
    .line 1412
    move/from16 v9, v32

    .line 1413
    .line 1414
    move/from16 v3, v45

    .line 1415
    .line 1416
    :goto_2e
    const/16 v22, 0x1

    .line 1417
    .line 1418
    goto :goto_2f

    .line 1419
    :cond_39
    move/from16 v31, v1

    .line 1420
    .line 1421
    move/from16 v32, v3

    .line 1422
    .line 1423
    move/from16 v33, v6

    .line 1424
    .line 1425
    move/from16 v34, v8

    .line 1426
    .line 1427
    move/from16 v35, v9

    .line 1428
    .line 1429
    move-object/from16 v43, v11

    .line 1430
    .line 1431
    move/from16 v49, v14

    .line 1432
    .line 1433
    goto :goto_2e

    .line 1434
    :goto_2f
    add-int/lit8 v1, v31, 0x1

    .line 1435
    .line 1436
    move/from16 v6, v33

    .line 1437
    .line 1438
    move/from16 v8, v34

    .line 1439
    .line 1440
    move-object/from16 v11, v43

    .line 1441
    .line 1442
    move/from16 v14, v49

    .line 1443
    .line 1444
    const v15, 0x7472756e

    .line 1445
    .line 1446
    .line 1447
    const/16 v18, 0x2

    .line 1448
    .line 1449
    goto/16 :goto_1d

    .line 1450
    .line 1451
    :cond_3a
    move/from16 v33, v6

    .line 1452
    .line 1453
    move-object/from16 v43, v11

    .line 1454
    .line 1455
    move/from16 v49, v14

    .line 1456
    .line 1457
    const-wide/16 v29, 0x0

    .line 1458
    .line 1459
    iget-object v1, v10, Lt4/d$b;->d:Lt4/o;

    .line 1460
    .line 1461
    iget-object v3, v4, Lt4/n;->a:Lt4/c;

    .line 1462
    .line 1463
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1464
    .line 1465
    .line 1466
    iget-object v1, v1, Lt4/o;->a:Lt4/l;

    .line 1467
    .line 1468
    iget-object v1, v1, Lt4/l;->l:[Lt4/m;

    .line 1469
    .line 1470
    iget v3, v3, Lt4/c;->a:I

    .line 1471
    .line 1472
    aget-object v1, v1, v3

    .line 1473
    .line 1474
    const v3, 0x7361697a

    .line 1475
    .line 1476
    .line 1477
    invoke-virtual {v7, v3}, LD3/d$a;->c(I)LD3/d$b;

    .line 1478
    .line 1479
    .line 1480
    move-result-object v3

    .line 1481
    if-eqz v3, :cond_41

    .line 1482
    .line 1483
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1484
    .line 1485
    .line 1486
    iget-object v3, v3, LD3/d$b;->b:LC3/K;

    .line 1487
    .line 1488
    const/16 v9, 0x8

    .line 1489
    .line 1490
    invoke-virtual {v3, v9}, LC3/K;->N(I)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v3}, LC3/K;->m()I

    .line 1494
    .line 1495
    .line 1496
    move-result v6

    .line 1497
    sget-object v8, Lt4/b;->a:[B

    .line 1498
    .line 1499
    const/4 v13, 0x1

    .line 1500
    and-int/2addr v6, v13

    .line 1501
    if-ne v6, v13, :cond_3b

    .line 1502
    .line 1503
    invoke-virtual {v3, v9}, LC3/K;->O(I)V

    .line 1504
    .line 1505
    .line 1506
    :cond_3b
    invoke-virtual {v3}, LC3/K;->A()I

    .line 1507
    .line 1508
    .line 1509
    move-result v6

    .line 1510
    invoke-virtual {v3}, LC3/K;->E()I

    .line 1511
    .line 1512
    .line 1513
    move-result v8

    .line 1514
    iget v9, v4, Lt4/n;->e:I

    .line 1515
    .line 1516
    if-gt v8, v9, :cond_40

    .line 1517
    .line 1518
    iget v9, v1, Lt4/m;->d:I

    .line 1519
    .line 1520
    if-nez v6, :cond_3e

    .line 1521
    .line 1522
    iget-object v6, v4, Lt4/n;->l:[Z

    .line 1523
    .line 1524
    const/4 v10, 0x0

    .line 1525
    const/4 v11, 0x0

    .line 1526
    :goto_30
    if-ge v10, v8, :cond_3d

    .line 1527
    .line 1528
    invoke-virtual {v3}, LC3/K;->A()I

    .line 1529
    .line 1530
    .line 1531
    move-result v12

    .line 1532
    add-int/2addr v11, v12

    .line 1533
    if-le v12, v9, :cond_3c

    .line 1534
    .line 1535
    const/4 v12, 0x1

    .line 1536
    goto :goto_31

    .line 1537
    :cond_3c
    const/4 v12, 0x0

    .line 1538
    :goto_31
    aput-boolean v12, v6, v10

    .line 1539
    .line 1540
    const/16 v22, 0x1

    .line 1541
    .line 1542
    add-int/lit8 v10, v10, 0x1

    .line 1543
    .line 1544
    goto :goto_30

    .line 1545
    :cond_3d
    const/4 v9, 0x0

    .line 1546
    goto :goto_33

    .line 1547
    :cond_3e
    if-le v6, v9, :cond_3f

    .line 1548
    .line 1549
    const/4 v3, 0x1

    .line 1550
    goto :goto_32

    .line 1551
    :cond_3f
    const/4 v3, 0x0

    .line 1552
    :goto_32
    mul-int v11, v6, v8

    .line 1553
    .line 1554
    iget-object v6, v4, Lt4/n;->l:[Z

    .line 1555
    .line 1556
    const/4 v9, 0x0

    .line 1557
    invoke-static {v6, v9, v8, v3}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 1558
    .line 1559
    .line 1560
    :goto_33
    iget-object v3, v4, Lt4/n;->l:[Z

    .line 1561
    .line 1562
    iget v6, v4, Lt4/n;->e:I

    .line 1563
    .line 1564
    invoke-static {v3, v8, v6, v9}, Ljava/util/Arrays;->fill([ZIIZ)V

    .line 1565
    .line 1566
    .line 1567
    if-lez v11, :cond_41

    .line 1568
    .line 1569
    iget-object v3, v4, Lt4/n;->n:LC3/K;

    .line 1570
    .line 1571
    invoke-virtual {v3, v11}, LC3/K;->K(I)V

    .line 1572
    .line 1573
    .line 1574
    const/4 v13, 0x1

    .line 1575
    iput-boolean v13, v4, Lt4/n;->k:Z

    .line 1576
    .line 1577
    iput-boolean v13, v4, Lt4/n;->o:Z

    .line 1578
    .line 1579
    goto :goto_34

    .line 1580
    :cond_40
    const-string v0, "Saiz sample count "

    .line 1581
    .line 1582
    const-string v1, " is greater than fragment sample count"

    .line 1583
    .line 1584
    invoke-static {v8, v0, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v0

    .line 1588
    iget v1, v4, Lt4/n;->e:I

    .line 1589
    .line 1590
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1591
    .line 1592
    .line 1593
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v0

    .line 1597
    const/4 v1, 0x0

    .line 1598
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v0

    .line 1602
    throw v0

    .line 1603
    :cond_41
    :goto_34
    const v3, 0x7361696f

    .line 1604
    .line 1605
    .line 1606
    invoke-virtual {v7, v3}, LD3/d$a;->c(I)LD3/d$b;

    .line 1607
    .line 1608
    .line 1609
    move-result-object v3

    .line 1610
    if-eqz v3, :cond_44

    .line 1611
    .line 1612
    iget-object v3, v3, LD3/d$b;->b:LC3/K;

    .line 1613
    .line 1614
    const/16 v9, 0x8

    .line 1615
    .line 1616
    invoke-virtual {v3, v9}, LC3/K;->N(I)V

    .line 1617
    .line 1618
    .line 1619
    invoke-virtual {v3}, LC3/K;->m()I

    .line 1620
    .line 1621
    .line 1622
    move-result v6

    .line 1623
    sget-object v8, Lt4/b;->a:[B

    .line 1624
    .line 1625
    const/4 v13, 0x1

    .line 1626
    and-int/lit8 v8, v6, 0x1

    .line 1627
    .line 1628
    if-ne v8, v13, :cond_42

    .line 1629
    .line 1630
    invoke-virtual {v3, v9}, LC3/K;->O(I)V

    .line 1631
    .line 1632
    .line 1633
    :cond_42
    invoke-virtual {v3}, LC3/K;->E()I

    .line 1634
    .line 1635
    .line 1636
    move-result v8

    .line 1637
    if-ne v8, v13, :cond_45

    .line 1638
    .line 1639
    invoke-static {v6}, Lt4/b;->e(I)I

    .line 1640
    .line 1641
    .line 1642
    move-result v6

    .line 1643
    iget-wide v8, v4, Lt4/n;->c:J

    .line 1644
    .line 1645
    if-nez v6, :cond_43

    .line 1646
    .line 1647
    invoke-virtual {v3}, LC3/K;->C()J

    .line 1648
    .line 1649
    .line 1650
    move-result-wide v10

    .line 1651
    goto :goto_35

    .line 1652
    :cond_43
    invoke-virtual {v3}, LC3/K;->G()J

    .line 1653
    .line 1654
    .line 1655
    move-result-wide v10

    .line 1656
    :goto_35
    add-long/2addr v8, v10

    .line 1657
    iput-wide v8, v4, Lt4/n;->c:J

    .line 1658
    .line 1659
    :cond_44
    const/4 v3, 0x0

    .line 1660
    goto :goto_36

    .line 1661
    :cond_45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1662
    .line 1663
    const-string v1, "Unexpected saio entry count: "

    .line 1664
    .line 1665
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1666
    .line 1667
    .line 1668
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1669
    .line 1670
    .line 1671
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v0

    .line 1675
    const/4 v3, 0x0

    .line 1676
    invoke-static {v3, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 1677
    .line 1678
    .line 1679
    move-result-object v0

    .line 1680
    throw v0

    .line 1681
    :goto_36
    const v6, 0x73656e63

    .line 1682
    .line 1683
    .line 1684
    invoke-virtual {v7, v6}, LD3/d$a;->c(I)LD3/d$b;

    .line 1685
    .line 1686
    .line 1687
    move-result-object v6

    .line 1688
    if-eqz v6, :cond_46

    .line 1689
    .line 1690
    iget-object v6, v6, LD3/d$b;->b:LC3/K;

    .line 1691
    .line 1692
    const/4 v7, 0x0

    .line 1693
    invoke-static {v6, v7, v4}, Lt4/d;->h(LC3/K;ILt4/n;)V

    .line 1694
    .line 1695
    .line 1696
    :cond_46
    if-eqz v1, :cond_47

    .line 1697
    .line 1698
    iget-object v1, v1, Lt4/m;->b:Ljava/lang/String;

    .line 1699
    .line 1700
    move-object v8, v1

    .line 1701
    goto :goto_37

    .line 1702
    :cond_47
    move-object v8, v3

    .line 1703
    :goto_37
    move-object v1, v3

    .line 1704
    move-object v6, v1

    .line 1705
    const/4 v7, 0x0

    .line 1706
    :goto_38
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1707
    .line 1708
    .line 1709
    move-result v9

    .line 1710
    if-ge v7, v9, :cond_4a

    .line 1711
    .line 1712
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1713
    .line 1714
    .line 1715
    move-result-object v9

    .line 1716
    check-cast v9, LD3/d$b;

    .line 1717
    .line 1718
    iget-object v10, v9, LD3/d$b;->b:LC3/K;

    .line 1719
    .line 1720
    const v11, 0x73626770

    .line 1721
    .line 1722
    .line 1723
    const v12, 0x73656967

    .line 1724
    .line 1725
    .line 1726
    iget v9, v9, LD3/d;->a:I

    .line 1727
    .line 1728
    if-ne v9, v11, :cond_49

    .line 1729
    .line 1730
    const/16 v14, 0xc

    .line 1731
    .line 1732
    invoke-virtual {v10, v14}, LC3/K;->N(I)V

    .line 1733
    .line 1734
    .line 1735
    invoke-virtual {v10}, LC3/K;->m()I

    .line 1736
    .line 1737
    .line 1738
    move-result v9

    .line 1739
    if-ne v9, v12, :cond_48

    .line 1740
    .line 1741
    move-object v1, v10

    .line 1742
    :cond_48
    :goto_39
    const/4 v13, 0x1

    .line 1743
    goto :goto_3a

    .line 1744
    :cond_49
    const/16 v14, 0xc

    .line 1745
    .line 1746
    const v11, 0x73677064

    .line 1747
    .line 1748
    .line 1749
    if-ne v9, v11, :cond_48

    .line 1750
    .line 1751
    invoke-virtual {v10, v14}, LC3/K;->N(I)V

    .line 1752
    .line 1753
    .line 1754
    invoke-virtual {v10}, LC3/K;->m()I

    .line 1755
    .line 1756
    .line 1757
    move-result v9

    .line 1758
    if-ne v9, v12, :cond_48

    .line 1759
    .line 1760
    move-object v6, v10

    .line 1761
    goto :goto_39

    .line 1762
    :goto_3a
    add-int/2addr v7, v13

    .line 1763
    goto :goto_38

    .line 1764
    :cond_4a
    const/4 v13, 0x1

    .line 1765
    const/16 v14, 0xc

    .line 1766
    .line 1767
    if-eqz v1, :cond_4b

    .line 1768
    .line 1769
    if-nez v6, :cond_4c

    .line 1770
    .line 1771
    :cond_4b
    move/from16 v15, v20

    .line 1772
    .line 1773
    const/16 v18, 0x2

    .line 1774
    .line 1775
    goto/16 :goto_3f

    .line 1776
    .line 1777
    :cond_4c
    const/16 v9, 0x8

    .line 1778
    .line 1779
    invoke-virtual {v1, v9}, LC3/K;->N(I)V

    .line 1780
    .line 1781
    .line 1782
    invoke-virtual {v1}, LC3/K;->m()I

    .line 1783
    .line 1784
    .line 1785
    move-result v7

    .line 1786
    invoke-static {v7}, Lt4/b;->e(I)I

    .line 1787
    .line 1788
    .line 1789
    move-result v7

    .line 1790
    move/from16 v15, v20

    .line 1791
    .line 1792
    invoke-virtual {v1, v15}, LC3/K;->O(I)V

    .line 1793
    .line 1794
    .line 1795
    if-ne v7, v13, :cond_4d

    .line 1796
    .line 1797
    invoke-virtual {v1, v15}, LC3/K;->O(I)V

    .line 1798
    .line 1799
    .line 1800
    :cond_4d
    invoke-virtual {v1}, LC3/K;->m()I

    .line 1801
    .line 1802
    .line 1803
    move-result v1

    .line 1804
    if-ne v1, v13, :cond_55

    .line 1805
    .line 1806
    invoke-virtual {v6, v9}, LC3/K;->N(I)V

    .line 1807
    .line 1808
    .line 1809
    invoke-virtual {v6}, LC3/K;->m()I

    .line 1810
    .line 1811
    .line 1812
    move-result v1

    .line 1813
    invoke-static {v1}, Lt4/b;->e(I)I

    .line 1814
    .line 1815
    .line 1816
    move-result v1

    .line 1817
    invoke-virtual {v6, v15}, LC3/K;->O(I)V

    .line 1818
    .line 1819
    .line 1820
    if-ne v1, v13, :cond_4f

    .line 1821
    .line 1822
    invoke-virtual {v6}, LC3/K;->C()J

    .line 1823
    .line 1824
    .line 1825
    move-result-wide v9

    .line 1826
    cmp-long v1, v9, v29

    .line 1827
    .line 1828
    if-eqz v1, :cond_4e

    .line 1829
    .line 1830
    const/4 v7, 0x2

    .line 1831
    goto :goto_3b

    .line 1832
    :cond_4e
    const-string v0, "Variable length description in sgpd found (unsupported)"

    .line 1833
    .line 1834
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v0

    .line 1838
    throw v0

    .line 1839
    :cond_4f
    const/4 v7, 0x2

    .line 1840
    if-lt v1, v7, :cond_50

    .line 1841
    .line 1842
    invoke-virtual {v6, v15}, LC3/K;->O(I)V

    .line 1843
    .line 1844
    .line 1845
    :cond_50
    :goto_3b
    invoke-virtual {v6}, LC3/K;->C()J

    .line 1846
    .line 1847
    .line 1848
    move-result-wide v9

    .line 1849
    const-wide/16 v11, 0x1

    .line 1850
    .line 1851
    cmp-long v1, v9, v11

    .line 1852
    .line 1853
    if-nez v1, :cond_54

    .line 1854
    .line 1855
    const/4 v13, 0x1

    .line 1856
    invoke-virtual {v6, v13}, LC3/K;->O(I)V

    .line 1857
    .line 1858
    .line 1859
    invoke-virtual {v6}, LC3/K;->A()I

    .line 1860
    .line 1861
    .line 1862
    move-result v1

    .line 1863
    and-int/lit16 v9, v1, 0xf0

    .line 1864
    .line 1865
    shr-int/lit8 v11, v9, 0x4

    .line 1866
    .line 1867
    and-int/lit8 v12, v1, 0xf

    .line 1868
    .line 1869
    invoke-virtual {v6}, LC3/K;->A()I

    .line 1870
    .line 1871
    .line 1872
    move-result v1

    .line 1873
    move/from16 v18, v7

    .line 1874
    .line 1875
    if-ne v1, v13, :cond_51

    .line 1876
    .line 1877
    const/4 v7, 0x1

    .line 1878
    goto :goto_3c

    .line 1879
    :cond_51
    const/4 v7, 0x0

    .line 1880
    :goto_3c
    if-nez v7, :cond_52

    .line 1881
    .line 1882
    goto :goto_3f

    .line 1883
    :cond_52
    invoke-virtual {v6}, LC3/K;->A()I

    .line 1884
    .line 1885
    .line 1886
    move-result v9

    .line 1887
    move/from16 v1, v19

    .line 1888
    .line 1889
    new-array v10, v1, [B

    .line 1890
    .line 1891
    const/4 v13, 0x0

    .line 1892
    invoke-virtual {v6, v10, v13, v1}, LC3/K;->k([BII)V

    .line 1893
    .line 1894
    .line 1895
    if-nez v9, :cond_53

    .line 1896
    .line 1897
    invoke-virtual {v6}, LC3/K;->A()I

    .line 1898
    .line 1899
    .line 1900
    move-result v1

    .line 1901
    new-array v3, v1, [B

    .line 1902
    .line 1903
    invoke-virtual {v6, v3, v13, v1}, LC3/K;->k([BII)V

    .line 1904
    .line 1905
    .line 1906
    move-object v13, v3

    .line 1907
    :goto_3d
    const/4 v6, 0x1

    .line 1908
    goto :goto_3e

    .line 1909
    :cond_53
    const/4 v13, 0x0

    .line 1910
    goto :goto_3d

    .line 1911
    :goto_3e
    iput-boolean v6, v4, Lt4/n;->k:Z

    .line 1912
    .line 1913
    new-instance v6, Lt4/m;

    .line 1914
    .line 1915
    invoke-direct/range {v6 .. v13}, Lt4/m;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 1916
    .line 1917
    .line 1918
    iput-object v6, v4, Lt4/n;->m:Lt4/m;

    .line 1919
    .line 1920
    goto :goto_3f

    .line 1921
    :cond_54
    const-string v0, "Entry count in sgpd != 1 (unsupported)."

    .line 1922
    .line 1923
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v0

    .line 1927
    throw v0

    .line 1928
    :cond_55
    const-string v0, "Entry count in sbgp != 1 (unsupported)."

    .line 1929
    .line 1930
    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    .line 1931
    .line 1932
    .line 1933
    move-result-object v0

    .line 1934
    throw v0

    .line 1935
    :goto_3f
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 1936
    .line 1937
    .line 1938
    move-result v1

    .line 1939
    const/4 v3, 0x0

    .line 1940
    :goto_40
    if-ge v3, v1, :cond_58

    .line 1941
    .line 1942
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v6

    .line 1946
    check-cast v6, LD3/d$b;

    .line 1947
    .line 1948
    iget v7, v6, LD3/d;->a:I

    .line 1949
    .line 1950
    const v8, 0x75756964

    .line 1951
    .line 1952
    .line 1953
    if-ne v7, v8, :cond_57

    .line 1954
    .line 1955
    iget-object v6, v6, LD3/d$b;->b:LC3/K;

    .line 1956
    .line 1957
    const/16 v8, 0x8

    .line 1958
    .line 1959
    invoke-virtual {v6, v8}, LC3/K;->N(I)V

    .line 1960
    .line 1961
    .line 1962
    iget-object v7, v0, Lt4/d;->h:[B

    .line 1963
    .line 1964
    const/16 v10, 0x10

    .line 1965
    .line 1966
    const/4 v13, 0x0

    .line 1967
    invoke-virtual {v6, v7, v13, v10}, LC3/K;->k([BII)V

    .line 1968
    .line 1969
    .line 1970
    sget-object v9, Lt4/d;->O:[B

    .line 1971
    .line 1972
    invoke-static {v7, v9}, Ljava/util/Arrays;->equals([B[B)Z

    .line 1973
    .line 1974
    .line 1975
    move-result v7

    .line 1976
    if-nez v7, :cond_56

    .line 1977
    .line 1978
    goto :goto_41

    .line 1979
    :cond_56
    invoke-static {v6, v10, v4}, Lt4/d;->h(LC3/K;ILt4/n;)V

    .line 1980
    .line 1981
    .line 1982
    :goto_41
    const/16 v22, 0x1

    .line 1983
    .line 1984
    goto :goto_42

    .line 1985
    :cond_57
    const/16 v8, 0x8

    .line 1986
    .line 1987
    const/16 v10, 0x10

    .line 1988
    .line 1989
    const/4 v13, 0x0

    .line 1990
    goto :goto_41

    .line 1991
    :goto_42
    add-int/lit8 v3, v3, 0x1

    .line 1992
    .line 1993
    goto :goto_40

    .line 1994
    :cond_58
    const/16 v10, 0x10

    .line 1995
    .line 1996
    goto/16 :goto_18

    .line 1997
    .line 1998
    :cond_59
    move-object/from16 v27, v1

    .line 1999
    .line 2000
    move/from16 v26, v3

    .line 2001
    .line 2002
    move/from16 v33, v6

    .line 2003
    .line 2004
    move-object/from16 v43, v11

    .line 2005
    .line 2006
    move/from16 v49, v14

    .line 2007
    .line 2008
    move/from16 v10, v19

    .line 2009
    .line 2010
    move/from16 v15, v20

    .line 2011
    .line 2012
    const/16 v8, 0x8

    .line 2013
    .line 2014
    const/4 v13, 0x0

    .line 2015
    const/16 v14, 0xc

    .line 2016
    .line 2017
    const/16 v22, 0x1

    .line 2018
    .line 2019
    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    :goto_43
    add-int/lit8 v6, v33, 0x1

    .line 2025
    .line 2026
    move/from16 v19, v10

    .line 2027
    .line 2028
    move/from16 v20, v15

    .line 2029
    .line 2030
    move/from16 v3, v26

    .line 2031
    .line 2032
    move-object/from16 v1, v27

    .line 2033
    .line 2034
    move-object/from16 v11, v43

    .line 2035
    .line 2036
    move/from16 v14, v49

    .line 2037
    .line 2038
    goto/16 :goto_11

    .line 2039
    .line 2040
    :cond_5a
    move-object/from16 v43, v11

    .line 2041
    .line 2042
    move/from16 v10, v19

    .line 2043
    .line 2044
    move/from16 v15, v20

    .line 2045
    .line 2046
    const/16 v8, 0x8

    .line 2047
    .line 2048
    const/4 v13, 0x0

    .line 2049
    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    invoke-static/range {v43 .. v43}, Lt4/d;->g(Ljava/util/ArrayList;)Lz3/p;

    .line 2055
    .line 2056
    .line 2057
    move-result-object v1

    .line 2058
    if-eqz v1, :cond_5c

    .line 2059
    .line 2060
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 2061
    .line 2062
    .line 2063
    move-result v3

    .line 2064
    move v5, v13

    .line 2065
    :goto_44
    if-ge v5, v3, :cond_5c

    .line 2066
    .line 2067
    invoke-virtual {v2, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v4

    .line 2071
    check-cast v4, Lt4/d$b;

    .line 2072
    .line 2073
    iget-object v6, v4, Lt4/d$b;->d:Lt4/o;

    .line 2074
    .line 2075
    iget-object v7, v4, Lt4/d$b;->b:Lt4/n;

    .line 2076
    .line 2077
    iget-object v7, v7, Lt4/n;->a:Lt4/c;

    .line 2078
    .line 2079
    sget v9, LC3/d0;->a:I

    .line 2080
    .line 2081
    iget v7, v7, Lt4/c;->a:I

    .line 2082
    .line 2083
    iget-object v6, v6, Lt4/o;->a:Lt4/l;

    .line 2084
    .line 2085
    iget-object v6, v6, Lt4/l;->l:[Lt4/m;

    .line 2086
    .line 2087
    aget-object v6, v6, v7

    .line 2088
    .line 2089
    if-eqz v6, :cond_5b

    .line 2090
    .line 2091
    iget-object v6, v6, Lt4/m;->b:Ljava/lang/String;

    .line 2092
    .line 2093
    goto :goto_45

    .line 2094
    :cond_5b
    const/4 v6, 0x0

    .line 2095
    :goto_45
    invoke-virtual {v1, v6}, Lz3/p;->a(Ljava/lang/String;)Lz3/p;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v6

    .line 2099
    iget-object v7, v4, Lt4/d$b;->j:Lz3/r;

    .line 2100
    .line 2101
    invoke-virtual {v7}, Lz3/r;->a()Lz3/r$a;

    .line 2102
    .line 2103
    .line 2104
    move-result-object v7

    .line 2105
    iput-object v6, v7, Lz3/r$a;->r:Lz3/p;

    .line 2106
    .line 2107
    new-instance v6, Lz3/r;

    .line 2108
    .line 2109
    invoke-direct {v6, v7}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 2110
    .line 2111
    .line 2112
    iget-object v4, v4, Lt4/d$b;->a:LZ3/M;

    .line 2113
    .line 2114
    invoke-interface {v4, v6}, LZ3/M;->f(Lz3/r;)V

    .line 2115
    .line 2116
    .line 2117
    const/16 v22, 0x1

    .line 2118
    .line 2119
    add-int/lit8 v5, v5, 0x1

    .line 2120
    .line 2121
    goto :goto_44

    .line 2122
    :cond_5c
    iget-wide v3, v0, Lt4/d;->y:J

    .line 2123
    .line 2124
    cmp-long v1, v3, v24

    .line 2125
    .line 2126
    if-eqz v1, :cond_13

    .line 2127
    .line 2128
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 2129
    .line 2130
    .line 2131
    move-result v1

    .line 2132
    move v5, v13

    .line 2133
    :goto_46
    if-ge v5, v1, :cond_5f

    .line 2134
    .line 2135
    invoke-virtual {v2, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 2136
    .line 2137
    .line 2138
    move-result-object v3

    .line 2139
    check-cast v3, Lt4/d$b;

    .line 2140
    .line 2141
    iget-wide v6, v0, Lt4/d;->y:J

    .line 2142
    .line 2143
    iget v4, v3, Lt4/d$b;->f:I

    .line 2144
    .line 2145
    :goto_47
    iget-object v9, v3, Lt4/d$b;->b:Lt4/n;

    .line 2146
    .line 2147
    iget v11, v9, Lt4/n;->e:I

    .line 2148
    .line 2149
    if-ge v4, v11, :cond_5e

    .line 2150
    .line 2151
    iget-object v11, v9, Lt4/n;->i:[J

    .line 2152
    .line 2153
    aget-wide v11, v11, v4

    .line 2154
    .line 2155
    cmp-long v11, v11, v6

    .line 2156
    .line 2157
    if-gtz v11, :cond_5e

    .line 2158
    .line 2159
    iget-object v9, v9, Lt4/n;->j:[Z

    .line 2160
    .line 2161
    aget-boolean v9, v9, v4

    .line 2162
    .line 2163
    if-eqz v9, :cond_5d

    .line 2164
    .line 2165
    iput v4, v3, Lt4/d$b;->i:I

    .line 2166
    .line 2167
    :cond_5d
    const/16 v22, 0x1

    .line 2168
    .line 2169
    add-int/lit8 v4, v4, 0x1

    .line 2170
    .line 2171
    goto :goto_47

    .line 2172
    :cond_5e
    const/16 v22, 0x1

    .line 2173
    .line 2174
    add-int/lit8 v5, v5, 0x1

    .line 2175
    .line 2176
    goto :goto_46

    .line 2177
    :cond_5f
    move-wide/from16 v3, v24

    .line 2178
    .line 2179
    const/16 v22, 0x1

    .line 2180
    .line 2181
    iput-wide v3, v0, Lt4/d;->y:J

    .line 2182
    .line 2183
    goto/16 :goto_0

    .line 2184
    .line 2185
    :cond_60
    move/from16 v10, v19

    .line 2186
    .line 2187
    move/from16 v15, v20

    .line 2188
    .line 2189
    const/16 v8, 0x8

    .line 2190
    .line 2191
    const/4 v13, 0x0

    .line 2192
    const/16 v22, 0x1

    .line 2193
    .line 2194
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 2195
    .line 2196
    .line 2197
    move-result v1

    .line 2198
    if-nez v1, :cond_0

    .line 2199
    .line 2200
    invoke-virtual {v7}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 2201
    .line 2202
    .line 2203
    move-result-object v1

    .line 2204
    check-cast v1, LD3/d$a;

    .line 2205
    .line 2206
    iget-object v1, v1, LD3/d$a;->d:Ljava/util/ArrayList;

    .line 2207
    .line 2208
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2209
    .line 2210
    .line 2211
    goto/16 :goto_0

    .line 2212
    .line 2213
    :cond_61
    invoke-virtual {v0}, Lt4/d;->f()V

    .line 2214
    .line 2215
    .line 2216
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 3

    .line 1
    iget-object p1, p0, Lt4/d;->d:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    if-ge v1, p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lt4/d$b;

    .line 16
    .line 17
    invoke-virtual {v2}, Lt4/d$b;->e()V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lt4/d;->n:Ljava/util/ArrayDeque;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 26
    .line 27
    .line 28
    iput v0, p0, Lt4/d;->x:I

    .line 29
    .line 30
    iget-object p1, p0, Lt4/d;->o:LD3/j;

    .line 31
    .line 32
    iget-object p1, p1, LD3/j;->d:Ljava/util/PriorityQueue;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/util/PriorityQueue;->clear()V

    .line 35
    .line 36
    .line 37
    iput-wide p3, p0, Lt4/d;->y:J

    .line 38
    .line 39
    iget-object p1, p0, Lt4/d;->m:Ljava/util/ArrayDeque;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lt4/d;->f()V

    .line 45
    .line 46
    .line 47
    return-void
.end method
