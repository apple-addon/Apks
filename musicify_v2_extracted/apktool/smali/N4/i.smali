.class public abstract LN4/i;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/i$d;,
        LN4/i$c;,
        LN4/i$a;,
        LN4/i$e;,
        LN4/i$f;,
        LN4/i$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LN4/i$d;

.field public final c:LN4/i$c;

.field public d:LN4/i$a;

.field public e:LN4/h;

.field public f:Z

.field public g:LN4/k;

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LN4/i$d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN4/i$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LN4/i$c;-><init>(LN4/i;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/i;->c:LN4/i$c;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iput-object p1, p0, LN4/i;->a:Landroid/content/Context;

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    new-instance p2, LN4/i$d;

    .line 18
    .line 19
    new-instance v0, Landroid/content/ComponentName;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p2, v0}, LN4/i$d;-><init>(Landroid/content/ComponentName;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, LN4/i;->b:LN4/i$d;

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iput-object p2, p0, LN4/i;->b:LN4/i$d;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string p1, "context must not be null"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method


# virtual methods
.method public a(Ljava/lang/String;LN4/i$f;)LN4/i$b;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 6
    .line 7
    const-string p1, "initialMemberRouteId cannot be null."

    .line 8
    .line 9
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw p0
.end method

.method public b(Ljava/lang/String;)LN4/i$e;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 6
    .line 7
    const-string p1, "routeId cannot be null"

    .line 8
    .line 9
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw p0
.end method

.method public c(Ljava/lang/String;LN4/i$f;)LN4/i$e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN4/i;->b(Ljava/lang/String;)LN4/i$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)LN4/i$e;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p2, LN4/i$f;->b:LN4/i$f;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LN4/i;->c(Ljava/lang/String;LN4/i$f;)LN4/i$e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "routeGroupId cannot be null"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string p1, "routeId cannot be null"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public e(LN4/h;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(LN4/k;)V
    .locals 1

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LN4/i;->g:LN4/k;

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, LN4/i;->g:LN4/k;

    .line 9
    .line 10
    iget-boolean p1, p0, LN4/i;->h:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, LN4/i;->h:Z

    .line 16
    .line 17
    iget-object p0, p0, LN4/i;->c:LN4/i$c;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final g(LN4/h;)V
    .locals 1

    .line 1
    invoke-static {}, LN4/m;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LN4/i;->e:LN4/h;

    .line 5
    .line 6
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p1, p0, LN4/i;->e:LN4/h;

    .line 14
    .line 15
    iget-boolean p1, p0, LN4/i;->f:Z

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, LN4/i;->f:Z

    .line 21
    .line 22
    iget-object p0, p0, LN4/i;->c:LN4/i$c;

    .line 23
    .line 24
    const/4 p1, 0x2

    .line 25
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method
