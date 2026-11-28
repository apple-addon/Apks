.class public final synthetic LJ4/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/o;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Z

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LJ4/e1;ZZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/J;->a:LJ4/e1;

    .line 5
    .line 6
    iput-boolean p3, p0, LJ4/J;->b:Z

    .line 7
    .line 8
    iput p4, p0, LJ4/J;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LJ4/B$a;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/J;->a:LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LJ4/B$a;->m()LZf/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-boolean v2, p0, LJ4/J;->b:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, LJ4/B$a;->j()V

    .line 17
    .line 18
    .line 19
    :cond_0
    new-instance p1, LJ4/O;

    .line 20
    .line 21
    iget p0, p0, LJ4/J;->c:I

    .line 22
    .line 23
    invoke-direct {p1, v0, v1, p0}, LJ4/O;-><init>(LJ4/e1;LZf/q;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 27
    .line 28
    invoke-virtual {v1, p1, p0}, LZf/o;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
