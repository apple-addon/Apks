.class public final LH7/l;
.super LH7/q;
.source "SourceFile"


# static fields
.field public static final g1:Z = false

.field public static final h1:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LI7/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public Z:Ljava/lang/Object;

.field public b1:LI7/d;

.field public k0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH7/l;->h1:Ljava/util/Map;

    .line 7
    .line 8
    const-string v1, "alpha"

    .line 9
    .line 10
    sget-object v2, LH7/m;->a:LI7/d;

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string v1, "pivotX"

    .line 16
    .line 17
    sget-object v2, LH7/m;->b:LI7/d;

    .line 18
    .line 19
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const-string v1, "pivotY"

    .line 23
    .line 24
    sget-object v2, LH7/m;->c:LI7/d;

    .line 25
    .line 26
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const-string v1, "translationX"

    .line 30
    .line 31
    sget-object v2, LH7/m;->d:LI7/d;

    .line 32
    .line 33
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v1, "translationY"

    .line 37
    .line 38
    sget-object v2, LH7/m;->e:LI7/d;

    .line 39
    .line 40
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    const-string v1, "rotation"

    .line 44
    .line 45
    sget-object v2, LH7/m;->f:LI7/d;

    .line 46
    .line 47
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    const-string v1, "rotationX"

    .line 51
    .line 52
    sget-object v2, LH7/m;->g:LI7/d;

    .line 53
    .line 54
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    const-string v1, "rotationY"

    .line 58
    .line 59
    sget-object v2, LH7/m;->h:LI7/d;

    .line 60
    .line 61
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    const-string v1, "scaleX"

    .line 65
    .line 66
    sget-object v2, LH7/m;->i:LI7/d;

    .line 67
    .line 68
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    const-string v1, "scaleY"

    .line 72
    .line 73
    sget-object v2, LH7/m;->j:LI7/d;

    .line 74
    .line 75
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    const-string v1, "scrollX"

    .line 79
    .line 80
    sget-object v2, LH7/m;->k:LI7/d;

    .line 81
    .line 82
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    const-string v1, "scrollY"

    .line 86
    .line 87
    sget-object v2, LH7/m;->l:LI7/d;

    .line 88
    .line 89
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    const-string v1, "x"

    .line 93
    .line 94
    sget-object v2, LH7/m;->m:LI7/d;

    .line 95
    .line 96
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    const-string v1, "y"

    .line 100
    .line 101
    sget-object v2, LH7/m;->n:LI7/d;

    .line 102
    .line 103
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LH7/q;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LI7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "LI7/d<",
            "TT;*>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, LH7/q;-><init>()V

    .line 6
    iput-object p1, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 7
    invoke-virtual {p0, p2}, LH7/l;->B0(LI7/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LH7/q;-><init>()V

    .line 3
    iput-object p1, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 4
    invoke-virtual {p0, p2}, LH7/l;->C0(Ljava/lang/String;)V

    return-void
.end method

.method public static varargs t0(Ljava/lang/Object;LI7/d;[F)LH7/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "LI7/d<",
            "TT;",
            "Ljava/lang/Float;",
            ">;[F)",
            "LH7/l;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;LI7/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/l;->h0([F)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static varargs u0(Ljava/lang/Object;Ljava/lang/String;[F)LH7/l;
    .locals 1

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/l;->h0([F)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static varargs v0(Ljava/lang/Object;LI7/d;[I)LH7/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "LI7/d<",
            "TT;",
            "Ljava/lang/Integer;",
            ">;[I)",
            "LH7/l;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;LI7/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/l;->j0([I)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static varargs w0(Ljava/lang/Object;Ljava/lang/String;[I)LH7/l;
    .locals 1

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/l;->j0([I)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static varargs x0(Ljava/lang/Object;LI7/d;LH7/p;[Ljava/lang/Object;)LH7/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(TT;",
            "LI7/d<",
            "TT;TV;>;",
            "LH7/p<",
            "TV;>;[TV;)",
            "LH7/l;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;LI7/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p3}, LH7/l;->k0([Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, LH7/q;->g0(LH7/p;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static varargs y0(Ljava/lang/Object;Ljava/lang/String;LH7/p;[Ljava/lang/Object;)LH7/l;
    .locals 1

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/l;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p3}, LH7/l;->k0([Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, LH7/q;->g0(LH7/p;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static varargs z0(Ljava/lang/Object;[LH7/n;)LH7/l;
    .locals 1

    .line 1
    new-instance v0, LH7/l;

    .line 2
    .line 3
    invoke-direct {v0}, LH7/l;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, LH7/l;->Z:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LH7/q;->n0([LH7/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public A0(J)LH7/l;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, LH7/q;->f0(J)LH7/q;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public B0(LI7/d;)V
    .locals 4

    .line 1
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    invoke-virtual {v0}, LH7/n;->f()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, p1}, LH7/n;->w(LI7/d;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, LH7/q;->t:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LH7/q;->t:Ljava/util/HashMap;

    .line 21
    .line 22
    iget-object v3, p0, LH7/l;->k0:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, LH7/l;->b1:LI7/d;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, LI7/d;->b()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, LH7/l;->k0:Ljava/lang/String;

    .line 36
    .line 37
    :cond_1
    iput-object p1, p0, LH7/l;->b1:LI7/d;

    .line 38
    .line 39
    iput-boolean v1, p0, LH7/q;->l:Z

    .line 40
    .line 41
    return-void
.end method

.method public C0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    invoke-virtual {v0}, LH7/n;->f()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, p1}, LH7/n;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, LH7/q;->t:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, LH7/q;->t:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-virtual {v2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    iput-object p1, p0, LH7/l;->k0:Ljava/lang/String;

    .line 26
    .line 27
    iput-boolean v1, p0, LH7/q;->l:Z

    .line 28
    .line 29
    return-void
.end method

.method public F(F)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LH7/q;->F(F)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LH7/q;->s:[LH7/n;

    .line 5
    .line 6
    array-length p1, p1

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-ge v0, p1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LH7/q;->s:[LH7/n;

    .line 11
    .line 12
    aget-object v1, v1, v0

    .line 13
    .line 14
    iget-object v2, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, LH7/n;->q(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public bridge synthetic I()LH7/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/l;->q0()LH7/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public V()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LH7/q;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, LH7/l;->b1:LI7/d;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-boolean v0, LK7/a;->q:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 14
    .line 15
    instance-of v0, v0, Landroid/view/View;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, LH7/l;->h1:Ljava/util/Map;

    .line 20
    .line 21
    iget-object v1, p0, LH7/l;->k0:Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, LH7/l;->k0:Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LI7/d;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, LH7/l;->B0(LI7/d;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 41
    .line 42
    array-length v0, v0

    .line 43
    const/4 v1, 0x0

    .line 44
    :goto_0
    if-ge v1, v0, :cond_1

    .line 45
    .line 46
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 47
    .line 48
    aget-object v2, v2, v1

    .line 49
    .line 50
    iget-object v3, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-virtual {v2, v3}, LH7/n;->B(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-super {p0}, LH7/q;->V()V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-void
.end method

.method public bridge synthetic b()LH7/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/l;->q0()LH7/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LH7/l;->q0()LH7/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic f0(J)LH7/q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LH7/l;->A0(J)LH7/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs h0([F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    array-length v2, v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0, p1}, LH7/q;->h0([F)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    iget-object v2, p0, LH7/l;->b1:LI7/d;

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    invoke-static {v2, p1}, LH7/n;->h(LI7/d;[F)LH7/n;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-array v1, v1, [LH7/n;

    .line 24
    .line 25
    aput-object p1, v1, v0

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    iget-object v2, p0, LH7/l;->k0:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v2, p1}, LH7/n;->i(Ljava/lang/String;[F)LH7/n;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-array v1, v1, [LH7/n;

    .line 38
    .line 39
    aput-object p1, v1, v0

    .line 40
    .line 41
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    return-void
.end method

.method public varargs j0([I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    array-length v2, v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0, p1}, LH7/q;->j0([I)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    iget-object v2, p0, LH7/l;->b1:LI7/d;

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    invoke-static {v2, p1}, LH7/n;->j(LI7/d;[I)LH7/n;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-array v1, v1, [LH7/n;

    .line 24
    .line 25
    aput-object p1, v1, v0

    .line 26
    .line 27
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    iget-object v2, p0, LH7/l;->k0:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v2, p1}, LH7/n;->k(Ljava/lang/String;[I)LH7/n;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-array v1, v1, [LH7/n;

    .line 38
    .line 39
    aput-object p1, v1, v0

    .line 40
    .line 41
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    return-void
.end method

.method public bridge synthetic k(J)LH7/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LH7/l;->A0(J)LH7/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs k0([Ljava/lang/Object;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    array-length v2, v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-super {p0, p1}, LH7/q;->k0([Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    iget-object v2, p0, LH7/l;->b1:LI7/d;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    invoke-static {v2, v3, p1}, LH7/n;->n(LI7/d;LH7/p;[Ljava/lang/Object;)LH7/n;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-array v1, v1, [LH7/n;

    .line 25
    .line 26
    aput-object p1, v1, v0

    .line 27
    .line 28
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    iget-object v2, p0, LH7/l;->k0:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v2, v3, p1}, LH7/n;->o(Ljava/lang/String;LH7/p;[Ljava/lang/Object;)LH7/n;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-array v1, v1, [LH7/n;

    .line 39
    .line 40
    aput-object p1, v1, v0

    .line 41
    .line 42
    invoke-virtual {p0, v1}, LH7/q;->n0([LH7/n;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-object p1, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-ne v0, p1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    iput-boolean p1, p0, LH7/q;->l:Z

    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public o()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LH7/l;->V()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 11
    .line 12
    aget-object v2, v2, v1

    .line 13
    .line 14
    iget-object v3, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, LH7/n;->y(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public q()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LH7/l;->V()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 11
    .line 12
    aget-object v2, v2, v1

    .line 13
    .line 14
    iget-object v3, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v2, v3}, LH7/n;->E(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method public q0()LH7/l;
    .locals 1

    .line 1
    invoke-super {p0}, LH7/q;->I()LH7/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LH7/l;

    .line 6
    .line 7
    return-object v0
.end method

.method public r()V
    .locals 0

    .line 1
    invoke-super {p0}, LH7/q;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/l;->k0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ObjectAnimator@"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", target "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LH7/l;->Z:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, LH7/q;->s:[LH7/n;

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    iget-object v2, p0, LH7/q;->s:[LH7/n;

    .line 42
    .line 43
    array-length v2, v2

    .line 44
    if-ge v1, v2, :cond_0

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, "\n    "

    .line 55
    .line 56
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, LH7/q;->s:[LH7/n;

    .line 60
    .line 61
    aget-object v0, v0, v1

    .line 62
    .line 63
    invoke-virtual {v0}, LH7/n;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    add-int/lit8 v1, v1, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    return-object v0
.end method
