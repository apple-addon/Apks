.class public final synthetic Lcom/auraudio/music/ui/adapters/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/q;->a:Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/q;->a:Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;

    invoke-static {v0, p1}, Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;->b(Lcom/auraudio/music/ui/adapters/LrcDataSourceManageListAdapter$LrcDataSourceListHolder;Landroid/view/View;)V

    return-void
.end method
