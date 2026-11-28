.class public final synthetic LZ2/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Landroidx/glance/appwidget/a;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/glance/appwidget/a;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ2/p0;->a:Landroidx/glance/appwidget/a;

    .line 5
    .line 6
    iput p2, p0, LZ2/p0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LZ2/p0;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lc3/b$a;

    .line 2
    .line 3
    sget v0, Landroidx/glance/appwidget/a;->b:I

    .line 4
    .line 5
    invoke-static {}, Lc3/b$c;->y()Lc3/b$c$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LZ2/p0;->a:Landroidx/glance/appwidget/a;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 20
    .line 21
    .line 22
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 23
    .line 24
    check-cast v2, Lc3/b$c;

    .line 25
    .line 26
    invoke-static {v2, v1}, Lc3/b$c;->r(Lc3/b$c;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 33
    .line 34
    check-cast v1, Lc3/b$c;

    .line 35
    .line 36
    iget v2, p0, LZ2/p0;->b:I

    .line 37
    .line 38
    invoke-static {v1, v2}, Lc3/b$c;->s(Lc3/b$c;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 45
    .line 46
    check-cast v1, Lc3/b$c;

    .line 47
    .line 48
    iget-object p0, p0, LZ2/p0;->c:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, p0}, Lc3/b$c;->t(Lc3/b$c;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Lc3/b$c;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 63
    .line 64
    check-cast p1, Lc3/b;

    .line 65
    .line 66
    invoke-static {p1, p0}, Lc3/b;->u(Lc3/b;Lc3/b$c;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
