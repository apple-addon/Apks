.class public final synthetic Lcom/auraudio/music/Activity/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/AlbumArtistInfoMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/f;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/f;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->w3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Landroid/view/View;I)V

    return-void
.end method
