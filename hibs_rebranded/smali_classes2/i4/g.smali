.class public abstract Li4/g;
.super Li4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Ln4/i;",
        ">",
        "Li4/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Li4/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Li4/a;Ln4/i;Li4/j;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ln4/i;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Li4/j;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li4/a;",
            "TT;",
            "Li4/j;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Li4/h;->n(Li4/a;Ljava/lang/Object;Li4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic m(Li4/a;Ljava/lang/Object;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    check-cast p2, Ln4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Li4/g;->z(Li4/a;Ln4/i;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic n(Li4/a;Ljava/lang/Object;Li4/j;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Li4/j;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    check-cast p2, Ln4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Li4/g;->A(Li4/a;Ln4/i;Li4/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(Li4/a;)V
    .locals 1
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Li4/b;->s(Li4/a;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Li4/g;->w(Li4/a;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Li4/g;->u()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Li4/g;->d:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p1, p0, Li4/g;->e:Li4/a;

    .line 14
    .line 15
    return-void
.end method

.method public abstract t()Ljava/lang/String;
.end method

.method public abstract u()Ljava/lang/Object;
.end method

.method public v()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Li4/g;->t()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Li4/g;->u()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v0, v1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method public abstract w(Li4/a;)V
.end method

.method public x()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Li4/g;->u()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Li4/g;->d:Ljava/lang/Object;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :goto_0
    const/4 v1, 0x1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v3, p0, Li4/g;->d:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :goto_1
    return v1
.end method

.method public y()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public z(Li4/a;Ln4/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li4/a;",
            "TT;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method
