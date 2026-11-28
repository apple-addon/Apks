.class public Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/j$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lt5/v;->onItemClick(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
