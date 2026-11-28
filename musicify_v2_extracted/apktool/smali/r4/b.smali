.class public final Lr4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr4/b$a;,
        Lr4/b$c;,
        Lr4/b$b;
    }
.end annotation


# static fields
.field public static final k0:[B

.field public static final l0:[B

.field public static final m0:[B

.field public static final n0:[B

.field public static final o0:Ljava/util/UUID;

.field public static final p0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public A:I

.field public B:J

.field public final C:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "Lr4/b$b$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public D:Z

.field public E:J

.field public F:I

.field public G:J

.field public H:J

.field public I:I

.field public J:Z

.field public K:J

.field public L:J

.field public M:J

.field public N:Z

.field public O:I

.field public P:J

.field public Q:J

.field public R:I

.field public S:I

.field public T:[I

.field public U:I

.field public V:I

.field public W:I

.field public X:I

.field public Y:Z

.field public Z:J

.field public final a:Lr4/a;

.field public a0:I

.field public final b:Lr4/d;

.field public b0:I

.field public final c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lr4/b$c;",
            ">;"
        }
    .end annotation
.end field

.field public c0:I

.field public final d:Z

.field public d0:Z

.field public final e:Z

.field public e0:Z

.field public final f:Lw4/n$a;

.field public f0:Z

.field public final g:LC3/K;

.field public g0:I

.field public final h:LC3/K;

.field public h0:B

.field public final i:LC3/K;

.field public i0:Z

.field public final j:LC3/K;

.field public j0:LZ3/p;

.field public final k:LC3/K;

.field public final l:LC3/K;

.field public final m:LC3/K;

.field public final n:LC3/K;

.field public final o:LC3/K;

.field public final p:LC3/K;

.field public q:Ljava/nio/ByteBuffer;

.field public r:J

.field public s:J

.field public t:J

.field public u:J

.field public v:J

.field public w:Z

.field public x:Z

.field public y:Lr4/b$c;

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Lr4/b;->k0:[B

    .line 9
    .line 10
    sget v1, LC3/d0;->a:I

    .line 11
    .line 12
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    const-string v2, "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text"

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sput-object v1, Lr4/b;->l0:[B

    .line 21
    .line 22
    new-array v0, v0, [B

    .line 23
    .line 24
    fill-array-data v0, :array_1

    .line 25
    .line 26
    .line 27
    sput-object v0, Lr4/b;->m0:[B

    .line 28
    .line 29
    const/16 v0, 0x26

    .line 30
    .line 31
    new-array v0, v0, [B

    .line 32
    .line 33
    fill-array-data v0, :array_2

    .line 34
    .line 35
    .line 36
    sput-object v0, Lr4/b;->n0:[B

    .line 37
    .line 38
    new-instance v0, Ljava/util/UUID;

    .line 39
    .line 40
    const-wide v1, 0x100000000001000L

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const-wide v3, -0x7fffff55ffc7648fL    # -3.607411173533E-312

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lr4/b;->o0:Ljava/util/UUID;

    .line 54
    .line 55
    new-instance v0, Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 58
    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    const-string v2, "htc_video_rotA-000"

    .line 62
    .line 63
    const/16 v3, 0x5a

    .line 64
    .line 65
    const-string v4, "htc_video_rotA-090"

    .line 66
    .line 67
    invoke-static {v1, v0, v2, v3, v4}, LA/b;->f(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const/16 v1, 0xb4

    .line 71
    .line 72
    const-string v2, "htc_video_rotA-180"

    .line 73
    .line 74
    const/16 v3, 0x10e

    .line 75
    .line 76
    const-string v4, "htc_video_rotA-270"

    .line 77
    .line 78
    invoke-static {v1, v0, v2, v3, v4}, LA/b;->f(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lr4/b;->p0:Ljava/util/Map;

    .line 86
    .line 87
    return-void

    .line 88
    nop

    .line 89
    :array_0
    .array-data 1
        0x31t
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    :array_1
    .array-data 1
        0x44t
        0x69t
        0x61t
        0x6ct
        0x6ft
        0x67t
        0x75t
        0x65t
        0x3at
        0x20t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
    .end array-data

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    :array_2
    .array-data 1
        0x57t
        0x45t
        0x42t
        0x56t
        0x54t
        0x54t
        0xat
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data
.end method

.method public constructor <init>(Lw4/n$a;I)V
    .locals 6

    .line 1
    new-instance v0, Lr4/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lr4/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const-wide/16 v1, -0x1

    .line 10
    .line 11
    iput-wide v1, p0, Lr4/b;->s:J

    .line 12
    .line 13
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v3, p0, Lr4/b;->t:J

    .line 19
    .line 20
    iput-wide v3, p0, Lr4/b;->u:J

    .line 21
    .line 22
    iput-wide v3, p0, Lr4/b;->v:J

    .line 23
    .line 24
    iput-wide v3, p0, Lr4/b;->E:J

    .line 25
    .line 26
    const/4 v5, -0x1

    .line 27
    iput v5, p0, Lr4/b;->F:I

    .line 28
    .line 29
    iput-wide v1, p0, Lr4/b;->G:J

    .line 30
    .line 31
    iput-wide v1, p0, Lr4/b;->H:J

    .line 32
    .line 33
    iput v5, p0, Lr4/b;->I:I

    .line 34
    .line 35
    iput-wide v1, p0, Lr4/b;->K:J

    .line 36
    .line 37
    iput-wide v1, p0, Lr4/b;->L:J

    .line 38
    .line 39
    iput-wide v3, p0, Lr4/b;->M:J

    .line 40
    .line 41
    iput-object v0, p0, Lr4/b;->a:Lr4/a;

    .line 42
    .line 43
    new-instance v1, Lr4/b$a;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lr4/b$a;-><init>(Lr4/b;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, v0, Lr4/a;->d:Lr4/b$a;

    .line 49
    .line 50
    iput-object p1, p0, Lr4/b;->f:Lw4/n$a;

    .line 51
    .line 52
    new-instance p1, Landroid/util/SparseArray;

    .line 53
    .line 54
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lr4/b;->C:Landroid/util/SparseArray;

    .line 58
    .line 59
    and-int/lit8 p1, p2, 0x1

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    const/4 v1, 0x0

    .line 63
    if-nez p1, :cond_0

    .line 64
    .line 65
    move p1, v0

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move p1, v1

    .line 68
    :goto_0
    iput-boolean p1, p0, Lr4/b;->d:Z

    .line 69
    .line 70
    and-int/lit8 p1, p2, 0x2

    .line 71
    .line 72
    if-nez p1, :cond_1

    .line 73
    .line 74
    move v1, v0

    .line 75
    :cond_1
    iput-boolean v1, p0, Lr4/b;->e:Z

    .line 76
    .line 77
    new-instance p1, Lr4/d;

    .line 78
    .line 79
    invoke-direct {p1}, Lr4/d;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lr4/b;->b:Lr4/d;

    .line 83
    .line 84
    new-instance p1, Landroid/util/SparseArray;

    .line 85
    .line 86
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, Lr4/b;->c:Landroid/util/SparseArray;

    .line 90
    .line 91
    new-instance p1, LC3/K;

    .line 92
    .line 93
    const/4 p2, 0x4

    .line 94
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 95
    .line 96
    .line 97
    iput-object p1, p0, Lr4/b;->i:LC3/K;

    .line 98
    .line 99
    new-instance p1, LC3/K;

    .line 100
    .line 101
    invoke-static {p2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-direct {p1, v1}, LC3/K;-><init>([B)V

    .line 114
    .line 115
    .line 116
    iput-object p1, p0, Lr4/b;->j:LC3/K;

    .line 117
    .line 118
    new-instance p1, LC3/K;

    .line 119
    .line 120
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 121
    .line 122
    .line 123
    iput-object p1, p0, Lr4/b;->k:LC3/K;

    .line 124
    .line 125
    new-instance p1, LC3/K;

    .line 126
    .line 127
    sget-object v1, LD3/g;->a:[B

    .line 128
    .line 129
    invoke-direct {p1, v1}, LC3/K;-><init>([B)V

    .line 130
    .line 131
    .line 132
    iput-object p1, p0, Lr4/b;->g:LC3/K;

    .line 133
    .line 134
    new-instance p1, LC3/K;

    .line 135
    .line 136
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 137
    .line 138
    .line 139
    iput-object p1, p0, Lr4/b;->h:LC3/K;

    .line 140
    .line 141
    new-instance p1, LC3/K;

    .line 142
    .line 143
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 144
    .line 145
    .line 146
    iput-object p1, p0, Lr4/b;->l:LC3/K;

    .line 147
    .line 148
    new-instance p1, LC3/K;

    .line 149
    .line 150
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 151
    .line 152
    .line 153
    iput-object p1, p0, Lr4/b;->m:LC3/K;

    .line 154
    .line 155
    new-instance p1, LC3/K;

    .line 156
    .line 157
    const/16 p2, 0x8

    .line 158
    .line 159
    invoke-direct {p1, p2}, LC3/K;-><init>(I)V

    .line 160
    .line 161
    .line 162
    iput-object p1, p0, Lr4/b;->n:LC3/K;

    .line 163
    .line 164
    new-instance p1, LC3/K;

    .line 165
    .line 166
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Lr4/b;->o:LC3/K;

    .line 170
    .line 171
    new-instance p1, LC3/K;

    .line 172
    .line 173
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 174
    .line 175
    .line 176
    iput-object p1, p0, Lr4/b;->p:LC3/K;

    .line 177
    .line 178
    new-array p1, v0, [I

    .line 179
    .line 180
    iput-object p1, p0, Lr4/b;->T:[I

    .line 181
    .line 182
    iput-boolean v0, p0, Lr4/b;->x:Z

    .line 183
    .line 184
    return-void
.end method

.method public static i(JLjava/lang/String;J)[B
    .locals 7

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p0, v0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0xd693a400L

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    div-long v2, p0, v0

    .line 22
    .line 23
    long-to-int v2, v2

    .line 24
    int-to-long v3, v2

    .line 25
    mul-long/2addr v3, v0

    .line 26
    sub-long/2addr p0, v3

    .line 27
    const-wide/32 v0, 0x3938700

    .line 28
    .line 29
    .line 30
    div-long v3, p0, v0

    .line 31
    .line 32
    long-to-int v3, v3

    .line 33
    int-to-long v4, v3

    .line 34
    mul-long/2addr v4, v0

    .line 35
    sub-long/2addr p0, v4

    .line 36
    const-wide/32 v0, 0xf4240

    .line 37
    .line 38
    .line 39
    div-long v4, p0, v0

    .line 40
    .line 41
    long-to-int v4, v4

    .line 42
    int-to-long v5, v4

    .line 43
    mul-long/2addr v5, v0

    .line 44
    sub-long/2addr p0, v5

    .line 45
    div-long/2addr p0, p3

    .line 46
    long-to-int p0, p0

    .line 47
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 48
    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    filled-new-array {p3, p4, v0, p0}, [Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p1, p2, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget p1, LC3/d0;->a:I

    .line 74
    .line 75
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr4/b;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lw4/o;

    .line 6
    .line 7
    iget-object v1, p0, Lr4/b;->f:Lw4/n$a;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, Lw4/o;-><init>(LZ3/p;Lw4/n$a;)V

    .line 10
    .line 11
    .line 12
    move-object p1, v0

    .line 13
    :cond_0
    iput-object p1, p0, Lr4/b;->j0:LZ3/p;

    .line 14
    .line 15
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p0, Lr4/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lr4/c;-><init>()V

    .line 4
    .line 5
    .line 6
    check-cast p1, LZ3/j;

    .line 7
    .line 8
    const-wide/16 v0, -0x1

    .line 9
    .line 10
    iget-wide v2, p1, LZ3/j;->c:J

    .line 11
    .line 12
    cmp-long v0, v2, v0

    .line 13
    .line 14
    const-wide/16 v4, 0x400

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    cmp-long v1, v2, v4

    .line 19
    .line 20
    if-lez v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-wide v4, v2

    .line 24
    :cond_1
    :goto_0
    long-to-int v1, v4

    .line 25
    iget-object v4, p0, Lr4/c;->a:LC3/K;

    .line 26
    .line 27
    iget-object v5, v4, LC3/K;->a:[B

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x4

    .line 31
    invoke-virtual {p1, v5, v6, v7, v6}, LZ3/j;->peekFully([BIIZ)Z

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, LC3/K;->C()J

    .line 35
    .line 36
    .line 37
    move-result-wide v8

    .line 38
    iput v7, p0, Lr4/c;->b:I

    .line 39
    .line 40
    :goto_1
    const-wide/32 v10, 0x1a45dfa3

    .line 41
    .line 42
    .line 43
    cmp-long v5, v8, v10

    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    iget v5, p0, Lr4/c;->b:I

    .line 49
    .line 50
    add-int/2addr v5, v7

    .line 51
    iput v5, p0, Lr4/c;->b:I

    .line 52
    .line 53
    if-ne v5, v1, :cond_2

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_2
    iget-object v5, v4, LC3/K;->a:[B

    .line 57
    .line 58
    invoke-virtual {p1, v5, v6, v7, v6}, LZ3/j;->peekFully([BIIZ)Z

    .line 59
    .line 60
    .line 61
    const/16 v5, 0x8

    .line 62
    .line 63
    shl-long v7, v8, v5

    .line 64
    .line 65
    const-wide/16 v9, -0x100

    .line 66
    .line 67
    and-long/2addr v7, v9

    .line 68
    iget-object v5, v4, LC3/K;->a:[B

    .line 69
    .line 70
    aget-byte v5, v5, v6

    .line 71
    .line 72
    and-int/lit16 v5, v5, 0xff

    .line 73
    .line 74
    int-to-long v9, v5

    .line 75
    or-long v8, v7, v9

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {p0, p1}, Lr4/c;->a(LZ3/j;)J

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    iget v1, p0, Lr4/c;->b:I

    .line 83
    .line 84
    int-to-long v8, v1

    .line 85
    const-wide/high16 v10, -0x8000000000000000L

    .line 86
    .line 87
    cmp-long v1, v4, v10

    .line 88
    .line 89
    if-eqz v1, :cond_8

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    add-long v0, v8, v4

    .line 94
    .line 95
    cmp-long v0, v0, v2

    .line 96
    .line 97
    if-ltz v0, :cond_4

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    :goto_2
    iget v0, p0, Lr4/c;->b:I

    .line 101
    .line 102
    int-to-long v0, v0

    .line 103
    add-long v2, v8, v4

    .line 104
    .line 105
    cmp-long v0, v0, v2

    .line 106
    .line 107
    if-gez v0, :cond_7

    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lr4/c;->a(LZ3/j;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v0

    .line 113
    cmp-long v0, v0, v10

    .line 114
    .line 115
    if-nez v0, :cond_5

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_5
    invoke-virtual {p0, p1}, Lr4/c;->a(LZ3/j;)J

    .line 119
    .line 120
    .line 121
    move-result-wide v0

    .line 122
    const-wide/16 v2, 0x0

    .line 123
    .line 124
    cmp-long v2, v0, v2

    .line 125
    .line 126
    if-ltz v2, :cond_8

    .line 127
    .line 128
    const-wide/32 v12, 0x7fffffff

    .line 129
    .line 130
    .line 131
    cmp-long v3, v0, v12

    .line 132
    .line 133
    if-lez v3, :cond_6

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_6
    if-eqz v2, :cond_4

    .line 137
    .line 138
    long-to-int v0, v0

    .line 139
    invoke-virtual {p1, v0, v6}, LZ3/j;->c(IZ)Z

    .line 140
    .line 141
    .line 142
    iget v1, p0, Lr4/c;->b:I

    .line 143
    .line 144
    add-int/2addr v1, v0

    .line 145
    iput v1, p0, Lr4/c;->b:I

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_7
    if-nez v0, :cond_8

    .line 149
    .line 150
    return v7

    .line 151
    :cond_8
    :goto_3
    return v6
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 54
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    const-string v2, "A_MPEG/L2"

    const-string v3, "A_VORBIS"

    const-string v4, "A_TRUEHD"

    const-string v5, "A_MS/ACM"

    const-string v6, "V_MPEG4/ISO/SP"

    const-string v7, "V_MPEG4/ISO/AP"

    const-string v9, "A_OPUS"

    const/4 v12, 0x0

    iput-boolean v12, v0, Lr4/b;->N:Z

    const/16 v20, 0x1

    :goto_0
    if-eqz v20, :cond_c0

    const/16 v21, 0x8

    .line 2
    iget-boolean v8, v0, Lr4/b;->N:Z

    if-nez v8, :cond_c0

    .line 3
    iget-object v8, v0, Lr4/b;->a:Lr4/a;

    iget-object v11, v8, Lr4/a;->d:Lr4/b$a;

    .line 4
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    :goto_1
    iget-object v11, v8, Lr4/a;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v11}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v10, v20

    check-cast v10, Lr4/a$a;

    const-wide/16 v26, -0x1

    const v15, 0x1549a966

    const/16 v29, 0x1

    if-eqz v10, :cond_a8

    .line 6
    move-object/from16 v20, p1

    check-cast v20, LZ3/j;

    invoke-virtual/range {v20 .. v20}, LZ3/j;->getPosition()J

    move-result-wide v30

    iget-wide v12, v10, Lr4/a$a;->b:J

    cmp-long v10, v30, v12

    if-ltz v10, :cond_a8

    .line 7
    iget-object v8, v8, Lr4/a;->d:Lr4/b$a;

    invoke-virtual {v11}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lr4/a$a;

    .line 8
    iget v10, v10, Lr4/a$a;->a:I

    .line 9
    iget-object v8, v8, Lr4/b$a;->a:Lr4/b;

    .line 10
    iget-object v11, v8, Lr4/b;->j0:LZ3/p;

    .line 11
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v11, v8, Lr4/b;->c:Landroid/util/SparseArray;

    const/16 v12, 0xa0

    const-wide/16 v30, 0x0

    if-eq v10, v12, :cond_a1

    const/16 v12, 0xae

    const-string v13, "video/webm"

    if-eq v10, v12, :cond_2d

    iget-object v12, v8, Lr4/b;->C:Landroid/util/SparseArray;

    const/16 v14, 0xb7

    const-wide v42, -0x7fffffffffffffffL    # -4.9E-324

    if-eq v10, v14, :cond_2b

    const/16 v14, 0x4dbb

    if-eq v10, v14, :cond_29

    const/16 v14, 0x6240

    if-eq v10, v14, :cond_27

    const/16 v13, 0x6d80

    if-eq v10, v13, :cond_25

    if-eq v10, v15, :cond_23

    const v13, 0x1654ae6b

    if-eq v10, v13, :cond_13

    const v13, 0x1c53bb6b

    if-eq v10, v13, :cond_1

    :cond_0
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v43, v6

    move-object/from16 v40, v9

    const/16 v2, 0x19

    const/16 v17, 0xf

    const/16 v24, 0x14

    goto/16 :goto_50

    .line 13
    :cond_1
    iget-boolean v10, v8, Lr4/b;->z:Z

    if-nez v10, :cond_0

    const/4 v10, 0x0

    .line 14
    :goto_2
    invoke-virtual {v12}, Landroid/util/SparseArray;->size()I

    move-result v13

    if-ge v10, v13, :cond_5

    .line 15
    invoke-virtual {v12, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/List;

    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_4

    .line 16
    iget-wide v13, v8, Lr4/b;->v:J

    cmp-long v10, v13, v42

    if-nez v10, :cond_2

    goto :goto_5

    :cond_2
    const/4 v10, 0x0

    .line 17
    :goto_3
    invoke-virtual {v12}, Landroid/util/SparseArray;->size()I

    move-result v13

    if-ge v10, v13, :cond_3

    .line 18
    invoke-virtual {v12, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/List;

    invoke-static {v13}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    .line 19
    :cond_3
    new-instance v33, Lr4/b$b;

    iget-wide v13, v8, Lr4/b;->v:J

    iget v10, v8, Lr4/b;->I:I

    move-object/from16 v34, v12

    move-wide/from16 v35, v13

    iget-wide v12, v8, Lr4/b;->s:J

    iget-wide v14, v8, Lr4/b;->r:J

    move/from16 v37, v10

    move-wide/from16 v38, v12

    move-wide/from16 v40, v14

    invoke-direct/range {v33 .. v41}, Lr4/b$b;-><init>(Landroid/util/SparseArray;JIJJ)V

    move-object/from16 v10, v33

    move-object/from16 v12, v34

    .line 20
    iget-object v13, v8, Lr4/b;->j0:LZ3/p;

    invoke-interface {v13, v10}, LZ3/p;->b(LZ3/F;)V

    :goto_4
    move/from16 v10, v29

    goto :goto_6

    :cond_4
    add-int/lit8 v10, v10, 0x1

    goto :goto_2

    .line 21
    :cond_5
    :goto_5
    iget-object v10, v8, Lr4/b;->j0:LZ3/p;

    new-instance v13, LZ3/F$b;

    iget-wide v14, v8, Lr4/b;->v:J

    invoke-direct {v13, v14, v15}, LZ3/F$b;-><init>(J)V

    invoke-interface {v10, v13}, LZ3/p;->b(LZ3/F;)V

    goto :goto_4

    .line 22
    :goto_6
    iput-boolean v10, v8, Lr4/b;->z:Z

    const/4 v10, 0x0

    .line 23
    iput-boolean v10, v8, Lr4/b;->D:Z

    const/4 v10, 0x0

    .line 24
    :goto_7
    invoke-virtual {v11}, Landroid/util/SparseArray;->size()I

    move-result v13

    if-ge v10, v13, :cond_12

    .line 25
    invoke-virtual {v11, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lr4/b$c;

    .line 26
    iget-wide v14, v8, Lr4/b;->v:J

    move-wide/from16 v32, v14

    iget-wide v14, v8, Lr4/b;->s:J

    move-wide/from16 v34, v14

    iget-wide v14, v8, Lr4/b;->r:J

    move/from16 v20, v10

    .line 27
    iget v10, v13, Lr4/b$c;->e:I

    move-wide/from16 v36, v14

    const/4 v14, 0x2

    if-eq v10, v14, :cond_7

    :cond_6
    :goto_8
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    goto/16 :goto_10

    .line 28
    :cond_7
    iget v10, v13, Lr4/b$c;->d:I

    invoke-virtual {v12, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    if-eqz v10, :cond_6

    .line 29
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v14

    if-eqz v14, :cond_8

    goto :goto_8

    .line 30
    :cond_8
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v14

    if-eqz v14, :cond_9

    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    :goto_9
    move-wide/from16 v4, v42

    goto/16 :goto_e

    .line 31
    :cond_9
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v14

    const/16 v15, 0x14

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v14

    const-wide/16 v38, 0x0

    const/4 v1, 0x0

    const/4 v15, -0x1

    :goto_a
    if-ge v1, v14, :cond_d

    .line 32
    invoke-interface {v10, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v40

    move/from16 v41, v14

    move-object/from16 v14, v40

    check-cast v14, Lr4/b$b$a;

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 33
    iget-wide v6, v14, Lr4/b$b$a;->a:J

    const-wide/32 v45, 0x989680

    cmp-long v6, v6, v45

    if-lez v6, :cond_a

    :goto_b
    move-object v14, v4

    move-object/from16 v45, v5

    const/4 v1, -0x1

    goto/16 :goto_d

    .line 34
    :cond_a
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v6

    const/16 v29, 0x1

    add-int/lit8 v6, v6, -0x1

    move-object v7, v4

    move-object/from16 v45, v5

    iget-wide v4, v14, Lr4/b$b$a;->a:J

    move-wide/from16 v46, v4

    iget-wide v4, v14, Lr4/b$b$a;->c:J

    move-wide/from16 v48, v4

    iget-wide v4, v14, Lr4/b$b$a;->b:J

    if-ge v1, v6, :cond_b

    add-int/lit8 v6, v1, 0x1

    .line 35
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr4/b$b$a;

    move-wide/from16 v50, v4

    .line 36
    iget-wide v4, v6, Lr4/b$b$a;->b:J

    move-wide/from16 v52, v4

    .line 37
    iget-wide v4, v6, Lr4/b$b$a;->c:J

    add-long v4, v52, v4

    add-long v48, v50, v48

    sub-long v4, v4, v48

    move-wide/from16 v48, v4

    .line 38
    iget-wide v4, v6, Lr4/b$b$a;->a:J

    sub-long v4, v4, v46

    move-object v14, v7

    move-wide/from16 v6, v48

    goto :goto_c

    :cond_b
    move-wide/from16 v50, v4

    add-long v4, v34, v36

    add-long v48, v50, v48

    sub-long v4, v4, v48

    sub-long v46, v32, v46

    move-object v14, v7

    move-wide v6, v4

    move-wide/from16 v4, v46

    :goto_c
    cmp-long v46, v4, v30

    if-lez v46, :cond_c

    long-to-double v6, v6

    long-to-double v4, v4

    div-double/2addr v6, v4

    cmpl-double v4, v6, v38

    if-lez v4, :cond_c

    move v15, v1

    move-wide/from16 v38, v6

    :cond_c
    const/16 v29, 0x1

    add-int/lit8 v1, v1, 0x1

    move-object v4, v14

    move-object/from16 v6, v40

    move/from16 v14, v41

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    goto :goto_a

    :cond_d
    move-object/from16 v40, v6

    move-object/from16 v44, v7

    goto :goto_b

    :goto_d
    if-ne v15, v1, :cond_e

    goto/16 :goto_9

    .line 39
    :cond_e
    invoke-interface {v10, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr4/b$b$a;

    .line 40
    iget-wide v4, v1, Lr4/b$b$a;->a:J

    :goto_e
    cmp-long v1, v4, v42

    if-eqz v1, :cond_10

    .line 41
    iget-object v1, v13, Lr4/b$c;->b0:Lz3/r;

    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    new-instance v6, Li4/c;

    invoke-direct {v6, v4, v5}, Li4/c;-><init>(J)V

    .line 44
    iget-object v1, v1, Lz3/r;->l:Lz3/z;

    if-nez v1, :cond_f

    .line 45
    new-instance v1, Lz3/z;

    const/4 v10, 0x1

    new-array v4, v10, [Lz3/z$a;

    const/16 v28, 0x0

    aput-object v6, v4, v28

    invoke-direct {v1, v4}, Lz3/z;-><init>([Lz3/z$a;)V

    goto :goto_f

    :cond_f
    const/4 v10, 0x1

    const/16 v28, 0x0

    .line 46
    new-array v4, v10, [Lz3/z$a;

    aput-object v6, v4, v28

    invoke-virtual {v1, v4}, Lz3/z;->a([Lz3/z$a;)Lz3/z;

    move-result-object v1

    .line 47
    :goto_f
    iget-object v4, v13, Lr4/b$c;->b0:Lz3/r;

    invoke-virtual {v4}, Lz3/r;->a()Lz3/r$a;

    move-result-object v4

    .line 48
    iput-object v1, v4, Lz3/r$a;->k:Lz3/z;

    .line 49
    invoke-virtual {v4}, Lz3/r$a;->a()Lz3/r;

    move-result-object v1

    iput-object v1, v13, Lr4/b$c;->b0:Lz3/r;

    .line 50
    :cond_10
    :goto_10
    iget-boolean v1, v13, Lr4/b$c;->W:Z

    if-nez v1, :cond_11

    .line 51
    iget-object v1, v13, Lr4/b$c;->a0:LZ3/M;

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    iget-object v1, v13, Lr4/b$c;->a0:LZ3/M;

    iget-object v4, v13, Lr4/b$c;->b0:Lz3/r;

    .line 54
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-interface {v1, v4}, LZ3/M;->f(Lz3/r;)V

    :cond_11
    const/16 v29, 0x1

    add-int/lit8 v10, v20, 0x1

    move-object v4, v14

    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    goto/16 :goto_7

    :cond_12
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 56
    invoke-virtual {v8}, Lr4/b;->j()V

    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object v4, v9

    move-object/from16 v43, v40

    :goto_11
    const/16 v2, 0x19

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/16 v17, 0xf

    const/16 v24, 0x14

    goto/16 :goto_56

    :cond_13
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 57
    invoke-virtual {v11}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-eqz v1, :cond_22

    .line 58
    iget-boolean v1, v8, Lr4/b;->d:Z

    if-eqz v1, :cond_15

    iget-wide v4, v8, Lr4/b;->K:J

    cmp-long v1, v4, v26

    if-nez v1, :cond_14

    goto :goto_12

    :cond_14
    const/4 v1, 0x0

    goto :goto_13

    :cond_15
    :goto_12
    const/4 v1, 0x1

    :goto_13
    const/4 v4, -0x1

    const/4 v5, -0x1

    const/4 v6, -0x1

    const/4 v7, -0x1

    const/4 v10, 0x0

    .line 59
    :goto_14
    invoke-virtual {v11}, Landroid/util/SparseArray;->size()I

    move-result v12

    if-ge v10, v12, :cond_1b

    .line 60
    invoke-virtual {v11, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lr4/b$c;

    .line 61
    iget v13, v12, Lr4/b$c;->e:I

    const/4 v15, 0x2

    if-ne v13, v15, :cond_17

    .line 62
    iget-boolean v13, v12, Lr4/b$c;->Y:Z

    if-eqz v13, :cond_16

    .line 63
    iget v4, v12, Lr4/b$c;->d:I

    :cond_16
    const/4 v15, -0x1

    if-ne v5, v15, :cond_19

    .line 64
    iget v5, v12, Lr4/b$c;->d:I

    goto :goto_15

    :cond_17
    const/4 v15, 0x1

    if-ne v13, v15, :cond_19

    .line 65
    iget-boolean v13, v12, Lr4/b$c;->Y:Z

    if-eqz v13, :cond_18

    .line 66
    iget v6, v12, Lr4/b$c;->d:I

    :cond_18
    const/4 v15, -0x1

    if-ne v7, v15, :cond_19

    .line 67
    iget v7, v12, Lr4/b$c;->d:I

    :cond_19
    :goto_15
    if-eqz v1, :cond_1a

    .line 68
    iget-object v13, v12, Lr4/b$c;->a0:LZ3/M;

    .line 69
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    iget-boolean v13, v12, Lr4/b$c;->W:Z

    if-nez v13, :cond_1a

    .line 71
    iget-object v13, v12, Lr4/b$c;->a0:LZ3/M;

    iget-object v12, v12, Lr4/b$c;->b0:Lz3/r;

    .line 72
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-interface {v13, v12}, LZ3/M;->f(Lz3/r;)V

    :cond_1a
    const/16 v29, 0x1

    add-int/lit8 v10, v10, 0x1

    goto :goto_14

    :cond_1b
    const/4 v15, -0x1

    if-eq v4, v15, :cond_1c

    .line 74
    iput v4, v8, Lr4/b;->I:I

    goto :goto_17

    :cond_1c
    if-eq v5, v15, :cond_1d

    .line 75
    iput v5, v8, Lr4/b;->I:I

    goto :goto_17

    :cond_1d
    if-eq v6, v15, :cond_1e

    .line 76
    iput v6, v8, Lr4/b;->I:I

    goto :goto_17

    :cond_1e
    if-eq v7, v15, :cond_1f

    .line 77
    iput v7, v8, Lr4/b;->I:I

    goto :goto_17

    .line 78
    :cond_1f
    invoke-virtual {v11}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-lez v4, :cond_20

    const/4 v10, 0x0

    invoke-virtual {v11, v10}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lr4/b$c;

    iget v4, v4, Lr4/b$c;->d:I

    goto :goto_16

    :cond_20
    const/4 v4, -0x1

    :goto_16
    iput v4, v8, Lr4/b;->I:I

    :goto_17
    if-eqz v1, :cond_21

    .line 79
    invoke-virtual {v8}, Lr4/b;->j()V

    :goto_18
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object v4, v9

    move-object/from16 v43, v40

    move-object/from16 v7, v44

    goto/16 :goto_11

    :cond_21
    :goto_19
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v43, v40

    move-object/from16 v7, v44

    const/16 v2, 0x19

    const/16 v17, 0xf

    const/16 v24, 0x14

    move-object/from16 v40, v9

    goto/16 :goto_50

    .line 80
    :cond_22
    const-string v0, "No valid tracks were found"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_23
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 81
    iget-wide v4, v8, Lr4/b;->t:J

    cmp-long v1, v4, v42

    if-nez v1, :cond_24

    const-wide/32 v4, 0xf4240

    .line 82
    iput-wide v4, v8, Lr4/b;->t:J

    .line 83
    :cond_24
    iget-wide v4, v8, Lr4/b;->u:J

    cmp-long v1, v4, v42

    if-eqz v1, :cond_21

    .line 84
    invoke-virtual {v8, v4, v5}, Lr4/b;->m(J)J

    move-result-wide v4

    iput-wide v4, v8, Lr4/b;->v:J

    goto :goto_18

    :cond_25
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 85
    invoke-virtual {v8, v10}, Lr4/b;->g(I)V

    .line 86
    iget-object v1, v8, Lr4/b;->y:Lr4/b$c;

    iget-boolean v4, v1, Lr4/b$c;->i:Z

    if-eqz v4, :cond_21

    iget-object v1, v1, Lr4/b$c;->j:[B

    if-nez v1, :cond_26

    goto :goto_19

    .line 87
    :cond_26
    const-string v0, "Combining encryption and compression is not supported"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_27
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 88
    invoke-virtual {v8, v10}, Lr4/b;->g(I)V

    .line 89
    iget-object v1, v8, Lr4/b;->y:Lr4/b$c;

    iget-boolean v4, v1, Lr4/b$c;->i:Z

    if-eqz v4, :cond_21

    .line 90
    iget-object v4, v1, Lr4/b$c;->k:LZ3/M$a;

    if-eqz v4, :cond_28

    .line 91
    new-instance v5, Lz3/p;

    new-instance v6, Lz3/p$b;

    sget-object v7, Lz3/k;->b:Ljava/util/UUID;

    iget-object v4, v4, LZ3/M$a;->b:[B

    invoke-direct {v6, v7, v13, v4}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    filled-new-array {v6}, [Lz3/p$b;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v10, 0x1

    .line 92
    invoke-direct {v5, v6, v10, v4}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    .line 93
    iput-object v5, v1, Lr4/b$c;->m:Lz3/p;

    goto/16 :goto_18

    :cond_28
    const/4 v6, 0x0

    .line 94
    const-string v0, "Encrypted Track found but ContentEncKeyID was not found"

    invoke-static {v6, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_29
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 95
    iget v1, v8, Lr4/b;->A:I

    const/4 v15, -0x1

    if-eq v1, v15, :cond_2a

    iget-wide v4, v8, Lr4/b;->B:J

    cmp-long v6, v4, v26

    if-eqz v6, :cond_2a

    const v13, 0x1c53bb6b

    if-ne v1, v13, :cond_21

    .line 96
    iput-wide v4, v8, Lr4/b;->K:J

    goto/16 :goto_18

    .line 97
    :cond_2a
    const-string v0, "Mandatory element SeekID or SeekPosition not found"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_2b
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 98
    iget-boolean v1, v8, Lr4/b;->z:Z

    if-nez v1, :cond_21

    .line 99
    invoke-virtual {v8, v10}, Lr4/b;->f(I)V

    .line 100
    iget-wide v4, v8, Lr4/b;->E:J

    cmp-long v1, v4, v42

    if-eqz v1, :cond_21

    iget v1, v8, Lr4/b;->F:I

    const/4 v15, -0x1

    if-eq v1, v15, :cond_21

    iget-wide v4, v8, Lr4/b;->G:J

    cmp-long v4, v4, v26

    if-eqz v4, :cond_21

    .line 101
    invoke-virtual {v12, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-nez v1, :cond_2c

    .line 102
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 103
    iget v4, v8, Lr4/b;->F:I

    invoke-virtual {v12, v4, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 104
    :cond_2c
    new-instance v30, Lr4/b$b$a;

    iget-wide v4, v8, Lr4/b;->E:J

    iget-wide v6, v8, Lr4/b;->s:J

    iget-wide v10, v8, Lr4/b;->G:J

    add-long v33, v6, v10

    iget-wide v6, v8, Lr4/b;->H:J

    move-wide/from16 v31, v4

    move-wide/from16 v35, v6

    invoke-direct/range {v30 .. v36}, Lr4/b$b$a;-><init>(JJJ)V

    move-object/from16 v4, v30

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_18

    :cond_2d
    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v40, v6

    move-object/from16 v44, v7

    .line 105
    iget-object v1, v8, Lr4/b;->y:Lr4/b$c;

    .line 106
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    iget-object v4, v1, Lr4/b$c;->c:Ljava/lang/String;

    if-eqz v4, :cond_a0

    .line 108
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v5

    sparse-switch v5, :sswitch_data_0

    :goto_1a
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    :goto_1b
    const/4 v10, -0x1

    goto/16 :goto_1f

    :sswitch_0
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2e

    goto :goto_1a

    :cond_2e
    const/16 v5, 0x21

    goto/16 :goto_1c

    :sswitch_1
    const-string v5, "A_FLAC"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2f

    goto :goto_1a

    :cond_2f
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0x20

    goto/16 :goto_1f

    :sswitch_2
    const-string v5, "A_EAC3"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_30

    goto :goto_1a

    :cond_30
    const/16 v5, 0x1f

    goto/16 :goto_1c

    :sswitch_3
    const-string v5, "V_MPEG2"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_31

    goto :goto_1a

    :cond_31
    const/16 v5, 0x1e

    goto/16 :goto_1c

    :sswitch_4
    const-string v5, "S_TEXT/UTF8"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_32

    goto :goto_1a

    :cond_32
    const/16 v5, 0x1d

    goto/16 :goto_1c

    :sswitch_5
    const-string v5, "S_TEXT/WEBVTT"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_33

    goto :goto_1a

    :cond_33
    const/16 v5, 0x1c

    goto/16 :goto_1c

    :sswitch_6
    const-string v5, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_34

    goto :goto_1a

    :cond_34
    const/16 v5, 0x1b

    goto/16 :goto_1c

    :sswitch_7
    const-string v5, "S_TEXT/SSA"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_35

    goto :goto_1a

    :cond_35
    const/16 v5, 0x1a

    goto/16 :goto_1c

    :sswitch_8
    const-string v5, "S_TEXT/ASS"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_36

    goto :goto_1a

    :cond_36
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0x19

    goto/16 :goto_1f

    :sswitch_9
    const-string v5, "A_PCM/INT/LIT"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_37

    goto/16 :goto_1a

    :cond_37
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0x18

    goto/16 :goto_1f

    :sswitch_a
    const-string v5, "A_PCM/INT/BIG"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_38

    goto/16 :goto_1a

    :cond_38
    const/16 v5, 0x17

    goto/16 :goto_1c

    :sswitch_b
    const-string v5, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_39

    goto/16 :goto_1a

    :cond_39
    const/16 v5, 0x16

    goto/16 :goto_1c

    :sswitch_c
    const-string v5, "A_DTS/EXPRESS"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3a

    goto/16 :goto_1a

    :cond_3a
    const/16 v5, 0x15

    goto/16 :goto_1c

    :sswitch_d
    const-string v5, "V_THEORA"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3b

    goto/16 :goto_1a

    :cond_3b
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0x14

    goto/16 :goto_1f

    :sswitch_e
    const-string v5, "S_HDMV/PGS"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3c

    goto/16 :goto_1a

    :cond_3c
    const/16 v5, 0x13

    goto/16 :goto_1c

    :sswitch_f
    const-string v5, "V_VP9"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3d

    goto/16 :goto_1a

    :cond_3d
    const/16 v5, 0x12

    goto/16 :goto_1c

    :sswitch_10
    const-string v5, "V_VP8"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3e

    goto/16 :goto_1a

    :cond_3e
    const/16 v5, 0x11

    goto/16 :goto_1c

    :sswitch_11
    const-string v5, "V_AV1"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3f

    goto/16 :goto_1a

    :cond_3f
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0x10

    goto/16 :goto_1f

    :sswitch_12
    const-string v5, "A_DTS"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_40

    goto/16 :goto_1a

    :cond_40
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/16 v10, 0xf

    goto/16 :goto_1f

    :sswitch_13
    const-string v5, "A_AC3"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_41

    goto/16 :goto_1a

    :cond_41
    const/16 v5, 0xe

    goto/16 :goto_1c

    :sswitch_14
    const-string v5, "A_AAC"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_42

    goto/16 :goto_1a

    :cond_42
    const/16 v5, 0xd

    goto :goto_1c

    :sswitch_15
    const-string v5, "A_DTS/LOSSLESS"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_43

    goto/16 :goto_1a

    :cond_43
    const/16 v5, 0xc

    goto :goto_1c

    :sswitch_16
    const-string v5, "S_VOBSUB"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_44

    goto/16 :goto_1a

    :cond_44
    const/16 v5, 0xb

    goto :goto_1c

    :sswitch_17
    const-string v5, "V_MPEG4/ISO/AVC"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_45

    goto/16 :goto_1a

    :cond_45
    const/16 v5, 0xa

    goto :goto_1c

    :sswitch_18
    const-string v5, "V_MPEG4/ISO/ASP"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_46

    goto/16 :goto_1a

    :cond_46
    const/16 v5, 0x9

    goto :goto_1c

    :sswitch_19
    const-string v5, "S_DVBSUB"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_47

    goto/16 :goto_1a

    :cond_47
    move/from16 v10, v21

    goto :goto_1d

    :sswitch_1a
    const-string v5, "V_MS/VFW/FOURCC"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_48

    goto/16 :goto_1a

    :cond_48
    const/4 v5, 0x7

    goto :goto_1c

    :sswitch_1b
    const-string v5, "A_MPEG/L3"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_49

    goto/16 :goto_1a

    :cond_49
    const/4 v5, 0x6

    :goto_1c
    move v10, v5

    :goto_1d
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    goto/16 :goto_1f

    :sswitch_1c
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4a

    goto/16 :goto_1a

    :cond_4a
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/4 v10, 0x5

    goto :goto_1f

    :sswitch_1d
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4b

    goto/16 :goto_1a

    :cond_4b
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/4 v10, 0x4

    goto :goto_1f

    :sswitch_1e
    invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4c

    goto/16 :goto_1a

    :cond_4c
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    const/4 v10, 0x3

    goto :goto_1f

    :sswitch_1f
    move-object/from16 v5, v45

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4d

    move-object/from16 v6, v40

    goto :goto_1e

    :cond_4d
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    const/4 v10, 0x2

    goto :goto_1f

    :sswitch_20
    move-object/from16 v6, v40

    move-object/from16 v5, v45

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4e

    :goto_1e
    move-object/from16 v7, v44

    goto/16 :goto_1b

    :cond_4e
    move-object/from16 v7, v44

    const/4 v10, 0x1

    goto :goto_1f

    :sswitch_21
    move-object/from16 v6, v40

    move-object/from16 v7, v44

    move-object/from16 v5, v45

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4f

    goto/16 :goto_1b

    :cond_4f
    const/4 v10, 0x0

    :goto_1f
    packed-switch v10, :pswitch_data_0

    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object/from16 v43, v6

    move-object v0, v8

    move-object/from16 v40, v9

    const/16 v2, 0x19

    const/16 v17, 0xf

    const/16 v24, 0x14

    :goto_20
    const/4 v1, 0x0

    goto/16 :goto_4e

    .line 109
    :pswitch_0
    iget v10, v1, Lr4/b$c;->d:I

    .line 110
    const-string v15, "application/dvbsubs"

    const-string v12, "application/vobsub"

    move/from16 v30, v10

    const-string v10, "application/pgs"

    move-object/from16 v33, v13

    const-string v13, "video/x-unknown"

    const-string v0, "text/x-ssa"

    move-object/from16 v34, v11

    const-string v11, "text/vtt"

    move-object/from16 v35, v8

    const-string v8, "application/x-subrip"

    move-object/from16 v31, v15

    const-string v15, ". Setting mimeType to audio/x-unknown"

    const-string v36, "audio/raw"

    const-string v37, "audio/x-unknown"

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v38

    sparse-switch v38, :sswitch_data_1

    :goto_21
    move-object/from16 v40, v9

    :goto_22
    const/4 v9, -0x1

    goto/16 :goto_24

    :sswitch_22
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v38

    if-nez v38, :cond_50

    goto :goto_21

    :cond_50
    const/16 v38, 0x21

    move-object/from16 v40, v9

    move/from16 v9, v38

    goto/16 :goto_24

    :sswitch_23
    move-object/from16 v40, v9

    const-string v9, "A_FLAC"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_51

    goto/16 :goto_23

    :cond_51
    const/16 v9, 0x20

    goto/16 :goto_24

    :sswitch_24
    move-object/from16 v40, v9

    const-string v9, "A_EAC3"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_52

    goto/16 :goto_23

    :cond_52
    const/16 v9, 0x1f

    goto/16 :goto_24

    :sswitch_25
    move-object/from16 v40, v9

    const-string v9, "V_MPEG2"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_53

    goto/16 :goto_23

    :cond_53
    const/16 v9, 0x1e

    goto/16 :goto_24

    :sswitch_26
    move-object/from16 v40, v9

    const-string v9, "S_TEXT/UTF8"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_54

    goto/16 :goto_23

    :cond_54
    const/16 v9, 0x1d

    goto/16 :goto_24

    :sswitch_27
    move-object/from16 v40, v9

    const-string v9, "S_TEXT/WEBVTT"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_55

    goto/16 :goto_23

    :cond_55
    const/16 v9, 0x1c

    goto/16 :goto_24

    :sswitch_28
    move-object/from16 v40, v9

    const-string v9, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_56

    goto/16 :goto_23

    :cond_56
    const/16 v9, 0x1b

    goto/16 :goto_24

    :sswitch_29
    move-object/from16 v40, v9

    const-string v9, "S_TEXT/SSA"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_57

    goto/16 :goto_23

    :cond_57
    const/16 v9, 0x1a

    goto/16 :goto_24

    :sswitch_2a
    move-object/from16 v40, v9

    const-string v9, "S_TEXT/ASS"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_58

    goto/16 :goto_23

    :cond_58
    const/16 v9, 0x19

    goto/16 :goto_24

    :sswitch_2b
    move-object/from16 v40, v9

    const-string v9, "A_PCM/INT/LIT"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_59

    goto/16 :goto_23

    :cond_59
    const/16 v9, 0x18

    goto/16 :goto_24

    :sswitch_2c
    move-object/from16 v40, v9

    const-string v9, "A_PCM/INT/BIG"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5a

    goto/16 :goto_23

    :cond_5a
    const/16 v9, 0x17

    goto/16 :goto_24

    :sswitch_2d
    move-object/from16 v40, v9

    const-string v9, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5b

    goto/16 :goto_23

    :cond_5b
    const/16 v9, 0x16

    goto/16 :goto_24

    :sswitch_2e
    move-object/from16 v40, v9

    const-string v9, "A_DTS/EXPRESS"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5c

    goto/16 :goto_23

    :cond_5c
    const/16 v9, 0x15

    goto/16 :goto_24

    :sswitch_2f
    move-object/from16 v40, v9

    const-string v9, "V_THEORA"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5d

    goto/16 :goto_23

    :cond_5d
    const/16 v9, 0x14

    goto/16 :goto_24

    :sswitch_30
    move-object/from16 v40, v9

    const-string v9, "S_HDMV/PGS"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5e

    goto/16 :goto_23

    :cond_5e
    const/16 v9, 0x13

    goto/16 :goto_24

    :sswitch_31
    move-object/from16 v40, v9

    const-string v9, "V_VP9"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5f

    goto/16 :goto_23

    :cond_5f
    const/16 v9, 0x12

    goto/16 :goto_24

    :sswitch_32
    move-object/from16 v40, v9

    const-string v9, "V_VP8"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_60

    goto/16 :goto_23

    :cond_60
    const/16 v9, 0x11

    goto/16 :goto_24

    :sswitch_33
    move-object/from16 v40, v9

    const-string v9, "V_AV1"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_61

    goto/16 :goto_23

    :cond_61
    const/16 v9, 0x10

    goto/16 :goto_24

    :sswitch_34
    move-object/from16 v40, v9

    const-string v9, "A_DTS"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_62

    goto/16 :goto_23

    :cond_62
    const/16 v9, 0xf

    goto/16 :goto_24

    :sswitch_35
    move-object/from16 v40, v9

    const-string v9, "A_AC3"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_63

    goto/16 :goto_23

    :cond_63
    const/16 v9, 0xe

    goto/16 :goto_24

    :sswitch_36
    move-object/from16 v40, v9

    const-string v9, "A_AAC"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_64

    goto/16 :goto_23

    :cond_64
    const/16 v9, 0xd

    goto/16 :goto_24

    :sswitch_37
    move-object/from16 v40, v9

    const-string v9, "A_DTS/LOSSLESS"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_65

    goto/16 :goto_23

    :cond_65
    const/16 v9, 0xc

    goto/16 :goto_24

    :sswitch_38
    move-object/from16 v40, v9

    const-string v9, "S_VOBSUB"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_66

    goto/16 :goto_23

    :cond_66
    const/16 v9, 0xb

    goto/16 :goto_24

    :sswitch_39
    move-object/from16 v40, v9

    const-string v9, "V_MPEG4/ISO/AVC"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_67

    goto/16 :goto_23

    :cond_67
    const/16 v9, 0xa

    goto/16 :goto_24

    :sswitch_3a
    move-object/from16 v40, v9

    const-string v9, "V_MPEG4/ISO/ASP"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_68

    goto/16 :goto_23

    :cond_68
    const/16 v9, 0x9

    goto/16 :goto_24

    :sswitch_3b
    move-object/from16 v40, v9

    const-string v9, "S_DVBSUB"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_69

    goto/16 :goto_23

    :cond_69
    move/from16 v9, v21

    goto/16 :goto_24

    :sswitch_3c
    move-object/from16 v40, v9

    const-string v9, "V_MS/VFW/FOURCC"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6a

    goto :goto_23

    :cond_6a
    const/4 v9, 0x7

    goto :goto_24

    :sswitch_3d
    move-object/from16 v40, v9

    const-string v9, "A_MPEG/L3"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6b

    goto :goto_23

    :cond_6b
    const/4 v9, 0x6

    goto :goto_24

    :sswitch_3e
    move-object/from16 v40, v9

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6c

    goto :goto_23

    :cond_6c
    const/4 v9, 0x5

    goto :goto_24

    :sswitch_3f
    move-object/from16 v40, v9

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6d

    goto :goto_23

    :cond_6d
    const/4 v9, 0x4

    goto :goto_24

    :sswitch_40
    move-object/from16 v40, v9

    invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6e

    goto :goto_23

    :cond_6e
    const/4 v9, 0x3

    goto :goto_24

    :sswitch_41
    move-object/from16 v40, v9

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6f

    goto :goto_23

    :cond_6f
    const/4 v9, 0x2

    goto :goto_24

    :sswitch_42
    move-object/from16 v40, v9

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_70

    goto :goto_23

    :cond_70
    const/4 v9, 0x1

    goto :goto_24

    :sswitch_43
    move-object/from16 v40, v9

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_71

    :goto_23
    goto/16 :goto_22

    :cond_71
    const/4 v9, 0x0

    :goto_24
    packed-switch v9, :pswitch_data_1

    .line 111
    const-string v0, "Unrecognized codec identifier."

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 112
    :pswitch_1
    new-instance v4, Ljava/util/ArrayList;

    const/4 v9, 0x3

    invoke-direct {v4, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    iget-object v9, v1, Lr4/b$c;->c:Ljava/lang/String;

    invoke-virtual {v1, v9}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    invoke-static/range {v21 .. v21}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v9

    sget-object v13, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v9, v13}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v9

    move-object/from16 v41, v2

    move-object/from16 v42, v3

    iget-wide v2, v1, Lr4/b$c;->T:J

    invoke-virtual {v9, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    .line 115
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    invoke-static/range {v21 .. v21}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2, v13}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v2

    move-object/from16 v45, v5

    move-object v3, v6

    iget-wide v5, v1, Lr4/b$c;->U:J

    invoke-virtual {v2, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    .line 117
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    const-string v13, "audio/opus"

    const/16 v2, 0x1680

    move v5, v2

    move-object v6, v4

    const/4 v2, -0x1

    const/16 v4, 0x18

    :goto_25
    const/4 v9, 0x0

    :goto_26
    const/16 v17, 0xf

    const/16 v24, 0x14

    goto/16 :goto_42

    :pswitch_2
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 119
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v2

    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 120
    const-string v13, "audio/flac"

    :goto_27
    move-object v6, v2

    :goto_28
    const/4 v2, -0x1

    const/16 v4, 0x18

    const/4 v5, -0x1

    goto :goto_25

    :pswitch_3
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 121
    const-string v13, "audio/eac3"

    :goto_29
    const/4 v2, -0x1

    :goto_2a
    const/16 v4, 0x18

    const/4 v5, -0x1

    const/4 v6, 0x0

    goto :goto_25

    :pswitch_4
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 122
    const-string v13, "video/mpeg2"

    goto :goto_29

    :pswitch_5
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    move-object v13, v8

    goto :goto_29

    :pswitch_6
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    move-object v13, v11

    goto :goto_29

    :pswitch_7
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 123
    new-instance v2, LC3/K;

    iget-object v4, v1, Lr4/b$c;->c:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v4

    invoke-direct {v2, v4}, LC3/K;-><init>([B)V

    const/4 v4, 0x0

    const/4 v6, 0x0

    .line 124
    invoke-static {v2, v4, v6}, LZ3/A;->a(LC3/K;ZLD3/g$k;)LZ3/A;

    move-result-object v2

    .line 125
    iget v4, v2, LZ3/A;->b:I

    iput v4, v1, Lr4/b$c;->c0:I

    .line 126
    const-string v13, "video/hevc"

    iget-object v4, v2, LZ3/A;->a:Ljava/util/List;

    iget-object v2, v2, LZ3/A;->n:Ljava/lang/String;

    :goto_2b
    move-object v9, v2

    move-object v6, v4

    :goto_2c
    const/4 v2, -0x1

    const/16 v4, 0x18

    const/4 v5, -0x1

    goto :goto_26

    :pswitch_8
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 127
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v2

    sget-object v4, Lr4/b;->l0:[B

    invoke-static {v4, v2}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    move-object v13, v0

    goto :goto_27

    :pswitch_9
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 128
    iget v2, v1, Lr4/b$c;->R:I

    sget v4, LC3/d0;->a:I

    .line 129
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-static {v2, v4}, LC3/d0;->A(ILjava/nio/ByteOrder;)I

    move-result v2

    if-nez v2, :cond_72

    .line 130
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported little endian PCM bit depth: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v1, Lr4/b$c;->R:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    :goto_2d
    move-object/from16 v13, v37

    goto/16 :goto_29

    :cond_72
    :goto_2e
    move-object/from16 v13, v36

    goto/16 :goto_2a

    :pswitch_a
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 131
    iget v2, v1, Lr4/b$c;->R:I

    move/from16 v4, v21

    if-ne v2, v4, :cond_73

    move-object/from16 v13, v36

    const/4 v2, 0x3

    goto/16 :goto_2a

    :cond_73
    const/16 v4, 0x10

    if-ne v2, v4, :cond_74

    const/high16 v2, 0x10000000

    goto :goto_2e

    :cond_74
    const/16 v4, 0x18

    if-ne v2, v4, :cond_75

    const/high16 v2, 0x50000000

    goto :goto_2e

    :cond_75
    const/16 v4, 0x20

    if-ne v2, v4, :cond_76

    const/high16 v2, 0x60000000

    goto :goto_2e

    .line 132
    :cond_76
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported big endian PCM bit depth: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v1, Lr4/b$c;->R:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    goto :goto_2d

    :pswitch_b
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    .line 133
    iget v2, v1, Lr4/b$c;->R:I

    const/16 v5, 0x20

    if-ne v2, v5, :cond_77

    move-object/from16 v13, v36

    const/4 v2, 0x4

    goto/16 :goto_2a

    .line 134
    :cond_77
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported floating point PCM bit depth: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v4, v1, Lr4/b$c;->R:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    goto :goto_2d

    :pswitch_c
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    goto/16 :goto_29

    :pswitch_d
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    move-object v13, v10

    goto/16 :goto_29

    :pswitch_e
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 135
    iget-object v2, v1, Lr4/b$c;->l:[B

    if-nez v2, :cond_78

    const/4 v2, 0x0

    goto :goto_2f

    :cond_78
    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    .line 136
    :goto_2f
    const-string v13, "video/x-vnd.on2.vp9"

    goto/16 :goto_27

    :pswitch_f
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 137
    const-string v13, "video/x-vnd.on2.vp8"

    goto/16 :goto_29

    :pswitch_10
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 138
    iget-object v2, v1, Lr4/b$c;->l:[B

    if-nez v2, :cond_79

    const/4 v2, 0x0

    goto :goto_30

    :cond_79
    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    .line 139
    :goto_30
    const-string v13, "video/av01"

    goto/16 :goto_27

    :pswitch_11
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    const/4 v15, 0x1

    .line 140
    iput-boolean v15, v1, Lr4/b$c;->W:Z

    .line 141
    const-string v13, "audio/vnd.dts"

    goto/16 :goto_29

    :pswitch_12
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 142
    const-string v13, "audio/ac3"

    goto/16 :goto_29

    :pswitch_13
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 143
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v2

    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 144
    iget-object v4, v1, Lr4/b$c;->l:[B

    .line 145
    new-instance v6, LC3/I;

    .line 146
    array-length v9, v4

    invoke-direct {v6, v4, v9}, LC3/I;-><init>([BI)V

    const/4 v4, 0x0

    .line 147
    invoke-static {v6, v4}, LZ3/a;->b(LC3/I;Z)LZ3/a$a;

    move-result-object v6

    .line 148
    iget v4, v6, LZ3/a$a;->a:I

    iput v4, v1, Lr4/b$c;->S:I

    .line 149
    iget v4, v6, LZ3/a$a;->b:I

    iput v4, v1, Lr4/b$c;->Q:I

    .line 150
    const-string v13, "audio/mp4a-latm"

    iget-object v4, v6, LZ3/a$a;->c:Ljava/lang/String;

    move-object v6, v2

    move-object v9, v4

    goto/16 :goto_2c

    :pswitch_14
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 151
    const-string v13, "audio/vnd.dts.hd"

    goto/16 :goto_29

    :pswitch_15
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 152
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v2

    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    move-object v6, v2

    move-object v13, v12

    goto/16 :goto_28

    :pswitch_16
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 153
    new-instance v2, LC3/K;

    iget-object v4, v1, Lr4/b$c;->c:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v4

    invoke-direct {v2, v4}, LC3/K;-><init>([B)V

    invoke-static {v2}, LZ3/d;->a(LC3/K;)LZ3/d;

    move-result-object v2

    .line 154
    iget v4, v2, LZ3/d;->b:I

    iput v4, v1, Lr4/b$c;->c0:I

    .line 155
    iget-object v4, v2, LZ3/d;->a:Ljava/util/ArrayList;

    const-string v13, "video/avc"

    iget-object v2, v2, LZ3/d;->l:Ljava/lang/String;

    goto/16 :goto_2b

    :pswitch_17
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/4 v2, 0x4

    const/16 v5, 0x20

    .line 156
    new-array v6, v2, [B

    .line 157
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v4

    const/4 v9, 0x0

    invoke-static {v4, v9, v6, v9, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 158
    invoke-static {v6}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    move-object v6, v2

    move-object/from16 v13, v31

    goto/16 :goto_28

    :pswitch_18
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    .line 159
    new-instance v2, LC3/K;

    iget-object v4, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 160
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v4

    invoke-direct {v2, v4}, LC3/K;-><init>([B)V

    const/16 v6, 0x10

    .line 161
    :try_start_0
    invoke-virtual {v2, v6}, LC3/K;->O(I)V

    .line 162
    invoke-virtual {v2}, LC3/K;->r()J

    move-result-wide v19

    const-wide/32 v36, 0x58564944

    cmp-long v4, v19, v36

    if-nez v4, :cond_7a

    .line 163
    new-instance v2, Landroid/util/Pair;

    const-string v4, "video/divx"
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v9, 0x0

    :try_start_1
    invoke-direct {v2, v4, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_2

    :goto_31
    const/4 v9, 0x0

    const/16 v15, 0xf

    const/16 v24, 0x14

    goto/16 :goto_35

    :catch_0
    const/4 v9, 0x0

    goto/16 :goto_36

    :cond_7a
    const-wide/32 v36, 0x33363248

    cmp-long v4, v19, v36

    if-nez v4, :cond_7b

    .line 164
    :try_start_2
    new-instance v2, Landroid/util/Pair;

    const-string v4, "video/3gpp"
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v9, 0x0

    :try_start_3
    invoke-direct {v2, v4, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_31

    :cond_7b
    const-wide/32 v36, 0x31435657

    cmp-long v4, v19, v36

    if-nez v4, :cond_7f

    .line 165
    :try_start_4
    iget v4, v2, LC3/K;->b:I

    const/16 v24, 0x14

    add-int/lit8 v4, v4, 0x14

    .line 166
    iget-object v2, v2, LC3/K;->a:[B

    .line 167
    :goto_32
    array-length v9, v2

    const/16 v18, 0x4

    add-int/lit8 v9, v9, -0x4

    if-ge v4, v9, :cond_7e

    .line 168
    aget-byte v9, v2, v4

    if-nez v9, :cond_7d

    const/4 v15, 0x1

    add-int/lit8 v13, v4, 0x1

    aget-byte v9, v2, v13

    if-nez v9, :cond_7d

    const/16 v25, 0x2

    add-int/lit8 v9, v4, 0x2

    aget-byte v9, v2, v9

    if-ne v9, v15, :cond_7d

    const/16 v22, 0x3

    add-int/lit8 v9, v4, 0x3

    aget-byte v9, v2, v9

    const/16 v15, 0xf

    if-ne v9, v15, :cond_7c

    .line 169
    array-length v9, v2

    invoke-static {v2, v4, v9}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v2

    .line 170
    new-instance v4, Landroid/util/Pair;

    const-string v9, "video/wvc1"

    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v4, v9, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v2, v4

    const/4 v9, 0x0

    goto :goto_35

    :cond_7c
    :goto_33
    const/16 v29, 0x1

    goto :goto_34

    :cond_7d
    const/16 v15, 0xf

    goto :goto_33

    :goto_34
    add-int/lit8 v4, v4, 0x1

    goto :goto_32

    .line 171
    :cond_7e
    const-string v0, "Failed to find FourCC VC1 initialization data"
    :try_end_4
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_0

    const/4 v1, 0x0

    :try_start_5
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_5 .. :try_end_5} :catch_1

    :try_start_6
    throw v0
    :try_end_6
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_6 .. :try_end_6} :catch_0

    :catch_1
    move-object v9, v1

    goto :goto_36

    :cond_7f
    const/16 v15, 0xf

    const/16 v24, 0x14

    .line 172
    const-string v2, "Unknown FourCC. Setting mimeType to video/x-unknown"

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 173
    new-instance v2, Landroid/util/Pair;

    const/4 v9, 0x0

    invoke-direct {v2, v13, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    :goto_35
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object v13, v4

    check-cast v13, Ljava/lang/String;

    .line 175
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v32, v2

    check-cast v32, Ljava/util/List;

    move/from16 v17, v15

    move-object/from16 v6, v32

    const/4 v2, -0x1

    const/16 v4, 0x18

    const/4 v5, -0x1

    goto/16 :goto_42

    .line 176
    :catch_2
    :goto_36
    const-string v0, "Error parsing FourCC private data"

    invoke-static {v9, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :pswitch_19
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    const/16 v6, 0x10

    const/16 v15, 0xf

    const/16 v24, 0x14

    .line 177
    const-string v13, "audio/mpeg"

    :goto_37
    move/from16 v17, v15

    const/4 v2, -0x1

    const/16 v4, 0x18

    const/16 v5, 0x1000

    :goto_38
    const/4 v6, 0x0

    :goto_39
    const/4 v9, 0x0

    goto/16 :goto_42

    :pswitch_1a
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    const/16 v6, 0x10

    const/16 v15, 0xf

    const/16 v24, 0x14

    .line 178
    const-string v13, "audio/mpeg-L2"

    goto :goto_37

    :pswitch_1b
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v5, 0x20

    const/16 v6, 0x10

    const/16 v15, 0xf

    const/16 v24, 0x14

    .line 179
    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v2

    .line 180
    const-string v4, "Error parsing vorbis codec private"

    const/16 v28, 0x0

    :try_start_7
    aget-byte v9, v2, v28

    const/4 v13, 0x2

    if-ne v9, v13, :cond_85

    const/4 v9, 0x0

    const/4 v13, 0x1

    .line 181
    :goto_3a
    aget-byte v5, v2, v13

    const/16 v6, 0xff

    and-int/2addr v5, v6

    if-ne v5, v6, :cond_80

    add-int/2addr v9, v6

    const/16 v29, 0x1

    add-int/lit8 v13, v13, 0x1

    const/16 v6, 0x10

    goto :goto_3a

    :cond_80
    const/4 v15, 0x1

    add-int/2addr v13, v15

    add-int/2addr v9, v5

    move/from16 v29, v15

    const/4 v5, 0x0

    .line 182
    :goto_3b
    aget-byte v15, v2, v13

    and-int/2addr v15, v6

    if-ne v15, v6, :cond_81

    add-int/2addr v5, v6

    add-int/lit8 v13, v13, 0x1

    goto :goto_3b

    :cond_81
    add-int/lit8 v13, v13, 0x1

    add-int/2addr v5, v15

    .line 183
    aget-byte v15, v2, v13

    move/from16 v6, v29

    if-ne v15, v6, :cond_84

    .line 184
    new-array v6, v9, [B

    const/4 v15, 0x0

    .line 185
    invoke-static {v2, v13, v6, v15, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v13, v9

    .line 186
    aget-byte v9, v2, v13

    const/4 v15, 0x3

    if-ne v9, v15, :cond_83

    add-int/2addr v13, v5

    .line 187
    aget-byte v5, v2, v13

    const/4 v9, 0x5

    if-ne v5, v9, :cond_82

    .line 188
    array-length v5, v2

    sub-int/2addr v5, v13

    new-array v5, v5, [B

    .line 189
    array-length v9, v2

    sub-int/2addr v9, v13

    const/4 v15, 0x0

    invoke-static {v2, v13, v5, v15, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 190
    new-instance v2, Ljava/util/ArrayList;

    const/4 v13, 0x2

    invoke-direct {v2, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 191
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_7 .. :try_end_7} :catch_3

    .line 193
    const-string v13, "audio/vorbis"

    const/16 v4, 0x2000

    move-object v6, v2

    move v5, v4

    const/4 v2, -0x1

    const/16 v4, 0x18

    :goto_3c
    const/4 v9, 0x0

    const/16 v17, 0xf

    goto/16 :goto_42

    :catch_3
    const/4 v1, 0x0

    goto :goto_3d

    :cond_82
    const/4 v1, 0x0

    .line 194
    :try_start_8
    invoke-static {v1, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_83
    const/4 v1, 0x0

    .line 195
    invoke-static {v1, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_84
    const/4 v1, 0x0

    .line 196
    invoke-static {v1, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_85
    const/4 v1, 0x0

    .line 197
    invoke-static {v1, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0
    :try_end_8
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_8 .. :try_end_8} :catch_4

    .line 198
    :catch_4
    :goto_3d
    invoke-static {v1, v4}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :pswitch_1c
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v24, 0x14

    .line 199
    new-instance v2, LZ3/N;

    invoke-direct {v2}, LZ3/N;-><init>()V

    iput-object v2, v1, Lr4/b$c;->V:LZ3/N;

    .line 200
    const-string v13, "audio/true-hd"

    const/4 v2, -0x1

    const/16 v4, 0x18

    const/4 v5, -0x1

    const/4 v6, 0x0

    goto :goto_3c

    :pswitch_1d
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v17, 0xf

    const/16 v24, 0x14

    .line 201
    new-instance v2, LC3/K;

    iget-object v4, v1, Lr4/b$c;->c:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lr4/b$c;->a(Ljava/lang/String;)[B

    move-result-object v4

    invoke-direct {v2, v4}, LC3/K;-><init>([B)V

    .line 202
    :try_start_9
    invoke-virtual {v2}, LC3/K;->t()I

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_86

    const/16 v4, 0x18

    goto :goto_3e

    :cond_86
    const v5, 0xfffe

    if-ne v4, v5, :cond_88

    const/16 v4, 0x18

    .line 203
    invoke-virtual {v2, v4}, LC3/K;->N(I)V

    .line 204
    invoke-virtual {v2}, LC3/K;->u()J

    move-result-wide v5

    .line 205
    sget-object v9, Lr4/b;->o0:Ljava/util/UUID;

    .line 206
    invoke-virtual {v9}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v38

    cmp-long v5, v5, v38

    if-nez v5, :cond_89

    .line 207
    invoke-virtual {v2}, LC3/K;->u()J

    move-result-wide v5

    invoke-virtual {v9}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v38
    :try_end_9
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_9 .. :try_end_9} :catch_5

    cmp-long v2, v5, v38

    if-nez v2, :cond_89

    .line 208
    :goto_3e
    iget v2, v1, Lr4/b$c;->R:I

    sget v5, LC3/d0;->a:I

    .line 209
    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-static {v2, v5}, LC3/d0;->A(ILjava/nio/ByteOrder;)I

    move-result v2

    if-nez v2, :cond_87

    .line 210
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "Unsupported PCM bit depth: "

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v5, v1, Lr4/b$c;->R:I

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    :goto_3f
    move-object/from16 v13, v37

    const/4 v2, -0x1

    :goto_40
    const/4 v5, -0x1

    goto/16 :goto_38

    :cond_87
    move-object/from16 v13, v36

    goto :goto_40

    :cond_88
    const/16 v4, 0x18

    .line 211
    :cond_89
    const-string v2, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"

    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    goto :goto_3f

    .line 212
    :catch_5
    const-string v0, "Error parsing MS/ACM codec private"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :pswitch_1e
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object/from16 v45, v5

    move-object v3, v6

    const/16 v4, 0x18

    const/16 v17, 0xf

    const/16 v24, 0x14

    .line 213
    iget-object v2, v1, Lr4/b$c;->l:[B

    if-nez v2, :cond_8a

    const/4 v2, 0x0

    goto :goto_41

    :cond_8a
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 214
    :goto_41
    const-string v13, "video/mp4v-es"

    move-object v6, v2

    const/4 v2, -0x1

    const/4 v5, -0x1

    goto/16 :goto_39

    .line 215
    :goto_42
    iget-object v15, v1, Lr4/b$c;->P:[B

    if-eqz v15, :cond_8b

    .line 216
    new-instance v15, LC3/K;

    iget-object v4, v1, Lr4/b$c;->P:[B

    invoke-direct {v15, v4}, LC3/K;-><init>([B)V

    .line 217
    invoke-static {v15}, LD3/a;->a(LC3/K;)LD3/a;

    move-result-object v4

    if-eqz v4, :cond_8b

    .line 218
    iget-object v9, v4, LD3/a;->a:Ljava/lang/String;

    const-string v13, "video/dolby-vision"

    .line 219
    :cond_8b
    iget-boolean v4, v1, Lr4/b$c;->Y:Z

    .line 220
    iget-boolean v15, v1, Lr4/b$c;->X:Z

    if-eqz v15, :cond_8c

    const/4 v15, 0x2

    goto :goto_43

    :cond_8c
    const/4 v15, 0x0

    :goto_43
    or-int/2addr v4, v15

    .line 221
    new-instance v15, Lz3/r$a;

    invoke-direct {v15}, Lz3/r$a;-><init>()V

    .line 222
    invoke-static {v13}, Lz3/A;->i(Ljava/lang/String;)Z

    move-result v20

    move-object/from16 v43, v3

    sget-object v3, Lr4/b;->p0:Ljava/util/Map;

    if-eqz v20, :cond_8d

    .line 223
    iget v0, v1, Lr4/b$c;->Q:I

    .line 224
    iput v0, v15, Lz3/r$a;->F:I

    .line 225
    iget v0, v1, Lr4/b$c;->S:I

    .line 226
    iput v0, v15, Lz3/r$a;->G:I

    .line 227
    iput v2, v15, Lz3/r$a;->H:I

    const/16 v2, 0x19

    goto/16 :goto_4c

    .line 228
    :cond_8d
    invoke-static {v13}, Lz3/A;->m(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9b

    .line 229
    iget v0, v1, Lr4/b$c;->s:I

    if-nez v0, :cond_90

    .line 230
    iget v0, v1, Lr4/b$c;->q:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_8e

    iget v0, v1, Lr4/b$c;->n:I

    :cond_8e
    iput v0, v1, Lr4/b$c;->q:I

    .line 231
    iget v0, v1, Lr4/b$c;->r:I

    if-ne v0, v2, :cond_8f

    iget v0, v1, Lr4/b$c;->o:I

    :cond_8f
    iput v0, v1, Lr4/b$c;->r:I

    goto :goto_44

    :cond_90
    const/4 v2, -0x1

    .line 232
    :goto_44
    iget v0, v1, Lr4/b$c;->q:I

    const/high16 v8, -0x40800000    # -1.0f

    if-eq v0, v2, :cond_91

    iget v10, v1, Lr4/b$c;->r:I

    if-eq v10, v2, :cond_91

    .line 233
    iget v2, v1, Lr4/b$c;->o:I

    mul-int/2addr v2, v0

    int-to-float v0, v2

    iget v2, v1, Lr4/b$c;->n:I

    mul-int/2addr v2, v10

    int-to-float v2, v2

    div-float/2addr v0, v2

    goto :goto_45

    :cond_91
    move v0, v8

    .line 234
    :goto_45
    iget-boolean v2, v1, Lr4/b$c;->z:Z

    if-eqz v2, :cond_94

    .line 235
    iget v2, v1, Lr4/b$c;->F:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->G:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->H:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->I:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->J:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->K:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->L:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->M:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->N:F

    cmpl-float v2, v2, v8

    if-eqz v2, :cond_92

    iget v2, v1, Lr4/b$c;->O:F

    cmpl-float v2, v2, v8

    if-nez v2, :cond_93

    :cond_92
    const/16 v2, 0x19

    goto/16 :goto_46

    :cond_93
    const/16 v2, 0x19

    .line 236
    new-array v8, v2, [B

    .line 237
    invoke-static {v8}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v10

    sget-object v11, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v10

    const/4 v11, 0x0

    .line 238
    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 239
    iget v11, v1, Lr4/b$c;->F:F

    const v12, 0x47435000    # 50000.0f

    mul-float/2addr v11, v12

    const/high16 v16, 0x3f000000    # 0.5f

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 240
    iget v11, v1, Lr4/b$c;->G:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 241
    iget v11, v1, Lr4/b$c;->H:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 242
    iget v11, v1, Lr4/b$c;->I:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 243
    iget v11, v1, Lr4/b$c;->J:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 244
    iget v11, v1, Lr4/b$c;->K:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 245
    iget v11, v1, Lr4/b$c;->L:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 246
    iget v11, v1, Lr4/b$c;->M:F

    mul-float/2addr v11, v12

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 247
    iget v11, v1, Lr4/b$c;->N:F

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 248
    iget v11, v1, Lr4/b$c;->O:F

    add-float v11, v11, v16

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 249
    iget v11, v1, Lr4/b$c;->D:I

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 250
    iget v11, v1, Lr4/b$c;->E:I

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v52, v8

    goto :goto_47

    :goto_46
    const/16 v52, 0x0

    .line 251
    :goto_47
    iget v8, v1, Lr4/b$c;->A:I

    .line 252
    iget v10, v1, Lr4/b$c;->C:I

    .line 253
    iget v11, v1, Lr4/b$c;->B:I

    .line 254
    iget v12, v1, Lr4/b$c;->p:I

    .line 255
    new-instance v46, Lz3/l;

    move/from16 v51, v12

    move/from16 v47, v8

    move/from16 v48, v10

    move/from16 v49, v11

    move/from16 v50, v12

    .line 256
    invoke-direct/range {v46 .. v52}, Lz3/l;-><init>(IIIII[B)V

    move-object/from16 v8, v46

    goto :goto_48

    :cond_94
    const/16 v2, 0x19

    const/4 v8, 0x0

    .line 257
    :goto_48
    iget-object v10, v1, Lr4/b$c;->b:Ljava/lang/String;

    if-eqz v10, :cond_95

    invoke-interface {v3, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_95

    .line 258
    iget-object v10, v1, Lr4/b$c;->b:Ljava/lang/String;

    invoke-interface {v3, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    goto :goto_49

    :cond_95
    const/4 v10, -0x1

    .line 259
    :goto_49
    iget v11, v1, Lr4/b$c;->t:I

    if-nez v11, :cond_9a

    iget v11, v1, Lr4/b$c;->u:F

    const/4 v12, 0x0

    .line 260
    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_9a

    iget v11, v1, Lr4/b$c;->v:F

    .line 261
    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_9a

    .line 262
    iget v11, v1, Lr4/b$c;->w:F

    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_96

    const/4 v10, 0x0

    goto :goto_4b

    .line 263
    :cond_96
    iget v11, v1, Lr4/b$c;->w:F

    const/high16 v12, 0x42b40000    # 90.0f

    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_97

    const/16 v10, 0x5a

    goto :goto_4b

    .line 264
    :cond_97
    iget v11, v1, Lr4/b$c;->w:F

    const/high16 v12, -0x3ccc0000    # -180.0f

    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-eqz v11, :cond_99

    iget v11, v1, Lr4/b$c;->w:F

    const/high16 v12, 0x43340000    # 180.0f

    .line 265
    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_98

    goto :goto_4a

    .line 266
    :cond_98
    iget v11, v1, Lr4/b$c;->w:F

    const/high16 v12, -0x3d4c0000    # -90.0f

    invoke-static {v11, v12}, Ljava/lang/Float;->compare(FF)I

    move-result v11

    if-nez v11, :cond_9a

    const/16 v10, 0x10e

    goto :goto_4b

    :cond_99
    :goto_4a
    const/16 v10, 0xb4

    .line 267
    :cond_9a
    :goto_4b
    iget v11, v1, Lr4/b$c;->n:I

    .line 268
    iput v11, v15, Lz3/r$a;->u:I

    .line 269
    iget v11, v1, Lr4/b$c;->o:I

    .line 270
    iput v11, v15, Lz3/r$a;->v:I

    .line 271
    iput v0, v15, Lz3/r$a;->A:F

    .line 272
    iput v10, v15, Lz3/r$a;->z:I

    .line 273
    iget-object v0, v1, Lr4/b$c;->x:[B

    .line 274
    iput-object v0, v15, Lz3/r$a;->B:[B

    .line 275
    iget v0, v1, Lr4/b$c;->y:I

    .line 276
    iput v0, v15, Lz3/r$a;->C:I

    .line 277
    iput-object v8, v15, Lz3/r$a;->D:Lz3/l;

    goto :goto_4c

    :cond_9b
    const/16 v2, 0x19

    .line 278
    invoke-virtual {v8, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9d

    .line 279
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    .line 280
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    .line 281
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    .line 282
    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    move-object/from16 v0, v31

    .line 283
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9c

    goto :goto_4c

    .line 284
    :cond_9c
    const-string v0, "Unexpected MIME type."

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 285
    :cond_9d
    :goto_4c
    iget-object v0, v1, Lr4/b$c;->b:Ljava/lang/String;

    if-eqz v0, :cond_9e

    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9e

    .line 286
    iget-object v0, v1, Lr4/b$c;->b:Ljava/lang/String;

    .line 287
    iput-object v0, v15, Lz3/r$a;->b:Ljava/lang/String;

    .line 288
    :cond_9e
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lz3/r$a;->a:Ljava/lang/String;

    .line 289
    iget-boolean v0, v1, Lr4/b$c;->a:Z

    if-eqz v0, :cond_9f

    move-object/from16 v0, v33

    goto :goto_4d

    :cond_9f
    const-string v0, "video/x-matroska"

    .line 290
    :goto_4d
    invoke-static {v0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lz3/r$a;->m:Ljava/lang/String;

    .line 291
    invoke-static {v13}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 292
    iput v5, v15, Lz3/r$a;->o:I

    .line 293
    iget-object v0, v1, Lr4/b$c;->Z:Ljava/lang/String;

    .line 294
    iput-object v0, v15, Lz3/r$a;->d:Ljava/lang/String;

    .line 295
    iput v4, v15, Lz3/r$a;->e:I

    .line 296
    iput-object v6, v15, Lz3/r$a;->q:Ljava/util/List;

    .line 297
    iput-object v9, v15, Lz3/r$a;->j:Ljava/lang/String;

    .line 298
    iget-object v0, v1, Lr4/b$c;->m:Lz3/p;

    .line 299
    iput-object v0, v15, Lz3/r$a;->r:Lz3/p;

    .line 300
    invoke-virtual {v15}, Lz3/r$a;->a()Lz3/r;

    move-result-object v0

    iput-object v0, v1, Lr4/b$c;->b0:Lz3/r;

    move-object/from16 v0, v35

    .line 301
    iget-object v3, v0, Lr4/b;->j0:LZ3/p;

    iget v4, v1, Lr4/b$c;->d:I

    iget v5, v1, Lr4/b$c;->e:I

    invoke-interface {v3, v4, v5}, LZ3/p;->track(II)LZ3/M;

    move-result-object v3

    iput-object v3, v1, Lr4/b$c;->a0:LZ3/M;

    .line 302
    iget v3, v1, Lr4/b$c;->d:I

    move-object/from16 v4, v34

    invoke-virtual {v4, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_20

    .line 303
    :goto_4e
    iput-object v1, v0, Lr4/b;->y:Lr4/b$c;

    :goto_4f
    move-object/from16 v4, v40

    const/4 v9, 0x0

    const/4 v10, 0x1

    goto/16 :goto_56

    :cond_a0
    const/4 v1, 0x0

    .line 304
    const-string v0, "CodecId is missing in TrackEntry element"

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_a1
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v43, v6

    move-object v0, v8

    move-object/from16 v40, v9

    move-object v4, v11

    const/16 v2, 0x19

    const/16 v17, 0xf

    const/16 v24, 0x14

    .line 305
    iget v1, v0, Lr4/b;->O:I

    const/4 v13, 0x2

    if-eq v1, v13, :cond_a2

    :goto_50
    goto :goto_4f

    .line 306
    :cond_a2
    iget v1, v0, Lr4/b;->U:I

    invoke-virtual {v4, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr4/b$c;

    .line 307
    iget-object v3, v1, Lr4/b$c;->a0:LZ3/M;

    .line 308
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    iget-wide v3, v0, Lr4/b;->Z:J

    cmp-long v3, v3, v30

    if-lez v3, :cond_a3

    iget-object v3, v1, Lr4/b$c;->c:Ljava/lang/String;

    move-object/from16 v4, v40

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a4

    const/16 v21, 0x8

    .line 310
    invoke-static/range {v21 .. v21}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 311
    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v3

    iget-wide v5, v0, Lr4/b;->Z:J

    .line 312
    invoke-virtual {v3, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 313
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v3

    .line 314
    iget-object v5, v0, Lr4/b;->p:LC3/K;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 315
    array-length v6, v3

    invoke-virtual {v5, v3, v6}, LC3/K;->L([BI)V

    goto :goto_51

    :cond_a3
    move-object/from16 v4, v40

    :cond_a4
    :goto_51
    const/4 v3, 0x0

    const/4 v5, 0x0

    .line 316
    :goto_52
    iget v6, v0, Lr4/b;->S:I

    if-ge v3, v6, :cond_a5

    .line 317
    iget-object v6, v0, Lr4/b;->T:[I

    aget v6, v6, v3

    add-int/2addr v5, v6

    const/16 v29, 0x1

    add-int/lit8 v3, v3, 0x1

    goto :goto_52

    :cond_a5
    const/4 v3, 0x0

    .line 318
    :goto_53
    iget v6, v0, Lr4/b;->S:I

    if-ge v3, v6, :cond_a7

    .line 319
    iget-wide v8, v0, Lr4/b;->P:J

    iget v6, v1, Lr4/b$c;->f:I

    mul-int/2addr v6, v3

    div-int/lit16 v6, v6, 0x3e8

    int-to-long v10, v6

    add-long v35, v8, v10

    .line 320
    iget v6, v0, Lr4/b;->W:I

    if-nez v3, :cond_a6

    .line 321
    iget-boolean v8, v0, Lr4/b;->Y:Z

    if-nez v8, :cond_a6

    const/4 v10, 0x1

    or-int/2addr v6, v10

    :goto_54
    move/from16 v37, v6

    goto :goto_55

    :cond_a6
    const/4 v10, 0x1

    goto :goto_54

    .line 322
    :goto_55
    iget-object v6, v0, Lr4/b;->T:[I

    aget v38, v6, v3

    sub-int v39, v5, v38

    move-object/from16 v33, v0

    move-object/from16 v34, v1

    .line 323
    invoke-virtual/range {v33 .. v39}, Lr4/b;->h(Lr4/b$c;JIII)V

    add-int/2addr v3, v10

    move/from16 v5, v39

    goto :goto_53

    :cond_a7
    const/4 v9, 0x0

    const/4 v10, 0x1

    .line 324
    iput v9, v0, Lr4/b;->O:I

    :goto_56
    move/from16 v20, v10

    const/4 v1, 0x4

    const/16 v3, 0x8

    const/4 v13, 0x2

    const/4 v15, 0x3

    move v10, v9

    const/4 v9, 0x5

    goto/16 :goto_63

    :cond_a8
    move-object/from16 v41, v2

    move-object/from16 v42, v3

    move-object v14, v4

    move-object/from16 v45, v5

    move-object/from16 v43, v6

    move-object v4, v9

    move/from16 v10, v29

    const/16 v2, 0x19

    const/4 v9, 0x0

    const/16 v17, 0xf

    const/16 v24, 0x14

    .line 325
    iget v0, v8, Lr4/a;->e:I

    iget-object v1, v8, Lr4/a;->c:Lr4/d;

    if-nez v0, :cond_ae

    .line 326
    move-object/from16 v0, p1

    check-cast v0, LZ3/j;

    const/4 v3, 0x4

    invoke-virtual {v1, v0, v10, v9, v3}, Lr4/d;->c(LZ3/j;ZZI)J

    move-result-wide v5

    const-wide/16 v12, -0x2

    cmp-long v10, v5, v12

    if-nez v10, :cond_ab

    .line 327
    invoke-virtual {v0}, LZ3/j;->resetPeekPosition()V

    .line 328
    :goto_57
    iget-object v5, v8, Lr4/a;->a:[B

    invoke-interface {v0, v5, v9, v3}, LZ3/o;->peekFully([BII)V

    .line 329
    aget-byte v6, v5, v9

    invoke-static {v6}, Lr4/d;->b(I)I

    move-result v6

    const/4 v10, -0x1

    if-eq v6, v10, :cond_ac

    if-gt v6, v3, :cond_ac

    .line 330
    invoke-static {v5, v6, v9}, Lr4/d;->a([BIZ)J

    move-result-wide v12

    long-to-int v3, v12

    .line 331
    iget-object v5, v8, Lr4/a;->d:Lr4/b$a;

    .line 332
    iget-object v5, v5, Lr4/b$a;->a:Lr4/b;

    .line 333
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eq v3, v15, :cond_aa

    const v5, 0x1f43b675

    if-eq v3, v5, :cond_aa

    const v13, 0x1c53bb6b

    if-eq v3, v13, :cond_aa

    const v9, 0x1654ae6b

    if-ne v3, v9, :cond_a9

    goto :goto_59

    :cond_a9
    :goto_58
    const/4 v10, 0x1

    goto :goto_5a

    .line 334
    :cond_aa
    :goto_59
    invoke-interface {v0, v6}, LZ3/o;->skipFully(I)V

    int-to-long v5, v3

    :cond_ab
    const/4 v10, 0x1

    goto :goto_5b

    :cond_ac
    const v9, 0x1654ae6b

    const v13, 0x1c53bb6b

    goto :goto_58

    .line 335
    :goto_5a
    invoke-interface {v0, v10}, LZ3/o;->skipFully(I)V

    const/4 v3, 0x4

    const/4 v9, 0x0

    goto :goto_57

    :goto_5b
    cmp-long v0, v5, v26

    if-nez v0, :cond_ad

    const/4 v1, 0x4

    const/16 v3, 0x8

    const/4 v9, 0x5

    const/4 v10, 0x0

    const/4 v13, 0x2

    const/4 v15, 0x3

    const/16 v20, 0x0

    goto/16 :goto_63

    :cond_ad
    long-to-int v0, v5

    .line 336
    iput v0, v8, Lr4/a;->f:I

    .line 337
    iput v10, v8, Lr4/a;->e:I

    .line 338
    :cond_ae
    iget v0, v8, Lr4/a;->e:I

    if-ne v0, v10, :cond_af

    .line 339
    move-object/from16 v0, p1

    check-cast v0, LZ3/j;

    const/16 v3, 0x8

    const/4 v15, 0x0

    invoke-virtual {v1, v0, v15, v10, v3}, Lr4/d;->c(LZ3/j;ZZI)J

    move-result-wide v0

    iput-wide v0, v8, Lr4/a;->g:J

    const/4 v13, 0x2

    .line 340
    iput v13, v8, Lr4/a;->e:I

    goto :goto_5c

    :cond_af
    const/16 v3, 0x8

    .line 341
    :goto_5c
    iget-object v0, v8, Lr4/a;->d:Lr4/b$a;

    iget v1, v8, Lr4/a;->f:I

    .line 342
    iget-object v0, v0, Lr4/b$a;->a:Lr4/b;

    .line 343
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sparse-switch v1, :sswitch_data_2

    const/4 v0, 0x0

    goto :goto_5d

    :sswitch_44
    const/4 v0, 0x5

    goto :goto_5d

    :sswitch_45
    const/4 v0, 0x4

    goto :goto_5d

    :sswitch_46
    const/4 v0, 0x1

    goto :goto_5d

    :sswitch_47
    const/4 v0, 0x3

    goto :goto_5d

    :sswitch_48
    const/4 v0, 0x2

    :goto_5d
    if-eqz v0, :cond_bf

    const/4 v10, 0x1

    if-eq v0, v10, :cond_bb

    const-wide/16 v5, 0x8

    const/4 v13, 0x2

    if-eq v0, v13, :cond_b9

    const/4 v15, 0x3

    if-eq v0, v15, :cond_b5

    const/4 v1, 0x4

    if-eq v0, v1, :cond_b4

    const/4 v9, 0x5

    if-ne v0, v9, :cond_b3

    .line 344
    iget-wide v0, v8, Lr4/a;->g:J

    const-wide/16 v10, 0x4

    cmp-long v10, v0, v10

    if-eqz v10, :cond_b1

    cmp-long v5, v0, v5

    if-nez v5, :cond_b0

    goto :goto_5e

    .line 345
    :cond_b0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid float size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v8, Lr4/a;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 346
    :cond_b1
    :goto_5e
    iget-object v5, v8, Lr4/a;->d:Lr4/b$a;

    iget v6, v8, Lr4/a;->f:I

    long-to-int v0, v0

    .line 347
    move-object/from16 v1, p1

    check-cast v1, LZ3/j;

    invoke-virtual {v8, v1, v0}, Lr4/a;->a(LZ3/j;I)J

    move-result-wide v10

    const/4 v1, 0x4

    if-ne v0, v1, :cond_b2

    long-to-int v0, v10

    .line 348
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    float-to-double v10, v0

    goto :goto_5f

    .line 349
    :cond_b2
    invoke-static {v10, v11}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v10

    .line 350
    :goto_5f
    invoke-virtual {v5, v6, v10, v11}, Lr4/b$a;->b(ID)V

    const/4 v10, 0x0

    .line 351
    iput v10, v8, Lr4/a;->e:I

    :goto_60
    const/16 v20, 0x1

    goto/16 :goto_63

    .line 352
    :cond_b3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid element type "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_b4
    const/4 v9, 0x5

    .line 353
    iget-object v0, v8, Lr4/a;->d:Lr4/b$a;

    iget v5, v8, Lr4/a;->f:I

    iget-wide v10, v8, Lr4/a;->g:J

    long-to-int v6, v10

    move-object/from16 v10, p1

    check-cast v10, LZ3/j;

    invoke-virtual {v0, v5, v6, v10}, Lr4/b$a;->a(IILZ3/j;)V

    const/4 v10, 0x0

    .line 354
    iput v10, v8, Lr4/a;->e:I

    goto :goto_60

    :cond_b5
    const/4 v1, 0x4

    const/4 v9, 0x5

    .line 355
    iget-wide v5, v8, Lr4/a;->g:J

    const-wide/32 v10, 0x7fffffff

    cmp-long v0, v5, v10

    if-gtz v0, :cond_b8

    .line 356
    iget-object v0, v8, Lr4/a;->d:Lr4/b$a;

    iget v10, v8, Lr4/a;->f:I

    long-to-int v5, v5

    if-nez v5, :cond_b6

    .line 357
    const-string v5, ""

    const/4 v12, 0x0

    goto :goto_62

    .line 358
    :cond_b6
    new-array v6, v5, [B

    .line 359
    move-object/from16 v11, p1

    check-cast v11, LZ3/j;

    const/4 v12, 0x0

    invoke-virtual {v11, v6, v12, v5}, LZ3/j;->readFully([BII)V

    :goto_61
    if-lez v5, :cond_b7

    const/16 v29, 0x1

    add-int/lit8 v11, v5, -0x1

    .line 360
    aget-byte v11, v6, v11

    if-nez v11, :cond_b7

    const/16 v23, -0x1

    add-int/lit8 v5, v5, -0x1

    goto :goto_61

    .line 361
    :cond_b7
    new-instance v11, Ljava/lang/String;

    invoke-direct {v11, v6, v12, v5}, Ljava/lang/String;-><init>([BII)V

    move-object v5, v11

    .line 362
    :goto_62
    invoke-virtual {v0, v10, v5}, Lr4/b$a;->e(ILjava/lang/String;)V

    .line 363
    iput v12, v8, Lr4/a;->e:I

    move v10, v12

    goto :goto_60

    .line 364
    :cond_b8
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "String element size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v8, Lr4/a;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_b9
    const/4 v1, 0x4

    const/4 v9, 0x5

    const/4 v15, 0x3

    .line 365
    iget-wide v10, v8, Lr4/a;->g:J

    cmp-long v0, v10, v5

    if-gtz v0, :cond_ba

    .line 366
    iget-object v0, v8, Lr4/a;->d:Lr4/b$a;

    iget v5, v8, Lr4/a;->f:I

    long-to-int v6, v10

    move-object/from16 v10, p1

    check-cast v10, LZ3/j;

    invoke-virtual {v8, v10, v6}, Lr4/a;->a(LZ3/j;I)J

    move-result-wide v10

    invoke-virtual {v0, v5, v10, v11}, Lr4/b$a;->c(IJ)V

    const/4 v10, 0x0

    .line 367
    iput v10, v8, Lr4/a;->e:I

    goto/16 :goto_60

    .line 368
    :cond_ba
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid integer size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v8, Lr4/a;->g:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_bb
    const/4 v1, 0x4

    const/4 v9, 0x5

    const/4 v13, 0x2

    const/4 v15, 0x3

    .line 369
    move-object/from16 v0, p1

    check-cast v0, LZ3/j;

    invoke-virtual {v0}, LZ3/j;->getPosition()J

    move-result-wide v32

    .line 370
    iget-wide v5, v8, Lr4/a;->g:J

    add-long v5, v32, v5

    .line 371
    new-instance v0, Lr4/a$a;

    iget v10, v8, Lr4/a;->f:I

    invoke-direct {v0, v10, v5, v6}, Lr4/a$a;-><init>(IJ)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 372
    iget-object v0, v8, Lr4/a;->d:Lr4/b$a;

    iget v5, v8, Lr4/a;->f:I

    iget-wide v10, v8, Lr4/a;->g:J

    move-object/from16 v30, v0

    move/from16 v31, v5

    move-wide/from16 v34, v10

    invoke-virtual/range {v30 .. v35}, Lr4/b$a;->d(IJJ)V

    const/4 v10, 0x0

    .line 373
    iput v10, v8, Lr4/a;->e:I

    goto/16 :goto_60

    :goto_63
    if-eqz v20, :cond_bd

    .line 374
    move-object/from16 v0, p1

    check-cast v0, LZ3/j;

    invoke-virtual {v0}, LZ3/j;->getPosition()J

    move-result-wide v5

    move-object/from16 v0, p0

    .line 375
    iget-boolean v8, v0, Lr4/b;->J:Z

    if-eqz v8, :cond_bc

    .line 376
    iput-wide v5, v0, Lr4/b;->L:J

    .line 377
    iget-wide v1, v0, Lr4/b;->K:J

    move-object/from16 v5, p2

    iput-wide v1, v5, LZ3/E;->a:J

    .line 378
    iput-boolean v10, v0, Lr4/b;->J:Z

    const/16 v29, 0x1

    return v29

    :cond_bc
    move-object/from16 v5, p2

    const/16 v29, 0x1

    .line 379
    iget-boolean v6, v0, Lr4/b;->z:Z

    if-eqz v6, :cond_be

    iget-wide v10, v0, Lr4/b;->L:J

    cmp-long v6, v10, v26

    if-eqz v6, :cond_be

    .line 380
    iput-wide v10, v5, LZ3/E;->a:J

    move-wide/from16 v1, v26

    .line 381
    iput-wide v1, v0, Lr4/b;->L:J

    return v29

    :cond_bd
    move-object/from16 v0, p0

    move-object/from16 v5, p2

    :cond_be
    move-object v9, v4

    move-object v4, v14

    move-object/from16 v2, v41

    move-object/from16 v3, v42

    move-object/from16 v6, v43

    move-object/from16 v5, v45

    const/4 v12, 0x0

    goto/16 :goto_0

    :cond_bf
    const/4 v1, 0x4

    const/4 v9, 0x5

    const/4 v13, 0x2

    const/4 v15, 0x3

    move-object/from16 v0, p0

    move-object/from16 v5, p2

    .line 382
    iget-wide v10, v8, Lr4/a;->g:J

    long-to-int v6, v10

    move-object/from16 v10, p1

    check-cast v10, LZ3/j;

    invoke-virtual {v10, v6}, LZ3/j;->skipFully(I)V

    const/4 v10, 0x0

    .line 383
    iput v10, v8, Lr4/a;->e:I

    move/from16 v21, v3

    move-object v9, v4

    move-object v4, v14

    move-object/from16 v2, v41

    move-object/from16 v3, v42

    move-object/from16 v6, v43

    move-object/from16 v5, v45

    const/4 v12, 0x0

    goto/16 :goto_1

    :cond_c0
    if-nez v20, :cond_c3

    const/4 v12, 0x0

    .line 384
    :goto_64
    iget-object v1, v0, Lr4/b;->c:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v12, v2, :cond_c2

    .line 385
    invoke-virtual {v1, v12}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr4/b$c;

    .line 386
    iget-object v2, v1, Lr4/b$c;->a0:LZ3/M;

    .line 387
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    iget-object v2, v1, Lr4/b$c;->V:LZ3/N;

    if-eqz v2, :cond_c1

    .line 389
    iget-object v3, v1, Lr4/b$c;->a0:LZ3/M;

    iget-object v1, v1, Lr4/b$c;->k:LZ3/M$a;

    invoke-virtual {v2, v3, v1}, LZ3/N;->a(LZ3/M;LZ3/M$a;)V

    :cond_c1
    const/16 v29, 0x1

    add-int/lit8 v12, v12, 0x1

    goto :goto_64

    :cond_c2
    const/16 v23, -0x1

    return v23

    :cond_c3
    const/16 v28, 0x0

    return v28

    :sswitch_data_0
    .sparse-switch
        -0x7ce7f5de -> :sswitch_21
        -0x7ce7f3b0 -> :sswitch_20
        -0x76567dc0 -> :sswitch_1f
        -0x6a615338 -> :sswitch_1e
        -0x672350af -> :sswitch_1d
        -0x585f4fce -> :sswitch_1c
        -0x585f4fcd -> :sswitch_1b
        -0x51dc40b2 -> :sswitch_1a
        -0x37a9c464 -> :sswitch_19
        -0x2016c535 -> :sswitch_18
        -0x2016c4e5 -> :sswitch_17
        -0x19552dbd -> :sswitch_16
        -0x1538b2ba -> :sswitch_15
        0x3c02325 -> :sswitch_14
        0x3c02353 -> :sswitch_13
        0x3c030c5 -> :sswitch_12
        0x4e81333 -> :sswitch_11
        0x4e86155 -> :sswitch_10
        0x4e86156 -> :sswitch_f
        0x5e8da3e -> :sswitch_e
        0x1a8350d6 -> :sswitch_d
        0x2056f406 -> :sswitch_c
        0x25e26ee2 -> :sswitch_b
        0x2b45174d -> :sswitch_a
        0x2b453ce4 -> :sswitch_9
        0x2c0618eb -> :sswitch_8
        0x2c065c6b -> :sswitch_7
        0x32fdf009 -> :sswitch_6
        0x3e4ca2d8 -> :sswitch_5
        0x54c61e47 -> :sswitch_4
        0x6bd6c624 -> :sswitch_3
        0x7446132a -> :sswitch_2
        0x7446b0a6 -> :sswitch_1
        0x744ad97d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7ce7f5de -> :sswitch_43
        -0x7ce7f3b0 -> :sswitch_42
        -0x76567dc0 -> :sswitch_41
        -0x6a615338 -> :sswitch_40
        -0x672350af -> :sswitch_3f
        -0x585f4fce -> :sswitch_3e
        -0x585f4fcd -> :sswitch_3d
        -0x51dc40b2 -> :sswitch_3c
        -0x37a9c464 -> :sswitch_3b
        -0x2016c535 -> :sswitch_3a
        -0x2016c4e5 -> :sswitch_39
        -0x19552dbd -> :sswitch_38
        -0x1538b2ba -> :sswitch_37
        0x3c02325 -> :sswitch_36
        0x3c02353 -> :sswitch_35
        0x3c030c5 -> :sswitch_34
        0x4e81333 -> :sswitch_33
        0x4e86155 -> :sswitch_32
        0x4e86156 -> :sswitch_31
        0x5e8da3e -> :sswitch_30
        0x1a8350d6 -> :sswitch_2f
        0x2056f406 -> :sswitch_2e
        0x25e26ee2 -> :sswitch_2d
        0x2b45174d -> :sswitch_2c
        0x2b453ce4 -> :sswitch_2b
        0x2c0618eb -> :sswitch_2a
        0x2c065c6b -> :sswitch_29
        0x32fdf009 -> :sswitch_28
        0x3e4ca2d8 -> :sswitch_27
        0x54c61e47 -> :sswitch_26
        0x6bd6c624 -> :sswitch_25
        0x7446132a -> :sswitch_24
        0x7446b0a6 -> :sswitch_23
        0x744ad97d -> :sswitch_22
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_1e
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_11
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        0x83 -> :sswitch_48
        0x86 -> :sswitch_47
        0x88 -> :sswitch_48
        0x9b -> :sswitch_48
        0x9f -> :sswitch_48
        0xa0 -> :sswitch_46
        0xa1 -> :sswitch_45
        0xa3 -> :sswitch_45
        0xa5 -> :sswitch_45
        0xa6 -> :sswitch_46
        0xae -> :sswitch_46
        0xb0 -> :sswitch_48
        0xb3 -> :sswitch_48
        0xb5 -> :sswitch_44
        0xb7 -> :sswitch_46
        0xba -> :sswitch_48
        0xbb -> :sswitch_46
        0xd7 -> :sswitch_48
        0xe0 -> :sswitch_46
        0xe1 -> :sswitch_46
        0xe7 -> :sswitch_48
        0xee -> :sswitch_48
        0xf0 -> :sswitch_48
        0xf1 -> :sswitch_48
        0xf7 -> :sswitch_48
        0xfb -> :sswitch_48
        0x41e4 -> :sswitch_46
        0x41e7 -> :sswitch_48
        0x41ed -> :sswitch_45
        0x4254 -> :sswitch_48
        0x4255 -> :sswitch_45
        0x4282 -> :sswitch_47
        0x4285 -> :sswitch_48
        0x42f7 -> :sswitch_48
        0x4489 -> :sswitch_44
        0x47e1 -> :sswitch_48
        0x47e2 -> :sswitch_45
        0x47e7 -> :sswitch_46
        0x47e8 -> :sswitch_48
        0x4dbb -> :sswitch_46
        0x5031 -> :sswitch_48
        0x5032 -> :sswitch_48
        0x5034 -> :sswitch_46
        0x5035 -> :sswitch_46
        0x536e -> :sswitch_47
        0x53ab -> :sswitch_45
        0x53ac -> :sswitch_48
        0x53b8 -> :sswitch_48
        0x54b0 -> :sswitch_48
        0x54b2 -> :sswitch_48
        0x54ba -> :sswitch_48
        0x55aa -> :sswitch_48
        0x55b0 -> :sswitch_46
        0x55b2 -> :sswitch_48
        0x55b9 -> :sswitch_48
        0x55ba -> :sswitch_48
        0x55bb -> :sswitch_48
        0x55bc -> :sswitch_48
        0x55bd -> :sswitch_48
        0x55d0 -> :sswitch_46
        0x55d1 -> :sswitch_44
        0x55d2 -> :sswitch_44
        0x55d3 -> :sswitch_44
        0x55d4 -> :sswitch_44
        0x55d5 -> :sswitch_44
        0x55d6 -> :sswitch_44
        0x55d7 -> :sswitch_44
        0x55d8 -> :sswitch_44
        0x55d9 -> :sswitch_44
        0x55da -> :sswitch_44
        0x55ee -> :sswitch_48
        0x56aa -> :sswitch_48
        0x56bb -> :sswitch_48
        0x6240 -> :sswitch_46
        0x6264 -> :sswitch_48
        0x63a2 -> :sswitch_45
        0x6d80 -> :sswitch_46
        0x75a1 -> :sswitch_46
        0x75a2 -> :sswitch_48
        0x7670 -> :sswitch_46
        0x7671 -> :sswitch_48
        0x7672 -> :sswitch_45
        0x7673 -> :sswitch_44
        0x7674 -> :sswitch_44
        0x7675 -> :sswitch_44
        0x22b59c -> :sswitch_47
        0x23e383 -> :sswitch_48
        0x2ad7b1 -> :sswitch_48
        0x114d9b74 -> :sswitch_46
        0x1549a966 -> :sswitch_46
        0x1654ae6b -> :sswitch_46
        0x18538067 -> :sswitch_46
        0x1a45dfa3 -> :sswitch_46
        0x1c53bb6b -> :sswitch_46
        0x1f43b675 -> :sswitch_46
    .end sparse-switch
.end method

.method public final f(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-boolean p0, p0, Lr4/b;->D:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v0, "Element "

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, " must be in a Cues"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    throw p0
.end method

.method public final g(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lr4/b;->y:Lr4/b$c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v0, "Element "

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, " must be in a TrackEntry"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    throw p0
.end method

.method public final h(Lr4/b$c;JIII)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const-string v3, "S_TEXT/WEBVTT"

    .line 7
    .line 8
    const-string v4, "S_TEXT/SSA"

    .line 9
    .line 10
    const-string v5, "S_TEXT/ASS"

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const-string v7, "S_TEXT/UTF8"

    .line 14
    .line 15
    iget-object v8, v1, Lr4/b$c;->V:LZ3/N;

    .line 16
    .line 17
    const/4 v9, 0x1

    .line 18
    if-eqz v8, :cond_0

    .line 19
    .line 20
    move v10, v9

    .line 21
    iget-object v9, v1, Lr4/b$c;->a0:LZ3/M;

    .line 22
    .line 23
    iget-object v15, v1, Lr4/b$c;->k:LZ3/M$a;

    .line 24
    .line 25
    move/from16 v12, p4

    .line 26
    .line 27
    move/from16 v13, p5

    .line 28
    .line 29
    move/from16 v14, p6

    .line 30
    .line 31
    move v1, v10

    .line 32
    move-wide/from16 v10, p2

    .line 33
    .line 34
    invoke-virtual/range {v8 .. v15}, LZ3/N;->b(LZ3/M;JIIILZ3/M$a;)V

    .line 35
    .line 36
    .line 37
    move v10, v1

    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :cond_0
    move v10, v9

    .line 41
    iget-object v8, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    if-nez v8, :cond_1

    .line 48
    .line 49
    iget-object v8, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    if-nez v8, :cond_1

    .line 56
    .line 57
    iget-object v8, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-nez v8, :cond_1

    .line 64
    .line 65
    iget-object v8, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_3

    .line 72
    .line 73
    :cond_1
    iget v8, v0, Lr4/b;->S:I

    .line 74
    .line 75
    if-le v8, v10, :cond_2

    .line 76
    .line 77
    const-string v3, "Skipping subtitle sample in laced block."

    .line 78
    .line 79
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    iget-wide v8, v0, Lr4/b;->Q:J

    .line 84
    .line 85
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    cmp-long v11, v8, v11

    .line 91
    .line 92
    if-nez v11, :cond_4

    .line 93
    .line 94
    const-string v3, "Skipping subtitle sample with no duration."

    .line 95
    .line 96
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_0
    move/from16 v3, p5

    .line 100
    .line 101
    goto/16 :goto_5

    .line 102
    .line 103
    :cond_4
    iget-object v11, v1, Lr4/b$c;->c:Ljava/lang/String;

    .line 104
    .line 105
    iget-object v12, v0, Lr4/b;->m:LC3/K;

    .line 106
    .line 107
    iget-object v13, v12, LC3/K;->a:[B

    .line 108
    .line 109
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    const-wide/16 v14, 0x3e8

    .line 113
    .line 114
    const/16 v16, -0x1

    .line 115
    .line 116
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 117
    .line 118
    .line 119
    move-result v17

    .line 120
    sparse-switch v17, :sswitch_data_0

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :sswitch_0
    invoke-virtual {v11, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-nez v3, :cond_5

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_5
    const/4 v3, 0x3

    .line 132
    move/from16 v16, v3

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :sswitch_1
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-nez v3, :cond_6

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    move/from16 v16, v2

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :sswitch_2
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-nez v3, :cond_7

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_7
    move/from16 v16, v10

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :sswitch_3
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-nez v3, :cond_8

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_8
    move/from16 v16, v6

    .line 163
    .line 164
    :goto_1
    packed-switch v16, :pswitch_data_0

    .line 165
    .line 166
    .line 167
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :pswitch_0
    const-string v3, "%02d:%02d:%02d,%03d"

    .line 174
    .line 175
    invoke-static {v8, v9, v3, v14, v15}, Lr4/b;->i(JLjava/lang/String;J)[B

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    const/16 v4, 0x13

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :pswitch_1
    const-string v3, "%02d:%02d:%02d.%03d"

    .line 183
    .line 184
    invoke-static {v8, v9, v3, v14, v15}, Lr4/b;->i(JLjava/lang/String;J)[B

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    const/16 v4, 0x19

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :pswitch_2
    const-string v3, "%01d:%02d:%02d:%02d"

    .line 192
    .line 193
    const-wide/16 v4, 0x2710

    .line 194
    .line 195
    invoke-static {v8, v9, v3, v4, v5}, Lr4/b;->i(JLjava/lang/String;J)[B

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    const/16 v4, 0x15

    .line 200
    .line 201
    :goto_2
    array-length v5, v3

    .line 202
    invoke-static {v3, v6, v13, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 203
    .line 204
    .line 205
    iget v3, v12, LC3/K;->b:I

    .line 206
    .line 207
    :goto_3
    iget v4, v12, LC3/K;->c:I

    .line 208
    .line 209
    if-ge v3, v4, :cond_a

    .line 210
    .line 211
    iget-object v4, v12, LC3/K;->a:[B

    .line 212
    .line 213
    aget-byte v4, v4, v3

    .line 214
    .line 215
    if-nez v4, :cond_9

    .line 216
    .line 217
    invoke-virtual {v12, v3}, LC3/K;->M(I)V

    .line 218
    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_9
    add-int/2addr v3, v10

    .line 222
    goto :goto_3

    .line 223
    :cond_a
    :goto_4
    iget-object v3, v1, Lr4/b$c;->a0:LZ3/M;

    .line 224
    .line 225
    iget v4, v12, LC3/K;->c:I

    .line 226
    .line 227
    invoke-interface {v3, v4, v12}, LZ3/M;->b(ILC3/K;)V

    .line 228
    .line 229
    .line 230
    iget v3, v12, LC3/K;->c:I

    .line 231
    .line 232
    add-int v3, p5, v3

    .line 233
    .line 234
    :goto_5
    const/high16 v4, 0x10000000

    .line 235
    .line 236
    and-int v4, p4, v4

    .line 237
    .line 238
    if-eqz v4, :cond_c

    .line 239
    .line 240
    iget v4, v0, Lr4/b;->S:I

    .line 241
    .line 242
    iget-object v5, v0, Lr4/b;->p:LC3/K;

    .line 243
    .line 244
    if-le v4, v10, :cond_b

    .line 245
    .line 246
    invoke-virtual {v5, v6}, LC3/K;->K(I)V

    .line 247
    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_b
    iget v4, v5, LC3/K;->c:I

    .line 251
    .line 252
    iget-object v6, v1, Lr4/b$c;->a0:LZ3/M;

    .line 253
    .line 254
    invoke-interface {v6, v5, v4, v2}, LZ3/M;->d(LC3/K;II)V

    .line 255
    .line 256
    .line 257
    add-int/2addr v3, v4

    .line 258
    :cond_c
    :goto_6
    move/from16 v20, v3

    .line 259
    .line 260
    iget-object v2, v1, Lr4/b$c;->a0:LZ3/M;

    .line 261
    .line 262
    iget-object v1, v1, Lr4/b$c;->k:LZ3/M$a;

    .line 263
    .line 264
    move-wide/from16 v17, p2

    .line 265
    .line 266
    move/from16 v19, p4

    .line 267
    .line 268
    move/from16 v21, p6

    .line 269
    .line 270
    move-object/from16 v22, v1

    .line 271
    .line 272
    move-object/from16 v16, v2

    .line 273
    .line 274
    invoke-interface/range {v16 .. v22}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 275
    .line 276
    .line 277
    :goto_7
    iput-boolean v10, v0, Lr4/b;->N:Z

    .line 278
    .line 279
    return-void

    .line 280
    nop

    .line 281
    :sswitch_data_0
    .sparse-switch
        0x2c0618eb -> :sswitch_3
        0x2c065c6b -> :sswitch_2
        0x3e4ca2d8 -> :sswitch_1
        0x54c61e47 -> :sswitch_0
    .end sparse-switch

    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lr4/b;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    move v1, v0

    .line 8
    :goto_0
    iget-object v2, p0, Lr4/b;->c:Landroid/util/SparseArray;

    .line 9
    .line 10
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v1, v3, :cond_2

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lr4/b$c;

    .line 21
    .line 22
    iget-boolean v2, v2, Lr4/b$c;->W:Z

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    :goto_1
    return-void

    .line 27
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v1, p0, Lr4/b;->j0:LZ3/p;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-interface {v1}, LZ3/p;->endTracks()V

    .line 36
    .line 37
    .line 38
    iput-boolean v0, p0, Lr4/b;->x:Z

    .line 39
    .line 40
    return-void
.end method

.method public final k(LZ3/j;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lr4/b;->i:LC3/K;

    .line 2
    .line 3
    iget v0, p0, LC3/K;->c:I

    .line 4
    .line 5
    if-lt v0, p2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LC3/K;->a:[B

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    if-ge v1, p2, :cond_1

    .line 12
    .line 13
    array-length v0, v0

    .line 14
    mul-int/lit8 v0, v0, 0x2

    .line 15
    .line 16
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, LC3/K;->c(I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, LC3/K;->a:[B

    .line 24
    .line 25
    iget v1, p0, LC3/K;->c:I

    .line 26
    .line 27
    sub-int v2, p2, v1

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {p1, v0, v1, v2, v3}, LZ3/j;->readFully([BIIZ)Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p2}, LC3/K;->M(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lr4/b;->a0:I

    .line 3
    .line 4
    iput v0, p0, Lr4/b;->b0:I

    .line 5
    .line 6
    iput v0, p0, Lr4/b;->c0:I

    .line 7
    .line 8
    iput-boolean v0, p0, Lr4/b;->d0:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lr4/b;->e0:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lr4/b;->f0:Z

    .line 13
    .line 14
    iput v0, p0, Lr4/b;->g0:I

    .line 15
    .line 16
    iput-byte v0, p0, Lr4/b;->h0:B

    .line 17
    .line 18
    iput-boolean v0, p0, Lr4/b;->i0:Z

    .line 19
    .line 20
    iget-object p0, p0, Lr4/b;->l:LC3/K;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LC3/K;->K(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final m(J)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    iget-wide v2, p0, Lr4/b;->t:J

    .line 2
    .line 3
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long p0, v2, v0

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    sget p0, LC3/d0;->a:I

    .line 13
    .line 14
    sget-object v6, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 15
    .line 16
    const-wide/16 v4, 0x3e8

    .line 17
    .line 18
    move-wide v0, p1

    .line 19
    invoke-static/range {v0 .. v6}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    const-string p0, "Can\'t scale timecode prior to timecodeScale being set."

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    invoke-static {p1, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    throw p0
.end method

.method public final n(LZ3/j;Lr4/b$c;IZ)I
    .locals 16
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
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 10
    .line 11
    const-string v5, "S_TEXT/UTF8"

    .line 12
    .line 13
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v2, Lr4/b;->k0:[B

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Lr4/b;->o(LZ3/j;[BI)V

    .line 22
    .line 23
    .line 24
    iget v1, v0, Lr4/b;->b0:I

    .line 25
    .line 26
    invoke-virtual {v0}, Lr4/b;->l()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_0
    const-string v4, "S_TEXT/ASS"

    .line 31
    .line 32
    iget-object v5, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-nez v4, :cond_23

    .line 39
    .line 40
    const-string v4, "S_TEXT/SSA"

    .line 41
    .line 42
    iget-object v5, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    goto/16 :goto_f

    .line 51
    .line 52
    :cond_1
    const-string v4, "S_TEXT/WEBVTT"

    .line 53
    .line 54
    iget-object v5, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    sget-object v2, Lr4/b;->n0:[B

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2, v3}, Lr4/b;->o(LZ3/j;[BI)V

    .line 65
    .line 66
    .line 67
    iget v1, v0, Lr4/b;->b0:I

    .line 68
    .line 69
    invoke-virtual {v0}, Lr4/b;->l()V

    .line 70
    .line 71
    .line 72
    return v1

    .line 73
    :cond_2
    iget-boolean v4, v2, Lr4/b$c;->W:Z

    .line 74
    .line 75
    const/4 v5, 0x2

    .line 76
    const/4 v6, 0x1

    .line 77
    const/4 v7, 0x0

    .line 78
    if-eqz v4, :cond_7

    .line 79
    .line 80
    iget-object v4, v2, Lr4/b$c;->b0:Lz3/r;

    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance v4, LC3/K;

    .line 86
    .line 87
    invoke-direct {v4, v3}, LC3/K;-><init>(I)V

    .line 88
    .line 89
    .line 90
    iget-object v8, v4, LC3/K;->a:[B

    .line 91
    .line 92
    invoke-virtual {v1, v8, v7, v3, v6}, LZ3/j;->peekFully([BIIZ)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-nez v8, :cond_3

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_3
    iput v7, v1, LZ3/j;->f:I

    .line 100
    .line 101
    invoke-virtual {v4}, LC3/K;->i()I

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    invoke-static {v8}, LZ3/m;->b(I)I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-ne v8, v6, :cond_6

    .line 110
    .line 111
    invoke-virtual {v4}, LC3/K;->a()I

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    const/16 v9, 0xa

    .line 116
    .line 117
    if-ge v8, v9, :cond_4

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    new-array v8, v9, [B

    .line 121
    .line 122
    invoke-virtual {v4, v8, v7, v9}, LC3/K;->k([BII)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4, v7}, LC3/K;->N(I)V

    .line 126
    .line 127
    .line 128
    invoke-static {v8}, LZ3/m;->a([B)I

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    if-lez v8, :cond_6

    .line 133
    .line 134
    invoke-virtual {v4}, LC3/K;->a()I

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    add-int/lit8 v10, v8, 0x4

    .line 139
    .line 140
    if-ge v9, v10, :cond_5

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    invoke-virtual {v4, v8}, LC3/K;->O(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, LC3/K;->m()I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    invoke-static {v4}, LZ3/m;->b(I)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-ne v4, v5, :cond_6

    .line 155
    .line 156
    iget-object v4, v2, Lr4/b$c;->b0:Lz3/r;

    .line 157
    .line 158
    invoke-virtual {v4}, Lz3/r;->a()Lz3/r$a;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    const-string v8, "audio/vnd.dts.hd"

    .line 163
    .line 164
    invoke-static {v8}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    iput-object v8, v4, Lz3/r$a;->n:Ljava/lang/String;

    .line 169
    .line 170
    new-instance v8, Lz3/r;

    .line 171
    .line 172
    invoke-direct {v8, v4}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 173
    .line 174
    .line 175
    iput-object v8, v2, Lr4/b$c;->b0:Lz3/r;

    .line 176
    .line 177
    :cond_6
    :goto_0
    iget-object v4, v2, Lr4/b$c;->a0:LZ3/M;

    .line 178
    .line 179
    iget-object v8, v2, Lr4/b$c;->b0:Lz3/r;

    .line 180
    .line 181
    invoke-interface {v4, v8}, LZ3/M;->f(Lz3/r;)V

    .line 182
    .line 183
    .line 184
    iput-boolean v7, v2, Lr4/b$c;->W:Z

    .line 185
    .line 186
    invoke-virtual {v0}, Lr4/b;->j()V

    .line 187
    .line 188
    .line 189
    :cond_7
    iget-object v4, v2, Lr4/b$c;->a0:LZ3/M;

    .line 190
    .line 191
    iget-boolean v8, v0, Lr4/b;->d0:Z

    .line 192
    .line 193
    iget-object v9, v0, Lr4/b;->l:LC3/K;

    .line 194
    .line 195
    const/4 v10, 0x4

    .line 196
    if-nez v8, :cond_18

    .line 197
    .line 198
    iget-boolean v8, v2, Lr4/b$c;->i:Z

    .line 199
    .line 200
    iget-object v11, v0, Lr4/b;->i:LC3/K;

    .line 201
    .line 202
    if-eqz v8, :cond_13

    .line 203
    .line 204
    iget v8, v0, Lr4/b;->W:I

    .line 205
    .line 206
    const v12, -0x40000001    # -1.9999999f

    .line 207
    .line 208
    .line 209
    and-int/2addr v8, v12

    .line 210
    iput v8, v0, Lr4/b;->W:I

    .line 211
    .line 212
    iget-boolean v8, v0, Lr4/b;->e0:Z

    .line 213
    .line 214
    const/16 v12, 0x80

    .line 215
    .line 216
    if-nez v8, :cond_9

    .line 217
    .line 218
    iget-object v8, v11, LC3/K;->a:[B

    .line 219
    .line 220
    invoke-virtual {v1, v8, v7, v6, v7}, LZ3/j;->readFully([BIIZ)Z

    .line 221
    .line 222
    .line 223
    iget v8, v0, Lr4/b;->a0:I

    .line 224
    .line 225
    add-int/2addr v8, v6

    .line 226
    iput v8, v0, Lr4/b;->a0:I

    .line 227
    .line 228
    iget-object v8, v11, LC3/K;->a:[B

    .line 229
    .line 230
    aget-byte v8, v8, v7

    .line 231
    .line 232
    and-int/lit16 v13, v8, 0x80

    .line 233
    .line 234
    if-eq v13, v12, :cond_8

    .line 235
    .line 236
    iput-byte v8, v0, Lr4/b;->h0:B

    .line 237
    .line 238
    iput-boolean v6, v0, Lr4/b;->e0:Z

    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_8
    const-string v0, "Extension bit is set in signal byte"

    .line 242
    .line 243
    const/4 v1, 0x0

    .line 244
    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    throw v0

    .line 249
    :cond_9
    :goto_1
    iget-byte v8, v0, Lr4/b;->h0:B

    .line 250
    .line 251
    and-int/lit8 v13, v8, 0x1

    .line 252
    .line 253
    if-ne v13, v6, :cond_14

    .line 254
    .line 255
    and-int/2addr v8, v5

    .line 256
    if-ne v8, v5, :cond_a

    .line 257
    .line 258
    move v8, v6

    .line 259
    goto :goto_2

    .line 260
    :cond_a
    move v8, v7

    .line 261
    :goto_2
    iget v13, v0, Lr4/b;->W:I

    .line 262
    .line 263
    const/high16 v14, 0x40000000    # 2.0f

    .line 264
    .line 265
    or-int/2addr v13, v14

    .line 266
    iput v13, v0, Lr4/b;->W:I

    .line 267
    .line 268
    iget-boolean v13, v0, Lr4/b;->i0:Z

    .line 269
    .line 270
    if-nez v13, :cond_c

    .line 271
    .line 272
    iget-object v13, v0, Lr4/b;->n:LC3/K;

    .line 273
    .line 274
    iget-object v14, v13, LC3/K;->a:[B

    .line 275
    .line 276
    const/16 v15, 0x8

    .line 277
    .line 278
    invoke-virtual {v1, v14, v7, v15, v7}, LZ3/j;->readFully([BIIZ)Z

    .line 279
    .line 280
    .line 281
    iget v14, v0, Lr4/b;->a0:I

    .line 282
    .line 283
    add-int/2addr v14, v15

    .line 284
    iput v14, v0, Lr4/b;->a0:I

    .line 285
    .line 286
    iput-boolean v6, v0, Lr4/b;->i0:Z

    .line 287
    .line 288
    iget-object v14, v11, LC3/K;->a:[B

    .line 289
    .line 290
    if-eqz v8, :cond_b

    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_b
    move v12, v7

    .line 294
    :goto_3
    or-int/2addr v12, v15

    .line 295
    int-to-byte v12, v12

    .line 296
    aput-byte v12, v14, v7

    .line 297
    .line 298
    invoke-virtual {v11, v7}, LC3/K;->N(I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v4, v11, v6, v6}, LZ3/M;->d(LC3/K;II)V

    .line 302
    .line 303
    .line 304
    iget v12, v0, Lr4/b;->b0:I

    .line 305
    .line 306
    add-int/2addr v12, v6

    .line 307
    iput v12, v0, Lr4/b;->b0:I

    .line 308
    .line 309
    invoke-virtual {v13, v7}, LC3/K;->N(I)V

    .line 310
    .line 311
    .line 312
    invoke-interface {v4, v13, v15, v6}, LZ3/M;->d(LC3/K;II)V

    .line 313
    .line 314
    .line 315
    iget v12, v0, Lr4/b;->b0:I

    .line 316
    .line 317
    add-int/2addr v12, v15

    .line 318
    iput v12, v0, Lr4/b;->b0:I

    .line 319
    .line 320
    :cond_c
    if-eqz v8, :cond_14

    .line 321
    .line 322
    iget-boolean v8, v0, Lr4/b;->f0:Z

    .line 323
    .line 324
    if-nez v8, :cond_d

    .line 325
    .line 326
    iget-object v8, v11, LC3/K;->a:[B

    .line 327
    .line 328
    invoke-virtual {v1, v8, v7, v6, v7}, LZ3/j;->readFully([BIIZ)Z

    .line 329
    .line 330
    .line 331
    iget v8, v0, Lr4/b;->a0:I

    .line 332
    .line 333
    add-int/2addr v8, v6

    .line 334
    iput v8, v0, Lr4/b;->a0:I

    .line 335
    .line 336
    invoke-virtual {v11, v7}, LC3/K;->N(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v11}, LC3/K;->A()I

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    iput v8, v0, Lr4/b;->g0:I

    .line 344
    .line 345
    iput-boolean v6, v0, Lr4/b;->f0:Z

    .line 346
    .line 347
    :cond_d
    iget v8, v0, Lr4/b;->g0:I

    .line 348
    .line 349
    mul-int/2addr v8, v10

    .line 350
    invoke-virtual {v11, v8}, LC3/K;->K(I)V

    .line 351
    .line 352
    .line 353
    iget-object v12, v11, LC3/K;->a:[B

    .line 354
    .line 355
    invoke-virtual {v1, v12, v7, v8, v7}, LZ3/j;->readFully([BIIZ)Z

    .line 356
    .line 357
    .line 358
    iget v12, v0, Lr4/b;->a0:I

    .line 359
    .line 360
    add-int/2addr v12, v8

    .line 361
    iput v12, v0, Lr4/b;->a0:I

    .line 362
    .line 363
    iget v8, v0, Lr4/b;->g0:I

    .line 364
    .line 365
    div-int/2addr v8, v5

    .line 366
    add-int/2addr v8, v6

    .line 367
    int-to-short v8, v8

    .line 368
    mul-int/lit8 v12, v8, 0x6

    .line 369
    .line 370
    add-int/2addr v12, v5

    .line 371
    iget-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 372
    .line 373
    if-eqz v13, :cond_e

    .line 374
    .line 375
    invoke-virtual {v13}, Ljava/nio/Buffer;->capacity()I

    .line 376
    .line 377
    .line 378
    move-result v13

    .line 379
    if-ge v13, v12, :cond_f

    .line 380
    .line 381
    :cond_e
    invoke-static {v12}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 382
    .line 383
    .line 384
    move-result-object v13

    .line 385
    iput-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 386
    .line 387
    :cond_f
    iget-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 388
    .line 389
    invoke-virtual {v13, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 390
    .line 391
    .line 392
    iget-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 393
    .line 394
    invoke-virtual {v13, v8}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 395
    .line 396
    .line 397
    move v8, v7

    .line 398
    move v13, v8

    .line 399
    :goto_4
    iget v14, v0, Lr4/b;->g0:I

    .line 400
    .line 401
    if-ge v8, v14, :cond_11

    .line 402
    .line 403
    invoke-virtual {v11}, LC3/K;->E()I

    .line 404
    .line 405
    .line 406
    move-result v14

    .line 407
    rem-int/lit8 v15, v8, 0x2

    .line 408
    .line 409
    if-nez v15, :cond_10

    .line 410
    .line 411
    iget-object v15, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 412
    .line 413
    sub-int v13, v14, v13

    .line 414
    .line 415
    int-to-short v13, v13

    .line 416
    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 417
    .line 418
    .line 419
    goto :goto_5

    .line 420
    :cond_10
    iget-object v15, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 421
    .line 422
    sub-int v13, v14, v13

    .line 423
    .line 424
    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 425
    .line 426
    .line 427
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 428
    .line 429
    move v13, v14

    .line 430
    goto :goto_4

    .line 431
    :cond_11
    iget v8, v0, Lr4/b;->a0:I

    .line 432
    .line 433
    sub-int v8, v3, v8

    .line 434
    .line 435
    sub-int/2addr v8, v13

    .line 436
    rem-int/2addr v14, v5

    .line 437
    if-ne v14, v6, :cond_12

    .line 438
    .line 439
    iget-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 440
    .line 441
    invoke-virtual {v13, v8}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 442
    .line 443
    .line 444
    goto :goto_6

    .line 445
    :cond_12
    iget-object v13, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 446
    .line 447
    int-to-short v8, v8

    .line 448
    invoke-virtual {v13, v8}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 449
    .line 450
    .line 451
    iget-object v8, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 452
    .line 453
    invoke-virtual {v8, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 454
    .line 455
    .line 456
    :goto_6
    iget-object v8, v0, Lr4/b;->q:Ljava/nio/ByteBuffer;

    .line 457
    .line 458
    invoke-virtual {v8}, Ljava/nio/ByteBuffer;->array()[B

    .line 459
    .line 460
    .line 461
    move-result-object v8

    .line 462
    iget-object v13, v0, Lr4/b;->o:LC3/K;

    .line 463
    .line 464
    invoke-virtual {v13, v8, v12}, LC3/K;->L([BI)V

    .line 465
    .line 466
    .line 467
    invoke-interface {v4, v13, v12, v6}, LZ3/M;->d(LC3/K;II)V

    .line 468
    .line 469
    .line 470
    iget v8, v0, Lr4/b;->b0:I

    .line 471
    .line 472
    add-int/2addr v8, v12

    .line 473
    iput v8, v0, Lr4/b;->b0:I

    .line 474
    .line 475
    goto :goto_7

    .line 476
    :cond_13
    iget-object v8, v2, Lr4/b$c;->j:[B

    .line 477
    .line 478
    if-eqz v8, :cond_14

    .line 479
    .line 480
    array-length v12, v8

    .line 481
    invoke-virtual {v9, v8, v12}, LC3/K;->L([BI)V

    .line 482
    .line 483
    .line 484
    :cond_14
    :goto_7
    iget-object v8, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 485
    .line 486
    const-string v12, "A_OPUS"

    .line 487
    .line 488
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result v8

    .line 492
    if-eqz v8, :cond_15

    .line 493
    .line 494
    move/from16 v8, p4

    .line 495
    .line 496
    goto :goto_8

    .line 497
    :cond_15
    iget v8, v2, Lr4/b$c;->g:I

    .line 498
    .line 499
    if-lez v8, :cond_16

    .line 500
    .line 501
    move v8, v6

    .line 502
    goto :goto_8

    .line 503
    :cond_16
    move v8, v7

    .line 504
    :goto_8
    if-eqz v8, :cond_17

    .line 505
    .line 506
    iget v8, v0, Lr4/b;->W:I

    .line 507
    .line 508
    const/high16 v12, 0x10000000

    .line 509
    .line 510
    or-int/2addr v8, v12

    .line 511
    iput v8, v0, Lr4/b;->W:I

    .line 512
    .line 513
    iget-object v8, v0, Lr4/b;->p:LC3/K;

    .line 514
    .line 515
    invoke-virtual {v8, v7}, LC3/K;->K(I)V

    .line 516
    .line 517
    .line 518
    iget v8, v9, LC3/K;->c:I

    .line 519
    .line 520
    add-int/2addr v8, v3

    .line 521
    iget v12, v0, Lr4/b;->a0:I

    .line 522
    .line 523
    sub-int/2addr v8, v12

    .line 524
    invoke-virtual {v11, v10}, LC3/K;->K(I)V

    .line 525
    .line 526
    .line 527
    iget-object v12, v11, LC3/K;->a:[B

    .line 528
    .line 529
    shr-int/lit8 v13, v8, 0x18

    .line 530
    .line 531
    and-int/lit16 v13, v13, 0xff

    .line 532
    .line 533
    int-to-byte v13, v13

    .line 534
    aput-byte v13, v12, v7

    .line 535
    .line 536
    shr-int/lit8 v13, v8, 0x10

    .line 537
    .line 538
    and-int/lit16 v13, v13, 0xff

    .line 539
    .line 540
    int-to-byte v13, v13

    .line 541
    aput-byte v13, v12, v6

    .line 542
    .line 543
    shr-int/lit8 v13, v8, 0x8

    .line 544
    .line 545
    and-int/lit16 v13, v13, 0xff

    .line 546
    .line 547
    int-to-byte v13, v13

    .line 548
    aput-byte v13, v12, v5

    .line 549
    .line 550
    and-int/lit16 v8, v8, 0xff

    .line 551
    .line 552
    int-to-byte v8, v8

    .line 553
    const/4 v13, 0x3

    .line 554
    aput-byte v8, v12, v13

    .line 555
    .line 556
    invoke-interface {v4, v11, v10, v5}, LZ3/M;->d(LC3/K;II)V

    .line 557
    .line 558
    .line 559
    iget v8, v0, Lr4/b;->b0:I

    .line 560
    .line 561
    add-int/2addr v8, v10

    .line 562
    iput v8, v0, Lr4/b;->b0:I

    .line 563
    .line 564
    :cond_17
    iput-boolean v6, v0, Lr4/b;->d0:Z

    .line 565
    .line 566
    :cond_18
    iget v8, v9, LC3/K;->c:I

    .line 567
    .line 568
    add-int/2addr v3, v8

    .line 569
    const-string v8, "V_MPEG4/ISO/AVC"

    .line 570
    .line 571
    iget-object v11, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 572
    .line 573
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    move-result v8

    .line 577
    if-nez v8, :cond_1d

    .line 578
    .line 579
    const-string v8, "V_MPEGH/ISO/HEVC"

    .line 580
    .line 581
    iget-object v11, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v8

    .line 587
    if-eqz v8, :cond_19

    .line 588
    .line 589
    goto :goto_c

    .line 590
    :cond_19
    iget-object v5, v2, Lr4/b$c;->V:LZ3/N;

    .line 591
    .line 592
    if-eqz v5, :cond_1b

    .line 593
    .line 594
    iget v5, v9, LC3/K;->c:I

    .line 595
    .line 596
    if-nez v5, :cond_1a

    .line 597
    .line 598
    goto :goto_9

    .line 599
    :cond_1a
    move v6, v7

    .line 600
    :goto_9
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 601
    .line 602
    .line 603
    iget-object v5, v2, Lr4/b$c;->V:LZ3/N;

    .line 604
    .line 605
    invoke-virtual {v5, v1}, LZ3/N;->c(LZ3/o;)V

    .line 606
    .line 607
    .line 608
    :cond_1b
    :goto_a
    iget v5, v0, Lr4/b;->a0:I

    .line 609
    .line 610
    if-ge v5, v3, :cond_21

    .line 611
    .line 612
    sub-int v5, v3, v5

    .line 613
    .line 614
    invoke-virtual {v9}, LC3/K;->a()I

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    if-lez v6, :cond_1c

    .line 619
    .line 620
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    invoke-interface {v4, v5, v9}, LZ3/M;->b(ILC3/K;)V

    .line 625
    .line 626
    .line 627
    goto :goto_b

    .line 628
    :cond_1c
    invoke-interface {v4, v1, v5, v7}, LZ3/M;->a(Lz3/m;IZ)I

    .line 629
    .line 630
    .line 631
    move-result v5

    .line 632
    :goto_b
    iget v6, v0, Lr4/b;->a0:I

    .line 633
    .line 634
    add-int/2addr v6, v5

    .line 635
    iput v6, v0, Lr4/b;->a0:I

    .line 636
    .line 637
    iget v6, v0, Lr4/b;->b0:I

    .line 638
    .line 639
    add-int/2addr v6, v5

    .line 640
    iput v6, v0, Lr4/b;->b0:I

    .line 641
    .line 642
    goto :goto_a

    .line 643
    :cond_1d
    :goto_c
    iget-object v8, v0, Lr4/b;->h:LC3/K;

    .line 644
    .line 645
    iget-object v11, v8, LC3/K;->a:[B

    .line 646
    .line 647
    aput-byte v7, v11, v7

    .line 648
    .line 649
    aput-byte v7, v11, v6

    .line 650
    .line 651
    aput-byte v7, v11, v5

    .line 652
    .line 653
    iget v5, v2, Lr4/b$c;->c0:I

    .line 654
    .line 655
    rsub-int/lit8 v6, v5, 0x4

    .line 656
    .line 657
    :goto_d
    iget v12, v0, Lr4/b;->a0:I

    .line 658
    .line 659
    if-ge v12, v3, :cond_21

    .line 660
    .line 661
    iget v12, v0, Lr4/b;->c0:I

    .line 662
    .line 663
    if-nez v12, :cond_1f

    .line 664
    .line 665
    invoke-virtual {v9}, LC3/K;->a()I

    .line 666
    .line 667
    .line 668
    move-result v12

    .line 669
    invoke-static {v5, v12}, Ljava/lang/Math;->min(II)I

    .line 670
    .line 671
    .line 672
    move-result v12

    .line 673
    add-int v13, v6, v12

    .line 674
    .line 675
    sub-int v14, v5, v12

    .line 676
    .line 677
    invoke-virtual {v1, v11, v13, v14, v7}, LZ3/j;->readFully([BIIZ)Z

    .line 678
    .line 679
    .line 680
    if-lez v12, :cond_1e

    .line 681
    .line 682
    invoke-virtual {v9, v11, v6, v12}, LC3/K;->k([BII)V

    .line 683
    .line 684
    .line 685
    :cond_1e
    iget v12, v0, Lr4/b;->a0:I

    .line 686
    .line 687
    add-int/2addr v12, v5

    .line 688
    iput v12, v0, Lr4/b;->a0:I

    .line 689
    .line 690
    invoke-virtual {v8, v7}, LC3/K;->N(I)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v8}, LC3/K;->E()I

    .line 694
    .line 695
    .line 696
    move-result v12

    .line 697
    iput v12, v0, Lr4/b;->c0:I

    .line 698
    .line 699
    iget-object v12, v0, Lr4/b;->g:LC3/K;

    .line 700
    .line 701
    invoke-virtual {v12, v7}, LC3/K;->N(I)V

    .line 702
    .line 703
    .line 704
    invoke-interface {v4, v10, v12}, LZ3/M;->b(ILC3/K;)V

    .line 705
    .line 706
    .line 707
    iget v12, v0, Lr4/b;->b0:I

    .line 708
    .line 709
    add-int/2addr v12, v10

    .line 710
    iput v12, v0, Lr4/b;->b0:I

    .line 711
    .line 712
    goto :goto_d

    .line 713
    :cond_1f
    invoke-virtual {v9}, LC3/K;->a()I

    .line 714
    .line 715
    .line 716
    move-result v13

    .line 717
    if-lez v13, :cond_20

    .line 718
    .line 719
    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    .line 720
    .line 721
    .line 722
    move-result v12

    .line 723
    invoke-interface {v4, v12, v9}, LZ3/M;->b(ILC3/K;)V

    .line 724
    .line 725
    .line 726
    goto :goto_e

    .line 727
    :cond_20
    invoke-interface {v4, v1, v12, v7}, LZ3/M;->a(Lz3/m;IZ)I

    .line 728
    .line 729
    .line 730
    move-result v12

    .line 731
    :goto_e
    iget v13, v0, Lr4/b;->a0:I

    .line 732
    .line 733
    add-int/2addr v13, v12

    .line 734
    iput v13, v0, Lr4/b;->a0:I

    .line 735
    .line 736
    iget v13, v0, Lr4/b;->b0:I

    .line 737
    .line 738
    add-int/2addr v13, v12

    .line 739
    iput v13, v0, Lr4/b;->b0:I

    .line 740
    .line 741
    iget v13, v0, Lr4/b;->c0:I

    .line 742
    .line 743
    sub-int/2addr v13, v12

    .line 744
    iput v13, v0, Lr4/b;->c0:I

    .line 745
    .line 746
    goto :goto_d

    .line 747
    :cond_21
    const-string v1, "A_VORBIS"

    .line 748
    .line 749
    iget-object v2, v2, Lr4/b$c;->c:Ljava/lang/String;

    .line 750
    .line 751
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v1

    .line 755
    if-eqz v1, :cond_22

    .line 756
    .line 757
    iget-object v1, v0, Lr4/b;->j:LC3/K;

    .line 758
    .line 759
    invoke-virtual {v1, v7}, LC3/K;->N(I)V

    .line 760
    .line 761
    .line 762
    invoke-interface {v4, v10, v1}, LZ3/M;->b(ILC3/K;)V

    .line 763
    .line 764
    .line 765
    iget v1, v0, Lr4/b;->b0:I

    .line 766
    .line 767
    add-int/2addr v1, v10

    .line 768
    iput v1, v0, Lr4/b;->b0:I

    .line 769
    .line 770
    :cond_22
    iget v1, v0, Lr4/b;->b0:I

    .line 771
    .line 772
    invoke-virtual {v0}, Lr4/b;->l()V

    .line 773
    .line 774
    .line 775
    return v1

    .line 776
    :cond_23
    :goto_f
    sget-object v2, Lr4/b;->m0:[B

    .line 777
    .line 778
    invoke-virtual {v0, v1, v2, v3}, Lr4/b;->o(LZ3/j;[BI)V

    .line 779
    .line 780
    .line 781
    iget v1, v0, Lr4/b;->b0:I

    .line 782
    .line 783
    invoke-virtual {v0}, Lr4/b;->l()V

    .line 784
    .line 785
    .line 786
    return v1
.end method

.method public final o(LZ3/j;[BI)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    add-int/2addr v0, p3

    .line 3
    iget-object p0, p0, Lr4/b;->m:LC3/K;

    .line 4
    .line 5
    iget-object v1, p0, LC3/K;->a:[B

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ge v2, v0, :cond_0

    .line 10
    .line 11
    add-int v1, v0, p3

    .line 12
    .line 13
    invoke-static {p2, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    array-length v2, v1

    .line 18
    invoke-virtual {p0, v1, v2}, LC3/K;->L([BI)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    array-length v2, p2

    .line 23
    invoke-static {p2, v3, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v1, p0, LC3/K;->a:[B

    .line 27
    .line 28
    array-length p2, p2

    .line 29
    invoke-virtual {p1, v1, p2, p3, v3}, LZ3/j;->readFully([BIIZ)Z

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3}, LC3/K;->N(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, LC3/K;->M(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 1

    .line 1
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, Lr4/b;->M:J

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    iput p3, p0, Lr4/b;->O:I

    .line 10
    .line 11
    iget-object p4, p0, Lr4/b;->a:Lr4/a;

    .line 12
    .line 13
    iput p3, p4, Lr4/a;->e:I

    .line 14
    .line 15
    iget-object v0, p4, Lr4/a;->b:Ljava/util/ArrayDeque;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object p4, p4, Lr4/a;->c:Lr4/d;

    .line 21
    .line 22
    iput p3, p4, Lr4/d;->b:I

    .line 23
    .line 24
    iput p3, p4, Lr4/d;->c:I

    .line 25
    .line 26
    iget-object p4, p0, Lr4/b;->b:Lr4/d;

    .line 27
    .line 28
    iput p3, p4, Lr4/d;->b:I

    .line 29
    .line 30
    iput p3, p4, Lr4/d;->c:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lr4/b;->l()V

    .line 33
    .line 34
    .line 35
    iput-boolean p3, p0, Lr4/b;->D:Z

    .line 36
    .line 37
    iput-wide p1, p0, Lr4/b;->E:J

    .line 38
    .line 39
    const/4 p1, -0x1

    .line 40
    iput p1, p0, Lr4/b;->F:I

    .line 41
    .line 42
    const-wide/16 p1, -0x1

    .line 43
    .line 44
    iput-wide p1, p0, Lr4/b;->G:J

    .line 45
    .line 46
    iput-wide p1, p0, Lr4/b;->H:J

    .line 47
    .line 48
    iget-boolean p1, p0, Lr4/b;->z:Z

    .line 49
    .line 50
    if-nez p1, :cond_0

    .line 51
    .line 52
    iget-object p1, p0, Lr4/b;->C:Landroid/util/SparseArray;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 55
    .line 56
    .line 57
    :cond_0
    move p1, p3

    .line 58
    :goto_0
    iget-object p2, p0, Lr4/b;->c:Landroid/util/SparseArray;

    .line 59
    .line 60
    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-ge p1, p4, :cond_2

    .line 65
    .line 66
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Lr4/b$c;

    .line 71
    .line 72
    iget-object p2, p2, Lr4/b$c;->V:LZ3/N;

    .line 73
    .line 74
    if-eqz p2, :cond_1

    .line 75
    .line 76
    iput-boolean p3, p2, LZ3/N;->b:Z

    .line 77
    .line 78
    iput p3, p2, LZ3/N;->c:I

    .line 79
    .line 80
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    return-void
.end method
