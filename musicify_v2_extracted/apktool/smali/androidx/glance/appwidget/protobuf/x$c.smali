.class public abstract Landroidx/glance/appwidget/protobuf/x$c;
.super Landroidx/glance/appwidget/protobuf/x;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/T;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/glance/appwidget/protobuf/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Landroidx/glance/appwidget/protobuf/x$c<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/glance/appwidget/protobuf/x<",
        "TMessageType;TBuilderType;>;",
        "Landroidx/glance/appwidget/protobuf/T;"
    }
.end annotation


# instance fields
.field protected extensions:Landroidx/glance/appwidget/protobuf/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/t<",
            "Landroidx/glance/appwidget/protobuf/x$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/glance/appwidget/protobuf/x;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/glance/appwidget/protobuf/t;->d:Landroidx/glance/appwidget/protobuf/t;

    .line 5
    .line 6
    iput-object v0, p0, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/glance/appwidget/protobuf/x;
    .locals 1

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/x$f;->GET_DEFAULT_INSTANCE:Landroidx/glance/appwidget/protobuf/x$f;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroidx/glance/appwidget/protobuf/x;->i(Landroidx/glance/appwidget/protobuf/x$f;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/glance/appwidget/protobuf/x;

    .line 8
    .line 9
    return-object p0
.end method

.method public final newBuilderForType()Landroidx/glance/appwidget/protobuf/x$a;
    .locals 1

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/x$f;->NEW_BUILDER:Landroidx/glance/appwidget/protobuf/x$f;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroidx/glance/appwidget/protobuf/x;->i(Landroidx/glance/appwidget/protobuf/x$f;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/glance/appwidget/protobuf/x$a;

    .line 8
    .line 9
    return-object p0
.end method
