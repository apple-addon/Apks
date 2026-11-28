.class Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter$S_ontouchListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/SideBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "S_ontouchListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouchedLetterChanged()V
    .locals 0

    return-void
.end method

.method public onTouchingLetterChanged(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;->mISongFragmentView:Lt5/f$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;->access$000(Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-interface {v0, p1, v1, v2}, Lt5/V;->F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, -0x1

    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumListInArtistPresenter;->mISongFragmentView:Lt5/f$a;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lt5/V;->e1(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
