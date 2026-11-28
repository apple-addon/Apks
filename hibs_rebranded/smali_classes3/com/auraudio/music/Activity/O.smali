.class public final synthetic Lcom/auraudio/music/Activity/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity$c;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/O;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

    iput-object p2, p0, Lcom/auraudio/music/Activity/O;->b:Ljava/lang/Throwable;

    iput-object p3, p0, Lcom/auraudio/music/Activity/O;->c:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/O;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$c;

    iget-object v1, p0, Lcom/auraudio/music/Activity/O;->b:Ljava/lang/Throwable;

    iget-object v2, p0, Lcom/auraudio/music/Activity/O;->c:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/ArtistInfoActivity$c;->b(Lcom/auraudio/music/Activity/ArtistInfoActivity$c;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnAvatar;)V

    return-void
.end method
