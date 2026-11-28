.class public Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AdapterTaskItemTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DispoTaskItem"
.end annotation


# instance fields
.field private disposable:Loa/c;

.field private position:I

.field private task:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj<",
            "Loa/c;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj<",
            "Loa/c;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->position:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->task:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->task:Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    iput p2, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->position:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public action()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->task:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 16
    .line 17
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->task:Ljava/lang/ref/WeakReference;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->position:I

    .line 36
    .line 37
    invoke-interface {v0, v1}, Lcom/auraudio/music/tools/AdapterTaskItemTool$TargetObj;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Loa/c;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public empty()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 13
    .line 14
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 18
    .line 19
    :cond_0
    iput-object v1, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->task:Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/tools/AdapterTaskItemTool$DispoTaskItem;->disposable:Loa/c;

    .line 18
    .line 19
    :cond_0
    return-void
.end method
