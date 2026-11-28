.class public LZ3/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final e:[LG3/j;

.field public static final f:LZ3/n;

.field public static final g:LZ3/m;

.field public static final h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final i:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final j:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final k:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final l:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final m:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final n:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final o:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final p:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static final q:LZ3/k;

.field public static final r:LZ3/k;

.field public static final s:LZ3/k;

.field private static final serialVersionUID:J = 0x1L

.field public static final t:LZ3/k;

.field public static final u:LZ3/k;

.field public static final v:LZ3/k;

.field public static final w:LZ3/k;

.field public static final x:LZ3/k;

.field public static final y:LZ3/k;


# instance fields
.field public final a:La4/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La4/q<",
            "Ljava/lang/Object;",
            "LG3/j;",
            ">;"
        }
    .end annotation
.end field

.field public final b:[LZ3/o;

.field public final c:LZ3/p;

.field public final d:Ljava/lang/ClassLoader;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [LG3/j;

    .line 3
    .line 4
    sput-object v0, LZ3/n;->e:[LG3/j;

    .line 5
    .line 6
    new-instance v0, LZ3/n;

    .line 7
    .line 8
    invoke-direct {v0}, LZ3/n;-><init>()V

    .line 9
    .line 10
    .line 11
    sput-object v0, LZ3/n;->f:LZ3/n;

    .line 12
    .line 13
    invoke-static {}, LZ3/m;->h()LZ3/m;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LZ3/n;->g:LZ3/m;

    .line 18
    .line 19
    const-class v0, Ljava/lang/String;

    .line 20
    .line 21
    sput-object v0, LZ3/n;->h:Ljava/lang/Class;

    .line 22
    .line 23
    const-class v1, Ljava/lang/Object;

    .line 24
    .line 25
    sput-object v1, LZ3/n;->i:Ljava/lang/Class;

    .line 26
    .line 27
    const-class v2, Ljava/lang/Comparable;

    .line 28
    .line 29
    sput-object v2, LZ3/n;->j:Ljava/lang/Class;

    .line 30
    .line 31
    const-class v3, Ljava/lang/Class;

    .line 32
    .line 33
    sput-object v3, LZ3/n;->k:Ljava/lang/Class;

    .line 34
    .line 35
    const-class v4, Ljava/lang/Enum;

    .line 36
    .line 37
    sput-object v4, LZ3/n;->l:Ljava/lang/Class;

    .line 38
    .line 39
    const-class v5, LG3/m;

    .line 40
    .line 41
    sput-object v5, LZ3/n;->m:Ljava/lang/Class;

    .line 42
    .line 43
    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 44
    .line 45
    sput-object v6, LZ3/n;->n:Ljava/lang/Class;

    .line 46
    .line 47
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 48
    .line 49
    sput-object v7, LZ3/n;->o:Ljava/lang/Class;

    .line 50
    .line 51
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 52
    .line 53
    sput-object v8, LZ3/n;->p:Ljava/lang/Class;

    .line 54
    .line 55
    new-instance v9, LZ3/k;

    .line 56
    .line 57
    invoke-direct {v9, v6}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 58
    .line 59
    .line 60
    sput-object v9, LZ3/n;->q:LZ3/k;

    .line 61
    .line 62
    new-instance v6, LZ3/k;

    .line 63
    .line 64
    invoke-direct {v6, v7}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 65
    .line 66
    .line 67
    sput-object v6, LZ3/n;->r:LZ3/k;

    .line 68
    .line 69
    new-instance v6, LZ3/k;

    .line 70
    .line 71
    invoke-direct {v6, v8}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 72
    .line 73
    .line 74
    sput-object v6, LZ3/n;->s:LZ3/k;

    .line 75
    .line 76
    new-instance v6, LZ3/k;

    .line 77
    .line 78
    invoke-direct {v6, v0}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 79
    .line 80
    .line 81
    sput-object v6, LZ3/n;->t:LZ3/k;

    .line 82
    .line 83
    new-instance v0, LZ3/k;

    .line 84
    .line 85
    invoke-direct {v0, v1}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 86
    .line 87
    .line 88
    sput-object v0, LZ3/n;->u:LZ3/k;

    .line 89
    .line 90
    new-instance v0, LZ3/k;

    .line 91
    .line 92
    invoke-direct {v0, v2}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, LZ3/n;->v:LZ3/k;

    .line 96
    .line 97
    new-instance v0, LZ3/k;

    .line 98
    .line 99
    invoke-direct {v0, v4}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 100
    .line 101
    .line 102
    sput-object v0, LZ3/n;->w:LZ3/k;

    .line 103
    .line 104
    new-instance v0, LZ3/k;

    .line 105
    .line 106
    invoke-direct {v0, v3}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 107
    .line 108
    .line 109
    sput-object v0, LZ3/n;->x:LZ3/k;

    .line 110
    .line 111
    new-instance v0, LZ3/k;

    .line 112
    .line 113
    invoke-direct {v0, v5}, LZ3/k;-><init>(Ljava/lang/Class;)V

    .line 114
    .line 115
    .line 116
    sput-object v0, LZ3/n;->y:LZ3/k;

    .line 117
    .line 118
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LZ3/n;-><init>(La4/q;)V

    return-void
.end method

.method public constructor <init>(La4/q;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/q<",
            "Ljava/lang/Object;",
            "LG3/j;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 4
    new-instance p1, La4/q;

    const/16 v0, 0x10

    const/16 v1, 0xc8

    invoke-direct {p1, v0, v1}, La4/q;-><init>(II)V

    .line 5
    :cond_0
    iput-object p1, p0, LZ3/n;->a:La4/q;

    .line 6
    new-instance p1, LZ3/p;

    invoke-direct {p1, p0}, LZ3/p;-><init>(LZ3/n;)V

    iput-object p1, p0, LZ3/n;->c:LZ3/p;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LZ3/n;->b:[LZ3/o;

    .line 8
    iput-object p1, p0, LZ3/n;->d:Ljava/lang/ClassLoader;

    return-void
.end method

.method public constructor <init>(La4/q;LZ3/p;[LZ3/o;Ljava/lang/ClassLoader;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/q<",
            "Ljava/lang/Object;",
            "LG3/j;",
            ">;",
            "LZ3/p;",
            "[",
            "LZ3/o;",
            "Ljava/lang/ClassLoader;",
            ")V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 10
    new-instance p1, La4/q;

    const/16 v0, 0x10

    const/16 v1, 0xc8

    invoke-direct {p1, v0, v1}, La4/q;-><init>(II)V

    .line 11
    :cond_0
    iput-object p1, p0, LZ3/n;->a:La4/q;

    .line 12
    invoke-virtual {p2, p0}, LZ3/p;->f(LZ3/n;)LZ3/p;

    move-result-object p1

    iput-object p1, p0, LZ3/n;->c:LZ3/p;

    .line 13
    iput-object p3, p0, LZ3/n;->b:[LZ3/o;

    .line 14
    iput-object p4, p0, LZ3/n;->d:Ljava/lang/ClassLoader;

    return-void
.end method

.method public static d0()LZ3/n;
    .locals 1

    .line 1
    sget-object v0, LZ3/n;->f:LZ3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static k0(Ljava/lang/reflect/Type;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Ljava/lang/Class;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljava/lang/Class;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-static {}, LZ3/n;->d0()LZ3/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p0}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, LG3/j;->g()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static m0()LG3/j;
    .locals 1

    .line 1
    invoke-static {}, LZ3/n;->d0()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ3/n;->t()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/Class;LG3/j;)LZ3/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            ")",
            "LZ3/d;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p2}, LZ3/m;->f(Ljava/lang/Class;LG3/j;)LZ3/m;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0, v0, p1, v1}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of v0, p1, LZ3/d;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, LZ3/d;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-static {p1, p2}, LZ3/d;->r0(LG3/j;LG3/j;)LZ3/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public B(Ljava/lang/Class;Ljava/lang/Class;)LZ3/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/d;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LZ3/n;->g:LZ3/m;

    .line 3
    .line 4
    invoke-virtual {p0, v0, p2, v1}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p0, p1, p2}, LZ3/n;->A(Ljava/lang/Class;LG3/j;)LZ3/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public C(Ljava/lang/Class;LG3/j;)LZ3/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Collection;",
            ">;",
            "LG3/j;",
            ")",
            "LZ3/e;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LZ3/m;->f(Ljava/lang/Class;LG3/j;)LZ3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1, p1, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, LZ3/e;

    .line 11
    .line 12
    invoke-virtual {v0}, LZ3/m;->n()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    const-class v0, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, LZ3/l;->C(Ljava/lang/Class;)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LG3/j;->G()LG3/j;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p2}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v2, 0x3

    .line 44
    new-array v2, v2, [Ljava/lang/Object;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    aput-object p1, v2, v3

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    aput-object p2, v2, p1

    .line 51
    .line 52
    const/4 p1, 0x2

    .line 53
    aput-object v0, v2, p1

    .line 54
    .line 55
    const-string p1, "Non-generic Collection class %s did not resolve to something with element type %s but %s "

    .line 56
    .line 57
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :cond_1
    :goto_0
    return-object v1
.end method

.method public D(Ljava/lang/Class;Ljava/lang/Class;)LZ3/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Collection;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/e;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LZ3/n;->g:LZ3/m;

    .line 3
    .line 4
    invoke-virtual {p0, v0, p2, v1}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p0, p1, p2}, LZ3/n;->C(Ljava/lang/Class;LG3/j;)LZ3/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public E(Ljava/lang/String;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LZ3/n;->c:LZ3/p;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LZ3/p;->c(Ljava/lang/String;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public F(LG3/j;Ljava/lang/Class;)LG3/j;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    if-ne v3, p2, :cond_0

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p1, p2}, LG3/j;->C(Ljava/lang/Class;)LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    if-nez v4, :cond_2

    .line 16
    .line 17
    invoke-virtual {p2, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    new-array v2, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    aput-object p2, v2, v1

    .line 32
    .line 33
    aput-object p1, v2, v0

    .line 34
    .line 35
    const-string p1, "Class %s not a super-type of %s"

    .line 36
    .line 37
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v3

    .line 45
    :cond_1
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    new-array v2, v2, [Ljava/lang/Object;

    .line 52
    .line 53
    aput-object p2, v2, v1

    .line 54
    .line 55
    aput-object p1, v2, v0

    .line 56
    .line 57
    const-string p1, "Internal error: class %s not included as super-type for %s"

    .line 58
    .line 59
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v3

    .line 67
    :cond_2
    return-object v4
.end method

.method public G(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LZ3/f;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [LG3/j;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p2, v0, v1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    aput-object p3, v0, v1

    .line 9
    .line 10
    invoke-static {p1, v0}, LZ3/m;->g(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v1, p1, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    instance-of v0, p1, LZ3/f;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p1, LZ3/f;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-static {p1, p2, p3}, LZ3/f;->q0(LG3/j;LG3/j;LG3/j;)LZ3/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public H(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)LZ3/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/f;"
        }
    .end annotation

    .line 1
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v1, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p0, v1, p3, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->G(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public I(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Map;",
            ">;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LZ3/g;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    new-array v2, v1, [LG3/j;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    aput-object p2, v2, v3

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    aput-object p3, v2, v4

    .line 10
    .line 11
    invoke-static {p1, v2}, LZ3/m;->g(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-virtual {p0, v5, p1, v2}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    check-cast v5, LZ3/g;

    .line 21
    .line 22
    invoke-virtual {v2}, LZ3/m;->n()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    const-class v2, Ljava/util/Map;

    .line 29
    .line 30
    invoke-virtual {v5, v2}, LZ3/l;->C(Ljava/lang/Class;)LG3/j;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, LG3/j;->P()LG3/j;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-virtual {v6, p2}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-eqz v7, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, LG3/j;->G()LG3/j;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2, p3}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-array v0, v0, [Ljava/lang/Object;

    .line 62
    .line 63
    aput-object p1, v0, v3

    .line 64
    .line 65
    aput-object p3, v0, v4

    .line 66
    .line 67
    aput-object p2, v0, v1

    .line 68
    .line 69
    const-string p1, "Non-generic Map class %s did not resolve to something with value type %s but %s "

    .line 70
    .line 71
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {v2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v2

    .line 79
    :cond_1
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-array v0, v0, [Ljava/lang/Object;

    .line 86
    .line 87
    aput-object p1, v0, v3

    .line 88
    .line 89
    aput-object p2, v0, v4

    .line 90
    .line 91
    aput-object v6, v0, v1

    .line 92
    .line 93
    const-string p1, "Non-generic Map class %s did not resolve to something with key type %s but %s "

    .line 94
    .line 95
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p3

    .line 103
    :cond_2
    :goto_0
    return-object v5
.end method

.method public K(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)LZ3/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Map;",
            ">;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/g;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/Properties;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p2, LZ3/n;->t:LZ3/k;

    .line 6
    .line 7
    move-object p3, p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v1, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, v1, p3, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    :goto_0
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->I(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/g;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public varargs L(Ljava/lang/Class;[LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p2}, LZ3/m;->e(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p0, v0, p1, p2}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public varargs M(Ljava/lang/Class;[Ljava/lang/Class;)LG3/j;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    new-array v1, v0, [LG3/j;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_0

    .line 6
    .line 7
    aget-object v3, p2, v2

    .line 8
    .line 9
    sget-object v4, LZ3/n;->g:LZ3/m;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-virtual {p0, v5, v3, v4}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    aput-object v3, v1, v2

    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, p1, v1}, LZ3/n;->L(Ljava/lang/Class;[LG3/j;)LG3/j;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public varargs N(Ljava/lang/Class;Ljava/lang/Class;[LG3/j;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p3}, LZ3/n;->L(Ljava/lang/Class;[LG3/j;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs O(Ljava/lang/Class;Ljava/lang/Class;[Ljava/lang/Class;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p3}, LZ3/n;->M(Ljava/lang/Class;[Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public P(Ljava/lang/Class;)LZ3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/d;"
        }
    .end annotation

    .line 1
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, LZ3/n;->A(Ljava/lang/Class;LG3/j;)LZ3/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Q(Ljava/lang/Class;)LZ3/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Collection;",
            ">;)",
            "LZ3/e;"
        }
    .end annotation

    .line 1
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, LZ3/n;->C(Ljava/lang/Class;LG3/j;)LZ3/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public R(Ljava/lang/Class;)LZ3/f;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/f;"
        }
    .end annotation

    .line 1
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, p1, v0, v1}, LZ3/n;->G(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public S(Ljava/lang/Class;)LZ3/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/util/Map;",
            ">;)",
            "LZ3/g;"
        }
    .end annotation

    .line 1
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, p1, v0, v1}, LZ3/n;->I(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public T(Ljava/lang/Class;LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0, v0, v0, p2}, LZ3/i;->x0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;)LZ3/i;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public U(Ljava/lang/Class;Ljava/lang/Class;[LG3/j;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p3}, LZ3/n;->V(Ljava/lang/Class;[LG3/j;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V(Ljava/lang/Class;[LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p2}, LZ3/m;->e(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p0, v0, p1, p2}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public W(LG3/j;Ljava/lang/Class;)LG3/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p2, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const-class v1, Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 14
    .line 15
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_1
    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_9

    .line 26
    .line 27
    invoke-virtual {p1}, LG3/j;->F()LZ3/m;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LZ3/m;->n()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 38
    .line 39
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_2
    invoke-virtual {p1}, LG3/j;->q()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_7

    .line 50
    .line 51
    invoke-virtual {p1}, LG3/j;->u()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    const-class v0, Ljava/util/HashMap;

    .line 58
    .line 59
    if-eq p2, v0, :cond_3

    .line 60
    .line 61
    const-class v0, Ljava/util/LinkedHashMap;

    .line 62
    .line 63
    if-eq p2, v0, :cond_3

    .line 64
    .line 65
    const-class v0, Ljava/util/EnumMap;

    .line 66
    .line 67
    if-eq p2, v0, :cond_3

    .line 68
    .line 69
    const-class v0, Ljava/util/TreeMap;

    .line 70
    .line 71
    if-ne p2, v0, :cond_7

    .line 72
    .line 73
    :cond_3
    invoke-virtual {p1}, LG3/j;->P()LG3/j;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {p2, v0, v1}, LZ3/m;->c(Ljava/lang/Class;LG3/j;LG3/j;)LZ3/m;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-virtual {p1}, LG3/j;->o()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_7

    .line 95
    .line 96
    const-class v1, Ljava/util/ArrayList;

    .line 97
    .line 98
    if-eq p2, v1, :cond_6

    .line 99
    .line 100
    const-class v1, Ljava/util/LinkedList;

    .line 101
    .line 102
    if-eq p2, v1, :cond_6

    .line 103
    .line 104
    const-class v1, Ljava/util/HashSet;

    .line 105
    .line 106
    if-eq p2, v1, :cond_6

    .line 107
    .line 108
    const-class v1, Ljava/util/TreeSet;

    .line 109
    .line 110
    if-ne p2, v1, :cond_5

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    const-class v1, Ljava/util/EnumSet;

    .line 114
    .line 115
    if-ne v0, v1, :cond_7

    .line 116
    .line 117
    return-object p1

    .line 118
    :cond_6
    :goto_0
    invoke-virtual {p1}, LG3/j;->G()LG3/j;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {p2, v0}, LZ3/m;->b(Ljava/lang/Class;LG3/j;)LZ3/m;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    goto :goto_1

    .line 131
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Class;->getTypeParameters()[Ljava/lang/reflect/TypeVariable;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    array-length v0, v0

    .line 136
    if-nez v0, :cond_8

    .line 137
    .line 138
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 139
    .line 140
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    goto :goto_1

    .line 145
    :cond_8
    invoke-virtual {p0, p1, v0, p2}, LZ3/n;->a(LG3/j;ILjava/lang/Class;)LZ3/m;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p0, v2, p2, v0}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    :goto_1
    invoke-virtual {p2, p1}, LG3/j;->g0(LG3/j;)LG3/j;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    return-object p1

    .line 158
    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    const/4 v1, 0x2

    .line 165
    new-array v1, v1, [Ljava/lang/Object;

    .line 166
    .line 167
    const/4 v2, 0x0

    .line 168
    aput-object p2, v1, v2

    .line 169
    .line 170
    const/4 p2, 0x1

    .line 171
    aput-object p1, v1, p2

    .line 172
    .line 173
    const-string p1, "Class %s not subtype of %s"

    .line 174
    .line 175
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v0
.end method

.method public X(LE3/b;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LE3/b;->b()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1, p1, v0}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public Y(Ljava/lang/reflect/Type;)LG3/j;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, LZ3/n;->g:LZ3/m;

    .line 3
    .line 4
    invoke-virtual {p0, v0, p1, v1}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public Z(Ljava/lang/reflect/Type;LG3/j;)LG3/j;
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object p2, LZ3/n;->g:LZ3/m;

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p2}, LG3/j;->F()LZ3/m;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-class v2, Ljava/lang/Class;

    .line 15
    .line 16
    if-eq v1, v2, :cond_2

    .line 17
    .line 18
    move-object v3, v0

    .line 19
    move-object v0, p2

    .line 20
    move-object p2, v3

    .line 21
    :goto_0
    invoke-virtual {p2}, LZ3/m;->n()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {v0}, LG3/j;->R()LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {v0}, LG3/j;->F()LZ3/m;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object p2, v0

    .line 40
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p0, v0, p1, p2}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final a(LG3/j;ILjava/lang/Class;)LZ3/m;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "I",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/m;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, p2, [LZ3/h;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-ge v3, p2, :cond_0

    .line 7
    .line 8
    new-instance v4, LZ3/h;

    .line 9
    .line 10
    invoke-direct {v4, v3}, LZ3/h;-><init>(I)V

    .line 11
    .line 12
    .line 13
    aput-object v4, v1, v3

    .line 14
    .line 15
    add-int/2addr v3, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p3, v1}, LZ3/m;->e(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-virtual {p0, v4, p3, v3}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v3, v4}, LG3/j;->C(Ljava/lang/Class;)LG3/j;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eqz v3, :cond_4

    .line 35
    .line 36
    invoke-virtual {p0, p1, v3}, LZ3/n;->s(LG3/j;LG3/j;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-nez v3, :cond_3

    .line 41
    .line 42
    new-array p1, p2, [LG3/j;

    .line 43
    .line 44
    :goto_1
    if-ge v2, p2, :cond_2

    .line 45
    .line 46
    aget-object v3, v1, v2

    .line 47
    .line 48
    invoke-virtual {v3}, LZ3/h;->o0()LG3/j;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    invoke-static {}, LZ3/n;->m0()LG3/j;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    :cond_1
    aput-object v3, p1, v2

    .line 59
    .line 60
    add-int/2addr v2, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-static {p3, p1}, LZ3/m;->e(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    new-instance v0, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v1, "Failed to specialize base type "

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, LE3/a;->y()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p1, " as "

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, ", problem: "

    .line 99
    .line 100
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p2

    .line 114
    :cond_4
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    const/4 v1, 0x2

    .line 129
    new-array v1, v1, [Ljava/lang/Object;

    .line 130
    .line 131
    aput-object p1, v1, v2

    .line 132
    .line 133
    aput-object p3, v1, v0

    .line 134
    .line 135
    const-string p1, "Internal error: unable to locate supertype (%s) from resolved subtype %s"

    .line 136
    .line 137
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p2
.end method

.method public final b(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LZ3/m;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LZ3/n;->t()LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LG3/j;

    .line 29
    .line 30
    :goto_0
    invoke-static {p1, p2, p3, p4, v0}, LZ3/e;->z0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;)LZ3/e;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    new-instance p3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string p4, "Strange Collection type "

    .line 43
    .line 44
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, ": cannot determine type parameters"

    .line 55
    .line 56
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p2
.end method

.method public b0(Ljava/lang/reflect/Type;LZ3/m;)LG3/j;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public c(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LZ3/m;->n()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LZ3/n;->e(Ljava/lang/Class;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LZ3/n;->o(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public c0(Ljava/lang/reflect/Type;Ljava/lang/Class;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :goto_0
    invoke-virtual {p0, p1, p2}, LZ3/n;->Z(Ljava/lang/reflect/Type;LG3/j;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public d(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    const-string v0, "int"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const-string v0, "long"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    const-string v0, "float"

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_2
    const-string v0, "double"

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    sget-object p1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_3
    const-string v0, "boolean"

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    sget-object p1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_4
    const-string v0, "byte"

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    sget-object p1, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_5
    const-string v0, "char"

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    sget-object p1, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_6
    const-string v0, "short"

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_7

    .line 85
    .line 86
    sget-object p1, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 87
    .line 88
    return-object p1

    .line 89
    :cond_7
    const-string v0, "void"

    .line 90
    .line 91
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_8

    .line 96
    .line 97
    sget-object p1, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_8
    const/4 p1, 0x0

    .line 101
    return-object p1
.end method

.method public e(Ljava/lang/Class;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    sget-object v0, LZ3/n;->n:Ljava/lang/Class;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    sget-object p1, LZ3/n;->q:LZ3/k;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, LZ3/n;->o:Ljava/lang/Class;

    .line 15
    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    sget-object p1, LZ3/n;->r:LZ3/k;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    sget-object v0, LZ3/n;->p:Ljava/lang/Class;

    .line 22
    .line 23
    if-ne p1, v0, :cond_5

    .line 24
    .line 25
    sget-object p1, LZ3/n;->s:LZ3/k;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_2
    sget-object v0, LZ3/n;->h:Ljava/lang/Class;

    .line 29
    .line 30
    if-ne p1, v0, :cond_3

    .line 31
    .line 32
    sget-object p1, LZ3/n;->t:LZ3/k;

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_3
    sget-object v0, LZ3/n;->i:Ljava/lang/Class;

    .line 36
    .line 37
    if-ne p1, v0, :cond_4

    .line 38
    .line 39
    sget-object p1, LZ3/n;->u:LZ3/k;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_4
    sget-object v0, LZ3/n;->m:Ljava/lang/Class;

    .line 43
    .line 44
    if-ne p1, v0, :cond_5

    .line 45
    .line 46
    sget-object p1, LZ3/n;->y:LZ3/k;

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_5
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public e0(Ljava/lang/String;)Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LZ3/n;->d(Ljava/lang/String;)Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p0}, LZ3/n;->i0()Ljava/lang/ClassLoader;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Thread;->getContextClassLoader()Ljava/lang/ClassLoader;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_1
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :try_start_0
    invoke-virtual {p0, p1, v1, v0}, LZ3/n;->w(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    return-object p1

    .line 38
    :catch_0
    move-exception v0

    .line 39
    invoke-static {v0}, La4/h;->M(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v0, 0x0

    .line 45
    :goto_0
    :try_start_1
    invoke-virtual {p0, p1}, LZ3/n;->v(Ljava/lang/String;)Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    return-object p1

    .line 50
    :catch_1
    move-exception p1

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    invoke-static {p1}, La4/h;->M(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    :cond_3
    invoke-static {v0}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 58
    .line 59
    .line 60
    new-instance p1, Ljava/lang/ClassNotFoundException;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {p1, v1, v0}, Ljava/lang/ClassNotFoundException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method public f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    instance-of v2, p2, Ljava/lang/Class;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move-object p3, p2

    .line 8
    check-cast p3, Ljava/lang/Class;

    .line 9
    .line 10
    sget-object v2, LZ3/n;->g:LZ3/m;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p3, v2}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v2, p2, Ljava/lang/reflect/ParameterizedType;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    move-object v2, p2

    .line 22
    check-cast v2, Ljava/lang/reflect/ParameterizedType;

    .line 23
    .line 24
    invoke-virtual {p0, p1, v2, p3}, LZ3/n;->i(LZ3/c;Ljava/lang/reflect/ParameterizedType;LZ3/m;)LG3/j;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    instance-of v2, p2, LG3/j;

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    check-cast p2, LG3/j;

    .line 34
    .line 35
    return-object p2

    .line 36
    :cond_2
    instance-of v2, p2, Ljava/lang/reflect/GenericArrayType;

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    move-object v2, p2

    .line 41
    check-cast v2, Ljava/lang/reflect/GenericArrayType;

    .line 42
    .line 43
    invoke-virtual {p0, p1, v2, p3}, LZ3/n;->g(LZ3/c;Ljava/lang/reflect/GenericArrayType;LZ3/m;)LG3/j;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    instance-of v2, p2, Ljava/lang/reflect/TypeVariable;

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    move-object v2, p2

    .line 53
    check-cast v2, Ljava/lang/reflect/TypeVariable;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v2, p3}, LZ3/n;->j(LZ3/c;Ljava/lang/reflect/TypeVariable;LZ3/m;)LG3/j;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    instance-of v2, p2, Ljava/lang/reflect/WildcardType;

    .line 61
    .line 62
    if-eqz v2, :cond_8

    .line 63
    .line 64
    move-object v2, p2

    .line 65
    check-cast v2, Ljava/lang/reflect/WildcardType;

    .line 66
    .line 67
    invoke-virtual {p0, p1, v2, p3}, LZ3/n;->m(LZ3/c;Ljava/lang/reflect/WildcardType;LZ3/m;)LG3/j;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_0
    iget-object p3, p0, LZ3/n;->b:[LZ3/o;

    .line 72
    .line 73
    if-eqz p3, :cond_7

    .line 74
    .line 75
    invoke-virtual {p1}, LG3/j;->F()LZ3/m;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    if-nez p3, :cond_5

    .line 80
    .line 81
    sget-object p3, LZ3/n;->g:LZ3/m;

    .line 82
    .line 83
    :cond_5
    iget-object v2, p0, LZ3/n;->b:[LZ3/o;

    .line 84
    .line 85
    array-length v3, v2

    .line 86
    const/4 v4, 0x0

    .line 87
    :goto_1
    if-ge v4, v3, :cond_7

    .line 88
    .line 89
    aget-object v5, v2, v4

    .line 90
    .line 91
    invoke-virtual {v5, p1, p2, p3, p0}, LZ3/o;->a(LG3/j;Ljava/lang/reflect/Type;LZ3/m;LZ3/n;)LG3/j;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    add-int/2addr v4, v0

    .line 98
    move-object p1, v6

    .line 99
    goto :goto_1

    .line 100
    :cond_6
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    const/4 v2, 0x3

    .line 111
    new-array v2, v2, [Ljava/lang/Object;

    .line 112
    .line 113
    aput-object v5, v2, v1

    .line 114
    .line 115
    aput-object p3, v2, v0

    .line 116
    .line 117
    const/4 p3, 0x2

    .line 118
    aput-object p1, v2, p3

    .line 119
    .line 120
    const-string p1, "TypeModifier %s (of type %s) return null for type %s"

    .line 121
    .line 122
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p2

    .line 130
    :cond_7
    return-object p1

    .line 131
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 132
    .line 133
    new-instance p3, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v0, "Unrecognized Type: "

    .line 139
    .line 140
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    if-nez p2, :cond_9

    .line 144
    .line 145
    const-string p2, "[null]"

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_9
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    :goto_2
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1
.end method

.method public f0(LG3/j;Ljava/lang/Class;)[LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;)[",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, LG3/j;->C(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, LZ3/n;->e:[LG3/j;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p1}, LG3/j;->F()LZ3/m;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, LZ3/m;->p()[LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public g(LZ3/c;Ljava/lang/reflect/GenericArrayType;LZ3/m;)LG3/j;
    .locals 0

    .line 1
    invoke-interface {p2}, Ljava/lang/reflect/GenericArrayType;->getGenericComponentType()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1, p3}, LZ3/a;->o0(LG3/j;LZ3/m;)LZ3/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public g0(Ljava/lang/Class;Ljava/lang/Class;)[LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)[",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LZ3/n;->e(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    if-eqz p3, :cond_2

    .line 9
    .line 10
    invoke-virtual {p3}, LZ3/m;->n()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p3, p2}, LZ3/m;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    :goto_0
    move-object v0, p2

    .line 23
    :goto_1
    iget-object v1, p0, LZ3/n;->a:La4/q;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, La4/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, LG3/j;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_3
    if-nez p1, :cond_4

    .line 35
    .line 36
    new-instance p1, LZ3/c;

    .line 37
    .line 38
    invoke-direct {p1, p2}, LZ3/c;-><init>(Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_4
    invoke-virtual {p1, p2}, LZ3/c;->c(Ljava/lang/Class;)LZ3/c;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_5

    .line 47
    .line 48
    new-instance p1, LZ3/j;

    .line 49
    .line 50
    sget-object p3, LZ3/n;->g:LZ3/m;

    .line 51
    .line 52
    invoke-direct {p1, p2, p3}, LZ3/j;-><init>(Ljava/lang/Class;LZ3/m;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p1}, LZ3/c;->a(LZ3/j;)V

    .line 56
    .line 57
    .line 58
    return-object p1

    .line 59
    :cond_5
    invoke-virtual {p1, p2}, LZ3/c;->b(Ljava/lang/Class;)LZ3/c;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :goto_2
    invoke-virtual {p2}, Ljava/lang/Class;->isArray()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_6

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p2, p3}, LZ3/a;->o0(LG3/j;LZ3/m;)LZ3/a;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    goto/16 :goto_6

    .line 82
    .line 83
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Class;->isInterface()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_7

    .line 88
    .line 89
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->r(LZ3/c;Ljava/lang/Class;LZ3/m;)[LG3/j;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const/4 v3, 0x0

    .line 94
    :goto_3
    move-object v10, v2

    .line 95
    move-object v11, v3

    .line 96
    goto :goto_4

    .line 97
    :cond_7
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->q(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->r(LZ3/c;Ljava/lang/Class;LZ3/m;)[LG3/j;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    goto :goto_3

    .line 106
    :goto_4
    const-class v2, Ljava/util/Properties;

    .line 107
    .line 108
    if-ne p2, v2, :cond_8

    .line 109
    .line 110
    sget-object v9, LZ3/n;->t:LZ3/k;

    .line 111
    .line 112
    move-object v4, p2

    .line 113
    move-object v5, p3

    .line 114
    move-object v6, v11

    .line 115
    move-object v7, v10

    .line 116
    move-object v8, v9

    .line 117
    invoke-static/range {v4 .. v9}, LZ3/g;->C0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;)LZ3/g;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    goto :goto_5

    .line 122
    :cond_8
    if-eqz v11, :cond_9

    .line 123
    .line 124
    invoke-virtual {v11, p2, p3, v11, v10}, LG3/j;->b0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    :cond_9
    :goto_5
    if-nez v1, :cond_a

    .line 129
    .line 130
    move-object v2, p0

    .line 131
    move-object v3, p1

    .line 132
    move-object v4, p2

    .line 133
    move-object v5, p3

    .line 134
    move-object v6, v11

    .line 135
    move-object v7, v10

    .line 136
    invoke-virtual/range {v2 .. v7}, LZ3/n;->k(LZ3/c;Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    if-nez v1, :cond_a

    .line 141
    .line 142
    move-object v2, p0

    .line 143
    move-object v3, p1

    .line 144
    move-object v4, p2

    .line 145
    move-object v5, p3

    .line 146
    move-object v6, v11

    .line 147
    move-object v7, v10

    .line 148
    invoke-virtual/range {v2 .. v7}, LZ3/n;->l(LZ3/c;Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-nez v1, :cond_a

    .line 153
    .line 154
    invoke-virtual {p0, p2, p3, v11, v10}, LZ3/n;->o(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    goto :goto_6

    .line 159
    :cond_a
    move-object p2, v1

    .line 160
    :goto_6
    invoke-virtual {p1, p2}, LZ3/c;->d(LG3/j;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2}, LG3/j;->V()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-nez p1, :cond_b

    .line 168
    .line 169
    iget-object p1, p0, LZ3/n;->a:La4/q;

    .line 170
    .line 171
    invoke-virtual {p1, v0, p2}, La4/q;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    :cond_b
    return-object p2
.end method

.method public h0(Ljava/lang/Class;Ljava/lang/Class;LZ3/m;)[LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            ")[",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p3}, LZ3/n;->b0(Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, LZ3/n;->f0(LG3/j;Ljava/lang/Class;)[LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i(LZ3/c;Ljava/lang/reflect/ParameterizedType;LZ3/m;)LG3/j;
    .locals 5

    .line 1
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Class;

    .line 6
    .line 7
    sget-object v1, LZ3/n;->l:Ljava/lang/Class;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    sget-object p1, LZ3/n;->w:LZ3/k;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v1, LZ3/n;->j:Ljava/lang/Class;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    sget-object p1, LZ3/n;->v:LZ3/k;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    sget-object v1, LZ3/n;->k:Ljava/lang/Class;

    .line 22
    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    sget-object p1, LZ3/n;->x:LZ3/k;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_2
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const/4 v1, 0x0

    .line 33
    if-nez p2, :cond_3

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    array-length v2, p2

    .line 38
    :goto_0
    if-nez v2, :cond_4

    .line 39
    .line 40
    sget-object p2, LZ3/n;->g:LZ3/m;

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    new-array v3, v2, [LG3/j;

    .line 44
    .line 45
    :goto_1
    if-ge v1, v2, :cond_5

    .line 46
    .line 47
    aget-object v4, p2, v1

    .line 48
    .line 49
    invoke-virtual {p0, p1, v4, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    aput-object v4, v3, v1

    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    invoke-static {v0, v3}, LZ3/m;->e(Ljava/lang/Class;[LG3/j;)LZ3/m;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    :goto_2
    invoke-virtual {p0, p1, v0, p2}, LZ3/n;->h(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public i0()Ljava/lang/ClassLoader;
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/n;->d:Ljava/lang/ClassLoader;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(LZ3/c;Ljava/lang/reflect/TypeVariable;LZ3/m;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/reflect/TypeVariable<",
            "*>;",
            "LZ3/m;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/lang/reflect/TypeVariable;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p3, :cond_2

    .line 6
    .line 7
    invoke-virtual {p3, v0}, LZ3/m;->i(Ljava/lang/String;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual {p3, v0}, LZ3/m;->m(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    sget-object p1, LZ3/n;->u:LZ3/k;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-virtual {p3, v0}, LZ3/m;->q(Ljava/lang/String;)LZ3/m;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    monitor-enter p2

    .line 28
    :try_start_0
    invoke-interface {p2}, Ljava/lang/reflect/TypeVariable;->getBounds()[Ljava/lang/reflect/Type;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    const/4 p2, 0x0

    .line 34
    aget-object p2, v0, p2

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p1

    .line 44
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    new-instance p2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string p3, "Null `bindings` passed (type variable \""

    .line 52
    .line 53
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p3, "\")"

    .line 60
    .line 61
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public j0(LG3/j;LG3/j;)LG3/j;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p2

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    return-object p1

    .line 7
    :cond_1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_2

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    return-object p2

    .line 25
    :cond_3
    return-object p1
.end method

.method public k(LZ3/c;Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    sget-object p3, LZ3/n;->g:LZ3/m;

    .line 4
    .line 5
    :cond_0
    const-class p1, Ljava/util/Map;

    .line 6
    .line 7
    if-ne p2, p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p2, p3, p4, p5}, LZ3/n;->n(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_1
    const-class p1, Ljava/util/Collection;

    .line 15
    .line 16
    if-ne p2, p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0, p2, p3, p4, p5}, LZ3/n;->b(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_2
    const-class p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 24
    .line 25
    if-ne p2, p1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0, p2, p3, p4, p5}, LZ3/n;->p(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_3
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public l(LZ3/c;Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    array-length p1, p5

    .line 2
    const/4 v0, 0x0

    .line 3
    :goto_0
    if-ge v0, p1, :cond_1

    .line 4
    .line 5
    aget-object v1, p5, v0

    .line 6
    .line 7
    invoke-virtual {v1, p2, p3, p4, p5}, LG3/j;->b0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public l0(Ljava/lang/Class;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LZ3/n;->g:LZ3/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, v1, v1}, LZ3/n;->c(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public m(LZ3/c;Ljava/lang/reflect/WildcardType;LZ3/m;)LG3/j;
    .locals 1

    .line 1
    invoke-interface {p2}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object p2, p2, v0

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final n(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/Properties;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LZ3/n;->t:LZ3/k;

    .line 6
    .line 7
    :goto_0
    move-object v5, v0

    .line 8
    move-object v6, v5

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p2}, LZ3/m;->l()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, LG3/j;

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LG3/j;

    .line 36
    .line 37
    move-object v6, v0

    .line 38
    move-object v5, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    new-instance p3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string p4, "Strange Map type "

    .line 48
    .line 49
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p1, ": cannot determine type parameters"

    .line 60
    .line 61
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p2

    .line 72
    :cond_2
    invoke-virtual {p0}, LZ3/n;->t()LG3/j;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    move-object v1, p1

    .line 78
    move-object v2, p2

    .line 79
    move-object v3, p3

    .line 80
    move-object v4, p4

    .line 81
    invoke-static/range {v1 .. v6}, LZ3/g;->C0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;LG3/j;)LZ3/g;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1
.end method

.method public n0(La4/q;)LZ3/n;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/q<",
            "Ljava/lang/Object;",
            "LG3/j;",
            ">;)",
            "LZ3/n;"
        }
    .end annotation

    .line 1
    new-instance v0, LZ3/n;

    .line 2
    .line 3
    iget-object v1, p0, LZ3/n;->c:LZ3/p;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/n;->b:[LZ3/o;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/n;->d:Ljava/lang/ClassLoader;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, LZ3/n;-><init>(La4/q;LZ3/p;[LZ3/o;Ljava/lang/ClassLoader;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public o(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    new-instance v0, LZ3/k;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LZ3/k;-><init>(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o0(Ljava/lang/ClassLoader;)LZ3/n;
    .locals 4

    .line 1
    new-instance v0, LZ3/n;

    .line 2
    .line 3
    iget-object v1, p0, LZ3/n;->a:La4/q;

    .line 4
    .line 5
    iget-object v2, p0, LZ3/n;->c:LZ3/p;

    .line 6
    .line 7
    iget-object v3, p0, LZ3/n;->b:[LZ3/o;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p1}, LZ3/n;-><init>(La4/q;LZ3/p;[LZ3/o;Ljava/lang/ClassLoader;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final p(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;)LG3/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            "LG3/j;",
            "[",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LZ3/m;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LZ3/n;->t()LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LG3/j;

    .line 29
    .line 30
    :goto_0
    invoke-static {p1, p2, p3, p4, v0}, LZ3/i;->x0(Ljava/lang/Class;LZ3/m;LG3/j;[LG3/j;LG3/j;)LZ3/i;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    new-instance p3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string p4, "Strange Reference type "

    .line 43
    .line 44
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, ": cannot determine type parameters"

    .line 55
    .line 56
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p2
.end method

.method public q(LZ3/c;Ljava/lang/Class;LZ3/m;)LG3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, La4/h;->J(Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public q0(LZ3/o;)LZ3/n;
    .locals 5

    .line 1
    iget-object v0, p0, LZ3/n;->a:La4/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v2, p0, LZ3/n;->b:[LZ3/o;

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    new-array v0, v0, [LZ3/o;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object p1, v0, v2

    .line 17
    .line 18
    move-object v4, v1

    .line 19
    move-object v1, v0

    .line 20
    move-object v0, v4

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {v2, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, [LZ3/o;

    .line 28
    .line 29
    :goto_0
    new-instance p1, LZ3/n;

    .line 30
    .line 31
    iget-object v2, p0, LZ3/n;->c:LZ3/p;

    .line 32
    .line 33
    iget-object v3, p0, LZ3/n;->d:Ljava/lang/ClassLoader;

    .line 34
    .line 35
    invoke-direct {p1, v0, v2, v1, v3}, LZ3/n;-><init>(La4/q;LZ3/p;[LZ3/o;Ljava/lang/ClassLoader;)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public r(LZ3/c;Ljava/lang/Class;LZ3/m;)[LG3/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/c;",
            "Ljava/lang/Class<",
            "*>;",
            "LZ3/m;",
            ")[",
            "LG3/j;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, La4/h;->I(Ljava/lang/Class;)[Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    array-length v0, p2

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    array-length v0, p2

    .line 12
    new-array v1, v0, [LG3/j;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v0, :cond_1

    .line 16
    .line 17
    aget-object v3, p2, v2

    .line 18
    .line 19
    invoke-virtual {p0, p1, v3, p3}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    aput-object v3, v1, v2

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v1

    .line 29
    :cond_2
    :goto_1
    sget-object p1, LZ3/n;->e:[LG3/j;

    .line 30
    .line 31
    return-object p1
.end method

.method public final s(LG3/j;LG3/j;)Ljava/lang/String;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, LG3/j;->F()LZ3/m;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, LZ3/m;->l()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p2}, LG3/j;->F()LZ3/m;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, LZ3/m;->l()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    :goto_0
    if-ge v4, v2, :cond_4

    .line 25
    .line 26
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, LG3/j;

    .line 31
    .line 32
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    check-cast v6, LG3/j;

    .line 37
    .line 38
    invoke-virtual {p0, v5, v6}, LZ3/n;->u(LG3/j;LG3/j;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-nez v7, :cond_3

    .line 43
    .line 44
    const-class v7, Ljava/lang/Object;

    .line 45
    .line 46
    invoke-virtual {v5, v7}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    if-nez v4, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, LG3/j;->u()Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_1

    .line 60
    .line 61
    invoke-virtual {v6, v7}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-virtual {v5}, LG3/j;->t()Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_2

    .line 73
    .line 74
    invoke-virtual {v6}, LG3/j;->g()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v5, v7}, LG3/j;->Z(Ljava/lang/Class;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-eqz v7, :cond_2

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    add-int/2addr v4, v0

    .line 86
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {v5}, LE3/a;->y()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v6}, LE3/a;->y()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const/4 v4, 0x4

    .line 103
    new-array v4, v4, [Ljava/lang/Object;

    .line 104
    .line 105
    aput-object p1, v4, v3

    .line 106
    .line 107
    aput-object p2, v4, v0

    .line 108
    .line 109
    const/4 p1, 0x2

    .line 110
    aput-object v1, v4, p1

    .line 111
    .line 112
    const/4 p1, 0x3

    .line 113
    aput-object v2, v4, p1

    .line 114
    .line 115
    const-string p1, "Type parameter #%d/%d differs; can not specialize %s with %s"

    .line 116
    .line 117
    invoke-static {p1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    return-object p1

    .line 122
    :cond_3
    :goto_1
    add-int/2addr v4, v0

    .line 123
    goto :goto_0

    .line 124
    :cond_4
    const/4 p1, 0x0

    .line 125
    return-object p1
.end method

.method public t()LG3/j;
    .locals 1

    .line 1
    sget-object v0, LZ3/n;->u:LZ3/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u(LG3/j;LG3/j;)Z
    .locals 6

    .line 1
    instance-of v0, p2, LZ3/h;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p2, LZ3/h;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, LZ3/h;->q0(LG3/j;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eq v0, v2, :cond_1

    .line 22
    .line 23
    return v3

    .line 24
    :cond_1
    invoke-virtual {p1}, LG3/j;->F()LZ3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LZ3/m;->l()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2}, LG3/j;->F()LZ3/m;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, LZ3/m;->l()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v2, 0x0

    .line 45
    :goto_0
    if-ge v2, v0, :cond_3

    .line 46
    .line 47
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, LG3/j;

    .line 52
    .line 53
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, LG3/j;

    .line 58
    .line 59
    invoke-virtual {p0, v4, v5}, LZ3/n;->u(LG3/j;LG3/j;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    return v3

    .line 66
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return v1
.end method

.method public v(Ljava/lang/String;)Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x1

    .line 2
    invoke-static {p1, p2, p3}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public x()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ3/n;->a:La4/q;

    .line 2
    .line 3
    invoke-virtual {v0}, La4/q;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y(LG3/j;)LZ3/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, LZ3/a;->o0(LG3/j;LZ3/m;)LZ3/a;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public z(Ljava/lang/Class;)LZ3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LZ3/a;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, v0}, LZ3/n;->f(LZ3/c;Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-static {p1, v0}, LZ3/a;->o0(LG3/j;LZ3/m;)LZ3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
