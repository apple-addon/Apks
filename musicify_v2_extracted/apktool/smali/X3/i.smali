.class public final LX3/i;
.super LO3/u;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/i$c;,
        LX3/i$b;,
        LX3/i$e;,
        LX3/i$d;
    }
.end annotation


# static fields
.field public static final d2:[I

.field public static e2:Z

.field public static f2:Z


# instance fields
.field public A1:I

.field public B1:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public C1:Landroid/view/Surface;

.field public D1:LX3/j;

.field public E1:LC3/L;

.field public F1:Z

.field public G1:I

.field public H1:I

.field public I1:J

.field public J1:I

.field public K1:I

.field public L1:I

.field public M1:LI3/z0;

.field public N1:J

.field public O1:Z

.field public P1:J

.field public Q1:I

.field public R1:J

.field public S1:Lz3/W;

.field public T1:Lz3/W;

.field public U1:I

.field public V1:Z

.field public W1:I

.field public X1:LX3/i$e;

.field public Y1:LX3/n;

.field public Z1:J

.field public a2:J

.field public b2:Z

.field public c2:I

.field public final k1:Landroid/content/Context;

.field public final l1:Z

.field public final m1:LX3/I;

.field public final n1:I

.field public final o1:Z

.field public final p1:LX3/o;

.field public final q1:LX3/o$a;

.field public final r1:LX3/a;

.field public final s1:J

.field public final t1:LX3/p;

.field public final u1:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public v1:LX3/i$d;

.field public w1:Z

.field public x1:Z

.field public y1:LX3/J;

.field public z1:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LX3/i;->d2:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x780
        0x640
        0x5a0
        0x500
        0x3c0
        0x356
        0x280
        0x21c
        0x1e0
    .end array-data
.end method

.method public constructor <init>(LX3/i$c;)V
    .locals 7

    .line 1
    iget-object v0, p1, LX3/i$c;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, LX3/i$c;->c:LO3/o$b;

    .line 8
    .line 9
    const/high16 v2, 0x41f00000    # 30.0f

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-direct {p0, v0, v3, v1, v2}, LO3/u;-><init>(Landroid/content/Context;ILO3/o$b;F)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, LX3/i$c;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, LX3/i;->k1:Landroid/content/Context;

    .line 22
    .line 23
    iget v1, p1, LX3/i$c;->g:I

    .line 24
    .line 25
    iput v1, p0, LX3/i;->n1:I

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    iput-object v1, p0, LX3/i;->y1:LX3/J;

    .line 29
    .line 30
    new-instance v2, LX3/I;

    .line 31
    .line 32
    iget-object v3, p1, LX3/i$c;->e:Landroid/os/Handler;

    .line 33
    .line 34
    iget-object v4, p1, LX3/i$c;->f:Landroidx/media3/exoplayer/c$b;

    .line 35
    .line 36
    invoke-direct {v2, v3, v4}, LX3/I;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, LX3/i;->m1:LX3/I;

    .line 40
    .line 41
    iget-object v2, p0, LX3/i;->y1:LX3/J;

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    const/4 v4, 0x0

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    move v2, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v2, v4

    .line 50
    :goto_0
    iput-boolean v2, p0, LX3/i;->l1:Z

    .line 51
    .line 52
    new-instance v2, LX3/o;

    .line 53
    .line 54
    iget-wide v5, p1, LX3/i$c;->d:J

    .line 55
    .line 56
    invoke-direct {v2, v0, p0, v5, v6}, LX3/o;-><init>(Landroid/content/Context;LX3/i;J)V

    .line 57
    .line 58
    .line 59
    iput-object v2, p0, LX3/i;->p1:LX3/o;

    .line 60
    .line 61
    new-instance p1, LX3/o$a;

    .line 62
    .line 63
    invoke-direct {p1}, LX3/o$a;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, LX3/i;->q1:LX3/o$a;

    .line 67
    .line 68
    const-string p1, "NVIDIA"

    .line 69
    .line 70
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput-boolean p1, p0, LX3/i;->o1:Z

    .line 77
    .line 78
    sget-object p1, LC3/L;->c:LC3/L;

    .line 79
    .line 80
    iput-object p1, p0, LX3/i;->E1:LC3/L;

    .line 81
    .line 82
    iput v3, p0, LX3/i;->G1:I

    .line 83
    .line 84
    iput v4, p0, LX3/i;->H1:I

    .line 85
    .line 86
    sget-object p1, Lz3/W;->d:Lz3/W;

    .line 87
    .line 88
    iput-object p1, p0, LX3/i;->S1:Lz3/W;

    .line 89
    .line 90
    iput v4, p0, LX3/i;->W1:I

    .line 91
    .line 92
    iput-object v1, p0, LX3/i;->T1:Lz3/W;

    .line 93
    .line 94
    const/16 p1, -0x3e8

    .line 95
    .line 96
    iput p1, p0, LX3/i;->U1:I

    .line 97
    .line 98
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    iput-wide v2, p0, LX3/i;->Z1:J

    .line 104
    .line 105
    iput-wide v2, p0, LX3/i;->a2:J

    .line 106
    .line 107
    new-instance p1, LX3/a;

    .line 108
    .line 109
    invoke-direct {p1}, LX3/a;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object p1, p0, LX3/i;->r1:LX3/a;

    .line 113
    .line 114
    new-instance p1, Ljava/util/PriorityQueue;

    .line 115
    .line 116
    invoke-direct {p1}, Ljava/util/PriorityQueue;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object p1, p0, LX3/i;->u1:Ljava/util/PriorityQueue;

    .line 120
    .line 121
    const-wide/16 v2, -0x3a98

    .line 122
    .line 123
    iput-wide v2, p0, LX3/i;->s1:J

    .line 124
    .line 125
    new-instance p1, LX3/p;

    .line 126
    .line 127
    invoke-direct {p1}, LX3/p;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, LX3/i;->t1:LX3/p;

    .line 131
    .line 132
    iput-object v1, p0, LX3/i;->M1:LI3/z0;

    .line 133
    .line 134
    return-void
.end method

.method public static A0(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "OMX.google"

    .line 3
    .line 4
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const-class p0, LX3/i;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    sget-boolean v2, LX3/i;->e2:Z

    .line 16
    .line 17
    if-nez v2, :cond_a

    .line 18
    .line 19
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    sparse-switch v4, :sswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :sswitch_0
    const-string v4, "AFTEUFF014"

    .line 35
    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :cond_1
    const/16 v3, 0x8

    .line 45
    .line 46
    goto/16 :goto_0

    .line 47
    .line 48
    :sswitch_1
    const-string v4, "AFTSO001"

    .line 49
    .line 50
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    const/4 v3, 0x7

    .line 58
    goto :goto_0

    .line 59
    :sswitch_2
    const-string v4, "AFTEU014"

    .line 60
    .line 61
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const/4 v3, 0x6

    .line 69
    goto :goto_0

    .line 70
    :sswitch_3
    const-string v4, "AFTEU011"

    .line 71
    .line 72
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_4

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    const/4 v3, 0x5

    .line 80
    goto :goto_0

    .line 81
    :sswitch_4
    const-string v4, "AFTR"

    .line 82
    .line 83
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_5

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    const/4 v3, 0x4

    .line 91
    goto :goto_0

    .line 92
    :sswitch_5
    const-string v4, "AFTN"

    .line 93
    .line 94
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_6

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_6
    const/4 v3, 0x3

    .line 102
    goto :goto_0

    .line 103
    :sswitch_6
    const-string v4, "AFTA"

    .line 104
    .line 105
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_7

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_7
    const/4 v3, 0x2

    .line 113
    goto :goto_0

    .line 114
    :sswitch_7
    const-string v4, "AFTKMST12"

    .line 115
    .line 116
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_8

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_8
    move v3, v0

    .line 124
    goto :goto_0

    .line 125
    :sswitch_8
    const-string v4, "AFTJMST12"

    .line 126
    .line 127
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_9

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_9
    move v3, v1

    .line 135
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :pswitch_0
    move v1, v0

    .line 140
    :goto_1
    :try_start_1
    sput-boolean v1, LX3/i;->f2:Z

    .line 141
    .line 142
    sput-boolean v0, LX3/i;->e2:Z

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :catchall_0
    move-exception v0

    .line 146
    goto :goto_3

    .line 147
    :cond_a
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 148
    sget-boolean p0, LX3/i;->f2:Z

    .line 149
    .line 150
    return p0

    .line 151
    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 152
    throw v0

    .line 153
    :sswitch_data_0
    .sparse-switch
        -0x14d76e6c -> :sswitch_8
        -0x132295cd -> :sswitch_7
        0x1e9d52 -> :sswitch_6
        0x1e9d5f -> :sswitch_5
        0x1e9d63 -> :sswitch_4
        0x6a6b6031 -> :sswitch_3
        0x6a6b6034 -> :sswitch_2
        0x6b2deee6 -> :sswitch_1
        0x7e53ab34 -> :sswitch_0
    .end sparse-switch

    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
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
    .end packed-switch
.end method

.method public static B0(LO3/r;Lz3/r;)I
    .locals 12

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x4

    .line 3
    const-string v2, "video/hevc"

    .line 4
    .line 5
    const-string v3, "video/avc"

    .line 6
    .line 7
    const-string v4, "video/av01"

    .line 8
    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    iget v7, p1, Lz3/r;->v:I

    .line 12
    .line 13
    const/4 v8, -0x1

    .line 14
    if-eq v7, v8, :cond_d

    .line 15
    .line 16
    iget v9, p1, Lz3/r;->w:I

    .line 17
    .line 18
    if-ne v9, v8, :cond_0

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    iget-object v10, p1, Lz3/r;->o:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v11, "video/dolby-vision"

    .line 28
    .line 29
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v11

    .line 33
    if-eqz v11, :cond_4

    .line 34
    .line 35
    invoke-static {p1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    const/16 v10, 0x200

    .line 50
    .line 51
    if-eq p1, v10, :cond_2

    .line 52
    .line 53
    if-eq p1, v6, :cond_2

    .line 54
    .line 55
    if-ne p1, v5, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/16 v10, 0x400

    .line 59
    .line 60
    if-ne p1, v10, :cond_3

    .line 61
    .line 62
    move-object v10, v4

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    :goto_0
    move-object v10, v3

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v10, v2

    .line 67
    :cond_4
    :goto_1
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    sparse-switch p1, :sswitch_data_0

    .line 72
    .line 73
    .line 74
    :goto_2
    move v5, v8

    .line 75
    goto :goto_3

    .line 76
    :sswitch_0
    const-string p1, "video/x-vnd.on2.vp9"

    .line 77
    .line 78
    invoke-virtual {v10, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    const/4 v5, 0x6

    .line 86
    goto :goto_3

    .line 87
    :sswitch_1
    const-string p1, "video/x-vnd.on2.vp8"

    .line 88
    .line 89
    invoke-virtual {v10, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_6

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_6
    const/4 v5, 0x5

    .line 97
    goto :goto_3

    .line 98
    :sswitch_2
    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_7

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_7
    move v5, v1

    .line 106
    goto :goto_3

    .line 107
    :sswitch_3
    const-string p1, "video/mp4v-es"

    .line 108
    .line 109
    invoke-virtual {v10, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_8

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_8
    move v5, v0

    .line 117
    goto :goto_3

    .line 118
    :sswitch_4
    invoke-virtual {v10, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_b

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :sswitch_5
    invoke-virtual {v10, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-nez p1, :cond_9

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_9
    move v5, v6

    .line 133
    goto :goto_3

    .line 134
    :sswitch_6
    const-string p1, "video/3gpp"

    .line 135
    .line 136
    invoke-virtual {v10, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_a

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_a
    const/4 v5, 0x0

    .line 144
    :cond_b
    :goto_3
    packed-switch v5, :pswitch_data_0

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :pswitch_0
    mul-int/2addr v7, v9

    .line 149
    mul-int/2addr v7, v0

    .line 150
    div-int/lit8 v7, v7, 0x8

    .line 151
    .line 152
    return v7

    .line 153
    :pswitch_1
    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 154
    .line 155
    const-string v0, "BRAVIA 4K 2015"

    .line 156
    .line 157
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_d

    .line 162
    .line 163
    const-string v0, "Amazon"

    .line 164
    .line 165
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_c

    .line 172
    .line 173
    const-string v0, "KFSOWI"

    .line 174
    .line 175
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_d

    .line 180
    .line 181
    const-string v0, "AFTS"

    .line 182
    .line 183
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_c

    .line 188
    .line 189
    iget-boolean p0, p0, LO3/r;->f:Z

    .line 190
    .line 191
    if-eqz p0, :cond_c

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_c
    const/16 p0, 0x10

    .line 195
    .line 196
    invoke-static {v7, p0}, LC3/d0;->g(II)I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    invoke-static {v9, p0}, LC3/d0;->g(II)I

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    mul-int/2addr p0, p1

    .line 205
    mul-int/lit16 p0, p0, 0x300

    .line 206
    .line 207
    div-int/2addr p0, v1

    .line 208
    return p0

    .line 209
    :pswitch_2
    mul-int/2addr v7, v9

    .line 210
    mul-int/2addr v7, v0

    .line 211
    div-int/2addr v7, v1

    .line 212
    const/high16 p0, 0x200000

    .line 213
    .line 214
    invoke-static {p0, v7}, Ljava/lang/Math;->max(II)I

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    return p0

    .line 219
    :pswitch_3
    mul-int/2addr v7, v9

    .line 220
    mul-int/2addr v7, v0

    .line 221
    div-int/2addr v7, v1

    .line 222
    return v7

    .line 223
    :cond_d
    :goto_4
    return v8

    .line 224
    nop

    .line 225
    :sswitch_data_0
    .sparse-switch
        -0x63306f58 -> :sswitch_6
        -0x631b55f6 -> :sswitch_5
        -0x63185e82 -> :sswitch_4
        0x46cdc642 -> :sswitch_3
        0x4f62373a -> :sswitch_2
        0x5f50bed8 -> :sswitch_1
        0x5f50bed9 -> :sswitch_0
    .end sparse-switch

    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_3
        :pswitch_0
    .end packed-switch
.end method

.method public static C0(Landroid/content/Context;LI/W;Lz3/r;ZZ)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    iget-object v0, p2, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string v1, "video/dolby-vision"

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-static {p0}, LX3/i$b;->a(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_2

    .line 21
    .line 22
    invoke-static {p2}, LO3/y;->c(Lz3/r;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {p0, p3, p4}, LO3/y;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_2
    invoke-static {p1, p2, p3, p4}, LO3/y;->g(LI/W;Lz3/r;ZZ)LUf/l0;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static D0(LO3/r;Lz3/r;)I
    .locals 4

    .line 1
    iget v0, p1, Lz3/r;->p:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget-object p0, p1, Lz3/r;->r:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_0
    if-ge v1, v0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, [B

    .line 21
    .line 22
    array-length v3, v3

    .line 23
    add-int/2addr v2, v3

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget p0, p1, Lz3/r;->p:I

    .line 28
    .line 29
    add-int/2addr p0, v2

    .line 30
    return p0

    .line 31
    :cond_1
    invoke-static {p0, p1}, LX3/i;->B0(LO3/r;Lz3/r;)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method


# virtual methods
.method public final B(LO3/r;Lz3/r;Lz3/r;Z)LI3/f;
    .locals 11

    .line 1
    invoke-virtual {p1, p2, p3}, LO3/r;->b(Lz3/r;Lz3/r;)LI3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LX3/i;->v1:LX3/i$d;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget v2, p3, Lz3/r;->v:I

    .line 11
    .line 12
    iget v3, v1, LX3/i$d;->a:I

    .line 13
    .line 14
    iget v4, v0, LI3/f;->e:I

    .line 15
    .line 16
    if-gt v2, v3, :cond_0

    .line 17
    .line 18
    iget v2, p3, Lz3/r;->w:I

    .line 19
    .line 20
    iget v3, v1, LX3/i$d;->b:I

    .line 21
    .line 22
    if-le v2, v3, :cond_1

    .line 23
    .line 24
    :cond_0
    or-int/lit16 v4, v4, 0x100

    .line 25
    .line 26
    :cond_1
    invoke-static {p1, p3}, LX3/i;->D0(LO3/r;Lz3/r;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget v1, v1, LX3/i$d;->c:I

    .line 31
    .line 32
    if-le v2, v1, :cond_2

    .line 33
    .line 34
    or-int/lit8 v4, v4, 0x40

    .line 35
    .line 36
    :cond_2
    iget p0, p0, LX3/i;->H1:I

    .line 37
    .line 38
    const/high16 v1, -0x80000000

    .line 39
    .line 40
    if-ne p0, v1, :cond_3

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v1, 0x1f

    .line 46
    .line 47
    if-ge p0, v1, :cond_7

    .line 48
    .line 49
    const/16 v1, 0x1e

    .line 50
    .line 51
    if-ne p0, v1, :cond_4

    .line 52
    .line 53
    sget-object p0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 54
    .line 55
    const-string v1, "MiTV"

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-nez p0, :cond_4

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    iget p0, p2, Lz3/r;->z:F

    .line 65
    .line 66
    const/high16 v1, -0x40800000    # -1.0f

    .line 67
    .line 68
    cmpl-float v2, p0, v1

    .line 69
    .line 70
    if-eqz v2, :cond_7

    .line 71
    .line 72
    iget v2, p3, Lz3/r;->z:F

    .line 73
    .line 74
    cmpl-float v1, v2, v1

    .line 75
    .line 76
    if-nez v1, :cond_5

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    iget-boolean v1, p1, LO3/r;->f:Z

    .line 80
    .line 81
    if-eqz v1, :cond_6

    .line 82
    .line 83
    if-eqz p4, :cond_6

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_6
    invoke-static {v2, p0}, Ljava/lang/Math;->max(FF)F

    .line 87
    .line 88
    .line 89
    move-result p4

    .line 90
    invoke-static {v2, p0}, Ljava/lang/Math;->min(FF)F

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    div-float/2addr p4, p0

    .line 95
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    int-to-float p0, p0

    .line 100
    sub-float/2addr p4, p0

    .line 101
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    const p4, 0x3c23d70a    # 0.01f

    .line 106
    .line 107
    .line 108
    cmpl-float p0, p0, p4

    .line 109
    .line 110
    if-lez p0, :cond_7

    .line 111
    .line 112
    const/high16 p0, 0x10000

    .line 113
    .line 114
    or-int/2addr v4, p0

    .line 115
    :cond_7
    :goto_0
    move v10, v4

    .line 116
    new-instance v5, LI3/f;

    .line 117
    .line 118
    if-eqz v10, :cond_8

    .line 119
    .line 120
    const/4 p0, 0x0

    .line 121
    :goto_1
    move v9, p0

    .line 122
    goto :goto_2

    .line 123
    :cond_8
    iget p0, v0, LI3/f;->d:I

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :goto_2
    iget-object v6, p1, LO3/r;->a:Ljava/lang/String;

    .line 127
    .line 128
    move-object v7, p2

    .line 129
    move-object v8, p3

    .line 130
    invoke-direct/range {v5 .. v10}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 131
    .line 132
    .line 133
    return-object v5
.end method

.method public final C(Ljava/lang/IllegalStateException;LO3/r;)LO3/q;
    .locals 1

    .line 1
    new-instance v0, LX3/g;

    .line 2
    .line 3
    iget-object p0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, LO3/q;-><init>(Ljava/lang/IllegalStateException;LO3/r;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/Surface;->isValid()Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object v0
.end method

.method public final E0(LO3/r;)Landroid/view/Surface;
    .locals 5

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LX3/J;->c()Landroid/view/Surface;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v1, 0x23

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-lt v0, v1, :cond_2

    .line 21
    .line 22
    iget-boolean v0, p1, LO3/r;->h:Z

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    return-object v2

    .line 27
    :cond_2
    invoke-virtual {p0, p1}, LX3/i;->M0(LO3/r;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LX3/i;->D1:LX3/j;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    iget-boolean v1, v0, LX3/j;->a:Z

    .line 39
    .line 40
    iget-boolean v3, p1, LO3/r;->f:Z

    .line 41
    .line 42
    if-eq v1, v3, :cond_3

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0}, LX3/j;->release()V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, LX3/i;->D1:LX3/j;

    .line 50
    .line 51
    :cond_3
    iget-object v0, p0, LX3/i;->D1:LX3/j;

    .line 52
    .line 53
    if-nez v0, :cond_b

    .line 54
    .line 55
    iget-boolean p1, p1, LO3/r;->f:Z

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    const/4 v1, 0x0

    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-static {}, LX3/j;->a()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    move v2, v1

    .line 69
    goto :goto_1

    .line 70
    :cond_5
    sget v2, LX3/j;->d:I

    .line 71
    .line 72
    :goto_0
    move v2, v0

    .line 73
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 74
    .line 75
    .line 76
    new-instance v2, LX3/j$a;

    .line 77
    .line 78
    const-string v3, "ExoPlayer:PlaceholderSurface"

    .line 79
    .line 80
    invoke-direct {v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    sget p1, LX3/j;->d:I

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_6
    move p1, v1

    .line 89
    :goto_2
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 90
    .line 91
    .line 92
    new-instance v3, Landroid/os/Handler;

    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-direct {v3, v4, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 99
    .line 100
    .line 101
    iput-object v3, v2, LX3/j$a;->b:Landroid/os/Handler;

    .line 102
    .line 103
    new-instance v4, LC3/q;

    .line 104
    .line 105
    invoke-direct {v4, v3}, LC3/q;-><init>(Landroid/os/Handler;)V

    .line 106
    .line 107
    .line 108
    iput-object v4, v2, LX3/j$a;->a:LC3/q;

    .line 109
    .line 110
    monitor-enter v2

    .line 111
    :try_start_0
    iget-object v3, v2, LX3/j$a;->b:Landroid/os/Handler;

    .line 112
    .line 113
    invoke-virtual {v3, v0, p1, v1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 118
    .line 119
    .line 120
    :goto_3
    iget-object p1, v2, LX3/j$a;->e:LX3/j;

    .line 121
    .line 122
    if-nez p1, :cond_7

    .line 123
    .line 124
    iget-object p1, v2, LX3/j$a;->d:Ljava/lang/RuntimeException;

    .line 125
    .line 126
    if-nez p1, :cond_7

    .line 127
    .line 128
    iget-object p1, v2, LX3/j$a;->c:Ljava/lang/Error;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    .line 130
    if-nez p1, :cond_7

    .line 131
    .line 132
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :catchall_0
    move-exception p0

    .line 137
    goto :goto_4

    .line 138
    :catch_0
    move v1, v0

    .line 139
    goto :goto_3

    .line 140
    :cond_7
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 148
    .line 149
    .line 150
    :cond_8
    iget-object p1, v2, LX3/j$a;->d:Ljava/lang/RuntimeException;

    .line 151
    .line 152
    if-nez p1, :cond_a

    .line 153
    .line 154
    iget-object p1, v2, LX3/j$a;->c:Ljava/lang/Error;

    .line 155
    .line 156
    if-nez p1, :cond_9

    .line 157
    .line 158
    iget-object p1, v2, LX3/j$a;->e:LX3/j;

    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    iput-object p1, p0, LX3/i;->D1:LX3/j;

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_9
    throw p1

    .line 167
    :cond_a
    throw p1

    .line 168
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 169
    throw p0

    .line 170
    :cond_b
    :goto_5
    iget-object p0, p0, LX3/i;->D1:LX3/j;

    .line 171
    .line 172
    return-object p0
.end method

.method public final F0(LO3/r;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_3

    .line 14
    .line 15
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v1, 0x23

    .line 18
    .line 19
    if-lt v0, v1, :cond_1

    .line 20
    .line 21
    iget-boolean v0, p1, LO3/r;->h:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p0, p1}, LX3/i;->M0(LO3/r;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return p0

    .line 35
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 36
    return p0
.end method

.method public final G0(LH3/f;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    const/high16 v0, 0x20000000

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LH3/a;->e(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-wide v0, p0, LX3/i;->a2:J

    .line 17
    .line 18
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    cmp-long v2, v0, v2

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-wide v2, p1, LH3/f;->f:J

    .line 29
    .line 30
    iget-object p0, p0, LO3/u;->a1:LO3/u$c;

    .line 31
    .line 32
    iget-wide p0, p0, LO3/u$c;->c:J

    .line 33
    .line 34
    sub-long/2addr v2, p0

    .line 35
    sub-long/2addr v0, v2

    .line 36
    const-wide/32 p0, 0x186a0

    .line 37
    .line 38
    .line 39
    cmp-long p0, v0, p0

    .line 40
    .line 41
    if-gtz p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 47
    return p0
.end method

.method public final H0()V
    .locals 8

    .line 1
    iget v0, p0, LX3/i;->J1:I

    .line 2
    .line 3
    if-lez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-wide v2, p0, LX3/i;->I1:J

    .line 15
    .line 16
    sub-long v2, v0, v2

    .line 17
    .line 18
    iget v4, p0, LX3/i;->J1:I

    .line 19
    .line 20
    iget-object v5, p0, LX3/i;->m1:LX3/I;

    .line 21
    .line 22
    iget-object v6, v5, LX3/I;->a:Landroid/os/Handler;

    .line 23
    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    new-instance v7, LX3/D;

    .line 27
    .line 28
    invoke-direct {v7, v4, v2, v3, v5}, LX3/D;-><init>(IJLX3/I;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    const/4 v2, 0x0

    .line 35
    iput v2, p0, LX3/i;->J1:I

    .line 36
    .line 37
    iput-wide v0, p0, LX3/i;->I1:J

    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final I0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LX3/i;->V1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    new-instance v1, LX3/i$e;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0}, LX3/i$e;-><init>(LX3/i;LO3/o;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LX3/i;->X1:LX3/i$e;

    .line 17
    .line 18
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v1, 0x21

    .line 21
    .line 22
    if-lt p0, v1, :cond_2

    .line 23
    .line 24
    new-instance p0, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "tunnel-peek"

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-virtual {p0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, p0}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method public final J0(LO3/o;IJ)V
    .locals 3

    .line 1
    const-string v0, "releaseOutputBuffer"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p2, p3, p4}, LO3/o;->k(IJ)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 13
    .line 14
    iget p2, p1, LI3/e;->e:I

    .line 15
    .line 16
    const/4 p3, 0x1

    .line 17
    add-int/2addr p2, p3

    .line 18
    iput p2, p1, LI3/e;->e:I

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput p1, p0, LX3/i;->K1:I

    .line 22
    .line 23
    iget-object p2, p0, LX3/i;->y1:LX3/J;

    .line 24
    .line 25
    if-nez p2, :cond_3

    .line 26
    .line 27
    iget-object p2, p0, LX3/i;->S1:Lz3/W;

    .line 28
    .line 29
    sget-object p4, Lz3/W;->d:Lz3/W;

    .line 30
    .line 31
    invoke-virtual {p2, p4}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p4

    .line 35
    iget-object v0, p0, LX3/i;->m1:LX3/I;

    .line 36
    .line 37
    if-nez p4, :cond_0

    .line 38
    .line 39
    iget-object p4, p0, LX3/i;->T1:Lz3/W;

    .line 40
    .line 41
    invoke-virtual {p2, p4}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p4

    .line 45
    if-nez p4, :cond_0

    .line 46
    .line 47
    iput-object p2, p0, LX3/i;->T1:Lz3/W;

    .line 48
    .line 49
    invoke-virtual {v0, p2}, LX3/I;->a(Lz3/W;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object p2, p0, LX3/i;->p1:LX3/o;

    .line 53
    .line 54
    iget p4, p2, LX3/o;->e:I

    .line 55
    .line 56
    const/4 v1, 0x3

    .line 57
    if-eq p4, v1, :cond_1

    .line 58
    .line 59
    move p1, p3

    .line 60
    :cond_1
    iput v1, p2, LX3/o;->e:I

    .line 61
    .line 62
    iget-object p4, p2, LX3/o;->l:LC3/Q;

    .line 63
    .line 64
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v1

    .line 75
    iput-wide v1, p2, LX3/o;->g:J

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-object p1, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 80
    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object p2, v0, LX3/I;->a:Landroid/os/Handler;

    .line 84
    .line 85
    if-eqz p2, :cond_2

    .line 86
    .line 87
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 88
    .line 89
    .line 90
    move-result-wide v1

    .line 91
    new-instance p4, LX3/A;

    .line 92
    .line 93
    invoke-direct {p4, v0, p1, v1, v2}, LX3/A;-><init>(LX3/I;Ljava/lang/Object;J)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, p4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    iput-boolean p3, p0, LX3/i;->F1:Z

    .line 100
    .line 101
    :cond_3
    return-void
.end method

.method public final K(LH3/f;)I
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LX3/i;->M1:LI3/z0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-boolean v0, p0, LX3/i;->V1:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :goto_0
    iget-wide v0, p1, LH3/f;->f:J

    .line 17
    .line 18
    iget-wide v2, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 19
    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    if-gez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LX3/i;->G0(LH3/f;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    const/16 p0, 0x20

    .line 31
    .line 32
    return p0

    .line 33
    :cond_1
    iget-object p0, p0, LO3/u;->q0:Lz3/r;

    .line 34
    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    iget p0, p0, Lz3/r;->f:I

    .line 38
    .line 39
    and-int/lit16 p0, p0, 0x4000

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    const/4 p0, 0x4

    .line 44
    return p0

    .line 45
    :cond_2
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method public final K0(Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Landroid/view/Surface;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Landroid/view/Surface;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v3, "setOutput() output: "

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 29
    .line 30
    iget-object v2, p0, LX3/i;->m1:LX3/I;

    .line 31
    .line 32
    if-eq p1, v0, :cond_a

    .line 33
    .line 34
    const-string p1, "setOutput() updating surface display"

    .line 35
    .line 36
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 40
    .line 41
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 42
    .line 43
    iget-object v3, p0, LX3/i;->p1:LX3/o;

    .line 44
    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {v3, v0}, LX3/o;->g(Landroid/view/Surface;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    const/4 p1, 0x0

    .line 51
    iput-boolean p1, p0, LX3/i;->F1:Z

    .line 52
    .line 53
    iget p1, p0, Landroidx/media3/exoplayer/a;->h:I

    .line 54
    .line 55
    iget-object v4, p0, LO3/u;->p0:LO3/o;

    .line 56
    .line 57
    new-instance v5, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v6, "setOutput() state: "

    .line 60
    .line 61
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v6, " codec: "

    .line 68
    .line 69
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-static {v5}, LC3/x;->b(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    if-eqz v4, :cond_5

    .line 83
    .line 84
    iget-object v5, p0, LX3/i;->y1:LX3/J;

    .line 85
    .line 86
    if-nez v5, :cond_5

    .line 87
    .line 88
    iget-object v5, p0, LO3/u;->w0:LO3/r;

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v5}, LX3/i;->F0(LO3/r;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_4

    .line 98
    .line 99
    iget-boolean v6, p0, LX3/i;->w1:Z

    .line 100
    .line 101
    if-nez v6, :cond_4

    .line 102
    .line 103
    invoke-virtual {p0, v5}, LX3/i;->E0(LO3/r;)Landroid/view/Surface;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-eqz v5, :cond_2

    .line 108
    .line 109
    new-instance v6, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v7, "setOutputSurfaceV23() codec: "

    .line 112
    .line 113
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v7, " surface: "

    .line 120
    .line 121
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-static {v6}, LC3/x;->b(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v4, v5}, LO3/o;->i(Landroid/view/Surface;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_2
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 139
    .line 140
    const/16 v6, 0x23

    .line 141
    .line 142
    if-lt v5, v6, :cond_3

    .line 143
    .line 144
    invoke-interface {v4}, LO3/o;->g()V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 149
    .line 150
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw p0

    .line 154
    :cond_4
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, LO3/u;->T()V

    .line 158
    .line 159
    .line 160
    :cond_5
    :goto_1
    if-eqz v0, :cond_6

    .line 161
    .line 162
    iget-object v0, p0, LX3/i;->T1:Lz3/W;

    .line 163
    .line 164
    if-eqz v0, :cond_7

    .line 165
    .line 166
    invoke-virtual {v2, v0}, LX3/I;->a(Lz3/W;)V

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    iput-object v1, p0, LX3/i;->T1:Lz3/W;

    .line 171
    .line 172
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 173
    .line 174
    if-eqz v0, :cond_7

    .line 175
    .line 176
    invoke-interface {v0}, LX3/J;->o()V

    .line 177
    .line 178
    .line 179
    :cond_7
    :goto_2
    const/4 v0, 0x2

    .line 180
    if-ne p1, v0, :cond_9

    .line 181
    .line 182
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 183
    .line 184
    const/4 v0, 0x1

    .line 185
    if-eqz p1, :cond_8

    .line 186
    .line 187
    invoke-interface {p1, v0}, LX3/J;->v(Z)V

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_8
    invoke-virtual {v3, v0}, LX3/o;->c(Z)V

    .line 192
    .line 193
    .line 194
    :cond_9
    :goto_3
    invoke-virtual {p0}, LX3/i;->I0()V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_a
    if-eqz v0, :cond_c

    .line 199
    .line 200
    iget-object p1, p0, LX3/i;->T1:Lz3/W;

    .line 201
    .line 202
    if-eqz p1, :cond_b

    .line 203
    .line 204
    invoke-virtual {v2, p1}, LX3/I;->a(Lz3/W;)V

    .line 205
    .line 206
    .line 207
    :cond_b
    iget-object p1, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 208
    .line 209
    if-eqz p1, :cond_c

    .line 210
    .line 211
    iget-boolean p0, p0, LX3/i;->F1:Z

    .line 212
    .line 213
    if-eqz p0, :cond_c

    .line 214
    .line 215
    iget-object p0, v2, LX3/I;->a:Landroid/os/Handler;

    .line 216
    .line 217
    if-eqz p0, :cond_c

    .line 218
    .line 219
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 220
    .line 221
    .line 222
    move-result-wide v0

    .line 223
    new-instance v3, LX3/A;

    .line 224
    .line 225
    invoke-direct {v3, v2, p1, v0, v1}, LX3/A;-><init>(LX3/I;Ljava/lang/Object;J)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 229
    .line 230
    .line 231
    :cond_c
    return-void
.end method

.method public final L(FLz3/r;[Lz3/r;)F
    .locals 6

    .line 1
    array-length v0, p3

    .line 2
    const/high16 v1, -0x40800000    # -1.0f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 7
    .line 8
    aget-object v4, p3, v2

    .line 9
    .line 10
    iget v4, v4, Lz3/r;->z:F

    .line 11
    .line 12
    cmpl-float v5, v4, v1

    .line 13
    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    cmpl-float p3, v3, v1

    .line 24
    .line 25
    if-nez p3, :cond_2

    .line 26
    .line 27
    move v3, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    mul-float/2addr v3, p1

    .line 30
    :goto_1
    iget-object p1, p0, LX3/i;->M1:LI3/z0;

    .line 31
    .line 32
    if-eqz p1, :cond_9

    .line 33
    .line 34
    iget-object p0, p0, LO3/u;->w0:LO3/r;

    .line 35
    .line 36
    if-eqz p0, :cond_9

    .line 37
    .line 38
    iget p1, p2, Lz3/r;->v:I

    .line 39
    .line 40
    iget-boolean p3, p0, LO3/r;->i:Z

    .line 41
    .line 42
    const v0, -0x800001

    .line 43
    .line 44
    .line 45
    if-nez p3, :cond_3

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_3
    iget p3, p0, LO3/r;->l:F

    .line 49
    .line 50
    cmpl-float v0, p3, v0

    .line 51
    .line 52
    iget p2, p2, Lz3/r;->w:I

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget v0, p0, LO3/r;->j:I

    .line 57
    .line 58
    if-ne v0, p1, :cond_4

    .line 59
    .line 60
    iget v0, p0, LO3/r;->k:I

    .line 61
    .line 62
    if-ne v0, p2, :cond_4

    .line 63
    .line 64
    move v0, p3

    .line 65
    goto :goto_4

    .line 66
    :cond_4
    const/high16 p3, 0x44800000    # 1024.0f

    .line 67
    .line 68
    float-to-double v4, p3

    .line 69
    invoke-virtual {p0, p1, p2, v4, v5}, LO3/r;->g(IID)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_5

    .line 74
    .line 75
    move v0, p3

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    const/4 v0, 0x0

    .line 78
    :goto_2
    sub-float v2, p3, v0

    .line 79
    .line 80
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    const/high16 v5, 0x40a00000    # 5.0f

    .line 85
    .line 86
    cmpl-float v4, v4, v5

    .line 87
    .line 88
    if-lez v4, :cond_7

    .line 89
    .line 90
    const/high16 v4, 0x40000000    # 2.0f

    .line 91
    .line 92
    div-float/2addr v2, v4

    .line 93
    add-float/2addr v2, v0

    .line 94
    float-to-double v4, v2

    .line 95
    invoke-virtual {p0, p1, p2, v4, v5}, LO3/r;->g(IID)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_6

    .line 100
    .line 101
    move v0, v2

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    move p3, v2

    .line 104
    goto :goto_2

    .line 105
    :cond_7
    :goto_3
    iput v0, p0, LO3/r;->l:F

    .line 106
    .line 107
    iput p1, p0, LO3/r;->j:I

    .line 108
    .line 109
    iput p2, p0, LO3/r;->k:I

    .line 110
    .line 111
    :goto_4
    cmpl-float p0, v3, v1

    .line 112
    .line 113
    if-eqz p0, :cond_8

    .line 114
    .line 115
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    return p0

    .line 120
    :cond_8
    return v0

    .line 121
    :cond_9
    return v3
.end method

.method public final L0(JJZZ)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, LX3/i;->l1:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, LX3/i;->Z1:J

    .line 10
    .line 11
    neg-long v0, v0

    .line 12
    sub-long/2addr p3, v0

    .line 13
    :cond_0
    const-wide/32 v0, -0x7a120

    .line 14
    .line 15
    .line 16
    cmp-long p1, p1, v0

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    if-gez p1, :cond_5

    .line 20
    .line 21
    if-nez p5, :cond_5

    .line 22
    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-wide v0, p0, Landroidx/media3/exoplayer/a;->l:J

    .line 29
    .line 30
    sub-long v0, p3, v0

    .line 31
    .line 32
    invoke-interface {p1, v0, v1}, LR3/J;->skipData(J)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iput-wide p3, p0, LX3/i;->N1:J

    .line 40
    .line 41
    iget-object p3, p0, LX3/i;->u1:Ljava/util/PriorityQueue;

    .line 42
    .line 43
    const/4 p4, 0x1

    .line 44
    if-eqz p6, :cond_2

    .line 45
    .line 46
    iget-object p5, p0, LO3/u;->Z0:LI3/e;

    .line 47
    .line 48
    iget p6, p5, LI3/e;->d:I

    .line 49
    .line 50
    add-int/2addr p6, p1

    .line 51
    iput p6, p5, LI3/e;->d:I

    .line 52
    .line 53
    iget p1, p5, LI3/e;->f:I

    .line 54
    .line 55
    iget v0, p0, LX3/i;->L1:I

    .line 56
    .line 57
    add-int/2addr p1, v0

    .line 58
    iput p1, p5, LI3/e;->f:I

    .line 59
    .line 60
    invoke-virtual {p3}, Ljava/util/PriorityQueue;->size()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    add-int/2addr p1, p6

    .line 65
    iput p1, p5, LI3/e;->d:I

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object p5, p0, LO3/u;->Z0:LI3/e;

    .line 69
    .line 70
    iget p6, p5, LI3/e;->j:I

    .line 71
    .line 72
    add-int/2addr p6, p4

    .line 73
    iput p6, p5, LI3/e;->j:I

    .line 74
    .line 75
    invoke-virtual {p3}, Ljava/util/PriorityQueue;->size()I

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    add-int/2addr p3, p1

    .line 80
    iget p1, p0, LX3/i;->L1:I

    .line 81
    .line 82
    invoke-virtual {p0, p3, p1}, LX3/i;->O0(II)V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {p0}, LO3/u;->I()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, LO3/u;->T()V

    .line 92
    .line 93
    .line 94
    :cond_3
    iget-object p0, p0, LX3/i;->y1:LX3/J;

    .line 95
    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-interface {p0, p2}, LX3/J;->q(Z)V

    .line 99
    .line 100
    .line 101
    :cond_4
    return p4

    .line 102
    :cond_5
    :goto_1
    return p2
.end method

.method public final M(LI/W;Lz3/r;Z)Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LX3/i;->V1:Z

    .line 2
    .line 3
    iget-object p0, p0, LX3/i;->k1:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p0, p1, p2, p3, v0}, LX3/i;->C0(Landroid/content/Context;LI/W;Lz3/r;ZZ)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p3, LO3/y;->a:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance p3, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, LO3/w;

    .line 17
    .line 18
    invoke-direct {p1, p0, p2}, LO3/w;-><init>(Landroid/content/Context;Lz3/r;)V

    .line 19
    .line 20
    .line 21
    new-instance p0, LO3/x;

    .line 22
    .line 23
    invoke-direct {p0, p1}, LO3/x;-><init>(LO3/y$d;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p3, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 27
    .line 28
    .line 29
    return-object p3
.end method

.method public final M0(LO3/r;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LX3/i;->V1:Z

    .line 2
    .line 3
    if-nez p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p1, LO3/r;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0}, LX3/i;->A0(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    iget-boolean p0, p1, LO3/r;->f:Z

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-static {}, LX3/j;->a()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final N0(LO3/o;I)V
    .locals 1

    .line 1
    const-string v0, "skipVideoBuffer"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p2}, LO3/o;->j(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 13
    .line 14
    iget p1, p0, LI3/e;->f:I

    .line 15
    .line 16
    add-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    iput p1, p0, LI3/e;->f:I

    .line 19
    .line 20
    return-void
.end method

.method public final O0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, LO3/u;->Z0:LI3/e;

    .line 2
    .line 3
    iget v1, v0, LI3/e;->h:I

    .line 4
    .line 5
    add-int/2addr v1, p1

    .line 6
    iput v1, v0, LI3/e;->h:I

    .line 7
    .line 8
    add-int/2addr p1, p2

    .line 9
    iget p2, v0, LI3/e;->g:I

    .line 10
    .line 11
    add-int/2addr p2, p1

    .line 12
    iput p2, v0, LI3/e;->g:I

    .line 13
    .line 14
    iget p2, p0, LX3/i;->J1:I

    .line 15
    .line 16
    add-int/2addr p2, p1

    .line 17
    iput p2, p0, LX3/i;->J1:I

    .line 18
    .line 19
    iget p2, p0, LX3/i;->K1:I

    .line 20
    .line 21
    add-int/2addr p2, p1

    .line 22
    iput p2, p0, LX3/i;->K1:I

    .line 23
    .line 24
    iget p1, v0, LI3/e;->i:I

    .line 25
    .line 26
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, v0, LI3/e;->i:I

    .line 31
    .line 32
    iget p1, p0, LX3/i;->n1:I

    .line 33
    .line 34
    if-lez p1, :cond_0

    .line 35
    .line 36
    iget p2, p0, LX3/i;->J1:I

    .line 37
    .line 38
    if-lt p2, p1, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0}, LX3/i;->H0()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public final P(LO3/r;Lz3/r;Landroid/media/MediaCrypto;F)LO3/o$a;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    iget-object v4, v1, LO3/r;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, v0, Landroidx/media3/exoplayer/a;->k:[Lz3/r;

    .line 10
    .line 11
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v6, v3, Lz3/r;->v:I

    .line 15
    .line 16
    invoke-static/range {p1 .. p2}, LX3/i;->D0(LO3/r;Lz3/r;)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    array-length v8, v5

    .line 21
    const/4 v9, 0x1

    .line 22
    iget v11, v3, Lz3/r;->z:F

    .line 23
    .line 24
    iget v12, v3, Lz3/r;->v:I

    .line 25
    .line 26
    iget-object v13, v3, Lz3/r;->E:Lz3/l;

    .line 27
    .line 28
    iget v14, v3, Lz3/r;->w:I

    .line 29
    .line 30
    const/4 v15, -0x1

    .line 31
    if-ne v8, v9, :cond_1

    .line 32
    .line 33
    if-eq v7, v15, :cond_0

    .line 34
    .line 35
    invoke-static/range {p1 .. p2}, LX3/i;->B0(LO3/r;Lz3/r;)I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eq v5, v15, :cond_0

    .line 40
    .line 41
    int-to-float v7, v7

    .line 42
    const/high16 v8, 0x3fc00000    # 1.5f

    .line 43
    .line 44
    mul-float/2addr v7, v8

    .line 45
    float-to-int v7, v7

    .line 46
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    :cond_0
    new-instance v5, LX3/i$d;

    .line 51
    .line 52
    invoke-direct {v5, v6, v14, v7}, LX3/i$d;-><init>(III)V

    .line 53
    .line 54
    .line 55
    move-object/from16 v22, v13

    .line 56
    .line 57
    move v9, v14

    .line 58
    goto/16 :goto_f

    .line 59
    .line 60
    :cond_1
    array-length v8, v5

    .line 61
    move v10, v14

    .line 62
    const/4 v9, 0x0

    .line 63
    const/16 v16, 0x0

    .line 64
    .line 65
    :goto_0
    if-ge v9, v8, :cond_6

    .line 66
    .line 67
    aget-object v15, v5, v9

    .line 68
    .line 69
    move-object/from16 v18, v5

    .line 70
    .line 71
    if-eqz v13, :cond_2

    .line 72
    .line 73
    iget-object v5, v15, Lz3/r;->E:Lz3/l;

    .line 74
    .line 75
    if-nez v5, :cond_2

    .line 76
    .line 77
    invoke-virtual {v15}, Lz3/r;->a()Lz3/r$a;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    iput-object v13, v5, Lz3/r$a;->D:Lz3/l;

    .line 82
    .line 83
    new-instance v15, Lz3/r;

    .line 84
    .line 85
    invoke-direct {v15, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    invoke-virtual {v1, v3, v15}, LO3/r;->b(Lz3/r;Lz3/r;)LI3/f;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iget v5, v5, LI3/f;->d:I

    .line 93
    .line 94
    if-eqz v5, :cond_5

    .line 95
    .line 96
    iget v5, v15, Lz3/r;->w:I

    .line 97
    .line 98
    move/from16 v19, v8

    .line 99
    .line 100
    iget v8, v15, Lz3/r;->v:I

    .line 101
    .line 102
    move/from16 v20, v9

    .line 103
    .line 104
    const/4 v9, -0x1

    .line 105
    if-eq v8, v9, :cond_4

    .line 106
    .line 107
    if-ne v5, v9, :cond_3

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    const/16 v17, 0x0

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    :goto_1
    const/16 v17, 0x1

    .line 114
    .line 115
    :goto_2
    or-int v16, v16, v17

    .line 116
    .line 117
    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    invoke-static {v1, v15}, LX3/i;->D0(LO3/r;Lz3/r;)I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    move v7, v5

    .line 134
    goto :goto_3

    .line 135
    :cond_5
    move/from16 v19, v8

    .line 136
    .line 137
    move/from16 v20, v9

    .line 138
    .line 139
    const/4 v9, -0x1

    .line 140
    :goto_3
    add-int/lit8 v5, v20, 0x1

    .line 141
    .line 142
    move v15, v9

    .line 143
    move/from16 v8, v19

    .line 144
    .line 145
    move v9, v5

    .line 146
    move-object/from16 v5, v18

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_6
    if-eqz v16, :cond_12

    .line 150
    .line 151
    new-instance v5, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string v8, "Resolutions unknown. Codec max resolution: "

    .line 154
    .line 155
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v8, "x"

    .line 162
    .line 163
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    invoke-static {v5}, LC3/x;->g(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    if-le v14, v12, :cond_7

    .line 177
    .line 178
    const/4 v5, 0x1

    .line 179
    goto :goto_4

    .line 180
    :cond_7
    const/4 v5, 0x0

    .line 181
    :goto_4
    if-eqz v5, :cond_8

    .line 182
    .line 183
    move v9, v14

    .line 184
    goto :goto_5

    .line 185
    :cond_8
    move v9, v12

    .line 186
    :goto_5
    if-eqz v5, :cond_9

    .line 187
    .line 188
    move v15, v12

    .line 189
    :goto_6
    move/from16 v16, v5

    .line 190
    .line 191
    goto :goto_7

    .line 192
    :cond_9
    move v15, v14

    .line 193
    goto :goto_6

    .line 194
    :goto_7
    int-to-float v5, v15

    .line 195
    move/from16 v17, v5

    .line 196
    .line 197
    int-to-float v5, v9

    .line 198
    div-float v5, v17, v5

    .line 199
    .line 200
    sget-object v17, LX3/i;->d2:[I

    .line 201
    .line 202
    move/from16 v18, v5

    .line 203
    .line 204
    const/4 v5, 0x0

    .line 205
    :goto_8
    const/16 v2, 0x9

    .line 206
    .line 207
    const/16 v19, 0x0

    .line 208
    .line 209
    if-ge v5, v2, :cond_11

    .line 210
    .line 211
    aget v2, v17, v5

    .line 212
    .line 213
    move/from16 v20, v5

    .line 214
    .line 215
    int-to-float v5, v2

    .line 216
    mul-float v5, v5, v18

    .line 217
    .line 218
    float-to-int v5, v5

    .line 219
    if-le v2, v9, :cond_11

    .line 220
    .line 221
    if-gt v5, v15, :cond_a

    .line 222
    .line 223
    goto/16 :goto_c

    .line 224
    .line 225
    :cond_a
    move/from16 v21, v2

    .line 226
    .line 227
    if-eqz v16, :cond_b

    .line 228
    .line 229
    move v2, v5

    .line 230
    :cond_b
    if-eqz v16, :cond_c

    .line 231
    .line 232
    move/from16 v5, v21

    .line 233
    .line 234
    :cond_c
    move/from16 v21, v9

    .line 235
    .line 236
    iget-object v9, v1, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 237
    .line 238
    if-nez v9, :cond_d

    .line 239
    .line 240
    :goto_9
    move-object/from16 v22, v13

    .line 241
    .line 242
    move/from16 v23, v15

    .line 243
    .line 244
    move-object/from16 v13, v19

    .line 245
    .line 246
    goto :goto_a

    .line 247
    :cond_d
    invoke-virtual {v9}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    if-nez v9, :cond_e

    .line 252
    .line 253
    goto :goto_9

    .line 254
    :cond_e
    move-object/from16 v22, v9

    .line 255
    .line 256
    invoke-virtual/range {v22 .. v22}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getWidthAlignment()I

    .line 257
    .line 258
    .line 259
    move-result v9

    .line 260
    move/from16 v23, v15

    .line 261
    .line 262
    invoke-virtual/range {v22 .. v22}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getHeightAlignment()I

    .line 263
    .line 264
    .line 265
    move-result v15

    .line 266
    move-object/from16 v22, v13

    .line 267
    .line 268
    new-instance v13, Landroid/graphics/Point;

    .line 269
    .line 270
    invoke-static {v2, v9}, LC3/d0;->g(II)I

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    mul-int/2addr v2, v9

    .line 275
    invoke-static {v5, v15}, LC3/d0;->g(II)I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    mul-int/2addr v5, v15

    .line 280
    invoke-direct {v13, v2, v5}, Landroid/graphics/Point;-><init>(II)V

    .line 281
    .line 282
    .line 283
    :goto_a
    if-eqz v13, :cond_f

    .line 284
    .line 285
    iget v2, v13, Landroid/graphics/Point;->x:I

    .line 286
    .line 287
    iget v5, v13, Landroid/graphics/Point;->y:I

    .line 288
    .line 289
    move-object v15, v13

    .line 290
    move v9, v14

    .line 291
    float-to-double v13, v11

    .line 292
    invoke-virtual {v1, v2, v5, v13, v14}, LO3/r;->g(IID)Z

    .line 293
    .line 294
    .line 295
    move-result v2

    .line 296
    if-eqz v2, :cond_10

    .line 297
    .line 298
    goto :goto_d

    .line 299
    :cond_f
    move v9, v14

    .line 300
    :cond_10
    add-int/lit8 v5, v20, 0x1

    .line 301
    .line 302
    move v14, v9

    .line 303
    move/from16 v9, v21

    .line 304
    .line 305
    move-object/from16 v13, v22

    .line 306
    .line 307
    move/from16 v15, v23

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :goto_b
    move-object/from16 v15, v19

    .line 311
    .line 312
    goto :goto_d

    .line 313
    :cond_11
    :goto_c
    move-object/from16 v22, v13

    .line 314
    .line 315
    move v9, v14

    .line 316
    goto :goto_b

    .line 317
    :goto_d
    if-eqz v15, :cond_13

    .line 318
    .line 319
    iget v2, v15, Landroid/graphics/Point;->x:I

    .line 320
    .line 321
    invoke-static {v6, v2}, Ljava/lang/Math;->max(II)I

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    iget v2, v15, Landroid/graphics/Point;->y:I

    .line 326
    .line 327
    invoke-static {v10, v2}, Ljava/lang/Math;->max(II)I

    .line 328
    .line 329
    .line 330
    move-result v10

    .line 331
    invoke-virtual {v3}, Lz3/r;->a()Lz3/r$a;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    iput v6, v2, Lz3/r$a;->u:I

    .line 336
    .line 337
    iput v10, v2, Lz3/r$a;->v:I

    .line 338
    .line 339
    new-instance v5, Lz3/r;

    .line 340
    .line 341
    invoke-direct {v5, v2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 342
    .line 343
    .line 344
    invoke-static {v1, v5}, LX3/i;->B0(LO3/r;Lz3/r;)I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    new-instance v2, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    const-string v5, "Codec max resolution adjusted to: "

    .line 355
    .line 356
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    goto :goto_e

    .line 376
    :cond_12
    move-object/from16 v22, v13

    .line 377
    .line 378
    move v9, v14

    .line 379
    :cond_13
    :goto_e
    new-instance v5, LX3/i$d;

    .line 380
    .line 381
    invoke-direct {v5, v6, v10, v7}, LX3/i$d;-><init>(III)V

    .line 382
    .line 383
    .line 384
    :goto_f
    iput-object v5, v0, LX3/i;->v1:LX3/i$d;

    .line 385
    .line 386
    iget-boolean v2, v0, LX3/i;->V1:Z

    .line 387
    .line 388
    if-eqz v2, :cond_14

    .line 389
    .line 390
    iget v2, v0, LX3/i;->W1:I

    .line 391
    .line 392
    goto :goto_10

    .line 393
    :cond_14
    const/4 v2, 0x0

    .line 394
    :goto_10
    new-instance v6, Landroid/media/MediaFormat;

    .line 395
    .line 396
    invoke-direct {v6}, Landroid/media/MediaFormat;-><init>()V

    .line 397
    .line 398
    .line 399
    const-string v7, "mime"

    .line 400
    .line 401
    invoke-virtual {v6, v7, v4}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    const-string v4, "width"

    .line 405
    .line 406
    invoke-virtual {v6, v4, v12}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 407
    .line 408
    .line 409
    const-string v4, "height"

    .line 410
    .line 411
    invoke-virtual {v6, v4, v9}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 412
    .line 413
    .line 414
    iget-object v4, v3, Lz3/r;->r:Ljava/util/List;

    .line 415
    .line 416
    invoke-static {v6, v4}, LC3/A;->b(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 417
    .line 418
    .line 419
    const/high16 v4, -0x40800000    # -1.0f

    .line 420
    .line 421
    cmpl-float v7, v11, v4

    .line 422
    .line 423
    if-eqz v7, :cond_15

    .line 424
    .line 425
    const-string v7, "frame-rate"

    .line 426
    .line 427
    invoke-virtual {v6, v7, v11}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 428
    .line 429
    .line 430
    :cond_15
    const-string v7, "rotation-degrees"

    .line 431
    .line 432
    iget v8, v3, Lz3/r;->A:I

    .line 433
    .line 434
    invoke-static {v6, v7, v8}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 435
    .line 436
    .line 437
    if-eqz v22, :cond_16

    .line 438
    .line 439
    const-string v7, "color-transfer"

    .line 440
    .line 441
    move-object/from16 v8, v22

    .line 442
    .line 443
    iget v9, v8, Lz3/l;->c:I

    .line 444
    .line 445
    invoke-static {v6, v7, v9}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 446
    .line 447
    .line 448
    const-string v7, "color-standard"

    .line 449
    .line 450
    iget v9, v8, Lz3/l;->a:I

    .line 451
    .line 452
    invoke-static {v6, v7, v9}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 453
    .line 454
    .line 455
    const-string v7, "color-range"

    .line 456
    .line 457
    iget v9, v8, Lz3/l;->b:I

    .line 458
    .line 459
    invoke-static {v6, v7, v9}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 460
    .line 461
    .line 462
    iget-object v7, v8, Lz3/l;->d:[B

    .line 463
    .line 464
    if-eqz v7, :cond_16

    .line 465
    .line 466
    invoke-static {v7}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 467
    .line 468
    .line 469
    move-result-object v7

    .line 470
    const-string v8, "hdr-static-info"

    .line 471
    .line 472
    invoke-virtual {v6, v8, v7}, Landroid/media/MediaFormat;->setByteBuffer(Ljava/lang/String;Ljava/nio/ByteBuffer;)V

    .line 473
    .line 474
    .line 475
    :cond_16
    const-string v7, "video/dolby-vision"

    .line 476
    .line 477
    iget-object v8, v3, Lz3/r;->o:Ljava/lang/String;

    .line 478
    .line 479
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v7

    .line 483
    if-eqz v7, :cond_17

    .line 484
    .line 485
    invoke-static {v3}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 486
    .line 487
    .line 488
    move-result-object v7

    .line 489
    if-eqz v7, :cond_17

    .line 490
    .line 491
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 492
    .line 493
    check-cast v7, Ljava/lang/Integer;

    .line 494
    .line 495
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 496
    .line 497
    .line 498
    move-result v7

    .line 499
    const-string v8, "profile"

    .line 500
    .line 501
    invoke-static {v6, v8, v7}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 502
    .line 503
    .line 504
    :cond_17
    iget v7, v5, LX3/i$d;->a:I

    .line 505
    .line 506
    const-string v8, "max-width"

    .line 507
    .line 508
    invoke-virtual {v6, v8, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 509
    .line 510
    .line 511
    const-string v7, "max-height"

    .line 512
    .line 513
    iget v8, v5, LX3/i$d;->b:I

    .line 514
    .line 515
    invoke-virtual {v6, v7, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 516
    .line 517
    .line 518
    const-string v7, "max-input-size"

    .line 519
    .line 520
    iget v5, v5, LX3/i$d;->c:I

    .line 521
    .line 522
    invoke-static {v6, v7, v5}, LC3/A;->a(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 523
    .line 524
    .line 525
    const-string v5, "priority"

    .line 526
    .line 527
    const/4 v7, 0x0

    .line 528
    invoke-virtual {v6, v5, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 529
    .line 530
    .line 531
    cmpl-float v4, p4, v4

    .line 532
    .line 533
    if-eqz v4, :cond_18

    .line 534
    .line 535
    const-string v4, "operating-rate"

    .line 536
    .line 537
    move/from16 v5, p4

    .line 538
    .line 539
    invoke-virtual {v6, v4, v5}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 540
    .line 541
    .line 542
    :cond_18
    iget-boolean v4, v0, LX3/i;->o1:Z

    .line 543
    .line 544
    if-eqz v4, :cond_19

    .line 545
    .line 546
    const-string v4, "no-post-process"

    .line 547
    .line 548
    const/4 v5, 0x1

    .line 549
    invoke-virtual {v6, v4, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 550
    .line 551
    .line 552
    const-string v4, "auto-frc"

    .line 553
    .line 554
    const/4 v7, 0x0

    .line 555
    invoke-virtual {v6, v4, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 556
    .line 557
    .line 558
    goto :goto_11

    .line 559
    :cond_19
    const/4 v5, 0x1

    .line 560
    :goto_11
    if-eqz v2, :cond_1a

    .line 561
    .line 562
    const-string v4, "tunneled-playback"

    .line 563
    .line 564
    invoke-virtual {v6, v4, v5}, Landroid/media/MediaFormat;->setFeatureEnabled(Ljava/lang/String;Z)V

    .line 565
    .line 566
    .line 567
    const-string v4, "audio-session-id"

    .line 568
    .line 569
    invoke-virtual {v6, v4, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 570
    .line 571
    .line 572
    :cond_1a
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 573
    .line 574
    const/16 v4, 0x23

    .line 575
    .line 576
    if-lt v2, v4, :cond_1b

    .line 577
    .line 578
    iget v2, v0, LX3/i;->U1:I

    .line 579
    .line 580
    neg-int v2, v2

    .line 581
    const/4 v7, 0x0

    .line 582
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 583
    .line 584
    .line 585
    move-result v2

    .line 586
    const-string v4, "importance"

    .line 587
    .line 588
    invoke-virtual {v6, v4, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 589
    .line 590
    .line 591
    :cond_1b
    invoke-virtual {v0, v6}, LO3/u;->z(Landroid/media/MediaFormat;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual/range {p0 .. p1}, LX3/i;->E0(LO3/r;)Landroid/view/Surface;

    .line 595
    .line 596
    .line 597
    move-result-object v4

    .line 598
    iget-object v2, v0, LX3/i;->y1:LX3/J;

    .line 599
    .line 600
    if-eqz v2, :cond_1c

    .line 601
    .line 602
    iget-object v0, v0, LX3/i;->k1:Landroid/content/Context;

    .line 603
    .line 604
    invoke-static {v0}, LC3/d0;->J(Landroid/content/Context;)Z

    .line 605
    .line 606
    .line 607
    move-result v0

    .line 608
    if-nez v0, :cond_1c

    .line 609
    .line 610
    const-string v0, "allow-frame-drop"

    .line 611
    .line 612
    const/4 v7, 0x0

    .line 613
    invoke-virtual {v6, v0, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 614
    .line 615
    .line 616
    :cond_1c
    new-instance v0, LO3/o$a;

    .line 617
    .line 618
    move-object v2, v6

    .line 619
    const/4 v6, 0x0

    .line 620
    move-object/from16 v5, p3

    .line 621
    .line 622
    invoke-direct/range {v0 .. v6}, LO3/o$a;-><init>(LO3/r;Landroid/media/MediaFormat;Lz3/r;Landroid/view/Surface;Landroid/media/MediaCrypto;LO3/n;)V

    .line 623
    .line 624
    .line 625
    return-object v0
.end method

.method public final P0(LR3/v$b;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->M:Lz3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-wide v2, p0, LX3/i;->a2:J

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p1, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, -0x1

    .line 24
    if-ne p1, v1, :cond_1

    .line 25
    .line 26
    iput-wide v2, p0, LX3/i;->a2:J

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v1, Lz3/M$b;

    .line 30
    .line 31
    invoke-direct {v1}, Lz3/M$b;-><init>()V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v0, p1, v1, v2}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-wide v0, p1, Lz3/M$b;->d:J

    .line 40
    .line 41
    iput-wide v0, p0, LX3/i;->a2:J

    .line 42
    .line 43
    return-void
.end method

.method public final Q(LH3/f;)V
    .locals 7
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1d
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LX3/i;->x1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p1, LH3/f;->g:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x7

    .line 16
    if-lt v0, v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 40
    .line 41
    .line 42
    const/16 v6, -0x4b

    .line 43
    .line 44
    if-ne v0, v6, :cond_2

    .line 45
    .line 46
    const/16 v0, 0x3c

    .line 47
    .line 48
    if-ne v1, v0, :cond_2

    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    if-ne v2, v0, :cond_2

    .line 52
    .line 53
    const/4 v1, 0x4

    .line 54
    if-ne v3, v1, :cond_2

    .line 55
    .line 56
    if-eqz v4, :cond_1

    .line 57
    .line 58
    if-ne v4, v0, :cond_2

    .line 59
    .line 60
    :cond_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    new-array v0, v0, [B

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, LO3/u;->p0:LO3/o;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    new-instance p1, Landroid/os/Bundle;

    .line 78
    .line 79
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v1, "hdr10-plus-info"

    .line 83
    .line 84
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p0, p1}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_0
    return-void
.end method

.method public final Q0(J)V
    .locals 3

    .line 1
    iget-object v0, p0, LO3/u;->Z0:LI3/e;

    .line 2
    .line 3
    iget-wide v1, v0, LI3/e;->k:J

    .line 4
    .line 5
    add-long/2addr v1, p1

    .line 6
    iput-wide v1, v0, LI3/e;->k:J

    .line 7
    .line 8
    iget v1, v0, LI3/e;->l:I

    .line 9
    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    iput v1, v0, LI3/e;->l:I

    .line 13
    .line 14
    iget-wide v0, p0, LX3/i;->P1:J

    .line 15
    .line 16
    add-long/2addr v0, p1

    .line 17
    iput-wide v0, p0, LX3/i;->P1:J

    .line 18
    .line 19
    iget p1, p0, LX3/i;->Q1:I

    .line 20
    .line 21
    add-int/lit8 p1, p1, 0x1

    .line 22
    .line 23
    iput p1, p0, LX3/i;->Q1:I

    .line 24
    .line 25
    return-void
.end method

.method public final V(Lz3/r;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LX3/J;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 12
    .line 13
    invoke-interface {v0, p1}, LX3/J;->u(Lz3/r;)Z

    .line 14
    .line 15
    .line 16
    move-result p0
    :try_end_0
    .catch LX3/J$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return p0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const/16 v2, 0x1b58

    .line 21
    .line 22
    invoke-virtual {p0, v0, p1, v1, v2}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    throw p0

    .line 27
    :cond_0
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method public final W(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "Video codec error"

    .line 2
    .line 3
    invoke-static {v0, p1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX3/i;->m1:LX3/I;

    .line 7
    .line 8
    iget-object v0, p0, LX3/I;->a:Landroid/os/Handler;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v1, LX3/B;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2, p1}, LX3/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final X(Ljava/lang/String;JJ)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "onCodecInitialized() name: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, LX3/i;->m1:LX3/I;

    .line 19
    .line 20
    iget-object v0, v2, LX3/I;->a:Landroid/os/Handler;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    new-instance v1, LX3/z;

    .line 25
    .line 26
    move-object v3, p1

    .line 27
    move-wide v4, p2

    .line 28
    move-wide v6, p4

    .line 29
    invoke-direct/range {v1 .. v7}, LX3/z;-><init>(LX3/I;Ljava/lang/String;JJ)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v3, p1

    .line 37
    :goto_0
    invoke-static {v3}, LX3/i;->A0(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput-boolean p1, p0, LX3/i;->w1:Z

    .line 42
    .line 43
    iget-object p1, p0, LO3/u;->w0:LO3/r;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string p2, "video/x-vnd.on2.vp9"

    .line 49
    .line 50
    iget-object p3, p1, LO3/r;->b:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    const/4 p3, 0x0

    .line 57
    if-eqz p2, :cond_4

    .line 58
    .line 59
    iget-object p1, p1, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 60
    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    iget-object p1, p1, Landroid/media/MediaCodecInfo$CodecCapabilities;->profileLevels:[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 64
    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    :cond_1
    new-array p1, p3, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 68
    .line 69
    :cond_2
    array-length p2, p1

    .line 70
    move p4, p3

    .line 71
    :goto_1
    if-ge p4, p2, :cond_4

    .line 72
    .line 73
    aget-object p5, p1, p4

    .line 74
    .line 75
    iget p5, p5, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 76
    .line 77
    const/16 v0, 0x4000

    .line 78
    .line 79
    if-ne p5, v0, :cond_3

    .line 80
    .line 81
    const/4 p3, 0x1

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    add-int/lit8 p4, p4, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    :goto_2
    iput-boolean p3, p0, LX3/i;->x1:Z

    .line 87
    .line 88
    invoke-virtual {p0}, LX3/i;->I0()V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final Y(LI3/b;)V
    .locals 3

    .line 1
    iget-object p0, p0, LX3/i;->m1:LX3/I;

    .line 2
    .line 3
    iget-object v0, p0, LX3/I;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LCg/d;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v1, p0, v2, p1}, LCg/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final Z(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object p0, p0, LX3/i;->m1:LX3/I;

    .line 2
    .line 3
    iget-object v0, p0, LX3/I;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LX3/C;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LX3/C;-><init>(LX3/I;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final a0(LI3/b0;)LI3/f;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, LO3/u;->a0(LI3/b0;)LI3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "onInputFormatChanged "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, LI3/b0;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lz3/r;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, LX3/i;->m1:LX3/I;

    .line 30
    .line 31
    iget-object v2, v1, LX3/I;->a:Landroid/os/Handler;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    new-instance v3, LX3/G;

    .line 36
    .line 37
    invoke-direct {v3, v1, p1, v0}, LX3/G;-><init>(LX3/I;Lz3/r;LI3/f;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p0, p0, LX3/i;->t1:LX3/p;

    .line 44
    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, LX3/p;->b()V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-object v0
.end method

.method public final b0(Lz3/r;Landroid/media/MediaFormat;)V
    .locals 11

    .line 1
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, LX3/i;->G1:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, LO3/o;->setVideoScalingMode(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-boolean v0, p0, LX3/i;->V1:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget p2, p1, Lz3/r;->v:I

    .line 16
    .line 17
    iget v0, p1, Lz3/r;->w:I

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const-string v0, "crop-right"

    .line 24
    .line 25
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const-string v3, "crop-top"

    .line 30
    .line 31
    const-string v4, "crop-bottom"

    .line 32
    .line 33
    const-string v5, "crop-left"

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {p2, v3}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    move v2, v6

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    move v2, v1

    .line 59
    :goto_0
    if-eqz v2, :cond_3

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p2, v5}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    sub-int/2addr v0, v5

    .line 70
    add-int/2addr v0, v6

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    const-string v0, "width"

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    :goto_1
    if-eqz v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {p2, v3}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    sub-int/2addr v2, p2

    .line 89
    add-int/2addr v2, v6

    .line 90
    move p2, v2

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    const-string v2, "height"

    .line 93
    .line 94
    invoke-virtual {p2, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    :goto_2
    move v10, v0

    .line 99
    move v0, p2

    .line 100
    move p2, v10

    .line 101
    :goto_3
    iget v2, p1, Lz3/r;->B:F

    .line 102
    .line 103
    const/16 v3, 0x5a

    .line 104
    .line 105
    iget v4, p1, Lz3/r;->A:I

    .line 106
    .line 107
    if-eq v4, v3, :cond_5

    .line 108
    .line 109
    const/16 v3, 0x10e

    .line 110
    .line 111
    if-ne v4, v3, :cond_6

    .line 112
    .line 113
    :cond_5
    const/high16 v3, 0x3f800000    # 1.0f

    .line 114
    .line 115
    div-float v2, v3, v2

    .line 116
    .line 117
    move v10, v0

    .line 118
    move v0, p2

    .line 119
    move p2, v10

    .line 120
    :cond_6
    new-instance v3, Lz3/W;

    .line 121
    .line 122
    invoke-direct {v3, v2, p2, v0}, Lz3/W;-><init>(FII)V

    .line 123
    .line 124
    .line 125
    iput-object v3, p0, LX3/i;->S1:Lz3/W;

    .line 126
    .line 127
    iget-object v4, p0, LX3/i;->y1:LX3/J;

    .line 128
    .line 129
    if-eqz v4, :cond_8

    .line 130
    .line 131
    iget-boolean v3, p0, LX3/i;->b2:Z

    .line 132
    .line 133
    if-eqz v3, :cond_8

    .line 134
    .line 135
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput p2, p1, Lz3/r$a;->u:I

    .line 140
    .line 141
    iput v0, p1, Lz3/r$a;->v:I

    .line 142
    .line 143
    iput v2, p1, Lz3/r$a;->A:F

    .line 144
    .line 145
    new-instance v5, Lz3/r;

    .line 146
    .line 147
    invoke-direct {v5, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 148
    .line 149
    .line 150
    iget v8, p0, LX3/i;->A1:I

    .line 151
    .line 152
    iget-object p1, p0, LX3/i;->B1:Ljava/util/List;

    .line 153
    .line 154
    if-eqz p1, :cond_7

    .line 155
    .line 156
    :goto_4
    move-object v9, p1

    .line 157
    goto :goto_5

    .line 158
    :cond_7
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 159
    .line 160
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :goto_5
    iget-object p1, p0, LO3/u;->a1:LO3/u$c;

    .line 164
    .line 165
    iget-wide v6, p1, LO3/u$c;->b:J

    .line 166
    .line 167
    invoke-interface/range {v4 .. v9}, LX3/J;->k(Lz3/r;JILjava/util/List;)V

    .line 168
    .line 169
    .line 170
    const/4 p1, 0x2

    .line 171
    iput p1, p0, LX3/i;->A1:I

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :cond_8
    iget-object p2, p0, LX3/i;->p1:LX3/o;

    .line 175
    .line 176
    iget p1, p1, Lz3/r;->z:F

    .line 177
    .line 178
    invoke-virtual {p2, p1}, LX3/o;->f(F)V

    .line 179
    .line 180
    .line 181
    :goto_6
    iput-boolean v1, p0, LX3/i;->b2:Z

    .line 182
    .line 183
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget v2, p0, LX3/i;->A1:I

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-ne v2, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {v0}, LX3/J;->i()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 18
    iput v0, p0, LX3/i;->A1:I

    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    iget-object p0, p0, LX3/i;->p1:LX3/o;

    .line 22
    .line 23
    iget v0, p0, LX3/o;->e:I

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    iput v1, p0, LX3/o;->e:I

    .line 28
    .line 29
    :cond_3
    return-void
.end method

.method public final d0(J)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, LO3/u;->d0(J)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, LX3/i;->V1:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, LX3/i;->L1:I

    .line 9
    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 11
    .line 12
    iput p1, p0, LX3/i;->L1:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final e0()V
    .locals 4

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, LX3/J;->f()V

    .line 6
    .line 7
    .line 8
    iget-wide v0, p0, LX3/i;->Z1:J

    .line 9
    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    cmp-long v0, v0, v2

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LO3/u;->a1:LO3/u$c;

    .line 20
    .line 21
    iget-wide v0, v0, LO3/u$c;->b:J

    .line 22
    .line 23
    iput-wide v0, p0, LX3/i;->Z1:J

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 26
    .line 27
    iget-wide v1, p0, LX3/i;->Z1:J

    .line 28
    .line 29
    neg-long v1, v1

    .line 30
    invoke-interface {v0, v1, v2}, LX3/J;->e(J)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget-object v0, p0, LX3/i;->p1:LX3/o;

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    invoke-virtual {v0, v1}, LX3/o;->e(I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    const/4 v0, 0x1

    .line 41
    iput-boolean v0, p0, LX3/i;->b2:Z

    .line 42
    .line 43
    invoke-virtual {p0}, LX3/i;->I0()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final f0(LH3/f;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LX3/i;->r1:LX3/a;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, LO3/u;->w0:LO3/r;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v2, v2, LO3/r;->b:Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "video/av01"

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LH3/a;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iget-object v2, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/nio/Buffer;->position()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    add-int/lit16 v5, v3, 0x1f4

    .line 40
    .line 41
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 46
    .line 47
    .line 48
    iget-object v1, v1, LX3/a;->a:Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 63
    .line 64
    .line 65
    :cond_0
    const/4 v1, 0x0

    .line 66
    iput v1, p0, LX3/i;->c2:I

    .line 67
    .line 68
    invoke-virtual {p0, p1}, LX3/i;->K(LH3/f;)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 73
    .line 74
    const/16 v2, 0x22

    .line 75
    .line 76
    if-lt v1, v2, :cond_1

    .line 77
    .line 78
    and-int/lit8 p1, p1, 0x20

    .line 79
    .line 80
    if-nez p1, :cond_2

    .line 81
    .line 82
    :cond_1
    iget-boolean p1, p0, LX3/i;->V1:Z

    .line 83
    .line 84
    if-nez p1, :cond_2

    .line 85
    .line 86
    iget p1, p0, LX3/i;->L1:I

    .line 87
    .line 88
    add-int/2addr p1, v0

    .line 89
    iput p1, p0, LX3/i;->L1:I

    .line 90
    .line 91
    :cond_2
    return-void
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MediaCodecVideoRenderer"

    .line 2
    .line 3
    return-object p0
.end method

.method public final h0(JJLO3/o;Ljava/nio/ByteBuffer;IIIJZZLz3/r;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p5

    .line 4
    .line 5
    move/from16 v3, p7

    .line 6
    .line 7
    move-wide/from16 v6, p10

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, LO3/u;->a1:LO3/u$c;

    .line 13
    .line 14
    iget-wide v4, v0, LO3/u$c;->c:J

    .line 15
    .line 16
    sub-long v4, v6, v4

    .line 17
    .line 18
    const/4 v12, 0x0

    .line 19
    move v0, v12

    .line 20
    :goto_0
    iget-object v8, v1, LX3/i;->u1:Ljava/util/PriorityQueue;

    .line 21
    .line 22
    invoke-virtual {v8}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v9

    .line 26
    check-cast v9, Ljava/lang/Long;

    .line 27
    .line 28
    if-eqz v9, :cond_0

    .line 29
    .line 30
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v9

    .line 34
    cmp-long v9, v9, v6

    .line 35
    .line 36
    if-gez v9, :cond_0

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    invoke-virtual {v8}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v1, v0, v12}, LX3/i;->O0(II)V

    .line 45
    .line 46
    .line 47
    iget-object v8, v1, LX3/i;->y1:LX3/J;

    .line 48
    .line 49
    const/4 v13, 0x1

    .line 50
    if-eqz v8, :cond_2

    .line 51
    .line 52
    if-eqz p12, :cond_1

    .line 53
    .line 54
    if-nez p13, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1, v2, v3}, LX3/i;->N0(LO3/o;I)V

    .line 57
    .line 58
    .line 59
    return v13

    .line 60
    :cond_1
    new-instance v0, LX3/i$a;

    .line 61
    .line 62
    invoke-direct/range {v0 .. v5}, LX3/i$a;-><init>(LX3/i;LO3/o;IJ)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v8, v6, v7, v0}, LX3/J;->r(JLX3/i$a;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    return v0

    .line 70
    :cond_2
    move-object v14, v1

    .line 71
    move-object v15, v2

    .line 72
    move-wide/from16 v16, v4

    .line 73
    .line 74
    iget-object v0, v14, LO3/u;->a1:LO3/u$c;

    .line 75
    .line 76
    iget-wide v0, v0, LO3/u$c;->b:J

    .line 77
    .line 78
    iget-object v11, v14, LX3/i;->q1:LX3/o$a;

    .line 79
    .line 80
    move-wide v7, v0

    .line 81
    iget-object v0, v14, LX3/i;->p1:LX3/o;

    .line 82
    .line 83
    move-wide/from16 v3, p1

    .line 84
    .line 85
    move-wide/from16 v5, p3

    .line 86
    .line 87
    move-wide/from16 v1, p10

    .line 88
    .line 89
    move/from16 v9, p12

    .line 90
    .line 91
    move/from16 v10, p13

    .line 92
    .line 93
    move/from16 p6, v12

    .line 94
    .line 95
    move/from16 v12, p7

    .line 96
    .line 97
    invoke-virtual/range {v0 .. v11}, LX3/o;->a(JJJJZZLX3/o$a;)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    const/4 v3, 0x4

    .line 102
    const/4 v4, 0x5

    .line 103
    iget-object v5, v14, LX3/i;->q1:LX3/o$a;

    .line 104
    .line 105
    iget-object v6, v14, LX3/i;->t1:LX3/p;

    .line 106
    .line 107
    if-eqz v6, :cond_3

    .line 108
    .line 109
    if-eq v0, v4, :cond_3

    .line 110
    .line 111
    if-eq v0, v3, :cond_3

    .line 112
    .line 113
    iget-wide v7, v5, LX3/o$a;->a:J

    .line 114
    .line 115
    invoke-virtual {v6, v1, v2, v7, v8}, LX3/p;->a(JJ)V

    .line 116
    .line 117
    .line 118
    :cond_3
    if-eqz v0, :cond_b

    .line 119
    .line 120
    if-eq v0, v13, :cond_8

    .line 121
    .line 122
    const/4 v1, 0x2

    .line 123
    if-eq v0, v1, :cond_7

    .line 124
    .line 125
    const/4 v1, 0x3

    .line 126
    if-eq v0, v1, :cond_6

    .line 127
    .line 128
    if-eq v0, v3, :cond_5

    .line 129
    .line 130
    if-ne v0, v4, :cond_4

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 134
    .line 135
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v1

    .line 143
    :cond_5
    :goto_1
    return p6

    .line 144
    :cond_6
    invoke-virtual {v14, v15, v12}, LX3/i;->N0(LO3/o;I)V

    .line 145
    .line 146
    .line 147
    iget-wide v0, v5, LX3/o$a;->a:J

    .line 148
    .line 149
    invoke-virtual {v14, v0, v1}, LX3/i;->Q0(J)V

    .line 150
    .line 151
    .line 152
    return v13

    .line 153
    :cond_7
    const-string v0, "dropVideoBuffer"

    .line 154
    .line 155
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v15, v12}, LO3/o;->j(I)V

    .line 159
    .line 160
    .line 161
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 162
    .line 163
    .line 164
    move/from16 v0, p6

    .line 165
    .line 166
    invoke-virtual {v14, v0, v13}, LX3/i;->O0(II)V

    .line 167
    .line 168
    .line 169
    iget-wide v0, v5, LX3/o$a;->a:J

    .line 170
    .line 171
    invoke-virtual {v14, v0, v1}, LX3/i;->Q0(J)V

    .line 172
    .line 173
    .line 174
    return v13

    .line 175
    :cond_8
    iget-wide v9, v5, LX3/o$a;->b:J

    .line 176
    .line 177
    iget-wide v0, v5, LX3/o$a;->a:J

    .line 178
    .line 179
    iget-wide v2, v14, LX3/i;->R1:J

    .line 180
    .line 181
    cmp-long v2, v9, v2

    .line 182
    .line 183
    if-nez v2, :cond_9

    .line 184
    .line 185
    invoke-virtual {v14, v15, v12}, LX3/i;->N0(LO3/o;I)V

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_9
    iget-object v6, v14, LX3/i;->Y1:LX3/n;

    .line 190
    .line 191
    if-eqz v6, :cond_a

    .line 192
    .line 193
    iget-object v12, v14, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 194
    .line 195
    move/from16 v3, p7

    .line 196
    .line 197
    move-object/from16 v11, p14

    .line 198
    .line 199
    move-wide/from16 v7, v16

    .line 200
    .line 201
    invoke-interface/range {v6 .. v12}, LX3/n;->a(JJLz3/r;Landroid/media/MediaFormat;)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_a
    move v3, v12

    .line 206
    :goto_2
    invoke-virtual {v14, v15, v3, v9, v10}, LX3/i;->J0(LO3/o;IJ)V

    .line 207
    .line 208
    .line 209
    :goto_3
    invoke-virtual {v14, v0, v1}, LX3/i;->Q0(J)V

    .line 210
    .line 211
    .line 212
    iput-wide v9, v14, LX3/i;->R1:J

    .line 213
    .line 214
    return v13

    .line 215
    :cond_b
    move v3, v12

    .line 216
    move-wide/from16 v7, v16

    .line 217
    .line 218
    iget-object v0, v14, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 219
    .line 220
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 224
    .line 225
    .line 226
    move-result-wide v9

    .line 227
    iget-object v6, v14, LX3/i;->Y1:LX3/n;

    .line 228
    .line 229
    if-eqz v6, :cond_c

    .line 230
    .line 231
    iget-object v12, v14, LO3/u;->r0:Landroid/media/MediaFormat;

    .line 232
    .line 233
    move-object/from16 v11, p14

    .line 234
    .line 235
    invoke-interface/range {v6 .. v12}, LX3/n;->a(JJLz3/r;Landroid/media/MediaFormat;)V

    .line 236
    .line 237
    .line 238
    :cond_c
    invoke-virtual {v14, v15, v3, v9, v10}, LX3/i;->J0(LO3/o;IJ)V

    .line 239
    .line 240
    .line 241
    iget-wide v0, v5, LX3/o$a;->a:J

    .line 242
    .line 243
    invoke-virtual {v14, v0, v1}, LX3/i;->Q0(J)V

    .line 244
    .line 245
    .line 246
    return v13
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_e

    .line 3
    .line 4
    const/4 v1, 0x7

    .line 5
    if-eq p1, v1, :cond_c

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-eq p1, v1, :cond_b

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq p1, v1, :cond_a

    .line 13
    .line 14
    const/4 v1, 0x5

    .line 15
    if-eq p1, v1, :cond_7

    .line 16
    .line 17
    const/16 v1, 0xd

    .line 18
    .line 19
    if-eq p1, v1, :cond_4

    .line 20
    .line 21
    const/16 v1, 0xe

    .line 22
    .line 23
    if-eq p1, v1, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    packed-switch p1, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    invoke-super {p0, p1, p2}, LO3/u;->handleMessage(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    iget-object p1, p0, LX3/i;->M1:LI3/z0;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    move p1, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move p1, v1

    .line 40
    :goto_0
    check-cast p2, LI3/z0;

    .line 41
    .line 42
    iput-object p2, p0, LX3/i;->M1:LI3/z0;

    .line 43
    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v0, v1

    .line 48
    :goto_1
    if-eq p1, v0, :cond_d

    .line 49
    .line 50
    iget-object p1, p0, LO3/u;->q0:Lz3/r;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, LO3/u;->x0(Lz3/r;)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_1
    iget-object p1, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {p0, v1}, LX3/i;->K0(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    check-cast p2, LX3/i;

    .line 66
    .line 67
    invoke-virtual {p2, v0, p1}, LX3/i;->handleMessage(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    check-cast p2, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    iput p1, p0, LX3/i;->U1:I

    .line 81
    .line 82
    iget-object p1, p0, LO3/u;->p0:LO3/o;

    .line 83
    .line 84
    if-nez p1, :cond_2

    .line 85
    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_2
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 v0, 0x23

    .line 91
    .line 92
    if-lt p2, v0, :cond_d

    .line 93
    .line 94
    new-instance p2, Landroid/os/Bundle;

    .line 95
    .line 96
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 97
    .line 98
    .line 99
    iget p0, p0, LX3/i;->U1:I

    .line 100
    .line 101
    neg-int p0, p0

    .line 102
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const-string v0, "importance"

    .line 107
    .line 108
    invoke-virtual {p2, v0, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p1, p2}, LO3/o;->b(Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    check-cast p2, LC3/L;

    .line 119
    .line 120
    const-string p1, "handleMessage() MSG_SET_VIDEO_OUTPUT_RESOLUTION"

    .line 121
    .line 122
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget p1, p2, LC3/L;->a:I

    .line 126
    .line 127
    if-eqz p1, :cond_d

    .line 128
    .line 129
    iget p1, p2, LC3/L;->b:I

    .line 130
    .line 131
    if-eqz p1, :cond_d

    .line 132
    .line 133
    iput-object p2, p0, LX3/i;->E1:LC3/L;

    .line 134
    .line 135
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 136
    .line 137
    if-eqz p1, :cond_d

    .line 138
    .line 139
    iget-object p0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 140
    .line 141
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    invoke-interface {p1, p0, p2}, LX3/J;->p(Landroid/view/Surface;LC3/L;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    check-cast p2, Ljava/util/List;

    .line 152
    .line 153
    const-string p1, "handleMessage() MSG_SET_VIDEO_EFFECTS"

    .line 154
    .line 155
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    sget-object p1, Lz3/U;->a:LUf/l0;

    .line 159
    .line 160
    invoke-interface {p2, p1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_6

    .line 165
    .line 166
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 167
    .line 168
    if-eqz p1, :cond_d

    .line 169
    .line 170
    invoke-interface {p1}, LX3/J;->isInitialized()Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    if-nez p1, :cond_5

    .line 175
    .line 176
    goto/16 :goto_2

    .line 177
    .line 178
    :cond_5
    iget-object p0, p0, LX3/i;->y1:LX3/J;

    .line 179
    .line 180
    invoke-interface {p0}, LX3/J;->b()V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_6
    iput-object p2, p0, LX3/i;->B1:Ljava/util/List;

    .line 185
    .line 186
    iget-object p0, p0, LX3/i;->y1:LX3/J;

    .line 187
    .line 188
    if-eqz p0, :cond_d

    .line 189
    .line 190
    invoke-interface {p0, p2}, LX3/J;->g(Ljava/util/List;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_7
    const-string p1, "handleMessage() MSG_SET_CHANGE_FRAME_RATE_STRATEGY"

    .line 195
    .line 196
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    check-cast p2, Ljava/lang/Integer;

    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    iput p1, p0, LX3/i;->H1:I

    .line 209
    .line 210
    iget-object p2, p0, LX3/i;->y1:LX3/J;

    .line 211
    .line 212
    if-eqz p2, :cond_8

    .line 213
    .line 214
    invoke-interface {p2, p1}, LX3/J;->n(I)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_8
    iget-object p0, p0, LX3/i;->p1:LX3/o;

    .line 219
    .line 220
    iget-object p0, p0, LX3/o;->b:LX3/q;

    .line 221
    .line 222
    iget p2, p0, LX3/q;->j:I

    .line 223
    .line 224
    if-ne p2, p1, :cond_9

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_9
    iput p1, p0, LX3/q;->j:I

    .line 228
    .line 229
    invoke-virtual {p0, v0}, LX3/q;->d(Z)V

    .line 230
    .line 231
    .line 232
    return-void

    .line 233
    :cond_a
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    check-cast p2, Ljava/lang/Integer;

    .line 237
    .line 238
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    iput p1, p0, LX3/i;->G1:I

    .line 243
    .line 244
    new-instance p1, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    const-string p2, "handleMessage() MSG_SET_SCALING_MODE scalingMode: "

    .line 247
    .line 248
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iget p2, p0, LX3/i;->G1:I

    .line 252
    .line 253
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    iget-object p1, p0, LO3/u;->p0:LO3/o;

    .line 264
    .line 265
    if-eqz p1, :cond_d

    .line 266
    .line 267
    iget p0, p0, LX3/i;->G1:I

    .line 268
    .line 269
    invoke-interface {p1, p0}, LO3/o;->setVideoScalingMode(I)V

    .line 270
    .line 271
    .line 272
    return-void

    .line 273
    :cond_b
    const-string p1, "handleMessage() MSG_SET_AUDIO_SESSION_ID"

    .line 274
    .line 275
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 279
    .line 280
    .line 281
    check-cast p2, Ljava/lang/Integer;

    .line 282
    .line 283
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    iget p2, p0, LX3/i;->W1:I

    .line 288
    .line 289
    if-eq p2, p1, :cond_d

    .line 290
    .line 291
    iput p1, p0, LX3/i;->W1:I

    .line 292
    .line 293
    iget-boolean p1, p0, LX3/i;->V1:Z

    .line 294
    .line 295
    if-eqz p1, :cond_d

    .line 296
    .line 297
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_c
    const-string p1, "handleMessage() MSG_SET_VIDEO_FRAME_METADATA_LISTENER"

    .line 302
    .line 303
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 307
    .line 308
    .line 309
    check-cast p2, LX3/n;

    .line 310
    .line 311
    iput-object p2, p0, LX3/i;->Y1:LX3/n;

    .line 312
    .line 313
    iget-object p0, p0, LX3/i;->y1:LX3/J;

    .line 314
    .line 315
    if-eqz p0, :cond_d

    .line 316
    .line 317
    invoke-interface {p0, p2}, LX3/J;->t(LX3/n;)V

    .line 318
    .line 319
    .line 320
    :cond_d
    :goto_2
    return-void

    .line 321
    :cond_e
    const-string p1, "handleMessage() MSG_SET_VIDEO_OUTPUT"

    .line 322
    .line 323
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0, p2}, LX3/i;->K0(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    return-void

    .line 330
    nop

    .line 331
    :pswitch_data_0
    .packed-switch 0x10
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(J)Z
    .locals 6

    .line 1
    iget-wide v0, p0, LO3/u;->T0:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v0, v0, v2

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iget-wide v4, p0, LX3/i;->N1:J

    .line 15
    .line 16
    cmp-long v0, p1, v4

    .line 17
    .line 18
    if-gez v0, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    iget-wide v4, p0, LO3/u;->b1:J

    .line 22
    .line 23
    cmp-long p0, v4, v2

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    if-nez p0, :cond_2

    .line 27
    .line 28
    return v0

    .line 29
    :cond_2
    cmp-long p0, p1, v4

    .line 30
    .line 31
    if-lez p0, :cond_3

    .line 32
    .line 33
    return v0

    .line 34
    :cond_3
    return v1
.end method

.method public final isEnded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO3/u;->V0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LX3/i;->y1:LX3/J;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, LX3/J;->isEnded()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final isReady()Z
    .locals 7

    .line 1
    iget-object v0, p0, LO3/u;->g0:Lz3/r;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/a;->hasReadStreamToEnd()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Landroidx/media3/exoplayer/a;->H:Z

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->j:LR3/J;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, LR3/J;->isReady()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    :goto_0
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget v0, p0, LO3/u;->G0:I

    .line 28
    .line 29
    if-ltz v0, :cond_1

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v1

    .line 34
    :goto_1
    if-nez v0, :cond_2

    .line 35
    .line 36
    iget-wide v3, p0, LO3/u;->E0:J

    .line 37
    .line 38
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    cmp-long v0, v3, v5

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    iget-wide v5, p0, LO3/u;->E0:J

    .line 57
    .line 58
    cmp-long v0, v3, v5

    .line 59
    .line 60
    if-gez v0, :cond_3

    .line 61
    .line 62
    :cond_2
    move v1, v2

    .line 63
    :cond_3
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    invoke-interface {v0, v1}, LX3/J;->h(Z)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    return p0

    .line 72
    :cond_4
    if-eqz v1, :cond_6

    .line 73
    .line 74
    iget-object v0, p0, LO3/u;->p0:LO3/o;

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    iget-boolean v0, p0, LX3/i;->V1:Z

    .line 79
    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    :cond_5
    return v2

    .line 83
    :cond_6
    iget-object p0, p0, LX3/i;->p1:LX3/o;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, LX3/o;->b(Z)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0
.end method

.method public final k0()V
    .locals 2

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LX3/J;->f()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, LO3/u;->a1:LO3/u$c;

    .line 10
    .line 11
    iget-wide v0, p0, LO3/u$c;->f:J

    .line 12
    .line 13
    return-void
.end method

.method public final l(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LO3/u;->l(FF)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, LX3/i;->y1:LX3/J;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-interface {p2, p1}, LX3/J;->j(F)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, LX3/i;->p1:LX3/o;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, LX3/o;->h(F)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object p0, p0, LX3/i;->t1:LX3/p;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LX3/p;->c(F)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final m0()V
    .locals 1

    .line 1
    invoke-super {p0}, LO3/u;->m0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LX3/i;->u1:Ljava/util/PriorityQueue;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->clear()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, LX3/i;->L1:I

    .line 11
    .line 12
    iput v0, p0, LX3/i;->c2:I

    .line 13
    .line 14
    iput-boolean v0, p0, LX3/i;->O1:Z

    .line 15
    .line 16
    iget-object p0, p0, LX3/i;->r1:LX3/a;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, LX3/a;->b:LD3/h$d;

    .line 22
    .line 23
    iget-object p0, p0, LX3/a;->a:Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/nio/Buffer;->limit()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final p()V
    .locals 5

    .line 1
    iget-object v0, p0, LX3/i;->m1:LX3/I;

    .line 2
    .line 3
    const-string v1, "onDisabled()"

    .line 4
    .line 5
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, LX3/i;->T1:Lz3/W;

    .line 10
    .line 11
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide v2, p0, LX3/i;->a2:J

    .line 17
    .line 18
    invoke-virtual {p0}, LX3/i;->I0()V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, p0, LX3/i;->F1:Z

    .line 23
    .line 24
    iput-object v1, p0, LX3/i;->X1:LX3/i$e;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput-boolean v1, p0, LX3/i;->O1:Z

    .line 28
    .line 29
    :try_start_0
    invoke-super {p0}, LO3/u;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    monitor-enter p0

    .line 38
    monitor-exit p0

    .line 39
    iget-object v1, v0, LX3/I;->a:Landroid/os/Handler;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    new-instance v2, LX3/H;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v2, v0, v3, p0}, LX3/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    :cond_0
    sget-object p0, Lz3/W;->d:Lz3/W;

    .line 53
    .line 54
    invoke-virtual {v0, p0}, LX3/I;->a(Lz3/W;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    monitor-enter p0

    .line 65
    monitor-exit p0

    .line 66
    iget-object v2, v0, LX3/I;->a:Landroid/os/Handler;

    .line 67
    .line 68
    if-eqz v2, :cond_1

    .line 69
    .line 70
    new-instance v3, LX3/H;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    invoke-direct {v3, v0, v4, p0}, LX3/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 77
    .line 78
    .line 79
    :cond_1
    sget-object p0, Lz3/W;->d:Lz3/W;

    .line 80
    .line 81
    invoke-virtual {v0, p0}, LX3/I;->a(Lz3/W;)V

    .line 82
    .line 83
    .line 84
    throw v1
.end method

.method public final q(ZZ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    new-instance p1, LI3/e;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 7
    .line 8
    iget-object p1, p0, Landroidx/media3/exoplayer/a;->d:LI3/w0;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    iget-boolean p1, p1, LI3/w0;->b:Z

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget v2, p0, LX3/i;->W1:I

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    move v2, v1

    .line 27
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 28
    .line 29
    .line 30
    iget-boolean v2, p0, LX3/i;->V1:Z

    .line 31
    .line 32
    if-eq v2, p1, :cond_2

    .line 33
    .line 34
    iput-boolean p1, p0, LX3/i;->V1:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LO3/u;->j0()V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object p1, p0, LO3/u;->Z0:LI3/e;

    .line 40
    .line 41
    iget-object v2, p0, LX3/i;->m1:LX3/I;

    .line 42
    .line 43
    iget-object v3, v2, LX3/I;->a:Landroid/os/Handler;

    .line 44
    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    new-instance v4, LX3/F;

    .line 48
    .line 49
    invoke-direct {v4, v2, p1}, LX3/F;-><init>(LX3/I;LI3/e;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    :cond_3
    iget-boolean p1, p0, LX3/i;->z1:Z

    .line 56
    .line 57
    iget-object v2, p0, LX3/i;->p1:LX3/o;

    .line 58
    .line 59
    if-nez p1, :cond_9

    .line 60
    .line 61
    iget-object p1, p0, LX3/i;->B1:Ljava/util/List;

    .line 62
    .line 63
    if-eqz p1, :cond_8

    .line 64
    .line 65
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 66
    .line 67
    if-nez p1, :cond_8

    .line 68
    .line 69
    new-instance p1, LX3/k$a;

    .line 70
    .line 71
    iget-object v3, p0, LX3/i;->k1:Landroid/content/Context;

    .line 72
    .line 73
    invoke-direct {p1, v3, v2}, LX3/k$a;-><init>(Landroid/content/Context;LX3/o;)V

    .line 74
    .line 75
    .line 76
    iput-boolean v1, p1, LX3/k$a;->d:Z

    .line 77
    .line 78
    iget-wide v3, p0, LX3/i;->s1:J

    .line 79
    .line 80
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    cmp-long v7, v3, v5

    .line 86
    .line 87
    if-eqz v7, :cond_4

    .line 88
    .line 89
    neg-long v5, v3

    .line 90
    :cond_4
    iput-wide v5, p1, LX3/k$a;->g:J

    .line 91
    .line 92
    iget-object v3, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    iput-object v3, p1, LX3/k$a;->e:LC3/Q;

    .line 98
    .line 99
    iget-boolean v3, p1, LX3/k$a;->f:Z

    .line 100
    .line 101
    xor-int/2addr v3, v1

    .line 102
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 103
    .line 104
    .line 105
    iget-object v3, p1, LX3/k$a;->c:LX3/k$f;

    .line 106
    .line 107
    if-nez v3, :cond_5

    .line 108
    .line 109
    new-instance v3, LX3/k$f;

    .line 110
    .line 111
    invoke-direct {v3}, LX3/k$f;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object v3, p1, LX3/k$a;->c:LX3/k$f;

    .line 115
    .line 116
    :cond_5
    new-instance v3, LX3/k;

    .line 117
    .line 118
    invoke-direct {v3, p1}, LX3/k;-><init>(LX3/k$a;)V

    .line 119
    .line 120
    .line 121
    iput-boolean v1, p1, LX3/k$a;->f:Z

    .line 122
    .line 123
    iget p1, v3, LX3/k;->s:I

    .line 124
    .line 125
    if-ge v1, p1, :cond_6

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    iput v1, v3, LX3/k;->s:I

    .line 129
    .line 130
    :goto_2
    iget-object p1, v3, LX3/k;->c:Landroid/util/SparseArray;

    .line 131
    .line 132
    invoke-static {p1, v0}, LC3/d0;->l(Landroid/util/SparseArray;I)Z

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    if-eqz v4, :cond_7

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, LX3/J;

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_7
    new-instance v4, LX3/k$c;

    .line 146
    .line 147
    iget-object v5, v3, LX3/k;->a:Landroid/content/Context;

    .line 148
    .line 149
    invoke-direct {v4, v3, v5}, LX3/k$c;-><init>(LX3/k;Landroid/content/Context;)V

    .line 150
    .line 151
    .line 152
    iget-object v3, v3, LX3/k;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 153
    .line 154
    invoke-virtual {v3, v4}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, v0, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    move-object p1, v4

    .line 161
    :goto_3
    iput-object p1, p0, LX3/i;->y1:LX3/J;

    .line 162
    .line 163
    :cond_8
    iput-boolean v1, p0, LX3/i;->z1:Z

    .line 164
    .line 165
    :cond_9
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 166
    .line 167
    if-eqz p1, :cond_d

    .line 168
    .line 169
    new-instance v0, LX3/h;

    .line 170
    .line 171
    invoke-direct {v0, p0}, LX3/h;-><init>(LX3/i;)V

    .line 172
    .line 173
    .line 174
    sget-object v2, LZf/h;->INSTANCE:LZf/h;

    .line 175
    .line 176
    invoke-interface {p1, v0, v2}, LX3/J;->s(LX3/h;LZf/h;)V

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, LX3/i;->Y1:LX3/n;

    .line 180
    .line 181
    if-eqz p1, :cond_a

    .line 182
    .line 183
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 184
    .line 185
    invoke-interface {v0, p1}, LX3/J;->t(LX3/n;)V

    .line 186
    .line 187
    .line 188
    :cond_a
    iget-object p1, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 189
    .line 190
    if-eqz p1, :cond_b

    .line 191
    .line 192
    iget-object p1, p0, LX3/i;->E1:LC3/L;

    .line 193
    .line 194
    sget-object v0, LC3/L;->c:LC3/L;

    .line 195
    .line 196
    invoke-virtual {p1, v0}, LC3/L;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-nez p1, :cond_b

    .line 201
    .line 202
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 203
    .line 204
    iget-object v0, p0, LX3/i;->C1:Landroid/view/Surface;

    .line 205
    .line 206
    iget-object v2, p0, LX3/i;->E1:LC3/L;

    .line 207
    .line 208
    invoke-interface {p1, v0, v2}, LX3/J;->p(Landroid/view/Surface;LC3/L;)V

    .line 209
    .line 210
    .line 211
    :cond_b
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 212
    .line 213
    iget v0, p0, LX3/i;->H1:I

    .line 214
    .line 215
    invoke-interface {p1, v0}, LX3/J;->n(I)V

    .line 216
    .line 217
    .line 218
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 219
    .line 220
    iget v0, p0, LO3/u;->n0:F

    .line 221
    .line 222
    invoke-interface {p1, v0}, LX3/J;->j(F)V

    .line 223
    .line 224
    .line 225
    iget-object p1, p0, LX3/i;->B1:Ljava/util/List;

    .line 226
    .line 227
    if-eqz p1, :cond_c

    .line 228
    .line 229
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 230
    .line 231
    invoke-interface {v0, p1}, LX3/J;->g(Ljava/util/List;)V

    .line 232
    .line 233
    .line 234
    :cond_c
    xor-int/lit8 p1, p2, 0x1

    .line 235
    .line 236
    iput p1, p0, LX3/i;->A1:I

    .line 237
    .line 238
    iput-boolean v1, p0, LO3/u;->d1:Z

    .line 239
    .line 240
    return-void

    .line 241
    :cond_d
    iget-object p0, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 242
    .line 243
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    iput-object p0, v2, LX3/o;->l:LC3/Q;

    .line 247
    .line 248
    xor-int/lit8 p0, p2, 0x1

    .line 249
    .line 250
    invoke-virtual {v2, p0}, LX3/o;->e(I)V

    .line 251
    .line 252
    .line 253
    return-void
.end method

.method public final r(JZZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, v1}, LX3/J;->q(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    if-eqz p4, :cond_1

    .line 12
    .line 13
    iput-wide p1, p0, LX3/i;->N1:J

    .line 14
    .line 15
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, LO3/u;->r(JZZ)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    iget-object p4, p0, LX3/i;->p1:LX3/o;

    .line 27
    .line 28
    if-nez p1, :cond_2

    .line 29
    .line 30
    iget-object p1, p4, LX3/o;->b:LX3/q;

    .line 31
    .line 32
    invoke-virtual {p1}, LX3/q;->b()V

    .line 33
    .line 34
    .line 35
    iput-wide v2, p4, LX3/o;->h:J

    .line 36
    .line 37
    iput-wide v2, p4, LX3/o;->f:J

    .line 38
    .line 39
    iget p1, p4, LX3/o;->e:I

    .line 40
    .line 41
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput p1, p4, LX3/o;->e:I

    .line 46
    .line 47
    iput-wide v2, p4, LX3/o;->i:J

    .line 48
    .line 49
    iput-boolean p2, p4, LX3/o;->n:Z

    .line 50
    .line 51
    :cond_2
    iget-object p1, p0, LX3/i;->t1:LX3/p;

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1}, LX3/p;->b()V

    .line 56
    .line 57
    .line 58
    :cond_3
    if-eqz p3, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, LX3/i;->y1:LX3/J;

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    invoke-interface {p1, p2}, LX3/J;->v(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    invoke-virtual {p4, p2}, LX3/o;->c(Z)V

    .line 69
    .line 70
    .line 71
    :cond_5
    :goto_0
    invoke-virtual {p0}, LX3/i;->I0()V

    .line 72
    .line 73
    .line 74
    iput p2, p0, LX3/i;->K1:I

    .line 75
    .line 76
    return-void
.end method

.method public final r0(LH3/f;)Z
    .locals 14

    .line 1
    invoke-virtual {p0, p1}, LX3/i;->G0(LH3/f;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto :goto_3

    .line 9
    :cond_0
    iget-wide v2, p1, LH3/f;->f:J

    .line 10
    .line 11
    iget-wide v4, p0, Landroidx/media3/exoplayer/a;->x:J

    .line 12
    .line 13
    cmp-long v0, v2, v4

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-gez v0, :cond_1

    .line 17
    .line 18
    move v0, v4

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move v0, v1

    .line 21
    :goto_0
    iget-object v5, p0, LX3/i;->t1:LX3/p;

    .line 22
    .line 23
    if-eqz v5, :cond_3

    .line 24
    .line 25
    iget-wide v6, v5, LX3/p;->a:J

    .line 26
    .line 27
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    cmp-long v10, v6, v8

    .line 33
    .line 34
    if-nez v10, :cond_2

    .line 35
    .line 36
    move-wide v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    iget-wide v10, v5, LX3/p;->b:J

    .line 39
    .line 40
    long-to-double v10, v10

    .line 41
    sub-long/2addr v2, v6

    .line 42
    long-to-double v2, v2

    .line 43
    iget-wide v5, v5, LX3/p;->c:D

    .line 44
    .line 45
    mul-double/2addr v2, v5

    .line 46
    add-double/2addr v2, v10

    .line 47
    double-to-long v2, v2

    .line 48
    :goto_1
    cmp-long v5, v2, v8

    .line 49
    .line 50
    if-eqz v5, :cond_3

    .line 51
    .line 52
    iget-wide v5, p0, LX3/i;->s1:J

    .line 53
    .line 54
    cmp-long v2, v2, v5

    .line 55
    .line 56
    if-gez v2, :cond_3

    .line 57
    .line 58
    move v2, v4

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move v2, v1

    .line 61
    :goto_2
    if-nez v0, :cond_4

    .line 62
    .line 63
    if-nez v2, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/high16 v2, 0x10000000

    .line 67
    .line 68
    invoke-virtual {p1, v2}, LH3/a;->e(I)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_5

    .line 73
    .line 74
    :goto_3
    return v1

    .line 75
    :cond_5
    const/high16 v2, 0x4000000

    .line 76
    .line 77
    invoke-virtual {p1, v2}, LH3/a;->e(I)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    invoke-virtual {p1}, LH3/f;->g()V

    .line 84
    .line 85
    .line 86
    :goto_4
    move v1, v4

    .line 87
    goto/16 :goto_d

    .line 88
    .line 89
    :cond_6
    iget-object v2, p0, LX3/i;->r1:LX3/a;

    .line 90
    .line 91
    if-eqz v2, :cond_15

    .line 92
    .line 93
    iget-object v3, p0, LO3/u;->w0:LO3/r;

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    iget-object v3, v3, LO3/r;->b:Ljava/lang/String;

    .line 99
    .line 100
    const-string v5, "video/av01"

    .line 101
    .line 102
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_15

    .line 107
    .line 108
    iget-object v3, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 109
    .line 110
    if-eqz v3, :cond_15

    .line 111
    .line 112
    if-nez v0, :cond_8

    .line 113
    .line 114
    iget v5, p0, LX3/i;->c2:I

    .line 115
    .line 116
    if-gtz v5, :cond_7

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    move v5, v1

    .line 120
    goto :goto_6

    .line 121
    :cond_8
    :goto_5
    move v5, v4

    .line 122
    :goto_6
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 127
    .line 128
    .line 129
    iget-object v6, v2, LX3/a;->a:Ljava/nio/ByteBuffer;

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_9

    .line 136
    .line 137
    invoke-static {v6}, LD3/h;->a(Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-virtual {v2, v7}, LX3/a;->a(Ljava/util/ArrayList;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 149
    .line 150
    .line 151
    :cond_9
    invoke-static {v3}, LD3/h;->a(Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-virtual {v2, v6}, LX3/a;->a(Ljava/util/ArrayList;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    sub-int/2addr v7, v4

    .line 163
    move v8, v1

    .line 164
    :goto_7
    if-ltz v7, :cond_10

    .line 165
    .line 166
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    check-cast v9, LD3/h$c;

    .line 171
    .line 172
    iget v10, v9, LD3/h$c;->a:I

    .line 173
    .line 174
    const/4 v11, 0x2

    .line 175
    const/4 v12, 0x6

    .line 176
    const/4 v13, 0x3

    .line 177
    if-eq v10, v11, :cond_d

    .line 178
    .line 179
    const/16 v11, 0xf

    .line 180
    .line 181
    if-ne v10, v11, :cond_a

    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_a
    if-ne v10, v13, :cond_b

    .line 185
    .line 186
    if-nez v5, :cond_b

    .line 187
    .line 188
    goto :goto_a

    .line 189
    :cond_b
    if-eq v10, v12, :cond_c

    .line 190
    .line 191
    if-ne v10, v13, :cond_10

    .line 192
    .line 193
    :cond_c
    iget-object v10, v2, LX3/a;->b:LD3/h$d;

    .line 194
    .line 195
    if-eqz v10, :cond_10

    .line 196
    .line 197
    :try_start_0
    new-instance v11, LD3/h$a;

    .line 198
    .line 199
    invoke-direct {v11, v10, v9}, LD3/h$a;-><init>(LD3/h$d;LD3/h$c;)V
    :try_end_0
    .catch LD3/h$b; {:try_start_0 .. :try_end_0} :catch_0

    .line 200
    .line 201
    .line 202
    goto :goto_8

    .line 203
    :catch_0
    const/4 v11, 0x0

    .line 204
    :goto_8
    if-eqz v11, :cond_10

    .line 205
    .line 206
    iget-boolean v9, v11, LD3/h$a;->a:Z

    .line 207
    .line 208
    if-nez v9, :cond_10

    .line 209
    .line 210
    :cond_d
    :goto_9
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    check-cast v9, LD3/h$c;

    .line 215
    .line 216
    iget v9, v9, LD3/h$c;->a:I

    .line 217
    .line 218
    if-eq v9, v12, :cond_e

    .line 219
    .line 220
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    check-cast v9, LD3/h$c;

    .line 225
    .line 226
    iget v9, v9, LD3/h$c;->a:I

    .line 227
    .line 228
    if-ne v9, v13, :cond_f

    .line 229
    .line 230
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 231
    .line 232
    :cond_f
    add-int/lit8 v7, v7, -0x1

    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_10
    :goto_a
    if-gt v8, v4, :cond_13

    .line 236
    .line 237
    add-int/lit8 v2, v7, 0x1

    .line 238
    .line 239
    const/16 v5, 0x8

    .line 240
    .line 241
    if-lt v2, v5, :cond_11

    .line 242
    .line 243
    goto :goto_b

    .line 244
    :cond_11
    if-ltz v7, :cond_12

    .line 245
    .line 246
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    check-cast v2, LD3/h$c;

    .line 251
    .line 252
    iget-object v2, v2, LD3/h$c;->b:Ljava/nio/ByteBuffer;

    .line 253
    .line 254
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    goto :goto_c

    .line 259
    :cond_12
    invoke-virtual {v3}, Ljava/nio/Buffer;->position()I

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    goto :goto_c

    .line 264
    :cond_13
    :goto_b
    invoke-virtual {v3}, Ljava/nio/Buffer;->limit()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    :goto_c
    if-nez v2, :cond_14

    .line 269
    .line 270
    invoke-virtual {p1}, LH3/f;->g()V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_4

    .line 274
    .line 275
    :cond_14
    invoke-virtual {v3}, Ljava/nio/Buffer;->limit()I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-eq v2, v5, :cond_15

    .line 280
    .line 281
    iget-object v5, p0, LX3/i;->v1:LX3/i$d;

    .line 282
    .line 283
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    iget v5, v5, LX3/i$d;->c:I

    .line 287
    .line 288
    add-int/2addr v5, v2

    .line 289
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    if-ge v5, v3, :cond_15

    .line 294
    .line 295
    const/high16 v3, 0x40000000    # 2.0f

    .line 296
    .line 297
    invoke-virtual {p1, v3}, LH3/a;->e(I)Z

    .line 298
    .line 299
    .line 300
    move-result v3

    .line 301
    if-nez v3, :cond_15

    .line 302
    .line 303
    iget-object v1, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 304
    .line 305
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 309
    .line 310
    .line 311
    goto/16 :goto_4

    .line 312
    .line 313
    :cond_15
    :goto_d
    if-eqz v1, :cond_17

    .line 314
    .line 315
    if-eqz v0, :cond_16

    .line 316
    .line 317
    iget-object p0, p0, LO3/u;->Z0:LI3/e;

    .line 318
    .line 319
    iget p1, p0, LI3/e;->d:I

    .line 320
    .line 321
    add-int/2addr p1, v4

    .line 322
    iput p1, p0, LI3/e;->d:I

    .line 323
    .line 324
    goto :goto_e

    .line 325
    :cond_16
    iget-object v0, p0, LX3/i;->u1:Ljava/util/PriorityQueue;

    .line 326
    .line 327
    iget-wide v2, p1, LH3/f;->f:J

    .line 328
    .line 329
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    invoke-virtual {v0, p1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    iget p1, p0, LX3/i;->c2:I

    .line 337
    .line 338
    add-int/2addr p1, v4

    .line 339
    iput p1, p0, LX3/i;->c2:I

    .line 340
    .line 341
    :cond_17
    :goto_e
    return v1
.end method

.method public final render(JJ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    const-string v0, "render() positionUs: "

    .line 2
    .line 3
    iget-object v1, p0, LX3/i;->y1:LX3/J;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " elapsedRealtimeUs: "

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 31
    .line 32
    invoke-interface {v0, p1, p2, p3, p4}, LX3/J;->render(JJ)V
    :try_end_0
    .catch LX3/J$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    iget-object p2, p1, LX3/J$c;->a:Lz3/r;

    .line 38
    .line 39
    const/16 p3, 0x1b59

    .line 40
    .line 41
    const/4 p4, 0x0

    .line 42
    invoke-virtual {p0, p1, p2, p4, p3}, Landroidx/media3/exoplayer/a;->o(Ljava/lang/Exception;Lz3/r;ZI)LI3/k;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    throw p0

    .line 47
    :cond_0
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, LO3/u;->render(JJ)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    const-string v0, "onRelease()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean p0, p0, LX3/i;->l1:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, LX3/J;->release()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final s0()Z
    .locals 12

    .line 1
    iget-object v0, p0, LO3/u;->q0:Lz3/r;

    .line 2
    .line 3
    iget-wide v1, p0, LX3/i;->a2:J

    .line 4
    .line 5
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v5, v1, v3

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    if-eqz v5, :cond_1

    .line 15
    .line 16
    const-wide/16 v8, 0x1

    .line 17
    .line 18
    add-long/2addr v8, v1

    .line 19
    iget-object v5, p0, LO3/u;->a1:LO3/u$c;

    .line 20
    .line 21
    iget-wide v10, v5, LO3/u$c;->c:J

    .line 22
    .line 23
    add-long/2addr v10, v1

    .line 24
    iget-wide v1, p0, LO3/u;->f1:J

    .line 25
    .line 26
    add-long/2addr v1, v8

    .line 27
    const-wide v8, 0x7fffffffffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    sub-long/2addr v8, v10

    .line 33
    cmp-long v1, v1, v8

    .line 34
    .line 35
    if-lez v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v1, v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    move v1, v7

    .line 41
    :goto_1
    iget-object v2, p0, LX3/i;->M1:LI3/z0;

    .line 42
    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-boolean v2, p0, LX3/i;->O1:Z

    .line 47
    .line 48
    if-nez v2, :cond_5

    .line 49
    .line 50
    iget-boolean v2, p0, LX3/i;->V1:Z

    .line 51
    .line 52
    if-nez v2, :cond_5

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget v0, v0, Lz3/r;->q:I

    .line 57
    .line 58
    if-gtz v0, :cond_5

    .line 59
    .line 60
    :cond_3
    if-nez v1, :cond_5

    .line 61
    .line 62
    iget-object p0, p0, LO3/u;->a1:LO3/u$c;

    .line 63
    .line 64
    iget-wide v0, p0, LO3/u$c;->f:J

    .line 65
    .line 66
    cmp-long p0, v0, v3

    .line 67
    .line 68
    if-eqz p0, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    return v6

    .line 72
    :cond_5
    :goto_2
    return v7
.end method

.method public final t()V
    .locals 5

    .line 1
    const-string v0, "onReset()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_1
    iput-boolean v1, p0, LO3/u;->J0:Z

    .line 17
    .line 18
    invoke-virtual {p0}, LO3/u;->l0()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LO3/u;->j0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    :try_start_2
    invoke-virtual {p0, v2}, LO3/u;->q0(Landroidx/media3/exoplayer/drm/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 25
    .line 26
    .line 27
    iput-boolean v1, p0, LX3/i;->z1:Z

    .line 28
    .line 29
    iput-wide v3, p0, LX3/i;->Z1:J

    .line 30
    .line 31
    iget-object v0, p0, LX3/i;->D1:LX3/j;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0}, LX3/j;->release()V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, LX3/i;->D1:LX3/j;

    .line 39
    .line 40
    :cond_0
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    :try_start_3
    invoke-virtual {p0, v2}, LO3/u;->q0(Landroidx/media3/exoplayer/drm/f;)V

    .line 43
    .line 44
    .line 45
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 46
    :catchall_1
    move-exception v0

    .line 47
    iput-boolean v1, p0, LX3/i;->z1:Z

    .line 48
    .line 49
    iput-wide v3, p0, LX3/i;->Z1:J

    .line 50
    .line 51
    iget-object v1, p0, LX3/i;->D1:LX3/j;

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, LX3/j;->release()V

    .line 56
    .line 57
    .line 58
    iput-object v2, p0, LX3/i;->D1:LX3/j;

    .line 59
    .line 60
    :cond_1
    throw v0
.end method

.method public final t0(LO3/r;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX3/i;->F0(LO3/r;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final u()V
    .locals 3

    .line 1
    const-string v0, "onStarted()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, LX3/i;->J1:I

    .line 8
    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/a;->g:LC3/Q;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    iput-wide v1, p0, LX3/i;->I1:J

    .line 19
    .line 20
    const-wide/16 v1, 0x0

    .line 21
    .line 22
    iput-wide v1, p0, LX3/i;->P1:J

    .line 23
    .line 24
    iput v0, p0, LX3/i;->Q1:I

    .line 25
    .line 26
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, LX3/J;->m()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p0, p0, LX3/i;->p1:LX3/o;

    .line 35
    .line 36
    invoke-virtual {p0}, LX3/o;->d()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final u0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LO3/u;->w0:LO3/r;

    .line 2
    .line 3
    iget-object v1, p0, LX3/i;->y1:LX3/J;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const-string v1, "c2.mtk.avc.decoder"

    .line 10
    .line 11
    iget-object v0, v0, LO3/r;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    const-string v1, "c2.mtk.hevc.decoder"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    invoke-super {p0}, LO3/u;->u0()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final v()V
    .locals 7

    .line 1
    const-string v0, "onStopped()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LX3/i;->H0()V

    .line 7
    .line 8
    .line 9
    iget v0, p0, LX3/i;->Q1:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-wide v2, p0, LX3/i;->P1:J

    .line 15
    .line 16
    iget-object v4, p0, LX3/i;->m1:LX3/I;

    .line 17
    .line 18
    iget-object v5, v4, LX3/I;->a:Landroid/os/Handler;

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    new-instance v6, LX3/E;

    .line 23
    .line 24
    invoke-direct {v6, v0, v2, v3, v4}, LX3/E;-><init>(IJLX3/I;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    const-wide/16 v2, 0x0

    .line 31
    .line 32
    iput-wide v2, p0, LX3/i;->P1:J

    .line 33
    .line 34
    iput v1, p0, LX3/i;->Q1:I

    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, LX3/i;->y1:LX3/J;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-interface {v0}, LX3/J;->l()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iget-object v0, p0, LX3/i;->p1:LX3/o;

    .line 45
    .line 46
    iput-boolean v1, v0, LX3/o;->d:Z

    .line 47
    .line 48
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    iput-wide v2, v0, LX3/o;->i:J

    .line 54
    .line 55
    iget-object v0, v0, LX3/o;->b:LX3/q;

    .line 56
    .line 57
    iput-boolean v1, v0, LX3/q;->d:Z

    .line 58
    .line 59
    iget-object v1, v0, LX3/q;->c:LX3/q$a;

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v1}, LX3/q$a;->b()V

    .line 64
    .line 65
    .line 66
    :cond_3
    invoke-virtual {v0}, LX3/q;->a()V

    .line 67
    .line 68
    .line 69
    :goto_0
    iget-object p0, p0, LX3/i;->t1:LX3/p;

    .line 70
    .line 71
    if-eqz p0, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, LX3/p;->b()V

    .line 74
    .line 75
    .line 76
    :cond_4
    return-void
.end method

.method public final w([Lz3/r;JJLR3/v$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LI3/k;
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p6}, LO3/u;->w([Lz3/r;JJLR3/v$b;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p6}, LX3/i;->P0(LR3/v$b;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LX3/i;->t1:LX3/p;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LX3/p;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final w0(LI/W;Lz3/r;)I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LO3/y$b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p2, Lz3/r;->o:Ljava/lang/String;

    .line 3
    .line 4
    invoke-static {v1}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-static {v2, v2, v2, v2}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    iget-object v1, p2, Lz3/r;->s:Lz3/p;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    move v1, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v1, v2

    .line 23
    :goto_0
    iget-object p0, p0, LX3/i;->k1:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {p0, p1, p2, v1, v2}, LX3/i;->C0(Landroid/content/Context;LI/W;Lz3/r;ZZ)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    invoke-static {p0, p1, p2, v2, v2}, LX3/i;->C0(Landroid/content/Context;LI/W;Lz3/r;ZZ)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    :cond_2
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_3

    .line 46
    .line 47
    invoke-static {v0, v2, v2, v2}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    return p0

    .line 52
    :cond_3
    iget v4, p2, Lz3/r;->P:I

    .line 53
    .line 54
    if-eqz v4, :cond_5

    .line 55
    .line 56
    const/4 v5, 0x2

    .line 57
    if-ne v4, v5, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    invoke-static {v5, v2, v2, v2}, Landroidx/media3/exoplayer/k;->e(IIII)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0

    .line 65
    :cond_5
    :goto_1
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, LO3/r;

    .line 70
    .line 71
    invoke-virtual {v4, p0, p2}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-nez v5, :cond_7

    .line 76
    .line 77
    move v6, v0

    .line 78
    :goto_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-ge v6, v7, :cond_7

    .line 83
    .line 84
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    check-cast v7, LO3/r;

    .line 89
    .line 90
    invoke-virtual {v7, p0, p2}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_6

    .line 95
    .line 96
    move v5, v0

    .line 97
    move v3, v2

    .line 98
    move-object v4, v7

    .line 99
    goto :goto_3

    .line 100
    :cond_6
    add-int/2addr v6, v0

    .line 101
    goto :goto_2

    .line 102
    :cond_7
    move v3, v0

    .line 103
    :goto_3
    if-eqz v5, :cond_8

    .line 104
    .line 105
    const/4 v6, 0x4

    .line 106
    goto :goto_4

    .line 107
    :cond_8
    const/4 v6, 0x3

    .line 108
    :goto_4
    invoke-virtual {v4, p2}, LO3/r;->f(Lz3/r;)Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_9

    .line 113
    .line 114
    const/16 v7, 0x10

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_9
    const/16 v7, 0x8

    .line 118
    .line 119
    :goto_5
    iget-boolean v4, v4, LO3/r;->g:Z

    .line 120
    .line 121
    if-eqz v4, :cond_a

    .line 122
    .line 123
    const/16 v4, 0x40

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_a
    move v4, v2

    .line 127
    :goto_6
    if-eqz v3, :cond_b

    .line 128
    .line 129
    const/16 v3, 0x80

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_b
    move v3, v2

    .line 133
    :goto_7
    const-string v8, "video/dolby-vision"

    .line 134
    .line 135
    iget-object v9, p2, Lz3/r;->o:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_c

    .line 142
    .line 143
    invoke-static {p0}, LX3/i$b;->a(Landroid/content/Context;)Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-nez v8, :cond_c

    .line 148
    .line 149
    const/16 v3, 0x100

    .line 150
    .line 151
    :cond_c
    if-eqz v5, :cond_d

    .line 152
    .line 153
    invoke-static {p0, p1, p2, v1, v0}, LX3/i;->C0(Landroid/content/Context;LI/W;Lz3/r;ZZ)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_d

    .line 162
    .line 163
    sget-object v0, LO3/y;->a:Ljava/util/HashMap;

    .line 164
    .line 165
    new-instance v0, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 168
    .line 169
    .line 170
    new-instance p1, LO3/w;

    .line 171
    .line 172
    invoke-direct {p1, p0, p2}, LO3/w;-><init>(Landroid/content/Context;Lz3/r;)V

    .line 173
    .line 174
    .line 175
    new-instance v1, LO3/x;

    .line 176
    .line 177
    invoke-direct {v1, p1}, LO3/x;-><init>(LO3/y$d;)V

    .line 178
    .line 179
    .line 180
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, LO3/r;

    .line 188
    .line 189
    invoke-virtual {p1, p0, p2}, LO3/r;->e(Landroid/content/Context;Lz3/r;)Z

    .line 190
    .line 191
    .line 192
    move-result p0

    .line 193
    if-eqz p0, :cond_d

    .line 194
    .line 195
    invoke-virtual {p1, p2}, LO3/r;->f(Lz3/r;)Z

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-eqz p0, :cond_d

    .line 200
    .line 201
    const/16 v2, 0x20

    .line 202
    .line 203
    :cond_d
    or-int p0, v6, v7

    .line 204
    .line 205
    or-int/2addr p0, v2

    .line 206
    or-int/2addr p0, v4

    .line 207
    or-int/2addr p0, v3

    .line 208
    return p0
.end method

.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a;->Q:LR3/v$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, LX3/i;->P0(LR3/v$b;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
