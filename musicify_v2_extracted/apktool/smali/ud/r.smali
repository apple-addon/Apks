.class public abstract Lud/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lod/c;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lod/q;

.field public transient b:Lhd/i$d;


# direct methods
.method public constructor <init>(Lod/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 2
    sget-object p1, Lod/q;->k:Lod/q;

    :cond_0
    iput-object p1, p0, Lud/r;->a:Lod/q;

    return-void
.end method

.method public constructor <init>(Lxd/c;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, Lud/r;->a:Lod/q;

    iput-object v0, p0, Lud/r;->a:Lod/q;

    .line 5
    iget-object p1, p1, Lud/r;->b:Lhd/i$d;

    iput-object p1, p0, Lud/r;->b:Lhd/i$d;

    return-void
.end method


# virtual methods
.method public final b(Lqd/f;Ljava/lang/Class;)Lhd/i$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/i$d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lud/r;->b:Lhd/i$d;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lqd/f;->d(Ljava/lang/Class;)Lhd/i$d;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p0}, Lod/c;->a()Lud/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lod/a;->h(Lde/f;)Lhd/i$d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    if-nez p2, :cond_1

    .line 26
    .line 27
    if-nez p1, :cond_3

    .line 28
    .line 29
    sget-object p1, Lod/c;->J:Lhd/i$d;

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    if-nez p1, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    invoke-virtual {p2, p1}, Lhd/i$d;->d(Lhd/i$d;)Lhd/i$d;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    :goto_1
    move-object p1, p2

    .line 40
    :cond_3
    :goto_2
    iput-object p1, p0, Lud/r;->b:Lhd/i$d;

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_4
    return-object v0
.end method

.method public final c(Lqd/f;Ljava/lang/Class;)Lhd/p$b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/f<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/p$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lqd/f;->c()Lod/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Lod/c;->a()Lud/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    check-cast p1, Lqd/g;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object p0, p1, Lqd/g;->h:Lqd/d;

    .line 22
    .line 23
    iget-object p0, p0, Lqd/d;->a:Lhd/p$b;

    .line 24
    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_0
    return-object p0

    .line 29
    :cond_1
    invoke-virtual {p0}, Lde/f;->T0()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast p1, Lqd/g;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Lqd/g;->h(Ljava/lang/Class;)Lqd/c;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p1, p1, Lqd/g;->h:Lqd/d;

    .line 50
    .line 51
    iget-object p1, p1, Lqd/d;->a:Lhd/p$b;

    .line 52
    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    move-object p1, v1

    .line 56
    :cond_2
    if-nez p1, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    move-object v1, p1

    .line 60
    :goto_0
    invoke-virtual {v0, p0}, Lod/a;->y(Lde/f;)Lhd/p$b;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-nez v1, :cond_4

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    invoke-virtual {v1, p0}, Lhd/p$b;->a(Lhd/p$b;)Lhd/p$b;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method
