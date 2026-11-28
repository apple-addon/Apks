.class public final LIh/u;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final c:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LDh/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/u;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LIh/u;->c:LDh/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LIh/u;->c:LDh/g;

    .line 2
    .line 3
    iget-object p0, p0, LIh/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "The mapper returned a null Publisher"

    .line 10
    .line 11
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    check-cast p0, Lzk/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    instance-of v0, p0, LDh/i;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    :try_start_1
    check-cast p0, LDh/i;

    .line 21
    .line 22
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    sget-object p0, LQh/d;->INSTANCE:LQh/d;

    .line 29
    .line 30
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Lzk/b;->b()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance v0, LQh/e;

    .line 38
    .line 39
    invoke-direct {v0, p1, p0}, LQh/e;-><init>(Lzh/f;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    invoke-interface {p0, p1}, Lzk/a;->a(Lzh/f;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catchall_1
    move-exception p0

    .line 59
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method
