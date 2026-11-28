.class public abstract Landroidx/fragment/app/A;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/util/ArrayList;

.field public B:Z

.field public C:Lׅ/o70;

.field public final H:Ljava/util/ArrayList;

.field public final K:Ljava/util/Map;

.field public final O:Lׅ/t70;

.field public final P:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public X:Lׅ/vz0;

.field public final a:Lׅ/x70;

.field public final b:Lׅ/ec0;

.field public c:Landroidx/fragment/app/B;

.field public d:Lׅ/y2;

.field public e:Lׅ/y2;

.field public f:Lׅ/y2;

.field public g:Ljava/util/ArrayDeque;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Ljava/util/ArrayList;

.field public n:Ljava/util/ArrayList;

.field public o:I

.field public final p:Lׅ/t70;

.field public q:Ljava/util/ArrayList;

.field public r:Lׅ/f80;

.field public final s:Lׅ/q0;

.field public x:Lׅ/cc;

.field public y:Z

.field public final А:Lׅ/s11;

.field public final В:Ljava/util/ArrayList;

.field public final К:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final Н:Ljava/util/Map;

.field public final О:Lׅ/t70;

.field public final Р:Lׅ/i7;

.field public С:Lׅ/qq0;

.field public final Х:Lׅ/s70;

.field public final о:Lׅ/w70;

.field public final р:Lׅ/t70;

.field public с:Landroidx/fragment/app/B;

.field public final у:Lׅ/v70;

.field public х:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Lׅ/s11;

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    invoke-direct {v0, v1}, Lׅ/s11;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 25
    .line 26
    new-instance v0, Lׅ/s70;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lׅ/s70;-><init>(Landroidx/fragment/app/A;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Landroidx/fragment/app/A;->Х:Lׅ/s70;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p0, Landroidx/fragment/app/A;->y:Z

    .line 38
    .line 39
    new-instance v0, Lׅ/v70;

    .line 40
    .line 41
    invoke-direct {v0, p0}, Lׅ/v70;-><init>(Landroidx/fragment/app/A;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 45
    .line 46
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Landroidx/fragment/app/A;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 52
    .line 53
    new-instance v0, Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Landroidx/fragment/app/A;->K:Ljava/util/Map;

    .line 63
    .line 64
    new-instance v0, Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Landroidx/fragment/app/A;->Н:Ljava/util/Map;

    .line 74
    .line 75
    new-instance v0, Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    new-instance v0, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 89
    .line 90
    new-instance v0, Lׅ/i7;

    .line 91
    .line 92
    invoke-direct {v0, p0}, Lׅ/i7;-><init>(Landroidx/fragment/app/A;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Landroidx/fragment/app/A;->Р:Lׅ/i7;

    .line 96
    .line 97
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v0, p0, Landroidx/fragment/app/A;->P:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 103
    .line 104
    new-instance v0, Lׅ/t70;

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {v0, p0, v1}, Lׅ/t70;-><init>(Landroidx/fragment/app/A;I)V

    .line 108
    .line 109
    .line 110
    iput-object v0, p0, Landroidx/fragment/app/A;->р:Lׅ/t70;

    .line 111
    .line 112
    new-instance v0, Lׅ/t70;

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    invoke-direct {v0, p0, v1}, Lׅ/t70;-><init>(Landroidx/fragment/app/A;I)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Landroidx/fragment/app/A;->p:Lׅ/t70;

    .line 119
    .line 120
    new-instance v0, Lׅ/t70;

    .line 121
    .line 122
    const/4 v1, 0x2

    .line 123
    invoke-direct {v0, p0, v1}, Lׅ/t70;-><init>(Landroidx/fragment/app/A;I)V

    .line 124
    .line 125
    .line 126
    iput-object v0, p0, Landroidx/fragment/app/A;->О:Lׅ/t70;

    .line 127
    .line 128
    new-instance v0, Lׅ/t70;

    .line 129
    .line 130
    const/4 v1, 0x3

    .line 131
    invoke-direct {v0, p0, v1}, Lׅ/t70;-><init>(Landroidx/fragment/app/A;I)V

    .line 132
    .line 133
    .line 134
    iput-object v0, p0, Landroidx/fragment/app/A;->O:Lׅ/t70;

    .line 135
    .line 136
    new-instance v0, Lׅ/w70;

    .line 137
    .line 138
    invoke-direct {v0, p0}, Lׅ/w70;-><init>(Landroidx/fragment/app/A;)V

    .line 139
    .line 140
    .line 141
    iput-object v0, p0, Landroidx/fragment/app/A;->о:Lׅ/w70;

    .line 142
    .line 143
    const/4 v0, -0x1

    .line 144
    iput v0, p0, Landroidx/fragment/app/A;->o:I

    .line 145
    .line 146
    new-instance v0, Lׅ/x70;

    .line 147
    .line 148
    invoke-direct {v0, p0}, Lׅ/x70;-><init>(Landroidx/fragment/app/A;)V

    .line 149
    .line 150
    .line 151
    iput-object v0, p0, Landroidx/fragment/app/A;->a:Lׅ/x70;

    .line 152
    .line 153
    new-instance v0, Lׅ/ec0;

    .line 154
    .line 155
    const/16 v1, 0xb

    .line 156
    .line 157
    invoke-direct {v0, v1}, Lׅ/ec0;-><init>(I)V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Landroidx/fragment/app/A;->b:Lׅ/ec0;

    .line 161
    .line 162
    new-instance v0, Ljava/util/ArrayDeque;

    .line 163
    .line 164
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 165
    .line 166
    .line 167
    iput-object v0, p0, Landroidx/fragment/app/A;->g:Ljava/util/ArrayDeque;

    .line 168
    .line 169
    new-instance v0, Lׅ/q0;

    .line 170
    .line 171
    invoke-direct {v0, v1, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iput-object v0, p0, Landroidx/fragment/app/A;->s:Lׅ/q0;

    .line 175
    .line 176
    return-void
.end method

.method public static Q(Landroidx/fragment/app/B;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v1, "show: "

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "FragmentManager"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-boolean v0, p0, Landroidx/fragment/app/B;->U0:Z

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Landroidx/fragment/app/B;->U0:Z

    .line 33
    .line 34
    iget-boolean v0, p0, Landroidx/fragment/app/B;->i1:Z

    .line 35
    .line 36
    xor-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    iput-boolean v0, p0, Landroidx/fragment/app/B;->i1:Z

    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public static g(Lׅ/cc;)Ljava/util/HashSet;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lׅ/l80;

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iget-boolean v3, p0, Lׅ/m80;->X:Z

    .line 28
    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v0
.end method

.method public static l(I)Z
    .locals 1

    .line 1
    const-string v0, "FragmentManager"

    .line 2
    .line 3
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static m(Landroidx/fragment/app/B;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/B;->Y0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/fragment/app/B;->Z0:Z

    .line 6
    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    :cond_0
    iget-object p0, p0, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/s11;->H()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    :cond_1
    if-ge v3, v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    check-cast v4, Landroidx/fragment/app/B;

    .line 33
    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    invoke-static {v4}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    :cond_2
    if-eqz v2, :cond_1

    .line 41
    .line 42
    :cond_3
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_4
    return v1
.end method

.method public static q(Landroidx/fragment/app/B;)Z
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 5
    .line 6
    iget-object v1, v0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroidx/fragment/app/B;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-object p0, v0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 15
    .line 16
    invoke-static {p0}, Landroidx/fragment/app/A;->q(Landroidx/fragment/app/B;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return p0
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/A;->B:Z

    .line 3
    .line 4
    iget-object v0, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final B(Lׅ/o70;Lׅ/qq0;Landroidx/fragment/app/B;)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 2
    .line 3
    if-nez v0, :cond_14

    .line 4
    .line 5
    iput-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 6
    .line 7
    iput-object p2, p0, Landroidx/fragment/app/A;->С:Lׅ/qq0;

    .line 8
    .line 9
    iput-object p3, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 10
    .line 11
    iget-object p2, p0, Landroidx/fragment/app/A;->P:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    new-instance v0, Lׅ/y70;

    .line 16
    .line 17
    invoke-direct {v0, p3}, Lׅ/y70;-><init>(Landroidx/fragment/app/B;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    iget-object p2, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/A;->T()V

    .line 34
    .line 35
    .line 36
    :cond_2
    if-eqz p1, :cond_5

    .line 37
    .line 38
    iget-object p2, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 39
    .line 40
    invoke-virtual {p2}, Lׅ/ao;->getOnBackPressedDispatcher()Lׅ/vz0;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    iput-object v4, p0, Landroidx/fragment/app/A;->X:Lׅ/vz0;

    .line 45
    .line 46
    if-eqz p3, :cond_3

    .line 47
    .line 48
    move-object p2, p3

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    move-object p2, p1

    .line 51
    :goto_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const-string v0, "onBackPressedCallback"

    .line 55
    .line 56
    iget-object v7, p0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 57
    .line 58
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p2}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    move-object v0, p2

    .line 66
    check-cast v0, Lׅ/sk0;

    .line 67
    .line 68
    iget-object v0, v0, Lׅ/sk0;->А:Lׅ/jk0;

    .line 69
    .line 70
    sget-object v1, Lׅ/jk0;->B:Lׅ/jk0;

    .line 71
    .line 72
    if-ne v0, v1, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    new-instance v0, Lׅ/sz0;

    .line 76
    .line 77
    invoke-direct {v0, v4, p2, v7}, Lׅ/sz0;-><init>(Lׅ/vz0;Lׅ/kk0;Lׅ/v70;)V

    .line 78
    .line 79
    .line 80
    iget-object p2, v7, Lׅ/v70;->B:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4}, Lׅ/vz0;->А()V

    .line 86
    .line 87
    .line 88
    new-instance v0, Lׅ/uz0;

    .line 89
    .line 90
    const-string v6, "updateEnabledCallbacks()V"

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    const/4 v1, 0x0

    .line 94
    const-class v3, Lׅ/vz0;

    .line 95
    .line 96
    const-string v5, "updateEnabledCallbacks"

    .line 97
    .line 98
    invoke-direct/range {v0 .. v6}, Lׅ/uz0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, v7, Lׅ/v70;->А:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 102
    .line 103
    :cond_5
    :goto_2
    const/4 p2, 0x0

    .line 104
    if-eqz p3, :cond_7

    .line 105
    .line 106
    iget-object p1, p3, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 107
    .line 108
    iget-object p1, p1, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 109
    .line 110
    iget-object v0, p1, Lׅ/f80;->А:Ljava/util/HashMap;

    .line 111
    .line 112
    iget-object v1, p3, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Lׅ/f80;

    .line 119
    .line 120
    if-nez v1, :cond_6

    .line 121
    .line 122
    new-instance v1, Lׅ/f80;

    .line 123
    .line 124
    iget-boolean p1, p1, Lׅ/f80;->х:Z

    .line 125
    .line 126
    invoke-direct {v1, p1}, Lׅ/f80;-><init>(Z)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p3, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_6
    iput-object v1, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_7
    if-eqz p1, :cond_9

    .line 138
    .line 139
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 140
    .line 141
    invoke-virtual {p1}, Lׅ/ao;->getViewModelStore()Lׅ/g82;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-string v0, "store"

    .line 146
    .line 147
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sget-object v0, Lׅ/tq;->B:Lׅ/tq;

    .line 151
    .line 152
    const-string v1, "defaultCreationExtras"

    .line 153
    .line 154
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v1, Lׅ/s11;

    .line 158
    .line 159
    sget-object v2, Lׅ/f80;->x:Lׅ/e80;

    .line 160
    .line 161
    invoke-direct {v1, p1, v2, v0}, Lׅ/s11;-><init>(Lׅ/g82;Lׅ/f82;Lׅ/vq;)V

    .line 162
    .line 163
    .line 164
    const-class p1, Lׅ/f80;

    .line 165
    .line 166
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->getOrCreateKotlinClass(Ljava/lang/Class;)Lkotlin/jvm/internal/ClassReference;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1}, Lkotlin/jvm/internal/ClassReference;->getQualifiedName()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_8

    .line 175
    .line 176
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 177
    .line 178
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v1, p1, v0}, Lׅ/s11;->о(Lkotlin/jvm/internal/ClassReference;Ljava/lang/String;)Lׅ/c82;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Lׅ/f80;

    .line 187
    .line 188
    iput-object p1, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    const-string p2, "Local and anonymous classes can not be ViewModels"

    .line 194
    .line 195
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :cond_9
    new-instance p1, Lׅ/f80;

    .line 200
    .line 201
    invoke-direct {p1, p2}, Lׅ/f80;-><init>(Z)V

    .line 202
    .line 203
    .line 204
    iput-object p1, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 205
    .line 206
    :goto_3
    iget-object p1, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 207
    .line 208
    iget-boolean v0, p0, Landroidx/fragment/app/A;->i:Z

    .line 209
    .line 210
    if-nez v0, :cond_a

    .line 211
    .line 212
    iget-boolean v0, p0, Landroidx/fragment/app/A;->j:Z

    .line 213
    .line 214
    if-eqz v0, :cond_b

    .line 215
    .line 216
    :cond_a
    const/4 p2, 0x1

    .line 217
    :cond_b
    iput-boolean p2, p1, Lׅ/f80;->X:Z

    .line 218
    .line 219
    iget-object p2, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 220
    .line 221
    iput-object p1, p2, Lׅ/s11;->y:Ljava/lang/Object;

    .line 222
    .line 223
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 224
    .line 225
    if-eqz p1, :cond_c

    .line 226
    .line 227
    if-nez p3, :cond_c

    .line 228
    .line 229
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 230
    .line 231
    invoke-virtual {p1}, Lׅ/ao;->getSavedStateRegistry()Lׅ/pm1;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    new-instance p2, Lׅ/rn;

    .line 236
    .line 237
    move-object v0, p0

    .line 238
    check-cast v0, Lׅ/d80;

    .line 239
    .line 240
    const/4 v1, 0x2

    .line 241
    invoke-direct {p2, v1, v0}, Lׅ/rn;-><init>(ILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    const-string v0, "android:support:fragments"

    .line 245
    .line 246
    invoke-virtual {p1, v0, p2}, Lׅ/pm1;->А(Ljava/lang/String;Lׅ/om1;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, v0}, Lׅ/pm1;->В(Ljava/lang/String;)Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    if-eqz p1, :cond_c

    .line 254
    .line 255
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->F(Landroid/os/Bundle;)V

    .line 256
    .line 257
    .line 258
    :cond_c
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 259
    .line 260
    if-eqz p1, :cond_e

    .line 261
    .line 262
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 263
    .line 264
    invoke-virtual {p1}, Lׅ/ao;->getActivityResultRegistry()Lׅ/b3;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    if-eqz p3, :cond_d

    .line 269
    .line 270
    new-instance p2, Ljava/lang/StringBuilder;

    .line 271
    .line 272
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 273
    .line 274
    .line 275
    iget-object v0, p3, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 276
    .line 277
    const-string v1, ":"

    .line 278
    .line 279
    invoke-static {p2, v0, v1}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    goto :goto_4

    .line 284
    :cond_d
    const-string p2, ""

    .line 285
    .line 286
    :goto_4
    const-string v0, "FragmentManager:"

    .line 287
    .line 288
    invoke-static {v0, p2}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    const-string v0, "StartActivityForResult"

    .line 293
    .line 294
    invoke-static {p2, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    new-instance v1, Lׅ/v2;

    .line 299
    .line 300
    const/4 v2, 0x1

    .line 301
    invoke-direct {v1, v2}, Lׅ/v2;-><init>(I)V

    .line 302
    .line 303
    .line 304
    new-instance v2, Landroidx/fragment/app/А;

    .line 305
    .line 306
    move-object v3, p0

    .line 307
    check-cast v3, Lׅ/d80;

    .line 308
    .line 309
    const/4 v4, 0x1

    .line 310
    invoke-direct {v2, v3, v4}, Landroidx/fragment/app/А;-><init>(Lׅ/d80;I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {p1, v0, v1, v2}, Lׅ/b3;->А(Ljava/lang/String;Lׅ/u2;Lׅ/s2;)Lׅ/y2;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    iput-object v0, p0, Landroidx/fragment/app/A;->d:Lׅ/y2;

    .line 318
    .line 319
    const-string v0, "StartIntentSenderForResult"

    .line 320
    .line 321
    invoke-static {p2, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    new-instance v1, Lׅ/v2;

    .line 326
    .line 327
    const/4 v2, 0x3

    .line 328
    invoke-direct {v1, v2}, Lׅ/v2;-><init>(I)V

    .line 329
    .line 330
    .line 331
    new-instance v2, Landroidx/fragment/app/А;

    .line 332
    .line 333
    const/4 v4, 0x2

    .line 334
    invoke-direct {v2, v3, v4}, Landroidx/fragment/app/А;-><init>(Lׅ/d80;I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p1, v0, v1, v2}, Lׅ/b3;->А(Ljava/lang/String;Lׅ/u2;Lׅ/s2;)Lׅ/y2;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    iput-object v0, p0, Landroidx/fragment/app/A;->e:Lׅ/y2;

    .line 342
    .line 343
    const-string v0, "RequestPermissions"

    .line 344
    .line 345
    invoke-static {p2, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    new-instance v0, Lׅ/v2;

    .line 350
    .line 351
    const/4 v1, 0x0

    .line 352
    invoke-direct {v0, v1}, Lׅ/v2;-><init>(I)V

    .line 353
    .line 354
    .line 355
    new-instance v1, Landroidx/fragment/app/А;

    .line 356
    .line 357
    const/4 v2, 0x0

    .line 358
    invoke-direct {v1, v3, v2}, Landroidx/fragment/app/А;-><init>(Lׅ/d80;I)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p1, p2, v0, v1}, Lׅ/b3;->А(Ljava/lang/String;Lׅ/u2;Lׅ/s2;)Lׅ/y2;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    iput-object p1, p0, Landroidx/fragment/app/A;->f:Lׅ/y2;

    .line 366
    .line 367
    :cond_e
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 368
    .line 369
    if-eqz p1, :cond_f

    .line 370
    .line 371
    iget-object p2, p0, Landroidx/fragment/app/A;->р:Lׅ/t70;

    .line 372
    .line 373
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 374
    .line 375
    invoke-virtual {p1, p2}, Lׅ/ao;->addOnConfigurationChangedListener(Lׅ/jp;)V

    .line 376
    .line 377
    .line 378
    :cond_f
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 379
    .line 380
    if-eqz p1, :cond_10

    .line 381
    .line 382
    iget-object p2, p0, Landroidx/fragment/app/A;->p:Lׅ/t70;

    .line 383
    .line 384
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 385
    .line 386
    invoke-virtual {p1, p2}, Lׅ/ao;->addOnTrimMemoryListener(Lׅ/jp;)V

    .line 387
    .line 388
    .line 389
    :cond_10
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 390
    .line 391
    if-eqz p1, :cond_11

    .line 392
    .line 393
    iget-object p2, p0, Landroidx/fragment/app/A;->О:Lׅ/t70;

    .line 394
    .line 395
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 396
    .line 397
    invoke-virtual {p1, p2}, Lׅ/ao;->addOnMultiWindowModeChangedListener(Lׅ/jp;)V

    .line 398
    .line 399
    .line 400
    :cond_11
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 401
    .line 402
    if-eqz p1, :cond_12

    .line 403
    .line 404
    iget-object p2, p0, Landroidx/fragment/app/A;->O:Lׅ/t70;

    .line 405
    .line 406
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 407
    .line 408
    invoke-virtual {p1, p2}, Lׅ/ao;->addOnPictureInPictureModeChangedListener(Lׅ/jp;)V

    .line 409
    .line 410
    .line 411
    :cond_12
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 412
    .line 413
    if-eqz p1, :cond_13

    .line 414
    .line 415
    if-nez p3, :cond_13

    .line 416
    .line 417
    iget-object p2, p0, Landroidx/fragment/app/A;->о:Lׅ/w70;

    .line 418
    .line 419
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 420
    .line 421
    invoke-virtual {p1, p2}, Lׅ/ao;->addMenuProvider(Lׅ/hu0;)V

    .line 422
    .line 423
    .line 424
    :cond_13
    return-void

    .line 425
    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 426
    .line 427
    const-string p2, "Already attached"

    .line 428
    .line 429
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    throw p1
.end method

.method public final C()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/A;->х()Ljava/util/HashSet;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lׅ/du;

    .line 20
    .line 21
    invoke-virtual {v1}, Lׅ/du;->y()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public final D(Landroidx/fragment/app/B;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v0, "FragmentManager"

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "remove: "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " nesting="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p1, Landroidx/fragment/app/B;->M0:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/B;->x()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-boolean v1, p1, Landroidx/fragment/app/B;->V0:Z

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    return-void

    .line 49
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 50
    .line 51
    iget-object v1, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v1, Ljava/util/ArrayList;

    .line 54
    .line 55
    monitor-enter v1

    .line 56
    :try_start_0
    iget-object v0, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    const/4 v0, 0x0

    .line 65
    iput-boolean v0, p1, Landroidx/fragment/app/B;->E0:Z

    .line 66
    .line 67
    invoke-static {p1}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    const/4 v1, 0x1

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    iput-boolean v1, p0, Landroidx/fragment/app/A;->h:Z

    .line 75
    .line 76
    :cond_3
    iput-boolean v1, p1, Landroidx/fragment/app/B;->F0:Z

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->N(Landroidx/fragment/app/B;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw p1
.end method

.method public final E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_6

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v1, v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Lׅ/cc;

    .line 31
    .line 32
    iget-boolean v3, v3, Lׅ/m80;->P:Z

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    if-eq v2, v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, p1, p2, v2, v1}, Landroidx/fragment/app/A;->b(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v2, v1, 0x1

    .line 42
    .line 43
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    :goto_1
    if-ge v2, v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/Boolean;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Lׅ/cc;

    .line 74
    .line 75
    iget-boolean v3, v3, Lׅ/m80;->P:Z

    .line 76
    .line 77
    if-nez v3, :cond_2

    .line 78
    .line 79
    add-int/lit8 v2, v2, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-virtual {p0, p1, p2, v1, v2}, Landroidx/fragment/app/A;->b(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v1, v2, -0x1

    .line 86
    .line 87
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    if-eq v2, v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0, p1, p2, v2, v0}, Landroidx/fragment/app/A;->b(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V

    .line 93
    .line 94
    .line 95
    :cond_5
    :goto_2
    return-void

    .line 96
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    const-string p2, "Internal error with the back stack records"

    .line 99
    .line 100
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1
.end method

.method public final F(Landroid/os/Bundle;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    const-string v4, "result_"

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    iget-object v5, v0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 40
    .line 41
    iget-object v5, v5, Lׅ/o70;->f:Lׅ/p70;

    .line 42
    .line 43
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 48
    .line 49
    .line 50
    const/4 v5, 0x7

    .line 51
    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget-object v5, v0, Landroidx/fragment/app/A;->Н:Ljava/util/Map;

    .line 56
    .line 57
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    new-instance v2, Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_3

    .line 79
    .line 80
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Ljava/lang/String;

    .line 85
    .line 86
    const-string v5, "fragment_"

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_2

    .line 93
    .line 94
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    if-eqz v5, :cond_2

    .line 99
    .line 100
    iget-object v6, v0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 101
    .line 102
    iget-object v6, v6, Lׅ/o70;->f:Lׅ/p70;

    .line 103
    .line 104
    invoke-virtual {v6}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 109
    .line 110
    .line 111
    const/16 v6, 0x9

    .line 112
    .line 113
    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    iget-object v3, v0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 122
    .line 123
    iget-object v4, v3, Lׅ/s11;->x:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v4, Ljava/util/HashMap;

    .line 126
    .line 127
    iget-object v5, v3, Lׅ/s11;->X:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v5, Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-virtual {v4}, Ljava/util/HashMap;->clear()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 135
    .line 136
    .line 137
    const-string v2, "state"

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Landroidx/fragment/app/FragmentManagerState;

    .line 144
    .line 145
    if-nez v1, :cond_4

    .line 146
    .line 147
    return-void

    .line 148
    :cond_4
    invoke-virtual {v5}, Ljava/util/HashMap;->clear()V

    .line 149
    .line 150
    .line 151
    iget-object v4, v1, Landroidx/fragment/app/FragmentManagerState;->B:Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    const/4 v8, 0x0

    .line 158
    :cond_5
    :goto_2
    iget-object v9, v0, Landroidx/fragment/app/A;->Р:Lׅ/i7;

    .line 159
    .line 160
    const-string v10, "): "

    .line 161
    .line 162
    const/4 v11, 0x2

    .line 163
    const-string v12, "FragmentManager"

    .line 164
    .line 165
    if-ge v8, v6, :cond_9

    .line 166
    .line 167
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    add-int/lit8 v8, v8, 0x1

    .line 172
    .line 173
    check-cast v13, Ljava/lang/String;

    .line 174
    .line 175
    const/4 v14, 0x0

    .line 176
    invoke-virtual {v3, v13, v14}, Lׅ/s11;->d(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 177
    .line 178
    .line 179
    move-result-object v13

    .line 180
    if-eqz v13, :cond_5

    .line 181
    .line 182
    invoke-virtual {v13, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    check-cast v14, Landroidx/fragment/app/FragmentState;

    .line 187
    .line 188
    iget-object v15, v0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 189
    .line 190
    iget-object v14, v14, Landroidx/fragment/app/FragmentState;->A:Ljava/lang/String;

    .line 191
    .line 192
    iget-object v15, v15, Lׅ/f80;->B:Ljava/util/HashMap;

    .line 193
    .line 194
    invoke-virtual {v15, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v14

    .line 198
    check-cast v14, Landroidx/fragment/app/B;

    .line 199
    .line 200
    if-eqz v14, :cond_7

    .line 201
    .line 202
    invoke-static {v11}, Landroidx/fragment/app/A;->l(I)Z

    .line 203
    .line 204
    .line 205
    move-result v15

    .line 206
    if-eqz v15, :cond_6

    .line 207
    .line 208
    new-instance v15, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const/16 p1, 0x2

    .line 211
    .line 212
    const-string v11, "restoreSaveState: re-attaching retained "

    .line 213
    .line 214
    invoke-direct {v15, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v11

    .line 224
    invoke-static {v12, v11}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 225
    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_6
    const/16 p1, 0x2

    .line 229
    .line 230
    :goto_3
    new-instance v11, Landroidx/fragment/app/х;

    .line 231
    .line 232
    invoke-direct {v11, v9, v3, v14, v13}, Landroidx/fragment/app/х;-><init>(Lׅ/i7;Lׅ/s11;Landroidx/fragment/app/B;Landroid/os/Bundle;)V

    .line 233
    .line 234
    .line 235
    move-object v9, v13

    .line 236
    goto :goto_4

    .line 237
    :cond_7
    const/16 p1, 0x2

    .line 238
    .line 239
    new-instance v15, Landroidx/fragment/app/х;

    .line 240
    .line 241
    iget-object v9, v0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 242
    .line 243
    iget-object v9, v9, Lׅ/o70;->f:Lׅ/p70;

    .line 244
    .line 245
    invoke-virtual {v9}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 246
    .line 247
    .line 248
    move-result-object v18

    .line 249
    invoke-virtual {v0}, Landroidx/fragment/app/A;->i()Lׅ/x70;

    .line 250
    .line 251
    .line 252
    move-result-object v19

    .line 253
    iget-object v9, v0, Landroidx/fragment/app/A;->Р:Lׅ/i7;

    .line 254
    .line 255
    iget-object v11, v0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 256
    .line 257
    move-object/from16 v16, v9

    .line 258
    .line 259
    move-object/from16 v17, v11

    .line 260
    .line 261
    move-object/from16 v20, v13

    .line 262
    .line 263
    invoke-direct/range {v15 .. v20}, Landroidx/fragment/app/х;-><init>(Lׅ/i7;Lׅ/s11;Ljava/lang/ClassLoader;Lׅ/x70;Landroid/os/Bundle;)V

    .line 264
    .line 265
    .line 266
    move-object/from16 v9, v20

    .line 267
    .line 268
    move-object v11, v15

    .line 269
    :goto_4
    iget-object v13, v11, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 270
    .line 271
    iput-object v9, v13, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 272
    .line 273
    iput-object v0, v13, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 274
    .line 275
    invoke-static/range {p1 .. p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 276
    .line 277
    .line 278
    move-result v9

    .line 279
    if-eqz v9, :cond_8

    .line 280
    .line 281
    new-instance v9, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    const-string v14, "restoreSaveState: active ("

    .line 284
    .line 285
    invoke-direct {v9, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget-object v14, v13, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 289
    .line 290
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    invoke-static {v12, v9}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 304
    .line 305
    .line 306
    :cond_8
    iget-object v9, v0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 307
    .line 308
    iget-object v9, v9, Lׅ/o70;->f:Lׅ/p70;

    .line 309
    .line 310
    invoke-virtual {v9}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 311
    .line 312
    .line 313
    move-result-object v9

    .line 314
    invoke-virtual {v11, v9}, Landroidx/fragment/app/х;->Н(Ljava/lang/ClassLoader;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3, v11}, Lׅ/s11;->C(Landroidx/fragment/app/х;)V

    .line 318
    .line 319
    .line 320
    iget v9, v0, Landroidx/fragment/app/A;->o:I

    .line 321
    .line 322
    iput v9, v11, Landroidx/fragment/app/х;->х:I

    .line 323
    .line 324
    goto/16 :goto_2

    .line 325
    .line 326
    :cond_9
    const/16 p1, 0x2

    .line 327
    .line 328
    iget-object v2, v0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 329
    .line 330
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 331
    .line 332
    .line 333
    new-instance v4, Ljava/util/ArrayList;

    .line 334
    .line 335
    iget-object v2, v2, Lׅ/f80;->B:Ljava/util/HashMap;

    .line 336
    .line 337
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    const/4 v6, 0x0

    .line 349
    :goto_5
    const/4 v8, 0x1

    .line 350
    if-ge v6, v2, :cond_c

    .line 351
    .line 352
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v11

    .line 356
    add-int/lit8 v6, v6, 0x1

    .line 357
    .line 358
    check-cast v11, Landroidx/fragment/app/B;

    .line 359
    .line 360
    iget-object v13, v11, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 361
    .line 362
    invoke-virtual {v5, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v13

    .line 366
    if-eqz v13, :cond_a

    .line 367
    .line 368
    goto :goto_5

    .line 369
    :cond_a
    invoke-static/range {p1 .. p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 370
    .line 371
    .line 372
    move-result v13

    .line 373
    if-eqz v13, :cond_b

    .line 374
    .line 375
    new-instance v13, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    const-string v14, "Discarding retained Fragment "

    .line 378
    .line 379
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    const-string v14, " that was not found in the set of active Fragments "

    .line 386
    .line 387
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    iget-object v14, v1, Landroidx/fragment/app/FragmentManagerState;->B:Ljava/util/ArrayList;

    .line 391
    .line 392
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v13

    .line 399
    invoke-static {v12, v13}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 400
    .line 401
    .line 402
    :cond_b
    iget-object v13, v0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 403
    .line 404
    invoke-virtual {v13, v11}, Lׅ/f80;->х(Landroidx/fragment/app/B;)V

    .line 405
    .line 406
    .line 407
    iput-object v0, v11, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 408
    .line 409
    new-instance v13, Landroidx/fragment/app/х;

    .line 410
    .line 411
    invoke-direct {v13, v9, v3, v11}, Landroidx/fragment/app/х;-><init>(Lׅ/i7;Lׅ/s11;Landroidx/fragment/app/B;)V

    .line 412
    .line 413
    .line 414
    iput v8, v13, Landroidx/fragment/app/х;->х:I

    .line 415
    .line 416
    invoke-virtual {v13}, Landroidx/fragment/app/х;->К()V

    .line 417
    .line 418
    .line 419
    iput-boolean v8, v11, Landroidx/fragment/app/B;->F0:Z

    .line 420
    .line 421
    invoke-virtual {v13}, Landroidx/fragment/app/х;->К()V

    .line 422
    .line 423
    .line 424
    goto :goto_5

    .line 425
    :cond_c
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->A:Ljava/util/ArrayList;

    .line 426
    .line 427
    iget-object v4, v3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 428
    .line 429
    check-cast v4, Ljava/util/ArrayList;

    .line 430
    .line 431
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 432
    .line 433
    .line 434
    if-eqz v2, :cond_f

    .line 435
    .line 436
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 437
    .line 438
    .line 439
    move-result v4

    .line 440
    const/4 v5, 0x0

    .line 441
    :goto_6
    if-ge v5, v4, :cond_f

    .line 442
    .line 443
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v6

    .line 447
    add-int/lit8 v5, v5, 0x1

    .line 448
    .line 449
    check-cast v6, Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v3, v6}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 452
    .line 453
    .line 454
    move-result-object v9

    .line 455
    if-eqz v9, :cond_e

    .line 456
    .line 457
    invoke-static/range {p1 .. p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 458
    .line 459
    .line 460
    move-result v11

    .line 461
    if-eqz v11, :cond_d

    .line 462
    .line 463
    new-instance v11, Ljava/lang/StringBuilder;

    .line 464
    .line 465
    const-string v13, "restoreSaveState: added ("

    .line 466
    .line 467
    invoke-direct {v11, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v6

    .line 483
    invoke-static {v12, v6}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 484
    .line 485
    .line 486
    :cond_d
    invoke-virtual {v3, v9}, Lׅ/s11;->B(Landroidx/fragment/app/B;)V

    .line 487
    .line 488
    .line 489
    goto :goto_6

    .line 490
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 491
    .line 492
    const-string v2, "No instantiated fragment for ("

    .line 493
    .line 494
    const-string v3, ")"

    .line 495
    .line 496
    invoke-static {v2, v6, v3}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    throw v1

    .line 504
    :cond_f
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->X:[Landroidx/fragment/app/BackStackRecordState;

    .line 505
    .line 506
    if-eqz v2, :cond_17

    .line 507
    .line 508
    new-instance v2, Ljava/util/ArrayList;

    .line 509
    .line 510
    iget-object v4, v1, Landroidx/fragment/app/FragmentManagerState;->X:[Landroidx/fragment/app/BackStackRecordState;

    .line 511
    .line 512
    array-length v4, v4

    .line 513
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 514
    .line 515
    .line 516
    iput-object v2, v0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 517
    .line 518
    const/4 v2, 0x0

    .line 519
    :goto_7
    iget-object v4, v1, Landroidx/fragment/app/FragmentManagerState;->X:[Landroidx/fragment/app/BackStackRecordState;

    .line 520
    .line 521
    array-length v5, v4

    .line 522
    if-ge v2, v5, :cond_16

    .line 523
    .line 524
    aget-object v4, v4, v2

    .line 525
    .line 526
    iget-object v5, v4, Landroidx/fragment/app/BackStackRecordState;->A:Ljava/util/ArrayList;

    .line 527
    .line 528
    new-instance v6, Lׅ/cc;

    .line 529
    .line 530
    invoke-direct {v6, v0}, Lׅ/cc;-><init>(Landroidx/fragment/app/A;)V

    .line 531
    .line 532
    .line 533
    iget-object v9, v4, Landroidx/fragment/app/BackStackRecordState;->B:[I

    .line 534
    .line 535
    const/4 v11, 0x0

    .line 536
    const/4 v13, 0x0

    .line 537
    :goto_8
    array-length v14, v9

    .line 538
    if-ge v11, v14, :cond_12

    .line 539
    .line 540
    new-instance v14, Lׅ/l80;

    .line 541
    .line 542
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 543
    .line 544
    .line 545
    add-int/lit8 v15, v11, 0x1

    .line 546
    .line 547
    aget v7, v9, v11

    .line 548
    .line 549
    iput v7, v14, Lׅ/l80;->В:I

    .line 550
    .line 551
    invoke-static/range {p1 .. p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 552
    .line 553
    .line 554
    move-result v7

    .line 555
    if-eqz v7, :cond_10

    .line 556
    .line 557
    new-instance v7, Ljava/lang/StringBuilder;

    .line 558
    .line 559
    const-string v8, "Instantiate "

    .line 560
    .line 561
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    const-string v8, " op #"

    .line 568
    .line 569
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 573
    .line 574
    .line 575
    const-string v8, " base fragment #"

    .line 576
    .line 577
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    aget v8, v9, v15

    .line 581
    .line 582
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v7

    .line 589
    invoke-static {v12, v7}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 590
    .line 591
    .line 592
    :cond_10
    invoke-static {}, Lׅ/jk0;->values()[Lׅ/jk0;

    .line 593
    .line 594
    .line 595
    move-result-object v7

    .line 596
    iget-object v8, v4, Landroidx/fragment/app/BackStackRecordState;->X:[I

    .line 597
    .line 598
    aget v8, v8, v13

    .line 599
    .line 600
    aget-object v7, v7, v8

    .line 601
    .line 602
    iput-object v7, v14, Lׅ/l80;->x:Lׅ/jk0;

    .line 603
    .line 604
    invoke-static {}, Lׅ/jk0;->values()[Lׅ/jk0;

    .line 605
    .line 606
    .line 607
    move-result-object v7

    .line 608
    iget-object v8, v4, Landroidx/fragment/app/BackStackRecordState;->x:[I

    .line 609
    .line 610
    aget v8, v8, v13

    .line 611
    .line 612
    aget-object v7, v7, v8

    .line 613
    .line 614
    iput-object v7, v14, Lׅ/l80;->y:Lׅ/jk0;

    .line 615
    .line 616
    add-int/lit8 v7, v11, 0x2

    .line 617
    .line 618
    aget v8, v9, v15

    .line 619
    .line 620
    if-eqz v8, :cond_11

    .line 621
    .line 622
    const/4 v8, 0x1

    .line 623
    goto :goto_9

    .line 624
    :cond_11
    const/4 v8, 0x0

    .line 625
    :goto_9
    iput-boolean v8, v14, Lׅ/l80;->А:Z

    .line 626
    .line 627
    add-int/lit8 v8, v11, 0x3

    .line 628
    .line 629
    aget v7, v9, v7

    .line 630
    .line 631
    iput v7, v14, Lׅ/l80;->A:I

    .line 632
    .line 633
    add-int/lit8 v15, v11, 0x4

    .line 634
    .line 635
    aget v8, v9, v8

    .line 636
    .line 637
    iput v8, v14, Lׅ/l80;->х:I

    .line 638
    .line 639
    add-int/lit8 v18, v11, 0x5

    .line 640
    .line 641
    aget v15, v9, v15

    .line 642
    .line 643
    iput v15, v14, Lׅ/l80;->Х:I

    .line 644
    .line 645
    add-int/lit8 v11, v11, 0x6

    .line 646
    .line 647
    move-object/from16 v19, v9

    .line 648
    .line 649
    aget v9, v19, v18

    .line 650
    .line 651
    iput v9, v14, Lׅ/l80;->X:I

    .line 652
    .line 653
    iput v7, v6, Lׅ/m80;->B:I

    .line 654
    .line 655
    iput v8, v6, Lׅ/m80;->А:I

    .line 656
    .line 657
    iput v15, v6, Lׅ/m80;->A:I

    .line 658
    .line 659
    iput v9, v6, Lׅ/m80;->х:I

    .line 660
    .line 661
    invoke-virtual {v6, v14}, Lׅ/m80;->B(Lׅ/l80;)V

    .line 662
    .line 663
    .line 664
    add-int/lit8 v13, v13, 0x1

    .line 665
    .line 666
    move-object/from16 v9, v19

    .line 667
    .line 668
    const/4 v8, 0x1

    .line 669
    goto/16 :goto_8

    .line 670
    .line 671
    :cond_12
    iget v7, v4, Landroidx/fragment/app/BackStackRecordState;->y:I

    .line 672
    .line 673
    iput v7, v6, Lׅ/m80;->Х:I

    .line 674
    .line 675
    iget-object v7, v4, Landroidx/fragment/app/BackStackRecordState;->K:Ljava/lang/String;

    .line 676
    .line 677
    iput-object v7, v6, Lׅ/m80;->y:Ljava/lang/String;

    .line 678
    .line 679
    const/4 v7, 0x1

    .line 680
    iput-boolean v7, v6, Lׅ/m80;->X:Z

    .line 681
    .line 682
    iget v7, v4, Landroidx/fragment/app/BackStackRecordState;->Р:I

    .line 683
    .line 684
    iput v7, v6, Lׅ/m80;->у:I

    .line 685
    .line 686
    iget-object v7, v4, Landroidx/fragment/app/BackStackRecordState;->P:Ljava/lang/CharSequence;

    .line 687
    .line 688
    iput-object v7, v6, Lׅ/m80;->К:Ljava/lang/CharSequence;

    .line 689
    .line 690
    iget v7, v4, Landroidx/fragment/app/BackStackRecordState;->р:I

    .line 691
    .line 692
    iput v7, v6, Lׅ/m80;->K:I

    .line 693
    .line 694
    iget-object v7, v4, Landroidx/fragment/app/BackStackRecordState;->p:Ljava/lang/CharSequence;

    .line 695
    .line 696
    iput-object v7, v6, Lׅ/m80;->Н:Ljava/lang/CharSequence;

    .line 697
    .line 698
    iget-object v7, v4, Landroidx/fragment/app/BackStackRecordState;->О:Ljava/util/ArrayList;

    .line 699
    .line 700
    iput-object v7, v6, Lׅ/m80;->H:Ljava/util/ArrayList;

    .line 701
    .line 702
    iget-object v7, v4, Landroidx/fragment/app/BackStackRecordState;->O:Ljava/util/ArrayList;

    .line 703
    .line 704
    iput-object v7, v6, Lׅ/m80;->Р:Ljava/util/ArrayList;

    .line 705
    .line 706
    iget-boolean v7, v4, Landroidx/fragment/app/BackStackRecordState;->о:Z

    .line 707
    .line 708
    iput-boolean v7, v6, Lׅ/m80;->P:Z

    .line 709
    .line 710
    iget v4, v4, Landroidx/fragment/app/BackStackRecordState;->H:I

    .line 711
    .line 712
    iput v4, v6, Lׅ/cc;->O:I

    .line 713
    .line 714
    const/4 v4, 0x0

    .line 715
    :goto_a
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 716
    .line 717
    .line 718
    move-result v7

    .line 719
    if-ge v4, v7, :cond_14

    .line 720
    .line 721
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v7

    .line 725
    check-cast v7, Ljava/lang/String;

    .line 726
    .line 727
    if-eqz v7, :cond_13

    .line 728
    .line 729
    iget-object v8, v6, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 730
    .line 731
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object v8

    .line 735
    check-cast v8, Lׅ/l80;

    .line 736
    .line 737
    invoke-virtual {v3, v7}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 738
    .line 739
    .line 740
    move-result-object v7

    .line 741
    iput-object v7, v8, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 742
    .line 743
    :cond_13
    add-int/lit8 v4, v4, 0x1

    .line 744
    .line 745
    goto :goto_a

    .line 746
    :cond_14
    const/4 v7, 0x1

    .line 747
    invoke-virtual {v6, v7}, Lׅ/cc;->х(I)V

    .line 748
    .line 749
    .line 750
    invoke-static/range {p1 .. p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    if-eqz v4, :cond_15

    .line 755
    .line 756
    const-string v4, "restoreAllState: back stack #"

    .line 757
    .line 758
    const-string v5, " (index "

    .line 759
    .line 760
    invoke-static {v2, v4, v5}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 761
    .line 762
    .line 763
    move-result-object v4

    .line 764
    iget v5, v6, Lׅ/cc;->O:I

    .line 765
    .line 766
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 767
    .line 768
    .line 769
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 770
    .line 771
    .line 772
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 773
    .line 774
    .line 775
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v4

    .line 779
    invoke-static {v12, v4}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 780
    .line 781
    .line 782
    new-instance v4, Lׅ/rn0;

    .line 783
    .line 784
    invoke-direct {v4}, Lׅ/rn0;-><init>()V

    .line 785
    .line 786
    .line 787
    new-instance v5, Ljava/io/PrintWriter;

    .line 788
    .line 789
    invoke-direct {v5, v4}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 790
    .line 791
    .line 792
    const-string v4, "  "

    .line 793
    .line 794
    const/4 v8, 0x0

    .line 795
    invoke-virtual {v6, v4, v5, v8}, Lׅ/cc;->y(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v5}, Ljava/io/PrintWriter;->close()V

    .line 799
    .line 800
    .line 801
    goto :goto_b

    .line 802
    :cond_15
    const/4 v8, 0x0

    .line 803
    :goto_b
    iget-object v4, v0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 804
    .line 805
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 806
    .line 807
    .line 808
    add-int/lit8 v2, v2, 0x1

    .line 809
    .line 810
    const/4 v8, 0x1

    .line 811
    goto/16 :goto_7

    .line 812
    .line 813
    :cond_16
    const/4 v8, 0x0

    .line 814
    goto :goto_c

    .line 815
    :cond_17
    const/4 v8, 0x0

    .line 816
    new-instance v2, Ljava/util/ArrayList;

    .line 817
    .line 818
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 819
    .line 820
    .line 821
    iput-object v2, v0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 822
    .line 823
    :goto_c
    iget-object v2, v0, Landroidx/fragment/app/A;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 824
    .line 825
    iget v4, v1, Landroidx/fragment/app/FragmentManagerState;->x:I

    .line 826
    .line 827
    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 828
    .line 829
    .line 830
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->y:Ljava/lang/String;

    .line 831
    .line 832
    if-eqz v2, :cond_18

    .line 833
    .line 834
    invoke-virtual {v3, v2}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 835
    .line 836
    .line 837
    move-result-object v2

    .line 838
    iput-object v2, v0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 839
    .line 840
    invoke-virtual {v0, v2}, Landroidx/fragment/app/A;->p(Landroidx/fragment/app/B;)V

    .line 841
    .line 842
    .line 843
    :cond_18
    iget-object v2, v1, Landroidx/fragment/app/FragmentManagerState;->K:Ljava/util/ArrayList;

    .line 844
    .line 845
    if-eqz v2, :cond_19

    .line 846
    .line 847
    const/4 v7, 0x0

    .line 848
    :goto_d
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 849
    .line 850
    .line 851
    move-result v3

    .line 852
    if-ge v7, v3, :cond_19

    .line 853
    .line 854
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    check-cast v3, Ljava/lang/String;

    .line 859
    .line 860
    iget-object v4, v1, Landroidx/fragment/app/FragmentManagerState;->H:Ljava/util/ArrayList;

    .line 861
    .line 862
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v4

    .line 866
    check-cast v4, Landroidx/fragment/app/BackStackState;

    .line 867
    .line 868
    iget-object v5, v0, Landroidx/fragment/app/A;->K:Ljava/util/Map;

    .line 869
    .line 870
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    add-int/lit8 v7, v7, 0x1

    .line 874
    .line 875
    goto :goto_d

    .line 876
    :cond_19
    new-instance v2, Ljava/util/ArrayDeque;

    .line 877
    .line 878
    iget-object v1, v1, Landroidx/fragment/app/FragmentManagerState;->Р:Ljava/util/ArrayList;

    .line 879
    .line 880
    invoke-direct {v2, v1}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    .line 881
    .line 882
    .line 883
    iput-object v2, v0, Landroidx/fragment/app/A;->g:Ljava/util/ArrayDeque;

    .line 884
    .line 885
    return-void
.end method

.method public final G()Landroid/os/Bundle;
    .locals 15

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/A;->f()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/A;->C()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v1}, Landroidx/fragment/app/A;->с(Z)Z

    .line 14
    .line 15
    .line 16
    iput-boolean v1, p0, Landroidx/fragment/app/A;->i:Z

    .line 17
    .line 18
    iget-object v2, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 19
    .line 20
    iput-boolean v1, v2, Lׅ/f80;->X:Z

    .line 21
    .line 22
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    new-instance v2, Ljava/util/ArrayList;

    .line 28
    .line 29
    iget-object v3, v1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v6, 0x2

    .line 54
    if-eqz v4, :cond_9

    .line 55
    .line 56
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroidx/fragment/app/х;

    .line 61
    .line 62
    if-eqz v4, :cond_0

    .line 63
    .line 64
    iget-object v7, v4, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 65
    .line 66
    iget-object v8, v7, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v9, Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v10, v4, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 74
    .line 75
    iget v11, v10, Landroidx/fragment/app/B;->Р:I

    .line 76
    .line 77
    const/4 v12, -0x1

    .line 78
    if-ne v11, v12, :cond_1

    .line 79
    .line 80
    iget-object v11, v10, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 81
    .line 82
    if-eqz v11, :cond_1

    .line 83
    .line 84
    invoke-virtual {v9, v11}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    new-instance v11, Landroidx/fragment/app/FragmentState;

    .line 88
    .line 89
    invoke-direct {v11, v10}, Landroidx/fragment/app/FragmentState;-><init>(Landroidx/fragment/app/B;)V

    .line 90
    .line 91
    .line 92
    const-string v12, "state"

    .line 93
    .line 94
    invoke-virtual {v9, v12, v11}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 95
    .line 96
    .line 97
    iget v11, v10, Landroidx/fragment/app/B;->Р:I

    .line 98
    .line 99
    if-lez v11, :cond_7

    .line 100
    .line 101
    new-instance v11, Landroid/os/Bundle;

    .line 102
    .line 103
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v10, v11}, Landroidx/fragment/app/B;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v11}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    if-nez v12, :cond_2

    .line 114
    .line 115
    const-string v12, "savedInstanceState"

    .line 116
    .line 117
    invoke-virtual {v9, v12, v11}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 118
    .line 119
    .line 120
    :cond_2
    iget-object v12, v4, Landroidx/fragment/app/х;->В:Lׅ/i7;

    .line 121
    .line 122
    invoke-virtual {v12, v10, v11, v5}, Lׅ/i7;->Р(Landroidx/fragment/app/B;Landroid/os/Bundle;Z)V

    .line 123
    .line 124
    .line 125
    new-instance v5, Landroid/os/Bundle;

    .line 126
    .line 127
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 128
    .line 129
    .line 130
    iget-object v11, v10, Landroidx/fragment/app/B;->q1:Lׅ/vb1;

    .line 131
    .line 132
    invoke-virtual {v11, v5}, Lׅ/vb1;->H(Landroid/os/Bundle;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-nez v11, :cond_3

    .line 140
    .line 141
    const-string v11, "registryState"

    .line 142
    .line 143
    invoke-virtual {v9, v11, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    iget-object v5, v10, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 147
    .line 148
    invoke-virtual {v5}, Landroidx/fragment/app/A;->G()Landroid/os/Bundle;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v5}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    if-nez v11, :cond_4

    .line 157
    .line 158
    const-string v11, "childFragmentManager"

    .line 159
    .line 160
    invoke-virtual {v9, v11, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 161
    .line 162
    .line 163
    :cond_4
    iget-object v5, v10, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 164
    .line 165
    if-eqz v5, :cond_5

    .line 166
    .line 167
    invoke-virtual {v4}, Landroidx/fragment/app/х;->Р()V

    .line 168
    .line 169
    .line 170
    :cond_5
    iget-object v4, v10, Landroidx/fragment/app/B;->О:Landroid/util/SparseArray;

    .line 171
    .line 172
    if-eqz v4, :cond_6

    .line 173
    .line 174
    const-string v5, "viewState"

    .line 175
    .line 176
    invoke-virtual {v9, v5, v4}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 177
    .line 178
    .line 179
    :cond_6
    iget-object v4, v10, Landroidx/fragment/app/B;->о:Landroid/os/Bundle;

    .line 180
    .line 181
    if-eqz v4, :cond_7

    .line 182
    .line 183
    const-string v5, "viewRegistryState"

    .line 184
    .line 185
    invoke-virtual {v9, v5, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 186
    .line 187
    .line 188
    :cond_7
    iget-object v4, v10, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 189
    .line 190
    if-eqz v4, :cond_8

    .line 191
    .line 192
    const-string v5, "arguments"

    .line 193
    .line 194
    invoke-virtual {v9, v5, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    invoke-virtual {v1, v8, v9}, Lׅ/s11;->d(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 198
    .line 199
    .line 200
    iget-object v4, v7, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-eqz v4, :cond_0

    .line 210
    .line 211
    const-string v4, "FragmentManager"

    .line 212
    .line 213
    new-instance v5, Ljava/lang/StringBuilder;

    .line 214
    .line 215
    const-string v6, "Saved state of "

    .line 216
    .line 217
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    const-string v6, ": "

    .line 224
    .line 225
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    iget-object v6, v7, Landroidx/fragment/app/B;->р:Landroid/os/Bundle;

    .line 229
    .line 230
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    invoke-static {v4, v5}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :cond_9
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 243
    .line 244
    iget-object v1, v1, Lׅ/s11;->x:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v1, Ljava/util/HashMap;

    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    if-eqz v3, :cond_a

    .line 253
    .line 254
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-eqz v1, :cond_12

    .line 259
    .line 260
    const-string v1, "FragmentManager"

    .line 261
    .line 262
    const-string v2, "saveAllState: no fragments!"

    .line 263
    .line 264
    invoke-static {v1, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    return-object v0

    .line 268
    :cond_a
    iget-object v3, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 269
    .line 270
    iget-object v4, v3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v4, Ljava/util/ArrayList;

    .line 273
    .line 274
    monitor-enter v4

    .line 275
    :try_start_0
    iget-object v7, v3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v7, Ljava/util/ArrayList;

    .line 278
    .line 279
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v7

    .line 283
    const/4 v8, 0x0

    .line 284
    if-eqz v7, :cond_b

    .line 285
    .line 286
    monitor-exit v4

    .line 287
    move-object v7, v8

    .line 288
    goto :goto_2

    .line 289
    :catchall_0
    move-exception v0

    .line 290
    goto/16 :goto_6

    .line 291
    .line 292
    :cond_b
    new-instance v7, Ljava/util/ArrayList;

    .line 293
    .line 294
    iget-object v9, v3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v9, Ljava/util/ArrayList;

    .line 297
    .line 298
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 299
    .line 300
    .line 301
    move-result v9

    .line 302
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 303
    .line 304
    .line 305
    iget-object v3, v3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v3, Ljava/util/ArrayList;

    .line 308
    .line 309
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 310
    .line 311
    .line 312
    move-result v9

    .line 313
    const/4 v10, 0x0

    .line 314
    :cond_c
    :goto_1
    if-ge v10, v9, :cond_d

    .line 315
    .line 316
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v11

    .line 320
    add-int/lit8 v10, v10, 0x1

    .line 321
    .line 322
    check-cast v11, Landroidx/fragment/app/B;

    .line 323
    .line 324
    iget-object v12, v11, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 325
    .line 326
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 330
    .line 331
    .line 332
    move-result v12

    .line 333
    if-eqz v12, :cond_c

    .line 334
    .line 335
    const-string v12, "FragmentManager"

    .line 336
    .line 337
    new-instance v13, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 340
    .line 341
    .line 342
    const-string v14, "saveAllState: adding fragment ("

    .line 343
    .line 344
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    iget-object v14, v11, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 348
    .line 349
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    const-string v14, "): "

    .line 353
    .line 354
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v11

    .line 364
    invoke-static {v12, v11}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 365
    .line 366
    .line 367
    goto :goto_1

    .line 368
    :cond_d
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 369
    :goto_2
    iget-object v3, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 370
    .line 371
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-lez v3, :cond_f

    .line 376
    .line 377
    new-array v8, v3, [Landroidx/fragment/app/BackStackRecordState;

    .line 378
    .line 379
    :goto_3
    if-ge v5, v3, :cond_f

    .line 380
    .line 381
    new-instance v4, Landroidx/fragment/app/BackStackRecordState;

    .line 382
    .line 383
    iget-object v9, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 384
    .line 385
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v9

    .line 389
    check-cast v9, Lׅ/cc;

    .line 390
    .line 391
    invoke-direct {v4, v9}, Landroidx/fragment/app/BackStackRecordState;-><init>(Lׅ/cc;)V

    .line 392
    .line 393
    .line 394
    aput-object v4, v8, v5

    .line 395
    .line 396
    invoke-static {v6}, Landroidx/fragment/app/A;->l(I)Z

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    if-eqz v4, :cond_e

    .line 401
    .line 402
    const-string v4, "FragmentManager"

    .line 403
    .line 404
    const-string v9, "saveAllState: adding back stack #"

    .line 405
    .line 406
    const-string v10, ": "

    .line 407
    .line 408
    invoke-static {v5, v9, v10}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    move-result-object v9

    .line 412
    iget-object v10, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v10

    .line 418
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    invoke-static {v4, v9}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 426
    .line 427
    .line 428
    :cond_e
    add-int/lit8 v5, v5, 0x1

    .line 429
    .line 430
    goto :goto_3

    .line 431
    :cond_f
    new-instance v3, Landroidx/fragment/app/FragmentManagerState;

    .line 432
    .line 433
    invoke-direct {v3}, Landroidx/fragment/app/FragmentManagerState;-><init>()V

    .line 434
    .line 435
    .line 436
    iput-object v2, v3, Landroidx/fragment/app/FragmentManagerState;->B:Ljava/util/ArrayList;

    .line 437
    .line 438
    iput-object v7, v3, Landroidx/fragment/app/FragmentManagerState;->A:Ljava/util/ArrayList;

    .line 439
    .line 440
    iput-object v8, v3, Landroidx/fragment/app/FragmentManagerState;->X:[Landroidx/fragment/app/BackStackRecordState;

    .line 441
    .line 442
    iget-object v2, p0, Landroidx/fragment/app/A;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    iput v2, v3, Landroidx/fragment/app/FragmentManagerState;->x:I

    .line 449
    .line 450
    iget-object v2, p0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 451
    .line 452
    if-eqz v2, :cond_10

    .line 453
    .line 454
    iget-object v2, v2, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 455
    .line 456
    iput-object v2, v3, Landroidx/fragment/app/FragmentManagerState;->y:Ljava/lang/String;

    .line 457
    .line 458
    :cond_10
    iget-object v2, v3, Landroidx/fragment/app/FragmentManagerState;->K:Ljava/util/ArrayList;

    .line 459
    .line 460
    iget-object v4, p0, Landroidx/fragment/app/A;->K:Ljava/util/Map;

    .line 461
    .line 462
    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 467
    .line 468
    .line 469
    iget-object v2, v3, Landroidx/fragment/app/FragmentManagerState;->H:Ljava/util/ArrayList;

    .line 470
    .line 471
    iget-object v4, p0, Landroidx/fragment/app/A;->K:Ljava/util/Map;

    .line 472
    .line 473
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 474
    .line 475
    .line 476
    move-result-object v4

    .line 477
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 478
    .line 479
    .line 480
    new-instance v2, Ljava/util/ArrayList;

    .line 481
    .line 482
    iget-object v4, p0, Landroidx/fragment/app/A;->g:Ljava/util/ArrayDeque;

    .line 483
    .line 484
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 485
    .line 486
    .line 487
    iput-object v2, v3, Landroidx/fragment/app/FragmentManagerState;->Р:Ljava/util/ArrayList;

    .line 488
    .line 489
    const-string v2, "state"

    .line 490
    .line 491
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 492
    .line 493
    .line 494
    iget-object v2, p0, Landroidx/fragment/app/A;->Н:Ljava/util/Map;

    .line 495
    .line 496
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    if-eqz v3, :cond_11

    .line 509
    .line 510
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    check-cast v3, Ljava/lang/String;

    .line 515
    .line 516
    const-string v4, "result_"

    .line 517
    .line 518
    invoke-static {v4, v3}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v4

    .line 522
    iget-object v5, p0, Landroidx/fragment/app/A;->Н:Ljava/util/Map;

    .line 523
    .line 524
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    check-cast v3, Landroid/os/Bundle;

    .line 529
    .line 530
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 531
    .line 532
    .line 533
    goto :goto_4

    .line 534
    :cond_11
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    if-eqz v3, :cond_12

    .line 547
    .line 548
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    check-cast v3, Ljava/lang/String;

    .line 553
    .line 554
    const-string v4, "fragment_"

    .line 555
    .line 556
    invoke-static {v4, v3}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v4

    .line 560
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    check-cast v3, Landroid/os/Bundle;

    .line 565
    .line 566
    invoke-virtual {v0, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 567
    .line 568
    .line 569
    goto :goto_5

    .line 570
    :cond_12
    return-object v0

    .line 571
    :goto_6
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 572
    throw v0
.end method

.method public final H(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->S(Ljava/lang/IllegalStateException;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/fragment/app/B;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->H(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return-void
.end method

.method public final I()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 14
    .line 15
    iget-object v1, v1, Lׅ/o70;->g:Landroid/os/Handler;

    .line 16
    .line 17
    iget-object v2, p0, Landroidx/fragment/app/A;->s:Lׅ/q0;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 23
    .line 24
    iget-object v1, v1, Lׅ/o70;->g:Landroid/os/Handler;

    .line 25
    .line 26
    iget-object v2, p0, Landroidx/fragment/app/A;->s:Lׅ/q0;

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/A;->T()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    monitor-exit v0

    .line 38
    return-void

    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw v1
.end method

.method public final J(Landroidx/fragment/app/B;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->h(Landroidx/fragment/app/B;)Landroid/view/ViewGroup;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    instance-of v0, p1, Landroidx/fragment/app/FragmentContainerView;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, Landroidx/fragment/app/FragmentContainerView;

    .line 12
    .line 13
    xor-int/lit8 p2, p2, 0x1

    .line 14
    .line 15
    iput-boolean p2, p1, Landroidx/fragment/app/FragmentContainerView;->y:Z

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final K()V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/A;->k:Z

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/A;->с(Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/A;->C()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object v1, v2, Lׅ/s11;->y:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lׅ/f80;

    .line 19
    .line 20
    iget-boolean v1, v1, Lׅ/f80;->Х:Z

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v1, v1, Lׅ/o70;->f:Lׅ/p70;

    .line 24
    .line 25
    invoke-static {v1}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    xor-int/2addr v1, v0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x1

    .line 38
    :goto_0
    const/4 v3, 0x0

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, Landroidx/fragment/app/A;->K:Ljava/util/Map;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Landroidx/fragment/app/BackStackState;

    .line 62
    .line 63
    iget-object v4, v4, Landroidx/fragment/app/BackStackState;->B:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    const/4 v6, 0x0

    .line 70
    :goto_1
    if-ge v6, v5, :cond_2

    .line 71
    .line 72
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    add-int/lit8 v6, v6, 0x1

    .line 77
    .line 78
    check-cast v7, Ljava/lang/String;

    .line 79
    .line 80
    iget-object v8, v2, Lׅ/s11;->y:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v8, Lׅ/f80;

    .line 83
    .line 84
    invoke-virtual {v8, v7, v3}, Lׅ/f80;->А(Ljava/lang/String;Z)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    const/4 v1, -0x1

    .line 89
    invoke-virtual {p0, v1}, Landroidx/fragment/app/A;->о(I)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 93
    .line 94
    if-eqz v1, :cond_4

    .line 95
    .line 96
    const/4 v2, 0x1

    .line 97
    goto :goto_2

    .line 98
    :cond_4
    const/4 v2, 0x0

    .line 99
    :goto_2
    if-eqz v2, :cond_5

    .line 100
    .line 101
    iget-object v2, p0, Landroidx/fragment/app/A;->p:Lׅ/t70;

    .line 102
    .line 103
    iget-object v1, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Lׅ/ao;->removeOnTrimMemoryListener(Lׅ/jp;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 109
    .line 110
    if-eqz v1, :cond_6

    .line 111
    .line 112
    const/4 v2, 0x1

    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const/4 v2, 0x0

    .line 115
    :goto_3
    if-eqz v2, :cond_7

    .line 116
    .line 117
    iget-object v2, p0, Landroidx/fragment/app/A;->р:Lׅ/t70;

    .line 118
    .line 119
    iget-object v1, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Lׅ/ao;->removeOnConfigurationChangedListener(Lׅ/jp;)V

    .line 122
    .line 123
    .line 124
    :cond_7
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 125
    .line 126
    if-eqz v1, :cond_8

    .line 127
    .line 128
    const/4 v2, 0x1

    .line 129
    goto :goto_4

    .line 130
    :cond_8
    const/4 v2, 0x0

    .line 131
    :goto_4
    if-eqz v2, :cond_9

    .line 132
    .line 133
    iget-object v2, p0, Landroidx/fragment/app/A;->О:Lׅ/t70;

    .line 134
    .line 135
    iget-object v1, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Lׅ/ao;->removeOnMultiWindowModeChangedListener(Lׅ/jp;)V

    .line 138
    .line 139
    .line 140
    :cond_9
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 141
    .line 142
    if-eqz v1, :cond_a

    .line 143
    .line 144
    const/4 v2, 0x1

    .line 145
    goto :goto_5

    .line 146
    :cond_a
    const/4 v2, 0x0

    .line 147
    :goto_5
    if-eqz v2, :cond_b

    .line 148
    .line 149
    iget-object v2, p0, Landroidx/fragment/app/A;->O:Lׅ/t70;

    .line 150
    .line 151
    iget-object v1, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 152
    .line 153
    invoke-virtual {v1, v2}, Lׅ/ao;->removeOnPictureInPictureModeChangedListener(Lׅ/jp;)V

    .line 154
    .line 155
    .line 156
    :cond_b
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 157
    .line 158
    if-eqz v1, :cond_c

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_c
    const/4 v0, 0x0

    .line 162
    :goto_6
    if-eqz v0, :cond_d

    .line 163
    .line 164
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 165
    .line 166
    if-nez v0, :cond_d

    .line 167
    .line 168
    iget-object v0, p0, Landroidx/fragment/app/A;->о:Lׅ/w70;

    .line 169
    .line 170
    iget-object v1, v1, Lׅ/o70;->i:Lׅ/p70;

    .line 171
    .line 172
    invoke-virtual {v1, v0}, Lׅ/ao;->removeMenuProvider(Lׅ/hu0;)V

    .line 173
    .line 174
    .line 175
    :cond_d
    const/4 v0, 0x0

    .line 176
    iput-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 177
    .line 178
    iput-object v0, p0, Landroidx/fragment/app/A;->С:Lׅ/qq0;

    .line 179
    .line 180
    iput-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 181
    .line 182
    iget-object v1, p0, Landroidx/fragment/app/A;->X:Lׅ/vz0;

    .line 183
    .line 184
    if-eqz v1, :cond_f

    .line 185
    .line 186
    iget-object v1, p0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 187
    .line 188
    iget-object v1, v1, Lׅ/v70;->B:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_e

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Lׅ/ij;

    .line 205
    .line 206
    invoke-interface {v2}, Lׅ/ij;->cancel()V

    .line 207
    .line 208
    .line 209
    goto :goto_7

    .line 210
    :cond_e
    iput-object v0, p0, Landroidx/fragment/app/A;->X:Lׅ/vz0;

    .line 211
    .line 212
    :cond_f
    iget-object v0, p0, Landroidx/fragment/app/A;->d:Lׅ/y2;

    .line 213
    .line 214
    if-eqz v0, :cond_10

    .line 215
    .line 216
    invoke-virtual {v0}, Lׅ/y2;->B()V

    .line 217
    .line 218
    .line 219
    iget-object v0, p0, Landroidx/fragment/app/A;->e:Lׅ/y2;

    .line 220
    .line 221
    invoke-virtual {v0}, Lׅ/y2;->B()V

    .line 222
    .line 223
    .line 224
    iget-object v0, p0, Landroidx/fragment/app/A;->f:Lׅ/y2;

    .line 225
    .line 226
    invoke-virtual {v0}, Lׅ/y2;->B()V

    .line 227
    .line 228
    .line 229
    :cond_10
    return-void
.end method

.method public final L(Landroidx/fragment/app/B;Lׅ/jk0;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Landroidx/fragment/app/B;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p1, Landroidx/fragment/app/B;->O0:Lׅ/o70;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 20
    .line 21
    if-ne v0, p0, :cond_1

    .line 22
    .line 23
    :cond_0
    iput-object p2, p1, Landroidx/fragment/app/B;->l1:Lׅ/jk0;

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v1, "Fragment "

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, " is not an active fragment of FragmentManager "

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p2
.end method

.method public final M(Landroidx/fragment/app/B;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Landroidx/fragment/app/B;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p1, Landroidx/fragment/app/B;->O0:Lׅ/o70;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 22
    .line 23
    if-ne v0, p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "Fragment "

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, " is not an active fragment of FragmentManager "

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 55
    .line 56
    iput-object p1, p0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/fragment/app/A;->p(Landroidx/fragment/app/B;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->p(Landroidx/fragment/app/B;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final N(Landroidx/fragment/app/B;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->h(Landroidx/fragment/app/B;)Landroid/view/ViewGroup;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    iget-object v1, p1, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v3, v1, Lׅ/l70;->B:I

    .line 15
    .line 16
    :goto_0
    if-nez v1, :cond_1

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget v4, v1, Lׅ/l70;->А:I

    .line 21
    .line 22
    :goto_1
    add-int/2addr v4, v3

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    iget v3, v1, Lׅ/l70;->A:I

    .line 28
    .line 29
    :goto_2
    add-int/2addr v3, v4

    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    goto :goto_3

    .line 34
    :cond_3
    iget v1, v1, Lׅ/l70;->х:I

    .line 35
    .line 36
    :goto_3
    add-int/2addr v1, v3

    .line 37
    if-lez v1, :cond_7

    .line 38
    .line 39
    const v1, 0x7f0d04ee

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-nez v3, :cond_4

    .line 47
    .line 48
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_4
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroidx/fragment/app/B;

    .line 56
    .line 57
    iget-object p1, p1, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 58
    .line 59
    if-nez p1, :cond_5

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_5
    iget-boolean v2, p1, Lׅ/l70;->В:Z

    .line 63
    .line 64
    :goto_4
    iget-object p1, v0, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 65
    .line 66
    if-nez p1, :cond_6

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_6
    invoke-virtual {v0}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-boolean v2, p1, Lׅ/l70;->В:Z

    .line 74
    .line 75
    :cond_7
    :goto_5
    return-void
.end method

.method public final O()Z
    .locals 6

    .line 1
    iget v0, p0, Landroidx/fragment/app/A;->o:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v3, 0x0

    .line 19
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_4

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroidx/fragment/app/B;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {v4}, Landroidx/fragment/app/B;->isMenuVisible()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    iget-boolean v5, v4, Landroidx/fragment/app/B;->U0:Z

    .line 40
    .line 41
    if-nez v5, :cond_3

    .line 42
    .line 43
    iget-boolean v5, v4, Landroidx/fragment/app/B;->Y0:Z

    .line 44
    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    iget-boolean v5, v4, Landroidx/fragment/app/B;->Z0:Z

    .line 48
    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const/4 v5, 0x0

    .line 54
    :goto_1
    iget-object v4, v4, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 55
    .line 56
    invoke-virtual {v4}, Landroidx/fragment/app/A;->O()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    or-int/2addr v4, v5

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/4 v4, 0x0

    .line 63
    :goto_2
    if-eqz v4, :cond_1

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_4
    return v3
.end method

.method public final P()Z
    .locals 5

    .line 1
    iget v0, p0, Landroidx/fragment/app/A;->o:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/fragment/app/B;

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-boolean v4, v3, Landroidx/fragment/app/B;->U0:Z

    .line 33
    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    iget-object v3, v3, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 37
    .line 38
    invoke-virtual {v3}, Landroidx/fragment/app/A;->P()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 v3, 0x0

    .line 44
    :goto_0
    if-eqz v3, :cond_1

    .line 45
    .line 46
    return v2

    .line 47
    :cond_3
    :goto_1
    return v1
.end method

.method public final R()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/s11;->Н()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    check-cast v3, Landroidx/fragment/app/х;

    .line 21
    .line 22
    invoke-virtual {p0, v3}, Landroidx/fragment/app/A;->t(Landroidx/fragment/app/х;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public final S(Ljava/lang/IllegalStateException;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "FragmentManager"

    .line 6
    .line 7
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    const-string v0, "Activity state:"

    .line 11
    .line 12
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    new-instance v0, Lׅ/rn0;

    .line 16
    .line 17
    invoke-direct {v0}, Lׅ/rn0;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v2, Ljava/io/PrintWriter;

    .line 21
    .line 22
    invoke-direct {v2, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 26
    .line 27
    const-string v3, "Failed dumping state"

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const-string v6, "  "

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    :try_start_0
    new-array v4, v4, [Ljava/lang/String;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/o70;->i:Lׅ/p70;

    .line 38
    .line 39
    invoke-virtual {v0, v6, v5, v2, v4}, Lׅ/p70;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    :try_start_1
    new-array v0, v4, [Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0, v6, v5, v2, v0}, Landroidx/fragment/app/A;->o(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_1
    move-exception v0

    .line 55
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    :goto_0
    throw p1
.end method

.method public final T()V
    .locals 5

    .line 1
    const-string v0, "FragmentManager "

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget-object v2, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x3

    .line 13
    const/4 v4, 0x1

    .line 14
    if-nez v2, :cond_2

    .line 15
    .line 16
    iget-object v2, p0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 17
    .line 18
    iput-boolean v4, v2, Lׅ/v70;->В:Z

    .line 19
    .line 20
    iget-object v2, v2, Lׅ/v70;->А:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-static {v3}, Landroidx/fragment/app/A;->l(I)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const-string v2, "FragmentManager"

    .line 34
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " enabling OnBackPressedCallback, caused by non-empty pending actions"

    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto :goto_3

    .line 58
    :cond_1
    :goto_0
    monitor-exit v1

    .line 59
    return-void

    .line 60
    :cond_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    iget-object v0, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iget-object v1, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    const/4 v1, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 v1, 0x0

    .line 75
    :goto_1
    add-int/2addr v0, v1

    .line 76
    if-lez v0, :cond_4

    .line 77
    .line 78
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 79
    .line 80
    invoke-static {v0}, Landroidx/fragment/app/A;->q(Landroidx/fragment/app/B;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    const/4 v4, 0x0

    .line 88
    :goto_2
    invoke-static {v3}, Landroidx/fragment/app/A;->l(I)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    const-string v0, "FragmentManager"

    .line 95
    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v2, "OnBackPressedCallback for FragmentManager "

    .line 99
    .line 100
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v2, " enabled state is "

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/A;->у:Lׅ/v70;

    .line 122
    .line 123
    iput-boolean v4, v0, Lׅ/v70;->В:Z

    .line 124
    .line 125
    iget-object v0, v0, Lׅ/v70;->А:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 126
    .line 127
    if-eqz v0, :cond_6

    .line 128
    .line 129
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    :cond_6
    return-void

    .line 133
    :goto_3
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 134
    throw v0
.end method

.method public final X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/fragment/app/х;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v0, Landroidx/fragment/app/х;

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/fragment/app/A;->Р:Lׅ/i7;

    .line 21
    .line 22
    invoke-direct {v0, v2, v1, p1}, Landroidx/fragment/app/х;-><init>(Lׅ/i7;Lׅ/s11;Landroidx/fragment/app/B;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 26
    .line 27
    iget-object p1, p1, Lׅ/o70;->f:Lׅ/p70;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Landroidx/fragment/app/х;->Н(Ljava/lang/ClassLoader;)V

    .line 34
    .line 35
    .line 36
    iget p1, p0, Landroidx/fragment/app/A;->o:I

    .line 37
    .line 38
    iput p1, v0, Landroidx/fragment/app/х;->х:I

    .line 39
    .line 40
    return-object v0
.end method

.method public final a(Lׅ/cc;Z)V
    .locals 5

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Landroidx/fragment/app/A;->k:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    return-void

    .line 12
    :cond_1
    invoke-virtual {p0, p2}, Landroidx/fragment/app/A;->c(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz p2, :cond_5

    .line 20
    .line 21
    iput-boolean v1, p2, Lׅ/cc;->О:Z

    .line 22
    .line 23
    invoke-virtual {p2}, Lׅ/cc;->Х()V

    .line 24
    .line 25
    .line 26
    const/4 p2, 0x3

    .line 27
    invoke-static {p2}, Landroidx/fragment/app/A;->l(I)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    new-instance p2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v2, "Reversing mTransitioningOp "

    .line 36
    .line 37
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 41
    .line 42
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, " as part of execSingleAction for action "

    .line 46
    .line 47
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const-string v2, "FragmentManager"

    .line 58
    .line 59
    invoke-static {v2, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object p2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 63
    .line 64
    invoke-virtual {p2, v1, v1}, Lׅ/cc;->X(ZZ)I

    .line 65
    .line 66
    .line 67
    iget-object p2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 68
    .line 69
    iget-object v2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 70
    .line 71
    iget-object v3, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {p2, v2, v3}, Lׅ/cc;->В(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 77
    .line 78
    iget-object p2, p2, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    const/4 v3, 0x0

    .line 85
    :cond_3
    :goto_0
    if-ge v3, v2, :cond_4

    .line 86
    .line 87
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    add-int/lit8 v3, v3, 0x1

    .line 92
    .line 93
    check-cast v4, Lׅ/l80;

    .line 94
    .line 95
    iget-object v4, v4, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 96
    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    iput-boolean v1, v4, Landroidx/fragment/app/B;->G0:Z

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    iput-object v0, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 103
    .line 104
    :cond_5
    iget-object p2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 105
    .line 106
    iget-object v2, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {p1, p2, v2}, Lׅ/cc;->В(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 109
    .line 110
    .line 111
    const/4 p1, 0x1

    .line 112
    iput-boolean p1, p0, Landroidx/fragment/app/A;->B:Z

    .line 113
    .line 114
    :try_start_0
    iget-object p1, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 115
    .line 116
    iget-object p2, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/A;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Landroidx/fragment/app/A;->T()V

    .line 125
    .line 126
    .line 127
    iget-boolean p1, p0, Landroidx/fragment/app/A;->l:Z

    .line 128
    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    iput-boolean v1, p0, Landroidx/fragment/app/A;->l:Z

    .line 132
    .line 133
    invoke-virtual {p0}, Landroidx/fragment/app/A;->R()V

    .line 134
    .line 135
    .line 136
    :cond_6
    iget-object p1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 137
    .line 138
    iget-object p1, p1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast p1, Ljava/util/HashMap;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-interface {p1, p2}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :catchall_0
    move-exception p1

    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 156
    .line 157
    .line 158
    throw p1
.end method

.method public final b(Ljava/util/ArrayList;Ljava/util/ArrayList;II)V
    .locals 25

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
    move/from16 v4, p4

    .line 10
    .line 11
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    check-cast v5, Lׅ/cc;

    .line 16
    .line 17
    iget-boolean v5, v5, Lׅ/m80;->P:Z

    .line 18
    .line 19
    iget-object v6, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 20
    .line 21
    if-nez v6, :cond_0

    .line 22
    .line 23
    new-instance v6, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v6, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object v6, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 35
    .line 36
    iget-object v7, v0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 37
    .line 38
    invoke-virtual {v7}, Lׅ/s11;->р()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 43
    .line 44
    .line 45
    iget-object v6, v0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 46
    .line 47
    move v9, v3

    .line 48
    const/4 v10, 0x0

    .line 49
    :goto_1
    const/4 v12, 0x1

    .line 50
    if-ge v9, v4, :cond_13

    .line 51
    .line 52
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v13

    .line 56
    check-cast v13, Lׅ/cc;

    .line 57
    .line 58
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v14

    .line 62
    check-cast v14, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result v14

    .line 68
    if-nez v14, :cond_d

    .line 69
    .line 70
    iget-object v14, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 71
    .line 72
    iget-object v11, v13, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    :goto_2
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v15

    .line 79
    if-ge v8, v15, :cond_c

    .line 80
    .line 81
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v15

    .line 85
    check-cast v15, Lׅ/l80;

    .line 86
    .line 87
    move/from16 v17, v5

    .line 88
    .line 89
    iget v5, v15, Lׅ/l80;->В:I

    .line 90
    .line 91
    if-eq v5, v12, :cond_b

    .line 92
    .line 93
    const/4 v12, 0x2

    .line 94
    move/from16 v19, v9

    .line 95
    .line 96
    const/16 v9, 0x9

    .line 97
    .line 98
    if-eq v5, v12, :cond_5

    .line 99
    .line 100
    const/4 v12, 0x3

    .line 101
    if-eq v5, v12, :cond_4

    .line 102
    .line 103
    const/4 v12, 0x6

    .line 104
    if-eq v5, v12, :cond_4

    .line 105
    .line 106
    const/4 v12, 0x7

    .line 107
    if-eq v5, v12, :cond_3

    .line 108
    .line 109
    const/16 v12, 0x8

    .line 110
    .line 111
    if-eq v5, v12, :cond_1

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_1
    new-instance v5, Lׅ/l80;

    .line 115
    .line 116
    const/4 v12, 0x0

    .line 117
    invoke-direct {v5, v9, v6, v12}, Lׅ/l80;-><init>(ILandroidx/fragment/app/B;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v11, v8, v5}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    iput-boolean v5, v15, Lׅ/l80;->А:Z

    .line 125
    .line 126
    add-int/lit8 v8, v8, 0x1

    .line 127
    .line 128
    iget-object v5, v15, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 129
    .line 130
    move-object v6, v5

    .line 131
    :cond_2
    :goto_3
    move/from16 v22, v10

    .line 132
    .line 133
    :goto_4
    const/4 v9, 0x1

    .line 134
    goto/16 :goto_a

    .line 135
    .line 136
    :cond_3
    :goto_5
    move/from16 v22, v10

    .line 137
    .line 138
    const/4 v9, 0x1

    .line 139
    goto/16 :goto_9

    .line 140
    .line 141
    :cond_4
    iget-object v5, v15, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 142
    .line 143
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    iget-object v5, v15, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 147
    .line 148
    if-ne v5, v6, :cond_2

    .line 149
    .line 150
    new-instance v6, Lׅ/l80;

    .line 151
    .line 152
    invoke-direct {v6, v5, v9}, Lׅ/l80;-><init>(Landroidx/fragment/app/B;I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v11, v8, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    add-int/lit8 v8, v8, 0x1

    .line 159
    .line 160
    move/from16 v22, v10

    .line 161
    .line 162
    const/4 v6, 0x0

    .line 163
    goto :goto_4

    .line 164
    :cond_5
    iget-object v5, v15, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 165
    .line 166
    iget v12, v5, Landroidx/fragment/app/B;->S0:I

    .line 167
    .line 168
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 169
    .line 170
    .line 171
    move-result v20

    .line 172
    const/16 v18, 0x1

    .line 173
    .line 174
    add-int/lit8 v20, v20, -0x1

    .line 175
    .line 176
    move/from16 v9, v20

    .line 177
    .line 178
    const/16 v20, 0x0

    .line 179
    .line 180
    :goto_6
    if-ltz v9, :cond_9

    .line 181
    .line 182
    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v22

    .line 186
    move/from16 v23, v9

    .line 187
    .line 188
    move-object/from16 v9, v22

    .line 189
    .line 190
    check-cast v9, Landroidx/fragment/app/B;

    .line 191
    .line 192
    move/from16 v22, v10

    .line 193
    .line 194
    iget v10, v9, Landroidx/fragment/app/B;->S0:I

    .line 195
    .line 196
    if-ne v10, v12, :cond_8

    .line 197
    .line 198
    if-ne v9, v5, :cond_6

    .line 199
    .line 200
    move/from16 v21, v12

    .line 201
    .line 202
    const/4 v9, 0x1

    .line 203
    const/16 v20, 0x1

    .line 204
    .line 205
    goto :goto_8

    .line 206
    :cond_6
    if-ne v9, v6, :cond_7

    .line 207
    .line 208
    new-instance v6, Lׅ/l80;

    .line 209
    .line 210
    move/from16 v21, v12

    .line 211
    .line 212
    const/4 v10, 0x0

    .line 213
    const/16 v12, 0x9

    .line 214
    .line 215
    invoke-direct {v6, v12, v9, v10}, Lׅ/l80;-><init>(ILandroidx/fragment/app/B;I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v11, v8, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    add-int/lit8 v8, v8, 0x1

    .line 222
    .line 223
    const/4 v6, 0x0

    .line 224
    goto :goto_7

    .line 225
    :cond_7
    move/from16 v21, v12

    .line 226
    .line 227
    const/4 v10, 0x0

    .line 228
    const/16 v12, 0x9

    .line 229
    .line 230
    :goto_7
    new-instance v12, Lׅ/l80;

    .line 231
    .line 232
    move-object/from16 v24, v6

    .line 233
    .line 234
    const/4 v6, 0x3

    .line 235
    invoke-direct {v12, v6, v9, v10}, Lׅ/l80;-><init>(ILandroidx/fragment/app/B;I)V

    .line 236
    .line 237
    .line 238
    iget v6, v15, Lׅ/l80;->A:I

    .line 239
    .line 240
    iput v6, v12, Lׅ/l80;->A:I

    .line 241
    .line 242
    iget v6, v15, Lׅ/l80;->Х:I

    .line 243
    .line 244
    iput v6, v12, Lׅ/l80;->Х:I

    .line 245
    .line 246
    iget v6, v15, Lׅ/l80;->х:I

    .line 247
    .line 248
    iput v6, v12, Lׅ/l80;->х:I

    .line 249
    .line 250
    iget v6, v15, Lׅ/l80;->X:I

    .line 251
    .line 252
    iput v6, v12, Lׅ/l80;->X:I

    .line 253
    .line 254
    invoke-virtual {v11, v8, v12}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    const/4 v9, 0x1

    .line 261
    add-int/2addr v8, v9

    .line 262
    move-object/from16 v6, v24

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_8
    move/from16 v21, v12

    .line 266
    .line 267
    const/4 v9, 0x1

    .line 268
    :goto_8
    add-int/lit8 v10, v23, -0x1

    .line 269
    .line 270
    move v9, v10

    .line 271
    move/from16 v12, v21

    .line 272
    .line 273
    move/from16 v10, v22

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_9
    move/from16 v22, v10

    .line 277
    .line 278
    const/4 v9, 0x1

    .line 279
    if-eqz v20, :cond_a

    .line 280
    .line 281
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    add-int/lit8 v8, v8, -0x1

    .line 285
    .line 286
    goto :goto_a

    .line 287
    :cond_a
    iput v9, v15, Lׅ/l80;->В:I

    .line 288
    .line 289
    iput-boolean v9, v15, Lׅ/l80;->А:Z

    .line 290
    .line 291
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto :goto_a

    .line 295
    :cond_b
    move/from16 v19, v9

    .line 296
    .line 297
    goto/16 :goto_5

    .line 298
    .line 299
    :goto_9
    iget-object v5, v15, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 300
    .line 301
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    :goto_a
    add-int/2addr v8, v9

    .line 305
    move/from16 v5, v17

    .line 306
    .line 307
    move/from16 v9, v19

    .line 308
    .line 309
    move/from16 v10, v22

    .line 310
    .line 311
    const/4 v12, 0x1

    .line 312
    goto/16 :goto_2

    .line 313
    .line 314
    :cond_c
    move/from16 v17, v5

    .line 315
    .line 316
    move/from16 v19, v9

    .line 317
    .line 318
    move/from16 v22, v10

    .line 319
    .line 320
    goto :goto_d

    .line 321
    :cond_d
    move/from16 v17, v5

    .line 322
    .line 323
    move/from16 v19, v9

    .line 324
    .line 325
    move/from16 v22, v10

    .line 326
    .line 327
    const/4 v9, 0x1

    .line 328
    iget-object v5, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 329
    .line 330
    iget-object v8, v13, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 331
    .line 332
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 333
    .line 334
    .line 335
    move-result v10

    .line 336
    sub-int/2addr v10, v9

    .line 337
    :goto_b
    if-ltz v10, :cond_10

    .line 338
    .line 339
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v11

    .line 343
    check-cast v11, Lׅ/l80;

    .line 344
    .line 345
    iget v12, v11, Lׅ/l80;->В:I

    .line 346
    .line 347
    if-eq v12, v9, :cond_f

    .line 348
    .line 349
    const/4 v9, 0x3

    .line 350
    if-eq v12, v9, :cond_e

    .line 351
    .line 352
    packed-switch v12, :pswitch_data_0

    .line 353
    .line 354
    .line 355
    goto :goto_c

    .line 356
    :pswitch_0
    iget-object v12, v11, Lׅ/l80;->x:Lׅ/jk0;

    .line 357
    .line 358
    iput-object v12, v11, Lׅ/l80;->y:Lׅ/jk0;

    .line 359
    .line 360
    goto :goto_c

    .line 361
    :pswitch_1
    iget-object v6, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 362
    .line 363
    goto :goto_c

    .line 364
    :pswitch_2
    const/4 v6, 0x0

    .line 365
    goto :goto_c

    .line 366
    :cond_e
    :pswitch_3
    iget-object v11, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 367
    .line 368
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_f
    const/4 v9, 0x3

    .line 373
    :pswitch_4
    iget-object v11, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 374
    .line 375
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    :goto_c
    add-int/lit8 v10, v10, -0x1

    .line 379
    .line 380
    const/4 v9, 0x1

    .line 381
    goto :goto_b

    .line 382
    :cond_10
    :goto_d
    if-nez v22, :cond_12

    .line 383
    .line 384
    iget-boolean v5, v13, Lׅ/m80;->X:Z

    .line 385
    .line 386
    if-eqz v5, :cond_11

    .line 387
    .line 388
    goto :goto_e

    .line 389
    :cond_11
    const/4 v10, 0x0

    .line 390
    goto :goto_f

    .line 391
    :cond_12
    :goto_e
    const/4 v10, 0x1

    .line 392
    :goto_f
    add-int/lit8 v9, v19, 0x1

    .line 393
    .line 394
    move/from16 v5, v17

    .line 395
    .line 396
    goto/16 :goto_1

    .line 397
    .line 398
    :cond_13
    move/from16 v17, v5

    .line 399
    .line 400
    move/from16 v22, v10

    .line 401
    .line 402
    iget-object v5, v0, Landroidx/fragment/app/A;->q:Ljava/util/ArrayList;

    .line 403
    .line 404
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 405
    .line 406
    .line 407
    if-nez v17, :cond_16

    .line 408
    .line 409
    iget v5, v0, Landroidx/fragment/app/A;->o:I

    .line 410
    .line 411
    const/4 v9, 0x1

    .line 412
    if-lt v5, v9, :cond_16

    .line 413
    .line 414
    move v5, v3

    .line 415
    :goto_10
    if-ge v5, v4, :cond_16

    .line 416
    .line 417
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    check-cast v6, Lׅ/cc;

    .line 422
    .line 423
    iget-object v6, v6, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 424
    .line 425
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 426
    .line 427
    .line 428
    move-result v8

    .line 429
    const/4 v9, 0x0

    .line 430
    :cond_14
    :goto_11
    if-ge v9, v8, :cond_15

    .line 431
    .line 432
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v10

    .line 436
    add-int/lit8 v9, v9, 0x1

    .line 437
    .line 438
    check-cast v10, Lׅ/l80;

    .line 439
    .line 440
    iget-object v10, v10, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 441
    .line 442
    if-eqz v10, :cond_14

    .line 443
    .line 444
    iget-object v11, v10, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 445
    .line 446
    if-eqz v11, :cond_14

    .line 447
    .line 448
    invoke-virtual {v0, v10}, Landroidx/fragment/app/A;->X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 449
    .line 450
    .line 451
    move-result-object v10

    .line 452
    invoke-virtual {v7, v10}, Lׅ/s11;->C(Landroidx/fragment/app/х;)V

    .line 453
    .line 454
    .line 455
    goto :goto_11

    .line 456
    :cond_15
    add-int/lit8 v5, v5, 0x1

    .line 457
    .line 458
    goto :goto_10

    .line 459
    :cond_16
    move v5, v3

    .line 460
    :goto_12
    const/4 v6, -0x1

    .line 461
    if-ge v5, v4, :cond_23

    .line 462
    .line 463
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v7

    .line 467
    check-cast v7, Lׅ/cc;

    .line 468
    .line 469
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v8

    .line 473
    check-cast v8, Ljava/lang/Boolean;

    .line 474
    .line 475
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 476
    .line 477
    .line 478
    move-result v8

    .line 479
    const-string v9, "Unknown cmd: "

    .line 480
    .line 481
    if-eqz v8, :cond_1f

    .line 482
    .line 483
    invoke-virtual {v7, v6}, Lׅ/cc;->х(I)V

    .line 484
    .line 485
    .line 486
    iget-object v6, v7, Lׅ/cc;->p:Landroidx/fragment/app/A;

    .line 487
    .line 488
    iget-object v8, v7, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 489
    .line 490
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 491
    .line 492
    .line 493
    move-result v10

    .line 494
    const/4 v11, 0x1

    .line 495
    sub-int/2addr v10, v11

    .line 496
    :goto_13
    if-ltz v10, :cond_1e

    .line 497
    .line 498
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v12

    .line 502
    check-cast v12, Lׅ/l80;

    .line 503
    .line 504
    iget-object v13, v12, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 505
    .line 506
    if-eqz v13, :cond_1d

    .line 507
    .line 508
    iget-object v14, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 509
    .line 510
    if-nez v14, :cond_17

    .line 511
    .line 512
    goto :goto_14

    .line 513
    :cond_17
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 514
    .line 515
    .line 516
    move-result-object v14

    .line 517
    iput-boolean v11, v14, Lׅ/l70;->В:Z

    .line 518
    .line 519
    :goto_14
    iget v11, v7, Lׅ/m80;->Х:I

    .line 520
    .line 521
    const/16 v14, 0x2002

    .line 522
    .line 523
    const/16 v15, 0x1001

    .line 524
    .line 525
    if-eq v11, v15, :cond_1b

    .line 526
    .line 527
    if-eq v11, v14, :cond_1a

    .line 528
    .line 529
    const/16 v14, 0x1004

    .line 530
    .line 531
    const/16 v15, 0x2005

    .line 532
    .line 533
    if-eq v11, v15, :cond_1b

    .line 534
    .line 535
    const/16 v15, 0x1003

    .line 536
    .line 537
    if-eq v11, v15, :cond_19

    .line 538
    .line 539
    if-eq v11, v14, :cond_18

    .line 540
    .line 541
    const/4 v14, 0x0

    .line 542
    goto :goto_15

    .line 543
    :cond_18
    const/16 v14, 0x2005

    .line 544
    .line 545
    goto :goto_15

    .line 546
    :cond_19
    const/16 v14, 0x1003

    .line 547
    .line 548
    goto :goto_15

    .line 549
    :cond_1a
    const/16 v14, 0x1001

    .line 550
    .line 551
    :cond_1b
    :goto_15
    iget-object v11, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 552
    .line 553
    if-nez v11, :cond_1c

    .line 554
    .line 555
    if-nez v14, :cond_1c

    .line 556
    .line 557
    goto :goto_16

    .line 558
    :cond_1c
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 559
    .line 560
    .line 561
    iget-object v11, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 562
    .line 563
    iput v14, v11, Lׅ/l70;->Х:I

    .line 564
    .line 565
    :goto_16
    iget-object v11, v7, Lׅ/m80;->Р:Ljava/util/ArrayList;

    .line 566
    .line 567
    iget-object v14, v7, Lׅ/m80;->H:Ljava/util/ArrayList;

    .line 568
    .line 569
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 570
    .line 571
    .line 572
    iget-object v15, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 573
    .line 574
    iput-object v11, v15, Lׅ/l70;->X:Ljava/util/ArrayList;

    .line 575
    .line 576
    iput-object v14, v15, Lׅ/l70;->x:Ljava/util/ArrayList;

    .line 577
    .line 578
    :cond_1d
    iget v11, v12, Lׅ/l80;->В:I

    .line 579
    .line 580
    packed-switch v11, :pswitch_data_1

    .line 581
    .line 582
    .line 583
    :pswitch_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 584
    .line 585
    new-instance v2, Ljava/lang/StringBuilder;

    .line 586
    .line 587
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    iget v3, v12, Lׅ/l80;->В:I

    .line 591
    .line 592
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v2

    .line 599
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    throw v1

    .line 603
    :pswitch_6
    iget-object v11, v13, Landroidx/fragment/app/B;->l1:Lׅ/jk0;

    .line 604
    .line 605
    iput-object v11, v12, Lׅ/l80;->y:Lׅ/jk0;

    .line 606
    .line 607
    iget-object v11, v12, Lׅ/l80;->x:Lׅ/jk0;

    .line 608
    .line 609
    invoke-virtual {v6, v13, v11}, Landroidx/fragment/app/A;->L(Landroidx/fragment/app/B;Lׅ/jk0;)V

    .line 610
    .line 611
    .line 612
    :goto_17
    const/4 v11, 0x1

    .line 613
    goto/16 :goto_18

    .line 614
    .line 615
    :pswitch_7
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->M(Landroidx/fragment/app/B;)V

    .line 616
    .line 617
    .line 618
    goto :goto_17

    .line 619
    :pswitch_8
    const/4 v11, 0x0

    .line 620
    invoke-virtual {v6, v11}, Landroidx/fragment/app/A;->M(Landroidx/fragment/app/B;)V

    .line 621
    .line 622
    .line 623
    goto :goto_17

    .line 624
    :pswitch_9
    iget v11, v12, Lׅ/l80;->A:I

    .line 625
    .line 626
    iget v14, v12, Lׅ/l80;->х:I

    .line 627
    .line 628
    iget v15, v12, Lׅ/l80;->Х:I

    .line 629
    .line 630
    iget v12, v12, Lׅ/l80;->X:I

    .line 631
    .line 632
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 633
    .line 634
    .line 635
    const/4 v11, 0x1

    .line 636
    invoke-virtual {v6, v13, v11}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->x(Landroidx/fragment/app/B;)V

    .line 640
    .line 641
    .line 642
    goto :goto_17

    .line 643
    :pswitch_a
    iget v11, v12, Lׅ/l80;->A:I

    .line 644
    .line 645
    iget v14, v12, Lׅ/l80;->х:I

    .line 646
    .line 647
    iget v15, v12, Lׅ/l80;->Х:I

    .line 648
    .line 649
    iget v12, v12, Lׅ/l80;->X:I

    .line 650
    .line 651
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->А(Landroidx/fragment/app/B;)V

    .line 655
    .line 656
    .line 657
    goto :goto_17

    .line 658
    :pswitch_b
    iget v11, v12, Lׅ/l80;->A:I

    .line 659
    .line 660
    iget v14, v12, Lׅ/l80;->х:I

    .line 661
    .line 662
    iget v15, v12, Lׅ/l80;->Х:I

    .line 663
    .line 664
    iget v12, v12, Lׅ/l80;->X:I

    .line 665
    .line 666
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 667
    .line 668
    .line 669
    const/4 v11, 0x1

    .line 670
    invoke-virtual {v6, v13, v11}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->k(Landroidx/fragment/app/B;)V

    .line 674
    .line 675
    .line 676
    goto :goto_17

    .line 677
    :pswitch_c
    iget v11, v12, Lׅ/l80;->A:I

    .line 678
    .line 679
    iget v14, v12, Lׅ/l80;->х:I

    .line 680
    .line 681
    iget v15, v12, Lׅ/l80;->Х:I

    .line 682
    .line 683
    iget v12, v12, Lׅ/l80;->X:I

    .line 684
    .line 685
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 689
    .line 690
    .line 691
    invoke-static {v13}, Landroidx/fragment/app/A;->Q(Landroidx/fragment/app/B;)V

    .line 692
    .line 693
    .line 694
    goto :goto_17

    .line 695
    :pswitch_d
    iget v11, v12, Lׅ/l80;->A:I

    .line 696
    .line 697
    iget v14, v12, Lׅ/l80;->х:I

    .line 698
    .line 699
    iget v15, v12, Lׅ/l80;->Х:I

    .line 700
    .line 701
    iget v12, v12, Lׅ/l80;->X:I

    .line 702
    .line 703
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 704
    .line 705
    .line 706
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->В(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 707
    .line 708
    .line 709
    goto :goto_17

    .line 710
    :pswitch_e
    iget v11, v12, Lׅ/l80;->A:I

    .line 711
    .line 712
    iget v14, v12, Lׅ/l80;->х:I

    .line 713
    .line 714
    iget v15, v12, Lׅ/l80;->Х:I

    .line 715
    .line 716
    iget v12, v12, Lׅ/l80;->X:I

    .line 717
    .line 718
    invoke-virtual {v13, v11, v14, v15, v12}, Landroidx/fragment/app/B;->K(IIII)V

    .line 719
    .line 720
    .line 721
    const/4 v11, 0x1

    .line 722
    invoke-virtual {v6, v13, v11}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->D(Landroidx/fragment/app/B;)V

    .line 726
    .line 727
    .line 728
    :goto_18
    add-int/lit8 v10, v10, -0x1

    .line 729
    .line 730
    goto/16 :goto_13

    .line 731
    .line 732
    :cond_1e
    move/from16 v16, v5

    .line 733
    .line 734
    const/4 v15, 0x0

    .line 735
    goto/16 :goto_1f

    .line 736
    .line 737
    :cond_1f
    const/4 v11, 0x1

    .line 738
    invoke-virtual {v7, v11}, Lׅ/cc;->х(I)V

    .line 739
    .line 740
    .line 741
    iget-object v6, v7, Lׅ/cc;->p:Landroidx/fragment/app/A;

    .line 742
    .line 743
    iget-object v8, v7, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 744
    .line 745
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 746
    .line 747
    .line 748
    move-result v10

    .line 749
    const/4 v12, 0x0

    .line 750
    :goto_19
    if-ge v12, v10, :cond_1e

    .line 751
    .line 752
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v11

    .line 756
    check-cast v11, Lׅ/l80;

    .line 757
    .line 758
    iget-object v13, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 759
    .line 760
    if-eqz v13, :cond_22

    .line 761
    .line 762
    iget-object v14, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 763
    .line 764
    if-nez v14, :cond_20

    .line 765
    .line 766
    goto :goto_1a

    .line 767
    :cond_20
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 768
    .line 769
    .line 770
    move-result-object v14

    .line 771
    const/4 v15, 0x0

    .line 772
    iput-boolean v15, v14, Lׅ/l70;->В:Z

    .line 773
    .line 774
    :goto_1a
    iget v14, v7, Lׅ/m80;->Х:I

    .line 775
    .line 776
    iget-object v15, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 777
    .line 778
    if-nez v15, :cond_21

    .line 779
    .line 780
    if-nez v14, :cond_21

    .line 781
    .line 782
    goto :goto_1b

    .line 783
    :cond_21
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 784
    .line 785
    .line 786
    iget-object v15, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 787
    .line 788
    iput v14, v15, Lׅ/l70;->Х:I

    .line 789
    .line 790
    :goto_1b
    iget-object v14, v7, Lׅ/m80;->H:Ljava/util/ArrayList;

    .line 791
    .line 792
    iget-object v15, v7, Lׅ/m80;->Р:Ljava/util/ArrayList;

    .line 793
    .line 794
    invoke-virtual {v13}, Landroidx/fragment/app/B;->А()Lׅ/l70;

    .line 795
    .line 796
    .line 797
    move/from16 v16, v5

    .line 798
    .line 799
    iget-object v5, v13, Landroidx/fragment/app/B;->f1:Lׅ/l70;

    .line 800
    .line 801
    iput-object v14, v5, Lׅ/l70;->X:Ljava/util/ArrayList;

    .line 802
    .line 803
    iput-object v15, v5, Lׅ/l70;->x:Ljava/util/ArrayList;

    .line 804
    .line 805
    goto :goto_1c

    .line 806
    :cond_22
    move/from16 v16, v5

    .line 807
    .line 808
    :goto_1c
    iget v5, v11, Lׅ/l80;->В:I

    .line 809
    .line 810
    packed-switch v5, :pswitch_data_2

    .line 811
    .line 812
    .line 813
    :pswitch_f
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 814
    .line 815
    new-instance v2, Ljava/lang/StringBuilder;

    .line 816
    .line 817
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 818
    .line 819
    .line 820
    iget v3, v11, Lׅ/l80;->В:I

    .line 821
    .line 822
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 823
    .line 824
    .line 825
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v2

    .line 829
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    throw v1

    .line 833
    :pswitch_10
    iget-object v5, v13, Landroidx/fragment/app/B;->l1:Lׅ/jk0;

    .line 834
    .line 835
    iput-object v5, v11, Lׅ/l80;->x:Lׅ/jk0;

    .line 836
    .line 837
    iget-object v5, v11, Lׅ/l80;->y:Lׅ/jk0;

    .line 838
    .line 839
    invoke-virtual {v6, v13, v5}, Landroidx/fragment/app/A;->L(Landroidx/fragment/app/B;Lׅ/jk0;)V

    .line 840
    .line 841
    .line 842
    :goto_1d
    const/4 v15, 0x0

    .line 843
    goto :goto_1e

    .line 844
    :pswitch_11
    const/4 v11, 0x0

    .line 845
    invoke-virtual {v6, v11}, Landroidx/fragment/app/A;->M(Landroidx/fragment/app/B;)V

    .line 846
    .line 847
    .line 848
    goto :goto_1d

    .line 849
    :pswitch_12
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->M(Landroidx/fragment/app/B;)V

    .line 850
    .line 851
    .line 852
    goto :goto_1d

    .line 853
    :pswitch_13
    iget v5, v11, Lׅ/l80;->A:I

    .line 854
    .line 855
    iget v14, v11, Lׅ/l80;->х:I

    .line 856
    .line 857
    iget v15, v11, Lׅ/l80;->Х:I

    .line 858
    .line 859
    iget v11, v11, Lׅ/l80;->X:I

    .line 860
    .line 861
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 862
    .line 863
    .line 864
    const/4 v15, 0x0

    .line 865
    invoke-virtual {v6, v13, v15}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 866
    .line 867
    .line 868
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->А(Landroidx/fragment/app/B;)V

    .line 869
    .line 870
    .line 871
    goto :goto_1d

    .line 872
    :pswitch_14
    iget v5, v11, Lׅ/l80;->A:I

    .line 873
    .line 874
    iget v14, v11, Lׅ/l80;->х:I

    .line 875
    .line 876
    iget v15, v11, Lׅ/l80;->Х:I

    .line 877
    .line 878
    iget v11, v11, Lׅ/l80;->X:I

    .line 879
    .line 880
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 881
    .line 882
    .line 883
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->x(Landroidx/fragment/app/B;)V

    .line 884
    .line 885
    .line 886
    goto :goto_1d

    .line 887
    :pswitch_15
    iget v5, v11, Lׅ/l80;->A:I

    .line 888
    .line 889
    iget v14, v11, Lׅ/l80;->х:I

    .line 890
    .line 891
    iget v15, v11, Lׅ/l80;->Х:I

    .line 892
    .line 893
    iget v11, v11, Lׅ/l80;->X:I

    .line 894
    .line 895
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 896
    .line 897
    .line 898
    const/4 v15, 0x0

    .line 899
    invoke-virtual {v6, v13, v15}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 900
    .line 901
    .line 902
    invoke-static {v13}, Landroidx/fragment/app/A;->Q(Landroidx/fragment/app/B;)V

    .line 903
    .line 904
    .line 905
    goto :goto_1d

    .line 906
    :pswitch_16
    iget v5, v11, Lׅ/l80;->A:I

    .line 907
    .line 908
    iget v14, v11, Lׅ/l80;->х:I

    .line 909
    .line 910
    iget v15, v11, Lׅ/l80;->Х:I

    .line 911
    .line 912
    iget v11, v11, Lׅ/l80;->X:I

    .line 913
    .line 914
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->k(Landroidx/fragment/app/B;)V

    .line 918
    .line 919
    .line 920
    goto :goto_1d

    .line 921
    :pswitch_17
    iget v5, v11, Lׅ/l80;->A:I

    .line 922
    .line 923
    iget v14, v11, Lׅ/l80;->х:I

    .line 924
    .line 925
    iget v15, v11, Lׅ/l80;->Х:I

    .line 926
    .line 927
    iget v11, v11, Lׅ/l80;->X:I

    .line 928
    .line 929
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 930
    .line 931
    .line 932
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->D(Landroidx/fragment/app/B;)V

    .line 933
    .line 934
    .line 935
    goto :goto_1d

    .line 936
    :pswitch_18
    iget v5, v11, Lׅ/l80;->A:I

    .line 937
    .line 938
    iget v14, v11, Lׅ/l80;->х:I

    .line 939
    .line 940
    iget v15, v11, Lׅ/l80;->Х:I

    .line 941
    .line 942
    iget v11, v11, Lׅ/l80;->X:I

    .line 943
    .line 944
    invoke-virtual {v13, v5, v14, v15, v11}, Landroidx/fragment/app/B;->K(IIII)V

    .line 945
    .line 946
    .line 947
    const/4 v15, 0x0

    .line 948
    invoke-virtual {v6, v13, v15}, Landroidx/fragment/app/A;->J(Landroidx/fragment/app/B;Z)V

    .line 949
    .line 950
    .line 951
    invoke-virtual {v6, v13}, Landroidx/fragment/app/A;->В(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 952
    .line 953
    .line 954
    :goto_1e
    add-int/lit8 v12, v12, 0x1

    .line 955
    .line 956
    move/from16 v5, v16

    .line 957
    .line 958
    goto/16 :goto_19

    .line 959
    .line 960
    :goto_1f
    add-int/lit8 v5, v16, 0x1

    .line 961
    .line 962
    goto/16 :goto_12

    .line 963
    .line 964
    :cond_23
    const/4 v15, 0x0

    .line 965
    add-int/lit8 v5, v4, -0x1

    .line 966
    .line 967
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    move-result-object v5

    .line 971
    check-cast v5, Ljava/lang/Boolean;

    .line 972
    .line 973
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 974
    .line 975
    .line 976
    move-result v5

    .line 977
    iget-object v7, v0, Landroidx/fragment/app/A;->H:Ljava/util/ArrayList;

    .line 978
    .line 979
    if-eqz v22, :cond_28

    .line 980
    .line 981
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 982
    .line 983
    .line 984
    move-result v8

    .line 985
    if-nez v8, :cond_28

    .line 986
    .line 987
    new-instance v8, Ljava/util/LinkedHashSet;

    .line 988
    .line 989
    invoke-direct {v8}, Ljava/util/LinkedHashSet;-><init>()V

    .line 990
    .line 991
    .line 992
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 993
    .line 994
    .line 995
    move-result v9

    .line 996
    const/4 v12, 0x0

    .line 997
    :goto_20
    if-ge v12, v9, :cond_24

    .line 998
    .line 999
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v10

    .line 1003
    add-int/lit8 v12, v12, 0x1

    .line 1004
    .line 1005
    check-cast v10, Lׅ/cc;

    .line 1006
    .line 1007
    invoke-static {v10}, Landroidx/fragment/app/A;->g(Lׅ/cc;)Ljava/util/HashSet;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v10

    .line 1011
    invoke-interface {v8, v10}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 1012
    .line 1013
    .line 1014
    goto :goto_20

    .line 1015
    :cond_24
    iget-object v9, v0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 1016
    .line 1017
    if-nez v9, :cond_28

    .line 1018
    .line 1019
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1020
    .line 1021
    .line 1022
    move-result v9

    .line 1023
    const/4 v12, 0x0

    .line 1024
    :cond_25
    if-ge v12, v9, :cond_26

    .line 1025
    .line 1026
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v10

    .line 1030
    add-int/lit8 v12, v12, 0x1

    .line 1031
    .line 1032
    check-cast v10, Lׅ/z70;

    .line 1033
    .line 1034
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v11

    .line 1038
    :goto_21
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v13

    .line 1042
    if-eqz v13, :cond_25

    .line 1043
    .line 1044
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v13

    .line 1048
    check-cast v13, Landroidx/fragment/app/B;

    .line 1049
    .line 1050
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1051
    .line 1052
    .line 1053
    goto :goto_21

    .line 1054
    :cond_26
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1055
    .line 1056
    .line 1057
    move-result v9

    .line 1058
    const/4 v12, 0x0

    .line 1059
    :cond_27
    if-ge v12, v9, :cond_28

    .line 1060
    .line 1061
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v10

    .line 1065
    add-int/lit8 v12, v12, 0x1

    .line 1066
    .line 1067
    check-cast v10, Lׅ/z70;

    .line 1068
    .line 1069
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v11

    .line 1073
    :goto_22
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1074
    .line 1075
    .line 1076
    move-result v13

    .line 1077
    if-eqz v13, :cond_27

    .line 1078
    .line 1079
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v13

    .line 1083
    check-cast v13, Landroidx/fragment/app/B;

    .line 1084
    .line 1085
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1086
    .line 1087
    .line 1088
    goto :goto_22

    .line 1089
    :cond_28
    move v8, v3

    .line 1090
    :goto_23
    if-ge v8, v4, :cond_2d

    .line 1091
    .line 1092
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v9

    .line 1096
    check-cast v9, Lׅ/cc;

    .line 1097
    .line 1098
    if-eqz v5, :cond_2a

    .line 1099
    .line 1100
    iget-object v10, v9, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 1101
    .line 1102
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1103
    .line 1104
    .line 1105
    move-result v10

    .line 1106
    const/16 v18, 0x1

    .line 1107
    .line 1108
    add-int/lit8 v10, v10, -0x1

    .line 1109
    .line 1110
    :goto_24
    if-ltz v10, :cond_2c

    .line 1111
    .line 1112
    iget-object v11, v9, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 1113
    .line 1114
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v11

    .line 1118
    check-cast v11, Lׅ/l80;

    .line 1119
    .line 1120
    iget-object v11, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 1121
    .line 1122
    if-eqz v11, :cond_29

    .line 1123
    .line 1124
    invoke-virtual {v0, v11}, Landroidx/fragment/app/A;->X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v11

    .line 1128
    invoke-virtual {v11}, Landroidx/fragment/app/х;->К()V

    .line 1129
    .line 1130
    .line 1131
    :cond_29
    add-int/lit8 v10, v10, -0x1

    .line 1132
    .line 1133
    goto :goto_24

    .line 1134
    :cond_2a
    iget-object v9, v9, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 1135
    .line 1136
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1137
    .line 1138
    .line 1139
    move-result v10

    .line 1140
    const/4 v12, 0x0

    .line 1141
    :cond_2b
    :goto_25
    if-ge v12, v10, :cond_2c

    .line 1142
    .line 1143
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v11

    .line 1147
    add-int/lit8 v12, v12, 0x1

    .line 1148
    .line 1149
    check-cast v11, Lׅ/l80;

    .line 1150
    .line 1151
    iget-object v11, v11, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 1152
    .line 1153
    if-eqz v11, :cond_2b

    .line 1154
    .line 1155
    invoke-virtual {v0, v11}, Landroidx/fragment/app/A;->X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v11

    .line 1159
    invoke-virtual {v11}, Landroidx/fragment/app/х;->К()V

    .line 1160
    .line 1161
    .line 1162
    goto :goto_25

    .line 1163
    :cond_2c
    add-int/lit8 v8, v8, 0x1

    .line 1164
    .line 1165
    goto :goto_23

    .line 1166
    :cond_2d
    iget v8, v0, Landroidx/fragment/app/A;->o:I

    .line 1167
    .line 1168
    const/4 v11, 0x1

    .line 1169
    invoke-virtual {v0, v8, v11}, Landroidx/fragment/app/A;->r(IZ)V

    .line 1170
    .line 1171
    .line 1172
    invoke-virtual {v0, v1, v3, v4}, Landroidx/fragment/app/A;->Х(Ljava/util/ArrayList;II)Ljava/util/HashSet;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v8

    .line 1176
    invoke-virtual {v8}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v8

    .line 1180
    :goto_26
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 1181
    .line 1182
    .line 1183
    move-result v9

    .line 1184
    if-eqz v9, :cond_2e

    .line 1185
    .line 1186
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v9

    .line 1190
    check-cast v9, Lׅ/du;

    .line 1191
    .line 1192
    iput-boolean v5, v9, Lׅ/du;->х:Z

    .line 1193
    .line 1194
    invoke-virtual {v9}, Lׅ/du;->K()V

    .line 1195
    .line 1196
    .line 1197
    invoke-virtual {v9}, Lׅ/du;->х()V

    .line 1198
    .line 1199
    .line 1200
    goto :goto_26

    .line 1201
    :cond_2e
    :goto_27
    if-ge v3, v4, :cond_32

    .line 1202
    .line 1203
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v5

    .line 1207
    check-cast v5, Lׅ/cc;

    .line 1208
    .line 1209
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v8

    .line 1213
    check-cast v8, Ljava/lang/Boolean;

    .line 1214
    .line 1215
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1216
    .line 1217
    .line 1218
    move-result v8

    .line 1219
    if-eqz v8, :cond_2f

    .line 1220
    .line 1221
    iget v8, v5, Lׅ/cc;->O:I

    .line 1222
    .line 1223
    if-ltz v8, :cond_2f

    .line 1224
    .line 1225
    iput v6, v5, Lׅ/cc;->O:I

    .line 1226
    .line 1227
    :cond_2f
    iget-object v8, v5, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 1228
    .line 1229
    if-eqz v8, :cond_31

    .line 1230
    .line 1231
    const/4 v12, 0x0

    .line 1232
    :goto_28
    iget-object v8, v5, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 1233
    .line 1234
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1235
    .line 1236
    .line 1237
    move-result v8

    .line 1238
    if-ge v12, v8, :cond_30

    .line 1239
    .line 1240
    iget-object v8, v5, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 1241
    .line 1242
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v8

    .line 1246
    check-cast v8, Ljava/lang/Runnable;

    .line 1247
    .line 1248
    invoke-interface {v8}, Ljava/lang/Runnable;->run()V

    .line 1249
    .line 1250
    .line 1251
    add-int/lit8 v12, v12, 0x1

    .line 1252
    .line 1253
    goto :goto_28

    .line 1254
    :cond_30
    const/4 v11, 0x0

    .line 1255
    iput-object v11, v5, Lׅ/m80;->р:Ljava/util/ArrayList;

    .line 1256
    .line 1257
    goto :goto_29

    .line 1258
    :cond_31
    const/4 v11, 0x0

    .line 1259
    :goto_29
    add-int/lit8 v3, v3, 0x1

    .line 1260
    .line 1261
    goto :goto_27

    .line 1262
    :cond_32
    if-eqz v22, :cond_33

    .line 1263
    .line 1264
    const/4 v8, 0x0

    .line 1265
    :goto_2a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1266
    .line 1267
    .line 1268
    move-result v1

    .line 1269
    if-ge v8, v1, :cond_33

    .line 1270
    .line 1271
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v1

    .line 1275
    check-cast v1, Lׅ/z70;

    .line 1276
    .line 1277
    invoke-interface {v1}, Lׅ/z70;->onBackStackChanged()V

    .line 1278
    .line 1279
    .line 1280
    add-int/lit8 v8, v8, 0x1

    .line 1281
    .line 1282
    goto :goto_2a

    .line 1283
    :cond_33
    return-void

    .line 1284
    nop

    .line 1285
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_e
        :pswitch_5
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_18
        :pswitch_f
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch
.end method

.method public final c(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/A;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean p1, p0, Landroidx/fragment/app/A;->k:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "FragmentManager has been destroyed"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "FragmentManager has not been attached to a host."

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 34
    .line 35
    iget-object v1, v1, Lׅ/o70;->g:Landroid/os/Handler;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-ne v0, v1, :cond_5

    .line 42
    .line 43
    if-nez p1, :cond_3

    .line 44
    .line 45
    iget-boolean p1, p0, Landroidx/fragment/app/A;->i:Z

    .line 46
    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    iget-boolean p1, p0, Landroidx/fragment/app/A;->j:Z

    .line 50
    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v0, "Can not perform this action after onSaveInstanceState"

    .line 57
    .line 58
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 63
    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    new-instance p1, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 72
    .line 73
    new-instance p1, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 79
    .line 80
    :cond_4
    return-void

    .line 81
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-string v0, "Must be called from main thread of fragment host"

    .line 84
    .line 85
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1

    .line 89
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    const-string v0, "FragmentManager is already executing transactions"

    .line 92
    .line 93
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p1
.end method

.method public final d(I)Landroidx/fragment/app/B;
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    add-int/lit8 v2, v2, -0x1

    .line 12
    .line 13
    :goto_0
    if-ltz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/fragment/app/B;

    .line 20
    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    iget v4, v3, Landroidx/fragment/app/B;->R0:I

    .line 24
    .line 25
    if-ne v4, p1, :cond_0

    .line 26
    .line 27
    return-object v3

    .line 28
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroidx/fragment/app/х;

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    iget-object v1, v1, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 58
    .line 59
    iget v2, v1, Landroidx/fragment/app/B;->R0:I

    .line 60
    .line 61
    if-ne v2, p1, :cond_2

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public final e(Ljava/lang/String;)Landroidx/fragment/app/B;
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/lit8 v2, v2, -0x1

    .line 14
    .line 15
    :goto_0
    if-ltz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/fragment/app/B;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-object v4, v3, Landroidx/fragment/app/B;->T0:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    return-object v3

    .line 34
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    if-eqz p1, :cond_3

    .line 38
    .line 39
    iget-object v0, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Landroidx/fragment/app/х;

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    iget-object v1, v1, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 66
    .line 67
    iget-object v2, v1, Landroidx/fragment/app/B;->T0:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_2

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_3
    const/4 p1, 0x0

    .line 77
    return-object p1
.end method

.method public final f()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/A;->х()Ljava/util/HashSet;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lׅ/du;

    .line 20
    .line 21
    iget-boolean v2, v1, Lׅ/du;->Х:Z

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-static {v2}, Landroidx/fragment/app/A;->l(I)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    const-string v2, "FragmentManager"

    .line 33
    .line 34
    const-string v3, "SpecialEffectsController: Forcing postponed operations"

    .line 35
    .line 36
    invoke-static {v2, v3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    :cond_1
    const/4 v2, 0x0

    .line 40
    iput-boolean v2, v1, Lׅ/du;->Х:Z

    .line 41
    .line 42
    invoke-virtual {v1}, Lׅ/du;->х()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return-void
.end method

.method public final h(Landroidx/fragment/app/B;)Landroid/view/ViewGroup;
    .locals 1

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget v0, p1, Landroidx/fragment/app/B;->S0:I

    .line 7
    .line 8
    if-gtz v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/A;->С:Lׅ/qq0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/qq0;->J()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Landroidx/fragment/app/A;->С:Lׅ/qq0;

    .line 20
    .line 21
    iget p1, p1, Landroidx/fragment/app/B;->S0:I

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lׅ/qq0;->I(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    check-cast p1, Landroid/view/ViewGroup;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 35
    return-object p1
.end method

.method public final i()Lׅ/x70;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/A;->i()Lׅ/x70;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->a:Lׅ/x70;

    .line 13
    .line 14
    return-object v0
.end method

.method public final j()Lׅ/ec0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/A;->j()Lׅ/ec0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->b:Lׅ/ec0;

    .line 13
    .line 14
    return-object v0
.end method

.method public final k(Landroidx/fragment/app/B;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v1, "hide: "

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "FragmentManager"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-boolean v0, p1, Landroidx/fragment/app/B;->U0:Z

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p1, Landroidx/fragment/app/B;->U0:Z

    .line 33
    .line 34
    iget-boolean v1, p1, Landroidx/fragment/app/B;->i1:Z

    .line 35
    .line 36
    xor-int/2addr v0, v1

    .line 37
    iput-boolean v0, p1, Landroidx/fragment/app/B;->i1:Z

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->N(Landroidx/fragment/app/B;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final n()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/fragment/app/B;->isAdded()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/B;->getParentFragmentManager()Landroidx/fragment/app/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/fragment/app/A;->n()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method

.method public final o(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, "    "

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 8
    .line 9
    iget-object v2, v1, Lׅ/s11;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ljava/util/ArrayList;

    .line 12
    .line 13
    const-string v3, "    "

    .line 14
    .line 15
    invoke-static {p1, v3}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iget-object v1, v1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v4, "Active Fragments:"

    .line 33
    .line 34
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Landroidx/fragment/app/х;

    .line 56
    .line 57
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    iget-object v4, v4, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 63
    .line 64
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v3, p2, p3, p4}, Landroidx/fragment/app/B;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const-string v4, "null"

    .line 72
    .line 73
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    const/4 p4, 0x0

    .line 82
    if-lez p2, :cond_2

    .line 83
    .line 84
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string v1, "Added Fragments:"

    .line 88
    .line 89
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    :goto_1
    if-ge v1, p2, :cond_2

    .line 94
    .line 95
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Landroidx/fragment/app/B;

    .line 100
    .line 101
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v4, "  #"

    .line 105
    .line 106
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    .line 110
    .line 111
    .line 112
    const-string v4, ": "

    .line 113
    .line 114
    invoke-virtual {p3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3}, Landroidx/fragment/app/B;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    add-int/lit8 v1, v1, 0x1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_2
    iget-object p2, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 128
    .line 129
    if-eqz p2, :cond_3

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-lez p2, :cond_3

    .line 136
    .line 137
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v1, "Fragments Created Menus:"

    .line 141
    .line 142
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const/4 v1, 0x0

    .line 146
    :goto_2
    if-ge v1, p2, :cond_3

    .line 147
    .line 148
    iget-object v2, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, Landroidx/fragment/app/B;

    .line 155
    .line 156
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    const-string v3, "  #"

    .line 160
    .line 161
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    .line 165
    .line 166
    .line 167
    const-string v3, ": "

    .line 168
    .line 169
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2}, Landroidx/fragment/app/B;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    add-int/lit8 v1, v1, 0x1

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_3
    iget-object p2, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 185
    .line 186
    .line 187
    move-result p2

    .line 188
    if-lez p2, :cond_4

    .line 189
    .line 190
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    const-string v1, "Back Stack:"

    .line 194
    .line 195
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const/4 v1, 0x0

    .line 199
    :goto_3
    if-ge v1, p2, :cond_4

    .line 200
    .line 201
    iget-object v2, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Lׅ/cc;

    .line 208
    .line 209
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    const-string v3, "  #"

    .line 213
    .line 214
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(I)V

    .line 218
    .line 219
    .line 220
    const-string v3, ": "

    .line 221
    .line 222
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2}, Lׅ/cc;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-virtual {p3, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    const/4 v3, 0x1

    .line 233
    invoke-virtual {v2, v0, p3, v3}, Lׅ/cc;->y(Ljava/lang/String;Ljava/io/PrintWriter;Z)V

    .line 234
    .line 235
    .line 236
    add-int/lit8 v1, v1, 0x1

    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_4
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    new-instance p2, Ljava/lang/StringBuilder;

    .line 243
    .line 244
    const-string v0, "Back Stack Index: "

    .line 245
    .line 246
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, Landroidx/fragment/app/A;->К:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    iget-object p2, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 266
    .line 267
    monitor-enter p2

    .line 268
    :try_start_0
    iget-object v0, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-lez v0, :cond_5

    .line 275
    .line 276
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    const-string v1, "Pending Actions:"

    .line 280
    .line 281
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    :goto_4
    if-ge p4, v0, :cond_5

    .line 285
    .line 286
    iget-object v1, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 287
    .line 288
    invoke-virtual {v1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    check-cast v1, Lׅ/a80;

    .line 293
    .line 294
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    const-string v2, "  #"

    .line 298
    .line 299
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p3, p4}, Ljava/io/PrintWriter;->print(I)V

    .line 303
    .line 304
    .line 305
    const-string v2, ": "

    .line 306
    .line 307
    invoke-virtual {p3, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    add-int/lit8 p4, p4, 0x1

    .line 314
    .line 315
    goto :goto_4

    .line 316
    :catchall_0
    move-exception p1

    .line 317
    goto :goto_5

    .line 318
    :cond_5
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 319
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    const-string p2, "FragmentManager misc state:"

    .line 323
    .line 324
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    const-string p2, "  mHost="

    .line 331
    .line 332
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    iget-object p2, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 336
    .line 337
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    const-string p2, "  mContainer="

    .line 344
    .line 345
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    iget-object p2, p0, Landroidx/fragment/app/A;->С:Lׅ/qq0;

    .line 349
    .line 350
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    iget-object p2, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 354
    .line 355
    if-eqz p2, :cond_6

    .line 356
    .line 357
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    const-string p2, "  mParent="

    .line 361
    .line 362
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    iget-object p2, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 366
    .line 367
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    :cond_6
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    const-string p2, "  mCurState="

    .line 374
    .line 375
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    iget p2, p0, Landroidx/fragment/app/A;->o:I

    .line 379
    .line 380
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(I)V

    .line 381
    .line 382
    .line 383
    const-string p2, " mStateSaved="

    .line 384
    .line 385
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    iget-boolean p2, p0, Landroidx/fragment/app/A;->i:Z

    .line 389
    .line 390
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 391
    .line 392
    .line 393
    const-string p2, " mStopped="

    .line 394
    .line 395
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    iget-boolean p2, p0, Landroidx/fragment/app/A;->j:Z

    .line 399
    .line 400
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Z)V

    .line 401
    .line 402
    .line 403
    const-string p2, " mDestroyed="

    .line 404
    .line 405
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    iget-boolean p2, p0, Landroidx/fragment/app/A;->k:Z

    .line 409
    .line 410
    invoke-virtual {p3, p2}, Ljava/io/PrintWriter;->println(Z)V

    .line 411
    .line 412
    .line 413
    iget-boolean p2, p0, Landroidx/fragment/app/A;->h:Z

    .line 414
    .line 415
    if-eqz p2, :cond_7

    .line 416
    .line 417
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    const-string p1, "  mNeedMenuInvalidate="

    .line 421
    .line 422
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    iget-boolean p1, p0, Landroidx/fragment/app/A;->h:Z

    .line 426
    .line 427
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->println(Z)V

    .line 428
    .line 429
    .line 430
    :cond_7
    return-void

    .line 431
    :goto_5
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 432
    throw p1
.end method

.method public final p(Landroidx/fragment/app/B;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/s11;->y(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Landroidx/fragment/app/B;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Landroidx/fragment/app/A;->q(Landroidx/fragment/app/B;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget-object v1, p1, Landroidx/fragment/app/B;->D0:Ljava/lang/Boolean;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eq v1, v0, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p1, Landroidx/fragment/app/B;->D0:Ljava/lang/Boolean;

    .line 41
    .line 42
    iget-object p1, p1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroidx/fragment/app/A;->T()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p1, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroidx/fragment/app/A;->p(Landroidx/fragment/app/B;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final r(IZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string p2, "No activity"

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1

    .line 17
    :cond_1
    :goto_0
    if-nez p2, :cond_2

    .line 18
    .line 19
    iget p2, p0, Landroidx/fragment/app/A;->o:I

    .line 20
    .line 21
    if-ne p1, p2, :cond_2

    .line 22
    .line 23
    goto :goto_3

    .line 24
    :cond_2
    iput p1, p0, Landroidx/fragment/app/A;->o:I

    .line 25
    .line 26
    iget-object p1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 27
    .line 28
    iget-object p2, p1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p2, Ljava/util/HashMap;

    .line 31
    .line 32
    iget-object v0, p1, Lׅ/s11;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    :cond_3
    :goto_1
    if-ge v3, v1, :cond_4

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    check-cast v4, Landroidx/fragment/app/B;

    .line 51
    .line 52
    iget-object v4, v4, Landroidx/fragment/app/B;->с:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Landroidx/fragment/app/х;

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-virtual {v4}, Landroidx/fragment/app/х;->К()V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    :cond_5
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroidx/fragment/app/х;

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    invoke-virtual {v0}, Landroidx/fragment/app/х;->К()V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 92
    .line 93
    iget-boolean v3, v1, Landroidx/fragment/app/B;->F0:Z

    .line 94
    .line 95
    if-eqz v3, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1}, Landroidx/fragment/app/B;->x()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_5

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Lׅ/s11;->С(Landroidx/fragment/app/х;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/A;->R()V

    .line 108
    .line 109
    .line 110
    iget-boolean p1, p0, Landroidx/fragment/app/A;->h:Z

    .line 111
    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    iget-object p1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 115
    .line 116
    if-eqz p1, :cond_7

    .line 117
    .line 118
    iget p2, p0, Landroidx/fragment/app/A;->o:I

    .line 119
    .line 120
    const/4 v0, 0x7

    .line 121
    if-ne p2, v0, :cond_7

    .line 122
    .line 123
    iget-object p1, p1, Lׅ/o70;->i:Lׅ/p70;

    .line 124
    .line 125
    invoke-virtual {p1}, Lׅ/ao;->invalidateMenu()V

    .line 126
    .line 127
    .line 128
    iput-boolean v2, p0, Landroidx/fragment/app/A;->h:Z

    .line 129
    .line 130
    :cond_7
    :goto_3
    return-void
.end method

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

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
    iput-boolean v0, p0, Landroidx/fragment/app/A;->i:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Landroidx/fragment/app/A;->j:Z

    .line 10
    .line 11
    iget-object v1, p0, Landroidx/fragment/app/A;->r:Lׅ/f80;

    .line 12
    .line 13
    iput-boolean v0, v1, Lׅ/f80;->X:Z

    .line 14
    .line 15
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroidx/fragment/app/B;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 40
    .line 41
    invoke-virtual {v1}, Landroidx/fragment/app/A;->s()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    :goto_1
    return-void
.end method

.method public final t(Landroidx/fragment/app/х;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/fragment/app/B;->d1:Z

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-boolean v1, p0, Landroidx/fragment/app/A;->B:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Landroidx/fragment/app/A;->l:Z

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    iput-boolean v1, v0, Landroidx/fragment/app/B;->d1:Z

    .line 17
    .line 18
    invoke-virtual {p1}, Landroidx/fragment/app/х;->К()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "FragmentManager{"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, " in "

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 30
    .line 31
    const-string v2, "}"

    .line 32
    .line 33
    const-string v3, "{"

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Landroidx/fragment/app/A;->c:Landroidx/fragment/app/B;

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 87
    .line 88
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    const-string v1, "null"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    :goto_0
    const-string v1, "}}"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0
.end method

.method public final u()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/b80;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, v1, v2}, Lׅ/b80;-><init>(Landroidx/fragment/app/A;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0, v2}, Landroidx/fragment/app/A;->С(Lׅ/a80;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final v()Z
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/A;->w(II)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final w(II)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/fragment/app/A;->с(Z)Z

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v1}, Landroidx/fragment/app/A;->c(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Landroidx/fragment/app/A;->с:Landroidx/fragment/app/B;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    if-gez p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Landroidx/fragment/app/B;->getChildFragmentManager()Landroidx/fragment/app/A;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroidx/fragment/app/A;->v()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    iget-object v2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-object v3, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {p0, v2, v3, p1, p2}, Landroidx/fragment/app/A;->z(Ljava/util/ArrayList;Ljava/util/ArrayList;II)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iput-boolean v1, p0, Landroidx/fragment/app/A;->B:Z

    .line 37
    .line 38
    :try_start_0
    iget-object p2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 39
    .line 40
    iget-object v1, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {p0, p2, v1}, Landroidx/fragment/app/A;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/A;->T()V

    .line 55
    .line 56
    .line 57
    iget-boolean p2, p0, Landroidx/fragment/app/A;->l:Z

    .line 58
    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    iput-boolean v0, p0, Landroidx/fragment/app/A;->l:Z

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/A;->R()V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object p2, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 67
    .line 68
    iget-object p2, p2, Lׅ/s11;->X:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p2, Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {p2, v0}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    return p1
.end method

.method public final x(Landroidx/fragment/app/B;)V
    .locals 4

    .line 1
    const-string v0, "FragmentManager"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v3, "detach: "

    .line 13
    .line 14
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v0, v2}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-boolean v2, p1, Landroidx/fragment/app/B;->V0:Z

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    iput-boolean v2, p1, Landroidx/fragment/app/B;->V0:Z

    .line 33
    .line 34
    iget-boolean v3, p1, Landroidx/fragment/app/B;->E0:Z

    .line 35
    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    invoke-static {v1}, Landroidx/fragment/app/A;->l(I)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v3, "remove from detach: "

    .line 47
    .line 48
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 62
    .line 63
    iget-object v1, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Ljava/util/ArrayList;

    .line 66
    .line 67
    monitor-enter v1

    .line 68
    :try_start_0
    iget-object v0, v0, Lׅ/s11;->A:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    const/4 v0, 0x0

    .line 77
    iput-boolean v0, p1, Landroidx/fragment/app/B;->E0:Z

    .line 78
    .line 79
    invoke-static {p1}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    iput-boolean v2, p0, Landroidx/fragment/app/A;->h:Z

    .line 86
    .line 87
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->N(Landroidx/fragment/app/B;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catchall_0
    move-exception p1

    .line 92
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    throw p1

    .line 94
    :cond_3
    return-void
.end method

.method public final y(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->S(Ljava/lang/IllegalStateException;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/fragment/app/B;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    iput-boolean v2, v1, Landroidx/fragment/app/B;->a1:Z

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->y(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    return-void
.end method

.method public final z(Ljava/util/ArrayList;Ljava/util/ArrayList;II)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p4, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    const/4 p4, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p4, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, -0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    goto :goto_4

    .line 19
    :cond_1
    if-gez p3, :cond_3

    .line 20
    .line 21
    if-eqz p4, :cond_2

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    goto :goto_4

    .line 25
    :cond_2
    iget-object p3, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    add-int/lit8 v3, p3, -0x1

    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_3
    iget-object v2, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    sub-int/2addr v2, v0

    .line 41
    :goto_1
    if-ltz v2, :cond_5

    .line 42
    .line 43
    iget-object v4, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Lׅ/cc;

    .line 50
    .line 51
    if-ltz p3, :cond_4

    .line 52
    .line 53
    iget v4, v4, Lׅ/cc;->O:I

    .line 54
    .line 55
    if-ne p3, v4, :cond_4

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    add-int/lit8 v2, v2, -0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_5
    :goto_2
    if-gez v2, :cond_6

    .line 62
    .line 63
    move v3, v2

    .line 64
    goto :goto_4

    .line 65
    :cond_6
    if-eqz p4, :cond_7

    .line 66
    .line 67
    move v3, v2

    .line 68
    :goto_3
    if-lez v3, :cond_9

    .line 69
    .line 70
    iget-object p4, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 71
    .line 72
    add-int/lit8 v2, v3, -0x1

    .line 73
    .line 74
    invoke-virtual {p4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p4

    .line 78
    check-cast p4, Lׅ/cc;

    .line 79
    .line 80
    if-ltz p3, :cond_9

    .line 81
    .line 82
    iget p4, p4, Lׅ/cc;->O:I

    .line 83
    .line 84
    if-ne p3, p4, :cond_9

    .line 85
    .line 86
    add-int/lit8 v3, v3, -0x1

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_7
    iget-object p3, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    sub-int/2addr p3, v0

    .line 96
    if-ne v2, p3, :cond_8

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_8
    add-int/lit8 v3, v2, 0x1

    .line 100
    .line 101
    :cond_9
    :goto_4
    if-gez v3, :cond_a

    .line 102
    .line 103
    return v1

    .line 104
    :cond_a
    iget-object p3, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    sub-int/2addr p3, v0

    .line 111
    :goto_5
    if-lt p3, v3, :cond_b

    .line 112
    .line 113
    iget-object p4, p0, Landroidx/fragment/app/A;->A:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-virtual {p4, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    check-cast p4, Lׅ/cc;

    .line 120
    .line 121
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    sget-object p4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    add-int/lit8 p3, p3, -0x1

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_b
    return v0
.end method

.method public final А(Landroidx/fragment/app/B;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const-string v2, "FragmentManager"

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v3, "attach: "

    .line 13
    .line 14
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-boolean v1, p1, Landroidx/fragment/app/B;->V0:Z

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    iput-boolean v1, p1, Landroidx/fragment/app/B;->V0:Z

    .line 33
    .line 34
    iget-boolean v1, p1, Landroidx/fragment/app/B;->E0:Z

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Lׅ/s11;->B(Landroidx/fragment/app/B;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    new-instance v0, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v1, "add from attach: "

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v2, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    :cond_1
    invoke-static {p1}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    const/4 p1, 0x1

    .line 73
    iput-boolean p1, p0, Landroidx/fragment/app/A;->h:Z

    .line 74
    .line 75
    :cond_2
    return-void
.end method

.method public final В(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/fragment/app/B;->mPreviousWho:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lׅ/k80;->А(Landroidx/fragment/app/B;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Landroidx/fragment/app/A;->l(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v1, "add: "

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "FragmentManager"

    .line 30
    .line 31
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->X(Landroidx/fragment/app/B;)Landroidx/fragment/app/х;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object p0, p1, Landroidx/fragment/app/B;->N0:Landroidx/fragment/app/A;

    .line 39
    .line 40
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lׅ/s11;->C(Landroidx/fragment/app/х;)V

    .line 43
    .line 44
    .line 45
    iget-boolean v2, p1, Landroidx/fragment/app/B;->V0:Z

    .line 46
    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Lׅ/s11;->B(Landroidx/fragment/app/B;)V

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    iput-boolean v1, p1, Landroidx/fragment/app/B;->F0:Z

    .line 54
    .line 55
    iget-object v2, p1, Landroidx/fragment/app/B;->c1:Landroid/view/View;

    .line 56
    .line 57
    if-nez v2, :cond_2

    .line 58
    .line 59
    iput-boolean v1, p1, Landroidx/fragment/app/B;->i1:Z

    .line 60
    .line 61
    :cond_2
    invoke-static {p1}, Landroidx/fragment/app/A;->m(Landroidx/fragment/app/B;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    iput-boolean p1, p0, Landroidx/fragment/app/A;->h:Z

    .line 69
    .line 70
    :cond_3
    return-object v0
.end method

.method public final К()Z
    .locals 8

    .line 1
    iget v0, p0, Landroidx/fragment/app/A;->o:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_5

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Landroidx/fragment/app/B;

    .line 31
    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    invoke-virtual {v5}, Landroidx/fragment/app/B;->isMenuVisible()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    iget-boolean v6, v5, Landroidx/fragment/app/B;->U0:Z

    .line 41
    .line 42
    if-nez v6, :cond_3

    .line 43
    .line 44
    iget-boolean v6, v5, Landroidx/fragment/app/B;->Y0:Z

    .line 45
    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    iget-boolean v6, v5, Landroidx/fragment/app/B;->Z0:Z

    .line 49
    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    const/4 v6, 0x1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 v6, 0x0

    .line 55
    :goto_1
    iget-object v7, v5, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 56
    .line 57
    invoke-virtual {v7}, Landroidx/fragment/app/A;->К()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    or-int/2addr v6, v7

    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/4 v6, 0x0

    .line 64
    :goto_2
    if-eqz v6, :cond_1

    .line 65
    .line 66
    if-nez v3, :cond_4

    .line 67
    .line 68
    new-instance v3, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    :cond_4
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    const/4 v4, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    iget-object v0, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 79
    .line 80
    if-eqz v0, :cond_8

    .line 81
    .line 82
    :goto_3
    iget-object v0, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-ge v1, v0, :cond_8

    .line 89
    .line 90
    iget-object v0, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroidx/fragment/app/B;

    .line 97
    .line 98
    if-eqz v3, :cond_6

    .line 99
    .line 100
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_7

    .line 105
    .line 106
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_8
    iput-object v3, p0, Landroidx/fragment/app/A;->х:Ljava/util/ArrayList;

    .line 113
    .line 114
    return v4
.end method

.method public final Н(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->S(Ljava/lang/IllegalStateException;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/fragment/app/B;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    iput-boolean v2, v1, Landroidx/fragment/app/B;->a1:Z

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->Н(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    return-void
.end method

.method public final О(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->S(Ljava/lang/IllegalStateException;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/fragment/app/B;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v1, v2}, Landroidx/fragment/app/A;->О(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return-void
.end method

.method public final Р()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/s11;->H()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :cond_0
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    check-cast v3, Landroidx/fragment/app/B;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v3}, Landroidx/fragment/app/B;->isHidden()Z

    .line 25
    .line 26
    .line 27
    iget-object v3, v3, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 28
    .line 29
    invoke-virtual {v3}, Landroidx/fragment/app/A;->Р()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public final С(Lׅ/a80;Z)V
    .locals 2

    .line 1
    if-nez p2, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p0, Landroidx/fragment/app/A;->k:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string p2, "FragmentManager has been destroyed"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p2, "FragmentManager has not been attached to a host."

    .line 22
    .line 23
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    iget-boolean v0, p0, Landroidx/fragment/app/A;->i:Z

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    iget-boolean v0, p0, Landroidx/fragment/app/A;->j:Z

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p2, "Can not perform this action after onSaveInstanceState"

    .line 39
    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_3
    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 45
    .line 46
    monitor-enter v0

    .line 47
    :try_start_0
    iget-object v1, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 48
    .line 49
    if-nez v1, :cond_5

    .line 50
    .line 51
    if-eqz p2, :cond_4

    .line 52
    .line 53
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p2, "Activity has been destroyed"

    .line 60
    .line 61
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_5
    iget-object p2, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/A;->I()V

    .line 71
    .line 72
    .line 73
    monitor-exit v0

    .line 74
    return-void

    .line 75
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    throw p1
.end method

.method public final Х(Ljava/util/ArrayList;II)Ljava/util/HashSet;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    if-ge p2, p3, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lׅ/cc;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    :cond_0
    :goto_1
    if-ge v3, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    check-cast v4, Lׅ/l80;

    .line 30
    .line 31
    iget-object v4, v4, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 32
    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    iget-object v4, v4, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 36
    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-static {v4, p0}, Lׅ/du;->у(Landroid/view/ViewGroup;Landroidx/fragment/app/A;)Lׅ/du;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-object v0
.end method

.method public final о(I)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Landroidx/fragment/app/A;->B:Z

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 6
    .line 7
    iget-object v2, v2, Lׅ/s11;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/fragment/app/х;

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    iput p1, v3, Landroidx/fragment/app/х;->х:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0, p1, v1}, Landroidx/fragment/app/A;->r(IZ)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/A;->х()Ljava/util/HashSet;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lׅ/du;

    .line 58
    .line 59
    invoke-virtual {v2}, Lׅ/du;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    iput-boolean v1, p0, Landroidx/fragment/app/A;->B:Z

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroidx/fragment/app/A;->с(Z)Z

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :goto_2
    iput-boolean v1, p0, Landroidx/fragment/app/A;->B:Z

    .line 72
    .line 73
    throw p1
.end method

.method public final р()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/fragment/app/A;->o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/fragment/app/B;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-boolean v2, v1, Landroidx/fragment/app/B;->U0:Z

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    iget-object v1, v1, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroidx/fragment/app/A;->р()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    :goto_1
    return-void
.end method

.method public final с(Z)Z
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/A;->c(Z)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Landroidx/fragment/app/A;->y:Z

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez p1, :cond_3

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 11
    .line 12
    if-eqz p1, :cond_3

    .line 13
    .line 14
    iput-boolean v1, p1, Lׅ/cc;->О:Z

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/cc;->Х()V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x3

    .line 20
    invoke-static {p1}, Landroidx/fragment/app/A;->l(I)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const-string p1, "FragmentManager"

    .line 27
    .line 28
    new-instance v2, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v3, "Reversing mTransitioningOp "

    .line 31
    .line 32
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v3, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v3, " as part of execPendingActions for actions "

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {p1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 58
    .line 59
    invoke-virtual {p1, v1, v1}, Lׅ/cc;->X(ZZ)I

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 63
    .line 64
    iget-object v2, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 65
    .line 66
    invoke-virtual {p1, v1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 70
    .line 71
    iget-object p1, p1, Lׅ/m80;->В:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const/4 v3, 0x0

    .line 78
    :cond_1
    :goto_0
    if-ge v3, v2, :cond_2

    .line 79
    .line 80
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    add-int/lit8 v3, v3, 0x1

    .line 85
    .line 86
    check-cast v4, Lׅ/l80;

    .line 87
    .line 88
    iget-object v4, v4, Lׅ/l80;->B:Landroidx/fragment/app/B;

    .line 89
    .line 90
    if-eqz v4, :cond_1

    .line 91
    .line 92
    iput-boolean v1, v4, Landroidx/fragment/app/B;->G0:Z

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    iput-object v0, p0, Landroidx/fragment/app/A;->x:Lׅ/cc;

    .line 96
    .line 97
    :cond_3
    const/4 p1, 0x0

    .line 98
    :goto_1
    iget-object v2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 99
    .line 100
    iget-object v3, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 101
    .line 102
    iget-object v4, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 103
    .line 104
    monitor-enter v4

    .line 105
    :try_start_0
    iget-object v5, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_4

    .line 112
    .line 113
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    const/4 v7, 0x0

    .line 115
    goto :goto_3

    .line 116
    :catchall_0
    move-exception p1

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    :try_start_1
    iget-object v5, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v7, 0x0

    .line 126
    :goto_2
    if-ge v6, v5, :cond_5

    .line 127
    .line 128
    iget-object v8, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Lׅ/a80;

    .line 135
    .line 136
    invoke-interface {v8, v2, v3}, Lׅ/a80;->В(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 137
    .line 138
    .line 139
    move-result v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 140
    or-int/2addr v7, v8

    .line 141
    add-int/lit8 v6, v6, 0x1

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catchall_1
    move-exception p1

    .line 145
    goto :goto_4

    .line 146
    :cond_5
    :try_start_2
    iget-object v2, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 149
    .line 150
    .line 151
    iget-object v2, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 152
    .line 153
    iget-object v2, v2, Lׅ/o70;->g:Landroid/os/Handler;

    .line 154
    .line 155
    iget-object v3, p0, Landroidx/fragment/app/A;->s:Lׅ/q0;

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 158
    .line 159
    .line 160
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 161
    :goto_3
    if-eqz v7, :cond_6

    .line 162
    .line 163
    const/4 p1, 0x1

    .line 164
    iput-boolean p1, p0, Landroidx/fragment/app/A;->B:Z

    .line 165
    .line 166
    :try_start_3
    iget-object v2, p0, Landroidx/fragment/app/A;->m:Ljava/util/ArrayList;

    .line 167
    .line 168
    iget-object v3, p0, Landroidx/fragment/app/A;->n:Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-virtual {p0, v2, v3}, Landroidx/fragment/app/A;->E(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :catchall_2
    move-exception p1

    .line 178
    invoke-virtual {p0}, Landroidx/fragment/app/A;->A()V

    .line 179
    .line 180
    .line 181
    throw p1

    .line 182
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/A;->T()V

    .line 183
    .line 184
    .line 185
    iget-boolean v2, p0, Landroidx/fragment/app/A;->l:Z

    .line 186
    .line 187
    if-eqz v2, :cond_7

    .line 188
    .line 189
    iput-boolean v1, p0, Landroidx/fragment/app/A;->l:Z

    .line 190
    .line 191
    invoke-virtual {p0}, Landroidx/fragment/app/A;->R()V

    .line 192
    .line 193
    .line 194
    :cond_7
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 195
    .line 196
    iget-object v1, v1, Lׅ/s11;->X:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v1, Ljava/util/HashMap;

    .line 199
    .line 200
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-static {v0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-interface {v1, v0}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 209
    .line 210
    .line 211
    return p1

    .line 212
    :goto_4
    :try_start_4
    iget-object v0, p0, Landroidx/fragment/app/A;->В:Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Landroidx/fragment/app/A;->C:Lׅ/o70;

    .line 218
    .line 219
    iget-object v0, v0, Lׅ/o70;->g:Landroid/os/Handler;

    .line 220
    .line 221
    iget-object v1, p0, Landroidx/fragment/app/A;->s:Lׅ/q0;

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 224
    .line 225
    .line 226
    throw p1

    .line 227
    :goto_5
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 228
    throw p1
.end method

.method public final у()Z
    .locals 4

    .line 1
    iget v0, p0, Landroidx/fragment/app/A;->o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/s11;->р()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_3

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroidx/fragment/app/B;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget-boolean v3, v2, Landroidx/fragment/app/B;->U0:Z

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    iget-object v2, v2, Landroidx/fragment/app/B;->P0:Lׅ/d80;

    .line 36
    .line 37
    invoke-virtual {v2}, Landroidx/fragment/app/A;->у()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 v2, 0x0

    .line 43
    :goto_0
    if-eqz v2, :cond_1

    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 47
    return v0
.end method

.method public final х()Ljava/util/HashSet;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/fragment/app/A;->А:Lׅ/s11;

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/s11;->Н()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_2

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    check-cast v4, Landroidx/fragment/app/х;

    .line 26
    .line 27
    iget-object v4, v4, Landroidx/fragment/app/х;->А:Landroidx/fragment/app/B;

    .line 28
    .line 29
    iget-object v4, v4, Landroidx/fragment/app/B;->b1:Landroid/view/ViewGroup;

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/A;->j()Lׅ/ec0;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const-string v6, "factory"

    .line 38
    .line 39
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v5, 0x7f0d04dc

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    instance-of v7, v6, Lׅ/du;

    .line 50
    .line 51
    if-eqz v7, :cond_1

    .line 52
    .line 53
    check-cast v6, Lׅ/du;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    new-instance v6, Lׅ/du;

    .line 57
    .line 58
    invoke-direct {v6, v4}, Lׅ/du;-><init>(Landroid/view/ViewGroup;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, v5, v6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    return-object v0
.end method
