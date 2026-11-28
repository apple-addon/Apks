.class public abstract LG3/E;
.super LG3/e;
.source "SourceFile"


# static fields
.field public static final n:Z = false

.field public static final o:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:LG3/C;

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:LW3/r;

.field public final e:LW3/q;

.field public transient f:LI3/e;

.field public g:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public h:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public i:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public j:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final k:LX3/l;

.field public l:Ljava/text/DateFormat;

.field public final m:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX3/c;

    .line 2
    .line 3
    const-string v1, "Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LX3/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LG3/E;->o:LG3/o;

    .line 9
    .line 10
    new-instance v0, LX3/r;

    .line 11
    .line 12
    invoke-direct {v0}, LX3/r;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, LG3/E;->p:LG3/o;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 2
    sget-object v0, LG3/E;->p:LG3/o;

    iput-object v0, p0, LG3/E;->g:LG3/o;

    .line 3
    sget-object v0, LY3/w;->c:LY3/w;

    iput-object v0, p0, LG3/E;->i:LG3/o;

    .line 4
    sget-object v0, LG3/E;->o:LG3/o;

    iput-object v0, p0, LG3/E;->j:LG3/o;

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LG3/E;->b:LG3/C;

    .line 6
    iput-object v0, p0, LG3/E;->d:LW3/r;

    .line 7
    new-instance v1, LW3/q;

    invoke-direct {v1}, LW3/q;-><init>()V

    iput-object v1, p0, LG3/E;->e:LW3/q;

    .line 8
    iput-object v0, p0, LG3/E;->k:LX3/l;

    .line 9
    iput-object v0, p0, LG3/E;->c:Ljava/lang/Class;

    .line 10
    iput-object v0, p0, LG3/E;->f:LI3/e;

    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, LG3/E;->m:Z

    return-void
.end method

.method public constructor <init>(LG3/E;)V
    .locals 1

    .line 27
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 28
    sget-object v0, LG3/E;->p:LG3/o;

    iput-object v0, p0, LG3/E;->g:LG3/o;

    .line 29
    sget-object v0, LY3/w;->c:LY3/w;

    iput-object v0, p0, LG3/E;->i:LG3/o;

    .line 30
    sget-object v0, LG3/E;->o:LG3/o;

    iput-object v0, p0, LG3/E;->j:LG3/o;

    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, LG3/E;->b:LG3/C;

    .line 32
    iput-object v0, p0, LG3/E;->c:Ljava/lang/Class;

    .line 33
    iput-object v0, p0, LG3/E;->d:LW3/r;

    .line 34
    iput-object v0, p0, LG3/E;->k:LX3/l;

    .line 35
    new-instance v0, LW3/q;

    invoke-direct {v0}, LW3/q;-><init>()V

    iput-object v0, p0, LG3/E;->e:LW3/q;

    .line 36
    iget-object v0, p1, LG3/E;->g:LG3/o;

    iput-object v0, p0, LG3/E;->g:LG3/o;

    .line 37
    iget-object v0, p1, LG3/E;->h:LG3/o;

    iput-object v0, p0, LG3/E;->h:LG3/o;

    .line 38
    iget-object v0, p1, LG3/E;->i:LG3/o;

    iput-object v0, p0, LG3/E;->i:LG3/o;

    .line 39
    iget-object v0, p1, LG3/E;->j:LG3/o;

    iput-object v0, p0, LG3/E;->j:LG3/o;

    .line 40
    iget-boolean p1, p1, LG3/E;->m:Z

    iput-boolean p1, p0, LG3/E;->m:Z

    return-void
.end method

.method public constructor <init>(LG3/E;LG3/C;LW3/r;)V
    .locals 2

    .line 12
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 13
    sget-object v0, LG3/E;->p:LG3/o;

    iput-object v0, p0, LG3/E;->g:LG3/o;

    .line 14
    sget-object v0, LY3/w;->c:LY3/w;

    iput-object v0, p0, LG3/E;->i:LG3/o;

    .line 15
    sget-object v0, LG3/E;->o:LG3/o;

    iput-object v0, p0, LG3/E;->j:LG3/o;

    .line 16
    iput-object p3, p0, LG3/E;->d:LW3/r;

    .line 17
    iput-object p2, p0, LG3/E;->b:LG3/C;

    .line 18
    iget-object p3, p1, LG3/E;->e:LW3/q;

    iput-object p3, p0, LG3/E;->e:LW3/q;

    .line 19
    iget-object v1, p1, LG3/E;->g:LG3/o;

    iput-object v1, p0, LG3/E;->g:LG3/o;

    .line 20
    iget-object v1, p1, LG3/E;->h:LG3/o;

    iput-object v1, p0, LG3/E;->h:LG3/o;

    .line 21
    iget-object v1, p1, LG3/E;->i:LG3/o;

    iput-object v1, p0, LG3/E;->i:LG3/o;

    .line 22
    iget-object p1, p1, LG3/E;->j:LG3/o;

    iput-object p1, p0, LG3/E;->j:LG3/o;

    if-ne v1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput-boolean p1, p0, LG3/E;->m:Z

    .line 24
    invoke-virtual {p2}, LI3/j;->k()Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, LG3/E;->c:Ljava/lang/Class;

    .line 25
    invoke-virtual {p2}, LI3/j;->m()LI3/e;

    move-result-object p1

    iput-object p1, p0, LG3/E;->f:LI3/e;

    .line 26
    invoke-virtual {p3}, LW3/q;->h()LX3/l;

    move-result-object p1

    iput-object p1, p0, LG3/E;->k:LX3/l;

    return-void
.end method


# virtual methods
.method public varargs A0(Ljava/lang/String;[Ljava/lang/Object;)LG3/l;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, LG3/l;->l(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public varargs C0(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)LG3/l;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {v0, p2, p1}, LG3/l;->m(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;Ljava/lang/Throwable;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic D(Ljava/lang/Object;Ljava/lang/Object;)LG3/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/E;->K0(Ljava/lang/Object;Ljava/lang/Object;)LG3/E;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public D0(LG3/j;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/j;",
            "Ljava/lang/String;",
            "Ljava/lang/Throwable;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p2, p1}, LM3/b;->A(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)LM3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    throw p1
.end method

.method public E(LG3/j;)LG3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LG3/E;->G(LG3/j;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-static {v0}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    new-array v2, v2, [Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, v2}, LG3/E;->I0(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, LG3/E;->e:LW3/q;

    .line 21
    .line 22
    invoke-virtual {v1, p1, v0, p0}, LW3/q;->b(LG3/j;LG3/o;LG3/E;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-object v0
.end method

.method public E0(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/Throwable;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, LG3/e;->l(Ljava/lang/reflect/Type;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p2, p1}, LM3/b;->A(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)LM3/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public F(Ljava/lang/Class;)LG3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {p0, v0}, LG3/E;->G(LG3/j;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v1

    .line 13
    invoke-static {v1}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    new-array v3, v3, [Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0, v1, v2, v3}, LG3/E;->I0(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v2, p0, LG3/E;->e:LW3/q;

    .line 27
    .line 28
    invoke-virtual {v2, p1, v0, v1, p0}, LW3/q;->c(Ljava/lang/Class;LG3/j;LG3/o;LG3/E;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-object v1
.end method

.method public varargs F0(LG3/c;LO3/s;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/c;",
            "LO3/s;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const-string p4, "N/A"

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, LO3/s;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, LG3/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, p4

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, LG3/c;->x()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    invoke-static {p4}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    :cond_1
    const-string v1, "Invalid definition for property %s (of type %s): %s"

    .line 30
    .line 31
    const/4 v2, 0x3

    .line 32
    new-array v2, v2, [Ljava/lang/Object;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    aput-object v0, v2, v3

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    aput-object p4, v2, v0

    .line 39
    .line 40
    const/4 p4, 0x2

    .line 41
    aput-object p3, v2, p4

    .line 42
    .line 43
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 48
    .line 49
    .line 50
    move-result-object p4

    .line 51
    invoke-static {p4, p3, p1, p2}, LM3/b;->z(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method

.method public G(LG3/j;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LG3/E;->d:LW3/r;

    .line 5
    .line 6
    invoke-virtual {v1, p0, p1}, LW3/r;->b(LG3/E;LG3/j;)LG3/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    monitor-exit v0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw p1
.end method

.method public varargs G0(LG3/c;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/c;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/c;->x()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "N/A"

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const/4 p3, 0x2

    .line 19
    new-array p3, p3, [Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    aput-object v0, p3, v1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    aput-object p2, p3, v0

    .line 26
    .line 27
    const-string p2, "Invalid type definition for type %s: %s"

    .line 28
    .line 29
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-static {p3, p2, p1, v0}, LM3/b;->z(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    throw p1
.end method

.method public final H()Ljava/text/DateFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->l:Ljava/text/DateFormat;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LI3/i;->q()Ljava/text/DateFormat;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/text/DateFormat;->clone()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/text/DateFormat;

    .line 17
    .line 18
    iput-object v0, p0, LG3/E;->l:Ljava/text/DateFormat;

    .line 19
    .line 20
    return-object v0
.end method

.method public varargs H0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/E;->A0(Ljava/lang/String;[Ljava/lang/Object;)LG3/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    throw p1
.end method

.method public I(Ljava/lang/Class;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->g(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->m(Ljava/lang/Class;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LG3/E;->F(Ljava/lang/Class;)LG3/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, LG3/E;->z0(LG3/o;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    return-object p1

    .line 29
    :cond_1
    return-object v0
.end method

.method public varargs I0(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {p3, p2, p1}, LG3/l;->m(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;Ljava/lang/Throwable;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public abstract J0(LO3/a;Ljava/lang/Object;)LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "Ljava/lang/Object;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public K(LG3/o;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LW3/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LW3/p;

    .line 7
    .line 8
    invoke-interface {v0, p0}, LW3/p;->c(LG3/E;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public K0(Ljava/lang/Object;Ljava/lang/Object;)LG3/E;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->f:LI3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LI3/e;->c(Ljava/lang/Object;Ljava/lang/Object;)LI3/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/E;->f:LI3/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public L(LG3/o;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LW3/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LW3/p;

    .line 7
    .line 8
    invoke-interface {v0, p0}, LW3/p;->c(LG3/E;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-object p1
.end method

.method public L0(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LG3/E;->h:LG3/o;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Cannot pass null JsonSerializer"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public M(Ljava/lang/Object;LG3/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->v()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, La4/h;->u0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-static {p1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x2

    .line 31
    new-array v0, v0, [Ljava/lang/Object;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object p2, v0, v1

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    aput-object p1, v0, v1

    .line 38
    .line 39
    const-string p1, "Incompatible types: declared root type (%s) vs %s"

    .line 40
    .line 41
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p2, p1}, LG3/E;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public M0(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LG3/E;->j:LG3/o;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Cannot pass null JsonSerializer"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public N(JLcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->l:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p3, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, LG3/E;->H()Ljava/text/DateFormat;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Ljava/util/Date;

    .line 22
    .line 23
    invoke-direct {v1, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p3, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public N0(LG3/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, LG3/E;->i:LG3/o;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Cannot pass null JsonSerializer"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public O(Ljava/util/Date;Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->l:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, LG3/E;->H()Ljava/text/DateFormat;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final P(JLcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->k:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3, p1, p2}, Lcom/fasterxml/jackson/core/i;->s3(J)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, LG3/E;->H()Ljava/text/DateFormat;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/Date;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p3, p1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final Q(Ljava/util/Date;Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->k:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p2, v0, v1}, Lcom/fasterxml/jackson/core/i;->s3(J)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, LG3/E;->H()Ljava/text/DateFormat;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->b4(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final R(Ljava/lang/String;Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3, p1}, Lcom/fasterxml/jackson/core/i;->m3(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    iget-boolean p2, p0, LG3/E;->m:Z

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p3}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p2, p0, LG3/E;->i:LG3/o;

    .line 16
    .line 17
    invoke-virtual {p2, p1, p3, p0}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {p0, v0, v1, p1}, LG3/E;->e0(Ljava/lang/Class;ZLG3/d;)LG3/o;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p2, p3, p0}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public final S(Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LG3/E;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, LG3/E;->i:LG3/o;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1, p1, p0}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public final T(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    iget-boolean p1, p0, LG3/E;->m:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, LG3/E;->i:LG3/o;

    .line 13
    .line 14
    invoke-virtual {p1, v0, p2, p0}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {p0, v1, v2, v0}, LG3/E;->e0(Ljava/lang/Class;ZLG3/d;)LG3/o;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1, p2, p0}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public U(LG3/j;LG3/d;)LG3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->d:LW3/r;

    .line 2
    .line 3
    iget-object v1, p0, LG3/E;->b:LG3/C;

    .line 4
    .line 5
    iget-object v2, p0, LG3/E;->h:LG3/o;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, v2}, LW3/r;->a(LG3/C;LG3/j;LG3/o;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p2}, LG3/E;->K(LG3/o;LG3/d;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public V(Ljava/lang/Class;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, LG3/E;->U(LG3/j;LG3/d;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public W(LG3/j;LG3/d;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG3/E;->j:LG3/o;

    .line 2
    .line 3
    return-object p1
.end method

.method public X(LG3/d;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG3/E;->i:LG3/o;

    .line 2
    .line 3
    return-object p1
.end method

.method public abstract Y(Ljava/lang/Object;Lv3/L;)LX3/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lv3/L<",
            "*>;)",
            "LX3/u;"
        }
    .end annotation
.end method

.method public Z(LG3/j;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->f(LG3/j;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LG3/E;->E(LG3/j;)LG3/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_0
    invoke-virtual {p0, v0, p2}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public b0(Ljava/lang/Class;LG3/d;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->g(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->m(Ljava/lang/Class;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 18
    .line 19
    iget-object v1, p0, LG3/E;->b:LG3/C;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LG3/E;->F(Ljava/lang/Class;)LG3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_0
    invoke-virtual {p0, v0, p2}, LG3/E;->s0(LG3/o;LG3/d;)LG3/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public c0(LG3/j;)LS3/h;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->d:LW3/r;

    .line 2
    .line 3
    iget-object v1, p0, LG3/E;->b:LG3/C;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LW3/r;->c(LG3/C;LG3/j;)LS3/h;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public d0(LG3/j;ZLG3/d;)LG3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Z",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->d(LG3/j;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LW3/q;->j(LG3/j;)LG3/o;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    invoke-virtual {p0, p1, p3}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LG3/E;->d:LW3/r;

    .line 24
    .line 25
    iget-object v2, p0, LG3/E;->b:LG3/C;

    .line 26
    .line 27
    invoke-virtual {v1, v2, p1}, LW3/r;->c(LG3/C;LG3/j;)LS3/h;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1, p3}, LS3/h;->b(LG3/d;)LS3/h;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    new-instance v1, LX3/q;

    .line 38
    .line 39
    invoke-direct {v1, p3, v0}, LX3/q;-><init>(LS3/h;LG3/o;)V

    .line 40
    .line 41
    .line 42
    move-object v0, v1

    .line 43
    :cond_2
    if-eqz p2, :cond_3

    .line 44
    .line 45
    iget-object p2, p0, LG3/E;->e:LW3/q;

    .line 46
    .line 47
    invoke-virtual {p2, p1, v0}, LW3/q;->e(LG3/j;LG3/o;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    return-object v0
.end method

.method public e0(Ljava/lang/Class;ZLG3/d;)LG3/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;Z",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->e(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LW3/q;->k(Ljava/lang/Class;)LG3/o;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    invoke-virtual {p0, p1, p3}, LG3/E;->i0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LG3/E;->d:LW3/r;

    .line 24
    .line 25
    iget-object v2, p0, LG3/E;->b:LG3/C;

    .line 26
    .line 27
    invoke-virtual {v2, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v1, v2, v3}, LW3/r;->c(LG3/C;LG3/j;)LS3/h;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1, p3}, LS3/h;->b(LG3/d;)LS3/h;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    new-instance v1, LX3/q;

    .line 42
    .line 43
    invoke-direct {v1, p3, v0}, LX3/q;-><init>(LS3/h;LG3/o;)V

    .line 44
    .line 45
    .line 46
    move-object v0, v1

    .line 47
    :cond_2
    if-eqz p2, :cond_3

    .line 48
    .line 49
    iget-object p2, p0, LG3/E;->e:LW3/q;

    .line 50
    .line 51
    invoke-virtual {p2, p1, v0}, LW3/q;->f(Ljava/lang/Class;LG3/o;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-object v0
.end method

.method public f0(LG3/j;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->f(LG3/j;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LG3/E;->E(LG3/j;)LG3/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_0
    return-object v0
.end method

.method public g0(LG3/j;LG3/d;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v1, "Null passed for `valueType` of `findValueSerializer()`"

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, LG3/E;->H0(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LX3/l;->f(LG3/j;)LG3/o;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1}, LG3/E;->E(LG3/j;)LG3/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    invoke-virtual {p0, v0, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public h0(Ljava/lang/Class;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->g(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->m(Ljava/lang/Class;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 18
    .line 19
    iget-object v1, p0, LG3/E;->b:LG3/C;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LG3/E;->F(Ljava/lang/Class;)LG3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :cond_0
    return-object v0
.end method

.method public i0(Ljava/lang/Class;LG3/d;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->k:LX3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX3/l;->g(Ljava/lang/Class;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LW3/q;->m(Ljava/lang/Class;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LG3/E;->e:LW3/q;

    .line 18
    .line 19
    iget-object v1, p0, LG3/E;->b:LG3/C;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LW3/q;->l(LG3/j;)LG3/o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LG3/E;->F(Ljava/lang/Class;)LG3/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LG3/E;->r0(Ljava/lang/Class;)LG3/o;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_0
    invoke-virtual {p0, v0, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j0()LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public k0()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->j:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->i:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m0(Ljava/lang/Class;)Lv3/u$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {p1}, LI3/j;->y()Lv3/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final n()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->c:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()LW3/l;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/C;->N0()LW3/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final o()LG3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->l()LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o0()Lcom/fasterxml/jackson/core/i;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->f:LI3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/e;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic q()LI3/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final q0()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->c:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r(Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->v(Ljava/lang/Class;)Lv3/n$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r0(Ljava/lang/Class;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LG3/E;->g:LG3/o;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, LX3/r;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LX3/r;-><init>(Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public s()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->G()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s0(LG3/o;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, LW3/j;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, LW3/j;

    .line 8
    .line 9
    invoke-interface {p1, p0, p2}, LW3/j;->d(LG3/E;LG3/d;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    return-object p1
.end method

.method public t()Ljava/util/TimeZone;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->L()Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u0(LG3/o;LG3/d;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    instance-of v0, p1, LW3/j;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, LW3/j;

    .line 8
    .line 9
    invoke-interface {p1, p0, p2}, LW3/j;->d(LG3/E;LG3/d;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    return-object p1
.end method

.method public v(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;
    .locals 3

    .line 1
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p2, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-string v0, "Could not resolve type id \'%s\' as a subtype of %s"

    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, v0, p3}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-static {v1, p3, p1, p2}, LM3/e;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)LM3/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final v0(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->Q0(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final w(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public abstract w0(LO3/s;Ljava/lang/Class;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/s;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public abstract x0(Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public final y0(LG3/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/E;->b:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->T0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/j;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/E;->o0()Lcom/fasterxml/jackson/core/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p2, p1}, LM3/b;->A(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)LM3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    throw p1
.end method

.method public z0(LG3/o;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/E;->g:LG3/o;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object v0, LG3/D;->e:LG3/D;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LG3/E;->y0(LG3/D;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v0, LX3/r;

    .line 22
    .line 23
    if-ne p1, v0, :cond_1

    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return p1

    .line 28
    :cond_2
    :goto_0
    return v1
.end method
