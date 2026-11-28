.class public Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->z0(ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;


# direct methods
.method public constructor <init>(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 2
    .line 3
    iput-boolean p2, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->a:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 2
    .line 3
    invoke-static {v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->b(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->c(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;Z)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 16
    .line 17
    invoke-static {v0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->j(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;)Landroid/os/Handler;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b$a;-><init>(Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid$b;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
