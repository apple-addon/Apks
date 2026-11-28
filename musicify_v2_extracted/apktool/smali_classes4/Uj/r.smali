.class public final LUj/r;
.super LNj/C;
.source "MusicApp"

# interfaces
.implements LNj/P;


# instance fields
.field public final synthetic b:LNj/P;

.field public final c:LNj/C;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LNj/C;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LNj/C;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LNj/P;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LNj/P;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, LNj/M;->a:LNj/P;

    .line 16
    .line 17
    :cond_1
    iput-object v0, p0, LUj/r;->b:LNj/P;

    .line 18
    .line 19
    iput-object p1, p0, LUj/r;->c:LNj/C;

    .line 20
    .line 21
    iput-object p2, p0, LUj/r;->d:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final c0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->c:LNj/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LNj/C;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(JLjava/lang/Runnable;Lei/e;)LNj/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->b:LNj/P;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LNj/P;->h(JLjava/lang/Runnable;Lei/e;)LNj/a0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final l0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->c:LNj/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LNj/C;->l0(Lei/e;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(JLNj/l;)V
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->b:LNj/P;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LNj/P;->n(JLNj/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o0(Lei/e;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->c:LNj/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LNj/C;->o0(Lei/e;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LUj/r;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
