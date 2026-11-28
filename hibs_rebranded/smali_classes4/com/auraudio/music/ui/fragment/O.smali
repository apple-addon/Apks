.class public final synthetic Lcom/auraudio/music/ui/fragment/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$OnRecyclerViewItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/S;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O;->a:Lcom/auraudio/music/ui/fragment/S;

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O;->a:Lcom/auraudio/music/ui/fragment/S;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/ui/fragment/S;->A1(Lcom/auraudio/music/ui/fragment/S;Landroid/view/View;I)V

    return-void
.end method
