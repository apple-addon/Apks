.class public final synthetic Lcom/auraudio/music/ui/adapters/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/f;->a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/f;->a:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;

    invoke-static {v0, p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->b(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;Landroid/view/View;)V

    return-void
.end method
