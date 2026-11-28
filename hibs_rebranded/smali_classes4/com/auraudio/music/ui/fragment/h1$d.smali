.class public Lcom/auraudio/music/ui/fragment/h1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/h1;->B1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/h1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/h1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$d;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1$d;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/h1;->y1(Lcom/auraudio/music/ui/fragment/h1;)Lt5/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1$d;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/h1;->y1(Lcom/auraudio/music/ui/fragment/h1;)Lt5/Y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1, p2}, Lt5/Y;->move(II)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$d;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/h1;->updateUI()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
