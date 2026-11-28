.class public Lcom/auraudio/music/ui/fragment/S$a;
.super Landroidx/recyclerview/widget/RecyclerView$t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/S;->onResume()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S$a;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$t;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S$a;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/S;->C1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S$a;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/S;->C1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->getAdapterTaskItemManager()Lcom/auraudio/music/tools/AdapterTaskItemTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->pauseAllTasks()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->startAllTasks()V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method
