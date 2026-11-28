.class public abstract LS3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LO3/b;LI3/i;LG3/b;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/b;",
            "LI3/i<",
            "*>;",
            "LG3/b;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p1}, LS3/d;->c(LI3/i;LO3/b;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(LO3/h;LI3/i;LG3/b;LG3/j;)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/h;",
            "LI3/i<",
            "*>;",
            "LG3/b;",
            "LG3/j;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p1, p4}, LS3/d;->d(LI3/i;LO3/h;LG3/j;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(LI3/i;LO3/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p1, v0}, LS3/d;->a(LO3/b;LI3/i;LG3/b;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public d(LI3/i;LO3/h;LG3/j;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/j;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p1, v0, p3}, LS3/d;->b(LO3/h;LI3/i;LG3/b;LG3/j;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public e(LI3/i;LO3/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p1, v0}, LS3/d;->a(LO3/b;LI3/i;LG3/b;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public f(LI3/i;LO3/h;LG3/j;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/j;",
            ")",
            "Ljava/util/Collection<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p1, v0, p3}, LS3/d;->b(LO3/h;LI3/i;LG3/b;LG3/j;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract g(Ljava/util/Collection;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/Class<",
            "*>;>;)V"
        }
    .end annotation
.end method

.method public varargs abstract h([LS3/b;)V
.end method

.method public varargs abstract i([Ljava/lang/Class;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation
.end method
