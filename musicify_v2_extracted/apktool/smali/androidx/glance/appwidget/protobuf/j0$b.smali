.class public final Landroidx/glance/appwidget/protobuf/j0$b;
.super Landroidx/glance/appwidget/protobuf/j0$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/glance/appwidget/protobuf/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/glance/appwidget/protobuf/j0<",
        "TK;TV;>.e;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroidx/glance/appwidget/protobuf/j0;


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/protobuf/j0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/j0$b;->b:Landroidx/glance/appwidget/protobuf/j0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Landroidx/glance/appwidget/protobuf/j0$e;-><init>(Landroidx/glance/appwidget/protobuf/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/glance/appwidget/protobuf/j0$a;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/j0$b;->b:Landroidx/glance/appwidget/protobuf/j0;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Landroidx/glance/appwidget/protobuf/j0$a;-><init>(Landroidx/glance/appwidget/protobuf/j0;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
