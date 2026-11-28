.class public final Landroidx/lifecycle/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/u$b;

.field public final synthetic b:Landroidx/lifecycle/u;

.field public final synthetic c:LNj/l;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u$b;Landroidx/lifecycle/u;LNj/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/j0;->a:Landroidx/lifecycle/u$b;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/lifecycle/j0;->b:Landroidx/lifecycle/u;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/lifecycle/j0;->c:LNj/l;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/lifecycle/j0;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 2

    .line 1
    sget-object p1, Landroidx/lifecycle/u$a;->Companion:Landroidx/lifecycle/u$a$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Landroidx/lifecycle/j0;->a:Landroidx/lifecycle/u$b;

    .line 7
    .line 8
    invoke-static {p1}, Landroidx/lifecycle/u$a$a;->c(Landroidx/lifecycle/u$b;)Landroidx/lifecycle/u$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Landroidx/lifecycle/j0;->c:LNj/l;

    .line 13
    .line 14
    iget-object v1, p0, Landroidx/lifecycle/j0;->b:Landroidx/lifecycle/u;

    .line 15
    .line 16
    if-ne p2, p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Landroidx/lifecycle/j0;->d:Loi/a;

    .line 22
    .line 23
    :try_start_0
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    sget-object p1, Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;

    .line 38
    .line 39
    if-ne p2, p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, Landroidx/lifecycle/y;

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_1
    return-void
.end method
