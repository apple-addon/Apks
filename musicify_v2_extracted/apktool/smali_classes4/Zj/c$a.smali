.class public final LZj/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNj/j;
.implements LNj/W0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZj/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LNj/j<",
        "Lkotlin/Unit;",
        ">;",
        "LNj/W0;"
    }
.end annotation


# instance fields
.field public final a:LNj/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/l<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LZj/c;


# direct methods
.method public constructor <init>(LZj/c;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZj/c$a;->b:LZj/c;

    .line 5
    .line 6
    iput-object p2, p0, LZj/c$a;->a:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final E(Ljava/lang/Object;Loi/q;)V
    .locals 2

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    sget-object p2, LZj/c;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iget-object v1, p0, LZj/c$a;->b:LZj/c;

    .line 7
    .line 8
    invoke-virtual {p2, v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, LK/a;

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-direct {p2, v1, v0, p0}, LK/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 18
    .line 19
    invoke-virtual {p0, p2, p1}, LNj/l;->d(Loi/l;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final N(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LNj/l;->N(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(LUj/v;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUj/v<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LNj/l;->c(LUj/v;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Loi/l;Ljava/lang/Object;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1$a;->a:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1$a;

    .line 2
    .line 3
    check-cast p2, Lkotlin/Unit;

    .line 4
    .line 5
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LNj/l;->d(Loi/l;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final f(Ljava/lang/Object;Loi/q;)LUj/y;
    .locals 1

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    new-instance p2, LZj/b;

    .line 4
    .line 5
    iget-object v0, p0, LZj/c$a;->b:LZj/c;

    .line 6
    .line 7
    invoke-direct {p2, v0, p0}, LZj/b;-><init>(LZj/c;LZj/c$a;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, LNj/l;->F(Ljava/lang/Object;Loi/q;)LUj/y;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    sget-object p1, LZj/c;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-virtual {p1, v0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p0
.end method

.method public final g(Ljava/lang/Object;)LUj/y;
    .locals 1

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, v0}, LNj/l;->F(Ljava/lang/Object;Loi/q;)LUj/y;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    iget-object p0, p0, LNj/l;->e:Lei/e;

    .line 4
    .line 5
    return-object p0
.end method

.method public final isActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LZj/c$a;->a:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
