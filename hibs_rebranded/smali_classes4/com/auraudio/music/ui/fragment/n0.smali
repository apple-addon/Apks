.class public final synthetic Lcom/auraudio/music/ui/fragment/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/E0;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/E0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/n0;->a:Lcom/auraudio/music/ui/fragment/E0;

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/n0;->a:Lcom/auraudio/music/ui/fragment/E0;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/E0;->B1(Lcom/auraudio/music/ui/fragment/E0;Landroid/view/View;I)V

    return-void
.end method
