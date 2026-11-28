.class public LI2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le3/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/q$f;,
        LI2/q$e;,
        LI2/q$c;,
        LI2/q$d;,
        LI2/q$g;,
        LI2/q$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Le3/g;

.field public final c:Le3/l;

.field public final d:Le3/m;

.field public final e:LI2/l;

.field public final f:LI2/q$e;

.field public g:LI2/q$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Le3/g;Le3/l;)V
    .locals 6

    .line 1
    new-instance v4, Le3/m;

    invoke-direct {v4}, Le3/m;-><init>()V

    new-instance v5, Le3/d;

    invoke-direct {v5}, Le3/d;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v5}, LI2/q;-><init>(Landroid/content/Context;Le3/g;Le3/l;Le3/m;Le3/d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Le3/g;Le3/l;Le3/m;Le3/d;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, LI2/q;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, LI2/q;->b:Le3/g;

    .line 5
    iput-object p3, p0, LI2/q;->c:Le3/l;

    .line 6
    iput-object p4, p0, LI2/q;->d:Le3/m;

    .line 7
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object p3

    iput-object p3, p0, LI2/q;->e:LI2/l;

    .line 8
    new-instance p3, LI2/q$e;

    invoke-direct {p3, p0}, LI2/q$e;-><init>(LI2/q;)V

    iput-object p3, p0, LI2/q;->f:LI2/q$e;

    .line 9
    new-instance p3, LI2/q$f;

    invoke-direct {p3, p4}, LI2/q$f;-><init>(Le3/m;)V

    invoke-virtual {p5, p1, p3}, Le3/d;->a(Landroid/content/Context;Le3/c$a;)Le3/c;

    move-result-object p1

    .line 10
    invoke-static {}, Lk3/i;->j()Z

    move-result p3

    if-eqz p3, :cond_0

    .line 11
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p4, LI2/q$a;

    invoke-direct {p4, p0, p2}, LI2/q$a;-><init>(LI2/q;Le3/g;)V

    invoke-virtual {p3, p4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p2, p0}, Le3/g;->a(Le3/h;)V

    .line 13
    :goto_0
    invoke-interface {p2, p1}, Le3/g;->a(Le3/h;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Object;)Ljava/lang/Class;
    .locals 0

    .line 1
    invoke-static {p0}, LI2/q;->p(Ljava/lang/Object;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LI2/q;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LI2/q;)LI2/l;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->e:LI2/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LI2/q;)Le3/m;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->d:Le3/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LI2/q;)Le3/g;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->b:Le3/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LI2/q;)LI2/q$e;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->f:LI2/q$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LI2/q;)LI2/q$b;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q;->g:LI2/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static p(Ljava/lang/Object;)Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    return-object p0
.end method


# virtual methods
.method public A(Landroid/net/Uri;Ljava/lang/String;JI)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/lang/String;",
            "JI)",
            "LI2/g<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lj3/c;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3, p4, p5}, Lj3/c;-><init>(Ljava/lang/String;JI)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LI2/q;->z(Landroid/net/Uri;)LI2/g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, v0}, LI2/f;->A0(LM2/c;)LI2/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LI2/g;

    .line 15
    .line 16
    return-object p1
.end method

.method public final B(Ljava/lang/Class;)LI2/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1, v0}, LI2/l;->g(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    iget-object v0, p0, LI2/q;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p1, v0}, LI2/l;->b(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "Unknown type "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, ". You must provide a Model of a type for"

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, " which there is a registered ModelLoader, if you are using a custom model, you must first call"

    .line 41
    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p1, " Glide#register with a ModelLoaderFactory for your custom model class"

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_1
    :goto_0
    iget-object v0, p0, LI2/q;->f:LI2/q$e;

    .line 59
    .line 60
    new-instance v10, LI2/g;

    .line 61
    .line 62
    iget-object v5, p0, LI2/q;->a:Landroid/content/Context;

    .line 63
    .line 64
    iget-object v6, p0, LI2/q;->e:LI2/l;

    .line 65
    .line 66
    iget-object v7, p0, LI2/q;->d:Le3/m;

    .line 67
    .line 68
    iget-object v8, p0, LI2/q;->b:Le3/g;

    .line 69
    .line 70
    move-object v1, v10

    .line 71
    move-object v2, p1

    .line 72
    move-object v9, v0

    .line 73
    invoke-direct/range {v1 .. v9}, LI2/g;-><init>(Ljava/lang/Class;LT2/l;LT2/l;Landroid/content/Context;LI2/l;Le3/m;Le3/g;LI2/q$e;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v10}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, LI2/g;

    .line 81
    .line 82
    return-object p1
.end method

.method public C()V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/q;->e:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LI2/l;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public D(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/q;->e:LI2/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI2/l;->G(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public E()V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/q;->d:Le3/m;

    .line 5
    .line 6
    invoke-virtual {v0}, Le3/m;->d()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public F()V
    .locals 2

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LI2/q;->E()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LI2/q;->c:Le3/l;

    .line 8
    .line 9
    invoke-interface {v0}, Le3/l;->a()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LI2/q;

    .line 28
    .line 29
    invoke-virtual {v1}, LI2/q;->E()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public G()V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/q;->d:Le3/m;

    .line 5
    .line 6
    invoke-virtual {v0}, Le3/m;->g()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public H()V
    .locals 2

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LI2/q;->G()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LI2/q;->c:Le3/l;

    .line 8
    .line 9
    invoke-interface {v0}, Le3/l;->a()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LI2/q;

    .line 28
    .line 29
    invoke-virtual {v1}, LI2/q;->G()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public I(LI2/q$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/q;->g:LI2/q$b;

    .line 2
    .line 3
    return-void
.end method

.method public J(LT2/l;Ljava/lang/Class;)LI2/q$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "LT2/l<",
            "TA;TT;>;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LI2/q$c<",
            "TA;TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LI2/q$c;-><init>(LI2/q;LT2/l;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public K(LV2/d;)LI2/q$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV2/d;",
            ")",
            "LI2/q$d<",
            "[B>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/q$d;-><init>(LI2/q;LT2/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public L(LV2/f;)LI2/q$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LV2/f<",
            "TT;>;)",
            "LI2/q$d<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/q$d;-><init>(LI2/q;LT2/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public M(LU2/b;)LI2/q$g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LU2/b<",
            "TT;>;)",
            "LI2/q$g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/q$g;-><init>(LI2/q;LT2/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public h(Ljava/lang/Class;)LI2/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i()LI2/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "[B>;"
        }
    .end annotation

    .line 1
    const-class v0, [B

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lj3/d;

    .line 8
    .line 9
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v1, v2}, Lj3/d;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LI2/f;->A0(LM2/c;)LI2/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, LO2/c;->d:LO2/c;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-virtual {v0, v1}, LI2/f;->C0(Z)LI2/f;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LI2/g;

    .line 36
    .line 37
    return-object v0
.end method

.method public j()LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()LI2/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q;->a:Landroid/content/Context;

    .line 2
    .line 3
    const-class v1, Landroid/net/Uri;

    .line 4
    .line 5
    invoke-static {v1, v0}, LI2/l;->g(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v4, LV2/c;

    .line 10
    .line 11
    iget-object v2, p0, LI2/q;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-direct {v4, v2, v0}, LV2/c;-><init>(Landroid/content/Context;LT2/l;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LI2/q;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v1, v0}, LI2/l;->b(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    iget-object v0, p0, LI2/q;->f:LI2/q$e;

    .line 23
    .line 24
    new-instance v1, LI2/g;

    .line 25
    .line 26
    iget-object v6, p0, LI2/q;->a:Landroid/content/Context;

    .line 27
    .line 28
    iget-object v7, p0, LI2/q;->e:LI2/l;

    .line 29
    .line 30
    iget-object v8, p0, LI2/q;->d:Le3/m;

    .line 31
    .line 32
    iget-object v9, p0, LI2/q;->b:Le3/g;

    .line 33
    .line 34
    const-class v3, Landroid/net/Uri;

    .line 35
    .line 36
    move-object v2, v1

    .line 37
    move-object v10, v0

    .line 38
    invoke-direct/range {v2 .. v10}, LI2/g;-><init>(Ljava/lang/Class;LT2/l;LT2/l;Landroid/content/Context;LI2/l;Le3/m;Le3/g;LI2/q$e;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, LI2/g;

    .line 46
    .line 47
    return-object v0
.end method

.method public l()LI2/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LI2/q;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v1}, Lj3/a;->a(Landroid/content/Context;)LM2/c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, LI2/f;->A0(LM2/c;)LI2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LI2/g;

    .line 18
    .line 19
    return-object v0
.end method

.method public m()LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n()LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI2/g<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/q;->d:Le3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/m;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/q;->G()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/q;->E()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public q()Z
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/q;->d:Le3/m;

    .line 5
    .line 6
    invoke-virtual {v0}, Le3/m;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public r(Landroid/net/Uri;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "LI2/g<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->n()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public s(Ljava/io/File;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "LI2/g<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->j()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public t(Ljava/lang/Integer;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "LI2/g<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->l()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public u(Ljava/lang/Object;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LI2/q;->p(Ljava/lang/Object;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LI2/q;->B(Ljava/lang/Class;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, LI2/g;

    .line 14
    .line 15
    return-object p1
.end method

.method public v(Ljava/lang/String;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LI2/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->m()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public w(Ljava/net/URL;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            ")",
            "LI2/g<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->o()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public x([B)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "LI2/g<",
            "[B>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->i()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method

.method public y([BLjava/lang/String;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Ljava/lang/String;",
            ")",
            "LI2/g<",
            "[B>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI2/q;->x([B)LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lj3/d;

    .line 6
    .line 7
    invoke-direct {v0, p2}, Lj3/d;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, LI2/f;->A0(LM2/c;)LI2/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LI2/g;

    .line 15
    .line 16
    return-object p1
.end method

.method public z(Landroid/net/Uri;)LI2/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "LI2/g<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI2/q;->k()LI2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LI2/g;

    .line 10
    .line 11
    return-object p1
.end method
