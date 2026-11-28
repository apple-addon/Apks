.class public final Landroidx/paging/A;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Loi/l<",
            "LT4/n;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final b:LQj/y0;

.field public final c:LQj/l0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/paging/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Landroidx/paging/A;->b:LQj/y0;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/paging/A;->c:LQj/l0;

    .line 23
    .line 24
    return-void
.end method

.method public static final a(Landroidx/paging/A;LT4/n;Landroidx/paging/y;Landroidx/paging/y;)LT4/n;
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object p0, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, LT4/n;->a:Landroidx/paging/x;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    :cond_0
    move-object v0, p0

    .line 13
    :cond_1
    iget-object v1, p2, Landroidx/paging/y;->a:Landroidx/paging/x;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz p3, :cond_2

    .line 17
    .line 18
    iget-object v3, p3, Landroidx/paging/y;->a:Landroidx/paging/x;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    move-object v3, v2

    .line 22
    :goto_0
    invoke-static {v0, v1, v1, v3}, Landroidx/paging/A;->b(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)Landroidx/paging/x;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    iget-object v0, p1, LT4/n;->b:Landroidx/paging/x;

    .line 29
    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    :cond_3
    move-object v0, p0

    .line 33
    :cond_4
    if-eqz p3, :cond_5

    .line 34
    .line 35
    iget-object v1, p3, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_5
    move-object v1, v2

    .line 39
    :goto_1
    iget-object v3, p2, Landroidx/paging/y;->a:Landroidx/paging/x;

    .line 40
    .line 41
    iget-object v4, p2, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 42
    .line 43
    invoke-static {v0, v3, v4, v1}, Landroidx/paging/A;->b(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)Landroidx/paging/x;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    if-eqz p1, :cond_7

    .line 48
    .line 49
    iget-object p1, p1, LT4/n;->c:Landroidx/paging/x;

    .line 50
    .line 51
    if-nez p1, :cond_6

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_6
    move-object p0, p1

    .line 55
    :cond_7
    :goto_2
    if-eqz p3, :cond_8

    .line 56
    .line 57
    iget-object v2, p3, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 58
    .line 59
    :cond_8
    iget-object p1, p2, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 60
    .line 61
    invoke-static {p0, v3, p1, v2}, Landroidx/paging/A;->b(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)Landroidx/paging/x;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    new-instance v4, LT4/n;

    .line 66
    .line 67
    move-object v8, p2

    .line 68
    move-object v9, p3

    .line 69
    invoke-direct/range {v4 .. v9}, LT4/n;-><init>(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/y;Landroidx/paging/y;)V

    .line 70
    .line 71
    .line 72
    return-object v4
.end method

.method public static b(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;)Landroidx/paging/x;
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-object p2

    .line 4
    :cond_0
    instance-of p2, p0, Landroidx/paging/x$b;

    .line 5
    .line 6
    if-eqz p2, :cond_3

    .line 7
    .line 8
    instance-of p1, p1, Landroidx/paging/x$c;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    instance-of p1, p3, Landroidx/paging/x$c;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    return-object p3

    .line 17
    :cond_1
    instance-of p1, p3, Landroidx/paging/x$a;

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    return-object p3

    .line 22
    :cond_2
    return-object p0

    .line 23
    :cond_3
    return-object p3
.end method


# virtual methods
.method public final c(Loi/l;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LT4/n;",
            "LT4/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, Landroidx/paging/A;->b:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, LT4/n;

    .line 9
    .line 10
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    check-cast v3, LT4/n;

    .line 15
    .line 16
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, v1, v3}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    iget-object p0, p0, Landroidx/paging/A;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Loi/l;

    .line 47
    .line 48
    invoke-interface {p1, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method public final d(Landroidx/paging/y;Landroidx/paging/y;)V
    .locals 1

    .line 1
    const-string v0, "sourceLoadStates"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroidx/paging/A$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, Landroidx/paging/A$a;-><init>(Landroidx/paging/A;Landroidx/paging/y;Landroidx/paging/y;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/paging/A;->c(Loi/l;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
