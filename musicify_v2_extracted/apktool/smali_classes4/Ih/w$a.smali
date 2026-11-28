.class public final LIh/w$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Ljava/lang/Object;",
        "Lzh/f<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-TU;>;"
        }
    .end annotation
.end field

.field public b:Lzk/c;

.field public c:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/o;Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TU;>;TU;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/w$a;->a:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, LIh/w$a;->c:Ljava/util/Collection;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 2
    .line 3
    iput-object v0, p0, LIh/w$a;->b:Lzk/c;

    .line 4
    .line 5
    iget-object v0, p0, LIh/w$a;->a:Lzh/o;

    .line 6
    .line 7
    iget-object p0, p0, LIh/w$a;->c:Ljava/util/Collection;

    .line 8
    .line 9
    invoke-interface {v0, p0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LIh/w$a;->c:Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Lzk/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LIh/w$a;->b:Lzk/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, LQh/g;->n(Lzk/c;Lzk/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LIh/w$a;->b:Lzk/c;

    .line 10
    .line 11
    iget-object v0, p0, LIh/w$a;->a:Lzh/o;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lzh/o;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0x7fffffffffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Lzk/c;->s(J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LIh/w$a;->b:Lzk/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 4
    .line 5
    .line 6
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 7
    .line 8
    iput-object v0, p0, LIh/w$a;->b:Lzk/c;

    .line 9
    .line 10
    return-void
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-object p0, p0, LIh/w$a;->b:Lzk/c;

    .line 2
    .line 3
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LIh/w$a;->c:Ljava/util/Collection;

    .line 3
    .line 4
    sget-object v0, LQh/g;->CANCELLED:LQh/g;

    .line 5
    .line 6
    iput-object v0, p0, LIh/w$a;->b:Lzk/c;

    .line 7
    .line 8
    iget-object p0, p0, LIh/w$a;->a:Lzh/o;

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
