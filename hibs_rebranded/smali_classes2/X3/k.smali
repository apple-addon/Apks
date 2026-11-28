.class public abstract LX3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/k$c;,
        LX3/k$a;,
        LX3/k$e;,
        LX3/k$b;,
        LX3/k$f;,
        LX3/k$d;
    }
.end annotation


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(LX3/k;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-boolean p1, p1, LX3/k;->a:Z

    iput-boolean p1, p0, LX3/k;->a:Z

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, LX3/k;->a:Z

    return-void
.end method

.method public static c()LX3/k;
    .locals 1

    .line 1
    sget-object v0, LX3/k$b;->b:LX3/k$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d()LX3/k;
    .locals 1

    .line 1
    sget-object v0, LX3/k$b;->c:LX3/k$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e()LX3/k;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, LX3/k;->c()LX3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public final a(LG3/j;LG3/o;)LX3/k$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LX3/k$d;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/k$d;

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final b(Ljava/lang/Class;LG3/o;)LX3/k$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LX3/k$d;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/k$d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final f(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LX3/k$d;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, LG3/E;->V(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LX3/k$d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p3, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 12
    .line 13
    .line 14
    return-object p3
.end method

.method public final g(LG3/j;LG3/E;LG3/d;)LX3/k$d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, LG3/E;->Z(LG3/j;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LX3/k$d;

    .line 6
    .line 7
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p3, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 16
    .line 17
    .line 18
    return-object p3
.end method

.method public final h(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LX3/k$d;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, LG3/E;->b0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LX3/k$d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p3, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 12
    .line 13
    .line 14
    return-object p3
.end method

.method public final i(LG3/j;LG3/E;)LX3/k$d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p2, p1, v0, v1}, LG3/E;->d0(LG3/j;ZLG3/d;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, LX3/k$d;

    .line 8
    .line 9
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final j(Ljava/lang/Class;LG3/E;)LX3/k$d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            ")",
            "LX3/k$d;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p2, p1, v0, v1}, LG3/E;->e0(Ljava/lang/Class;ZLG3/d;)LG3/o;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, LX3/k$d;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final k(LG3/j;LG3/E;LG3/d;)LX3/k$d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LX3/k$d;

    .line 6
    .line 7
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p3, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 16
    .line 17
    .line 18
    return-object p3
.end method

.method public final l(Ljava/lang/Class;LG3/E;LG3/d;)LX3/k$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LX3/k$d;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, LG3/E;->i0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, LX3/k$d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p3, p2, p1}, LX3/k$d;-><init>(LG3/o;LX3/k;)V

    .line 12
    .line 13
    .line 14
    return-object p3
.end method

.method public abstract m(Ljava/lang/Class;LG3/o;)LX3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LX3/k;"
        }
    .end annotation
.end method

.method public abstract n(Ljava/lang/Class;)LG3/o;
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
.end method
