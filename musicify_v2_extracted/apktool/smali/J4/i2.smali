.class public final synthetic LJ4/i2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/B;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LJ4/o2;LJ4/B;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJ4/i2;->a:LJ4/B;

    .line 5
    .line 6
    iput-object p3, p0, LJ4/i2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LJ4/i2;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/i2;->a:LJ4/B;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/B;->r0()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, LJ4/B;->c:LJ4/B$b;

    .line 7
    .line 8
    invoke-interface {v1}, LJ4/B$b;->k()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    sget-object v1, LJ4/s4;->b:LJ4/s4;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-interface {v1}, LJ4/B$b;->l0()LJ4/s4;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :goto_0
    iget-object v1, v1, LJ4/s4;->a:LUf/L;

    .line 22
    .line 23
    invoke-virtual {v1}, LUf/C;->r()LUf/z0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    iget-object v3, p0, LJ4/i2;->b:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LJ4/r4;

    .line 40
    .line 41
    iget v4, v2, LJ4/r4;->a:I

    .line 42
    .line 43
    if-nez v4, :cond_1

    .line 44
    .line 45
    iget-object v4, v2, LJ4/r4;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 v2, 0x0

    .line 55
    :goto_1
    if-nez v2, :cond_4

    .line 56
    .line 57
    invoke-static {v3}, LJ4/f;->n(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    return-void

    .line 65
    :cond_4
    :goto_2
    new-instance v1, LJ4/r4;

    .line 66
    .line 67
    iget-object p0, p0, LJ4/i2;->c:Landroid/os/Bundle;

    .line 68
    .line 69
    invoke-direct {v1, v3, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance v0, LJ4/n2;

    .line 77
    .line 78
    invoke-direct {v0, v3}, LJ4/n2;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget-object v1, LZf/h;->INSTANCE:LZf/h;

    .line 82
    .line 83
    new-instance v2, LZf/m$a;

    .line 84
    .line 85
    invoke-direct {v2, p0, v0}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p0, v2, v1}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method
