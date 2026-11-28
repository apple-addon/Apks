.class public final LDi/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LGi/a;
.implements LGi/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LDi/t$a;,
        LDi/t$b;
    }
.end annotation


# static fields
.field public static final synthetic h:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LHi/N;

.field public final b:Ltj/i;

.field public final c:Luj/H;

.field public final d:Ltj/i;

.field public final e:Ltj/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/a<",
            "Ldj/c;",
            "LEi/e;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ltj/i;

.field public final g:Ltj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/g<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LFi/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LDi/t;

    .line 4
    .line 5
    const-string v2, "settings"

    .line 6
    .line 7
    const-string v3, "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "cloneableType"

    .line 20
    .line 21
    const-string v5, "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v5, "notConsideredDeprecation"

    .line 28
    .line 29
    const-string v6, "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"

    .line 30
    .line 31
    invoke-static {v1, v5, v6, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x3

    .line 36
    new-array v2, v2, [Lvi/l;

    .line 37
    .line 38
    aput-object v0, v2, v4

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    aput-object v3, v2, v0

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, LDi/t;->h:[Lvi/l;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(LHi/N;Ltj/c;LDi/j;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/t;->a:LHi/N;

    .line 5
    .line 6
    new-instance v0, Ltj/c$h;

    .line 7
    .line 8
    invoke-direct {v0, p2, p3}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LDi/t;->b:Ltj/i;

    .line 12
    .line 13
    new-instance p3, Ldj/c;

    .line 14
    .line 15
    const-string v0, "java.io"

    .line 16
    .line 17
    invoke-direct {p3, v0}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, LDi/u;

    .line 21
    .line 22
    invoke-direct {v2, p1, p3}, LHi/P;-><init>(LEi/D;Ldj/c;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Luj/E;

    .line 26
    .line 27
    new-instance p3, LDi/o;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-direct {p3, p0, v0}, LDi/o;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p1, p2, p3}, Luj/E;-><init>(Ltj/c;Loi/a;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v1, LHi/q;

    .line 41
    .line 42
    const-string p3, "Serializable"

    .line 43
    .line 44
    invoke-static {p3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    sget-object v4, LEi/B;->ABSTRACT:LEi/B;

    .line 49
    .line 50
    sget-object v5, LEi/f;->INTERFACE:LEi/f;

    .line 51
    .line 52
    move-object v6, p1

    .line 53
    check-cast v6, Ljava/util/Collection;

    .line 54
    .line 55
    move-object v7, p2

    .line 56
    invoke-direct/range {v1 .. v7}, LHi/q;-><init>(LEi/k;Ldj/f;LEi/B;LEi/f;Ljava/util/Collection;Ltj/c;)V

    .line 57
    .line 58
    .line 59
    sget-object p1, Lnj/l$b;->b:Lnj/l$b;

    .line 60
    .line 61
    sget-object p2, Lbi/z;->a:Lbi/z;

    .line 62
    .line 63
    const/4 p3, 0x0

    .line 64
    invoke-virtual {v1, p1, p2, p3}, LHi/q;->U(Lnj/l;Ljava/util/Set;LHi/o;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, LHi/d;->m()Luj/H;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string p2, "getDefaultType(...)"

    .line 72
    .line 73
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, LDi/t;->c:Luj/H;

    .line 77
    .line 78
    new-instance p1, LDi/l;

    .line 79
    .line 80
    invoke-direct {p1, p0, v7}, LDi/l;-><init>(LDi/t;Ltj/c;)V

    .line 81
    .line 82
    .line 83
    new-instance p2, Ltj/c$h;

    .line 84
    .line 85
    invoke-direct {p2, v7, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 86
    .line 87
    .line 88
    iput-object p2, p0, LDi/t;->d:Ltj/i;

    .line 89
    .line 90
    invoke-virtual {v7}, Ltj/c;->d()Ltj/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iput-object p1, p0, LDi/t;->e:Ltj/a;

    .line 95
    .line 96
    new-instance p1, LDi/m;

    .line 97
    .line 98
    const/4 p2, 0x0

    .line 99
    invoke-direct {p1, p0, p2}, LDi/m;-><init>(Ljava/lang/Object;I)V

    .line 100
    .line 101
    .line 102
    new-instance p2, Ltj/c$h;

    .line 103
    .line 104
    invoke-direct {p2, v7, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 105
    .line 106
    .line 107
    iput-object p2, p0, LDi/t;->f:Ltj/i;

    .line 108
    .line 109
    new-instance p1, LDi/n;

    .line 110
    .line 111
    invoke-direct {p1, p0}, LDi/n;-><init>(LDi/t;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7, p1}, Ltj/c;->e(Loi/l;)Ltj/c$k;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iput-object p1, p0, LDi/t;->g:Ltj/g;

    .line 119
    .line 120
    return-void
.end method


# virtual methods
.method public final a(LEi/e;Lsj/v;)Z
    .locals 2

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LDi/t;->f(LEi/e;)LRi/n;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p2}, LCk/b0;->getAnnotations()LFi/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LGi/d;->a:Ldj/c;

    .line 18
    .line 19
    invoke-interface {v0, v1}, LFi/g;->c0(Ldj/c;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p0}, LDi/t;->g()LDi/k$b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    invoke-static {p2, p0}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1}, LRi/n;->U()LRi/v;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p2}, LHi/s;->getName()Ldj/f;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const-string v1, "getName(...)"

    .line 47
    .line 48
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object v1, LMi/c;->FROM_BUILTINS:LMi/c;

    .line 52
    .line 53
    invoke-virtual {p1, p2, v1}, LRi/v;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Ljava/lang/Iterable;

    .line 58
    .line 59
    instance-of p2, p1, Ljava/util/Collection;

    .line 60
    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    move-object p2, p1

    .line 64
    check-cast p2, Ljava/util/Collection;

    .line 65
    .line 66
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    check-cast p2, LEi/a0;

    .line 88
    .line 89
    invoke-static {p2, p0}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_3

    .line 98
    .line 99
    :goto_0
    const/4 p0, 0x1

    .line 100
    return p0

    .line 101
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 102
    return p0
.end method

.method public final b(LEi/e;)Ljava/util/Collection;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/e;",
            ")",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "classDescriptor"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object v2, LDi/y;->a:Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    sget-object v2, LBi/s$a;->g:Ldj/d;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ldj/d;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    sget-object v3, LBi/s$a;->d0:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v3, v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    move v3, v0

    .line 34
    :goto_1
    iget-object v4, p0, LDi/t;->c:Luj/H;

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    sget-object p1, LDi/t;->h:[Lvi/l;

    .line 39
    .line 40
    aget-object p1, p1, v0

    .line 41
    .line 42
    iget-object p0, p0, LDi/t;->d:Ltj/i;

    .line 43
    .line 44
    invoke-static {p0, p1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Luj/H;

    .line 49
    .line 50
    const/4 p1, 0x2

    .line 51
    new-array p1, p1, [Luj/z;

    .line 52
    .line 53
    aput-object p0, p1, v1

    .line 54
    .line 55
    aput-object v4, p1, v0

    .line 56
    .line 57
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ljava/util/Collection;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_2
    invoke-virtual {p1, v2}, Ldj/d;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_5

    .line 69
    .line 70
    sget-object p0, LBi/s$a;->d0:Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    sget-object p0, LDi/c;->a:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {p1}, LDi/c;->f(Ldj/d;)Ldj/b;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-nez p0, :cond_4

    .line 86
    .line 87
    :catch_0
    move v0, v1

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :try_start_0
    invoke-virtual {p0}, Ldj/b;->a()Ldj/c;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 94
    .line 95
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    const-class p1, Ljava/io/Serializable;

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    :cond_5
    :goto_2
    if-eqz v0, :cond_6

    .line 108
    .line 109
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    check-cast p0, Ljava/util/Collection;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 117
    .line 118
    :goto_3
    return-object p0
.end method

.method public final c(LEi/e;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LDi/t;->g()LDi/k$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LDi/t;->f(LEi/e;)LRi/n;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, LRi/n;->U()LRi/v;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, LRi/L;->a()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-nez p0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v0, p0

    .line 33
    :cond_1
    :goto_0
    check-cast v0, Ljava/util/Collection;

    .line 34
    .line 35
    return-object v0
.end method

.method public final d(Ldj/f;LEi/e;)Ljava/util/Collection;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "LEi/e;",
            ")",
            "Ljava/util/Collection<",
            "LEi/a0;",
            ">;"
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
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    const-string v6, "name"

    .line 11
    .line 12
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v6, "classDescriptor"

    .line 16
    .line 17
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v6, LDi/a;->e:Ldj/f;

    .line 21
    .line 22
    invoke-virtual {v1, v6}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    sget-object v7, Lbi/x;->a:Lbi/x;

    .line 27
    .line 28
    sget-object v8, LDi/t;->h:[Lvi/l;

    .line 29
    .line 30
    if-eqz v6, :cond_4

    .line 31
    .line 32
    instance-of v6, v2, Lsj/j;

    .line 33
    .line 34
    if-eqz v6, :cond_4

    .line 35
    .line 36
    sget-object v6, LBi/m;->e:Ldj/f;

    .line 37
    .line 38
    sget-object v6, LBi/s$a;->g:Ldj/d;

    .line 39
    .line 40
    invoke-static {v2, v6}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-nez v6, :cond_0

    .line 45
    .line 46
    invoke-static {v2}, LBi/m;->s(LEi/h;)LBi/p;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    if-eqz v6, :cond_4

    .line 51
    .line 52
    :cond_0
    check-cast v2, Lsj/j;

    .line 53
    .line 54
    iget-object v3, v2, Lsj/j;->e:LYi/b;

    .line 55
    .line 56
    iget-object v3, v3, LYi/b;->Q:Ljava/util/List;

    .line 57
    .line 58
    const-string v5, "getFunctionList(...)"

    .line 59
    .line 60
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast v3, Ljava/lang/Iterable;

    .line 64
    .line 65
    instance-of v5, v3, Ljava/util/Collection;

    .line 66
    .line 67
    if-eqz v5, :cond_1

    .line 68
    .line 69
    move-object v5, v3

    .line 70
    check-cast v5, Ljava/util/Collection;

    .line 71
    .line 72
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_3

    .line 88
    .line 89
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, LYi/h;

    .line 94
    .line 95
    iget-object v6, v2, Lsj/j;->x:Lqj/n;

    .line 96
    .line 97
    iget-object v6, v6, Lqj/n;->b:Laj/c;

    .line 98
    .line 99
    iget v5, v5, LYi/h;->f:I

    .line 100
    .line 101
    invoke-static {v6, v5}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    sget-object v6, LDi/a;->e:Ldj/f;

    .line 106
    .line 107
    invoke-virtual {v5, v6}, Ldj/f;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_2

    .line 112
    .line 113
    return-object v7

    .line 114
    :cond_3
    :goto_0
    aget-object v3, v8, v4

    .line 115
    .line 116
    iget-object v0, v0, LDi/t;->d:Ltj/i;

    .line 117
    .line 118
    invoke-static {v0, v3}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Luj/H;

    .line 123
    .line 124
    invoke-virtual {v0}, Luj/z;->l()Lnj/l;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sget-object v3, LMi/c;->FROM_BUILTINS:LMi/c;

    .line 129
    .line 130
    invoke-interface {v0, v1, v3}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Ljava/lang/Iterable;

    .line 135
    .line 136
    invoke-static {v0}, Lbi/v;->y0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, LEi/a0;

    .line 141
    .line 142
    invoke-interface {v0}, LEi/v;->F0()LEi/v$a;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {v0, v2}, LEi/v$a;->k(LEi/e;)LEi/v$a;

    .line 147
    .line 148
    .line 149
    sget-object v1, LEi/q;->e:LEi/q$h;

    .line 150
    .line 151
    invoke-interface {v0, v1}, LEi/v$a;->p(LEi/r;)LEi/v$a;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2}, LHi/d;->m()Luj/H;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v0, v1}, LEi/v$a;->n(Luj/z;)LEi/v$a;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2}, LHi/d;->H0()LEi/X;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-interface {v0, v1}, LEi/v$a;->g(LEi/X;)LEi/v$a;

    .line 166
    .line 167
    .line 168
    invoke-interface {v0}, LEi/v$a;->build()LEi/v;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    check-cast v0, LEi/a0;

    .line 176
    .line 177
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Ljava/util/Collection;

    .line 182
    .line 183
    return-object v0

    .line 184
    :cond_4
    invoke-virtual {v0}, LDi/t;->g()LDi/k$b;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v2}, LDi/t;->f(LEi/e;)LRi/n;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    const/4 v10, 0x3

    .line 196
    const-string v11, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 197
    .line 198
    if-nez v6, :cond_5

    .line 199
    .line 200
    :goto_1
    const/16 v16, 0x0

    .line 201
    .line 202
    goto/16 :goto_d

    .line 203
    .line 204
    :cond_5
    invoke-static {v6}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 205
    .line 206
    .line 207
    move-result-object v12

    .line 208
    sget-object v13, LDi/b;->f:LDi/b;

    .line 209
    .line 210
    const-string v14, "builtIns"

    .line 211
    .line 212
    invoke-static {v13, v14}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-static {v12, v13}, LDi/d;->b(Ldj/c;LBi/m;)LEi/e;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    if-nez v12, :cond_6

    .line 220
    .line 221
    sget-object v12, Lbi/z;->a:Lbi/z;

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_6
    sget-object v14, LDi/c;->a:Ljava/lang/String;

    .line 225
    .line 226
    invoke-static {v12}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    sget-object v15, LDi/c;->k:Ljava/util/HashMap;

    .line 231
    .line 232
    invoke-virtual {v15, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v14

    .line 236
    check-cast v14, Ldj/c;

    .line 237
    .line 238
    if-nez v14, :cond_7

    .line 239
    .line 240
    invoke-static {v12}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 241
    .line 242
    .line 243
    move-result-object v12

    .line 244
    check-cast v12, Ljava/util/Collection;

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_7
    invoke-virtual {v13, v14}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 248
    .line 249
    .line 250
    move-result-object v13

    .line 251
    new-array v14, v3, [LEi/e;

    .line 252
    .line 253
    aput-object v12, v14, v5

    .line 254
    .line 255
    aput-object v13, v14, v4

    .line 256
    .line 257
    invoke-static {v14}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    check-cast v12, Ljava/util/Collection;

    .line 262
    .line 263
    :goto_2
    check-cast v12, Ljava/lang/Iterable;

    .line 264
    .line 265
    instance-of v13, v12, Ljava/util/List;

    .line 266
    .line 267
    if-eqz v13, :cond_9

    .line 268
    .line 269
    move-object v13, v12

    .line 270
    check-cast v13, Ljava/util/List;

    .line 271
    .line 272
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 273
    .line 274
    .line 275
    move-result v14

    .line 276
    if-eqz v14, :cond_8

    .line 277
    .line 278
    :goto_3
    const/4 v13, 0x0

    .line 279
    goto :goto_5

    .line 280
    :cond_8
    invoke-static {v4, v13}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v13

    .line 284
    goto :goto_5

    .line 285
    :cond_9
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 286
    .line 287
    .line 288
    move-result-object v13

    .line 289
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 290
    .line 291
    .line 292
    move-result v14

    .line 293
    if-nez v14, :cond_a

    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_a
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v14

    .line 300
    :goto_4
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 301
    .line 302
    .line 303
    move-result v15

    .line 304
    if-eqz v15, :cond_b

    .line 305
    .line 306
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v14

    .line 310
    goto :goto_4

    .line 311
    :cond_b
    move-object v13, v14

    .line 312
    :goto_5
    check-cast v13, LEi/e;

    .line 313
    .line 314
    if-nez v13, :cond_c

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_c
    sget v7, LDj/e;->c:I

    .line 318
    .line 319
    new-instance v7, Ljava/util/ArrayList;

    .line 320
    .line 321
    const/16 v14, 0xa

    .line 322
    .line 323
    invoke-static {v12, v14}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 324
    .line 325
    .line 326
    move-result v14

    .line 327
    invoke-direct {v7, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 328
    .line 329
    .line 330
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 331
    .line 332
    .line 333
    move-result-object v12

    .line 334
    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 335
    .line 336
    .line 337
    move-result v14

    .line 338
    if-eqz v14, :cond_d

    .line 339
    .line 340
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v14

    .line 344
    check-cast v14, LEi/e;

    .line 345
    .line 346
    invoke-static {v14}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 347
    .line 348
    .line 349
    move-result-object v14

    .line 350
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_d
    new-instance v12, LDj/e;

    .line 355
    .line 356
    invoke-direct {v12}, LDj/e;-><init>()V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v12, v7}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 360
    .line 361
    .line 362
    sget-object v7, LDi/c;->a:Ljava/lang/String;

    .line 363
    .line 364
    invoke-static {v2}, Lgj/h;->g(LEi/k;)Ldj/d;

    .line 365
    .line 366
    .line 367
    move-result-object v7

    .line 368
    sget-object v14, LDi/c;->j:Ljava/util/HashMap;

    .line 369
    .line 370
    invoke-virtual {v14, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    invoke-static {v6}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 375
    .line 376
    .line 377
    move-result-object v14

    .line 378
    new-instance v15, LDi/p;

    .line 379
    .line 380
    invoke-direct {v15, v6, v13}, LDi/p;-><init>(LRi/n;LEi/e;)V

    .line 381
    .line 382
    .line 383
    iget-object v6, v0, LDi/t;->e:Ltj/a;

    .line 384
    .line 385
    check-cast v6, Ltj/c$b;

    .line 386
    .line 387
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 388
    .line 389
    .line 390
    new-instance v13, Ltj/c$e;

    .line 391
    .line 392
    invoke-direct {v13, v14, v15}, Ltj/c$e;-><init>(Ldj/c;Loi/a;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v6, v13}, Ltj/c$j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v6

    .line 399
    if-eqz v6, :cond_23

    .line 400
    .line 401
    check-cast v6, LEi/e;

    .line 402
    .line 403
    invoke-interface {v6}, LEi/e;->W()Lnj/l;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    const-string v13, "getUnsubstitutedMemberScope(...)"

    .line 408
    .line 409
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    sget-object v13, LMi/c;->FROM_BUILTINS:LMi/c;

    .line 413
    .line 414
    invoke-interface {v6, v1, v13}, Lnj/l;->f(Ldj/f;LMi/a;)Ljava/util/Collection;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    check-cast v1, Ljava/lang/Iterable;

    .line 419
    .line 420
    new-instance v6, Ljava/util/ArrayList;

    .line 421
    .line 422
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 423
    .line 424
    .line 425
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 430
    .line 431
    .line 432
    move-result v13

    .line 433
    if-eqz v13, :cond_17

    .line 434
    .line 435
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v13

    .line 439
    move-object v14, v13

    .line 440
    check-cast v14, LEi/a0;

    .line 441
    .line 442
    invoke-interface {v14}, LEi/b;->getKind()LEi/b$a;

    .line 443
    .line 444
    .line 445
    move-result-object v15

    .line 446
    const/16 v16, 0x0

    .line 447
    .line 448
    sget-object v9, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 449
    .line 450
    if-eq v15, v9, :cond_f

    .line 451
    .line 452
    :cond_e
    :goto_8
    move v3, v5

    .line 453
    goto/16 :goto_c

    .line 454
    .line 455
    :cond_f
    invoke-interface {v14}, LEi/A;->getVisibility()LEi/r;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    invoke-virtual {v9}, LEi/r;->a()LEi/q0;

    .line 460
    .line 461
    .line 462
    move-result-object v9

    .line 463
    iget-boolean v9, v9, LEi/q0;->b:Z

    .line 464
    .line 465
    if-nez v9, :cond_10

    .line 466
    .line 467
    goto :goto_8

    .line 468
    :cond_10
    invoke-static {v14}, LBi/m;->D(LEi/v;)Z

    .line 469
    .line 470
    .line 471
    move-result v9

    .line 472
    if-eqz v9, :cond_11

    .line 473
    .line 474
    goto :goto_8

    .line 475
    :cond_11
    invoke-interface {v14}, LEi/b;->k()Ljava/util/Collection;

    .line 476
    .line 477
    .line 478
    move-result-object v9

    .line 479
    const-string v15, "getOverriddenDescriptors(...)"

    .line 480
    .line 481
    invoke-static {v9, v15}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    check-cast v9, Ljava/lang/Iterable;

    .line 485
    .line 486
    instance-of v15, v9, Ljava/util/Collection;

    .line 487
    .line 488
    if-eqz v15, :cond_12

    .line 489
    .line 490
    move-object v15, v9

    .line 491
    check-cast v15, Ljava/util/Collection;

    .line 492
    .line 493
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 494
    .line 495
    .line 496
    move-result v15

    .line 497
    if-eqz v15, :cond_12

    .line 498
    .line 499
    goto :goto_a

    .line 500
    :cond_12
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 501
    .line 502
    .line 503
    move-result-object v9

    .line 504
    :goto_9
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 505
    .line 506
    .line 507
    move-result v15

    .line 508
    if-eqz v15, :cond_14

    .line 509
    .line 510
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v15

    .line 514
    check-cast v15, LEi/v;

    .line 515
    .line 516
    invoke-interface {v15}, LEi/k;->d()LEi/k;

    .line 517
    .line 518
    .line 519
    move-result-object v15

    .line 520
    const-string v3, "getContainingDeclaration(...)"

    .line 521
    .line 522
    invoke-static {v15, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    invoke-static {v15}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    invoke-virtual {v12, v3}, LDj/e;->contains(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    if-eqz v3, :cond_13

    .line 534
    .line 535
    goto :goto_8

    .line 536
    :cond_13
    const/4 v3, 0x2

    .line 537
    goto :goto_9

    .line 538
    :cond_14
    :goto_a
    invoke-interface {v14}, LEi/k;->d()LEi/k;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    check-cast v3, LEi/e;

    .line 546
    .line 547
    invoke-static {v14, v10}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v9

    .line 551
    sget-object v15, LDi/y;->e:Ljava/util/LinkedHashSet;

    .line 552
    .line 553
    invoke-static {v3, v9}, Lcom/apple/android/music/library3/librarypin/p;->p(LEi/e;Ljava/lang/String;)Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-interface {v15, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v3

    .line 561
    xor-int/2addr v3, v7

    .line 562
    if-eqz v3, :cond_15

    .line 563
    .line 564
    move v3, v4

    .line 565
    goto :goto_b

    .line 566
    :cond_15
    invoke-static {v14}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    check-cast v3, Ljava/util/Collection;

    .line 571
    .line 572
    sget-object v9, LDi/q;->a:LDi/q;

    .line 573
    .line 574
    new-instance v14, LDi/r;

    .line 575
    .line 576
    invoke-direct {v14, v0, v5}, LDi/r;-><init>(Ljava/lang/Object;I)V

    .line 577
    .line 578
    .line 579
    invoke-static {v3, v9, v14}, LDj/a;->d(Ljava/util/Collection;LDj/a$c;Loi/l;)Ljava/lang/Boolean;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    const-string v9, "ifAny(...)"

    .line 584
    .line 585
    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 589
    .line 590
    .line 591
    move-result v3

    .line 592
    :goto_b
    if-nez v3, :cond_e

    .line 593
    .line 594
    move v3, v4

    .line 595
    :goto_c
    if-eqz v3, :cond_16

    .line 596
    .line 597
    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    :cond_16
    const/4 v3, 0x2

    .line 601
    goto/16 :goto_7

    .line 602
    .line 603
    :cond_17
    const/16 v16, 0x0

    .line 604
    .line 605
    move-object v7, v6

    .line 606
    :goto_d
    check-cast v7, Ljava/lang/Iterable;

    .line 607
    .line 608
    new-instance v1, Ljava/util/ArrayList;

    .line 609
    .line 610
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 611
    .line 612
    .line 613
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 614
    .line 615
    .line 616
    move-result-object v3

    .line 617
    :cond_18
    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 618
    .line 619
    .line 620
    move-result v6

    .line 621
    if-eqz v6, :cond_22

    .line 622
    .line 623
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v6

    .line 627
    check-cast v6, LEi/a0;

    .line 628
    .line 629
    invoke-interface {v6}, LEi/k;->d()LEi/k;

    .line 630
    .line 631
    .line 632
    move-result-object v7

    .line 633
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 634
    .line 635
    .line 636
    check-cast v7, LEi/e;

    .line 637
    .line 638
    invoke-static {v7, v2}, LDi/z;->a(LEi/e;LEi/e;)Luj/Z;

    .line 639
    .line 640
    .line 641
    move-result-object v7

    .line 642
    invoke-static {v7}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 643
    .line 644
    .line 645
    move-result-object v7

    .line 646
    invoke-interface {v6, v7}, LEi/v;->b(Luj/k0;)LEi/v;

    .line 647
    .line 648
    .line 649
    move-result-object v7

    .line 650
    const-string v9, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"

    .line 651
    .line 652
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    check-cast v7, LEi/a0;

    .line 656
    .line 657
    invoke-interface {v7}, LEi/v;->F0()LEi/v$a;

    .line 658
    .line 659
    .line 660
    move-result-object v7

    .line 661
    invoke-interface {v7, v2}, LEi/v$a;->k(LEi/e;)LEi/v$a;

    .line 662
    .line 663
    .line 664
    invoke-interface {v2}, LEi/e;->H0()LEi/X;

    .line 665
    .line 666
    .line 667
    move-result-object v9

    .line 668
    invoke-interface {v7, v9}, LEi/v$a;->g(LEi/X;)LEi/v$a;

    .line 669
    .line 670
    .line 671
    invoke-interface {v7}, LEi/v$a;->j()LEi/v$a;

    .line 672
    .line 673
    .line 674
    invoke-interface {v6}, LEi/k;->d()LEi/k;

    .line 675
    .line 676
    .line 677
    move-result-object v9

    .line 678
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    check-cast v9, LEi/e;

    .line 682
    .line 683
    invoke-static {v6, v10}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v12

    .line 687
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 688
    .line 689
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 690
    .line 691
    .line 692
    invoke-static {v9}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 693
    .line 694
    .line 695
    move-result-object v9

    .line 696
    check-cast v9, Ljava/util/Collection;

    .line 697
    .line 698
    new-instance v14, LDi/s;

    .line 699
    .line 700
    invoke-direct {v14, v0, v5}, LDi/s;-><init>(Ljava/lang/Object;I)V

    .line 701
    .line 702
    .line 703
    new-instance v15, LDi/v;

    .line 704
    .line 705
    invoke-direct {v15, v12, v13}, LDi/v;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/F;)V

    .line 706
    .line 707
    .line 708
    invoke-static {v9, v14, v15}, LDj/a;->b(Ljava/util/Collection;LDj/a$c;LDj/a$b;)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v9

    .line 712
    const-string v12, "dfs(...)"

    .line 713
    .line 714
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 715
    .line 716
    .line 717
    check-cast v9, LDi/t$a;

    .line 718
    .line 719
    sget-object v12, LDi/t$b;->a:[I

    .line 720
    .line 721
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 722
    .line 723
    .line 724
    move-result v9

    .line 725
    aget v9, v12, v9

    .line 726
    .line 727
    if-eq v9, v4, :cond_1f

    .line 728
    .line 729
    const/4 v12, 0x2

    .line 730
    if-eq v9, v12, :cond_1c

    .line 731
    .line 732
    if-eq v9, v10, :cond_1b

    .line 733
    .line 734
    const/4 v6, 0x4

    .line 735
    if-eq v9, v6, :cond_1a

    .line 736
    .line 737
    const/4 v6, 0x5

    .line 738
    if-ne v9, v6, :cond_19

    .line 739
    .line 740
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 741
    .line 742
    const/16 v17, 0x2

    .line 743
    .line 744
    goto/16 :goto_11

    .line 745
    .line 746
    :cond_19
    new-instance v0, Lai/n;

    .line 747
    .line 748
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 749
    .line 750
    .line 751
    throw v0

    .line 752
    :cond_1a
    move-object/from16 v6, v16

    .line 753
    .line 754
    const/16 v17, 0x2

    .line 755
    .line 756
    goto/16 :goto_12

    .line 757
    .line 758
    :cond_1b
    const/16 v17, 0x2

    .line 759
    .line 760
    aget-object v6, v8, v17

    .line 761
    .line 762
    iget-object v9, v0, LDi/t;->f:Ltj/i;

    .line 763
    .line 764
    invoke-static {v9, v6}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v6

    .line 768
    check-cast v6, LFi/g;

    .line 769
    .line 770
    invoke-interface {v7, v6}, LEi/v$a;->e(LFi/g;)LEi/v$a;

    .line 771
    .line 772
    .line 773
    goto/16 :goto_11

    .line 774
    .line 775
    :cond_1c
    move/from16 v17, v12

    .line 776
    .line 777
    invoke-interface {v6}, LEi/k;->getName()Ldj/f;

    .line 778
    .line 779
    .line 780
    move-result-object v9

    .line 781
    sget-object v12, LDi/w;->a:Ldj/f;

    .line 782
    .line 783
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 784
    .line 785
    .line 786
    move-result v12

    .line 787
    iget-object v13, v0, LDi/t;->g:Ltj/g;

    .line 788
    .line 789
    if-eqz v12, :cond_1d

    .line 790
    .line 791
    invoke-interface {v6}, LEi/k;->getName()Ldj/f;

    .line 792
    .line 793
    .line 794
    move-result-object v6

    .line 795
    invoke-virtual {v6}, Ldj/f;->e()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v6

    .line 799
    new-instance v9, Lkotlin/Pair;

    .line 800
    .line 801
    const-string v12, "first"

    .line 802
    .line 803
    invoke-direct {v9, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 804
    .line 805
    .line 806
    check-cast v13, Ltj/c$k;

    .line 807
    .line 808
    invoke-virtual {v13, v9}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v6

    .line 812
    check-cast v6, LFi/g;

    .line 813
    .line 814
    goto :goto_f

    .line 815
    :cond_1d
    sget-object v12, LDi/w;->b:Ldj/f;

    .line 816
    .line 817
    invoke-static {v9, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 818
    .line 819
    .line 820
    move-result v9

    .line 821
    if-eqz v9, :cond_1e

    .line 822
    .line 823
    invoke-interface {v6}, LEi/k;->getName()Ldj/f;

    .line 824
    .line 825
    .line 826
    move-result-object v6

    .line 827
    invoke-virtual {v6}, Ldj/f;->e()Ljava/lang/String;

    .line 828
    .line 829
    .line 830
    move-result-object v6

    .line 831
    new-instance v9, Lkotlin/Pair;

    .line 832
    .line 833
    const-string v12, "last"

    .line 834
    .line 835
    invoke-direct {v9, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 836
    .line 837
    .line 838
    check-cast v13, Ltj/c$k;

    .line 839
    .line 840
    invoke-virtual {v13, v9}, Ltj/c$k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v6

    .line 844
    check-cast v6, LFi/g;

    .line 845
    .line 846
    :goto_f
    invoke-interface {v7, v6}, LEi/v$a;->e(LFi/g;)LEi/v$a;

    .line 847
    .line 848
    .line 849
    goto :goto_11

    .line 850
    :cond_1e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 851
    .line 852
    new-instance v1, Ljava/lang/StringBuilder;

    .line 853
    .line 854
    const-string v2, "Unexpected name: "

    .line 855
    .line 856
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    invoke-interface {v6}, LEi/k;->getName()Ldj/f;

    .line 860
    .line 861
    .line 862
    move-result-object v2

    .line 863
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 864
    .line 865
    .line 866
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v1

    .line 870
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v1

    .line 874
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    throw v0

    .line 878
    :cond_1f
    const/16 v17, 0x2

    .line 879
    .line 880
    invoke-interface {v2}, LEi/e;->p()LEi/B;

    .line 881
    .line 882
    .line 883
    move-result-object v6

    .line 884
    sget-object v9, LEi/B;->FINAL:LEi/B;

    .line 885
    .line 886
    if-ne v6, v9, :cond_20

    .line 887
    .line 888
    invoke-interface {v2}, LEi/e;->getKind()LEi/f;

    .line 889
    .line 890
    .line 891
    move-result-object v6

    .line 892
    sget-object v9, LEi/f;->ENUM_CLASS:LEi/f;

    .line 893
    .line 894
    if-eq v6, v9, :cond_20

    .line 895
    .line 896
    move v6, v4

    .line 897
    goto :goto_10

    .line 898
    :cond_20
    move v6, v5

    .line 899
    :goto_10
    if-eqz v6, :cond_21

    .line 900
    .line 901
    move-object/from16 v6, v16

    .line 902
    .line 903
    goto :goto_12

    .line 904
    :cond_21
    invoke-interface {v7}, LEi/v$a;->b()LEi/v$a;

    .line 905
    .line 906
    .line 907
    :goto_11
    invoke-interface {v7}, LEi/v$a;->build()LEi/v;

    .line 908
    .line 909
    .line 910
    move-result-object v6

    .line 911
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 912
    .line 913
    .line 914
    check-cast v6, LEi/a0;

    .line 915
    .line 916
    :goto_12
    if-eqz v6, :cond_18

    .line 917
    .line 918
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 919
    .line 920
    .line 921
    goto/16 :goto_e

    .line 922
    .line 923
    :cond_22
    return-object v1

    .line 924
    :cond_23
    const/16 v16, 0x0

    .line 925
    .line 926
    invoke-static {v10}, Ltj/c$b;->a(I)V

    .line 927
    .line 928
    .line 929
    throw v16
.end method

.method public final e(LEi/e;)Ljava/util/Collection;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LEi/e;",
            ")",
            "Ljava/util/Collection<",
            "LEi/d;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LEi/e;->getKind()LEi/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, LEi/f;->CLASS:LEi/f;

    .line 11
    .line 12
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 13
    .line 14
    if-ne v0, v1, :cond_b

    .line 15
    .line 16
    invoke-virtual {p0}, LDi/t;->g()LDi/k$b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, LDi/t;->f(LEi/e;)LRi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    invoke-static {v0}, Lkj/d;->g(LEi/k;)Ldj/c;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v3, LDi/b;->f:LDi/b;

    .line 36
    .line 37
    invoke-static {v1, v3}, LDi/d;->b(Ldj/c;LBi/m;)LEi/e;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_1
    invoke-static {v1, v0}, LDi/z;->a(LEi/e;LEi/e;)Luj/Z;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v2}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iget-object v3, v0, LRi/n;->Q:LRi/v;

    .line 54
    .line 55
    iget-object v3, v3, LRi/v;->q:Ltj/i;

    .line 56
    .line 57
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/util/List;

    .line 62
    .line 63
    check-cast v3, Ljava/lang/Iterable;

    .line 64
    .line 65
    new-instance v4, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    const/4 v6, 0x3

    .line 79
    if-eqz v5, :cond_8

    .line 80
    .line 81
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    move-object v7, v5

    .line 86
    check-cast v7, LEi/d;

    .line 87
    .line 88
    invoke-interface {v7}, LEi/A;->getVisibility()LEi/r;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    invoke-virtual {v8}, LEi/r;->a()LEi/q0;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    iget-boolean v8, v8, LEi/q0;->b:Z

    .line 97
    .line 98
    if-eqz v8, :cond_2

    .line 99
    .line 100
    invoke-interface {v1}, LEi/e;->f()Ljava/util/Collection;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    const-string v9, "getConstructors(...)"

    .line 105
    .line 106
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    check-cast v8, Ljava/lang/Iterable;

    .line 110
    .line 111
    instance-of v9, v8, Ljava/util/Collection;

    .line 112
    .line 113
    if-eqz v9, :cond_3

    .line 114
    .line 115
    move-object v9, v8

    .line 116
    check-cast v9, Ljava/util/Collection;

    .line 117
    .line 118
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_3

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    :cond_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-eqz v9, :cond_5

    .line 134
    .line 135
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    check-cast v9, LEi/d;

    .line 140
    .line 141
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {v7, v2}, LEi/j;->b(Luj/k0;)LEi/j;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    invoke-static {v9, v10}, Lgj/l;->j(LEi/a;LEi/a;)Lgj/l$c$a;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    sget-object v10, Lgj/l$c$a;->OVERRIDABLE:Lgj/l$c$a;

    .line 153
    .line 154
    if-ne v9, v10, :cond_4

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_5
    :goto_1
    invoke-interface {v7}, LEi/a;->g()Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    const/4 v9, 0x1

    .line 166
    if-ne v8, v9, :cond_7

    .line 167
    .line 168
    invoke-interface {v7}, LEi/a;->g()Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    const-string v9, "getValueParameters(...)"

    .line 173
    .line 174
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-static {v8}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    check-cast v8, LEi/n0;

    .line 182
    .line 183
    invoke-interface {v8}, LEi/m0;->getType()Luj/z;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    invoke-virtual {v8}, Luj/z;->n0()Luj/Y;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    invoke-interface {v8}, Luj/Y;->d()LEi/h;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    if-eqz v8, :cond_6

    .line 196
    .line 197
    invoke-static {v8}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    goto :goto_2

    .line 202
    :cond_6
    const/4 v8, 0x0

    .line 203
    :goto_2
    invoke-static {p1}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    if-eqz v8, :cond_7

    .line 212
    .line 213
    goto/16 :goto_0

    .line 214
    .line 215
    :cond_7
    invoke-static {v7}, LBi/m;->D(LEi/v;)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    if-nez v8, :cond_2

    .line 220
    .line 221
    sget-object v8, LDi/y;->f:Ljava/util/LinkedHashSet;

    .line 222
    .line 223
    invoke-static {v7, v6}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-static {v0, v6}, Lcom/apple/android/music/library3/librarypin/p;->p(LEi/e;Ljava/lang/String;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    invoke-interface {v8, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    if-nez v6, :cond_2

    .line 236
    .line 237
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :cond_8
    new-instance v1, Ljava/util/ArrayList;

    .line 243
    .line 244
    const/16 v3, 0xa

    .line 245
    .line 246
    invoke-static {v4, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-eqz v4, :cond_a

    .line 262
    .line 263
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    check-cast v4, LEi/d;

    .line 268
    .line 269
    invoke-interface {v4}, LEi/v;->F0()LEi/v$a;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    invoke-interface {v5, p1}, LEi/v$a;->k(LEi/e;)LEi/v$a;

    .line 274
    .line 275
    .line 276
    invoke-interface {p1}, LEi/e;->m()Luj/H;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    invoke-interface {v5, v7}, LEi/v$a;->n(Luj/z;)LEi/v$a;

    .line 281
    .line 282
    .line 283
    invoke-interface {v5}, LEi/v$a;->j()LEi/v$a;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2}, Luj/k0;->g()Luj/g0;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    invoke-interface {v5, v7}, LEi/v$a;->m(Luj/g0;)LEi/v$a;

    .line 291
    .line 292
    .line 293
    sget-object v7, LDi/y;->g:Ljava/util/LinkedHashSet;

    .line 294
    .line 295
    invoke-static {v4, v6}, LWi/y;->a(LEi/v;I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    invoke-static {v0, v4}, Lcom/apple/android/music/library3/librarypin/p;->p(LEi/e;Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-interface {v7, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    if-nez v4, :cond_9

    .line 308
    .line 309
    sget-object v4, LDi/t;->h:[Lvi/l;

    .line 310
    .line 311
    const/4 v7, 0x2

    .line 312
    aget-object v4, v4, v7

    .line 313
    .line 314
    iget-object v7, p0, LDi/t;->f:Ltj/i;

    .line 315
    .line 316
    invoke-static {v7, v4}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    check-cast v4, LFi/g;

    .line 321
    .line 322
    invoke-interface {v5, v4}, LEi/v$a;->e(LFi/g;)LEi/v$a;

    .line 323
    .line 324
    .line 325
    :cond_9
    invoke-interface {v5}, LEi/v$a;->build()LEi/v;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"

    .line 330
    .line 331
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    check-cast v4, LEi/d;

    .line 335
    .line 336
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    goto :goto_3

    .line 340
    :cond_a
    return-object v1

    .line 341
    :cond_b
    :goto_4
    return-object v2
.end method

.method public final f(LEi/e;)LRi/n;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    sget-object v1, LBi/m;->e:Ldj/f;

    .line 5
    .line 6
    sget-object v1, LBi/s$a;->a:Ldj/d;

    .line 7
    .line 8
    invoke-static {p1, v1}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p1}, LBi/m;->K(LEi/h;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {p1}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Ldj/d;->d()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget-object v1, LDi/c;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p1}, LDi/c;->f(Ldj/d;)Ldj/b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_4

    .line 40
    .line 41
    invoke-virtual {p1}, Ldj/b;->a()Ldj/c;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-virtual {p0}, LDi/t;->g()LDi/k$b;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget-object p0, p0, LDi/k$b;->a:LHi/N;

    .line 53
    .line 54
    sget-object v1, LMi/c;->FROM_BUILTINS:LMi/c;

    .line 55
    .line 56
    invoke-static {p0, p1, v1}, LBj/a;->n(LHi/N;Ldj/c;LMi/c;)LEi/e;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    instance-of p1, p0, LRi/n;

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    check-cast p0, LRi/n;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    :goto_0
    return-object v0

    .line 68
    :cond_5
    const/16 p0, 0x6c

    .line 69
    .line 70
    invoke-static {p0}, LBi/m;->a(I)V

    .line 71
    .line 72
    .line 73
    throw v0
.end method

.method public final g()LDi/k$b;
    .locals 2

    .line 1
    sget-object v0, LDi/t;->h:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LDi/t;->b:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LDi/k$b;

    .line 13
    .line 14
    return-object p0
.end method
