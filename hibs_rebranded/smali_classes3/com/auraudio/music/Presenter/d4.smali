.class public final synthetic Lcom/auraudio/music/Presenter/d4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/d4;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/d4;->b:Landroid/app/Activity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/d4;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/d4;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/d4;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/d4;->b:Landroid/app/Activity;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/d4;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/d4;->d:LP6/A;

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    move-wide v7, p4

    invoke-static/range {v0 .. v8}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->y(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
