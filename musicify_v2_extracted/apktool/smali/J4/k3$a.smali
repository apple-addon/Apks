.class public final LJ4/k3$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/k3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LJ4/k3;


# direct methods
.method public constructor <init>(LJ4/k3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/k3$a;->a:LJ4/k3;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LJ4/q2;)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2;",
            ")",
            "LZf/q<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_3

    .line 6
    .line 7
    const/16 v1, 0x21

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    new-instance v0, LD9/l;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, LD9/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LJ4/k3$a;->a:LJ4/k3;

    .line 28
    .line 29
    iget-object p0, p0, LJ4/k3;->c:Landroid/os/Handler;

    .line 30
    .line 31
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    new-instance p1, LZf/w;

    .line 35
    .line 36
    invoke-direct {p1}, LZf/b;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v1, LZf/w$a;

    .line 40
    .line 41
    invoke-direct {v1, p1, v0}, LZf/w$a;-><init>(LZf/w;LD9/l;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p1, LZf/w;->h:LZf/p;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_1
    iget-object v0, p0, LJ4/k3$a;->a:LJ4/k3;

    .line 51
    .line 52
    sget v1, LJ4/k3;->k:I

    .line 53
    .line 54
    invoke-virtual {v0}, LJ4/k3;->c()LJ4/o2;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-boolean v0, v0, LJ4/o2;->x:Z

    .line 59
    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    iget-object p0, p0, LJ4/k3$a;->a:LJ4/k3;

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    invoke-virtual {p0, p1, v0}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_2
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_3
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method
