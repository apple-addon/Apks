.class public abstract LO3/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG3/d;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/x;

.field public transient b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LG3/y;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 2
    sget-object p1, LG3/x;->j:LG3/x;

    :cond_0
    iput-object p1, p0, LO3/v;->a:LG3/x;

    return-void
.end method

.method public constructor <init>(LO3/v;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object p1, p1, LO3/v;->a:LG3/x;

    iput-object p1, p0, LO3/v;->a:LG3/x;

    return-void
.end method


# virtual methods
.method public a(LI3/i;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;)",
            "Ljava/util/List<",
            "LG3/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/v;->b:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, LG3/d;->e()LO3/h;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v1}, LG3/b;->Q(LO3/a;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    move-object v0, p1

    .line 28
    :cond_1
    iput-object v0, p0, LO3/v;->b:Ljava/util/List;

    .line 29
    .line 30
    :cond_2
    return-object v0
.end method

.method public final b(LG3/b;)Lv3/n$d;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, LG3/d;->e()LO3/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    if-nez p1, :cond_1

    .line 16
    .line 17
    sget-object p1, LG3/d;->B:Lv3/n$d;

    .line 18
    .line 19
    :cond_1
    return-object p1
.end method

.method public d(LI3/i;Ljava/lang/Class;)Lv3/u$b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, LG3/d;->e()LO3/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2}, LI3/i;->z(Ljava/lang/Class;)Lv3/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {v1}, LO3/a;->g()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, p2, v2}, LI3/i;->r(Ljava/lang/Class;Ljava/lang/Class;)Lv3/u$b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    invoke-virtual {v0, v1}, LG3/b;->V(LO3/a;)Lv3/u$b;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-nez p1, :cond_2

    .line 32
    .line 33
    return-object p2

    .line 34
    :cond_2
    invoke-virtual {p1, p2}, Lv3/u$b;->n(Lv3/u$b;)Lv3/u$b;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getMetadata()LG3/x;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/v;->a:LG3/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public isRequired()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/v;->a:LG3/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/x;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(LI3/i;Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, LI3/i;->v(Ljava/lang/Class;)Lv3/n$d;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, LG3/d;->e()LO3/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    if-nez p2, :cond_2

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    sget-object p1, LG3/d;->B:Lv3/n$d;

    .line 28
    .line 29
    :cond_1
    return-object p1

    .line 30
    :cond_2
    if-nez p1, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    invoke-virtual {p2, p1}, Lv3/n$d;->A(Lv3/n$d;)Lv3/n$d;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :goto_1
    return-object p2
.end method
