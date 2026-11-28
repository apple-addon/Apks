.class public Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/DownloadedFragment;->z1(Ljava/util/List;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->b:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->A1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->a:I

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    add-int/2addr p1, p3

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 19
    .line 20
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->A1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 28
    .line 29
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->B1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 34
    .line 35
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->C1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 40
    .line 41
    invoke-static {p4}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->A1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    const/4 p5, 0x0

    .line 46
    invoke-static {p2, p3, p5, p4, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_0

    .line 51
    .line 52
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->c:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 53
    .line 54
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->A1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(I)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$b;->b:LP6/A;

    .line 62
    .line 63
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 64
    .line 65
    .line 66
    return-void
.end method
