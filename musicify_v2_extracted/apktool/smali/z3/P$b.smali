.class public Lz3/P$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public A:Z

.field public B:LUf/l0;

.field public C:I

.field public D:Z

.field public E:Z

.field public F:Z

.field public G:Z

.field public H:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Lz3/N;",
            "Lz3/O;",
            ">;"
        }
    .end annotation
.end field

.field public I:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:Z

.field public m:LUf/l0;

.field public n:LUf/l0;

.field public o:LUf/l0;

.field public p:I

.field public q:LUf/l0;

.field public r:LUf/l0;

.field public s:I

.field public t:I

.field public u:I

.field public v:LUf/l0;

.field public w:Lz3/P$a;

.field public x:Z

.field public y:LUf/l0;

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7fffffff

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lz3/P$b;->a:I

    .line 8
    .line 9
    iput v0, p0, Lz3/P$b;->b:I

    .line 10
    .line 11
    iput v0, p0, Lz3/P$b;->c:I

    .line 12
    .line 13
    iput v0, p0, Lz3/P$b;->d:I

    .line 14
    .line 15
    iput v0, p0, Lz3/P$b;->i:I

    .line 16
    .line 17
    iput v0, p0, Lz3/P$b;->j:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput-boolean v1, p0, Lz3/P$b;->k:Z

    .line 21
    .line 22
    iput-boolean v1, p0, Lz3/P$b;->l:Z

    .line 23
    .line 24
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 25
    .line 26
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 27
    .line 28
    iput-object v2, p0, Lz3/P$b;->m:LUf/l0;

    .line 29
    .line 30
    iput-object v2, p0, Lz3/P$b;->n:LUf/l0;

    .line 31
    .line 32
    iput-object v2, p0, Lz3/P$b;->o:LUf/l0;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    iput v3, p0, Lz3/P$b;->p:I

    .line 36
    .line 37
    iput-object v2, p0, Lz3/P$b;->q:LUf/l0;

    .line 38
    .line 39
    iput-object v2, p0, Lz3/P$b;->r:LUf/l0;

    .line 40
    .line 41
    iput v3, p0, Lz3/P$b;->s:I

    .line 42
    .line 43
    iput v0, p0, Lz3/P$b;->t:I

    .line 44
    .line 45
    iput v0, p0, Lz3/P$b;->u:I

    .line 46
    .line 47
    iput-object v2, p0, Lz3/P$b;->v:LUf/l0;

    .line 48
    .line 49
    sget-object v0, Lz3/P$a;->d:Lz3/P$a;

    .line 50
    .line 51
    iput-object v0, p0, Lz3/P$b;->w:Lz3/P$a;

    .line 52
    .line 53
    iput-boolean v3, p0, Lz3/P$b;->x:Z

    .line 54
    .line 55
    iput-object v2, p0, Lz3/P$b;->y:LUf/l0;

    .line 56
    .line 57
    iput v3, p0, Lz3/P$b;->z:I

    .line 58
    .line 59
    iput-boolean v1, p0, Lz3/P$b;->A:Z

    .line 60
    .line 61
    iput-object v2, p0, Lz3/P$b;->B:LUf/l0;

    .line 62
    .line 63
    iput v3, p0, Lz3/P$b;->C:I

    .line 64
    .line 65
    iput-boolean v3, p0, Lz3/P$b;->D:Z

    .line 66
    .line 67
    iput-boolean v3, p0, Lz3/P$b;->E:Z

    .line 68
    .line 69
    iput-boolean v3, p0, Lz3/P$b;->F:Z

    .line 70
    .line 71
    iput-boolean v3, p0, Lz3/P$b;->G:Z

    .line 72
    .line 73
    new-instance v0, Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lz3/P$b;->H:Ljava/util/HashMap;

    .line 79
    .line 80
    new-instance v0, Ljava/util/HashSet;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 86
    .line 87
    return-void
.end method

.method public static e([Ljava/lang/String;)LUf/l0;
    .locals 4

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance v0, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    array-length v1, p0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_0

    .line 11
    .line 12
    aget-object v3, p0, v2

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v3}, LC3/d0;->O(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v0, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method


# virtual methods
.method public a(Lz3/O;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lz3/P$b;->H:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v0, p1, Lz3/O;->a:Lz3/N;

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b()Lz3/P;
    .locals 1

    .line 1
    new-instance v0, Lz3/P;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz3/P;-><init>(Lz3/P$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c()Lz3/P$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lz3/P$b;->H:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final d(Lz3/P;)V
    .locals 2

    .line 1
    iget v0, p1, Lz3/P;->a:I

    .line 2
    .line 3
    iput v0, p0, Lz3/P$b;->a:I

    .line 4
    .line 5
    iget v0, p1, Lz3/P;->b:I

    .line 6
    .line 7
    iput v0, p0, Lz3/P$b;->b:I

    .line 8
    .line 9
    iget v0, p1, Lz3/P;->c:I

    .line 10
    .line 11
    iput v0, p0, Lz3/P$b;->c:I

    .line 12
    .line 13
    iget v0, p1, Lz3/P;->d:I

    .line 14
    .line 15
    iput v0, p0, Lz3/P$b;->d:I

    .line 16
    .line 17
    iget v0, p1, Lz3/P;->e:I

    .line 18
    .line 19
    iput v0, p0, Lz3/P$b;->e:I

    .line 20
    .line 21
    iget v0, p1, Lz3/P;->f:I

    .line 22
    .line 23
    iput v0, p0, Lz3/P$b;->f:I

    .line 24
    .line 25
    iget v0, p1, Lz3/P;->g:I

    .line 26
    .line 27
    iput v0, p0, Lz3/P$b;->g:I

    .line 28
    .line 29
    iget v0, p1, Lz3/P;->h:I

    .line 30
    .line 31
    iput v0, p0, Lz3/P$b;->h:I

    .line 32
    .line 33
    iget v0, p1, Lz3/P;->i:I

    .line 34
    .line 35
    iput v0, p0, Lz3/P$b;->i:I

    .line 36
    .line 37
    iget v0, p1, Lz3/P;->j:I

    .line 38
    .line 39
    iput v0, p0, Lz3/P$b;->j:I

    .line 40
    .line 41
    iget-boolean v0, p1, Lz3/P;->k:Z

    .line 42
    .line 43
    iput-boolean v0, p0, Lz3/P$b;->k:Z

    .line 44
    .line 45
    iget-boolean v0, p1, Lz3/P;->l:Z

    .line 46
    .line 47
    iput-boolean v0, p0, Lz3/P$b;->l:Z

    .line 48
    .line 49
    iget-object v0, p1, Lz3/P;->n:LUf/l0;

    .line 50
    .line 51
    iput-object v0, p0, Lz3/P$b;->n:LUf/l0;

    .line 52
    .line 53
    iget-object v0, p1, Lz3/P;->m:LUf/l0;

    .line 54
    .line 55
    iput-object v0, p0, Lz3/P$b;->m:LUf/l0;

    .line 56
    .line 57
    iget-object v0, p1, Lz3/P;->o:LUf/l0;

    .line 58
    .line 59
    iput-object v0, p0, Lz3/P$b;->o:LUf/l0;

    .line 60
    .line 61
    iget v0, p1, Lz3/P;->p:I

    .line 62
    .line 63
    iput v0, p0, Lz3/P$b;->p:I

    .line 64
    .line 65
    iget-object v0, p1, Lz3/P;->q:LUf/l0;

    .line 66
    .line 67
    iput-object v0, p0, Lz3/P$b;->q:LUf/l0;

    .line 68
    .line 69
    iget v0, p1, Lz3/P;->s:I

    .line 70
    .line 71
    iput v0, p0, Lz3/P$b;->s:I

    .line 72
    .line 73
    iget-object v0, p1, Lz3/P;->r:LUf/l0;

    .line 74
    .line 75
    iput-object v0, p0, Lz3/P$b;->r:LUf/l0;

    .line 76
    .line 77
    iget v0, p1, Lz3/P;->t:I

    .line 78
    .line 79
    iput v0, p0, Lz3/P$b;->t:I

    .line 80
    .line 81
    iget v0, p1, Lz3/P;->u:I

    .line 82
    .line 83
    iput v0, p0, Lz3/P$b;->u:I

    .line 84
    .line 85
    iget-object v0, p1, Lz3/P;->v:LUf/l0;

    .line 86
    .line 87
    iput-object v0, p0, Lz3/P$b;->v:LUf/l0;

    .line 88
    .line 89
    iget-object v0, p1, Lz3/P;->w:Lz3/P$a;

    .line 90
    .line 91
    iput-object v0, p0, Lz3/P$b;->w:Lz3/P$a;

    .line 92
    .line 93
    iget-boolean v0, p1, Lz3/P;->x:Z

    .line 94
    .line 95
    iput-boolean v0, p0, Lz3/P$b;->x:Z

    .line 96
    .line 97
    iget-object v0, p1, Lz3/P;->y:LUf/l0;

    .line 98
    .line 99
    iput-object v0, p0, Lz3/P$b;->y:LUf/l0;

    .line 100
    .line 101
    iget v0, p1, Lz3/P;->A:I

    .line 102
    .line 103
    iput v0, p0, Lz3/P$b;->z:I

    .line 104
    .line 105
    iget-boolean v0, p1, Lz3/P;->B:Z

    .line 106
    .line 107
    iput-boolean v0, p0, Lz3/P$b;->A:Z

    .line 108
    .line 109
    iget-object v0, p1, Lz3/P;->z:LUf/l0;

    .line 110
    .line 111
    iput-object v0, p0, Lz3/P$b;->B:LUf/l0;

    .line 112
    .line 113
    iget v0, p1, Lz3/P;->C:I

    .line 114
    .line 115
    iput v0, p0, Lz3/P$b;->C:I

    .line 116
    .line 117
    iget-boolean v0, p1, Lz3/P;->D:Z

    .line 118
    .line 119
    iput-boolean v0, p0, Lz3/P$b;->D:Z

    .line 120
    .line 121
    iget-boolean v0, p1, Lz3/P;->E:Z

    .line 122
    .line 123
    iput-boolean v0, p0, Lz3/P$b;->E:Z

    .line 124
    .line 125
    iget-boolean v0, p1, Lz3/P;->F:Z

    .line 126
    .line 127
    iput-boolean v0, p0, Lz3/P$b;->F:Z

    .line 128
    .line 129
    iget-boolean v0, p1, Lz3/P;->G:Z

    .line 130
    .line 131
    iput-boolean v0, p0, Lz3/P$b;->G:Z

    .line 132
    .line 133
    new-instance v0, Ljava/util/HashSet;

    .line 134
    .line 135
    iget-object v1, p1, Lz3/P;->I:LUf/L;

    .line 136
    .line 137
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 138
    .line 139
    .line 140
    iput-object v0, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 141
    .line 142
    new-instance v0, Ljava/util/HashMap;

    .line 143
    .line 144
    iget-object p1, p1, Lz3/P;->H:LUf/G;

    .line 145
    .line 146
    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 147
    .line 148
    .line 149
    iput-object v0, p0, Lz3/P$b;->H:Ljava/util/HashMap;

    .line 150
    .line 151
    return-void
.end method

.method public f(Ljava/util/Set;)Lz3/P$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lz3/P$b;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public g(II)Lz3/P$b;
    .locals 0

    .line 1
    iput p1, p0, Lz3/P$b;->a:I

    .line 2
    .line 3
    iput p2, p0, Lz3/P$b;->b:I

    .line 4
    .line 5
    return-object p0
.end method

.method public h(IZ)Lz3/P$b;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p2, p0, Lz3/P$b;->I:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
