.class public final synthetic LN5/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN5/b;


# instance fields
.field public final synthetic a:LV5/a;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Landroidx/work/a;

.field public final synthetic d:Landroidx/work/impl/WorkDatabase;


# direct methods
.method public synthetic constructor <init>(LV5/a;Ljava/util/List;Landroidx/work/a;Landroidx/work/impl/WorkDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/s;->a:LV5/a;

    .line 5
    .line 6
    iput-object p2, p0, LN5/s;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LN5/s;->c:Landroidx/work/a;

    .line 9
    .line 10
    iput-object p4, p0, LN5/s;->d:Landroidx/work/impl/WorkDatabase;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d(LU5/r;Z)V
    .locals 3

    .line 1
    new-instance p2, LN5/t;

    .line 2
    .line 3
    iget-object v0, p0, LN5/s;->d:Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    iget-object v1, p0, LN5/s;->b:Ljava/util/List;

    .line 6
    .line 7
    iget-object v2, p0, LN5/s;->c:Landroidx/work/a;

    .line 8
    .line 9
    invoke-direct {p2, v1, p1, v2, v0}, LN5/t;-><init>(Ljava/util/List;LU5/r;Landroidx/work/a;Landroidx/work/impl/WorkDatabase;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LN5/s;->a:LV5/a;

    .line 13
    .line 14
    check-cast p0, Landroidx/work/impl/utils/m;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Landroidx/work/impl/utils/m;->execute(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
