.class public final LO3/b;
.super LO3/a;
.source "SourceFile"

# interfaces
.implements LO3/D;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO3/b$a;
    }
.end annotation


# static fields
.field public static final n:LO3/b$a;


# instance fields
.field public final a:LG3/j;

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final c:LZ3/m;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LG3/j;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LG3/b;

.field public final f:LZ3/n;

.field public final g:LO3/t$a;

.field public final h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final i:La4/b;

.field public j:LO3/b$a;

.field public k:LO3/k;

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO3/f;",
            ">;"
        }
    .end annotation
.end field

.field public transient m:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LO3/b$a;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v3, v1, v2}, LO3/b$a;-><init>(LO3/d;Ljava/util/List;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LO3/b;->n:LO3/b$a;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(LG3/j;Ljava/lang/Class;Ljava/util/List;Ljava/lang/Class;La4/b;LZ3/m;LG3/b;LO3/t$a;LZ3/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "LG3/j;",
            ">;",
            "Ljava/lang/Class<",
            "*>;",
            "La4/b;",
            "LZ3/m;",
            "LG3/b;",
            "LO3/t$a;",
            "LZ3/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LO3/a;-><init>()V

    .line 2
    iput-object p1, p0, LO3/b;->a:LG3/j;

    .line 3
    iput-object p2, p0, LO3/b;->b:Ljava/lang/Class;

    .line 4
    iput-object p3, p0, LO3/b;->d:Ljava/util/List;

    .line 5
    iput-object p4, p0, LO3/b;->h:Ljava/lang/Class;

    .line 6
    iput-object p5, p0, LO3/b;->i:La4/b;

    .line 7
    iput-object p6, p0, LO3/b;->c:LZ3/m;

    .line 8
    iput-object p7, p0, LO3/b;->e:LG3/b;

    .line 9
    iput-object p8, p0, LO3/b;->g:LO3/t$a;

    .line 10
    iput-object p9, p0, LO3/b;->f:LZ3/n;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 11
    invoke-direct {p0}, LO3/a;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LO3/b;->a:LG3/j;

    .line 13
    iput-object p1, p0, LO3/b;->b:Ljava/lang/Class;

    .line 14
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LO3/b;->d:Ljava/util/List;

    .line 15
    iput-object v0, p0, LO3/b;->h:Ljava/lang/Class;

    .line 16
    invoke-static {}, LO3/n;->d()La4/b;

    move-result-object p1

    iput-object p1, p0, LO3/b;->i:La4/b;

    .line 17
    invoke-static {}, LZ3/m;->h()LZ3/m;

    move-result-object p1

    iput-object p1, p0, LO3/b;->c:LZ3/m;

    .line 18
    iput-object v0, p0, LO3/b;->e:LG3/b;

    .line 19
    iput-object v0, p0, LO3/b;->g:LO3/t$a;

    .line 20
    iput-object v0, p0, LO3/b;->f:LZ3/n;

    return-void
.end method

.method public static p(LG3/j;LI3/i;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LI3/i<",
            "*>;)",
            "LO3/b;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p1}, LO3/b;->q(LG3/j;LI3/i;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static q(LG3/j;LI3/i;LO3/t$a;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LI3/i<",
            "*>;",
            "LO3/t$a;",
            ")",
            "LO3/b;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p1, p0, p2}, LO3/c;->f(LI3/i;LG3/j;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static r(Ljava/lang/Class;LI3/i;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/i<",
            "*>;)",
            "LO3/b;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p1}, LO3/b;->s(Ljava/lang/Class;LI3/i;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static s(Ljava/lang/Class;LI3/i;LO3/t$a;)LO3/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LI3/i<",
            "*>;",
            "LO3/t$a;",
            ")",
            "LO3/b;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p1, p0, p2}, LO3/c;->l(LI3/i;Ljava/lang/Class;LO3/t$a;)LO3/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LO3/b;->n()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public B()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LO3/b;->o()LO3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LO3/k;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public C()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LO3/i;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->z()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    invoke-interface {v0}, La4/b;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-static {v0}, La4/h;->Z(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LO3/b;->m:Ljava/lang/Boolean;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public F()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LO3/i;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->o()LO3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a(Ljava/lang/reflect/Type;)LG3/j;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/b;->f:LZ3/n;

    .line 2
    .line 3
    iget-object v1, p0, LO3/b;->c:LZ3/m;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LZ3/n;->b0(Ljava/lang/reflect/Type;LZ3/m;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    instance-of v1, v0, LO3/p;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LO3/p;

    .line 8
    .line 9
    invoke-virtual {v0}, LO3/p;->f()Ljava/lang/Iterable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    instance-of v1, v0, LO3/n$d;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    instance-of v0, v0, LO3/n$f;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 28
    .line 29
    const-string v1, "please use getAnnotations/ hasAnnotation to check for Annotations"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public bridge synthetic c()Ljava/lang/reflect/AnnotatedElement;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO3/b;->v()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/b;->get(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const-class v1, LO3/b;

    .line 6
    .line 7
    invoke-static {p1, v1}, La4/h;->O(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return v2

    .line 15
    :cond_1
    check-cast p1, LO3/b;

    .line 16
    .line 17
    iget-object p1, p1, LO3/b;->b:Ljava/lang/Class;

    .line 18
    .line 19
    iget-object v1, p0, LO3/b;->b:Ljava/lang/Class;

    .line 20
    .line 21
    if-ne p1, v1, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    :goto_0
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->a:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public j(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/b;->a(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public k([Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/b;->b([Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final m()LO3/b$a;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/b;->j:LO3/b$a;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LO3/b;->a:LG3/j;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LO3/b;->n:LO3/b$a;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, LO3/b;->e:LG3/b;

    .line 13
    .line 14
    iget-object v2, p0, LO3/b;->h:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-static {v1, p0, v0, v2}, LO3/e;->o(LG3/b;LO3/D;LG3/j;Ljava/lang/Class;)LO3/b$a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    iput-object v0, p0, LO3/b;->j:LO3/b$a;

    .line 21
    .line 22
    :cond_1
    return-object v0
.end method

.method public final n()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LO3/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->l:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LO3/b;->a:LG3/j;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, LO3/b;->e:LG3/b;

    .line 15
    .line 16
    iget-object v2, p0, LO3/b;->g:LO3/t$a;

    .line 17
    .line 18
    iget-object v3, p0, LO3/b;->f:LZ3/n;

    .line 19
    .line 20
    invoke-static {v1, p0, v2, v3, v0}, LO3/g;->m(LG3/b;LO3/D;LO3/t$a;LZ3/n;LG3/j;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    iput-object v0, p0, LO3/b;->l:Ljava/util/List;

    .line 25
    .line 26
    :cond_1
    return-object v0
.end method

.method public final o()LO3/k;
    .locals 8

    .line 1
    iget-object v0, p0, LO3/b;->k:LO3/k;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v5, p0, LO3/b;->a:LG3/j;

    .line 6
    .line 7
    if-nez v5, :cond_0

    .line 8
    .line 9
    new-instance v0, LO3/k;

    .line 10
    .line 11
    invoke-direct {v0}, LO3/k;-><init>()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, LO3/b;->e:LG3/b;

    .line 16
    .line 17
    iget-object v3, p0, LO3/b;->g:LO3/t$a;

    .line 18
    .line 19
    iget-object v4, p0, LO3/b;->f:LZ3/n;

    .line 20
    .line 21
    iget-object v6, p0, LO3/b;->d:Ljava/util/List;

    .line 22
    .line 23
    iget-object v7, p0, LO3/b;->h:Ljava/lang/Class;

    .line 24
    .line 25
    move-object v2, p0

    .line 26
    invoke-static/range {v1 .. v7}, LO3/j;->m(LG3/b;LO3/D;LO3/t$a;LZ3/n;LG3/j;Ljava/util/List;Ljava/lang/Class;)LO3/k;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    iput-object v0, p0, LO3/b;->k:LO3/k;

    .line 31
    .line 32
    :cond_1
    return-object v0
.end method

.method public t()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LO3/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->n()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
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
    const-string v1, "[AnnotedClass "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LO3/b;->b:Ljava/lang/Class;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "]"

    .line 21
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

.method public u(Ljava/lang/String;[Ljava/lang/Class;)LO3/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;)",
            "LO3/i;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->o()LO3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LO3/k;->a(Ljava/lang/String;[Ljava/lang/Class;)LO3/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public v()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()La4/b;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/b;->i:La4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LO3/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->m()LO3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO3/b$a;->b:Ljava/util/List;

    .line 6
    .line 7
    return-object v0
.end method

.method public y()LO3/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO3/b;->m()LO3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO3/b$a;->a:LO3/d;

    .line 6
    .line 7
    return-object v0
.end method

.method public z()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LO3/i;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/b;->m()LO3/b$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO3/b$a;->c:Ljava/util/List;

    .line 6
    .line 7
    return-object v0
.end method
