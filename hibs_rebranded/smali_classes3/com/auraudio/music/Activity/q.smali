.class public final synthetic Lcom/auraudio/music/Activity/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/q;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

    iput-object p2, p0, Lcom/auraudio/music/Activity/q;->b:Ljava/lang/Throwable;

    iput-object p3, p0, Lcom/auraudio/music/Activity/q;->c:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/q;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;

    iget-object v1, p0, Lcom/auraudio/music/Activity/q;->b:Ljava/lang/Throwable;

    iget-object v2, p0, Lcom/auraudio/music/Activity/q;->c:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->a(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    return-void
.end method
