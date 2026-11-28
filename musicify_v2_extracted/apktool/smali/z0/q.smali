.class public final Lz0/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/q$a;,
        Lz0/q$b;
    }
.end annotation


# instance fields
.field public A:I

.field public B:I

.field public C:Z

.field public final D:Lz0/r;

.field public final E:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lz0/S0;",
            ">;"
        }
    .end annotation
.end field

.field public F:Z

.field public G:Lz0/k1;

.field public H:Lz0/l1;

.field public I:Lz0/o1;

.field public J:Z

.field public K:Lz0/J0;

.field public L:LA0/a;

.field public final M:LA0/b;

.field public N:Lz0/a;

.field public O:LA0/c;

.field public P:Lz0/i1;

.field public final Q:LN0/h;

.field public final R:Lei/e;

.field public S:Z

.field public T:J

.field public U:Lz0/z;

.field public final a:Lp/b;

.field public final b:Lz0/x;

.field public final c:Lz0/l1;

.field public final d:LF/M;

.field public final e:LA0/a;

.field public final f:LA0/a;

.field public final g:Lcom/google/android/gms/internal/measurement/t2;

.field public final h:Lz0/A;

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lz0/I0;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lz0/I0;

.field public k:I

.field public l:I

.field public m:I

.field public final n:LAg/b;

.field public o:[I

.field public p:LF/z;

.field public q:Z

.field public r:Z

.field public final s:Ljava/util/ArrayList;

.field public final t:LAg/b;

.field public u:Lz0/J0;

.field public v:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Lz0/J0;",
            ">;"
        }
    .end annotation
.end field

.field public w:Z

.field public final x:LAg/b;

.field public y:Z

.field public z:I


# direct methods
.method public constructor <init>(Lp/b;Lz0/x;Lz0/l1;LF/M;LA0/a;LA0/a;Lcom/google/android/gms/internal/measurement/t2;Lz0/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/q;->a:Lp/b;

    .line 5
    .line 6
    iput-object p2, p0, Lz0/q;->b:Lz0/x;

    .line 7
    .line 8
    iput-object p3, p0, Lz0/q;->c:Lz0/l1;

    .line 9
    .line 10
    iput-object p4, p0, Lz0/q;->d:LF/M;

    .line 11
    .line 12
    iput-object p5, p0, Lz0/q;->e:LA0/a;

    .line 13
    .line 14
    iput-object p6, p0, Lz0/q;->f:LA0/a;

    .line 15
    .line 16
    iput-object p7, p0, Lz0/q;->g:Lcom/google/android/gms/internal/measurement/t2;

    .line 17
    .line 18
    iput-object p8, p0, Lz0/q;->h:Lz0/A;

    .line 19
    .line 20
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 26
    .line 27
    new-instance p1, LAg/b;

    .line 28
    .line 29
    invoke-direct {p1}, LAg/b;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lz0/q;->n:LAg/b;

    .line 33
    .line 34
    new-instance p1, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 40
    .line 41
    new-instance p1, LAg/b;

    .line 42
    .line 43
    invoke-direct {p1}, LAg/b;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lz0/q;->t:LAg/b;

    .line 47
    .line 48
    sget-object p1, LH0/l;->d:LH0/l;

    .line 49
    .line 50
    iput-object p1, p0, Lz0/q;->u:Lz0/J0;

    .line 51
    .line 52
    new-instance p1, LAg/b;

    .line 53
    .line 54
    invoke-direct {p1}, LAg/b;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lz0/q;->x:LAg/b;

    .line 58
    .line 59
    const/4 p1, -0x1

    .line 60
    iput p1, p0, Lz0/q;->z:I

    .line 61
    .line 62
    invoke-virtual {p2}, Lz0/x;->g()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const/4 p4, 0x1

    .line 67
    const/4 p6, 0x0

    .line 68
    if-nez p1, :cond_1

    .line 69
    .line 70
    invoke-virtual {p2}, Lz0/x;->e()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_0

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    move p1, p6

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    :goto_0
    move p1, p4

    .line 80
    :goto_1
    iput-boolean p1, p0, Lz0/q;->C:Z

    .line 81
    .line 82
    new-instance p1, Lz0/r;

    .line 83
    .line 84
    invoke-direct {p1, p0}, Lz0/r;-><init>(Lz0/q;)V

    .line 85
    .line 86
    .line 87
    iput-object p1, p0, Lz0/q;->D:Lz0/r;

    .line 88
    .line 89
    new-instance p1, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-virtual {p3}, Lz0/l1;->f()Lz0/k1;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Lz0/k1;->c()V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lz0/q;->G:Lz0/k1;

    .line 104
    .line 105
    new-instance p1, Lz0/l1;

    .line 106
    .line 107
    invoke-direct {p1}, Lz0/l1;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2}, Lz0/x;->g()Z

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_2

    .line 115
    .line 116
    invoke-virtual {p1}, Lz0/l1;->e()V

    .line 117
    .line 118
    .line 119
    :cond_2
    invoke-virtual {p2}, Lz0/x;->e()Z

    .line 120
    .line 121
    .line 122
    move-result p3

    .line 123
    if-eqz p3, :cond_3

    .line 124
    .line 125
    new-instance p3, LF/B;

    .line 126
    .line 127
    invoke-direct {p3}, LF/B;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object p3, p1, Lz0/l1;->l:LF/B;

    .line 131
    .line 132
    :cond_3
    iput-object p1, p0, Lz0/q;->H:Lz0/l1;

    .line 133
    .line 134
    invoke-virtual {p1}, Lz0/l1;->g()Lz0/o1;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1, p4}, Lz0/o1;->e(Z)V

    .line 139
    .line 140
    .line 141
    iput-object p1, p0, Lz0/q;->I:Lz0/o1;

    .line 142
    .line 143
    new-instance p1, LA0/b;

    .line 144
    .line 145
    invoke-direct {p1, p0, p5}, LA0/b;-><init>(Lz0/q;LA0/a;)V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lz0/q;->M:LA0/b;

    .line 149
    .line 150
    iget-object p1, p0, Lz0/q;->H:Lz0/l1;

    .line 151
    .line 152
    invoke-virtual {p1}, Lz0/l1;->f()Lz0/k1;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    :try_start_0
    invoke-virtual {p1, p6}, Lz0/k1;->a(I)Lz0/a;

    .line 157
    .line 158
    .line 159
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    invoke-virtual {p1}, Lz0/k1;->c()V

    .line 161
    .line 162
    .line 163
    iput-object p3, p0, Lz0/q;->N:Lz0/a;

    .line 164
    .line 165
    new-instance p1, LA0/c;

    .line 166
    .line 167
    invoke-direct {p1}, LA0/c;-><init>()V

    .line 168
    .line 169
    .line 170
    iput-object p1, p0, Lz0/q;->O:LA0/c;

    .line 171
    .line 172
    new-instance p1, LN0/h;

    .line 173
    .line 174
    invoke-direct {p1, p0}, LN0/h;-><init>(Lz0/q;)V

    .line 175
    .line 176
    .line 177
    iput-object p1, p0, Lz0/q;->Q:LN0/h;

    .line 178
    .line 179
    invoke-virtual {p2}, Lz0/x;->k()Lei/e;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p0}, Lz0/q;->h0()LN0/h;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    if-eqz p2, :cond_4

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_4
    sget-object p2, Lei/f;->a:Lei/f;

    .line 191
    .line 192
    :goto_2
    invoke-interface {p1, p2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iput-object p1, p0, Lz0/q;->R:Lei/e;

    .line 197
    .line 198
    return-void

    .line 199
    :catchall_0
    move-exception p0

    .line 200
    invoke-virtual {p1}, Lz0/k1;->c()V

    .line 201
    .line 202
    .line 203
    throw p0
.end method

.method public static final t0(Lz0/q;I)Lz0/p0;
    .locals 13

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz0/k1;->i(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 8
    .line 9
    iget-object v2, v1, Lz0/k1;->b:[I

    .line 10
    .line 11
    invoke-virtual {v1, p1, v2}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x78cc281

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-ne v0, v2, :cond_3

    .line 20
    .line 21
    instance-of v0, v1, Lz0/n0;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lz0/k1;->d(I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-static {p0, v0, p1}, Lz0/q;->u0(Lz0/q;Ljava/util/ArrayList;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    move-object v12, v0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v12, v3

    .line 50
    :goto_0
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 51
    .line 52
    iget-object v1, v0, Lz0/k1;->b:[I

    .line 53
    .line 54
    invoke-virtual {v0, p1, v1}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>"

    .line 59
    .line 60
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    move-object v5, v0

    .line 64
    check-cast v5, Lz0/n0;

    .line 65
    .line 66
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-virtual {v0, p1, v1}, Lz0/k1;->h(II)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Lz0/k1;->a(I)Lz0/a;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 80
    .line 81
    iget-object v0, v0, Lz0/k1;->b:[I

    .line 82
    .line 83
    mul-int/lit8 v1, p1, 0x5

    .line 84
    .line 85
    add-int/lit8 v1, v1, 0x3

    .line 86
    .line 87
    aget v0, v0, v1

    .line 88
    .line 89
    add-int/2addr v0, p1

    .line 90
    new-instance v10, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-static {p1, v1}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-gez v2, :cond_1

    .line 102
    .line 103
    add-int/lit8 v2, v2, 0x1

    .line 104
    .line 105
    neg-int v2, v2

    .line 106
    :cond_1
    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-ge v2, v3, :cond_2

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Lz0/b0;

    .line 117
    .line 118
    iget v4, v3, Lz0/b0;->b:I

    .line 119
    .line 120
    if-ge v4, v0, :cond_2

    .line 121
    .line 122
    iget-object v4, v3, Lz0/b0;->c:Ljava/lang/Object;

    .line 123
    .line 124
    new-instance v7, Lkotlin/Pair;

    .line 125
    .line 126
    iget-object v3, v3, Lz0/b0;->a:Lz0/S0;

    .line 127
    .line 128
    invoke-direct {v7, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    add-int/lit8 v2, v2, 0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_2
    new-instance v4, Lz0/p0;

    .line 138
    .line 139
    invoke-virtual {p0, p1}, Lz0/q;->U(I)Lz0/J0;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    iget-object v8, p0, Lz0/q;->c:Lz0/l1;

    .line 144
    .line 145
    iget-object v7, p0, Lz0/q;->h:Lz0/A;

    .line 146
    .line 147
    invoke-direct/range {v4 .. v12}, Lz0/p0;-><init>(Lz0/n0;Ljava/lang/Object;Lz0/L;Lz0/l1;Lz0/a;Ljava/util/List;Lz0/J0;Ljava/util/ArrayList;)V

    .line 148
    .line 149
    .line 150
    return-object v4

    .line 151
    :cond_3
    return-object v3
.end method

.method public static final u0(Lz0/q;Ljava/util/ArrayList;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    iget-object v0, v0, Lz0/k1;->b:[I

    .line 4
    .line 5
    mul-int/lit8 v1, p2, 0x5

    .line 6
    .line 7
    add-int/lit8 v1, v1, 0x3

    .line 8
    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    add-int/2addr v0, p2

    .line 12
    add-int/lit8 p2, p2, 0x1

    .line 13
    .line 14
    :goto_0
    if-ge p2, v0, :cond_2

    .line 15
    .line 16
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 17
    .line 18
    invoke-virtual {v1, p2}, Lz0/k1;->j(I)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-static {p0, p2}, Lz0/q;->t0(Lz0/q;I)Lz0/p0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 35
    .line 36
    invoke-virtual {v1, p2}, Lz0/k1;->d(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-static {p0, p1, p2}, Lz0/q;->u0(Lz0/q;Ljava/util/ArrayList;I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_1
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 46
    .line 47
    iget-object v1, v1, Lz0/k1;->b:[I

    .line 48
    .line 49
    mul-int/lit8 v2, p2, 0x5

    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x3

    .line 52
    .line 53
    aget v1, v1, v2

    .line 54
    .line 55
    add-int/2addr p2, v1

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-void
.end method

.method public static final v0(Lz0/q;IIZI)I
    .locals 11

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lz0/k1;->j(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, Lz0/q;->M:LA0/b;

    .line 8
    .line 9
    iget-object v3, v0, Lz0/k1;->b:[I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-eqz v1, :cond_d

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lz0/k1;->i(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, p2, v3}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v6, p0, Lz0/q;->b:Lz0/x;

    .line 24
    .line 25
    const v7, 0x78cc281

    .line 26
    .line 27
    .line 28
    if-ne v1, v7, :cond_4

    .line 29
    .line 30
    instance-of v7, v3, Lz0/n0;

    .line 31
    .line 32
    if-eqz v7, :cond_4

    .line 33
    .line 34
    invoke-static {p0, p2}, Lz0/q;->t0(Lz0/q;I)Lz0/p0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v6, v1}, Lz0/x;->c(Lz0/p0;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, LA0/b;->f()V

    .line 44
    .line 45
    .line 46
    iget-object v3, v2, LA0/b;->b:LA0/a;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v6, LA0/d$u;->c:LA0/d$u;

    .line 52
    .line 53
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 54
    .line 55
    invoke-virtual {v3, v6}, LA0/h;->l1(LA0/d;)V

    .line 56
    .line 57
    .line 58
    iget-object v6, p0, Lz0/q;->h:Lz0/A;

    .line 59
    .line 60
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 61
    .line 62
    invoke-static {v3, v6, p0, v1}, LA0/h$b;->c(LA0/h;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    if-eqz p3, :cond_3

    .line 66
    .line 67
    if-eq p2, p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v2}, LA0/b;->d()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, LA0/b;->c()V

    .line 73
    .line 74
    .line 75
    iget-object p0, v2, LA0/b;->a:Lz0/q;

    .line 76
    .line 77
    iget-object p1, p0, Lz0/q;->G:Lz0/k1;

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Lz0/k1;->l(I)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Lz0/k1;->o(I)I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    :goto_0
    if-lez v5, :cond_2

    .line 93
    .line 94
    invoke-virtual {v2, p4, v5}, LA0/b;->g(II)V

    .line 95
    .line 96
    .line 97
    :cond_2
    return v4

    .line 98
    :cond_3
    invoke-virtual {v0, p2}, Lz0/k1;->o(I)I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    return p0

    .line 103
    :cond_4
    const/16 p0, 0xce

    .line 104
    .line 105
    if-ne v1, p0, :cond_b

    .line 106
    .line 107
    sget-object p0, Lz0/v;->e:Lz0/y0;

    .line 108
    .line 109
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-eqz p0, :cond_b

    .line 114
    .line 115
    invoke-virtual {v0, p2, v4}, Lz0/k1;->h(II)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    instance-of p1, p0, Lz0/d1;

    .line 120
    .line 121
    const/4 p3, 0x0

    .line 122
    if-eqz p1, :cond_5

    .line 123
    .line 124
    check-cast p0, Lz0/d1;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_5
    move-object p0, p3

    .line 128
    :goto_1
    if-eqz p0, :cond_6

    .line 129
    .line 130
    iget-object p0, p0, Lz0/d1;->a:Lz0/c1;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    move-object p0, p3

    .line 134
    :goto_2
    instance-of p1, p0, Lz0/q$a;

    .line 135
    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    move-object p3, p0

    .line 139
    check-cast p3, Lz0/q$a;

    .line 140
    .line 141
    :cond_7
    if-eqz p3, :cond_a

    .line 142
    .line 143
    iget-object p0, p3, Lz0/q$a;->a:Lz0/q$b;

    .line 144
    .line 145
    iget-object p0, p0, Lz0/q$b;->e:Ljava/util/LinkedHashSet;

    .line 146
    .line 147
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_a

    .line 156
    .line 157
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lz0/q;

    .line 162
    .line 163
    iget-object p3, p1, Lz0/q;->c:Lz0/l1;

    .line 164
    .line 165
    iget p4, p3, Lz0/l1;->b:I

    .line 166
    .line 167
    if-lez p4, :cond_9

    .line 168
    .line 169
    iget-object p3, p3, Lz0/l1;->a:[I

    .line 170
    .line 171
    aget p3, p3, v5

    .line 172
    .line 173
    const/high16 p4, 0x4000000

    .line 174
    .line 175
    and-int/2addr p3, p4

    .line 176
    if-eqz p3, :cond_9

    .line 177
    .line 178
    iget-object p3, p1, Lz0/q;->h:Lz0/A;

    .line 179
    .line 180
    iget-object p4, p3, Lz0/A;->d:Ljava/lang/Object;

    .line 181
    .line 182
    monitor-enter p4

    .line 183
    :try_start_0
    invoke-virtual {p3}, Lz0/A;->I()V

    .line 184
    .line 185
    .line 186
    iget-object v1, p3, Lz0/A;->H:LF/K;

    .line 187
    .line 188
    invoke-static {}, LF/W;->b()LF/K;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    iput-object v2, p3, Lz0/A;->H:LF/K;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 193
    .line 194
    :try_start_1
    iget-object v2, p3, Lz0/A;->X:Lz0/q;

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Lz0/q;->E0(LF/K;)V

    .line 197
    .line 198
    .line 199
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 200
    .line 201
    monitor-exit p4

    .line 202
    new-instance p3, LA0/a;

    .line 203
    .line 204
    invoke-direct {p3}, LA0/a;-><init>()V

    .line 205
    .line 206
    .line 207
    iput-object p3, p1, Lz0/q;->L:LA0/a;

    .line 208
    .line 209
    iget-object p4, p1, Lz0/q;->c:Lz0/l1;

    .line 210
    .line 211
    invoke-virtual {p4}, Lz0/l1;->f()Lz0/k1;

    .line 212
    .line 213
    .line 214
    move-result-object p4

    .line 215
    :try_start_2
    iput-object p4, p1, Lz0/q;->G:Lz0/k1;

    .line 216
    .line 217
    iget-object v1, p1, Lz0/q;->M:LA0/b;

    .line 218
    .line 219
    iget-object v2, v1, LA0/b;->b:LA0/a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 220
    .line 221
    :try_start_3
    iput-object p3, v1, LA0/b;->b:LA0/a;

    .line 222
    .line 223
    invoke-virtual {p1, v4}, Lz0/q;->s0(I)V

    .line 224
    .line 225
    .line 226
    iget-object p3, p1, Lz0/q;->M:LA0/b;

    .line 227
    .line 228
    invoke-virtual {p3}, LA0/b;->c()V

    .line 229
    .line 230
    .line 231
    iget-boolean v3, p3, LA0/b;->c:Z

    .line 232
    .line 233
    if-eqz v3, :cond_8

    .line 234
    .line 235
    iget-object v3, p3, LA0/b;->b:LA0/a;

    .line 236
    .line 237
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    sget-object v7, LA0/d$B;->c:LA0/d$B;

    .line 241
    .line 242
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 243
    .line 244
    invoke-virtual {v3, v7}, LA0/h;->l1(LA0/d;)V

    .line 245
    .line 246
    .line 247
    iget-boolean v3, p3, LA0/b;->c:Z

    .line 248
    .line 249
    if-eqz v3, :cond_8

    .line 250
    .line 251
    invoke-virtual {p3, v4}, LA0/b;->e(Z)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p3, v4}, LA0/b;->e(Z)V

    .line 255
    .line 256
    .line 257
    iget-object v3, p3, LA0/b;->b:LA0/a;

    .line 258
    .line 259
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    sget-object v7, LA0/d$j;->c:LA0/d$j;

    .line 263
    .line 264
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 265
    .line 266
    invoke-virtual {v3, v7}, LA0/h;->l1(LA0/d;)V

    .line 267
    .line 268
    .line 269
    iput-boolean v4, p3, LA0/b;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 270
    .line 271
    :cond_8
    :try_start_4
    iput-object v2, v1, LA0/b;->b:LA0/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 272
    .line 273
    invoke-virtual {p4}, Lz0/k1;->c()V

    .line 274
    .line 275
    .line 276
    goto :goto_4

    .line 277
    :catchall_0
    move-exception p0

    .line 278
    :try_start_5
    iput-object v2, v1, LA0/b;->b:LA0/a;

    .line 279
    .line 280
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 281
    :catchall_1
    move-exception p0

    .line 282
    invoke-virtual {p4}, Lz0/k1;->c()V

    .line 283
    .line 284
    .line 285
    throw p0

    .line 286
    :catchall_2
    move-exception p0

    .line 287
    :try_start_6
    iput-object v1, p3, Lz0/A;->H:LF/K;

    .line 288
    .line 289
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 290
    :catchall_3
    move-exception p0

    .line 291
    monitor-exit p4

    .line 292
    throw p0

    .line 293
    :cond_9
    :goto_4
    iget-object p1, p1, Lz0/q;->h:Lz0/A;

    .line 294
    .line 295
    invoke-virtual {v6, p1}, Lz0/x;->t(Lz0/A;)V

    .line 296
    .line 297
    .line 298
    goto/16 :goto_3

    .line 299
    .line 300
    :cond_a
    invoke-virtual {v0, p2}, Lz0/k1;->o(I)I

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    return p0

    .line 305
    :cond_b
    invoke-virtual {v0, p2}, Lz0/k1;->l(I)Z

    .line 306
    .line 307
    .line 308
    move-result p0

    .line 309
    if-eqz p0, :cond_c

    .line 310
    .line 311
    goto :goto_9

    .line 312
    :cond_c
    invoke-virtual {v0, p2}, Lz0/k1;->o(I)I

    .line 313
    .line 314
    .line 315
    move-result p0

    .line 316
    return p0

    .line 317
    :cond_d
    invoke-virtual {v0, p2}, Lz0/k1;->d(I)Z

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    if-eqz v1, :cond_15

    .line 322
    .line 323
    mul-int/lit8 v1, p2, 0x5

    .line 324
    .line 325
    add-int/lit8 v1, v1, 0x3

    .line 326
    .line 327
    aget v1, v3, v1

    .line 328
    .line 329
    add-int/2addr v1, p2

    .line 330
    add-int/lit8 v6, p2, 0x1

    .line 331
    .line 332
    move v7, v4

    .line 333
    :goto_5
    if-ge v6, v1, :cond_13

    .line 334
    .line 335
    invoke-virtual {v0, v6}, Lz0/k1;->l(I)Z

    .line 336
    .line 337
    .line 338
    move-result v8

    .line 339
    if-eqz v8, :cond_e

    .line 340
    .line 341
    invoke-virtual {v2}, LA0/b;->d()V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v6}, Lz0/k1;->n(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    invoke-virtual {v2}, LA0/b;->d()V

    .line 349
    .line 350
    .line 351
    iget-object v10, v2, LA0/b;->h:Ljava/util/ArrayList;

    .line 352
    .line 353
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    :cond_e
    if-nez v8, :cond_10

    .line 357
    .line 358
    if-eqz p3, :cond_f

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_f
    move v9, v4

    .line 362
    goto :goto_7

    .line 363
    :cond_10
    :goto_6
    move v9, v5

    .line 364
    :goto_7
    if-eqz v8, :cond_11

    .line 365
    .line 366
    move v10, v4

    .line 367
    goto :goto_8

    .line 368
    :cond_11
    add-int v10, p4, v7

    .line 369
    .line 370
    :goto_8
    invoke-static {p0, p1, v6, v9, v10}, Lz0/q;->v0(Lz0/q;IIZI)I

    .line 371
    .line 372
    .line 373
    move-result v9

    .line 374
    add-int/2addr v7, v9

    .line 375
    if-eqz v8, :cond_12

    .line 376
    .line 377
    invoke-virtual {v2}, LA0/b;->d()V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2}, LA0/b;->b()V

    .line 381
    .line 382
    .line 383
    :cond_12
    mul-int/lit8 v8, v6, 0x5

    .line 384
    .line 385
    add-int/lit8 v8, v8, 0x3

    .line 386
    .line 387
    aget v8, v3, v8

    .line 388
    .line 389
    add-int/2addr v6, v8

    .line 390
    goto :goto_5

    .line 391
    :cond_13
    invoke-virtual {v0, p2}, Lz0/k1;->l(I)Z

    .line 392
    .line 393
    .line 394
    move-result p0

    .line 395
    if-eqz p0, :cond_14

    .line 396
    .line 397
    goto :goto_9

    .line 398
    :cond_14
    return v7

    .line 399
    :cond_15
    invoke-virtual {v0, p2}, Lz0/k1;->l(I)Z

    .line 400
    .line 401
    .line 402
    move-result p0

    .line 403
    if-eqz p0, :cond_16

    .line 404
    .line 405
    :goto_9
    return v5

    .line 406
    :cond_16
    invoke-virtual {v0, p2}, Lz0/k1;->o(I)I

    .line 407
    .line 408
    .line 409
    move-result p0

    .line 410
    return p0
.end method


# virtual methods
.method public final A()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean p0, p0, Lz0/q;->r:Z

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    const-string p0, "A call to createNode(), emitNode() or useNode() expected"

    .line 12
    .line 13
    invoke-static {p0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 18
    .line 19
    invoke-virtual {v0}, Lz0/k1;->m()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-boolean p0, p0, Lz0/q;->y:Z

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    instance-of p0, v0, Lz0/g1;

    .line 28
    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    :cond_1
    return-object v1

    .line 32
    :cond_2
    instance-of p0, v0, Lz0/d1;

    .line 33
    .line 34
    if-eqz p0, :cond_3

    .line 35
    .line 36
    check-cast v0, Lz0/d1;

    .line 37
    .line 38
    iget-object p0, v0, Lz0/d1;->a:Lz0/c1;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_3
    return-object v0
.end method

.method public final A0(ILz0/y0;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, p2, v1}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B()LN0/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/q;->U:Lz0/z;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lz0/z;

    .line 6
    .line 7
    iget-object v1, p0, Lz0/q;->h:Lz0/A;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lz0/z;-><init>(Lz0/w;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lz0/q;->U:Lz0/z;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final B0(Ljava/lang/Object;Z)V
    .locals 2

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 4
    .line 5
    iget p1, p0, Lz0/k1;->k:I

    .line 6
    .line 7
    if-gtz p1, :cond_1

    .line 8
    .line 9
    iget p1, p0, Lz0/k1;->g:I

    .line 10
    .line 11
    mul-int/lit8 p1, p1, 0x5

    .line 12
    .line 13
    add-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    iget-object p2, p0, Lz0/k1;->b:[I

    .line 16
    .line 17
    aget p1, p2, p1

    .line 18
    .line 19
    const/high16 p2, 0x40000000    # 2.0f

    .line 20
    .line 21
    and-int/2addr p1, p2

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p1, "Expected a node group"

    .line 26
    .line 27
    invoke-static {p1}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0}, Lz0/k1;->u()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void

    .line 34
    :cond_2
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p2, p0, Lz0/q;->G:Lz0/k1;

    .line 37
    .line 38
    invoke-virtual {p2}, Lz0/k1;->f()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eq p2, p1, :cond_3

    .line 43
    .line 44
    iget-object p2, p0, Lz0/q;->M:LA0/b;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p2, v0}, LA0/b;->e(Z)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p2, LA0/b;->b:LA0/a;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    sget-object v1, LA0/d$F;->c:LA0/d$F;

    .line 59
    .line 60
    iget-object p2, p2, LA0/a;->b:LA0/h;

    .line 61
    .line 62
    invoke-virtual {p2, v1}, LA0/h;->l1(LA0/d;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p2, v0, p1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 69
    .line 70
    invoke-virtual {p0}, Lz0/k1;->u()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final C(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final C0()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lz0/q;->m:I

    .line 3
    .line 4
    iget-object v1, p0, Lz0/q;->c:Lz0/l1;

    .line 5
    .line 6
    invoke-virtual {v1}, Lz0/l1;->f()Lz0/k1;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 11
    .line 12
    const/16 v1, 0x64

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p0, v1, v0, v2, v2}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lz0/q;->b:Lz0/x;

    .line 19
    .line 20
    invoke-virtual {v1}, Lz0/x;->v()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Lz0/x;->j()Lz0/J0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iget-boolean v4, p0, Lz0/q;->w:Z

    .line 28
    .line 29
    iget-object v5, p0, Lz0/q;->x:LAg/b;

    .line 30
    .line 31
    invoke-virtual {v5, v4}, LAg/b;->c(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    iput-boolean v4, p0, Lz0/q;->w:Z

    .line 39
    .line 40
    iput-object v2, p0, Lz0/q;->K:Lz0/J0;

    .line 41
    .line 42
    iget-boolean v4, p0, Lz0/q;->q:Z

    .line 43
    .line 44
    if-nez v4, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1}, Lz0/x;->f()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    iput-boolean v4, p0, Lz0/q;->q:Z

    .line 51
    .line 52
    :cond_0
    iget-boolean v4, p0, Lz0/q;->C:Z

    .line 53
    .line 54
    if-nez v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1}, Lz0/x;->g()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    iput-boolean v4, p0, Lz0/q;->C:Z

    .line 61
    .line 62
    :cond_1
    iget-boolean v4, p0, Lz0/q;->C:Z

    .line 63
    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    sget-object v4, LN0/j;->a:Lz0/E1;

    .line 67
    .line 68
    const-string v5, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"

    .line 69
    .line 70
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance v5, Lz0/F1;

    .line 74
    .line 75
    invoke-virtual {p0}, Lz0/q;->h0()LN0/h;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-direct {v5, v6}, Lz0/F1;-><init>(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v3, v4, v5}, Lz0/J0;->L0(Lz0/O0;Lz0/I1;)LH0/l;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    :cond_2
    iput-object v3, p0, Lz0/q;->u:Lz0/J0;

    .line 87
    .line 88
    sget-object v4, LN0/m;->a:Lz0/E1;

    .line 89
    .line 90
    invoke-static {v3, v4}, Lz0/H;->a(Lz0/J0;Lz0/C;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Ljava/util/Set;

    .line 95
    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    invoke-virtual {p0}, Lz0/q;->B()LN0/e;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v3}, Lz0/x;->q(Ljava/util/Set;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    invoke-virtual {v1}, Lz0/x;->h()J

    .line 109
    .line 110
    .line 111
    move-result-wide v3

    .line 112
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-virtual {p0, v1, v0, v2, v2}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public final D(Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q;->M:LA0/b;

    .line 2
    .line 3
    iget-object p0, p0, LA0/b;->b:LA0/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, LA0/d$A;->c:LA0/d$A;

    .line 9
    .line 10
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p0, v0, p1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final D0(Lz0/S0;Ljava/lang/Object;)Z
    .locals 5

    .line 1
    iget-object v0, p1, Lz0/S0;->c:Lz0/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 7
    .line 8
    iget-object v1, v1, Lz0/k1;->a:Lz0/l1;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/l1;->d(Lz0/a;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-boolean v1, p0, Lz0/q;->F:Z

    .line 15
    .line 16
    if-eqz v1, :cond_6

    .line 17
    .line 18
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 19
    .line 20
    iget v1, v1, Lz0/k1;->g:I

    .line 21
    .line 22
    if-lt v0, v1, :cond_6

    .line 23
    .line 24
    iget-object p0, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-static {v0, p0}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x1

    .line 31
    const/4 v3, 0x0

    .line 32
    if-gez v1, :cond_2

    .line 33
    .line 34
    add-int/2addr v1, v2

    .line 35
    neg-int v1, v1

    .line 36
    instance-of v4, p2, Lz0/N;

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move-object p2, v3

    .line 42
    :goto_0
    new-instance v3, Lz0/b0;

    .line 43
    .line 44
    invoke-direct {v3, p1, v0, p2}, Lz0/b0;-><init>(Lz0/S0;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return v2

    .line 51
    :cond_2
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lz0/b0;

    .line 56
    .line 57
    instance-of p1, p2, Lz0/N;

    .line 58
    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iget-object p1, p0, Lz0/b0;->c:Ljava/lang/Object;

    .line 62
    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    iput-object p2, p0, Lz0/b0;->c:Ljava/lang/Object;

    .line 66
    .line 67
    return v2

    .line 68
    :cond_3
    instance-of v0, p1, LF/L;

    .line 69
    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    check-cast p1, LF/L;

    .line 73
    .line 74
    invoke-virtual {p1, p2}, LF/L;->d(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    return v2

    .line 78
    :cond_4
    sget-object v0, LF/Y;->a:LF/L;

    .line 79
    .line 80
    new-instance v0, LF/L;

    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    invoke-direct {v0, v1}, LF/L;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p1}, LF/L;->k(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p2}, LF/L;->k(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lz0/b0;->c:Ljava/lang/Object;

    .line 93
    .line 94
    return v2

    .line 95
    :cond_5
    iput-object v3, p0, Lz0/b0;->c:Ljava/lang/Object;

    .line 96
    .line 97
    return v2

    .line 98
    :cond_6
    :goto_1
    const/4 p0, 0x0

    .line 99
    return p0
.end method

.method public final E(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    const/16 v1, 0xcf

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 8
    .line 9
    invoke-virtual {v0}, Lz0/k1;->g()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 16
    .line 17
    invoke-virtual {v0}, Lz0/k1;->f()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    iget v0, p0, Lz0/q;->z:I

    .line 28
    .line 29
    if-gez v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 32
    .line 33
    iget v0, v0, Lz0/k1;->g:I

    .line 34
    .line 35
    iput v0, p0, Lz0/q;->z:I

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p0, Lz0/q;->y:Z

    .line 39
    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-virtual {p0, v1, v2, v0, p1}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final E0(LF/K;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {p0}, Lbi/o;->s(Ljava/util/List;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    :goto_0
    const/4 v1, -0x1

    .line 8
    if-ge v1, v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lz0/b0;

    .line 15
    .line 16
    iget-object v2, v1, Lz0/b0;->a:Lz0/S0;

    .line 17
    .line 18
    iget-object v2, v2, Lz0/S0;->c:Lz0/a;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Lz0/a;->a()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    iget v3, v1, Lz0/b0;->b:I

    .line 29
    .line 30
    iget v2, v2, Lz0/a;->a:I

    .line 31
    .line 32
    if-eq v3, v2, :cond_1

    .line 33
    .line 34
    iput v2, v1, Lz0/b0;->b:I

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    iget-object v0, p1, LF/V;->b:[Ljava/lang/Object;

    .line 44
    .line 45
    iget-object v1, p1, LF/V;->c:[Ljava/lang/Object;

    .line 46
    .line 47
    iget-object p1, p1, LF/V;->a:[J

    .line 48
    .line 49
    array-length v2, p1

    .line 50
    add-int/lit8 v2, v2, -0x2

    .line 51
    .line 52
    if-ltz v2, :cond_7

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    move v4, v3

    .line 56
    :goto_2
    aget-wide v5, p1, v4

    .line 57
    .line 58
    not-long v7, v5

    .line 59
    const/4 v9, 0x7

    .line 60
    shl-long/2addr v7, v9

    .line 61
    and-long/2addr v7, v5

    .line 62
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    and-long/2addr v7, v9

    .line 68
    cmp-long v7, v7, v9

    .line 69
    .line 70
    if-eqz v7, :cond_6

    .line 71
    .line 72
    sub-int v7, v4, v2

    .line 73
    .line 74
    not-int v7, v7

    .line 75
    ushr-int/lit8 v7, v7, 0x1f

    .line 76
    .line 77
    const/16 v8, 0x8

    .line 78
    .line 79
    rsub-int/lit8 v7, v7, 0x8

    .line 80
    .line 81
    move v9, v3

    .line 82
    :goto_3
    if-ge v9, v7, :cond_5

    .line 83
    .line 84
    const-wide/16 v10, 0xff

    .line 85
    .line 86
    and-long/2addr v10, v5

    .line 87
    const-wide/16 v12, 0x80

    .line 88
    .line 89
    cmp-long v10, v10, v12

    .line 90
    .line 91
    if-gez v10, :cond_4

    .line 92
    .line 93
    shl-int/lit8 v10, v4, 0x3

    .line 94
    .line 95
    add-int/2addr v10, v9

    .line 96
    aget-object v11, v0, v10

    .line 97
    .line 98
    aget-object v10, v1, v10

    .line 99
    .line 100
    const-string v12, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"

    .line 101
    .line 102
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    check-cast v11, Lz0/S0;

    .line 106
    .line 107
    iget-object v12, v11, Lz0/S0;->c:Lz0/a;

    .line 108
    .line 109
    if-eqz v12, :cond_4

    .line 110
    .line 111
    iget v12, v12, Lz0/a;->a:I

    .line 112
    .line 113
    sget-object v13, Lz0/h1;->a:Lz0/h1;

    .line 114
    .line 115
    if-ne v10, v13, :cond_3

    .line 116
    .line 117
    const/4 v10, 0x0

    .line 118
    :cond_3
    new-instance v13, Lz0/b0;

    .line 119
    .line 120
    invoke-direct {v13, v11, v12, v10}, Lz0/b0;-><init>(Lz0/S0;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    :cond_4
    shr-long/2addr v5, v8

    .line 127
    add-int/lit8 v9, v9, 0x1

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_5
    if-ne v7, v8, :cond_7

    .line 131
    .line 132
    :cond_6
    if-eq v4, v2, :cond_7

    .line 133
    .line 134
    add-int/lit8 v4, v4, 0x1

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_7
    sget-object p1, Lz0/u;->a:Lz0/s;

    .line 138
    .line 139
    invoke-static {p0, p1}, Lbi/s;->P(Ljava/util/List;Ljava/util/Comparator;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public final F(ILjava/lang/Object;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, p2, v1}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0(II)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lz0/q;->I0(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p2, :cond_3

    .line 6
    .line 7
    if-gez p1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lz0/q;->p:LF/z;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LF/z;

    .line 14
    .line 15
    invoke-direct {v0}, LF/z;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lz0/q;->p:LF/z;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0, p1, p2}, LF/z;->f(II)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v0, p0, Lz0/q;->o:[I

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 29
    .line 30
    iget v0, v0, Lz0/k1;->c:I

    .line 31
    .line 32
    new-array v0, v0, [I

    .line 33
    .line 34
    const/4 v1, -0x1

    .line 35
    invoke-static {v1, v0}, Lla/f0;->w(I[I)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lz0/q;->o:[I

    .line 39
    .line 40
    :cond_2
    aput p2, v0, p1

    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method public final G()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/16 v2, 0x7d

    .line 4
    .line 5
    invoke-virtual {p0, v2, v1, v0, v0}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lz0/q;->r:Z

    .line 10
    .line 11
    return-void
.end method

.method public final G0(II)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lz0/q;->I0(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p2, :cond_3

    .line 6
    .line 7
    sub-int/2addr p2, v0

    .line 8
    iget-object v0, p0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    :goto_0
    const/4 v2, -0x1

    .line 17
    if-eq p1, v2, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lz0/q;->I0(I)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    add-int/2addr v3, p2

    .line 24
    invoke-virtual {p0, p1, v3}, Lz0/q;->F0(II)V

    .line 25
    .line 26
    .line 27
    move v4, v1

    .line 28
    :goto_1
    if-ge v2, v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Lz0/I0;

    .line 35
    .line 36
    if-eqz v5, :cond_0

    .line 37
    .line 38
    invoke-virtual {v5, p1, v3}, Lz0/I0;->a(II)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    add-int/lit8 v4, v4, -0x1

    .line 45
    .line 46
    move v1, v4

    .line 47
    goto :goto_2

    .line 48
    :cond_0
    add-int/lit8 v4, v4, -0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_2
    if-gez p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lz0/q;->G:Lz0/k1;

    .line 54
    .line 55
    iget p1, p1, Lz0/k1;->i:I

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v2, p0, Lz0/q;->G:Lz0/k1;

    .line 59
    .line 60
    invoke-virtual {v2, p1}, Lz0/k1;->l(I)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    iget-object v2, p0, Lz0/q;->G:Lz0/k1;

    .line 67
    .line 68
    invoke-virtual {v2, p1}, Lz0/k1;->q(I)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    return-void
.end method

.method public final H(Loi/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/a<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lz0/q;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "A call to createNode(), emitNode() or useNode() expected was not expected"

    .line 6
    .line 7
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lz0/q;->r:Z

    .line 12
    .line 13
    iget-boolean v1, p0, Lz0/q;->S:Z

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    const-string v1, "createNode() can only be called when inserting"

    .line 18
    .line 19
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v1, p0, Lz0/q;->n:LAg/b;

    .line 23
    .line 24
    iget-object v2, v1, LAg/b;->b:Ljava/io/Serializable;

    .line 25
    .line 26
    check-cast v2, [I

    .line 27
    .line 28
    iget v1, v1, LAg/b;->a:I

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    sub-int/2addr v1, v3

    .line 32
    aget v1, v2, v1

    .line 33
    .line 34
    iget-object v2, p0, Lz0/q;->I:Lz0/o1;

    .line 35
    .line 36
    iget v4, v2, Lz0/o1;->v:I

    .line 37
    .line 38
    invoke-virtual {v2, v4}, Lz0/o1;->b(I)Lz0/a;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget v4, p0, Lz0/q;->l:I

    .line 43
    .line 44
    add-int/2addr v4, v3

    .line 45
    iput v4, p0, Lz0/q;->l:I

    .line 46
    .line 47
    iget-object p0, p0, Lz0/q;->O:LA0/c;

    .line 48
    .line 49
    sget-object v4, LA0/d$o;->c:LA0/d$o;

    .line 50
    .line 51
    iget-object v5, p0, LA0/c;->b:LA0/h;

    .line 52
    .line 53
    invoke-virtual {v5, v4}, LA0/h;->l1(LA0/d;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v5, v0, p1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v5, LA0/h;->d:[I

    .line 60
    .line 61
    iget v4, v5, LA0/h;->e:I

    .line 62
    .line 63
    iget-object v6, v5, LA0/h;->b:[LA0/d;

    .line 64
    .line 65
    iget v7, v5, LA0/h;->c:I

    .line 66
    .line 67
    sub-int/2addr v7, v3

    .line 68
    aget-object v6, v6, v7

    .line 69
    .line 70
    iget v6, v6, LA0/d;->a:I

    .line 71
    .line 72
    sub-int/2addr v4, v6

    .line 73
    aput v1, p1, v4

    .line 74
    .line 75
    invoke-static {v5, v3, v2}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    sget-object p1, LA0/d$t;->c:LA0/d$t;

    .line 79
    .line 80
    iget-object p0, p0, LA0/c;->c:LA0/h;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, LA0/h;->l1(LA0/d;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LA0/h;->d:[I

    .line 86
    .line 87
    iget v4, p0, LA0/h;->e:I

    .line 88
    .line 89
    iget-object v5, p0, LA0/h;->b:[LA0/d;

    .line 90
    .line 91
    iget v6, p0, LA0/h;->c:I

    .line 92
    .line 93
    sub-int/2addr v6, v3

    .line 94
    aget-object v3, v5, v6

    .line 95
    .line 96
    iget v3, v3, LA0/d;->a:I

    .line 97
    .line 98
    sub-int/2addr v4, v3

    .line 99
    aput v1, p1, v4

    .line 100
    .line 101
    invoke-static {p0, v0, v2}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final H0(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz0/q;->I:Lz0/o1;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lz0/o1;->U(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 12
    .line 13
    iget-boolean v1, v0, Lz0/k1;->n:Z

    .line 14
    .line 15
    iget-object v2, p0, Lz0/q;->M:LA0/b;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    iget v1, v0, Lz0/k1;->l:I

    .line 22
    .line 23
    iget-object v5, v0, Lz0/k1;->b:[I

    .line 24
    .line 25
    iget v0, v0, Lz0/k1;->i:I

    .line 26
    .line 27
    invoke-static {v0, v5}, Lz0/n1;->c(I[I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sub-int/2addr v1, v0

    .line 32
    sub-int/2addr v1, v4

    .line 33
    iget-object v0, v2, LA0/b;->a:Lz0/q;

    .line 34
    .line 35
    iget-object v0, v0, Lz0/q;->G:Lz0/k1;

    .line 36
    .line 37
    iget v0, v0, Lz0/k1;->i:I

    .line 38
    .line 39
    iget v5, v2, LA0/b;->f:I

    .line 40
    .line 41
    sub-int/2addr v0, v5

    .line 42
    if-gez v0, :cond_1

    .line 43
    .line 44
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 45
    .line 46
    iget v0, p0, Lz0/k1;->i:I

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lz0/k1;->a(I)Lz0/a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget-object v0, v2, LA0/b;->b:LA0/a;

    .line 53
    .line 54
    sget-object v2, LA0/d$E;->c:LA0/d$E;

    .line 55
    .line 56
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, LA0/h;->l1(LA0/d;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v0, v3, p1, v4, p0}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, v0, LA0/h;->d:[I

    .line 65
    .line 66
    iget p1, v0, LA0/h;->e:I

    .line 67
    .line 68
    iget-object v2, v0, LA0/h;->b:[LA0/d;

    .line 69
    .line 70
    iget v0, v0, LA0/h;->c:I

    .line 71
    .line 72
    sub-int/2addr v0, v4

    .line 73
    aget-object v0, v2, v0

    .line 74
    .line 75
    iget v0, v0, LA0/d;->a:I

    .line 76
    .line 77
    sub-int/2addr p1, v0

    .line 78
    aput v1, p0, p1

    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    invoke-virtual {v2, v4}, LA0/b;->e(Z)V

    .line 82
    .line 83
    .line 84
    iget-object p0, v2, LA0/b;->b:LA0/a;

    .line 85
    .line 86
    sget-object v0, LA0/d$H;->c:LA0/d$H;

    .line 87
    .line 88
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 89
    .line 90
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0, v3, p1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, LA0/h;->d:[I

    .line 97
    .line 98
    iget v0, p0, LA0/h;->e:I

    .line 99
    .line 100
    iget-object v2, p0, LA0/h;->b:[LA0/d;

    .line 101
    .line 102
    iget p0, p0, LA0/h;->c:I

    .line 103
    .line 104
    sub-int/2addr p0, v4

    .line 105
    aget-object p0, v2, p0

    .line 106
    .line 107
    iget p0, p0, LA0/d;->a:I

    .line 108
    .line 109
    sub-int/2addr v0, p0

    .line 110
    aput v1, p1, v0

    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    iget p0, v0, Lz0/k1;->i:I

    .line 114
    .line 115
    invoke-virtual {v0, p0}, Lz0/k1;->a(I)Lz0/a;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    iget-object v0, v2, LA0/b;->b:LA0/a;

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    sget-object v1, LA0/d$b;->c:LA0/d$b;

    .line 125
    .line 126
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, LA0/h;->l1(LA0/d;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v0, v3, p0, v4, p1}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final I()V
    .locals 3

    .line 1
    iget v0, p0, Lz0/q;->l:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "No nodes can be emitted before calling skipAndEndGroup"

    .line 7
    .line 8
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 12
    .line 13
    if-nez v0, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget v1, v0, Lz0/S0;->b:I

    .line 22
    .line 23
    and-int/lit16 v2, v1, 0x80

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    or-int/lit8 v1, v1, 0x10

    .line 29
    .line 30
    iput v1, v0, Lz0/S0;->b:I

    .line 31
    .line 32
    :cond_2
    :goto_1
    iget-object v0, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Lz0/q;->x0()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    invoke-virtual {p0}, Lz0/q;->o0()V

    .line 45
    .line 46
    .line 47
    :cond_4
    return-void
.end method

.method public final I0(I)I
    .locals 2

    .line 1
    if-gez p1, :cond_2

    .line 2
    .line 3
    iget-object p0, p0, Lz0/q;->p:LF/z;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LF/f;->a(I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-ltz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LF/f;->a(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ltz v0, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, LF/f;->c:[I

    .line 21
    .line 22
    aget p0, p0, v0

    .line 23
    .line 24
    return p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v0, "Cannot find value for key "

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, LE/a;->n(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0

    .line 44
    :cond_1
    return v0

    .line 45
    :cond_2
    iget-object v0, p0, Lz0/q;->o:[I

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    aget v0, v0, p1

    .line 50
    .line 51
    if-ltz v0, :cond_3

    .line 52
    .line 53
    return v0

    .line 54
    :cond_3
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lz0/k1;->o(I)I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    return p0
.end method

.method public final J()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final L()Lz0/q$b;
    .locals 9

    .line 1
    sget-object v0, Lz0/v;->e:Lz0/y0;

    .line 2
    .line 3
    const/16 v1, 0xce

    .line 4
    .line 5
    invoke-virtual {p0, v1, v0}, Lz0/q;->A0(ILz0/y0;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 13
    .line 14
    invoke-static {v0}, Lz0/o1;->z(Lz0/o1;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    instance-of v1, v0, Lz0/d1;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, Lz0/d1;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :goto_0
    if-nez v0, :cond_2

    .line 30
    .line 31
    new-instance v0, Lz0/g1;

    .line 32
    .line 33
    new-instance v1, Lz0/q$a;

    .line 34
    .line 35
    new-instance v2, Lz0/q$b;

    .line 36
    .line 37
    iget-wide v4, p0, Lz0/q;->T:J

    .line 38
    .line 39
    iget-boolean v6, p0, Lz0/q;->q:Z

    .line 40
    .line 41
    iget-boolean v7, p0, Lz0/q;->C:Z

    .line 42
    .line 43
    iget-object v3, p0, Lz0/q;->h:Lz0/A;

    .line 44
    .line 45
    iget-object v8, v3, Lz0/A;->V:Lcom/google/android/gms/internal/measurement/t2;

    .line 46
    .line 47
    move-object v3, p0

    .line 48
    invoke-direct/range {v2 .. v8}, Lz0/q$b;-><init>(Lz0/q;JZZLcom/google/android/gms/internal/measurement/t2;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v1, v2}, Lz0/q$a;-><init>(Lz0/q$b;)V

    .line 52
    .line 53
    .line 54
    const/4 p0, -0x1

    .line 55
    invoke-direct {v0, v1, p0}, Lz0/d1;-><init>(Lz0/c1;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v0}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object v3, p0

    .line 63
    :goto_1
    iget-object p0, v0, Lz0/d1;->a:Lz0/c1;

    .line 64
    .line 65
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl.CompositionContextHolder"

    .line 66
    .line 67
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    check-cast p0, Lz0/q$a;

    .line 71
    .line 72
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object p0, p0, Lz0/q$a;->a:Lz0/q$b;

    .line 77
    .line 78
    iget-object v1, p0, Lz0/q$b;->f:Lz0/C0;

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    invoke-virtual {v3, v0}, Lz0/q;->Y(Z)V

    .line 85
    .line 86
    .line 87
    return-object p0
.end method

.method public final M()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final N()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final O(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final P(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lz0/q;->j:Lz0/I0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, v1, v2, v2}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean v0, p0, Lz0/q;->r:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string v0, "A call to createNode(), emitNode() or useNode() expected"

    .line 16
    .line 17
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget v0, p0, Lz0/q;->m:I

    .line 21
    .line 22
    iget-wide v3, p0, Lz0/q;->T:J

    .line 23
    .line 24
    const/4 v5, 0x3

    .line 25
    invoke-static {v3, v4, v5}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    int-to-long v6, p1

    .line 30
    xor-long/2addr v3, v6

    .line 31
    invoke-static {v3, v4, v5}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    int-to-long v5, v0

    .line 36
    xor-long/2addr v3, v5

    .line 37
    iput-wide v3, p0, Lz0/q;->T:J

    .line 38
    .line 39
    iget v0, p0, Lz0/q;->m:I

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    add-int/2addr v0, v3

    .line 43
    iput v0, p0, Lz0/q;->m:I

    .line 44
    .line 45
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 46
    .line 47
    iget-boolean v4, p0, Lz0/q;->S:Z

    .line 48
    .line 49
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    iget v4, v0, Lz0/k1;->k:I

    .line 54
    .line 55
    add-int/2addr v4, v3

    .line 56
    iput v4, v0, Lz0/k1;->k:I

    .line 57
    .line 58
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 59
    .line 60
    invoke-virtual {v0, p1, v5, v5, v1}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1, v2}, Lz0/q;->d0(ZLz0/I0;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    invoke-virtual {v0}, Lz0/k1;->g()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-ne v4, p1, :cond_4

    .line 72
    .line 73
    iget v4, v0, Lz0/k1;->g:I

    .line 74
    .line 75
    iget v6, v0, Lz0/k1;->h:I

    .line 76
    .line 77
    if-ge v4, v6, :cond_3

    .line 78
    .line 79
    mul-int/lit8 v4, v4, 0x5

    .line 80
    .line 81
    add-int/2addr v4, v3

    .line 82
    iget-object v6, v0, Lz0/k1;->b:[I

    .line 83
    .line 84
    aget v4, v6, v4

    .line 85
    .line 86
    const/high16 v6, 0x20000000

    .line 87
    .line 88
    and-int/2addr v4, v6

    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-virtual {v0}, Lz0/k1;->u()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v1, v2}, Lz0/q;->d0(ZLz0/I0;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_4
    :goto_0
    iget v4, v0, Lz0/k1;->k:I

    .line 100
    .line 101
    if-lez v4, :cond_5

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    iget v4, v0, Lz0/k1;->g:I

    .line 105
    .line 106
    iget v6, v0, Lz0/k1;->h:I

    .line 107
    .line 108
    if-ne v4, v6, :cond_6

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_6
    iget v6, p0, Lz0/q;->k:I

    .line 112
    .line 113
    invoke-virtual {p0}, Lz0/q;->p0()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Lz0/k1;->s()I

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    iget-object v8, p0, Lz0/q;->M:LA0/b;

    .line 121
    .line 122
    invoke-virtual {v8, v6, v7}, LA0/b;->g(II)V

    .line 123
    .line 124
    .line 125
    iget-object v6, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 126
    .line 127
    iget v7, v0, Lz0/k1;->g:I

    .line 128
    .line 129
    invoke-static {v6, v4, v7}, Lz0/u;->a(Ljava/util/ArrayList;II)V

    .line 130
    .line 131
    .line 132
    :goto_1
    iget v4, v0, Lz0/k1;->k:I

    .line 133
    .line 134
    add-int/2addr v4, v3

    .line 135
    iput v4, v0, Lz0/k1;->k:I

    .line 136
    .line 137
    iput-boolean v3, p0, Lz0/q;->S:Z

    .line 138
    .line 139
    iput-object v2, p0, Lz0/q;->K:Lz0/J0;

    .line 140
    .line 141
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 142
    .line 143
    iget-boolean v0, v0, Lz0/o1;->w:Z

    .line 144
    .line 145
    if-eqz v0, :cond_7

    .line 146
    .line 147
    iget-object v0, p0, Lz0/q;->H:Lz0/l1;

    .line 148
    .line 149
    invoke-virtual {v0}, Lz0/l1;->g()Lz0/o1;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iput-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 154
    .line 155
    invoke-virtual {v0}, Lz0/o1;->O()V

    .line 156
    .line 157
    .line 158
    iput-boolean v1, p0, Lz0/q;->J:Z

    .line 159
    .line 160
    iput-object v2, p0, Lz0/q;->K:Lz0/J0;

    .line 161
    .line 162
    :cond_7
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 163
    .line 164
    invoke-virtual {v0}, Lz0/o1;->d()V

    .line 165
    .line 166
    .line 167
    iget v3, v0, Lz0/o1;->t:I

    .line 168
    .line 169
    invoke-virtual {v0, p1, v5, v5, v1}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v3}, Lz0/o1;->b(I)Lz0/a;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    iput-object p1, p0, Lz0/q;->N:Lz0/a;

    .line 177
    .line 178
    invoke-virtual {p0, v1, v2}, Lz0/q;->d0(ZLz0/I0;)V

    .line 179
    .line 180
    .line 181
    return-void
.end method

.method public final Q()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lz0/q;->S()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lz0/q;->n:LAg/b;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, v0, LAg/b;->a:I

    .line 13
    .line 14
    iget-object v0, p0, Lz0/q;->t:LAg/b;

    .line 15
    .line 16
    iput v1, v0, LAg/b;->a:I

    .line 17
    .line 18
    iget-object v0, p0, Lz0/q;->x:LAg/b;

    .line 19
    .line 20
    iput v1, v0, LAg/b;->a:I

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lz0/q;->v:LF/B;

    .line 24
    .line 25
    iget-object v0, p0, Lz0/q;->O:LA0/c;

    .line 26
    .line 27
    iget-object v2, v0, LA0/c;->c:LA0/h;

    .line 28
    .line 29
    invoke-virtual {v2}, LA0/h;->h1()V

    .line 30
    .line 31
    .line 32
    iget-object v0, v0, LA0/c;->b:LA0/h;

    .line 33
    .line 34
    invoke-virtual {v0}, LA0/h;->h1()V

    .line 35
    .line 36
    .line 37
    int-to-long v2, v1

    .line 38
    iput-wide v2, p0, Lz0/q;->T:J

    .line 39
    .line 40
    iput v1, p0, Lz0/q;->A:I

    .line 41
    .line 42
    iput-boolean v1, p0, Lz0/q;->r:Z

    .line 43
    .line 44
    iput-boolean v1, p0, Lz0/q;->S:Z

    .line 45
    .line 46
    iput-boolean v1, p0, Lz0/q;->y:Z

    .line 47
    .line 48
    iput-boolean v1, p0, Lz0/q;->F:Z

    .line 49
    .line 50
    const/4 v0, -0x1

    .line 51
    iput v0, p0, Lz0/q;->z:I

    .line 52
    .line 53
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 54
    .line 55
    iget-boolean v1, v0, Lz0/k1;->f:Z

    .line 56
    .line 57
    if-nez v1, :cond_0

    .line 58
    .line 59
    invoke-virtual {v0}, Lz0/k1;->c()V

    .line 60
    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 63
    .line 64
    iget-boolean v0, v0, Lz0/o1;->w:Z

    .line 65
    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    invoke-virtual {p0}, Lz0/q;->e0()V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void
.end method

.method public final R(C)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/lang/Character;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Character;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final S()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lz0/q;->j:Lz0/I0;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lz0/q;->k:I

    .line 6
    .line 7
    iput v1, p0, Lz0/q;->l:I

    .line 8
    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    iput-wide v2, p0, Lz0/q;->T:J

    .line 12
    .line 13
    iput-boolean v1, p0, Lz0/q;->r:Z

    .line 14
    .line 15
    iget-object v2, p0, Lz0/q;->M:LA0/b;

    .line 16
    .line 17
    iput-boolean v1, v2, LA0/b;->c:Z

    .line 18
    .line 19
    iget-object v3, v2, LA0/b;->d:LAg/b;

    .line 20
    .line 21
    iput v1, v3, LAg/b;->a:I

    .line 22
    .line 23
    iput v1, v2, LA0/b;->f:I

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    iput-boolean v3, v2, LA0/b;->e:Z

    .line 27
    .line 28
    iput v1, v2, LA0/b;->g:I

    .line 29
    .line 30
    iget-object v3, v2, LA0/b;->h:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 33
    .line 34
    .line 35
    const/4 v3, -0x1

    .line 36
    iput v3, v2, LA0/b;->i:I

    .line 37
    .line 38
    iput v3, v2, LA0/b;->j:I

    .line 39
    .line 40
    iput v3, v2, LA0/b;->k:I

    .line 41
    .line 42
    iput v1, v2, LA0/b;->l:I

    .line 43
    .line 44
    iget-object v1, p0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lz0/q;->o:[I

    .line 50
    .line 51
    iput-object v0, p0, Lz0/q;->p:LF/z;

    .line 52
    .line 53
    return-void
.end method

.method public final T()Lz0/J0;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/q;->K:Lz0/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 7
    .line 8
    iget v0, v0, Lz0/k1;->i:I

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lz0/q;->U(I)Lz0/J0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final U(I)Lz0/J0;
    .locals 6

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    sget-object v1, Lz0/v;->c:Lz0/y0;

    .line 4
    .line 5
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    .line 6
    .line 7
    const/16 v3, 0xca

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, Lz0/q;->J:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 16
    .line 17
    iget v0, v0, Lz0/o1;->v:I

    .line 18
    .line 19
    :goto_0
    if-lez v0, :cond_1

    .line 20
    .line 21
    iget-object v4, p0, Lz0/q;->I:Lz0/o1;

    .line 22
    .line 23
    invoke-virtual {v4, v0}, Lz0/o1;->s(I)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-ne v4, v3, :cond_0

    .line 28
    .line 29
    iget-object v4, p0, Lz0/q;->I:Lz0/o1;

    .line 30
    .line 31
    invoke-virtual {v4, v0}, Lz0/o1;->t(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lz0/q;->I:Lz0/o1;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lz0/o1;->q(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast p1, Lz0/J0;

    .line 51
    .line 52
    iput-object p1, p0, Lz0/q;->K:Lz0/J0;

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_0
    iget-object v4, p0, Lz0/q;->I:Lz0/o1;

    .line 56
    .line 57
    iget-object v5, v4, Lz0/o1;->b:[I

    .line 58
    .line 59
    invoke-virtual {v4, v0, v5}, Lz0/o1;->G(I[I)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 65
    .line 66
    iget v0, v0, Lz0/k1;->c:I

    .line 67
    .line 68
    if-lez v0, :cond_5

    .line 69
    .line 70
    :goto_1
    if-lez p1, :cond_5

    .line 71
    .line 72
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Lz0/k1;->i(I)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-ne v0, v3, :cond_4

    .line 79
    .line 80
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 81
    .line 82
    iget-object v4, v0, Lz0/k1;->b:[I

    .line 83
    .line 84
    invoke-virtual {v0, p1, v4}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    iget-object v0, p0, Lz0/q;->v:LF/B;

    .line 95
    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    invoke-virtual {v0, p1}, LF/k;->b(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lz0/J0;

    .line 103
    .line 104
    if-nez v0, :cond_3

    .line 105
    .line 106
    :cond_2
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 107
    .line 108
    iget-object v1, v0, Lz0/k1;->b:[I

    .line 109
    .line 110
    invoke-virtual {v0, p1, v1}, Lz0/k1;->b(I[I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    move-object v0, p1

    .line 118
    check-cast v0, Lz0/J0;

    .line 119
    .line 120
    :cond_3
    iput-object v0, p0, Lz0/q;->K:Lz0/J0;

    .line 121
    .line 122
    return-object v0

    .line 123
    :cond_4
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 124
    .line 125
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    iget-object p1, p0, Lz0/q;->u:Lz0/J0;

    .line 131
    .line 132
    iput-object p1, p0, Lz0/q;->K:Lz0/J0;

    .line 133
    .line 134
    return-object p1
.end method

.method public final V()LN0/a;
    .locals 9

    .line 1
    iget-object v0, p0, Lz0/q;->b:Lz0/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/x;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, Lz0/q;->I:Lz0/o1;

    .line 15
    .line 16
    iget v3, v2, Lz0/o1;->t:I

    .line 17
    .line 18
    invoke-static {v2, v1, v3, v1}, LN0/c;->a(Lz0/o1;Ljava/lang/Integer;ILjava/lang/Integer;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/Collection;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 28
    .line 29
    iget-boolean v2, v1, Lz0/k1;->f:Z

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    iget v2, v1, Lz0/k1;->c:I

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    new-instance v2, LN0/p;

    .line 38
    .line 39
    invoke-direct {v2, v1}, LN0/p;-><init>(Lz0/k1;)V

    .line 40
    .line 41
    .line 42
    iget v3, v1, Lz0/k1;->i:I

    .line 43
    .line 44
    iget v4, v1, Lz0/k1;->l:I

    .line 45
    .line 46
    iget-object v5, v1, Lz0/k1;->b:[I

    .line 47
    .line 48
    invoke-static {v3, v5}, Lz0/n1;->c(I[I)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    sub-int/2addr v4, v6

    .line 53
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    :goto_0
    if-ltz v3, :cond_1

    .line 58
    .line 59
    invoke-virtual {v1, v3}, Lz0/k1;->k(I)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_0

    .line 64
    .line 65
    invoke-virtual {v1, v3, v5}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    goto :goto_1

    .line 70
    :cond_0
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v1, v3}, Lz0/k1;->i(I)I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    iget-object v8, v1, Lz0/k1;->a:Lz0/l1;

    .line 77
    .line 78
    invoke-virtual {v8, v3}, Lz0/l1;->s(I)Lz0/a0;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-virtual {v2, v7, v6, v8, v4}, LN0/b;->c(ILjava/lang/Object;Lz0/a0;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v3}, Lz0/k1;->a(I)Lz0/a;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v1, v3}, Lz0/k1;->q(I)I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object v1, v2, LN0/b;->a:Ljava/util/ArrayList;

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_2
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 98
    .line 99
    :goto_2
    check-cast v1, Ljava/util/Collection;

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lz0/q;->l0()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Ljava/util/Collection;

    .line 109
    .line 110
    invoke-virtual {v0, p0}, Lci/b;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    invoke-static {v0}, LBd/c;->d(Lci/b;)Lci/b;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    new-instance v0, LN0/a;

    .line 118
    .line 119
    invoke-direct {v0, p0}, LN0/a;-><init>(Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    return-object v0

    .line 123
    :cond_3
    return-object v1
.end method

.method public final W(LF/K;Loi/p;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "Check failed"

    .line 2
    .line 3
    iget-object v1, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-boolean v2, p0, Lz0/q;->F:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    const-string v2, "Reentrant composition is not supported"

    .line 10
    .line 11
    invoke-static {v2}, Lz0/v;->a(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lz0/q;->g:Lcom/google/android/gms/internal/measurement/t2;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 17
    .line 18
    .line 19
    const-string v2, "Compose:recompose"

    .line 20
    .line 21
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, LM0/g;->g()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    iput v2, p0, Lz0/q;->B:I

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    iput-object v2, p0, Lz0/q;->v:LF/B;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lz0/q;->E0(LF/K;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    iput p1, p0, Lz0/q;->k:I

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    iput-boolean v2, p0, Lz0/q;->F:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 49
    .line 50
    :try_start_1
    invoke-virtual {p0}, Lz0/q;->C0()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eq v3, p2, :cond_1

    .line 58
    .line 59
    if-eqz p2, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0, p2}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception p2

    .line 66
    goto :goto_3

    .line 67
    :cond_1
    :goto_0
    iget-object v4, p0, Lz0/q;->D:Lz0/r;

    .line 68
    .line 69
    invoke-static {}, LC4/f;->e()LB0/c;

    .line 70
    .line 71
    .line 72
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    :try_start_2
    invoke-virtual {v5, v4}, LB0/c;->e(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 74
    .line 75
    .line 76
    sget-object v4, Lz0/v;->a:Lz0/y0;

    .line 77
    .line 78
    const/16 v6, 0xc8

    .line 79
    .line 80
    if-eqz p2, :cond_2

    .line 81
    .line 82
    :try_start_3
    invoke-virtual {p0, v6, v4}, Lz0/q;->A0(ILz0/y0;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0, p2}, LFd/d;->l(Lz0/q;Loi/p;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Lz0/q;->Y(Z)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    iget-boolean p2, p0, Lz0/q;->w:Z

    .line 93
    .line 94
    if-eqz p2, :cond_3

    .line 95
    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    invoke-virtual {v3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_3

    .line 105
    .line 106
    invoke-virtual {p0, v6, v4}, Lz0/q;->A0(ILz0/y0;)V

    .line 107
    .line 108
    .line 109
    const/4 p2, 0x2

    .line 110
    invoke-static {p2, v3}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    check-cast v3, Loi/p;

    .line 114
    .line 115
    invoke-static {p0, v3}, LFd/d;->l(Lz0/q;Loi/p;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lz0/q;->Y(Z)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :catchall_1
    move-exception p2

    .line 123
    goto :goto_2

    .line 124
    :cond_3
    invoke-virtual {p0}, Lz0/q;->w0()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 125
    .line 126
    .line 127
    :goto_1
    :try_start_4
    iget p2, v5, LB0/c;->c:I

    .line 128
    .line 129
    sub-int/2addr p2, v2

    .line 130
    invoke-virtual {v5, p2}, LB0/c;->t(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lz0/q;->c0()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 134
    .line 135
    .line 136
    :try_start_5
    iput-boolean p1, p0, Lz0/q;->F:Z

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, Lz0/q;->I:Lz0/o1;

    .line 142
    .line 143
    iget-boolean p1, p1, Lz0/o1;->w:Z

    .line 144
    .line 145
    if-nez p1, :cond_4

    .line 146
    .line 147
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_4
    invoke-virtual {p0}, Lz0/q;->e0()V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 154
    .line 155
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :goto_2
    :try_start_6
    iget v3, v5, LB0/c;->c:I

    .line 160
    .line 161
    sub-int/2addr v3, v2

    .line 162
    invoke-virtual {v5, v3}, LB0/c;->t(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 166
    :goto_3
    :try_start_7
    new-instance v2, LF7/v;

    .line 167
    .line 168
    const/4 v3, 0x7

    .line 169
    invoke-direct {v2, p0, v3}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    invoke-static {p2, v2}, LG/b;->o(Ljava/lang/Throwable;Loi/a;)Z

    .line 173
    .line 174
    .line 175
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 176
    :catchall_2
    move-exception p2

    .line 177
    :try_start_8
    iput-boolean p1, p0, Lz0/q;->F:Z

    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Lz0/q;->Q()V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lz0/q;->I:Lz0/o1;

    .line 186
    .line 187
    iget-boolean p1, p1, Lz0/o1;->w:Z

    .line 188
    .line 189
    if-nez p1, :cond_5

    .line 190
    .line 191
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :cond_5
    invoke-virtual {p0}, Lz0/q;->e0()V

    .line 195
    .line 196
    .line 197
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 198
    :catchall_3
    move-exception p0

    .line 199
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 200
    .line 201
    .line 202
    throw p0
.end method

.method public final X(II)V
    .locals 1

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    if-eq p1, p2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0, p2}, Lz0/q;->X(II)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lz0/q;->G:Lz0/k1;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lz0/k1;->l(I)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    iget-object p2, p0, Lz0/q;->G:Lz0/k1;

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lz0/k1;->n(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p0, p0, Lz0/q;->M:LA0/b;

    .line 29
    .line 30
    invoke-virtual {p0}, LA0/b;->d()V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LA0/b;->h:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final Y(Z)V
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lz0/q;->n:LAg/b;

    .line 4
    .line 5
    iget-object v2, v1, LAg/b;->b:Ljava/io/Serializable;

    .line 6
    .line 7
    check-cast v2, [I

    .line 8
    .line 9
    iget v3, v1, LAg/b;->a:I

    .line 10
    .line 11
    add-int/lit8 v3, v3, -0x2

    .line 12
    .line 13
    aget v2, v2, v3

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    sub-int/2addr v2, v3

    .line 17
    iget-boolean v4, v0, Lz0/q;->S:Z

    .line 18
    .line 19
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 20
    .line 21
    const/4 v6, 0x3

    .line 22
    const/4 v7, 0x0

    .line 23
    const/16 v8, 0xcf

    .line 24
    .line 25
    if-eqz v4, :cond_3

    .line 26
    .line 27
    iget-object v4, v0, Lz0/q;->I:Lz0/o1;

    .line 28
    .line 29
    iget v9, v4, Lz0/o1;->v:I

    .line 30
    .line 31
    invoke-virtual {v4, v9}, Lz0/o1;->s(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v10, v0, Lz0/q;->I:Lz0/o1;

    .line 36
    .line 37
    invoke-virtual {v10, v9}, Lz0/o1;->t(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    iget-object v11, v0, Lz0/q;->I:Lz0/o1;

    .line 42
    .line 43
    invoke-virtual {v11, v9}, Lz0/o1;->q(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    if-nez v10, :cond_1

    .line 48
    .line 49
    if-eqz v9, :cond_0

    .line 50
    .line 51
    if-ne v4, v8, :cond_0

    .line 52
    .line 53
    invoke-virtual {v9, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_0

    .line 58
    .line 59
    invoke-virtual {v9}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    iget-wide v8, v0, Lz0/q;->T:J

    .line 64
    .line 65
    int-to-long v10, v2

    .line 66
    xor-long/2addr v8, v10

    .line 67
    invoke-static {v8, v9, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 68
    .line 69
    .line 70
    move-result-wide v8

    .line 71
    int-to-long v4, v4

    .line 72
    xor-long/2addr v4, v8

    .line 73
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    iput-wide v4, v0, Lz0/q;->T:J

    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_0
    iget-wide v8, v0, Lz0/q;->T:J

    .line 82
    .line 83
    int-to-long v10, v2

    .line 84
    xor-long/2addr v8, v10

    .line 85
    invoke-static {v8, v9, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 86
    .line 87
    .line 88
    move-result-wide v8

    .line 89
    int-to-long v4, v4

    .line 90
    xor-long/2addr v4, v8

    .line 91
    :goto_0
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    iput-wide v4, v0, Lz0/q;->T:J

    .line 96
    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :cond_1
    instance-of v2, v10, Ljava/lang/Enum;

    .line 100
    .line 101
    if-eqz v2, :cond_2

    .line 102
    .line 103
    check-cast v10, Ljava/lang/Enum;

    .line 104
    .line 105
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    :goto_1
    iget-wide v4, v0, Lz0/q;->T:J

    .line 110
    .line 111
    int-to-long v8, v7

    .line 112
    xor-long/2addr v4, v8

    .line 113
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 114
    .line 115
    .line 116
    move-result-wide v4

    .line 117
    int-to-long v8, v2

    .line 118
    xor-long/2addr v4, v8

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    invoke-virtual {v10}, Ljava/lang/Object;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    goto :goto_1

    .line 125
    :cond_3
    iget-object v4, v0, Lz0/q;->G:Lz0/k1;

    .line 126
    .line 127
    iget v9, v4, Lz0/k1;->i:I

    .line 128
    .line 129
    invoke-virtual {v4, v9}, Lz0/k1;->i(I)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    iget-object v10, v0, Lz0/q;->G:Lz0/k1;

    .line 134
    .line 135
    iget-object v11, v10, Lz0/k1;->b:[I

    .line 136
    .line 137
    invoke-virtual {v10, v9, v11}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    iget-object v11, v0, Lz0/q;->G:Lz0/k1;

    .line 142
    .line 143
    iget-object v12, v11, Lz0/k1;->b:[I

    .line 144
    .line 145
    invoke-virtual {v11, v9, v12}, Lz0/k1;->b(I[I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    if-nez v10, :cond_5

    .line 150
    .line 151
    if-eqz v9, :cond_4

    .line 152
    .line 153
    if-ne v4, v8, :cond_4

    .line 154
    .line 155
    invoke-virtual {v9, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-nez v5, :cond_4

    .line 160
    .line 161
    invoke-virtual {v9}, Ljava/lang/Object;->hashCode()I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    iget-wide v8, v0, Lz0/q;->T:J

    .line 166
    .line 167
    int-to-long v10, v2

    .line 168
    xor-long/2addr v8, v10

    .line 169
    invoke-static {v8, v9, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 170
    .line 171
    .line 172
    move-result-wide v8

    .line 173
    int-to-long v4, v4

    .line 174
    xor-long/2addr v4, v8

    .line 175
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 176
    .line 177
    .line 178
    move-result-wide v4

    .line 179
    iput-wide v4, v0, Lz0/q;->T:J

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_4
    iget-wide v8, v0, Lz0/q;->T:J

    .line 183
    .line 184
    int-to-long v10, v2

    .line 185
    xor-long/2addr v8, v10

    .line 186
    invoke-static {v8, v9, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 187
    .line 188
    .line 189
    move-result-wide v8

    .line 190
    int-to-long v4, v4

    .line 191
    xor-long/2addr v4, v8

    .line 192
    :goto_2
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 193
    .line 194
    .line 195
    move-result-wide v4

    .line 196
    iput-wide v4, v0, Lz0/q;->T:J

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_5
    instance-of v2, v10, Ljava/lang/Enum;

    .line 200
    .line 201
    if-eqz v2, :cond_6

    .line 202
    .line 203
    check-cast v10, Ljava/lang/Enum;

    .line 204
    .line 205
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    :goto_3
    iget-wide v4, v0, Lz0/q;->T:J

    .line 210
    .line 211
    int-to-long v8, v7

    .line 212
    xor-long/2addr v4, v8

    .line 213
    invoke-static {v4, v5, v6}, Ljava/lang/Long;->rotateRight(JI)J

    .line 214
    .line 215
    .line 216
    move-result-wide v4

    .line 217
    int-to-long v8, v2

    .line 218
    xor-long/2addr v4, v8

    .line 219
    goto :goto_2

    .line 220
    :cond_6
    invoke-virtual {v10}, Ljava/lang/Object;->hashCode()I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    goto :goto_3

    .line 225
    :goto_4
    iget v2, v0, Lz0/q;->l:I

    .line 226
    .line 227
    iget-object v4, v0, Lz0/q;->j:Lz0/I0;

    .line 228
    .line 229
    iget-object v5, v0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 230
    .line 231
    iget-object v9, v0, Lz0/q;->M:LA0/b;

    .line 232
    .line 233
    if-eqz v4, :cond_22

    .line 234
    .line 235
    iget-object v10, v4, Lz0/I0;->a:Ljava/util/ArrayList;

    .line 236
    .line 237
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 238
    .line 239
    .line 240
    move-result v11

    .line 241
    if-lez v11, :cond_22

    .line 242
    .line 243
    iget-object v11, v4, Lz0/I0;->d:Ljava/util/ArrayList;

    .line 244
    .line 245
    new-instance v12, Ljava/util/HashSet;

    .line 246
    .line 247
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 248
    .line 249
    .line 250
    move-result v13

    .line 251
    invoke-direct {v12, v13}, Ljava/util/HashSet;-><init>(I)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 255
    .line 256
    .line 257
    move-result v13

    .line 258
    move v14, v7

    .line 259
    :goto_5
    if-ge v14, v13, :cond_7

    .line 260
    .line 261
    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v15

    .line 265
    invoke-virtual {v12, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    add-int/lit8 v14, v14, 0x1

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_7
    new-instance v13, Ljava/util/LinkedHashSet;

    .line 272
    .line 273
    invoke-direct {v13}, Ljava/util/LinkedHashSet;-><init>()V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 277
    .line 278
    .line 279
    move-result v14

    .line 280
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 281
    .line 282
    .line 283
    move-result v15

    .line 284
    move/from16 v18, v3

    .line 285
    .line 286
    move/from16 v16, v6

    .line 287
    .line 288
    move v3, v7

    .line 289
    move v6, v3

    .line 290
    move v8, v6

    .line 291
    const/16 v17, -0x1

    .line 292
    .line 293
    :goto_6
    if-ge v6, v15, :cond_21

    .line 294
    .line 295
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v19

    .line 299
    move-object/from16 v7, v19

    .line 300
    .line 301
    check-cast v7, Lz0/e0;

    .line 302
    .line 303
    invoke-virtual {v12, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v19

    .line 307
    move-object/from16 v20, v1

    .line 308
    .line 309
    iget-object v1, v4, Lz0/I0;->e:LF/B;

    .line 310
    .line 311
    move/from16 v21, v6

    .line 312
    .line 313
    iget v6, v4, Lz0/I0;->b:I

    .line 314
    .line 315
    if-nez v19, :cond_9

    .line 316
    .line 317
    move/from16 v19, v6

    .line 318
    .line 319
    iget v6, v7, Lz0/e0;->c:I

    .line 320
    .line 321
    invoke-virtual {v1, v6}, LF/k;->b(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    check-cast v1, Lz0/Y;

    .line 326
    .line 327
    if-eqz v1, :cond_8

    .line 328
    .line 329
    iget v1, v1, Lz0/Y;->b:I

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_8
    move/from16 v1, v17

    .line 333
    .line 334
    :goto_7
    add-int v1, v1, v19

    .line 335
    .line 336
    iget v6, v7, Lz0/e0;->d:I

    .line 337
    .line 338
    invoke-virtual {v9, v1, v6}, LA0/b;->g(II)V

    .line 339
    .line 340
    .line 341
    iget v1, v7, Lz0/e0;->c:I

    .line 342
    .line 343
    const/4 v6, 0x0

    .line 344
    invoke-virtual {v4, v1, v6}, Lz0/I0;->a(II)Z

    .line 345
    .line 346
    .line 347
    iget v6, v9, LA0/b;->f:I

    .line 348
    .line 349
    iget-object v7, v9, LA0/b;->a:Lz0/q;

    .line 350
    .line 351
    iget-object v7, v7, Lz0/q;->G:Lz0/k1;

    .line 352
    .line 353
    iget v7, v7, Lz0/k1;->g:I

    .line 354
    .line 355
    sub-int v7, v1, v7

    .line 356
    .line 357
    add-int/2addr v7, v6

    .line 358
    iput v7, v9, LA0/b;->f:I

    .line 359
    .line 360
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 361
    .line 362
    invoke-virtual {v6, v1}, Lz0/k1;->r(I)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Lz0/q;->p0()V

    .line 366
    .line 367
    .line 368
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 369
    .line 370
    invoke-virtual {v6}, Lz0/k1;->s()I

    .line 371
    .line 372
    .line 373
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 374
    .line 375
    iget-object v6, v6, Lz0/k1;->b:[I

    .line 376
    .line 377
    mul-int/lit8 v7, v1, 0x5

    .line 378
    .line 379
    add-int/lit8 v7, v7, 0x3

    .line 380
    .line 381
    aget v6, v6, v7

    .line 382
    .line 383
    add-int/2addr v6, v1

    .line 384
    invoke-static {v5, v1, v6}, Lz0/u;->a(Ljava/util/ArrayList;II)V

    .line 385
    .line 386
    .line 387
    :goto_8
    add-int/lit8 v6, v21, 0x1

    .line 388
    .line 389
    move-object/from16 v1, v20

    .line 390
    .line 391
    :goto_9
    const/4 v7, 0x0

    .line 392
    goto :goto_6

    .line 393
    :cond_9
    move/from16 v19, v6

    .line 394
    .line 395
    invoke-interface {v13, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v6

    .line 399
    if-eqz v6, :cond_a

    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_a
    if-ge v8, v14, :cond_20

    .line 403
    .line 404
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    check-cast v6, Lz0/e0;

    .line 409
    .line 410
    if-eq v6, v7, :cond_1e

    .line 411
    .line 412
    iget v7, v6, Lz0/e0;->c:I

    .line 413
    .line 414
    invoke-virtual {v1, v7}, LF/k;->b(I)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    check-cast v7, Lz0/Y;

    .line 419
    .line 420
    if-eqz v7, :cond_b

    .line 421
    .line 422
    iget v7, v7, Lz0/Y;->b:I

    .line 423
    .line 424
    goto :goto_a

    .line 425
    :cond_b
    move/from16 v7, v17

    .line 426
    .line 427
    :goto_a
    invoke-interface {v13, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-object/from16 v22, v4

    .line 431
    .line 432
    if-eq v7, v3, :cond_1c

    .line 433
    .line 434
    iget v4, v6, Lz0/e0;->c:I

    .line 435
    .line 436
    invoke-virtual {v1, v4}, LF/k;->b(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    check-cast v4, Lz0/Y;

    .line 441
    .line 442
    if-eqz v4, :cond_c

    .line 443
    .line 444
    iget v4, v4, Lz0/Y;->c:I

    .line 445
    .line 446
    :goto_b
    move/from16 v23, v8

    .line 447
    .line 448
    goto :goto_c

    .line 449
    :cond_c
    iget v4, v6, Lz0/e0;->d:I

    .line 450
    .line 451
    goto :goto_b

    .line 452
    :goto_c
    add-int v8, v7, v19

    .line 453
    .line 454
    move-object/from16 v24, v10

    .line 455
    .line 456
    add-int v10, v3, v19

    .line 457
    .line 458
    if-lez v4, :cond_f

    .line 459
    .line 460
    move-object/from16 v19, v11

    .line 461
    .line 462
    iget v11, v9, LA0/b;->l:I

    .line 463
    .line 464
    if-lez v11, :cond_d

    .line 465
    .line 466
    move/from16 v25, v11

    .line 467
    .line 468
    iget v11, v9, LA0/b;->j:I

    .line 469
    .line 470
    move-object/from16 v26, v12

    .line 471
    .line 472
    sub-int v12, v8, v25

    .line 473
    .line 474
    if-ne v11, v12, :cond_e

    .line 475
    .line 476
    iget v11, v9, LA0/b;->k:I

    .line 477
    .line 478
    sub-int v12, v10, v25

    .line 479
    .line 480
    if-ne v11, v12, :cond_e

    .line 481
    .line 482
    add-int v11, v25, v4

    .line 483
    .line 484
    iput v11, v9, LA0/b;->l:I

    .line 485
    .line 486
    goto :goto_d

    .line 487
    :cond_d
    move-object/from16 v26, v12

    .line 488
    .line 489
    :cond_e
    invoke-virtual {v9}, LA0/b;->d()V

    .line 490
    .line 491
    .line 492
    iput v8, v9, LA0/b;->j:I

    .line 493
    .line 494
    iput v10, v9, LA0/b;->k:I

    .line 495
    .line 496
    iput v4, v9, LA0/b;->l:I

    .line 497
    .line 498
    goto :goto_d

    .line 499
    :cond_f
    move-object/from16 v19, v11

    .line 500
    .line 501
    move-object/from16 v26, v12

    .line 502
    .line 503
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 504
    .line 505
    .line 506
    :goto_d
    const-wide/16 v27, 0xff

    .line 507
    .line 508
    const-wide v29, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    if-le v7, v3, :cond_16

    .line 514
    .line 515
    const/16 v25, 0x7

    .line 516
    .line 517
    iget-object v8, v1, LF/k;->c:[Ljava/lang/Object;

    .line 518
    .line 519
    const-wide/16 v31, 0x80

    .line 520
    .line 521
    iget-object v10, v1, LF/k;->a:[J

    .line 522
    .line 523
    array-length v11, v10

    .line 524
    add-int/lit8 v11, v11, -0x2

    .line 525
    .line 526
    if-ltz v11, :cond_15

    .line 527
    .line 528
    move-object/from16 v34, v13

    .line 529
    .line 530
    move/from16 v35, v14

    .line 531
    .line 532
    const/4 v12, 0x0

    .line 533
    :goto_e
    const/16 v33, 0x8

    .line 534
    .line 535
    aget-wide v13, v10, v12

    .line 536
    .line 537
    move/from16 v37, v4

    .line 538
    .line 539
    move-object/from16 v36, v5

    .line 540
    .line 541
    not-long v4, v13

    .line 542
    shl-long v4, v4, v25

    .line 543
    .line 544
    and-long/2addr v4, v13

    .line 545
    and-long v4, v4, v29

    .line 546
    .line 547
    cmp-long v4, v4, v29

    .line 548
    .line 549
    if-eqz v4, :cond_14

    .line 550
    .line 551
    sub-int v4, v12, v11

    .line 552
    .line 553
    not-int v4, v4

    .line 554
    ushr-int/lit8 v4, v4, 0x1f

    .line 555
    .line 556
    rsub-int/lit8 v4, v4, 0x8

    .line 557
    .line 558
    const/4 v5, 0x0

    .line 559
    :goto_f
    if-ge v5, v4, :cond_13

    .line 560
    .line 561
    and-long v38, v13, v27

    .line 562
    .line 563
    cmp-long v38, v38, v31

    .line 564
    .line 565
    if-gez v38, :cond_11

    .line 566
    .line 567
    shl-int/lit8 v38, v12, 0x3

    .line 568
    .line 569
    add-int v38, v38, v5

    .line 570
    .line 571
    aget-object v38, v8, v38

    .line 572
    .line 573
    move/from16 v39, v5

    .line 574
    .line 575
    move-object/from16 v5, v38

    .line 576
    .line 577
    check-cast v5, Lz0/Y;

    .line 578
    .line 579
    move-object/from16 v38, v8

    .line 580
    .line 581
    iget v8, v5, Lz0/Y;->b:I

    .line 582
    .line 583
    move-object/from16 v40, v10

    .line 584
    .line 585
    if-gt v7, v8, :cond_10

    .line 586
    .line 587
    add-int v10, v7, v37

    .line 588
    .line 589
    if-ge v8, v10, :cond_10

    .line 590
    .line 591
    sub-int/2addr v8, v7

    .line 592
    add-int/2addr v8, v3

    .line 593
    iput v8, v5, Lz0/Y;->b:I

    .line 594
    .line 595
    goto :goto_10

    .line 596
    :cond_10
    if-gt v3, v8, :cond_12

    .line 597
    .line 598
    if-ge v8, v7, :cond_12

    .line 599
    .line 600
    add-int v8, v8, v37

    .line 601
    .line 602
    iput v8, v5, Lz0/Y;->b:I

    .line 603
    .line 604
    goto :goto_10

    .line 605
    :cond_11
    move/from16 v39, v5

    .line 606
    .line 607
    move-object/from16 v38, v8

    .line 608
    .line 609
    move-object/from16 v40, v10

    .line 610
    .line 611
    :cond_12
    :goto_10
    shr-long v13, v13, v33

    .line 612
    .line 613
    add-int/lit8 v5, v39, 0x1

    .line 614
    .line 615
    move-object/from16 v8, v38

    .line 616
    .line 617
    move-object/from16 v10, v40

    .line 618
    .line 619
    goto :goto_f

    .line 620
    :cond_13
    move-object/from16 v38, v8

    .line 621
    .line 622
    move-object/from16 v40, v10

    .line 623
    .line 624
    move/from16 v5, v33

    .line 625
    .line 626
    if-ne v4, v5, :cond_1d

    .line 627
    .line 628
    goto :goto_11

    .line 629
    :cond_14
    move-object/from16 v38, v8

    .line 630
    .line 631
    move-object/from16 v40, v10

    .line 632
    .line 633
    :goto_11
    if-eq v12, v11, :cond_1d

    .line 634
    .line 635
    add-int/lit8 v12, v12, 0x1

    .line 636
    .line 637
    move-object/from16 v5, v36

    .line 638
    .line 639
    move/from16 v4, v37

    .line 640
    .line 641
    move-object/from16 v8, v38

    .line 642
    .line 643
    move-object/from16 v10, v40

    .line 644
    .line 645
    goto :goto_e

    .line 646
    :cond_15
    move-object/from16 v36, v5

    .line 647
    .line 648
    goto/16 :goto_17

    .line 649
    .line 650
    :cond_16
    move/from16 v37, v4

    .line 651
    .line 652
    move-object/from16 v36, v5

    .line 653
    .line 654
    move-object/from16 v34, v13

    .line 655
    .line 656
    move/from16 v35, v14

    .line 657
    .line 658
    const/16 v25, 0x7

    .line 659
    .line 660
    const-wide/16 v31, 0x80

    .line 661
    .line 662
    if-le v3, v7, :cond_1d

    .line 663
    .line 664
    iget-object v4, v1, LF/k;->c:[Ljava/lang/Object;

    .line 665
    .line 666
    iget-object v5, v1, LF/k;->a:[J

    .line 667
    .line 668
    array-length v8, v5

    .line 669
    add-int/lit8 v8, v8, -0x2

    .line 670
    .line 671
    if-ltz v8, :cond_1d

    .line 672
    .line 673
    const/4 v10, 0x0

    .line 674
    :goto_12
    aget-wide v11, v5, v10

    .line 675
    .line 676
    not-long v13, v11

    .line 677
    shl-long v13, v13, v25

    .line 678
    .line 679
    and-long/2addr v13, v11

    .line 680
    and-long v13, v13, v29

    .line 681
    .line 682
    cmp-long v13, v13, v29

    .line 683
    .line 684
    if-eqz v13, :cond_1b

    .line 685
    .line 686
    sub-int v13, v10, v8

    .line 687
    .line 688
    not-int v13, v13

    .line 689
    ushr-int/lit8 v13, v13, 0x1f

    .line 690
    .line 691
    const/16 v33, 0x8

    .line 692
    .line 693
    rsub-int/lit8 v13, v13, 0x8

    .line 694
    .line 695
    const/4 v14, 0x0

    .line 696
    :goto_13
    if-ge v14, v13, :cond_1a

    .line 697
    .line 698
    and-long v38, v11, v27

    .line 699
    .line 700
    cmp-long v38, v38, v31

    .line 701
    .line 702
    if-gez v38, :cond_19

    .line 703
    .line 704
    shl-int/lit8 v38, v10, 0x3

    .line 705
    .line 706
    add-int v38, v38, v14

    .line 707
    .line 708
    aget-object v38, v4, v38

    .line 709
    .line 710
    move-object/from16 v39, v4

    .line 711
    .line 712
    move-object/from16 v4, v38

    .line 713
    .line 714
    check-cast v4, Lz0/Y;

    .line 715
    .line 716
    move-object/from16 v38, v5

    .line 717
    .line 718
    iget v5, v4, Lz0/Y;->b:I

    .line 719
    .line 720
    move/from16 v40, v7

    .line 721
    .line 722
    if-gt v7, v5, :cond_17

    .line 723
    .line 724
    add-int v7, v40, v37

    .line 725
    .line 726
    if-ge v5, v7, :cond_17

    .line 727
    .line 728
    sub-int v5, v5, v40

    .line 729
    .line 730
    add-int/2addr v5, v3

    .line 731
    iput v5, v4, Lz0/Y;->b:I

    .line 732
    .line 733
    goto :goto_14

    .line 734
    :cond_17
    add-int/lit8 v7, v40, 0x1

    .line 735
    .line 736
    if-gt v7, v5, :cond_18

    .line 737
    .line 738
    if-ge v5, v3, :cond_18

    .line 739
    .line 740
    sub-int v5, v5, v37

    .line 741
    .line 742
    iput v5, v4, Lz0/Y;->b:I

    .line 743
    .line 744
    :cond_18
    :goto_14
    const/16 v5, 0x8

    .line 745
    .line 746
    goto :goto_15

    .line 747
    :cond_19
    move-object/from16 v39, v4

    .line 748
    .line 749
    move-object/from16 v38, v5

    .line 750
    .line 751
    move/from16 v40, v7

    .line 752
    .line 753
    goto :goto_14

    .line 754
    :goto_15
    shr-long/2addr v11, v5

    .line 755
    add-int/lit8 v14, v14, 0x1

    .line 756
    .line 757
    move-object/from16 v5, v38

    .line 758
    .line 759
    move-object/from16 v4, v39

    .line 760
    .line 761
    move/from16 v7, v40

    .line 762
    .line 763
    goto :goto_13

    .line 764
    :cond_1a
    move-object/from16 v39, v4

    .line 765
    .line 766
    move-object/from16 v38, v5

    .line 767
    .line 768
    move/from16 v40, v7

    .line 769
    .line 770
    const/16 v5, 0x8

    .line 771
    .line 772
    if-ne v13, v5, :cond_1d

    .line 773
    .line 774
    goto :goto_16

    .line 775
    :cond_1b
    move-object/from16 v39, v4

    .line 776
    .line 777
    move-object/from16 v38, v5

    .line 778
    .line 779
    move/from16 v40, v7

    .line 780
    .line 781
    const/16 v5, 0x8

    .line 782
    .line 783
    :goto_16
    if-eq v10, v8, :cond_1d

    .line 784
    .line 785
    add-int/lit8 v10, v10, 0x1

    .line 786
    .line 787
    move-object/from16 v5, v38

    .line 788
    .line 789
    move-object/from16 v4, v39

    .line 790
    .line 791
    move/from16 v7, v40

    .line 792
    .line 793
    goto :goto_12

    .line 794
    :cond_1c
    move-object/from16 v36, v5

    .line 795
    .line 796
    move/from16 v23, v8

    .line 797
    .line 798
    move-object/from16 v24, v10

    .line 799
    .line 800
    move-object/from16 v19, v11

    .line 801
    .line 802
    move-object/from16 v26, v12

    .line 803
    .line 804
    :goto_17
    move-object/from16 v34, v13

    .line 805
    .line 806
    move/from16 v35, v14

    .line 807
    .line 808
    :cond_1d
    move/from16 v4, v21

    .line 809
    .line 810
    goto :goto_18

    .line 811
    :cond_1e
    move-object/from16 v22, v4

    .line 812
    .line 813
    move-object/from16 v36, v5

    .line 814
    .line 815
    move/from16 v23, v8

    .line 816
    .line 817
    move-object/from16 v24, v10

    .line 818
    .line 819
    move-object/from16 v19, v11

    .line 820
    .line 821
    move-object/from16 v26, v12

    .line 822
    .line 823
    move-object/from16 v34, v13

    .line 824
    .line 825
    move/from16 v35, v14

    .line 826
    .line 827
    add-int/lit8 v4, v21, 0x1

    .line 828
    .line 829
    :goto_18
    add-int/lit8 v8, v23, 0x1

    .line 830
    .line 831
    iget v5, v6, Lz0/e0;->c:I

    .line 832
    .line 833
    invoke-virtual {v1, v5}, LF/k;->b(I)Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v1

    .line 837
    check-cast v1, Lz0/Y;

    .line 838
    .line 839
    if-eqz v1, :cond_1f

    .line 840
    .line 841
    iget v1, v1, Lz0/Y;->c:I

    .line 842
    .line 843
    goto :goto_19

    .line 844
    :cond_1f
    iget v1, v6, Lz0/e0;->d:I

    .line 845
    .line 846
    :goto_19
    add-int/2addr v3, v1

    .line 847
    move v6, v4

    .line 848
    move-object/from16 v11, v19

    .line 849
    .line 850
    move-object/from16 v1, v20

    .line 851
    .line 852
    move-object/from16 v4, v22

    .line 853
    .line 854
    move-object/from16 v10, v24

    .line 855
    .line 856
    move-object/from16 v12, v26

    .line 857
    .line 858
    move-object/from16 v13, v34

    .line 859
    .line 860
    move/from16 v14, v35

    .line 861
    .line 862
    move-object/from16 v5, v36

    .line 863
    .line 864
    goto/16 :goto_9

    .line 865
    .line 866
    :cond_20
    move/from16 v23, v8

    .line 867
    .line 868
    move-object/from16 v1, v20

    .line 869
    .line 870
    move/from16 v6, v21

    .line 871
    .line 872
    goto/16 :goto_9

    .line 873
    .line 874
    :cond_21
    move-object/from16 v20, v1

    .line 875
    .line 876
    move-object/from16 v36, v5

    .line 877
    .line 878
    move-object/from16 v24, v10

    .line 879
    .line 880
    invoke-virtual {v9}, LA0/b;->d()V

    .line 881
    .line 882
    .line 883
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->size()I

    .line 884
    .line 885
    .line 886
    move-result v1

    .line 887
    if-lez v1, :cond_23

    .line 888
    .line 889
    iget-object v1, v0, Lz0/q;->G:Lz0/k1;

    .line 890
    .line 891
    iget v3, v1, Lz0/k1;->h:I

    .line 892
    .line 893
    iget v4, v9, LA0/b;->f:I

    .line 894
    .line 895
    iget-object v5, v9, LA0/b;->a:Lz0/q;

    .line 896
    .line 897
    iget-object v5, v5, Lz0/q;->G:Lz0/k1;

    .line 898
    .line 899
    iget v5, v5, Lz0/k1;->g:I

    .line 900
    .line 901
    sub-int/2addr v3, v5

    .line 902
    add-int/2addr v3, v4

    .line 903
    iput v3, v9, LA0/b;->f:I

    .line 904
    .line 905
    invoke-virtual {v1}, Lz0/k1;->t()V

    .line 906
    .line 907
    .line 908
    goto :goto_1a

    .line 909
    :cond_22
    move-object/from16 v20, v1

    .line 910
    .line 911
    move/from16 v18, v3

    .line 912
    .line 913
    move-object/from16 v36, v5

    .line 914
    .line 915
    const/16 v17, -0x1

    .line 916
    .line 917
    :cond_23
    :goto_1a
    iget-boolean v1, v0, Lz0/q;->S:Z

    .line 918
    .line 919
    if-nez v1, :cond_25

    .line 920
    .line 921
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 922
    .line 923
    iget v4, v3, Lz0/k1;->m:I

    .line 924
    .line 925
    iget v3, v3, Lz0/k1;->l:I

    .line 926
    .line 927
    sub-int/2addr v4, v3

    .line 928
    if-lez v4, :cond_25

    .line 929
    .line 930
    if-lez v4, :cond_24

    .line 931
    .line 932
    const/4 v6, 0x0

    .line 933
    invoke-virtual {v9, v6}, LA0/b;->e(Z)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v9}, LA0/b;->f()V

    .line 937
    .line 938
    .line 939
    iget-object v3, v9, LA0/b;->b:LA0/a;

    .line 940
    .line 941
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 942
    .line 943
    .line 944
    sget-object v5, LA0/d$D;->c:LA0/d$D;

    .line 945
    .line 946
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 947
    .line 948
    invoke-virtual {v3, v5}, LA0/h;->l1(LA0/d;)V

    .line 949
    .line 950
    .line 951
    iget-object v5, v3, LA0/h;->d:[I

    .line 952
    .line 953
    iget v6, v3, LA0/h;->e:I

    .line 954
    .line 955
    iget-object v7, v3, LA0/h;->b:[LA0/d;

    .line 956
    .line 957
    iget v3, v3, LA0/h;->c:I

    .line 958
    .line 959
    add-int/lit8 v3, v3, -0x1

    .line 960
    .line 961
    aget-object v3, v7, v3

    .line 962
    .line 963
    iget v3, v3, LA0/d;->a:I

    .line 964
    .line 965
    sub-int/2addr v6, v3

    .line 966
    aput v4, v5, v6

    .line 967
    .line 968
    goto :goto_1b

    .line 969
    :cond_24
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 970
    .line 971
    .line 972
    :cond_25
    :goto_1b
    iget v3, v0, Lz0/q;->k:I

    .line 973
    .line 974
    :goto_1c
    iget-object v4, v0, Lz0/q;->G:Lz0/k1;

    .line 975
    .line 976
    iget v5, v4, Lz0/k1;->k:I

    .line 977
    .line 978
    if-lez v5, :cond_26

    .line 979
    .line 980
    goto :goto_1d

    .line 981
    :cond_26
    iget v5, v4, Lz0/k1;->g:I

    .line 982
    .line 983
    iget v4, v4, Lz0/k1;->h:I

    .line 984
    .line 985
    if-ne v5, v4, :cond_34

    .line 986
    .line 987
    :goto_1d
    if-eqz v1, :cond_2d

    .line 988
    .line 989
    if-eqz p1, :cond_28

    .line 990
    .line 991
    iget-object v2, v0, Lz0/q;->O:LA0/c;

    .line 992
    .line 993
    iget-object v3, v2, LA0/c;->c:LA0/h;

    .line 994
    .line 995
    invoke-virtual {v3}, LA0/h;->k1()Z

    .line 996
    .line 997
    .line 998
    move-result v4

    .line 999
    if-nez v4, :cond_27

    .line 1000
    .line 1001
    const-string v4, "Cannot end node insertion, there are no pending operations that can be realized."

    .line 1002
    .line 1003
    invoke-static {v4}, Lz0/v;->a(Ljava/lang/String;)V

    .line 1004
    .line 1005
    .line 1006
    :cond_27
    iget-object v4, v3, LA0/h;->b:[LA0/d;

    .line 1007
    .line 1008
    iget v5, v3, LA0/h;->c:I

    .line 1009
    .line 1010
    add-int/lit8 v5, v5, -0x1

    .line 1011
    .line 1012
    iput v5, v3, LA0/h;->c:I

    .line 1013
    .line 1014
    aget-object v6, v4, v5

    .line 1015
    .line 1016
    const/4 v7, 0x0

    .line 1017
    aput-object v7, v4, v5

    .line 1018
    .line 1019
    iget-object v2, v2, LA0/c;->b:LA0/h;

    .line 1020
    .line 1021
    invoke-virtual {v2, v6}, LA0/h;->l1(LA0/d;)V

    .line 1022
    .line 1023
    .line 1024
    iget-object v4, v3, LA0/h;->f:[Ljava/lang/Object;

    .line 1025
    .line 1026
    iget-object v5, v2, LA0/h;->f:[Ljava/lang/Object;

    .line 1027
    .line 1028
    iget v8, v2, LA0/h;->g:I

    .line 1029
    .line 1030
    iget v10, v6, LA0/d;->b:I

    .line 1031
    .line 1032
    sub-int/2addr v8, v10

    .line 1033
    iget v11, v3, LA0/h;->g:I

    .line 1034
    .line 1035
    sub-int v12, v11, v10

    .line 1036
    .line 1037
    sub-int/2addr v11, v12

    .line 1038
    invoke-static {v4, v12, v5, v8, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1039
    .line 1040
    .line 1041
    iget-object v4, v3, LA0/h;->f:[Ljava/lang/Object;

    .line 1042
    .line 1043
    iget v5, v3, LA0/h;->g:I

    .line 1044
    .line 1045
    sub-int v8, v5, v10

    .line 1046
    .line 1047
    invoke-static {v4, v8, v5, v7}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 1048
    .line 1049
    .line 1050
    iget-object v4, v3, LA0/h;->d:[I

    .line 1051
    .line 1052
    iget-object v5, v2, LA0/h;->d:[I

    .line 1053
    .line 1054
    iget v2, v2, LA0/h;->e:I

    .line 1055
    .line 1056
    iget v6, v6, LA0/d;->a:I

    .line 1057
    .line 1058
    sub-int/2addr v2, v6

    .line 1059
    iget v7, v3, LA0/h;->e:I

    .line 1060
    .line 1061
    sub-int v8, v7, v6

    .line 1062
    .line 1063
    invoke-static {v2, v8, v7, v4, v5}, Lla/f0;->f(III[I[I)V

    .line 1064
    .line 1065
    .line 1066
    iget v2, v3, LA0/h;->g:I

    .line 1067
    .line 1068
    sub-int/2addr v2, v10

    .line 1069
    iput v2, v3, LA0/h;->g:I

    .line 1070
    .line 1071
    iget v2, v3, LA0/h;->e:I

    .line 1072
    .line 1073
    sub-int/2addr v2, v6

    .line 1074
    iput v2, v3, LA0/h;->e:I

    .line 1075
    .line 1076
    move/from16 v2, v18

    .line 1077
    .line 1078
    :cond_28
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 1079
    .line 1080
    iget v4, v3, Lz0/k1;->k:I

    .line 1081
    .line 1082
    if-lez v4, :cond_29

    .line 1083
    .line 1084
    goto :goto_1e

    .line 1085
    :cond_29
    const-string v4, "Unbalanced begin/end empty"

    .line 1086
    .line 1087
    invoke-static {v4}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 1088
    .line 1089
    .line 1090
    :goto_1e
    iget v4, v3, Lz0/k1;->k:I

    .line 1091
    .line 1092
    add-int/lit8 v4, v4, -0x1

    .line 1093
    .line 1094
    iput v4, v3, Lz0/k1;->k:I

    .line 1095
    .line 1096
    iget-object v3, v0, Lz0/q;->I:Lz0/o1;

    .line 1097
    .line 1098
    iget v4, v3, Lz0/o1;->v:I

    .line 1099
    .line 1100
    invoke-virtual {v3}, Lz0/o1;->j()V

    .line 1101
    .line 1102
    .line 1103
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 1104
    .line 1105
    iget v3, v3, Lz0/k1;->k:I

    .line 1106
    .line 1107
    if-lez v3, :cond_2a

    .line 1108
    .line 1109
    goto/16 :goto_21

    .line 1110
    .line 1111
    :cond_2a
    rsub-int/lit8 v3, v4, -0x2

    .line 1112
    .line 1113
    iget-object v4, v0, Lz0/q;->I:Lz0/o1;

    .line 1114
    .line 1115
    invoke-virtual {v4}, Lz0/o1;->k()V

    .line 1116
    .line 1117
    .line 1118
    iget-object v4, v0, Lz0/q;->I:Lz0/o1;

    .line 1119
    .line 1120
    move/from16 v5, v18

    .line 1121
    .line 1122
    invoke-virtual {v4, v5}, Lz0/o1;->e(Z)V

    .line 1123
    .line 1124
    .line 1125
    iget-object v4, v0, Lz0/q;->N:Lz0/a;

    .line 1126
    .line 1127
    iget-object v5, v0, Lz0/q;->O:LA0/c;

    .line 1128
    .line 1129
    iget-object v5, v5, LA0/c;->b:LA0/h;

    .line 1130
    .line 1131
    invoke-virtual {v5}, LA0/h;->j1()Z

    .line 1132
    .line 1133
    .line 1134
    move-result v5

    .line 1135
    if-eqz v5, :cond_2b

    .line 1136
    .line 1137
    iget-object v5, v0, Lz0/q;->H:Lz0/l1;

    .line 1138
    .line 1139
    invoke-virtual {v9}, LA0/b;->c()V

    .line 1140
    .line 1141
    .line 1142
    const/4 v6, 0x0

    .line 1143
    invoke-virtual {v9, v6}, LA0/b;->e(Z)V

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v9}, LA0/b;->f()V

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v9}, LA0/b;->d()V

    .line 1150
    .line 1151
    .line 1152
    iget-object v6, v9, LA0/b;->b:LA0/a;

    .line 1153
    .line 1154
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1155
    .line 1156
    .line 1157
    sget-object v7, LA0/d$p;->c:LA0/d$p;

    .line 1158
    .line 1159
    iget-object v6, v6, LA0/a;->b:LA0/h;

    .line 1160
    .line 1161
    invoke-virtual {v6, v7}, LA0/h;->l1(LA0/d;)V

    .line 1162
    .line 1163
    .line 1164
    const/4 v7, 0x1

    .line 1165
    const/4 v8, 0x0

    .line 1166
    invoke-static {v6, v8, v4, v7, v5}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 1167
    .line 1168
    .line 1169
    move v6, v8

    .line 1170
    goto :goto_1f

    .line 1171
    :cond_2b
    const/4 v8, 0x0

    .line 1172
    iget-object v5, v0, Lz0/q;->H:Lz0/l1;

    .line 1173
    .line 1174
    iget-object v6, v0, Lz0/q;->O:LA0/c;

    .line 1175
    .line 1176
    invoke-virtual {v9}, LA0/b;->c()V

    .line 1177
    .line 1178
    .line 1179
    invoke-virtual {v9, v8}, LA0/b;->e(Z)V

    .line 1180
    .line 1181
    .line 1182
    invoke-virtual {v9}, LA0/b;->f()V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v9}, LA0/b;->d()V

    .line 1186
    .line 1187
    .line 1188
    iget-object v7, v9, LA0/b;->b:LA0/a;

    .line 1189
    .line 1190
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1191
    .line 1192
    .line 1193
    sget-object v8, LA0/d$q;->c:LA0/d$q;

    .line 1194
    .line 1195
    iget-object v7, v7, LA0/a;->b:LA0/h;

    .line 1196
    .line 1197
    invoke-virtual {v7, v8}, LA0/h;->l1(LA0/d;)V

    .line 1198
    .line 1199
    .line 1200
    invoke-static {v7, v4, v5, v6}, LA0/h$b;->c(LA0/h;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1201
    .line 1202
    .line 1203
    new-instance v4, LA0/c;

    .line 1204
    .line 1205
    invoke-direct {v4}, LA0/c;-><init>()V

    .line 1206
    .line 1207
    .line 1208
    iput-object v4, v0, Lz0/q;->O:LA0/c;

    .line 1209
    .line 1210
    const/4 v6, 0x0

    .line 1211
    :goto_1f
    iput-boolean v6, v0, Lz0/q;->S:Z

    .line 1212
    .line 1213
    iget-object v4, v0, Lz0/q;->c:Lz0/l1;

    .line 1214
    .line 1215
    iget v4, v4, Lz0/l1;->b:I

    .line 1216
    .line 1217
    if-nez v4, :cond_2c

    .line 1218
    .line 1219
    goto :goto_21

    .line 1220
    :cond_2c
    invoke-virtual {v0, v3, v6}, Lz0/q;->F0(II)V

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v0, v3, v2}, Lz0/q;->G0(II)V

    .line 1224
    .line 1225
    .line 1226
    goto :goto_21

    .line 1227
    :cond_2d
    if-eqz p1, :cond_2e

    .line 1228
    .line 1229
    invoke-virtual {v9}, LA0/b;->b()V

    .line 1230
    .line 1231
    .line 1232
    :cond_2e
    iget-object v3, v9, LA0/b;->a:Lz0/q;

    .line 1233
    .line 1234
    iget-object v3, v3, Lz0/q;->G:Lz0/k1;

    .line 1235
    .line 1236
    iget v3, v3, Lz0/k1;->i:I

    .line 1237
    .line 1238
    iget-object v4, v9, LA0/b;->d:LAg/b;

    .line 1239
    .line 1240
    move/from16 v6, v17

    .line 1241
    .line 1242
    invoke-virtual {v4, v6}, LAg/b;->a(I)I

    .line 1243
    .line 1244
    .line 1245
    move-result v5

    .line 1246
    if-gt v5, v3, :cond_2f

    .line 1247
    .line 1248
    goto :goto_20

    .line 1249
    :cond_2f
    const-string v5, "Missed recording an endGroup"

    .line 1250
    .line 1251
    invoke-static {v5}, Lz0/v;->a(Ljava/lang/String;)V

    .line 1252
    .line 1253
    .line 1254
    :goto_20
    invoke-virtual {v4, v6}, LAg/b;->a(I)I

    .line 1255
    .line 1256
    .line 1257
    move-result v5

    .line 1258
    if-ne v5, v3, :cond_30

    .line 1259
    .line 1260
    const/4 v8, 0x0

    .line 1261
    invoke-virtual {v9, v8}, LA0/b;->e(Z)V

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v4}, LAg/b;->b()I

    .line 1265
    .line 1266
    .line 1267
    iget-object v3, v9, LA0/b;->b:LA0/a;

    .line 1268
    .line 1269
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1270
    .line 1271
    .line 1272
    sget-object v4, LA0/d$j;->c:LA0/d$j;

    .line 1273
    .line 1274
    iget-object v3, v3, LA0/a;->b:LA0/h;

    .line 1275
    .line 1276
    invoke-virtual {v3, v4}, LA0/h;->l1(LA0/d;)V

    .line 1277
    .line 1278
    .line 1279
    :cond_30
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 1280
    .line 1281
    iget v3, v3, Lz0/k1;->i:I

    .line 1282
    .line 1283
    invoke-virtual {v0, v3}, Lz0/q;->I0(I)I

    .line 1284
    .line 1285
    .line 1286
    move-result v4

    .line 1287
    if-eq v2, v4, :cond_31

    .line 1288
    .line 1289
    invoke-virtual {v0, v3, v2}, Lz0/q;->G0(II)V

    .line 1290
    .line 1291
    .line 1292
    :cond_31
    if-eqz p1, :cond_32

    .line 1293
    .line 1294
    const/4 v2, 0x1

    .line 1295
    :cond_32
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 1296
    .line 1297
    invoke-virtual {v3}, Lz0/k1;->e()V

    .line 1298
    .line 1299
    .line 1300
    invoke-virtual {v9}, LA0/b;->d()V

    .line 1301
    .line 1302
    .line 1303
    :goto_21
    iget-object v3, v0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 1304
    .line 1305
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1306
    .line 1307
    .line 1308
    move-result v4

    .line 1309
    const/16 v18, 0x1

    .line 1310
    .line 1311
    add-int/lit8 v4, v4, -0x1

    .line 1312
    .line 1313
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v3

    .line 1317
    check-cast v3, Lz0/I0;

    .line 1318
    .line 1319
    if-eqz v3, :cond_33

    .line 1320
    .line 1321
    if-nez v1, :cond_33

    .line 1322
    .line 1323
    iget v1, v3, Lz0/I0;->c:I

    .line 1324
    .line 1325
    add-int/lit8 v1, v1, 0x1

    .line 1326
    .line 1327
    iput v1, v3, Lz0/I0;->c:I

    .line 1328
    .line 1329
    :cond_33
    iput-object v3, v0, Lz0/q;->j:Lz0/I0;

    .line 1330
    .line 1331
    invoke-virtual/range {v20 .. v20}, LAg/b;->b()I

    .line 1332
    .line 1333
    .line 1334
    move-result v1

    .line 1335
    add-int/2addr v1, v2

    .line 1336
    iput v1, v0, Lz0/q;->k:I

    .line 1337
    .line 1338
    invoke-virtual/range {v20 .. v20}, LAg/b;->b()I

    .line 1339
    .line 1340
    .line 1341
    move-result v1

    .line 1342
    iput v1, v0, Lz0/q;->m:I

    .line 1343
    .line 1344
    invoke-virtual/range {v20 .. v20}, LAg/b;->b()I

    .line 1345
    .line 1346
    .line 1347
    move-result v1

    .line 1348
    add-int/2addr v1, v2

    .line 1349
    iput v1, v0, Lz0/q;->l:I

    .line 1350
    .line 1351
    return-void

    .line 1352
    :cond_34
    move/from16 v6, v17

    .line 1353
    .line 1354
    const/4 v8, 0x0

    .line 1355
    invoke-virtual {v0}, Lz0/q;->p0()V

    .line 1356
    .line 1357
    .line 1358
    iget-object v4, v0, Lz0/q;->G:Lz0/k1;

    .line 1359
    .line 1360
    invoke-virtual {v4}, Lz0/k1;->s()I

    .line 1361
    .line 1362
    .line 1363
    move-result v4

    .line 1364
    invoke-virtual {v9, v3, v4}, LA0/b;->g(II)V

    .line 1365
    .line 1366
    .line 1367
    iget-object v4, v0, Lz0/q;->G:Lz0/k1;

    .line 1368
    .line 1369
    iget v4, v4, Lz0/k1;->g:I

    .line 1370
    .line 1371
    move-object/from16 v7, v36

    .line 1372
    .line 1373
    invoke-static {v7, v5, v4}, Lz0/u;->a(Ljava/util/ArrayList;II)V

    .line 1374
    .line 1375
    .line 1376
    move/from16 v17, v6

    .line 1377
    .line 1378
    move-object/from16 v36, v7

    .line 1379
    .line 1380
    goto/16 :goto_1c
.end method

.method public final Z()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lz0/S0;->b:I

    .line 12
    .line 13
    and-int/lit8 v1, v0, 0x1

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    iput v0, p0, Lz0/S0;->b:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final a(Ljava/lang/Object;Loi/p;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(TV;",
            "Loi/p<",
            "-TT;-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    const-string v3, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lz0/q;->O:LA0/c;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v0, LA0/d$G;->c:LA0/d$G;

    .line 16
    .line 17
    iget-object p0, p0, LA0/c;->b:LA0/h;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v4, p1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v2, p2}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v1, p2}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p0, p0, Lz0/q;->M:LA0/b;

    .line 36
    .line 37
    invoke-virtual {p0}, LA0/b;->c()V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LA0/b;->b:LA0/a;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v0, LA0/d$G;->c:LA0/d$G;

    .line 46
    .line 47
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v2, p2}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v4, p1, v1, p2}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final a0()Lz0/S0;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    sub-int/2addr v2, v3

    .line 17
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lz0/S0;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-eqz v1, :cond_7

    .line 26
    .line 27
    iget v5, v1, Lz0/S0;->b:I

    .line 28
    .line 29
    and-int/lit8 v5, v5, -0x9

    .line 30
    .line 31
    iput v5, v1, Lz0/S0;->b:I

    .line 32
    .line 33
    iget-object v5, v0, Lz0/q;->g:Lcom/google/android/gms/internal/measurement/t2;

    .line 34
    .line 35
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 36
    .line 37
    .line 38
    iget v5, v0, Lz0/q;->B:I

    .line 39
    .line 40
    iget-object v6, v1, Lz0/S0;->f:LF/G;

    .line 41
    .line 42
    if-eqz v6, :cond_5

    .line 43
    .line 44
    iget v7, v1, Lz0/S0;->b:I

    .line 45
    .line 46
    and-int/lit8 v7, v7, 0x10

    .line 47
    .line 48
    if-eqz v7, :cond_1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_1
    iget-object v7, v6, LF/N;->b:[Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v8, v6, LF/N;->c:[I

    .line 54
    .line 55
    iget-object v9, v6, LF/N;->a:[J

    .line 56
    .line 57
    array-length v10, v9

    .line 58
    add-int/lit8 v10, v10, -0x2

    .line 59
    .line 60
    if-ltz v10, :cond_5

    .line 61
    .line 62
    const/4 v11, 0x0

    .line 63
    :goto_1
    aget-wide v12, v9, v11

    .line 64
    .line 65
    not-long v14, v12

    .line 66
    const/16 v16, 0x7

    .line 67
    .line 68
    shl-long v14, v14, v16

    .line 69
    .line 70
    and-long/2addr v14, v12

    .line 71
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    and-long v14, v14, v16

    .line 77
    .line 78
    cmp-long v14, v14, v16

    .line 79
    .line 80
    if-eqz v14, :cond_4

    .line 81
    .line 82
    sub-int v14, v11, v10

    .line 83
    .line 84
    not-int v14, v14

    .line 85
    ushr-int/lit8 v14, v14, 0x1f

    .line 86
    .line 87
    const/16 v15, 0x8

    .line 88
    .line 89
    rsub-int/lit8 v14, v14, 0x8

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    :goto_2
    if-ge v4, v14, :cond_3

    .line 93
    .line 94
    const-wide/16 v17, 0xff

    .line 95
    .line 96
    and-long v17, v12, v17

    .line 97
    .line 98
    const-wide/16 v19, 0x80

    .line 99
    .line 100
    cmp-long v17, v17, v19

    .line 101
    .line 102
    if-gez v17, :cond_2

    .line 103
    .line 104
    shl-int/lit8 v17, v11, 0x3

    .line 105
    .line 106
    add-int v17, v17, v4

    .line 107
    .line 108
    aget-object v18, v7, v17

    .line 109
    .line 110
    aget v2, v8, v17

    .line 111
    .line 112
    if-eq v2, v5, :cond_2

    .line 113
    .line 114
    new-instance v2, Lz0/R0;

    .line 115
    .line 116
    invoke-direct {v2, v1, v5, v6}, Lz0/R0;-><init>(Lz0/S0;ILF/G;)V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_2
    shr-long/2addr v12, v15

    .line 121
    add-int/lit8 v4, v4, 0x1

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_3
    if-ne v14, v15, :cond_5

    .line 125
    .line 126
    :cond_4
    if-eq v11, v10, :cond_5

    .line 127
    .line 128
    add-int/lit8 v11, v11, 0x1

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_5
    :goto_3
    const/4 v2, 0x0

    .line 132
    :goto_4
    iget-object v4, v0, Lz0/q;->M:LA0/b;

    .line 133
    .line 134
    if-eqz v2, :cond_6

    .line 135
    .line 136
    iget-object v5, v4, LA0/b;->b:LA0/a;

    .line 137
    .line 138
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    sget-object v6, LA0/d$i;->c:LA0/d$i;

    .line 142
    .line 143
    iget-object v5, v5, LA0/a;->b:LA0/h;

    .line 144
    .line 145
    invoke-virtual {v5, v6}, LA0/h;->l1(LA0/d;)V

    .line 146
    .line 147
    .line 148
    iget-object v6, v0, Lz0/q;->h:Lz0/A;

    .line 149
    .line 150
    const/4 v7, 0x0

    .line 151
    invoke-static {v5, v7, v2, v3, v6}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    iget v2, v1, Lz0/S0;->b:I

    .line 155
    .line 156
    and-int/lit16 v5, v2, 0x200

    .line 157
    .line 158
    if-eqz v5, :cond_7

    .line 159
    .line 160
    and-int/lit16 v2, v2, -0x201

    .line 161
    .line 162
    iput v2, v1, Lz0/S0;->b:I

    .line 163
    .line 164
    iget-object v2, v4, LA0/b;->b:LA0/a;

    .line 165
    .line 166
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    sget-object v4, LA0/d$l;->c:LA0/d$l;

    .line 170
    .line 171
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 172
    .line 173
    invoke-virtual {v2, v4}, LA0/h;->l1(LA0/d;)V

    .line 174
    .line 175
    .line 176
    const/4 v7, 0x0

    .line 177
    invoke-static {v2, v7, v1}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    iget v2, v1, Lz0/S0;->b:I

    .line 181
    .line 182
    and-int/lit16 v4, v2, -0x81

    .line 183
    .line 184
    iput v4, v1, Lz0/S0;->b:I

    .line 185
    .line 186
    and-int/lit16 v4, v2, 0x400

    .line 187
    .line 188
    if-eqz v4, :cond_7

    .line 189
    .line 190
    and-int/lit16 v2, v2, -0x481

    .line 191
    .line 192
    iput v2, v1, Lz0/S0;->b:I

    .line 193
    .line 194
    const/4 v7, 0x0

    .line 195
    iput-boolean v7, v0, Lz0/q;->y:Z

    .line 196
    .line 197
    :cond_7
    if-eqz v1, :cond_c

    .line 198
    .line 199
    iget v2, v1, Lz0/S0;->b:I

    .line 200
    .line 201
    and-int/lit8 v4, v2, 0x10

    .line 202
    .line 203
    if-eqz v4, :cond_8

    .line 204
    .line 205
    goto :goto_8

    .line 206
    :cond_8
    and-int/2addr v2, v3

    .line 207
    if-eqz v2, :cond_9

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_9
    iget-boolean v2, v0, Lz0/q;->q:Z

    .line 211
    .line 212
    if-eqz v2, :cond_c

    .line 213
    .line 214
    :goto_5
    iget-object v2, v1, Lz0/S0;->c:Lz0/a;

    .line 215
    .line 216
    if-nez v2, :cond_b

    .line 217
    .line 218
    iget-boolean v2, v0, Lz0/q;->S:Z

    .line 219
    .line 220
    if-eqz v2, :cond_a

    .line 221
    .line 222
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 223
    .line 224
    iget v3, v2, Lz0/o1;->v:I

    .line 225
    .line 226
    invoke-virtual {v2, v3}, Lz0/o1;->b(I)Lz0/a;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    goto :goto_6

    .line 231
    :cond_a
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 232
    .line 233
    iget v3, v2, Lz0/k1;->i:I

    .line 234
    .line 235
    invoke-virtual {v2, v3}, Lz0/k1;->a(I)Lz0/a;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    :goto_6
    iput-object v2, v1, Lz0/S0;->c:Lz0/a;

    .line 240
    .line 241
    :cond_b
    iget v2, v1, Lz0/S0;->b:I

    .line 242
    .line 243
    and-int/lit8 v2, v2, -0x5

    .line 244
    .line 245
    iput v2, v1, Lz0/S0;->b:I

    .line 246
    .line 247
    move-object v4, v1

    .line 248
    :goto_7
    const/4 v7, 0x0

    .line 249
    goto :goto_9

    .line 250
    :cond_c
    :goto_8
    const/4 v4, 0x0

    .line 251
    goto :goto_7

    .line 252
    :goto_9
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 253
    .line 254
    .line 255
    return-object v4
.end method

.method public final b()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz0/q;->I:Lz0/o1;

    .line 6
    .line 7
    iget p0, p0, Lz0/o1;->v:I

    .line 8
    .line 9
    neg-int p0, p0

    .line 10
    return p0

    .line 11
    :cond_0
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 12
    .line 13
    iget p0, p0, Lz0/k1;->i:I

    .line 14
    .line 15
    return p0
.end method

.method public final b0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lz0/q;->F:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lz0/q;->z:I

    .line 6
    .line 7
    const/16 v1, 0x64

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "Cannot disable reuse from root if it was caused by other groups"

    .line 13
    .line 14
    invoke-static {v0}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    const/4 v0, -0x1

    .line 18
    iput v0, p0, Lz0/q;->z:I

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lz0/q;->y:Z

    .line 22
    .line 23
    return-void
.end method

.method public final c(Z)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final c0()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lz0/q;->b:Lz0/x;

    .line 6
    .line 7
    invoke-virtual {v1}, Lz0/x;->d()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 14
    .line 15
    iget-boolean v2, v1, LA0/b;->c:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1, v0}, LA0/b;->e(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, LA0/b;->e(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v1, LA0/b;->b:LA0/a;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    sget-object v3, LA0/d$j;->c:LA0/d$j;

    .line 31
    .line 32
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 33
    .line 34
    invoke-virtual {v2, v3}, LA0/h;->l1(LA0/d;)V

    .line 35
    .line 36
    .line 37
    iput-boolean v0, v1, LA0/b;->c:Z

    .line 38
    .line 39
    :cond_0
    invoke-virtual {v1}, LA0/b;->c()V

    .line 40
    .line 41
    .line 42
    iget-object v1, v1, LA0/b;->d:LAg/b;

    .line 43
    .line 44
    iget v1, v1, LAg/b;->a:I

    .line 45
    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const-string v1, "Missed recording an endGroup()"

    .line 50
    .line 51
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object v1, p0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    const-string v1, "Start/end imbalance"

    .line 63
    .line 64
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-virtual {p0}, Lz0/q;->S()V

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lz0/q;->G:Lz0/k1;

    .line 71
    .line 72
    invoke-virtual {v1}, Lz0/k1;->c()V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lz0/q;->x:LAg/b;

    .line 76
    .line 77
    invoke-virtual {v1}, LAg/b;->b()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_3

    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    :cond_3
    iput-boolean v0, p0, Lz0/q;->w:Z

    .line 85
    .line 86
    return-void
.end method

.method public final d(F)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/lang/Float;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    cmpg-float v0, p1, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public final d0(ZLz0/I0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz0/q;->j:Lz0/I0;

    .line 2
    .line 3
    iget-object v1, p0, Lz0/q;->i:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lz0/q;->j:Lz0/I0;

    .line 9
    .line 10
    iget p2, p0, Lz0/q;->l:I

    .line 11
    .line 12
    iget-object v0, p0, Lz0/q;->n:LAg/b;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, LAg/b;->c(I)V

    .line 15
    .line 16
    .line 17
    iget p2, p0, Lz0/q;->m:I

    .line 18
    .line 19
    invoke-virtual {v0, p2}, LAg/b;->c(I)V

    .line 20
    .line 21
    .line 22
    iget p2, p0, Lz0/q;->k:I

    .line 23
    .line 24
    invoke-virtual {v0, p2}, LAg/b;->c(I)V

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iput p2, p0, Lz0/q;->k:I

    .line 31
    .line 32
    :cond_0
    iput p2, p0, Lz0/q;->l:I

    .line 33
    .line 34
    iput p2, p0, Lz0/q;->m:I

    .line 35
    .line 36
    return-void
.end method

.method public final e(I)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/lang/Integer;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final e0()V
    .locals 2

    .line 1
    new-instance v0, Lz0/l1;

    .line 2
    .line 3
    invoke-direct {v0}, Lz0/l1;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Lz0/q;->C:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lz0/l1;->e()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lz0/q;->b:Lz0/x;

    .line 14
    .line 15
    invoke-virtual {v1}, Lz0/x;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance v1, LF/B;

    .line 22
    .line 23
    invoke-direct {v1}, LF/B;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, v0, Lz0/l1;->l:LF/B;

    .line 27
    .line 28
    :cond_1
    iput-object v0, p0, Lz0/q;->H:Lz0/l1;

    .line 29
    .line 30
    invoke-virtual {v0}, Lz0/l1;->g()Lz0/o1;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {v0, v1}, Lz0/o1;->e(Z)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 39
    .line 40
    return-void
.end method

.method public final f(J)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Ljava/lang/Long;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    cmp-long v0, p1, v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public final f0()Lz0/S0;
    .locals 1

    .line 1
    iget v0, p0, Lz0/q;->A:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-static {v0, p0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lz0/S0;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    return p0
.end method

.method public final g0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lz0/q;->w:Z

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    iget p0, p0, Lz0/S0;->b:I

    .line 18
    .line 19
    and-int/lit8 p0, p0, 0x4

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final h(Z)V
    .locals 3

    .line 1
    iget v0, p0, Lz0/q;->l:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "No nodes can be emitted before calling deactivateToEndGroup"

    .line 7
    .line 8
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 12
    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lz0/q;->x0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p1, p0, Lz0/q;->G:Lz0/k1;

    .line 22
    .line 23
    iget v0, p1, Lz0/k1;->g:I

    .line 24
    .line 25
    iget p1, p1, Lz0/k1;->h:I

    .line 26
    .line 27
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v1, v2}, LA0/b;->e(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v1, LA0/b;->b:LA0/a;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    sget-object v2, LA0/d$f;->c:LA0/d$f;

    .line 42
    .line 43
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, LA0/h;->l1(LA0/d;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-static {v1, v0, p1}, Lz0/u;->a(Ljava/util/ArrayList;II)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 54
    .line 55
    invoke-virtual {p0}, Lz0/k1;->t()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public final h0()LN0/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/q;->b:Lz0/x;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/x;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lz0/q;->Q:LN0/h;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final i(I)Lz0/q;
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lz0/q;->P(I)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lz0/q;->S:Z

    .line 5
    .line 6
    iget-object v0, p0, Lz0/q;->g:Lcom/google/android/gms/internal/measurement/t2;

    .line 7
    .line 8
    iget-object v1, p0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 9
    .line 10
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"

    .line 11
    .line 12
    iget-object v3, p0, Lz0/q;->h:Lz0/A;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Lz0/S0;

    .line 17
    .line 18
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p1, v3}, Lz0/S0;-><init>(Lz0/T0;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, Lz0/q;->B:I

    .line 31
    .line 32
    iput v1, p1, Lz0/S0;->e:I

    .line 33
    .line 34
    iget v1, p1, Lz0/S0;->b:I

    .line 35
    .line 36
    and-int/lit8 v1, v1, -0x11

    .line 37
    .line 38
    iput v1, p1, Lz0/S0;->b:I

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 41
    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_0
    iget-object p1, p0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 45
    .line 46
    iget-object v4, p0, Lz0/q;->G:Lz0/k1;

    .line 47
    .line 48
    iget v4, v4, Lz0/k1;->i:I

    .line 49
    .line 50
    invoke-static {v4, p1}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ltz v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lz0/b0;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    const/4 p1, 0x0

    .line 64
    :goto_0
    iget-object v4, p0, Lz0/q;->G:Lz0/k1;

    .line 65
    .line 66
    invoke-virtual {v4}, Lz0/k1;->m()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 71
    .line 72
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_2

    .line 77
    .line 78
    new-instance v4, Lz0/S0;

    .line 79
    .line 80
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v4, v3}, Lz0/S0;-><init>(Lz0/T0;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v4}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"

    .line 91
    .line 92
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    check-cast v4, Lz0/S0;

    .line 96
    .line 97
    :goto_1
    const/4 v2, 0x0

    .line 98
    const/4 v3, 0x1

    .line 99
    if-nez p1, :cond_6

    .line 100
    .line 101
    iget p1, v4, Lz0/S0;->b:I

    .line 102
    .line 103
    and-int/lit8 v5, p1, 0x40

    .line 104
    .line 105
    if-eqz v5, :cond_3

    .line 106
    .line 107
    move v5, v3

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    move v5, v2

    .line 110
    :goto_2
    if-eqz v5, :cond_4

    .line 111
    .line 112
    and-int/lit8 p1, p1, -0x41

    .line 113
    .line 114
    iput p1, v4, Lz0/S0;->b:I

    .line 115
    .line 116
    :cond_4
    if-eqz v5, :cond_5

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    move p1, v2

    .line 120
    goto :goto_4

    .line 121
    :cond_6
    :goto_3
    move p1, v3

    .line 122
    :goto_4
    iget v5, v4, Lz0/S0;->b:I

    .line 123
    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    or-int/lit8 p1, v5, 0x8

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_7
    and-int/lit8 p1, v5, -0x9

    .line 130
    .line 131
    :goto_5
    iput p1, v4, Lz0/S0;->b:I

    .line 132
    .line 133
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    iget p1, p0, Lz0/q;->B:I

    .line 137
    .line 138
    iput p1, v4, Lz0/S0;->e:I

    .line 139
    .line 140
    iget p1, v4, Lz0/S0;->b:I

    .line 141
    .line 142
    and-int/lit8 p1, p1, -0x11

    .line 143
    .line 144
    iput p1, v4, Lz0/S0;->b:I

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 147
    .line 148
    .line 149
    iget p1, v4, Lz0/S0;->b:I

    .line 150
    .line 151
    and-int/lit16 v0, p1, 0x100

    .line 152
    .line 153
    if-eqz v0, :cond_8

    .line 154
    .line 155
    and-int/lit16 p1, p1, -0x101

    .line 156
    .line 157
    or-int/lit16 p1, p1, 0x200

    .line 158
    .line 159
    iput p1, v4, Lz0/S0;->b:I

    .line 160
    .line 161
    iget-object p1, p0, Lz0/q;->M:LA0/b;

    .line 162
    .line 163
    iget-object p1, p1, LA0/b;->b:LA0/a;

    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget-object v0, LA0/d$C;->c:LA0/d$C;

    .line 169
    .line 170
    iget-object p1, p1, LA0/a;->b:LA0/h;

    .line 171
    .line 172
    invoke-virtual {p1, v0}, LA0/h;->l1(LA0/d;)V

    .line 173
    .line 174
    .line 175
    invoke-static {p1, v2, v4}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iget-boolean p1, p0, Lz0/q;->y:Z

    .line 179
    .line 180
    if-nez p1, :cond_8

    .line 181
    .line 182
    iget p1, v4, Lz0/S0;->b:I

    .line 183
    .line 184
    and-int/lit16 v0, p1, 0x80

    .line 185
    .line 186
    if-eqz v0, :cond_8

    .line 187
    .line 188
    iput-boolean v3, p0, Lz0/q;->y:Z

    .line 189
    .line 190
    or-int/lit16 p1, p1, 0x400

    .line 191
    .line 192
    iput p1, v4, Lz0/S0;->b:I

    .line 193
    .line 194
    :cond_8
    return-object p0
.end method

.method public final i0(Ljava/util/ArrayList;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v7, v1, Lz0/q;->c:Lz0/l1;

    .line 4
    .line 5
    iget-object v8, v1, Lz0/q;->b:Lz0/x;

    .line 6
    .line 7
    iget-object v2, v1, Lz0/q;->f:LA0/a;

    .line 8
    .line 9
    iget-object v9, v1, Lz0/q;->M:LA0/b;

    .line 10
    .line 11
    iget-object v10, v9, LA0/b;->b:LA0/a;

    .line 12
    .line 13
    :try_start_0
    iput-object v2, v9, LA0/b;->b:LA0/a;

    .line 14
    .line 15
    sget-object v3, LA0/d$z;->c:LA0/d$z;

    .line 16
    .line 17
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 18
    .line 19
    invoke-virtual {v2, v3}, LA0/h;->l1(LA0/d;)V

    .line 20
    .line 21
    .line 22
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    .line 23
    .line 24
    .line 25
    move-result v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    const/4 v12, 0x0

    .line 27
    move v13, v12

    .line 28
    :goto_0
    if-ge v13, v11, :cond_e

    .line 29
    .line 30
    move-object/from16 v14, p1

    .line 31
    .line 32
    :try_start_1
    invoke-interface {v14, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lkotlin/Pair;

    .line 37
    .line 38
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lz0/p0;

    .line 43
    .line 44
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lz0/p0;

    .line 49
    .line 50
    iget-object v4, v3, Lz0/p0;->e:Lz0/a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_9

    .line 51
    .line 52
    iget-object v5, v3, Lz0/p0;->d:Lz0/l1;

    .line 53
    .line 54
    :try_start_2
    invoke-virtual {v5, v4}, Lz0/l1;->d(Lz0/a;)I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    new-instance v15, LH0/j;

    .line 59
    .line 60
    invoke-direct {v15, v12}, LH0/j;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v9}, LA0/b;->c()V

    .line 64
    .line 65
    .line 66
    iget-object v0, v9, LA0/b;->b:LA0/a;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    sget-object v12, LA0/d$g;->c:LA0/d$g;

    .line 72
    .line 73
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 74
    .line 75
    invoke-virtual {v0, v12}, LA0/h;->l1(LA0/d;)V

    .line 76
    .line 77
    .line 78
    move/from16 v17, v11

    .line 79
    .line 80
    const/4 v11, 0x1

    .line 81
    const/4 v12, 0x0

    .line 82
    invoke-static {v0, v12, v15, v11, v4}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_9

    .line 83
    .line 84
    .line 85
    if-nez v2, :cond_3

    .line 86
    .line 87
    :try_start_3
    iget-object v0, v1, Lz0/q;->H:Lz0/l1;

    .line 88
    .line 89
    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    iget-object v0, v1, Lz0/q;->I:Lz0/o1;

    .line 96
    .line 97
    iget-boolean v0, v0, Lz0/o1;->w:Z

    .line 98
    .line 99
    if-nez v0, :cond_0

    .line 100
    .line 101
    const-string v0, "Check failed"

    .line 102
    .line 103
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_0
    invoke-virtual {v1}, Lz0/q;->e0()V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_1
    move-object v1, v10

    .line 111
    goto/16 :goto_d

    .line 112
    .line 113
    :cond_1
    :goto_2
    invoke-virtual {v5}, Lz0/l1;->f()Lz0/k1;

    .line 114
    .line 115
    .line 116
    move-result-object v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 117
    :try_start_4
    invoke-virtual {v11, v6}, Lz0/k1;->r(I)V

    .line 118
    .line 119
    .line 120
    iput v6, v9, LA0/b;->f:I

    .line 121
    .line 122
    new-instance v0, LA0/a;

    .line 123
    .line 124
    invoke-direct {v0}, LA0/a;-><init>()V

    .line 125
    .line 126
    .line 127
    new-instance v6, Lz0/o;

    .line 128
    .line 129
    invoke-direct {v6, v1, v0, v11, v3}, Lz0/o;-><init>(Lz0/q;LA0/a;Lz0/k1;Lz0/p0;)V

    .line 130
    .line 131
    .line 132
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    const/4 v2, 0x0

    .line 136
    const/4 v4, 0x0

    .line 137
    invoke-virtual/range {v1 .. v6}, Lz0/q;->n0(Lz0/L;Lz0/L;Ljava/lang/Integer;Ljava/util/List;Loi/a;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    iget-object v2, v9, LA0/b;->b:LA0/a;

    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    iget-object v3, v0, LA0/a;->b:LA0/h;

    .line 146
    .line 147
    invoke-virtual {v3}, LA0/h;->k1()Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_2

    .line 152
    .line 153
    sget-object v3, LA0/d$c;->c:LA0/d$c;

    .line 154
    .line 155
    iget-object v2, v2, LA0/a;->b:LA0/h;

    .line 156
    .line 157
    invoke-virtual {v2, v3}, LA0/h;->l1(LA0/d;)V

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x1

    .line 161
    const/4 v12, 0x0

    .line 162
    invoke-static {v2, v12, v0, v3, v15}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 166
    .line 167
    :try_start_5
    invoke-virtual {v11}, Lz0/k1;->c()V

    .line 168
    .line 169
    .line 170
    move-object/from16 v23, v7

    .line 171
    .line 172
    move-object/from16 v19, v10

    .line 173
    .line 174
    move/from16 v18, v13

    .line 175
    .line 176
    goto/16 :goto_a

    .line 177
    .line 178
    :catchall_0
    move-exception v0

    .line 179
    goto :goto_1

    .line 180
    :catchall_1
    move-exception v0

    .line 181
    invoke-virtual {v11}, Lz0/k1;->c()V

    .line 182
    .line 183
    .line 184
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 185
    :cond_3
    :try_start_6
    invoke-virtual {v8, v2}, Lz0/x;->o(Lz0/p0;)Lz0/o0;

    .line 186
    .line 187
    .line 188
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_9

    .line 189
    if-eqz v0, :cond_4

    .line 190
    .line 191
    :try_start_7
    iget-object v6, v0, Lz0/o0;->a:Lz0/l1;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_4
    :try_start_8
    iget-object v6, v2, Lz0/p0;->d:Lz0/l1;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_9

    .line 195
    .line 196
    :goto_3
    if-eqz v0, :cond_8

    .line 197
    .line 198
    :try_start_9
    iget-object v11, v0, Lz0/o0;->a:Lz0/l1;

    .line 199
    .line 200
    iget-boolean v12, v11, Lz0/l1;->g:Z

    .line 201
    .line 202
    if-eqz v12, :cond_5

    .line 203
    .line 204
    const-string v12, "use active SlotWriter to create an anchor location instead"

    .line 205
    .line 206
    invoke-static {v12}, Lz0/v;->a(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_5
    iget v12, v11, Lz0/l1;->b:I

    .line 210
    .line 211
    if-lez v12, :cond_6

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_6
    const-string v12, "Parameter index is out of range"

    .line 215
    .line 216
    invoke-static {v12}, Lz0/K0;->a(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    :goto_4
    iget-object v12, v11, Lz0/l1;->j:Ljava/util/ArrayList;

    .line 220
    .line 221
    iget v11, v11, Lz0/l1;->b:I

    .line 222
    .line 223
    move/from16 v18, v13

    .line 224
    .line 225
    const/4 v13, 0x0

    .line 226
    invoke-static {v12, v13, v11}, Lz0/n1;->e(Ljava/util/ArrayList;II)I

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    if-gez v11, :cond_7

    .line 231
    .line 232
    new-instance v14, Lz0/a;

    .line 233
    .line 234
    invoke-direct {v14, v13}, Lz0/a;-><init>(I)V

    .line 235
    .line 236
    .line 237
    const/16 v16, 0x1

    .line 238
    .line 239
    add-int/lit8 v11, v11, 0x1

    .line 240
    .line 241
    neg-int v11, v11

    .line 242
    invoke-virtual {v12, v11, v14}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    goto :goto_5

    .line 246
    :cond_7
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v11

    .line 250
    move-object v14, v11

    .line 251
    check-cast v14, Lz0/a;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 252
    .line 253
    :goto_5
    if-nez v14, :cond_9

    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_8
    move/from16 v18, v13

    .line 257
    .line 258
    :goto_6
    :try_start_a
    iget-object v14, v2, Lz0/p0;->e:Lz0/a;

    .line 259
    .line 260
    :cond_9
    new-instance v11, Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v6}, Lz0/l1;->f()Lz0/k1;

    .line 266
    .line 267
    .line 268
    move-result-object v12
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    .line 269
    :try_start_b
    invoke-virtual {v6, v14}, Lz0/l1;->d(Lz0/a;)I

    .line 270
    .line 271
    .line 272
    move-result v13

    .line 273
    invoke-static {v12, v11, v13}, Lz0/u;->b(Lz0/k1;Ljava/util/ArrayList;I)V

    .line 274
    .line 275
    .line 276
    sget-object v13, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_a

    .line 277
    .line 278
    :try_start_c
    invoke-virtual {v12}, Lz0/k1;->c()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 282
    .line 283
    .line 284
    move-result v12

    .line 285
    if-nez v12, :cond_b

    .line 286
    .line 287
    iget-object v12, v9, LA0/b;->b:LA0/a;

    .line 288
    .line 289
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 293
    .line 294
    .line 295
    move-result v13

    .line 296
    if-nez v13, :cond_a

    .line 297
    .line 298
    sget-object v13, LA0/d$d;->c:LA0/d$d;

    .line 299
    .line 300
    iget-object v12, v12, LA0/a;->b:LA0/h;

    .line 301
    .line 302
    invoke-virtual {v12, v13}, LA0/h;->l1(LA0/d;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 303
    .line 304
    .line 305
    move-object/from16 v19, v10

    .line 306
    .line 307
    const/4 v10, 0x1

    .line 308
    const/4 v13, 0x0

    .line 309
    :try_start_d
    invoke-static {v12, v10, v11, v13, v15}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_7

    .line 313
    :cond_a
    move-object/from16 v19, v10

    .line 314
    .line 315
    :goto_7
    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    if-eqz v5, :cond_c

    .line 320
    .line 321
    invoke-virtual {v7, v4}, Lz0/l1;->d(Lz0/a;)I

    .line 322
    .line 323
    .line 324
    move-result v4

    .line 325
    invoke-virtual {v1, v4}, Lz0/q;->I0(I)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 330
    .line 331
    .line 332
    move-result v10

    .line 333
    add-int/2addr v5, v10

    .line 334
    invoke-virtual {v1, v4, v5}, Lz0/q;->F0(II)V

    .line 335
    .line 336
    .line 337
    goto :goto_9

    .line 338
    :catchall_2
    move-exception v0

    .line 339
    :goto_8
    move-object/from16 v1, v19

    .line 340
    .line 341
    goto/16 :goto_d

    .line 342
    .line 343
    :cond_b
    move-object/from16 v19, v10

    .line 344
    .line 345
    :cond_c
    :goto_9
    invoke-virtual {v9, v0, v8, v2, v3}, LA0/b;->a(Lz0/o0;Lz0/x;Lz0/p0;Lz0/p0;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v6}, Lz0/l1;->f()Lz0/k1;

    .line 349
    .line 350
    .line 351
    move-result-object v10
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 352
    :try_start_e
    iget-object v11, v1, Lz0/q;->G:Lz0/k1;

    .line 353
    .line 354
    iget-object v12, v1, Lz0/q;->o:[I

    .line 355
    .line 356
    iget-object v13, v1, Lz0/q;->v:LF/B;

    .line 357
    .line 358
    const/4 v0, 0x0

    .line 359
    iput-object v0, v1, Lz0/q;->o:[I

    .line 360
    .line 361
    iput-object v0, v1, Lz0/q;->v:LF/B;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 362
    .line 363
    :try_start_f
    iput-object v10, v1, Lz0/q;->G:Lz0/k1;

    .line 364
    .line 365
    invoke-virtual {v6, v14}, Lz0/l1;->d(Lz0/a;)I

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    invoke-virtual {v10, v0}, Lz0/k1;->r(I)V

    .line 370
    .line 371
    .line 372
    iput v0, v9, LA0/b;->f:I

    .line 373
    .line 374
    new-instance v0, LA0/a;

    .line 375
    .line 376
    invoke-direct {v0}, LA0/a;-><init>()V

    .line 377
    .line 378
    .line 379
    iget-object v14, v9, LA0/b;->b:LA0/a;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 380
    .line 381
    :try_start_10
    iput-object v0, v9, LA0/b;->b:LA0/a;

    .line 382
    .line 383
    iget-boolean v4, v9, LA0/b;->e:Z
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 384
    .line 385
    const/4 v5, 0x0

    .line 386
    :try_start_11
    iput-boolean v5, v9, LA0/b;->e:Z

    .line 387
    .line 388
    iget-object v5, v2, Lz0/p0;->c:Lz0/L;

    .line 389
    .line 390
    iget-object v6, v3, Lz0/p0;->c:Lz0/L;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    .line 391
    .line 392
    move/from16 v20, v4

    .line 393
    .line 394
    :try_start_12
    iget v4, v10, Lz0/k1;->g:I

    .line 395
    .line 396
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    iget-object v2, v2, Lz0/p0;->f:Ljava/lang/Object;

    .line 401
    .line 402
    move-object/from16 v21, v6

    .line 403
    .line 404
    new-instance v6, LSb/X;

    .line 405
    .line 406
    move-object/from16 v22, v2

    .line 407
    .line 408
    const/4 v2, 0x4

    .line 409
    invoke-direct {v6, v1, v2, v3}, LSb/X;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_5

    .line 410
    .line 411
    .line 412
    move-object v2, v5

    .line 413
    move-object/from16 v23, v7

    .line 414
    .line 415
    move/from16 v7, v20

    .line 416
    .line 417
    move-object/from16 v3, v21

    .line 418
    .line 419
    move-object/from16 v5, v22

    .line 420
    .line 421
    :try_start_13
    invoke-virtual/range {v1 .. v6}, Lz0/q;->n0(Lz0/L;Lz0/L;Ljava/lang/Integer;Ljava/util/List;Loi/a;)Ljava/lang/Object;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 422
    .line 423
    .line 424
    :try_start_14
    iput-boolean v7, v9, LA0/b;->e:Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_7

    .line 425
    .line 426
    :try_start_15
    iput-object v14, v9, LA0/b;->b:LA0/a;

    .line 427
    .line 428
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    iget-object v2, v0, LA0/a;->b:LA0/h;

    .line 432
    .line 433
    invoke-virtual {v2}, LA0/h;->k1()Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    if-eqz v2, :cond_d

    .line 438
    .line 439
    sget-object v2, LA0/d$c;->c:LA0/d$c;

    .line 440
    .line 441
    iget-object v3, v14, LA0/a;->b:LA0/h;

    .line 442
    .line 443
    invoke-virtual {v3, v2}, LA0/h;->l1(LA0/d;)V

    .line 444
    .line 445
    .line 446
    const/4 v2, 0x1

    .line 447
    const/4 v5, 0x0

    .line 448
    invoke-static {v3, v5, v0, v2, v15}, LA0/h$b;->b(LA0/h;ILjava/lang/Object;ILjava/lang/Object;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_8

    .line 449
    .line 450
    .line 451
    :cond_d
    :try_start_16
    iput-object v11, v1, Lz0/q;->G:Lz0/k1;

    .line 452
    .line 453
    iput-object v12, v1, Lz0/q;->o:[I

    .line 454
    .line 455
    iput-object v13, v1, Lz0/q;->v:LF/B;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_3

    .line 456
    .line 457
    :try_start_17
    invoke-virtual {v10}, Lz0/k1;->c()V

    .line 458
    .line 459
    .line 460
    :goto_a
    iget-object v0, v9, LA0/b;->b:LA0/a;

    .line 461
    .line 462
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 463
    .line 464
    .line 465
    sget-object v2, LA0/d$B;->c:LA0/d$B;

    .line 466
    .line 467
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 468
    .line 469
    invoke-virtual {v0, v2}, LA0/h;->l1(LA0/d;)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_2

    .line 470
    .line 471
    .line 472
    const/16 v16, 0x1

    .line 473
    .line 474
    add-int/lit8 v13, v18, 0x1

    .line 475
    .line 476
    move/from16 v11, v17

    .line 477
    .line 478
    move-object/from16 v10, v19

    .line 479
    .line 480
    move-object/from16 v7, v23

    .line 481
    .line 482
    const/4 v12, 0x0

    .line 483
    goto/16 :goto_0

    .line 484
    .line 485
    :catchall_3
    move-exception v0

    .line 486
    goto :goto_c

    .line 487
    :catchall_4
    move-exception v0

    .line 488
    goto :goto_b

    .line 489
    :catchall_5
    move-exception v0

    .line 490
    move/from16 v7, v20

    .line 491
    .line 492
    goto :goto_b

    .line 493
    :catchall_6
    move-exception v0

    .line 494
    move v7, v4

    .line 495
    :goto_b
    :try_start_18
    iput-boolean v7, v9, LA0/b;->e:Z

    .line 496
    .line 497
    throw v0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_7

    .line 498
    :catchall_7
    move-exception v0

    .line 499
    :try_start_19
    iput-object v14, v9, LA0/b;->b:LA0/a;

    .line 500
    .line 501
    throw v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_8

    .line 502
    :catchall_8
    move-exception v0

    .line 503
    :try_start_1a
    iput-object v11, v1, Lz0/q;->G:Lz0/k1;

    .line 504
    .line 505
    iput-object v12, v1, Lz0/q;->o:[I

    .line 506
    .line 507
    iput-object v13, v1, Lz0/q;->v:LF/B;

    .line 508
    .line 509
    throw v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_3

    .line 510
    :goto_c
    :try_start_1b
    invoke-virtual {v10}, Lz0/k1;->c()V

    .line 511
    .line 512
    .line 513
    throw v0

    .line 514
    :catchall_9
    move-exception v0

    .line 515
    move-object/from16 v19, v10

    .line 516
    .line 517
    goto/16 :goto_8

    .line 518
    .line 519
    :catchall_a
    move-exception v0

    .line 520
    move-object/from16 v19, v10

    .line 521
    .line 522
    invoke-virtual {v12}, Lz0/k1;->c()V

    .line 523
    .line 524
    .line 525
    throw v0

    .line 526
    :cond_e
    move-object/from16 v19, v10

    .line 527
    .line 528
    invoke-virtual {v9}, LA0/b;->c()V

    .line 529
    .line 530
    .line 531
    iget-object v0, v9, LA0/b;->b:LA0/a;

    .line 532
    .line 533
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 534
    .line 535
    .line 536
    sget-object v1, LA0/d$k;->c:LA0/d$k;

    .line 537
    .line 538
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 539
    .line 540
    invoke-virtual {v0, v1}, LA0/h;->l1(LA0/d;)V

    .line 541
    .line 542
    .line 543
    const/4 v5, 0x0

    .line 544
    iput v5, v9, LA0/b;->f:I
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_2

    .line 545
    .line 546
    move-object/from16 v1, v19

    .line 547
    .line 548
    iput-object v1, v9, LA0/b;->b:LA0/a;

    .line 549
    .line 550
    return-void

    .line 551
    :goto_d
    iput-object v1, v9, LA0/b;->b:LA0/a;

    .line 552
    .line 553
    throw v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lz0/q;->y:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lz0/q;->w:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    iget p0, p0, Lz0/S0;->b:I

    .line 20
    .line 21
    and-int/lit8 p0, p0, 0x8

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public final j0(Lz0/n0;Lz0/J0;Ljava/lang/Object;)V
    .locals 8

    .line 1
    const v0, 0x78cc281

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1}, Lz0/q;->F(ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/q;->k0()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-wide v1, p0, Lz0/q;->T:J

    .line 14
    .line 15
    int-to-long v3, v0

    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    :try_start_0
    iput-wide v3, p0, Lz0/q;->T:J

    .line 19
    .line 20
    iget-boolean v3, p0, Lz0/q;->S:Z

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v3, p0, Lz0/q;->I:Lz0/o1;

    .line 25
    .line 26
    invoke-static {v3}, Lz0/o1;->z(Lz0/o1;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    :goto_0
    iget-boolean v3, p0, Lz0/q;->S:Z

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    :cond_1
    move v3, v5

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object v3, p0, Lz0/q;->G:Lz0/k1;

    .line 40
    .line 41
    invoke-virtual {v3}, Lz0/k1;->f()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_1

    .line 50
    .line 51
    move v3, v4

    .line 52
    :goto_1
    if-eqz v3, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, p2}, Lz0/q;->q0(Lz0/J0;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    sget-object v6, Lz0/v;->c:Lz0/y0;

    .line 58
    .line 59
    const/16 v7, 0xca

    .line 60
    .line 61
    invoke-virtual {p0, v7, v5, v6, p2}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lz0/q;->K:Lz0/J0;

    .line 65
    .line 66
    iget-boolean p2, p0, Lz0/q;->w:Z

    .line 67
    .line 68
    iput-boolean v3, p0, Lz0/q;->w:Z

    .line 69
    .line 70
    new-instance v3, Lz0/p;

    .line 71
    .line 72
    invoke-direct {v3, p1, p3}, Lz0/p;-><init>(Lz0/n0;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance p1, LH0/h;

    .line 76
    .line 77
    const p3, 0x559d962f

    .line 78
    .line 79
    .line 80
    invoke-direct {p1, p3, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, p1}, LFd/d;->l(Lz0/q;Loi/p;)V

    .line 84
    .line 85
    .line 86
    iput-boolean p2, p0, Lz0/q;->w:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    invoke-virtual {p0, v5}, Lz0/q;->Y(Z)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lz0/q;->K:Lz0/J0;

    .line 92
    .line 93
    iput-wide v1, p0, Lz0/q;->T:J

    .line 94
    .line 95
    invoke-virtual {p0, v5}, Lz0/q;->Y(Z)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :goto_2
    :try_start_1
    new-instance p2, LK/l1;

    .line 100
    .line 101
    const/4 p3, 0x6

    .line 102
    invoke-direct {p2, p0, p3}, LK/l1;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-static {p1, p2}, LG/b;->o(Ljava/lang/Throwable;Loi/a;)Z

    .line 106
    .line 107
    .line 108
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 109
    :catchall_1
    move-exception p1

    .line 110
    invoke-virtual {p0, v5}, Lz0/q;->Y(Z)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, Lz0/q;->K:Lz0/J0;

    .line 114
    .line 115
    iput-wide v1, p0, Lz0/q;->T:J

    .line 116
    .line 117
    invoke-virtual {p0, v5}, Lz0/q;->Y(Z)V

    .line 118
    .line 119
    .line 120
    throw p1
.end method

.method public final k()Lz0/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/c<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q;->a:Lp/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k0()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 2
    .line 3
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean p0, p0, Lz0/q;->r:Z

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    const-string p0, "A call to createNode(), emitNode() or useNode() expected"

    .line 12
    .line 13
    invoke-static {p0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 18
    .line 19
    invoke-virtual {v0}, Lz0/k1;->m()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-boolean p0, p0, Lz0/q;->y:Z

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    instance-of p0, v0, Lz0/g1;

    .line 28
    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    :cond_1
    return-object v1

    .line 32
    :cond_2
    return-object v0
.end method

.method public final l()V
    .locals 3

    .line 1
    const/16 v0, 0x7d

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {p0, v0, v2, v1, v1}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iput-boolean v2, p0, Lz0/q;->r:Z

    .line 9
    .line 10
    return-void
.end method

.method public final l0()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LN0/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/x;->i()Lz0/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast v0, Lz0/A;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    iget-object v2, v0, Lz0/A;->f:Lz0/l1;

    .line 19
    .line 20
    invoke-virtual {v2}, Lz0/l1;->f()Lz0/k1;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    :try_start_0
    iget v4, v3, Lz0/k1;->c:I

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static {v3, p0, v5, v4}, LN0/c;->b(Lz0/k1;Lz0/x;II)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    invoke-virtual {v3}, Lz0/k1;->c()V

    .line 32
    .line 33
    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Lz0/l1;->f()Lz0/k1;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v1, p0, v2}, LN0/c;->c(Lz0/k1;ILjava/lang/Integer;)Ljava/util/ArrayList;

    .line 49
    .line 50
    .line 51
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    invoke-virtual {v1}, Lz0/k1;->c()V

    .line 53
    .line 54
    .line 55
    iget-object v0, v0, Lz0/A;->X:Lz0/q;

    .line 56
    .line 57
    invoke-virtual {v0}, Lz0/q;->l0()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Ljava/lang/Iterable;

    .line 62
    .line 63
    invoke-static {v0, p0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :catchall_0
    move-exception p0

    .line 69
    invoke-virtual {v1}, Lz0/k1;->c()V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    :goto_1
    return-object v1

    .line 74
    :catchall_1
    move-exception p0

    .line 75
    invoke-virtual {v3}, Lz0/k1;->c()V

    .line 76
    .line 77
    .line 78
    throw p0
.end method

.method public final m()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lz0/q;->T:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final m0(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lz0/q;->G:Lz0/k1;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lz0/k1;->k(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    :cond_0
    iget-object v2, p0, Lz0/q;->G:Lz0/k1;

    .line 23
    .line 24
    iget-object v2, v2, Lz0/k1;->b:[I

    .line 25
    .line 26
    invoke-static {v0, v2}, Lz0/n1;->a(I[I)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    add-int/2addr v0, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return v1
.end method

.method public final n(I)V
    .locals 2

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    neg-int p1, p1

    .line 4
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 5
    .line 6
    :goto_0
    iget v1, v0, Lz0/o1;->v:I

    .line 7
    .line 8
    if-le v1, p1, :cond_2

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lz0/o1;->y(I)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0, v1}, Lz0/q;->Y(Z)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lz0/q;->I:Lz0/o1;

    .line 23
    .line 24
    :goto_1
    iget-boolean v1, p0, Lz0/q;->S:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget v1, v0, Lz0/o1;->v:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lz0/o1;->y(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0, v1}, Lz0/q;->Y(Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 39
    .line 40
    :goto_2
    iget v1, v0, Lz0/k1;->i:I

    .line 41
    .line 42
    if-le v1, p1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lz0/k1;->l(I)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {p0, v1}, Lz0/q;->Y(Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    return-void
.end method

.method public final n0(Lz0/L;Lz0/L;Ljava/lang/Integer;Ljava/util/List;Loi/a;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lz0/L;",
            "Lz0/L;",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lkotlin/Pair<",
            "Lz0/S0;",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Loi/a<",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lz0/q;->F:Z

    .line 2
    .line 3
    iget v1, p0, Lz0/q;->k:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    iput-boolean v2, p0, Lz0/q;->F:Z

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iput v2, p0, Lz0/q;->k:I

    .line 10
    .line 11
    move-object v3, p4

    .line 12
    check-cast v3, Ljava/util/Collection;

    .line 13
    .line 14
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    :goto_0
    if-ge v2, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {p4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Lkotlin/Pair;

    .line 25
    .line 26
    invoke-virtual {v4}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Lz0/S0;

    .line 31
    .line 32
    invoke-virtual {v4}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, v5, v4}, Lz0/q;->D0(Lz0/S0;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_3

    .line 44
    :cond_0
    const/4 v4, 0x0

    .line 45
    invoke-virtual {p0, v5, v4}, Lz0/q;->D0(Lz0/S0;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    if-eqz p1, :cond_3

    .line 52
    .line 53
    if-eqz p3, :cond_2

    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 p3, -0x1

    .line 61
    :goto_2
    invoke-interface {p1, p2, p3, p5}, Lz0/L;->B(Lz0/L;ILoi/a;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    :cond_3
    invoke-interface {p5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    :cond_4
    iput-boolean v0, p0, Lz0/q;->F:Z

    .line 72
    .line 73
    iput v1, p0, Lz0/q;->k:I

    .line 74
    .line 75
    return-object p1

    .line 76
    :goto_3
    iput-boolean v0, p0, Lz0/q;->F:Z

    .line 77
    .line 78
    iput v1, p0, Lz0/q;->k:I

    .line 79
    .line 80
    throw p1
.end method

.method public final o(Lz0/Q0;)V
    .locals 0

    .line 1
    instance-of p0, p1, Lz0/S0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lz0/S0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget p0, p1, Lz0/S0;->b:I

    .line 12
    .line 13
    or-int/lit8 p0, p0, 0x1

    .line 14
    .line 15
    iput p0, p1, Lz0/S0;->b:I

    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public final o0()V
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lz0/q;->F:Z

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iput-boolean v2, v0, Lz0/q;->F:Z

    .line 7
    .line 8
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 9
    .line 10
    iget v4, v3, Lz0/k1;->i:I

    .line 11
    .line 12
    iget-object v5, v3, Lz0/k1;->b:[I

    .line 13
    .line 14
    mul-int/lit8 v6, v4, 0x5

    .line 15
    .line 16
    const/4 v7, 0x3

    .line 17
    add-int/2addr v6, v7

    .line 18
    aget v5, v5, v6

    .line 19
    .line 20
    add-int/2addr v5, v4

    .line 21
    iget v8, v0, Lz0/q;->k:I

    .line 22
    .line 23
    iget-wide v9, v0, Lz0/q;->T:J

    .line 24
    .line 25
    iget v11, v0, Lz0/q;->l:I

    .line 26
    .line 27
    iget v12, v0, Lz0/q;->m:I

    .line 28
    .line 29
    iget-object v13, v0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 30
    .line 31
    iget v3, v3, Lz0/k1;->g:I

    .line 32
    .line 33
    invoke-static {v3, v13}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-gez v3, :cond_0

    .line 38
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    neg-int v3, v3

    .line 42
    :cond_0
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v14

    .line 46
    if-ge v3, v14, :cond_1

    .line 47
    .line 48
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Lz0/b0;

    .line 53
    .line 54
    iget v14, v3, Lz0/b0;->b:I

    .line 55
    .line 56
    if-ge v14, v5, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v3, 0x0

    .line 60
    :goto_0
    move/from16 v17, v7

    .line 61
    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    move v7, v4

    .line 65
    :goto_1
    if-eqz v3, :cond_2a

    .line 66
    .line 67
    move/from16 v18, v2

    .line 68
    .line 69
    iget v2, v3, Lz0/b0;->b:I

    .line 70
    .line 71
    invoke-static {v2, v13}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 72
    .line 73
    .line 74
    move-result v15

    .line 75
    if-ltz v15, :cond_2

    .line 76
    .line 77
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v15

    .line 81
    check-cast v15, Lz0/b0;

    .line 82
    .line 83
    :cond_2
    iget-object v15, v3, Lz0/b0;->c:Ljava/lang/Object;

    .line 84
    .line 85
    const-wide/16 v19, 0x80

    .line 86
    .line 87
    const-wide/16 v21, 0xff

    .line 88
    .line 89
    const-wide v23, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    const/16 v25, 0x7

    .line 95
    .line 96
    iget-object v3, v3, Lz0/b0;->a:Lz0/S0;

    .line 97
    .line 98
    if-nez v15, :cond_5

    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    move/from16 v27, v6

    .line 104
    .line 105
    :cond_3
    :goto_2
    move/from16 v29, v8

    .line 106
    .line 107
    move-wide/from16 v32, v9

    .line 108
    .line 109
    move/from16 v30, v11

    .line 110
    .line 111
    move/from16 v31, v12

    .line 112
    .line 113
    :cond_4
    :goto_3
    move/from16 v6, v18

    .line 114
    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_5
    const/16 v26, 0x8

    .line 118
    .line 119
    iget-object v14, v3, Lz0/S0;->g:LF/K;

    .line 120
    .line 121
    if-nez v14, :cond_6

    .line 122
    .line 123
    move/from16 v27, v6

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    move/from16 v27, v6

    .line 127
    .line 128
    instance-of v6, v15, Lz0/N;

    .line 129
    .line 130
    if-eqz v6, :cond_7

    .line 131
    .line 132
    check-cast v15, Lz0/N;

    .line 133
    .line 134
    invoke-static {v15, v14}, Lz0/S0;->a(Lz0/N;LF/K;)Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    move/from16 v29, v8

    .line 139
    .line 140
    move-wide/from16 v32, v9

    .line 141
    .line 142
    move/from16 v30, v11

    .line 143
    .line 144
    move/from16 v31, v12

    .line 145
    .line 146
    goto/16 :goto_6

    .line 147
    .line 148
    :cond_7
    instance-of v6, v15, LF/X;

    .line 149
    .line 150
    if-eqz v6, :cond_3

    .line 151
    .line 152
    check-cast v15, LF/X;

    .line 153
    .line 154
    invoke-virtual {v15}, LF/X;->c()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-eqz v6, :cond_c

    .line 159
    .line 160
    iget-object v6, v15, LF/X;->b:[Ljava/lang/Object;

    .line 161
    .line 162
    iget-object v15, v15, LF/X;->a:[J

    .line 163
    .line 164
    move-object/from16 v28, v6

    .line 165
    .line 166
    array-length v6, v15

    .line 167
    add-int/lit8 v6, v6, -0x2

    .line 168
    .line 169
    if-ltz v6, :cond_c

    .line 170
    .line 171
    move/from16 v29, v8

    .line 172
    .line 173
    move/from16 v30, v11

    .line 174
    .line 175
    move/from16 v31, v12

    .line 176
    .line 177
    const/4 v8, 0x0

    .line 178
    :goto_4
    aget-wide v11, v15, v8

    .line 179
    .line 180
    move-wide/from16 v32, v9

    .line 181
    .line 182
    not-long v9, v11

    .line 183
    shl-long v9, v9, v25

    .line 184
    .line 185
    and-long/2addr v9, v11

    .line 186
    and-long v9, v9, v23

    .line 187
    .line 188
    cmp-long v9, v9, v23

    .line 189
    .line 190
    if-eqz v9, :cond_b

    .line 191
    .line 192
    sub-int v9, v8, v6

    .line 193
    .line 194
    not-int v9, v9

    .line 195
    ushr-int/lit8 v9, v9, 0x1f

    .line 196
    .line 197
    rsub-int/lit8 v9, v9, 0x8

    .line 198
    .line 199
    const/4 v10, 0x0

    .line 200
    :goto_5
    if-ge v10, v9, :cond_a

    .line 201
    .line 202
    and-long v34, v11, v21

    .line 203
    .line 204
    cmp-long v34, v34, v19

    .line 205
    .line 206
    if-gez v34, :cond_8

    .line 207
    .line 208
    shl-int/lit8 v34, v8, 0x3

    .line 209
    .line 210
    add-int v34, v34, v10

    .line 211
    .line 212
    move/from16 v35, v10

    .line 213
    .line 214
    aget-object v10, v28, v34

    .line 215
    .line 216
    move-wide/from16 v36, v11

    .line 217
    .line 218
    instance-of v11, v10, Lz0/N;

    .line 219
    .line 220
    if-eqz v11, :cond_4

    .line 221
    .line 222
    check-cast v10, Lz0/N;

    .line 223
    .line 224
    invoke-static {v10, v14}, Lz0/S0;->a(Lz0/N;LF/K;)Z

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    if-eqz v10, :cond_9

    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    move/from16 v35, v10

    .line 232
    .line 233
    move-wide/from16 v36, v11

    .line 234
    .line 235
    :cond_9
    shr-long v11, v36, v26

    .line 236
    .line 237
    add-int/lit8 v10, v35, 0x1

    .line 238
    .line 239
    goto :goto_5

    .line 240
    :cond_a
    move/from16 v10, v26

    .line 241
    .line 242
    if-ne v9, v10, :cond_d

    .line 243
    .line 244
    :cond_b
    if-eq v8, v6, :cond_d

    .line 245
    .line 246
    add-int/lit8 v8, v8, 0x1

    .line 247
    .line 248
    move-wide/from16 v9, v32

    .line 249
    .line 250
    const/16 v26, 0x8

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_c
    move/from16 v29, v8

    .line 254
    .line 255
    move-wide/from16 v32, v9

    .line 256
    .line 257
    move/from16 v30, v11

    .line 258
    .line 259
    move/from16 v31, v12

    .line 260
    .line 261
    :cond_d
    const/4 v6, 0x0

    .line 262
    :goto_6
    if-eqz v6, :cond_21

    .line 263
    .line 264
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 265
    .line 266
    invoke-virtual {v6, v2}, Lz0/k1;->r(I)V

    .line 267
    .line 268
    .line 269
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 270
    .line 271
    iget v6, v6, Lz0/k1;->g:I

    .line 272
    .line 273
    invoke-virtual {v0, v7, v6, v4}, Lz0/q;->r0(III)V

    .line 274
    .line 275
    .line 276
    iget-object v7, v0, Lz0/q;->G:Lz0/k1;

    .line 277
    .line 278
    invoke-virtual {v7, v6}, Lz0/k1;->q(I)I

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    :goto_7
    if-eq v7, v4, :cond_e

    .line 283
    .line 284
    iget-object v8, v0, Lz0/q;->G:Lz0/k1;

    .line 285
    .line 286
    invoke-virtual {v8, v7}, Lz0/k1;->l(I)Z

    .line 287
    .line 288
    .line 289
    move-result v8

    .line 290
    if-nez v8, :cond_e

    .line 291
    .line 292
    iget-object v8, v0, Lz0/q;->G:Lz0/k1;

    .line 293
    .line 294
    invoke-virtual {v8, v7}, Lz0/k1;->q(I)I

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    goto :goto_7

    .line 299
    :cond_e
    iget-object v8, v0, Lz0/q;->G:Lz0/k1;

    .line 300
    .line 301
    invoke-virtual {v8, v7}, Lz0/k1;->l(I)Z

    .line 302
    .line 303
    .line 304
    move-result v8

    .line 305
    if-eqz v8, :cond_f

    .line 306
    .line 307
    const/4 v8, 0x0

    .line 308
    goto :goto_8

    .line 309
    :cond_f
    move/from16 v8, v29

    .line 310
    .line 311
    :goto_8
    if-ne v7, v6, :cond_10

    .line 312
    .line 313
    goto :goto_b

    .line 314
    :cond_10
    invoke-virtual {v0, v7}, Lz0/q;->I0(I)I

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    iget-object v10, v0, Lz0/q;->G:Lz0/k1;

    .line 319
    .line 320
    invoke-virtual {v10, v6}, Lz0/k1;->o(I)I

    .line 321
    .line 322
    .line 323
    move-result v10

    .line 324
    sub-int/2addr v9, v10

    .line 325
    add-int/2addr v9, v8

    .line 326
    :cond_11
    if-ge v8, v9, :cond_13

    .line 327
    .line 328
    if-eq v7, v2, :cond_13

    .line 329
    .line 330
    add-int/lit8 v7, v7, 0x1

    .line 331
    .line 332
    :goto_9
    if-ge v7, v2, :cond_13

    .line 333
    .line 334
    iget-object v10, v0, Lz0/q;->G:Lz0/k1;

    .line 335
    .line 336
    iget-object v11, v10, Lz0/k1;->b:[I

    .line 337
    .line 338
    mul-int/lit8 v12, v7, 0x5

    .line 339
    .line 340
    add-int/lit8 v12, v12, 0x3

    .line 341
    .line 342
    aget v11, v11, v12

    .line 343
    .line 344
    add-int/2addr v11, v7

    .line 345
    if-lt v2, v11, :cond_11

    .line 346
    .line 347
    invoke-virtual {v10, v7}, Lz0/k1;->l(I)Z

    .line 348
    .line 349
    .line 350
    move-result v10

    .line 351
    if-eqz v10, :cond_12

    .line 352
    .line 353
    move/from16 v7, v18

    .line 354
    .line 355
    goto :goto_a

    .line 356
    :cond_12
    invoke-virtual {v0, v7}, Lz0/q;->I0(I)I

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    :goto_a
    add-int/2addr v8, v7

    .line 361
    move v7, v11

    .line 362
    goto :goto_9

    .line 363
    :cond_13
    :goto_b
    iput v8, v0, Lz0/q;->k:I

    .line 364
    .line 365
    invoke-virtual {v0, v6}, Lz0/q;->m0(I)I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    iput v2, v0, Lz0/q;->m:I

    .line 370
    .line 371
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 372
    .line 373
    invoke-virtual {v2, v6}, Lz0/k1;->q(I)I

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    const/4 v7, 0x0

    .line 378
    int-to-long v8, v7

    .line 379
    move/from16 v10, v17

    .line 380
    .line 381
    const/4 v7, 0x0

    .line 382
    :goto_c
    if-ltz v2, :cond_1d

    .line 383
    .line 384
    if-ne v2, v4, :cond_14

    .line 385
    .line 386
    move-wide/from16 v11, v32

    .line 387
    .line 388
    invoke-static {v11, v12, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 389
    .line 390
    .line 391
    move-result-wide v14

    .line 392
    xor-long/2addr v8, v14

    .line 393
    move/from16 v16, v6

    .line 394
    .line 395
    goto/16 :goto_10

    .line 396
    .line 397
    :cond_14
    move-wide/from16 v11, v32

    .line 398
    .line 399
    iget-object v14, v0, Lz0/q;->G:Lz0/k1;

    .line 400
    .line 401
    invoke-virtual {v14, v2}, Lz0/k1;->k(I)Z

    .line 402
    .line 403
    .line 404
    move-result v15

    .line 405
    move/from16 v16, v6

    .line 406
    .line 407
    iget-object v6, v14, Lz0/k1;->b:[I

    .line 408
    .line 409
    move-wide/from16 v19, v8

    .line 410
    .line 411
    const v8, 0x78cc281

    .line 412
    .line 413
    .line 414
    if-eqz v15, :cond_18

    .line 415
    .line 416
    invoke-virtual {v14, v2, v6}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    if-eqz v6, :cond_17

    .line 421
    .line 422
    instance-of v9, v6, Ljava/lang/Enum;

    .line 423
    .line 424
    if-eqz v9, :cond_15

    .line 425
    .line 426
    check-cast v6, Ljava/lang/Enum;

    .line 427
    .line 428
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 429
    .line 430
    .line 431
    move-result v6

    .line 432
    goto :goto_e

    .line 433
    :cond_15
    instance-of v9, v6, Lz0/n0;

    .line 434
    .line 435
    if-eqz v9, :cond_16

    .line 436
    .line 437
    move v6, v8

    .line 438
    goto :goto_e

    .line 439
    :cond_16
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    goto :goto_e

    .line 444
    :cond_17
    const/4 v6, 0x0

    .line 445
    goto :goto_e

    .line 446
    :cond_18
    invoke-virtual {v14, v2}, Lz0/k1;->i(I)I

    .line 447
    .line 448
    .line 449
    move-result v9

    .line 450
    const/16 v15, 0xcf

    .line 451
    .line 452
    if-ne v9, v15, :cond_1a

    .line 453
    .line 454
    invoke-virtual {v14, v2, v6}, Lz0/k1;->b(I[I)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    if-eqz v6, :cond_1a

    .line 459
    .line 460
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 461
    .line 462
    invoke-virtual {v6, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v14

    .line 466
    if-eqz v14, :cond_19

    .line 467
    .line 468
    goto :goto_d

    .line 469
    :cond_19
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 470
    .line 471
    .line 472
    move-result v6

    .line 473
    goto :goto_e

    .line 474
    :cond_1a
    :goto_d
    move v6, v9

    .line 475
    :goto_e
    if-ne v6, v8, :cond_1b

    .line 476
    .line 477
    int-to-long v8, v6

    .line 478
    invoke-static {v8, v9, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 479
    .line 480
    .line 481
    move-result-wide v6

    .line 482
    xor-long v8, v19, v6

    .line 483
    .line 484
    goto :goto_10

    .line 485
    :cond_1b
    iget-object v8, v0, Lz0/q;->G:Lz0/k1;

    .line 486
    .line 487
    invoke-virtual {v8, v2}, Lz0/k1;->k(I)Z

    .line 488
    .line 489
    .line 490
    move-result v8

    .line 491
    if-eqz v8, :cond_1c

    .line 492
    .line 493
    const/4 v8, 0x0

    .line 494
    goto :goto_f

    .line 495
    :cond_1c
    invoke-virtual {v0, v2}, Lz0/q;->m0(I)I

    .line 496
    .line 497
    .line 498
    move-result v8

    .line 499
    :goto_f
    int-to-long v14, v6

    .line 500
    invoke-static {v14, v15, v10}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 501
    .line 502
    .line 503
    move-result-wide v14

    .line 504
    xor-long v14, v19, v14

    .line 505
    .line 506
    int-to-long v8, v8

    .line 507
    invoke-static {v8, v9, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 508
    .line 509
    .line 510
    move-result-wide v8

    .line 511
    xor-long/2addr v8, v14

    .line 512
    add-int/lit8 v10, v10, 0x6

    .line 513
    .line 514
    rem-int/lit8 v10, v10, 0x40

    .line 515
    .line 516
    add-int/lit8 v7, v7, 0x6

    .line 517
    .line 518
    rem-int/lit8 v7, v7, 0x40

    .line 519
    .line 520
    iget-object v6, v0, Lz0/q;->G:Lz0/k1;

    .line 521
    .line 522
    invoke-virtual {v6, v2}, Lz0/k1;->q(I)I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    move-wide/from16 v32, v11

    .line 527
    .line 528
    move/from16 v6, v16

    .line 529
    .line 530
    goto/16 :goto_c

    .line 531
    .line 532
    :cond_1d
    move/from16 v16, v6

    .line 533
    .line 534
    move-wide/from16 v19, v8

    .line 535
    .line 536
    move-wide/from16 v11, v32

    .line 537
    .line 538
    :goto_10
    iput-wide v8, v0, Lz0/q;->T:J

    .line 539
    .line 540
    const/4 v2, 0x0

    .line 541
    iput-object v2, v0, Lz0/q;->K:Lz0/J0;

    .line 542
    .line 543
    iget-object v3, v3, Lz0/S0;->d:Loi/p;

    .line 544
    .line 545
    if-eqz v3, :cond_20

    .line 546
    .line 547
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    .line 549
    .line 550
    move-result-object v6

    .line 551
    invoke-interface {v3, v0, v6}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    iput-object v2, v0, Lz0/q;->K:Lz0/J0;

    .line 555
    .line 556
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 557
    .line 558
    iget-object v6, v3, Lz0/k1;->b:[I

    .line 559
    .line 560
    aget v6, v6, v27

    .line 561
    .line 562
    add-int/2addr v6, v4

    .line 563
    iget v7, v3, Lz0/k1;->g:I

    .line 564
    .line 565
    if-lt v7, v4, :cond_1e

    .line 566
    .line 567
    if-gt v7, v6, :cond_1e

    .line 568
    .line 569
    move/from16 v8, v18

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :cond_1e
    const/4 v8, 0x0

    .line 573
    :goto_11
    if-nez v8, :cond_1f

    .line 574
    .line 575
    new-instance v8, Ljava/lang/StringBuilder;

    .line 576
    .line 577
    const-string v9, "Index "

    .line 578
    .line 579
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    const-string v9, " is not a parent of "

    .line 586
    .line 587
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v7

    .line 597
    invoke-static {v7}, Lz0/v;->a(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    :cond_1f
    iput v4, v3, Lz0/k1;->i:I

    .line 601
    .line 602
    iput v6, v3, Lz0/k1;->h:I

    .line 603
    .line 604
    const/4 v7, 0x0

    .line 605
    iput v7, v3, Lz0/k1;->l:I

    .line 606
    .line 607
    iput v7, v3, Lz0/k1;->m:I

    .line 608
    .line 609
    move-wide/from16 v33, v11

    .line 610
    .line 611
    move/from16 v7, v16

    .line 612
    .line 613
    move/from16 v16, v18

    .line 614
    .line 615
    const/4 v2, 0x0

    .line 616
    goto/16 :goto_1a

    .line 617
    .line 618
    :cond_20
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 619
    .line 620
    const-string v1, "Invalid restart scope"

    .line 621
    .line 622
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    throw v0

    .line 626
    :cond_21
    move-wide/from16 v11, v32

    .line 627
    .line 628
    const/4 v2, 0x0

    .line 629
    iget-object v6, v0, Lz0/q;->E:Ljava/util/ArrayList;

    .line 630
    .line 631
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    iget-object v8, v0, Lz0/q;->g:Lcom/google/android/gms/internal/measurement/t2;

    .line 635
    .line 636
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t2;->a()V

    .line 637
    .line 638
    .line 639
    iget-object v8, v3, Lz0/S0;->a:Lz0/T0;

    .line 640
    .line 641
    if-eqz v8, :cond_27

    .line 642
    .line 643
    iget-object v9, v3, Lz0/S0;->f:LF/G;

    .line 644
    .line 645
    if-eqz v9, :cond_27

    .line 646
    .line 647
    move/from16 v10, v18

    .line 648
    .line 649
    invoke-virtual {v3, v10}, Lz0/S0;->e(Z)V

    .line 650
    .line 651
    .line 652
    :try_start_0
    iget-object v10, v9, LF/N;->b:[Ljava/lang/Object;

    .line 653
    .line 654
    iget-object v14, v9, LF/N;->c:[I

    .line 655
    .line 656
    iget-object v9, v9, LF/N;->a:[J

    .line 657
    .line 658
    array-length v15, v9

    .line 659
    add-int/lit8 v15, v15, -0x2

    .line 660
    .line 661
    if-ltz v15, :cond_26

    .line 662
    .line 663
    move-object/from16 v32, v9

    .line 664
    .line 665
    move-object/from16 v28, v10

    .line 666
    .line 667
    const/4 v2, 0x0

    .line 668
    :goto_12
    aget-wide v9, v32, v2

    .line 669
    .line 670
    move-wide/from16 v33, v11

    .line 671
    .line 672
    not-long v11, v9

    .line 673
    shl-long v11, v11, v25

    .line 674
    .line 675
    and-long/2addr v11, v9

    .line 676
    and-long v11, v11, v23

    .line 677
    .line 678
    cmp-long v11, v11, v23

    .line 679
    .line 680
    if-eqz v11, :cond_25

    .line 681
    .line 682
    sub-int v11, v2, v15

    .line 683
    .line 684
    not-int v11, v11

    .line 685
    ushr-int/lit8 v11, v11, 0x1f

    .line 686
    .line 687
    const/16 v26, 0x8

    .line 688
    .line 689
    rsub-int/lit8 v11, v11, 0x8

    .line 690
    .line 691
    move-wide/from16 v35, v9

    .line 692
    .line 693
    const/4 v9, 0x0

    .line 694
    :goto_13
    if-ge v9, v11, :cond_23

    .line 695
    .line 696
    and-long v37, v35, v21

    .line 697
    .line 698
    cmp-long v10, v37, v19

    .line 699
    .line 700
    if-gez v10, :cond_22

    .line 701
    .line 702
    shl-int/lit8 v10, v2, 0x3

    .line 703
    .line 704
    add-int/2addr v10, v9

    .line 705
    aget-object v12, v28, v10

    .line 706
    .line 707
    aget v10, v14, v10

    .line 708
    .line 709
    invoke-interface {v8, v12}, Lz0/T0;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 710
    .line 711
    .line 712
    :cond_22
    const/16 v10, 0x8

    .line 713
    .line 714
    goto :goto_14

    .line 715
    :catchall_0
    move-exception v0

    .line 716
    const/4 v2, 0x0

    .line 717
    goto :goto_18

    .line 718
    :goto_14
    shr-long v35, v35, v10

    .line 719
    .line 720
    add-int/lit8 v9, v9, 0x1

    .line 721
    .line 722
    goto :goto_13

    .line 723
    :cond_23
    const/16 v10, 0x8

    .line 724
    .line 725
    if-ne v11, v10, :cond_24

    .line 726
    .line 727
    goto :goto_16

    .line 728
    :cond_24
    :goto_15
    const/4 v2, 0x0

    .line 729
    goto :goto_17

    .line 730
    :cond_25
    const/16 v10, 0x8

    .line 731
    .line 732
    :goto_16
    if-eq v2, v15, :cond_24

    .line 733
    .line 734
    add-int/lit8 v2, v2, 0x1

    .line 735
    .line 736
    move-wide/from16 v11, v33

    .line 737
    .line 738
    goto :goto_12

    .line 739
    :cond_26
    move-wide/from16 v33, v11

    .line 740
    .line 741
    goto :goto_15

    .line 742
    :goto_17
    invoke-virtual {v3, v2}, Lz0/S0;->e(Z)V

    .line 743
    .line 744
    .line 745
    goto :goto_19

    .line 746
    :goto_18
    invoke-virtual {v3, v2}, Lz0/S0;->e(Z)V

    .line 747
    .line 748
    .line 749
    throw v0

    .line 750
    :cond_27
    move-wide/from16 v33, v11

    .line 751
    .line 752
    const/4 v2, 0x0

    .line 753
    :goto_19
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 754
    .line 755
    .line 756
    move-result v3

    .line 757
    const/16 v18, 0x1

    .line 758
    .line 759
    add-int/lit8 v3, v3, -0x1

    .line 760
    .line 761
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 762
    .line 763
    .line 764
    :goto_1a
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 765
    .line 766
    iget v3, v3, Lz0/k1;->g:I

    .line 767
    .line 768
    invoke-static {v3, v13}, Lz0/u;->c(ILjava/util/ArrayList;)I

    .line 769
    .line 770
    .line 771
    move-result v3

    .line 772
    if-gez v3, :cond_28

    .line 773
    .line 774
    add-int/lit8 v3, v3, 0x1

    .line 775
    .line 776
    neg-int v3, v3

    .line 777
    :cond_28
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 778
    .line 779
    .line 780
    move-result v6

    .line 781
    if-ge v3, v6, :cond_29

    .line 782
    .line 783
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v3

    .line 787
    check-cast v3, Lz0/b0;

    .line 788
    .line 789
    iget v6, v3, Lz0/b0;->b:I

    .line 790
    .line 791
    if-ge v6, v5, :cond_29

    .line 792
    .line 793
    goto :goto_1b

    .line 794
    :cond_29
    const/4 v3, 0x0

    .line 795
    :goto_1b
    move/from16 v2, v18

    .line 796
    .line 797
    move/from16 v6, v27

    .line 798
    .line 799
    move/from16 v8, v29

    .line 800
    .line 801
    move/from16 v11, v30

    .line 802
    .line 803
    move/from16 v12, v31

    .line 804
    .line 805
    move-wide/from16 v9, v33

    .line 806
    .line 807
    goto/16 :goto_1

    .line 808
    .line 809
    :cond_2a
    move/from16 v29, v8

    .line 810
    .line 811
    move-wide/from16 v33, v9

    .line 812
    .line 813
    move/from16 v30, v11

    .line 814
    .line 815
    move/from16 v31, v12

    .line 816
    .line 817
    if-eqz v16, :cond_2b

    .line 818
    .line 819
    invoke-virtual {v0, v7, v4, v4}, Lz0/q;->r0(III)V

    .line 820
    .line 821
    .line 822
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 823
    .line 824
    invoke-virtual {v2}, Lz0/k1;->t()V

    .line 825
    .line 826
    .line 827
    invoke-virtual {v0, v4}, Lz0/q;->I0(I)I

    .line 828
    .line 829
    .line 830
    move-result v2

    .line 831
    add-int v8, v29, v2

    .line 832
    .line 833
    iput v8, v0, Lz0/q;->k:I

    .line 834
    .line 835
    add-int v11, v30, v2

    .line 836
    .line 837
    iput v11, v0, Lz0/q;->l:I

    .line 838
    .line 839
    move/from16 v2, v31

    .line 840
    .line 841
    iput v2, v0, Lz0/q;->m:I

    .line 842
    .line 843
    :goto_1c
    move-wide/from16 v11, v33

    .line 844
    .line 845
    goto :goto_1d

    .line 846
    :cond_2b
    invoke-virtual {v0}, Lz0/q;->x0()V

    .line 847
    .line 848
    .line 849
    goto :goto_1c

    .line 850
    :goto_1d
    iput-wide v11, v0, Lz0/q;->T:J

    .line 851
    .line 852
    iput-boolean v1, v0, Lz0/q;->F:Z

    .line 853
    .line 854
    return-void
.end method

.method public final p()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/q;->R:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    iget v0, v0, Lz0/k1;->g:I

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lz0/q;->s0(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object p0, p0, Lz0/q;->M:LA0/b;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LA0/b;->e(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LA0/b;->f()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LA0/b;->b:LA0/a;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    sget-object v1, LA0/d$x;->c:LA0/d$x;

    .line 23
    .line 24
    iget-object v0, v0, LA0/a;->b:LA0/h;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LA0/h;->l1(LA0/d;)V

    .line 27
    .line 28
    .line 29
    iget v0, p0, LA0/b;->f:I

    .line 30
    .line 31
    iget-object v1, p0, LA0/b;->a:Lz0/q;

    .line 32
    .line 33
    iget-object v1, v1, Lz0/q;->G:Lz0/k1;

    .line 34
    .line 35
    iget-object v2, v1, Lz0/k1;->b:[I

    .line 36
    .line 37
    iget v1, v1, Lz0/k1;->g:I

    .line 38
    .line 39
    mul-int/lit8 v1, v1, 0x5

    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x3

    .line 42
    .line 43
    aget v1, v2, v1

    .line 44
    .line 45
    add-int/2addr v1, v0

    .line 46
    iput v1, p0, LA0/b;->f:I

    .line 47
    .line 48
    return-void
.end method

.method public final q()Lz0/J0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz0/q;->T()Lz0/J0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final q0(Lz0/J0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/q;->v:LF/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LF/B;

    .line 6
    .line 7
    invoke-direct {v0}, LF/B;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lz0/q;->v:LF/B;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lz0/q;->G:Lz0/k1;

    .line 13
    .line 14
    iget p0, p0, Lz0/k1;->g:I

    .line 15
    .line 16
    invoke-virtual {v0, p0, p1}, LF/B;->i(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final r()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lz0/q;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "A call to createNode(), emitNode() or useNode() expected was not expected"

    .line 6
    .line 7
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lz0/q;->r:Z

    .line 12
    .line 13
    iget-boolean v0, p0, Lz0/q;->S:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v0, "useNode() called while inserting"

    .line 18
    .line 19
    invoke-static {v0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 23
    .line 24
    iget v1, v0, Lz0/k1;->i:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lz0/k1;->n(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 31
    .line 32
    invoke-virtual {v1}, LA0/b;->d()V

    .line 33
    .line 34
    .line 35
    iget-object v2, v1, LA0/b;->h:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iget-boolean p0, p0, Lz0/q;->y:Z

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    instance-of p0, v0, Lz0/j;

    .line 45
    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, LA0/b;->c()V

    .line 49
    .line 50
    .line 51
    iget-object p0, v1, LA0/b;->b:LA0/a;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    sget-object v0, LA0/d$J;->c:LA0/d$J;

    .line 59
    .line 60
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 61
    .line 62
    invoke-virtual {p0, v0}, LA0/h;->l1(LA0/d;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public final r0(III)V
    .locals 6

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eq p1, p3, :cond_9

    .line 7
    .line 8
    if-ne p2, p3, :cond_1

    .line 9
    .line 10
    goto/16 :goto_6

    .line 11
    .line 12
    :cond_1
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ne v1, p2, :cond_2

    .line 17
    .line 18
    move p3, p2

    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_2
    invoke-virtual {v0, p2}, Lz0/k1;->q(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ne v1, p1, :cond_3

    .line 26
    .line 27
    :goto_0
    move p3, p1

    .line 28
    goto :goto_6

    .line 29
    :cond_3
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, p2}, Lz0/k1;->q(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-ne v1, v2, :cond_4

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    goto :goto_6

    .line 44
    :cond_4
    const/4 v1, 0x0

    .line 45
    move v2, p1

    .line 46
    move v3, v1

    .line 47
    :goto_1
    if-lez v2, :cond_5

    .line 48
    .line 49
    if-eq v2, p3, :cond_5

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lz0/k1;->q(I)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    move v2, p2

    .line 59
    move v4, v1

    .line 60
    :goto_2
    if-lez v2, :cond_6

    .line 61
    .line 62
    if-eq v2, p3, :cond_6

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Lz0/k1;->q(I)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_6
    sub-int p3, v3, v4

    .line 72
    .line 73
    move v5, p1

    .line 74
    move v2, v1

    .line 75
    :goto_3
    if-ge v2, p3, :cond_7

    .line 76
    .line 77
    invoke-virtual {v0, v5}, Lz0/k1;->q(I)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    add-int/lit8 v2, v2, 0x1

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_7
    sub-int/2addr v4, v3

    .line 85
    move p3, p2

    .line 86
    :goto_4
    if-ge v1, v4, :cond_8

    .line 87
    .line 88
    invoke-virtual {v0, p3}, Lz0/k1;->q(I)I

    .line 89
    .line 90
    .line 91
    move-result p3

    .line 92
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_8
    move v1, p3

    .line 96
    move p3, v5

    .line 97
    :goto_5
    if-eq p3, v1, :cond_9

    .line 98
    .line 99
    invoke-virtual {v0, p3}, Lz0/k1;->q(I)I

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    invoke-virtual {v0, v1}, Lz0/k1;->q(I)I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    goto :goto_5

    .line 108
    :cond_9
    :goto_6
    if-lez p1, :cond_b

    .line 109
    .line 110
    if-eq p1, p3, :cond_b

    .line 111
    .line 112
    invoke-virtual {v0, p1}, Lz0/k1;->l(I)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_a

    .line 117
    .line 118
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 119
    .line 120
    invoke-virtual {v1}, LA0/b;->b()V

    .line 121
    .line 122
    .line 123
    :cond_a
    invoke-virtual {v0, p1}, Lz0/k1;->q(I)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    goto :goto_6

    .line 128
    :cond_b
    invoke-virtual {p0, p2, p3}, Lz0/q;->X(II)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public final s(IZ)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p1, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p1, :cond_5

    .line 5
    .line 6
    iget-boolean p1, p0, Lz0/q;->S:Z

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-boolean p1, p0, Lz0/q;->y:Z

    .line 11
    .line 12
    if-eqz p1, :cond_5

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lz0/q;->P:Lz0/i1;

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-nez p2, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    invoke-interface {p1}, Lz0/i1;->c()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_7

    .line 31
    .line 32
    iget p1, p2, Lz0/S0;->b:I

    .line 33
    .line 34
    and-int/lit16 v2, p1, 0x200

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    return v0

    .line 39
    :cond_3
    or-int/lit8 v0, p1, 0x1

    .line 40
    .line 41
    iput v0, p2, Lz0/S0;->b:I

    .line 42
    .line 43
    iget-boolean v2, p0, Lz0/q;->y:Z

    .line 44
    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    or-int/lit16 p1, p1, 0x81

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    and-int/lit16 p1, v0, -0x81

    .line 51
    .line 52
    :goto_0
    or-int/lit16 p1, p1, 0x100

    .line 53
    .line 54
    iput p1, p2, Lz0/S0;->b:I

    .line 55
    .line 56
    iget-object p1, p0, Lz0/q;->M:LA0/b;

    .line 57
    .line 58
    iget-object p1, p1, LA0/b;->b:LA0/a;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v0, LA0/d$w;->c:LA0/d$w;

    .line 64
    .line 65
    iget-object p1, p1, LA0/a;->b:LA0/h;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, LA0/h;->l1(LA0/d;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v1, p2}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, p0, Lz0/q;->b:Lz0/x;

    .line 74
    .line 75
    invoke-virtual {p0, p2}, Lz0/x;->s(Lz0/S0;)V

    .line 76
    .line 77
    .line 78
    return v1

    .line 79
    :cond_5
    if-nez p2, :cond_7

    .line 80
    .line 81
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-nez p0, :cond_6

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_6
    return v1

    .line 89
    :cond_7
    :goto_1
    return v0
.end method

.method public final s0(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz0/k1;->l(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LA0/b;->d()V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lz0/q;->G:Lz0/k1;

    .line 15
    .line 16
    invoke-virtual {v2, p1}, Lz0/k1;->n(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1}, LA0/b;->d()V

    .line 21
    .line 22
    .line 23
    iget-object v3, v1, LA0/b;->h:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 v2, 0x0

    .line 29
    invoke-static {p0, p1, p1, v0, v2}, Lz0/q;->v0(Lz0/q;IIZI)I

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, LA0/b;->d()V

    .line 33
    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, LA0/b;->b()V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final t(Ljava/lang/Object;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lz0/c1;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lz0/d1;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lz0/c1;

    .line 9
    .line 10
    iget v2, p0, Lz0/q;->m:I

    .line 11
    .line 12
    add-int/lit8 v2, v2, -0x1

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lz0/d1;-><init>(Lz0/c1;I)V

    .line 15
    .line 16
    .line 17
    iget-boolean v1, p0, Lz0/q;->S:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lz0/q;->M:LA0/b;

    .line 22
    .line 23
    iget-object v1, v1, LA0/b;->b:LA0/a;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    sget-object v2, LA0/d$v;->c:LA0/d$v;

    .line 29
    .line 30
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, LA0/h;->l1(LA0/d;)V

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {v1, v2, v0}, LA0/h$b;->a(LA0/h;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v1, p0, Lz0/q;->d:LF/M;

    .line 40
    .line 41
    invoke-virtual {v1, p1}, LF/M;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-object p1, v0

    .line 45
    :cond_1
    invoke-virtual {p0, p1}, Lz0/q;->H0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final u()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lz0/q;->Y(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final v()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lz0/q;->q:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lz0/q;->C:Z

    .line 5
    .line 6
    iget-object v0, p0, Lz0/q;->c:Lz0/l1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lz0/l1;->e()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lz0/q;->H:Lz0/l1;

    .line 12
    .line 13
    invoke-virtual {v0}, Lz0/l1;->e()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lz0/q;->I:Lz0/o1;

    .line 17
    .line 18
    iget-object v0, p0, Lz0/o1;->a:Lz0/l1;

    .line 19
    .line 20
    iget-object v1, v0, Lz0/l1;->k:Ljava/util/HashMap;

    .line 21
    .line 22
    iput-object v1, p0, Lz0/o1;->e:Ljava/util/HashMap;

    .line 23
    .line 24
    iget-object v0, v0, Lz0/l1;->l:LF/B;

    .line 25
    .line 26
    iput-object v0, p0, Lz0/o1;->f:LF/B;

    .line 27
    .line 28
    return-void
.end method

.method public final w()Lz0/S0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz0/q;->f0()Lz0/S0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final w0()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lz0/q;->s:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget v1, v0, Lz0/q;->l:I

    .line 12
    .line 13
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 14
    .line 15
    invoke-virtual {v2}, Lz0/k1;->s()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int/2addr v2, v1

    .line 20
    iput v2, v0, Lz0/q;->l:I

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v1, v0, Lz0/q;->G:Lz0/k1;

    .line 24
    .line 25
    invoke-virtual {v1}, Lz0/k1;->g()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget v3, v1, Lz0/k1;->g:I

    .line 30
    .line 31
    iget v4, v1, Lz0/k1;->h:I

    .line 32
    .line 33
    iget-object v6, v1, Lz0/k1;->b:[I

    .line 34
    .line 35
    if-ge v3, v4, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1, v3, v6}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v3, 0x0

    .line 43
    :goto_0
    invoke-virtual {v1}, Lz0/k1;->f()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iget v7, v0, Lz0/q;->m:I

    .line 48
    .line 49
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 50
    .line 51
    const/16 v9, 0xcf

    .line 52
    .line 53
    const/4 v10, 0x0

    .line 54
    const/4 v11, 0x3

    .line 55
    if-nez v3, :cond_3

    .line 56
    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    if-ne v2, v9, :cond_2

    .line 60
    .line 61
    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v12

    .line 65
    if-nez v12, :cond_2

    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 68
    .line 69
    .line 70
    move-result v12

    .line 71
    iget-wide v13, v0, Lz0/q;->T:J

    .line 72
    .line 73
    invoke-static {v13, v14, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 74
    .line 75
    .line 76
    move-result-wide v13

    .line 77
    move-object/from16 v16, v6

    .line 78
    .line 79
    int-to-long v5, v12

    .line 80
    xor-long/2addr v5, v13

    .line 81
    invoke-static {v5, v6, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 82
    .line 83
    .line 84
    move-result-wide v5

    .line 85
    int-to-long v12, v7

    .line 86
    xor-long/2addr v5, v12

    .line 87
    iput-wide v5, v0, Lz0/q;->T:J

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_2
    move-object/from16 v16, v6

    .line 91
    .line 92
    iget-wide v5, v0, Lz0/q;->T:J

    .line 93
    .line 94
    invoke-static {v5, v6, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 95
    .line 96
    .line 97
    move-result-wide v5

    .line 98
    int-to-long v12, v2

    .line 99
    xor-long/2addr v5, v12

    .line 100
    invoke-static {v5, v6, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    int-to-long v12, v7

    .line 105
    :goto_1
    xor-long/2addr v5, v12

    .line 106
    iput-wide v5, v0, Lz0/q;->T:J

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    move-object/from16 v16, v6

    .line 110
    .line 111
    instance-of v5, v3, Ljava/lang/Enum;

    .line 112
    .line 113
    if-eqz v5, :cond_4

    .line 114
    .line 115
    move-object v5, v3

    .line 116
    check-cast v5, Ljava/lang/Enum;

    .line 117
    .line 118
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    :goto_2
    iget-wide v12, v0, Lz0/q;->T:J

    .line 123
    .line 124
    invoke-static {v12, v13, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 125
    .line 126
    .line 127
    move-result-wide v12

    .line 128
    int-to-long v5, v5

    .line 129
    xor-long/2addr v5, v12

    .line 130
    invoke-static {v5, v6, v11}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    int-to-long v12, v10

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    goto :goto_2

    .line 141
    :goto_3
    iget v5, v1, Lz0/k1;->g:I

    .line 142
    .line 143
    mul-int/lit8 v5, v5, 0x5

    .line 144
    .line 145
    const/4 v6, 0x1

    .line 146
    add-int/2addr v5, v6

    .line 147
    aget v5, v16, v5

    .line 148
    .line 149
    const/high16 v12, 0x40000000    # 2.0f

    .line 150
    .line 151
    and-int/2addr v5, v12

    .line 152
    if-eqz v5, :cond_5

    .line 153
    .line 154
    :goto_4
    const/4 v15, 0x0

    .line 155
    goto :goto_5

    .line 156
    :cond_5
    move v6, v10

    .line 157
    goto :goto_4

    .line 158
    :goto_5
    invoke-virtual {v0, v15, v6}, Lz0/q;->B0(Ljava/lang/Object;Z)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lz0/q;->o0()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Lz0/k1;->e()V

    .line 165
    .line 166
    .line 167
    if-nez v3, :cond_7

    .line 168
    .line 169
    if-eqz v4, :cond_6

    .line 170
    .line 171
    if-ne v2, v9, :cond_6

    .line 172
    .line 173
    invoke-virtual {v4, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-nez v1, :cond_6

    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    iget-wide v2, v0, Lz0/q;->T:J

    .line 184
    .line 185
    int-to-long v4, v7

    .line 186
    xor-long/2addr v2, v4

    .line 187
    invoke-static {v2, v3, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 188
    .line 189
    .line 190
    move-result-wide v2

    .line 191
    int-to-long v4, v1

    .line 192
    xor-long v1, v2, v4

    .line 193
    .line 194
    invoke-static {v1, v2, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 195
    .line 196
    .line 197
    move-result-wide v1

    .line 198
    iput-wide v1, v0, Lz0/q;->T:J

    .line 199
    .line 200
    return-void

    .line 201
    :cond_6
    iget-wide v3, v0, Lz0/q;->T:J

    .line 202
    .line 203
    int-to-long v5, v7

    .line 204
    xor-long/2addr v3, v5

    .line 205
    invoke-static {v3, v4, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 206
    .line 207
    .line 208
    move-result-wide v3

    .line 209
    int-to-long v1, v2

    .line 210
    xor-long/2addr v1, v3

    .line 211
    invoke-static {v1, v2, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 212
    .line 213
    .line 214
    move-result-wide v1

    .line 215
    iput-wide v1, v0, Lz0/q;->T:J

    .line 216
    .line 217
    return-void

    .line 218
    :cond_7
    instance-of v1, v3, Ljava/lang/Enum;

    .line 219
    .line 220
    if-eqz v1, :cond_8

    .line 221
    .line 222
    check-cast v3, Ljava/lang/Enum;

    .line 223
    .line 224
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    iget-wide v2, v0, Lz0/q;->T:J

    .line 229
    .line 230
    int-to-long v4, v10

    .line 231
    xor-long/2addr v2, v4

    .line 232
    invoke-static {v2, v3, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 233
    .line 234
    .line 235
    move-result-wide v2

    .line 236
    int-to-long v4, v1

    .line 237
    xor-long v1, v2, v4

    .line 238
    .line 239
    invoke-static {v1, v2, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 240
    .line 241
    .line 242
    move-result-wide v1

    .line 243
    iput-wide v1, v0, Lz0/q;->T:J

    .line 244
    .line 245
    return-void

    .line 246
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    iget-wide v2, v0, Lz0/q;->T:J

    .line 251
    .line 252
    int-to-long v4, v10

    .line 253
    xor-long/2addr v2, v4

    .line 254
    invoke-static {v2, v3, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 255
    .line 256
    .line 257
    move-result-wide v2

    .line 258
    int-to-long v4, v1

    .line 259
    xor-long v1, v2, v4

    .line 260
    .line 261
    invoke-static {v1, v2, v11}, Ljava/lang/Long;->rotateRight(JI)J

    .line 262
    .line 263
    .line 264
    move-result-wide v1

    .line 265
    iput-wide v1, v0, Lz0/q;->T:J

    .line 266
    .line 267
    return-void
.end method

.method public final x()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lz0/q;->y:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 7
    .line 8
    iget v0, v0, Lz0/k1;->i:I

    .line 9
    .line 10
    iget v2, p0, Lz0/q;->z:I

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lz0/q;->z:I

    .line 16
    .line 17
    iput-boolean v1, p0, Lz0/q;->y:Z

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, v1}, Lz0/q;->Y(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final x0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/q;->G:Lz0/k1;

    .line 2
    .line 3
    iget v1, v0, Lz0/k1;->i:I

    .line 4
    .line 5
    if-ltz v1, :cond_0

    .line 6
    .line 7
    mul-int/lit8 v1, v1, 0x5

    .line 8
    .line 9
    add-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    iget-object v2, v0, Lz0/k1;->b:[I

    .line 12
    .line 13
    aget v1, v2, v1

    .line 14
    .line 15
    const v2, 0x3ffffff

    .line 16
    .line 17
    .line 18
    and-int/2addr v1, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    iput v1, p0, Lz0/q;->l:I

    .line 22
    .line 23
    invoke-virtual {v0}, Lz0/k1;->t()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final y(Lz0/C;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lz0/C<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lz0/q;->T()Lz0/J0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lz0/H;->a(Lz0/J0;Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final y0(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    iget-boolean v5, v0, Lz0/q;->r:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    const-string v5, "A call to createNode(), emitNode() or useNode() expected"

    .line 16
    .line 17
    invoke-static {v5}, Lz0/v;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget v5, v0, Lz0/q;->m:I

    .line 21
    .line 22
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 23
    .line 24
    const/4 v7, 0x3

    .line 25
    const/4 v8, 0x0

    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    const/16 v9, 0xcf

    .line 31
    .line 32
    if-ne v1, v9, :cond_1

    .line 33
    .line 34
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    if-nez v9, :cond_1

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    iget-wide v10, v0, Lz0/q;->T:J

    .line 45
    .line 46
    invoke-static {v10, v11, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 47
    .line 48
    .line 49
    move-result-wide v10

    .line 50
    int-to-long v12, v9

    .line 51
    xor-long v9, v10, v12

    .line 52
    .line 53
    invoke-static {v9, v10, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 54
    .line 55
    .line 56
    move-result-wide v9

    .line 57
    int-to-long v11, v5

    .line 58
    xor-long/2addr v9, v11

    .line 59
    iput-wide v9, v0, Lz0/q;->T:J

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    iget-wide v9, v0, Lz0/q;->T:J

    .line 63
    .line 64
    invoke-static {v9, v10, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 65
    .line 66
    .line 67
    move-result-wide v9

    .line 68
    int-to-long v11, v1

    .line 69
    xor-long/2addr v9, v11

    .line 70
    invoke-static {v9, v10, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 71
    .line 72
    .line 73
    move-result-wide v9

    .line 74
    int-to-long v11, v5

    .line 75
    :goto_0
    xor-long/2addr v9, v11

    .line 76
    iput-wide v9, v0, Lz0/q;->T:J

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    instance-of v5, v3, Ljava/lang/Enum;

    .line 80
    .line 81
    if-eqz v5, :cond_3

    .line 82
    .line 83
    move-object v5, v3

    .line 84
    check-cast v5, Ljava/lang/Enum;

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    :goto_1
    iget-wide v9, v0, Lz0/q;->T:J

    .line 91
    .line 92
    invoke-static {v9, v10, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 93
    .line 94
    .line 95
    move-result-wide v9

    .line 96
    int-to-long v11, v5

    .line 97
    xor-long/2addr v9, v11

    .line 98
    invoke-static {v9, v10, v7}, Ljava/lang/Long;->rotateLeft(JI)J

    .line 99
    .line 100
    .line 101
    move-result-wide v9

    .line 102
    int-to-long v11, v8

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    goto :goto_1

    .line 109
    :goto_2
    const/4 v5, 0x1

    .line 110
    if-nez v3, :cond_4

    .line 111
    .line 112
    iget v7, v0, Lz0/q;->m:I

    .line 113
    .line 114
    add-int/2addr v7, v5

    .line 115
    iput v7, v0, Lz0/q;->m:I

    .line 116
    .line 117
    :cond_4
    if-eqz v2, :cond_5

    .line 118
    .line 119
    move v7, v5

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    move v7, v8

    .line 122
    :goto_3
    iget-boolean v9, v0, Lz0/q;->S:Z

    .line 123
    .line 124
    const/4 v10, 0x0

    .line 125
    const/4 v11, -0x1

    .line 126
    if-eqz v9, :cond_b

    .line 127
    .line 128
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 129
    .line 130
    iget v9, v2, Lz0/k1;->k:I

    .line 131
    .line 132
    add-int/2addr v9, v5

    .line 133
    iput v9, v2, Lz0/k1;->k:I

    .line 134
    .line 135
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 136
    .line 137
    iget v9, v2, Lz0/o1;->t:I

    .line 138
    .line 139
    if-eqz v7, :cond_6

    .line 140
    .line 141
    invoke-virtual {v2, v1, v6, v6, v5}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_6
    if-eqz v4, :cond_8

    .line 146
    .line 147
    if-nez v3, :cond_7

    .line 148
    .line 149
    move-object v3, v6

    .line 150
    :cond_7
    invoke-virtual {v2, v1, v3, v4, v8}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_8
    if-nez v3, :cond_9

    .line 155
    .line 156
    move-object v3, v6

    .line 157
    :cond_9
    invoke-virtual {v2, v1, v3, v6, v8}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 158
    .line 159
    .line 160
    :goto_4
    iget-object v2, v0, Lz0/q;->j:Lz0/I0;

    .line 161
    .line 162
    if-eqz v2, :cond_a

    .line 163
    .line 164
    new-instance v3, Lz0/e0;

    .line 165
    .line 166
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    rsub-int/lit8 v5, v9, -0x2

    .line 171
    .line 172
    invoke-direct {v3, v1, v5, v11, v4}, Lz0/e0;-><init>(IIILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget v1, v0, Lz0/q;->k:I

    .line 176
    .line 177
    iget v4, v2, Lz0/I0;->b:I

    .line 178
    .line 179
    sub-int/2addr v1, v4

    .line 180
    new-instance v4, Lz0/Y;

    .line 181
    .line 182
    invoke-direct {v4, v11, v1, v8}, Lz0/Y;-><init>(III)V

    .line 183
    .line 184
    .line 185
    iget-object v1, v2, Lz0/I0;->e:LF/B;

    .line 186
    .line 187
    invoke-virtual {v1, v5, v4}, LF/B;->i(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object v1, v2, Lz0/I0;->d:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    :cond_a
    invoke-virtual {v0, v7, v10}, Lz0/q;->d0(ZLz0/I0;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_b
    if-eq v2, v5, :cond_c

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_c
    iget-boolean v2, v0, Lz0/q;->y:Z

    .line 203
    .line 204
    if-eqz v2, :cond_d

    .line 205
    .line 206
    move v2, v5

    .line 207
    goto :goto_6

    .line 208
    :cond_d
    :goto_5
    move v2, v8

    .line 209
    :goto_6
    iget-object v9, v0, Lz0/q;->j:Lz0/I0;

    .line 210
    .line 211
    if-nez v9, :cond_f

    .line 212
    .line 213
    iget-object v9, v0, Lz0/q;->G:Lz0/k1;

    .line 214
    .line 215
    invoke-virtual {v9}, Lz0/k1;->g()I

    .line 216
    .line 217
    .line 218
    move-result v9

    .line 219
    if-nez v2, :cond_10

    .line 220
    .line 221
    if-ne v9, v1, :cond_10

    .line 222
    .line 223
    iget-object v9, v0, Lz0/q;->G:Lz0/k1;

    .line 224
    .line 225
    iget v12, v9, Lz0/k1;->g:I

    .line 226
    .line 227
    iget v13, v9, Lz0/k1;->h:I

    .line 228
    .line 229
    if-ge v12, v13, :cond_e

    .line 230
    .line 231
    iget-object v13, v9, Lz0/k1;->b:[I

    .line 232
    .line 233
    invoke-virtual {v9, v12, v13}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    goto :goto_7

    .line 238
    :cond_e
    move-object v9, v10

    .line 239
    :goto_7
    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    if-eqz v9, :cond_10

    .line 244
    .line 245
    invoke-virtual {v0, v4, v7}, Lz0/q;->B0(Ljava/lang/Object;Z)V

    .line 246
    .line 247
    .line 248
    :cond_f
    move/from16 v17, v11

    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_10
    new-instance v9, Lz0/I0;

    .line 252
    .line 253
    iget-object v12, v0, Lz0/q;->G:Lz0/k1;

    .line 254
    .line 255
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    new-instance v13, Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 261
    .line 262
    .line 263
    iget v14, v12, Lz0/k1;->k:I

    .line 264
    .line 265
    if-lez v14, :cond_12

    .line 266
    .line 267
    :cond_11
    move/from16 v17, v11

    .line 268
    .line 269
    goto :goto_a

    .line 270
    :cond_12
    iget v14, v12, Lz0/k1;->g:I

    .line 271
    .line 272
    :goto_8
    iget v15, v12, Lz0/k1;->h:I

    .line 273
    .line 274
    if-ge v14, v15, :cond_11

    .line 275
    .line 276
    new-instance v15, Lz0/e0;

    .line 277
    .line 278
    mul-int/lit8 v16, v14, 0x5

    .line 279
    .line 280
    move/from16 v17, v11

    .line 281
    .line 282
    iget-object v11, v12, Lz0/k1;->b:[I

    .line 283
    .line 284
    aget v10, v11, v16

    .line 285
    .line 286
    invoke-virtual {v12, v14, v11}, Lz0/k1;->p(I[I)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    add-int/lit8 v19, v16, 0x1

    .line 291
    .line 292
    aget v19, v11, v19

    .line 293
    .line 294
    const/high16 v20, 0x40000000    # 2.0f

    .line 295
    .line 296
    and-int v20, v19, v20

    .line 297
    .line 298
    if-eqz v20, :cond_13

    .line 299
    .line 300
    const/4 v8, 0x1

    .line 301
    goto :goto_9

    .line 302
    :cond_13
    const v20, 0x3ffffff

    .line 303
    .line 304
    .line 305
    and-int v19, v19, v20

    .line 306
    .line 307
    move/from16 v8, v19

    .line 308
    .line 309
    :goto_9
    invoke-direct {v15, v10, v14, v8, v5}, Lz0/e0;-><init>(IIILjava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    add-int/lit8 v16, v16, 0x3

    .line 316
    .line 317
    aget v5, v11, v16

    .line 318
    .line 319
    add-int/2addr v14, v5

    .line 320
    move/from16 v11, v17

    .line 321
    .line 322
    const/4 v5, 0x1

    .line 323
    const/4 v8, 0x0

    .line 324
    const/4 v10, 0x0

    .line 325
    goto :goto_8

    .line 326
    :goto_a
    iget v5, v0, Lz0/q;->k:I

    .line 327
    .line 328
    invoke-direct {v9, v5, v13}, Lz0/I0;-><init>(ILjava/util/ArrayList;)V

    .line 329
    .line 330
    .line 331
    iput-object v9, v0, Lz0/q;->j:Lz0/I0;

    .line 332
    .line 333
    :goto_b
    iget-object v5, v0, Lz0/q;->j:Lz0/I0;

    .line 334
    .line 335
    if-eqz v5, :cond_29

    .line 336
    .line 337
    if-eqz v3, :cond_14

    .line 338
    .line 339
    new-instance v8, Lz0/d0;

    .line 340
    .line 341
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 342
    .line 343
    .line 344
    move-result-object v9

    .line 345
    invoke-direct {v8, v9, v3}, Lz0/d0;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    goto :goto_c

    .line 349
    :cond_14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    :goto_c
    iget-object v9, v5, Lz0/I0;->f:Lai/t;

    .line 354
    .line 355
    invoke-virtual {v9}, Lai/t;->getValue()Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v9

    .line 359
    check-cast v9, LB0/b;

    .line 360
    .line 361
    iget-object v9, v9, LB0/b;->a:LF/K;

    .line 362
    .line 363
    invoke-virtual {v9, v8}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    if-nez v10, :cond_15

    .line 368
    .line 369
    const/4 v12, 0x0

    .line 370
    goto :goto_d

    .line 371
    :cond_15
    instance-of v11, v10, LF/H;

    .line 372
    .line 373
    if-eqz v11, :cond_17

    .line 374
    .line 375
    check-cast v10, LF/H;

    .line 376
    .line 377
    const/4 v11, 0x0

    .line 378
    invoke-virtual {v10, v11}, LF/H;->l(I)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v12

    .line 382
    invoke-virtual {v10}, LF/P;->d()Z

    .line 383
    .line 384
    .line 385
    move-result v11

    .line 386
    if-eqz v11, :cond_16

    .line 387
    .line 388
    invoke-virtual {v9, v8}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    :cond_16
    iget v11, v10, LF/P;->b:I

    .line 392
    .line 393
    const/4 v13, 0x1

    .line 394
    if-ne v11, v13, :cond_18

    .line 395
    .line 396
    invoke-virtual {v10}, LF/P;->a()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    invoke-virtual {v9, v8, v10}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    goto :goto_d

    .line 404
    :cond_17
    invoke-virtual {v9, v8}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-object v12, v10

    .line 408
    :cond_18
    :goto_d
    check-cast v12, Lz0/e0;

    .line 409
    .line 410
    iget-object v8, v5, Lz0/I0;->d:Ljava/util/ArrayList;

    .line 411
    .line 412
    iget-object v9, v5, Lz0/I0;->e:LF/B;

    .line 413
    .line 414
    iget v10, v5, Lz0/I0;->b:I

    .line 415
    .line 416
    if-nez v2, :cond_2a

    .line 417
    .line 418
    if-eqz v12, :cond_2a

    .line 419
    .line 420
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    iget v1, v12, Lz0/e0;->c:I

    .line 424
    .line 425
    invoke-virtual {v9, v1}, LF/k;->b(I)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    check-cast v2, Lz0/Y;

    .line 430
    .line 431
    if-eqz v2, :cond_19

    .line 432
    .line 433
    iget v2, v2, Lz0/Y;->b:I

    .line 434
    .line 435
    goto :goto_e

    .line 436
    :cond_19
    move/from16 v2, v17

    .line 437
    .line 438
    :goto_e
    add-int/2addr v2, v10

    .line 439
    iput v2, v0, Lz0/q;->k:I

    .line 440
    .line 441
    invoke-virtual {v9, v1}, LF/k;->b(I)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v2

    .line 445
    check-cast v2, Lz0/Y;

    .line 446
    .line 447
    if-eqz v2, :cond_1a

    .line 448
    .line 449
    iget v11, v2, Lz0/Y;->a:I

    .line 450
    .line 451
    goto :goto_f

    .line 452
    :cond_1a
    move/from16 v11, v17

    .line 453
    .line 454
    :goto_f
    iget v2, v5, Lz0/I0;->c:I

    .line 455
    .line 456
    sub-int v3, v11, v2

    .line 457
    .line 458
    const/16 v10, 0x8

    .line 459
    .line 460
    if-le v11, v2, :cond_21

    .line 461
    .line 462
    const-wide/16 p1, 0x80

    .line 463
    .line 464
    iget-object v5, v9, LF/k;->c:[Ljava/lang/Object;

    .line 465
    .line 466
    iget-object v6, v9, LF/k;->a:[J

    .line 467
    .line 468
    array-length v9, v6

    .line 469
    add-int/lit8 v9, v9, -0x2

    .line 470
    .line 471
    if-ltz v9, :cond_20

    .line 472
    .line 473
    const/16 p3, 0x7

    .line 474
    .line 475
    const/4 v8, 0x0

    .line 476
    const-wide/16 v16, 0xff

    .line 477
    .line 478
    :goto_10
    aget-wide v12, v6, v8

    .line 479
    .line 480
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    not-long v14, v12

    .line 486
    shl-long v14, v14, p3

    .line 487
    .line 488
    and-long/2addr v14, v12

    .line 489
    and-long v14, v14, v21

    .line 490
    .line 491
    cmp-long v14, v14, v21

    .line 492
    .line 493
    if-eqz v14, :cond_1f

    .line 494
    .line 495
    sub-int v14, v8, v9

    .line 496
    .line 497
    not-int v14, v14

    .line 498
    ushr-int/lit8 v14, v14, 0x1f

    .line 499
    .line 500
    rsub-int/lit8 v14, v14, 0x8

    .line 501
    .line 502
    const/4 v15, 0x0

    .line 503
    :goto_11
    if-ge v15, v14, :cond_1e

    .line 504
    .line 505
    and-long v23, v12, v16

    .line 506
    .line 507
    cmp-long v19, v23, p1

    .line 508
    .line 509
    if-gez v19, :cond_1c

    .line 510
    .line 511
    shl-int/lit8 v19, v8, 0x3

    .line 512
    .line 513
    add-int v19, v19, v15

    .line 514
    .line 515
    aget-object v19, v5, v19

    .line 516
    .line 517
    move/from16 v23, v10

    .line 518
    .line 519
    move-object/from16 v10, v19

    .line 520
    .line 521
    check-cast v10, Lz0/Y;

    .line 522
    .line 523
    move/from16 v19, v3

    .line 524
    .line 525
    iget v3, v10, Lz0/Y;->a:I

    .line 526
    .line 527
    if-ne v3, v11, :cond_1b

    .line 528
    .line 529
    iput v2, v10, Lz0/Y;->a:I

    .line 530
    .line 531
    goto :goto_12

    .line 532
    :cond_1b
    if-gt v2, v3, :cond_1d

    .line 533
    .line 534
    if-ge v3, v11, :cond_1d

    .line 535
    .line 536
    add-int/lit8 v3, v3, 0x1

    .line 537
    .line 538
    iput v3, v10, Lz0/Y;->a:I

    .line 539
    .line 540
    goto :goto_12

    .line 541
    :cond_1c
    move/from16 v19, v3

    .line 542
    .line 543
    move/from16 v23, v10

    .line 544
    .line 545
    :cond_1d
    :goto_12
    shr-long v12, v12, v23

    .line 546
    .line 547
    add-int/lit8 v15, v15, 0x1

    .line 548
    .line 549
    move/from16 v3, v19

    .line 550
    .line 551
    move/from16 v10, v23

    .line 552
    .line 553
    goto :goto_11

    .line 554
    :cond_1e
    move/from16 v19, v3

    .line 555
    .line 556
    move v3, v10

    .line 557
    if-ne v14, v3, :cond_27

    .line 558
    .line 559
    goto :goto_13

    .line 560
    :cond_1f
    move/from16 v19, v3

    .line 561
    .line 562
    :goto_13
    if-eq v8, v9, :cond_27

    .line 563
    .line 564
    add-int/lit8 v8, v8, 0x1

    .line 565
    .line 566
    move/from16 v3, v19

    .line 567
    .line 568
    const/16 v10, 0x8

    .line 569
    .line 570
    goto :goto_10

    .line 571
    :cond_20
    move/from16 v19, v3

    .line 572
    .line 573
    goto/16 :goto_1a

    .line 574
    .line 575
    :cond_21
    move/from16 v19, v3

    .line 576
    .line 577
    const-wide/16 p1, 0x80

    .line 578
    .line 579
    const/16 p3, 0x7

    .line 580
    .line 581
    const-wide/16 v16, 0xff

    .line 582
    .line 583
    const-wide v21, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    if-le v2, v11, :cond_27

    .line 589
    .line 590
    iget-object v3, v9, LF/k;->c:[Ljava/lang/Object;

    .line 591
    .line 592
    iget-object v5, v9, LF/k;->a:[J

    .line 593
    .line 594
    array-length v6, v5

    .line 595
    add-int/lit8 v6, v6, -0x2

    .line 596
    .line 597
    if-ltz v6, :cond_27

    .line 598
    .line 599
    const/4 v8, 0x0

    .line 600
    :goto_14
    aget-wide v9, v5, v8

    .line 601
    .line 602
    not-long v12, v9

    .line 603
    shl-long v12, v12, p3

    .line 604
    .line 605
    and-long/2addr v12, v9

    .line 606
    and-long v12, v12, v21

    .line 607
    .line 608
    cmp-long v12, v12, v21

    .line 609
    .line 610
    if-eqz v12, :cond_26

    .line 611
    .line 612
    sub-int v12, v8, v6

    .line 613
    .line 614
    not-int v12, v12

    .line 615
    ushr-int/lit8 v12, v12, 0x1f

    .line 616
    .line 617
    const/16 v23, 0x8

    .line 618
    .line 619
    rsub-int/lit8 v12, v12, 0x8

    .line 620
    .line 621
    const/4 v13, 0x0

    .line 622
    :goto_15
    if-ge v13, v12, :cond_25

    .line 623
    .line 624
    and-long v14, v9, v16

    .line 625
    .line 626
    cmp-long v14, v14, p1

    .line 627
    .line 628
    if-gez v14, :cond_24

    .line 629
    .line 630
    shl-int/lit8 v14, v8, 0x3

    .line 631
    .line 632
    add-int/2addr v14, v13

    .line 633
    aget-object v14, v3, v14

    .line 634
    .line 635
    check-cast v14, Lz0/Y;

    .line 636
    .line 637
    iget v15, v14, Lz0/Y;->a:I

    .line 638
    .line 639
    if-ne v15, v11, :cond_22

    .line 640
    .line 641
    iput v2, v14, Lz0/Y;->a:I

    .line 642
    .line 643
    goto :goto_17

    .line 644
    :cond_22
    move-object/from16 v24, v3

    .line 645
    .line 646
    add-int/lit8 v3, v11, 0x1

    .line 647
    .line 648
    if-gt v3, v15, :cond_23

    .line 649
    .line 650
    if-ge v15, v2, :cond_23

    .line 651
    .line 652
    add-int/lit8 v15, v15, -0x1

    .line 653
    .line 654
    iput v15, v14, Lz0/Y;->a:I

    .line 655
    .line 656
    :cond_23
    :goto_16
    const/16 v3, 0x8

    .line 657
    .line 658
    goto :goto_18

    .line 659
    :cond_24
    :goto_17
    move-object/from16 v24, v3

    .line 660
    .line 661
    goto :goto_16

    .line 662
    :goto_18
    shr-long/2addr v9, v3

    .line 663
    add-int/lit8 v13, v13, 0x1

    .line 664
    .line 665
    move-object/from16 v3, v24

    .line 666
    .line 667
    goto :goto_15

    .line 668
    :cond_25
    move-object/from16 v24, v3

    .line 669
    .line 670
    const/16 v3, 0x8

    .line 671
    .line 672
    if-ne v12, v3, :cond_27

    .line 673
    .line 674
    goto :goto_19

    .line 675
    :cond_26
    move-object/from16 v24, v3

    .line 676
    .line 677
    const/16 v3, 0x8

    .line 678
    .line 679
    :goto_19
    if-eq v8, v6, :cond_27

    .line 680
    .line 681
    add-int/lit8 v8, v8, 0x1

    .line 682
    .line 683
    move-object/from16 v3, v24

    .line 684
    .line 685
    goto :goto_14

    .line 686
    :cond_27
    :goto_1a
    iget-object v2, v0, Lz0/q;->M:LA0/b;

    .line 687
    .line 688
    iget v3, v2, LA0/b;->f:I

    .line 689
    .line 690
    iget-object v5, v2, LA0/b;->a:Lz0/q;

    .line 691
    .line 692
    iget-object v5, v5, Lz0/q;->G:Lz0/k1;

    .line 693
    .line 694
    iget v5, v5, Lz0/k1;->g:I

    .line 695
    .line 696
    sub-int v5, v1, v5

    .line 697
    .line 698
    add-int/2addr v5, v3

    .line 699
    iput v5, v2, LA0/b;->f:I

    .line 700
    .line 701
    iget-object v3, v0, Lz0/q;->G:Lz0/k1;

    .line 702
    .line 703
    invoke-virtual {v3, v1}, Lz0/k1;->r(I)V

    .line 704
    .line 705
    .line 706
    if-lez v19, :cond_28

    .line 707
    .line 708
    const/4 v11, 0x0

    .line 709
    invoke-virtual {v2, v11}, LA0/b;->e(Z)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v2}, LA0/b;->f()V

    .line 713
    .line 714
    .line 715
    iget-object v1, v2, LA0/b;->b:LA0/a;

    .line 716
    .line 717
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 718
    .line 719
    .line 720
    sget-object v2, LA0/d$r;->c:LA0/d$r;

    .line 721
    .line 722
    iget-object v1, v1, LA0/a;->b:LA0/h;

    .line 723
    .line 724
    invoke-virtual {v1, v2}, LA0/h;->l1(LA0/d;)V

    .line 725
    .line 726
    .line 727
    iget-object v2, v1, LA0/h;->d:[I

    .line 728
    .line 729
    iget v3, v1, LA0/h;->e:I

    .line 730
    .line 731
    iget-object v5, v1, LA0/h;->b:[LA0/d;

    .line 732
    .line 733
    iget v1, v1, LA0/h;->c:I

    .line 734
    .line 735
    const/16 v18, 0x1

    .line 736
    .line 737
    add-int/lit8 v1, v1, -0x1

    .line 738
    .line 739
    aget-object v1, v5, v1

    .line 740
    .line 741
    iget v1, v1, LA0/d;->a:I

    .line 742
    .line 743
    sub-int/2addr v3, v1

    .line 744
    aput v19, v2, v3

    .line 745
    .line 746
    :cond_28
    invoke-virtual {v0, v4, v7}, Lz0/q;->B0(Ljava/lang/Object;Z)V

    .line 747
    .line 748
    .line 749
    :cond_29
    const/4 v2, 0x0

    .line 750
    goto/16 :goto_1d

    .line 751
    .line 752
    :cond_2a
    iget-object v2, v0, Lz0/q;->G:Lz0/k1;

    .line 753
    .line 754
    iget v5, v2, Lz0/k1;->k:I

    .line 755
    .line 756
    const/4 v13, 0x1

    .line 757
    add-int/2addr v5, v13

    .line 758
    iput v5, v2, Lz0/k1;->k:I

    .line 759
    .line 760
    iput-boolean v13, v0, Lz0/q;->S:Z

    .line 761
    .line 762
    const/4 v2, 0x0

    .line 763
    iput-object v2, v0, Lz0/q;->K:Lz0/J0;

    .line 764
    .line 765
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 766
    .line 767
    iget-boolean v2, v2, Lz0/o1;->w:Z

    .line 768
    .line 769
    if-eqz v2, :cond_2b

    .line 770
    .line 771
    iget-object v2, v0, Lz0/q;->H:Lz0/l1;

    .line 772
    .line 773
    invoke-virtual {v2}, Lz0/l1;->g()Lz0/o1;

    .line 774
    .line 775
    .line 776
    move-result-object v2

    .line 777
    iput-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 778
    .line 779
    invoke-virtual {v2}, Lz0/o1;->O()V

    .line 780
    .line 781
    .line 782
    const/4 v11, 0x0

    .line 783
    iput-boolean v11, v0, Lz0/q;->J:Z

    .line 784
    .line 785
    const/4 v2, 0x0

    .line 786
    iput-object v2, v0, Lz0/q;->K:Lz0/J0;

    .line 787
    .line 788
    :cond_2b
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 789
    .line 790
    invoke-virtual {v2}, Lz0/o1;->d()V

    .line 791
    .line 792
    .line 793
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 794
    .line 795
    iget v5, v2, Lz0/o1;->t:I

    .line 796
    .line 797
    if-eqz v7, :cond_2c

    .line 798
    .line 799
    const/4 v13, 0x1

    .line 800
    invoke-virtual {v2, v1, v6, v6, v13}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 801
    .line 802
    .line 803
    goto :goto_1b

    .line 804
    :cond_2c
    if-eqz v4, :cond_2e

    .line 805
    .line 806
    if-nez v3, :cond_2d

    .line 807
    .line 808
    move-object v3, v6

    .line 809
    :cond_2d
    const/4 v11, 0x0

    .line 810
    invoke-virtual {v2, v1, v3, v4, v11}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 811
    .line 812
    .line 813
    goto :goto_1b

    .line 814
    :cond_2e
    const/4 v11, 0x0

    .line 815
    if-nez v3, :cond_2f

    .line 816
    .line 817
    move-object v3, v6

    .line 818
    :cond_2f
    invoke-virtual {v2, v1, v3, v6, v11}, Lz0/o1;->S(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 819
    .line 820
    .line 821
    :goto_1b
    iget-object v2, v0, Lz0/q;->I:Lz0/o1;

    .line 822
    .line 823
    invoke-virtual {v2, v5}, Lz0/o1;->b(I)Lz0/a;

    .line 824
    .line 825
    .line 826
    move-result-object v2

    .line 827
    iput-object v2, v0, Lz0/q;->N:Lz0/a;

    .line 828
    .line 829
    new-instance v2, Lz0/e0;

    .line 830
    .line 831
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 832
    .line 833
    .line 834
    move-result-object v3

    .line 835
    rsub-int/lit8 v4, v5, -0x2

    .line 836
    .line 837
    move/from16 v5, v17

    .line 838
    .line 839
    invoke-direct {v2, v1, v4, v5, v3}, Lz0/e0;-><init>(IIILjava/lang/Object;)V

    .line 840
    .line 841
    .line 842
    iget v1, v0, Lz0/q;->k:I

    .line 843
    .line 844
    sub-int/2addr v1, v10

    .line 845
    new-instance v3, Lz0/Y;

    .line 846
    .line 847
    const/4 v11, 0x0

    .line 848
    invoke-direct {v3, v5, v1, v11}, Lz0/Y;-><init>(III)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v9, v4, v3}, LF/B;->i(ILjava/lang/Object;)V

    .line 852
    .line 853
    .line 854
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 855
    .line 856
    .line 857
    new-instance v10, Lz0/I0;

    .line 858
    .line 859
    new-instance v1, Ljava/util/ArrayList;

    .line 860
    .line 861
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 862
    .line 863
    .line 864
    if-eqz v7, :cond_30

    .line 865
    .line 866
    move v8, v11

    .line 867
    goto :goto_1c

    .line 868
    :cond_30
    iget v8, v0, Lz0/q;->k:I

    .line 869
    .line 870
    :goto_1c
    invoke-direct {v10, v8, v1}, Lz0/I0;-><init>(ILjava/util/ArrayList;)V

    .line 871
    .line 872
    .line 873
    goto :goto_1e

    .line 874
    :goto_1d
    move-object v10, v2

    .line 875
    :goto_1e
    invoke-virtual {v0, v7, v10}, Lz0/q;->d0(ZLz0/I0;)V

    .line 876
    .line 877
    .line 878
    return-void
.end method

.method public final z(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v1, v0, v0}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final z0()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/16 v2, -0x7f

    .line 4
    .line 5
    invoke-virtual {p0, v2, v1, v0, v0}, Lz0/q;->y0(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
