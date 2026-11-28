.class public LM6/v$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/v;->C1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/v;


# direct methods
.method public constructor <init>(LM6/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/v$a;->a:LM6/v;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 3

    .line 1
    const-class v0, LM6/v;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LM6/v$a;->a:LM6/v;

    .line 5
    .line 6
    iget-object v1, v1, LM6/v;->e:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LH4/s;

    .line 13
    .line 14
    iget-object v2, p0, LM6/v$a;->a:LM6/v;

    .line 15
    .line 16
    iget-object v2, v2, LM6/v;->e:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LM6/v$a;->a:LM6/v;

    .line 22
    .line 23
    iget-object p1, p1, LM6/v;->e:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1, p2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LM6/v$a;->a:LM6/v;

    .line 29
    .line 30
    invoke-static {p1}, LM6/v;->z1(LM6/v;)LM6/v$c;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, LM6/v$a;->a:LM6/v;

    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    iput-boolean p2, p1, LM6/v;->f:Z

    .line 41
    .line 42
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1
.end method

.method public b(I)V
    .locals 0

    .line 1
    return-void
.end method
