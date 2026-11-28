.class Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$S_ontouchListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/sortlistview/SideBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "S_ontouchListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;)Lt5/h$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-interface {v0, p1, v1, v2}, Lt5/V;->F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, -0x1

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$S_ontouchListener;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;)Lt5/h$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0, p1}, Lt5/V;->e1(I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
