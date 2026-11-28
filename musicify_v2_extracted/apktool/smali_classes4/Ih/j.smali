.class public final LIh/j;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/j$b;,
        LIh/j$c;,
        LIh/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p1, Ljava/util/List;

    .line 5
    .line 6
    iput-object p1, p0, LIh/j;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object p0, p0, LIh/j;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    :try_start_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p0, LQh/d;->INSTANCE:LQh/d;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lzk/b;->b()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    instance-of v0, p1, LTh/a;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v0, LIh/j$b;

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    check-cast v1, LTh/a;

    .line 30
    .line 31
    invoke-direct {v0, v1, p0}, LIh/j$b;-><init>(LTh/a;Ljava/util/Iterator;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    new-instance v0, LIh/j$c;

    .line 39
    .line 40
    invoke-direct {v0, p1, p0}, LIh/j$c;-><init>(Lzh/f;Ljava/util/Iterator;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catchall_1
    move-exception p0

    .line 56
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method
