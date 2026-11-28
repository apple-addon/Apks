.class public final Landroidx/glance/appwidget/protobuf/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/t0;


# instance fields
.field public final a:Landroidx/glance/appwidget/protobuf/l;


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/protobuf/l;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "output"

    .line 5
    .line 6
    invoke-static {p1, v0}, Landroidx/glance/appwidget/protobuf/z;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 10
    .line 11
    iput-object p0, p1, Landroidx/glance/appwidget/protobuf/l;->a:Landroidx/glance/appwidget/protobuf/m;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/glance/appwidget/protobuf/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/l;->n(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Landroidx/glance/appwidget/protobuf/S;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p0, p1, v0}, Landroidx/glance/appwidget/protobuf/l;->y(II)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/l;->a:Landroidx/glance/appwidget/protobuf/m;

    .line 10
    .line 11
    invoke-interface {p3, p2, v0}, Landroidx/glance/appwidget/protobuf/g0;->f(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 12
    .line 13
    .line 14
    const/4 p2, 0x4

    .line 15
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/l;->y(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final c(ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p2, Landroidx/glance/appwidget/protobuf/i;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p2, Landroidx/glance/appwidget/protobuf/i;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/l;->w(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    check-cast p2, Landroidx/glance/appwidget/protobuf/S;

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/l;->v(ILandroidx/glance/appwidget/protobuf/S;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
