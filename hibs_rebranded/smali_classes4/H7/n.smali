.class public LH7/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH7/n$b;,
        LH7/n$c;
    }
.end annotation


# static fields
.field public static final k:LH7/p;

.field public static final l:LH7/p;

.field public static m:[Ljava/lang/Class;

.field public static n:[Ljava/lang/Class;

.field public static o:[Ljava/lang/Class;

.field public static final p:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Class;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final q:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Class;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field public a:Ljava/lang/String;

.field public b:LI7/d;

.field public c:Ljava/lang/reflect/Method;

.field public d:Ljava/lang/reflect/Method;

.field public e:Ljava/lang/Class;

.field public f:LH7/k;

.field public final g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public final h:[Ljava/lang/Object;

.field public i:LH7/p;

.field public j:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, LH7/h;

    .line 2
    .line 3
    invoke-direct {v0}, LH7/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH7/n;->k:LH7/p;

    .line 7
    .line 8
    new-instance v0, LH7/f;

    .line 9
    .line 10
    invoke-direct {v0}, LH7/f;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LH7/n;->l:LH7/p;

    .line 14
    .line 15
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 16
    .line 17
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 18
    .line 19
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 20
    .line 21
    const/4 v3, 0x6

    .line 22
    new-array v4, v3, [Ljava/lang/Class;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    aput-object v0, v4, v5

    .line 26
    .line 27
    const-class v6, Ljava/lang/Float;

    .line 28
    .line 29
    const/4 v7, 0x1

    .line 30
    aput-object v6, v4, v7

    .line 31
    .line 32
    const/4 v8, 0x2

    .line 33
    aput-object v1, v4, v8

    .line 34
    .line 35
    const/4 v9, 0x3

    .line 36
    aput-object v2, v4, v9

    .line 37
    .line 38
    const-class v10, Ljava/lang/Double;

    .line 39
    .line 40
    const/4 v11, 0x4

    .line 41
    aput-object v10, v4, v11

    .line 42
    .line 43
    const-class v12, Ljava/lang/Integer;

    .line 44
    .line 45
    const/4 v13, 0x5

    .line 46
    aput-object v12, v4, v13

    .line 47
    .line 48
    sput-object v4, LH7/n;->m:[Ljava/lang/Class;

    .line 49
    .line 50
    new-array v4, v3, [Ljava/lang/Class;

    .line 51
    .line 52
    aput-object v2, v4, v5

    .line 53
    .line 54
    aput-object v12, v4, v7

    .line 55
    .line 56
    aput-object v0, v4, v8

    .line 57
    .line 58
    aput-object v1, v4, v9

    .line 59
    .line 60
    aput-object v6, v4, v11

    .line 61
    .line 62
    aput-object v10, v4, v13

    .line 63
    .line 64
    sput-object v4, LH7/n;->n:[Ljava/lang/Class;

    .line 65
    .line 66
    new-array v3, v3, [Ljava/lang/Class;

    .line 67
    .line 68
    aput-object v1, v3, v5

    .line 69
    .line 70
    aput-object v10, v3, v7

    .line 71
    .line 72
    aput-object v0, v3, v8

    .line 73
    .line 74
    aput-object v2, v3, v9

    .line 75
    .line 76
    aput-object v6, v3, v11

    .line 77
    .line 78
    aput-object v12, v3, v13

    .line 79
    .line 80
    sput-object v3, LH7/n;->o:[Ljava/lang/Class;

    .line 81
    .line 82
    new-instance v0, Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 85
    .line 86
    .line 87
    sput-object v0, LH7/n;->p:Ljava/util/HashMap;

    .line 88
    .line 89
    new-instance v0, Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 92
    .line 93
    .line 94
    sput-object v0, LH7/n;->q:Ljava/util/HashMap;

    .line 95
    .line 96
    return-void
.end method

.method public constructor <init>(LI7/d;)V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 12
    iput-object v0, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 13
    iput-object v0, p0, LH7/n;->f:LH7/k;

    .line 14
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, LH7/n;->g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    const/4 v0, 0x1

    .line 15
    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 16
    iput-object p1, p0, LH7/n;->b:LI7/d;

    if-eqz p1, :cond_0

    .line 17
    invoke-virtual {p1}, LI7/d;->b()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LH7/n;->a:Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(LI7/d;LH7/n$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LH7/n;-><init>(LI7/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 5
    iput-object v0, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 6
    iput-object v0, p0, LH7/n;->f:LH7/k;

    .line 7
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, LH7/n;->g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 9
    iput-object p1, p0, LH7/n;->a:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LH7/n$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LH7/n;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :cond_1
    :goto_0
    return-object p0
.end method

.method public static varargs h(LI7/d;[F)LH7/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/d<",
            "*",
            "Ljava/lang/Float;",
            ">;[F)",
            "LH7/n;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/n$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/n$b;-><init>(LI7/d;[F)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs i(Ljava/lang/String;[F)LH7/n;
    .locals 1

    .line 1
    new-instance v0, LH7/n$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/n$b;-><init>(Ljava/lang/String;[F)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs j(LI7/d;[I)LH7/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/d<",
            "*",
            "Ljava/lang/Integer;",
            ">;[I)",
            "LH7/n;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/n$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/n$c;-><init>(LI7/d;[I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs k(Ljava/lang/String;[I)LH7/n;
    .locals 1

    .line 1
    new-instance v0, LH7/n$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LH7/n$c;-><init>(Ljava/lang/String;[I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static varargs l(LI7/d;[LH7/j;)LH7/n;
    .locals 2

    .line 1
    invoke-static {p1}, LH7/k;->e([LH7/j;)LH7/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LH7/i;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance p1, LH7/n$c;

    .line 10
    .line 11
    check-cast v0, LH7/i;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, LH7/n$c;-><init>(LI7/d;LH7/i;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    instance-of v1, v0, LH7/g;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance p1, LH7/n$b;

    .line 22
    .line 23
    check-cast v0, LH7/g;

    .line 24
    .line 25
    invoke-direct {p1, p0, v0}, LH7/n$b;-><init>(LI7/d;LH7/g;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    new-instance v1, LH7/n;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LH7/n;-><init>(LI7/d;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, LH7/n;->f:LH7/k;

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    aget-object p0, p1, p0

    .line 38
    .line 39
    invoke-virtual {p0}, LH7/j;->d()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iput-object p0, v1, LH7/n;->e:Ljava/lang/Class;

    .line 44
    .line 45
    return-object v1
.end method

.method public static varargs m(Ljava/lang/String;[LH7/j;)LH7/n;
    .locals 2

    .line 1
    invoke-static {p1}, LH7/k;->e([LH7/j;)LH7/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LH7/i;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance p1, LH7/n$c;

    .line 10
    .line 11
    check-cast v0, LH7/i;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, LH7/n$c;-><init>(Ljava/lang/String;LH7/i;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    instance-of v1, v0, LH7/g;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    new-instance p1, LH7/n$b;

    .line 22
    .line 23
    check-cast v0, LH7/g;

    .line 24
    .line 25
    invoke-direct {p1, p0, v0}, LH7/n$b;-><init>(Ljava/lang/String;LH7/g;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    new-instance v1, LH7/n;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LH7/n;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, LH7/n;->f:LH7/k;

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    aget-object p0, p1, p0

    .line 38
    .line 39
    invoke-virtual {p0}, LH7/j;->d()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iput-object p0, v1, LH7/n;->e:Ljava/lang/Class;

    .line 44
    .line 45
    return-object v1
.end method

.method public static varargs n(LI7/d;LH7/p;[Ljava/lang/Object;)LH7/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LI7/d;",
            "LH7/p<",
            "TV;>;[TV;)",
            "LH7/n;"
        }
    .end annotation

    .line 1
    new-instance v0, LH7/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LH7/n;-><init>(LI7/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/n;->v([Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LH7/n;->r(LH7/p;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static varargs o(Ljava/lang/String;LH7/p;[Ljava/lang/Object;)LH7/n;
    .locals 1

    .line 1
    new-instance v0, LH7/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LH7/n;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, LH7/n;->v([Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LH7/n;->r(LH7/p;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/Class;)V
    .locals 3

    .line 1
    sget-object v0, LH7/n;->p:Ljava/util/HashMap;

    .line 2
    .line 3
    const-string v1, "set"

    .line 4
    .line 5
    iget-object v2, p0, LH7/n;->e:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1, v2}, LH7/n;->C(Ljava/lang/Class;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 12
    .line 13
    return-void
.end method

.method public B(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LH7/n;->b:LI7/d;

    .line 2
    .line 3
    const-string v1, "PropertyValuesHolder"

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v0, p1}, LI7/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LH7/n;->f:LH7/k;

    .line 11
    .line 12
    iget-object v0, v0, LH7/k;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, LH7/j;

    .line 29
    .line 30
    invoke-virtual {v2}, LH7/j;->f()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_0

    .line 35
    .line 36
    iget-object v3, p0, LH7/n;->b:LI7/d;

    .line 37
    .line 38
    invoke-virtual {v3, p1}, LI7/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, LH7/j;->o(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void

    .line 47
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "No such property ("

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, LH7/n;->b:LI7/d;

    .line 58
    .line 59
    invoke-virtual {v2}, LI7/d;->b()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v2, ") on target object "

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v2, ". Trying reflection instead"

    .line 75
    .line 76
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    iput-object v0, p0, LH7/n;->b:LI7/d;

    .line 88
    .line 89
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v2, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 94
    .line 95
    if-nez v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {p0, v0}, LH7/n;->A(Ljava/lang/Class;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    iget-object v2, p0, LH7/n;->f:LH7/k;

    .line 101
    .line 102
    iget-object v2, v2, LH7/k;->e:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_6

    .line 113
    .line 114
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, LH7/j;

    .line 119
    .line 120
    invoke-virtual {v3}, LH7/j;->f()Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-nez v4, :cond_4

    .line 125
    .line 126
    iget-object v4, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 127
    .line 128
    if-nez v4, :cond_5

    .line 129
    .line 130
    invoke-virtual {p0, v0}, LH7/n;->z(Ljava/lang/Class;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    :try_start_1
    iget-object v4, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    new-array v5, v5, [Ljava/lang/Object;

    .line 137
    .line 138
    invoke-virtual {v4, p1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v3, v4}, LH7/j;->o(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :catch_1
    move-exception v3

    .line 147
    goto :goto_2

    .line 148
    :catch_2
    move-exception v3

    .line 149
    goto :goto_3

    .line 150
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :goto_3
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_6
    return-void
.end method

.method public final C(Ljava/lang/Class;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class;",
            "Ljava/util/HashMap<",
            "Ljava/lang/Class;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;>;",
            "Ljava/lang/String;",
            "Ljava/lang/Class;",
            ")",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LH7/n;->g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/util/HashMap;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, LH7/n;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/reflect/Method;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    if-nez v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, p1, p3, p4}, LH7/n;->e(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    new-instance v0, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p1, p0, LH7/n;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object p1, p0, LH7/n;->g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 58
    .line 59
    .line 60
    return-object v1

    .line 61
    :goto_1
    iget-object p2, p0, LH7/n;->g:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 68
    .line 69
    .line 70
    throw p1
.end method

.method public E(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH7/n;->f:LH7/k;

    .line 2
    .line 3
    iget-object v0, v0, LH7/k;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LH7/j;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, LH7/n;->F(Ljava/lang/Object;LH7/j;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final F(Ljava/lang/Object;LH7/j;)V
    .locals 3

    .line 1
    const-string v0, "PropertyValuesHolder"

    .line 2
    .line 3
    iget-object v1, p0, LH7/n;->b:LI7/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, p1}, LI7/d;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p2, v1}, LH7/j;->o(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    :try_start_0
    iget-object v1, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, LH7/n;->z(Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :catch_1
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    :goto_0
    iget-object v1, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    new-array v2, v2, [Ljava/lang/Object;

    .line 34
    .line 35
    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2, p1}, LH7/j;->o(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    :goto_3
    return-void
.end method

.method public a(F)V
    .locals 1

    .line 1
    iget-object v0, p0, LH7/n;->f:LH7/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH7/k;->b(F)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LH7/n;->j:Ljava/lang/Object;

    .line 8
    .line 9
    return-void
.end method

.method public b()LH7/n;
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LH7/n;

    .line 6
    .line 7
    iget-object v1, p0, LH7/n;->a:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v1, v0, LH7/n;->a:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, LH7/n;->b:LI7/d;

    .line 12
    .line 13
    iput-object v1, v0, LH7/n;->b:LI7/d;

    .line 14
    .line 15
    iget-object v1, p0, LH7/n;->f:LH7/k;

    .line 16
    .line 17
    invoke-virtual {v1}, LH7/k;->a()LH7/k;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, LH7/n;->f:LH7/k;

    .line 22
    .line 23
    iget-object v1, p0, LH7/n;->i:LH7/p;

    .line 24
    .line 25
    iput-object v1, v0, LH7/n;->i:LH7/p;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :catch_0
    const/4 v0, 0x0

    .line 29
    return-object v0
.end method

.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/n;->j:Ljava/lang/Object;

    .line 2
    .line 3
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
    invoke-virtual {p0}, LH7/n;->b()LH7/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final e(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LH7/n;->a:Ljava/lang/String;

    .line 3
    .line 4
    invoke-static {p2, v1}, LH7/n;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const-string v1, "PropertyValuesHolder"

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p1, p2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :catch_0
    move-exception p3

    .line 21
    :try_start_1
    invoke-virtual {p1, p2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :catch_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string p2, "Couldn\'t find no-arg method for property "

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, LH7/n;->a:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p2, ": "

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_0
    new-array p3, v2, [Ljava/lang/Class;

    .line 62
    .line 63
    iget-object v4, p0, LH7/n;->e:Ljava/lang/Class;

    .line 64
    .line 65
    const-class v5, Ljava/lang/Float;

    .line 66
    .line 67
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_1

    .line 72
    .line 73
    sget-object v4, LH7/n;->m:[Ljava/lang/Class;

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget-object v4, p0, LH7/n;->e:Ljava/lang/Class;

    .line 77
    .line 78
    const-class v5, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_2

    .line 85
    .line 86
    sget-object v4, LH7/n;->n:[Ljava/lang/Class;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    iget-object v4, p0, LH7/n;->e:Ljava/lang/Class;

    .line 90
    .line 91
    const-class v5, Ljava/lang/Double;

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    sget-object v4, LH7/n;->o:[Ljava/lang/Class;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    iget-object v4, p0, LH7/n;->e:Ljava/lang/Class;

    .line 103
    .line 104
    new-array v5, v2, [Ljava/lang/Class;

    .line 105
    .line 106
    aput-object v4, v5, v0

    .line 107
    .line 108
    move-object v4, v5

    .line 109
    :goto_0
    array-length v5, v4

    .line 110
    const/4 v6, 0x0

    .line 111
    :goto_1
    if-ge v6, v5, :cond_4

    .line 112
    .line 113
    aget-object v7, v4, v6

    .line 114
    .line 115
    aput-object v7, p3, v0

    .line 116
    .line 117
    :try_start_2
    invoke-virtual {p1, p2, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    iput-object v7, p0, LH7/n;->e:Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_2

    .line 122
    .line 123
    return-object v3

    .line 124
    :catch_2
    :try_start_3
    invoke-virtual {p1, p2, p3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v3, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 129
    .line 130
    .line 131
    iput-object v7, p0, LH7/n;->e:Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_3} :catch_3

    .line 132
    .line 133
    return-object v3

    .line 134
    :catch_3
    add-int/2addr v6, v2

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string p2, "Couldn\'t find setter/getter for property "

    .line 142
    .line 143
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    iget-object p2, p0, LH7/n;->a:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string p2, " with value type "

    .line 152
    .line 153
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    iget-object p2, p0, LH7/n;->e:Ljava/lang/Class;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    :goto_2
    move-object p1, v3

    .line 169
    :goto_3
    return-object p1
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LH7/n;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()V
    .locals 2

    .line 1
    iget-object v0, p0, LH7/n;->i:LH7/p;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, LH7/n;->e:Ljava/lang/Class;

    .line 6
    .line 7
    const-class v1, Ljava/lang/Integer;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    sget-object v0, LH7/n;->k:LH7/p;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-class v1, Ljava/lang/Float;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    sget-object v0, LH7/n;->l:LH7/p;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    iput-object v0, p0, LH7/n;->i:LH7/p;

    .line 23
    .line 24
    :cond_2
    iget-object v0, p0, LH7/n;->i:LH7/p;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget-object v1, p0, LH7/n;->f:LH7/k;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, LH7/k;->g(LH7/p;)V

    .line 31
    .line 32
    .line 33
    :cond_3
    return-void
.end method

.method public q(Ljava/lang/Object;)V
    .locals 4

    .line 1
    const-string v0, "PropertyValuesHolder"

    .line 2
    .line 3
    iget-object v1, p0, LH7/n;->b:LI7/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LH7/n;->c()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, p1, v2}, LI7/d;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    :try_start_0
    iget-object v1, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0}, LH7/n;->c()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v3, 0x0

    .line 25
    aput-object v2, v1, v3

    .line 26
    .line 27
    iget-object v1, p0, LH7/n;->c:Ljava/lang/reflect/Method;

    .line 28
    .line 29
    iget-object v2, p0, LH7/n;->h:[Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    return-void
.end method

.method public r(LH7/p;)V
    .locals 1

    .line 1
    iput-object p1, p0, LH7/n;->i:LH7/p;

    .line 2
    .line 3
    iget-object v0, p0, LH7/n;->f:LH7/k;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LH7/k;->g(LH7/p;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public varargs s([F)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    iput-object v0, p0, LH7/n;->e:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {p1}, LH7/k;->c([F)LH7/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LH7/n;->f:LH7/k;

    .line 10
    .line 11
    return-void
.end method

.method public varargs t([I)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    iput-object v0, p0, LH7/n;->e:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {p1}, LH7/k;->d([I)LH7/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LH7/n;->f:LH7/k;

    .line 10
    .line 11
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LH7/n;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ": "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LH7/n;->f:LH7/k;

    .line 17
    .line 18
    invoke-virtual {v1}, LH7/k;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public varargs u([LH7/j;)V
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [LH7/j;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aget-object v3, p1, v2

    .line 11
    .line 12
    invoke-virtual {v3}, LH7/j;->d()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iput-object v3, p0, LH7/n;->e:Ljava/lang/Class;

    .line 17
    .line 18
    :goto_0
    if-ge v2, v0, :cond_0

    .line 19
    .line 20
    aget-object v3, p1, v2

    .line 21
    .line 22
    aput-object v3, v1, v2

    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, LH7/k;

    .line 28
    .line 29
    invoke-direct {p1, v1}, LH7/k;-><init>([LH7/j;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LH7/n;->f:LH7/k;

    .line 33
    .line 34
    return-void
.end method

.method public varargs v([Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v0, p1, v0

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LH7/n;->e:Ljava/lang/Class;

    .line 9
    .line 10
    invoke-static {p1}, LH7/k;->f([Ljava/lang/Object;)LH7/k;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LH7/n;->f:LH7/k;

    .line 15
    .line 16
    return-void
.end method

.method public w(LI7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH7/n;->b:LI7/d;

    .line 2
    .line 3
    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH7/n;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public y(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH7/n;->f:LH7/k;

    .line 2
    .line 3
    iget-object v0, v0, LH7/k;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LH7/j;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, LH7/n;->F(Ljava/lang/Object;LH7/j;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final z(Ljava/lang/Class;)V
    .locals 3

    .line 1
    sget-object v0, LH7/n;->q:Ljava/util/HashMap;

    .line 2
    .line 3
    const-string v1, "get"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, v1, v2}, LH7/n;->C(Ljava/lang/Class;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LH7/n;->d:Ljava/lang/reflect/Method;

    .line 11
    .line 12
    return-void
.end method
