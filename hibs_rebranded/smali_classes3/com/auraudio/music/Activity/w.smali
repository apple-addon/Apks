.class public final synthetic Lcom/auraudio/music/Activity/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/AlbumInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumInfoActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/w;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/w;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->w3(Lcom/auraudio/music/Activity/AlbumInfoActivity;Landroid/view/View;I)V

    return-void
.end method
