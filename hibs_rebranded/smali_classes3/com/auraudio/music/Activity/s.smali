.class public final synthetic Lcom/auraudio/music/Activity/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

.field public final synthetic b:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/s;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

    iput-object p2, p0, Lcom/auraudio/music/Activity/s;->b:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/s;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

    iget-object v1, p0, Lcom/auraudio/music/Activity/s;->b:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->c(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;Landroid/view/View;)V

    return-void
.end method
