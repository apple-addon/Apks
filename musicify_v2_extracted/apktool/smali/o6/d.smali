.class public final Lo6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld5/b;


# instance fields
.field public final synthetic a:Lo6/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo6/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo6/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo6/e<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo6/d;->a:Lo6/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)V
    .locals 2

    .line 1
    new-instance v0, Lo6/d$b;

    .line 2
    .line 3
    iget-object v1, p0, Lo6/d;->a:Lo6/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2, p1}, Lo6/d$b;-><init>(Lo6/e;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lo6/d;->c(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b(II)V
    .locals 2

    .line 1
    new-instance v0, Lo6/d$d;

    .line 2
    .line 3
    iget-object v1, p0, Lo6/d;->a:Lo6/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2, p1}, Lo6/d$d;-><init>(Lo6/e;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lo6/d;->c(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo6/d;->a:Lo6/e;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit p0

    .line 13
    throw p1
.end method

.method public final d(IILjava/lang/Object;)V
    .locals 1

    .line 1
    new-instance p3, Lo6/d$a;

    .line 2
    .line 3
    iget-object v0, p0, Lo6/d;->a:Lo6/e;

    .line 4
    .line 5
    invoke-direct {p3, v0, p1, p2}, Lo6/d$a;-><init>(Lo6/e;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lo6/d;->c(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e(II)V
    .locals 2

    .line 1
    new-instance v0, Lo6/d$c;

    .line 2
    .line 3
    iget-object v1, p0, Lo6/d;->a:Lo6/e;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2}, Lo6/d$c;-><init>(Lo6/e;II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lo6/d;->c(Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
