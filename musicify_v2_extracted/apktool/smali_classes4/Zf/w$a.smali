.class public final LZf/w$a;
.super LZf/p;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZf/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LZf/p<",
        "LZf/q<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field public final c:LD9/l;

.field public final synthetic d:LZf/w;


# direct methods
.method public constructor <init>(LZf/w;LD9/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZf/w$a;->d:LZf/w;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LZf/w$a;->c:LD9/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LZf/w$a;->d:LZf/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LZf/q;

    .line 2
    .line 3
    iget-object p0, p0, LZf/w$a;->d:LZf/w;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LZf/b;->n(LZf/q;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LZf/w$a;->d:LZf/w;

    .line 2
    .line 3
    invoke-virtual {p0}, LZf/b;->isDone()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LZf/w$a;->c:LD9/l;

    .line 2
    .line 3
    iget-object v0, p0, LD9/l;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/k3$a;

    .line 6
    .line 7
    iget-object p0, p0, LD9/l;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LJ4/q2;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, LJ4/k3$a;->a(LJ4/q2;)LZf/q;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZf/w$a;->c:LD9/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
