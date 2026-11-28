.class public final synthetic Lcom/auraudio/music/Activity/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/ArtistInfoMediaListRecyclerAdapter$OnRecyclerItemClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/B;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/B;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity;->B3(Lcom/auraudio/music/Activity/ArtistInfoActivity;Landroid/view/View;I)V

    return-void
.end method
