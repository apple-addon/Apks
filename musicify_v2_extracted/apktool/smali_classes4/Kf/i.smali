.class public final LKf/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LKf/d;


# instance fields
.field public final a:LKf/p;


# direct methods
.method public constructor <init>(LKf/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKf/i;->a:LKf/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LKf/q;)LVe/F;
    .locals 3

    .line 1
    iget-object p0, p0, LKf/i;->a:LKf/p;

    .line 2
    .line 3
    iget-object v0, p0, LKf/p;->c:LMe/n;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, -0x2

    .line 8
    invoke-static {p0}, LKf/p;->a(I)LVe/F;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0}, LKf/p;->b()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const/4 p0, -0x6

    .line 20
    invoke-static {p0}, LKf/p;->a(I)LVe/F;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v1, LVe/l;

    .line 26
    .line 27
    invoke-direct {v1}, LVe/l;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v2, LKf/k;

    .line 31
    .line 32
    invoke-direct {v2, p0, v1, v1, p1}, LKf/k;-><init>(LKf/p;LVe/l;LVe/l;LKf/q;)V

    .line 33
    .line 34
    .line 35
    new-instance p0, LMe/h;

    .line 36
    .line 37
    invoke-direct {p0, v0, v1, v1, v2}, LMe/h;-><init>(LMe/n;LVe/l;LVe/l;LMe/e;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, LMe/n;->a()Landroid/os/Handler;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    iget-object p0, v1, LVe/l;->a:LVe/F;

    .line 48
    .line 49
    return-object p0
.end method

.method public final b(LKf/f;)LVe/F;
    .locals 3

    .line 1
    iget-object p0, p0, LKf/i;->a:LKf/p;

    .line 2
    .line 3
    iget-object v0, p0, LKf/p;->c:LMe/n;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, -0x2

    .line 8
    invoke-static {p0}, LKf/p;->a(I)LVe/F;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0}, LKf/p;->b()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const/4 p0, -0x6

    .line 20
    invoke-static {p0}, LKf/p;->a(I)LVe/F;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v1, LVe/l;

    .line 26
    .line 27
    invoke-direct {v1}, LVe/l;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v2, LKf/j;

    .line 31
    .line 32
    invoke-direct {v2, p0, v1, v1, p1}, LKf/j;-><init>(LKf/p;LVe/l;LVe/l;LKf/f;)V

    .line 33
    .line 34
    .line 35
    new-instance p0, LMe/h;

    .line 36
    .line 37
    invoke-direct {p0, v0, v1, v1, v2}, LMe/h;-><init>(LMe/n;LVe/l;LVe/l;LMe/e;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, LMe/n;->a()Landroid/os/Handler;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 45
    .line 46
    .line 47
    iget-object p0, v1, LVe/l;->a:LVe/F;

    .line 48
    .line 49
    return-object p0
.end method
