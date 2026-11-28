.class public final Landroidx/glance/appwidget/protobuf/r;
.super Landroidx/glance/appwidget/protobuf/q;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/q<",
        "Landroidx/glance/appwidget/protobuf/x$d;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/util/Map$Entry;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/glance/appwidget/protobuf/x$d;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance p0, Landroidx/glance/appwidget/protobuf/p$a;

    .line 5
    .line 6
    invoke-direct {p0, p3, p2}, Landroidx/glance/appwidget/protobuf/p$a;-><init>(ILandroidx/glance/appwidget/protobuf/S;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/p;->a:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroidx/glance/appwidget/protobuf/x$e;

    .line 16
    .line 17
    return-object p0
.end method

.method public final c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Landroidx/glance/appwidget/protobuf/t<",
            "Landroidx/glance/appwidget/protobuf/x$d;",
            ">;"
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$c;

    .line 2
    .line 3
    iget-object p0, p1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 4
    .line 5
    return-object p0
.end method

.method public final d(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Landroidx/glance/appwidget/protobuf/t<",
            "Landroidx/glance/appwidget/protobuf/x$d;",
            ">;"
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$c;

    .line 2
    .line 3
    iget-object p0, p1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 4
    .line 5
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/t;->b:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->a()Landroidx/glance/appwidget/protobuf/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iput-object p0, p1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 14
    .line 15
    :cond_0
    iget-object p0, p1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 16
    .line 17
    return-object p0
.end method

.method public final e(Landroidx/glance/appwidget/protobuf/S;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Landroidx/glance/appwidget/protobuf/x$c;

    .line 2
    .line 3
    return p0
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$c;

    .line 2
    .line 3
    iget-object p0, p1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->g()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$e;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$e;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/glance/appwidget/protobuf/x$e;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final j(Ljava/util/Map$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/glance/appwidget/protobuf/x$d;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object p0, Landroidx/glance/appwidget/protobuf/r$a;->a:[I

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    throw p0
.end method
