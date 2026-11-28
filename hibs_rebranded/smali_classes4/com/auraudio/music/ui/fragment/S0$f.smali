.class public Lcom/auraudio/music/ui/fragment/S0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/S0;->t2(Ljava/io/File;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/S0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S0;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/fragment/S0$f;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/S0$f;->b:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/S0;->Z1(Lcom/auraudio/music/ui/fragment/S0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget p2, p0, Lcom/auraudio/music/ui/fragment/S0$f;->a:I

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p4}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    sub-int/2addr p2, p4

    .line 22
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    add-int/2addr p1, p3

    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 32
    .line 33
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/S0;->Z1(Lcom/auraudio/music/ui/fragment/S0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/S0;->t1(Lcom/auraudio/music/ui/fragment/S0;)Landroid/app/Activity;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 47
    .line 48
    iget-boolean p4, p3, Lcom/auraudio/music/ui/fragment/S0;->C:Z

    .line 49
    .line 50
    const/4 p5, 0x0

    .line 51
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/S0;->Z1(Lcom/auraudio/music/ui/fragment/S0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-static {p2, p4, p5, p3, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_0

    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 62
    .line 63
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/S0;->Z1(Lcom/auraudio/music/ui/fragment/S0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(I)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$f;->b:LP6/A;

    .line 71
    .line 72
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$f;->c:Lcom/auraudio/music/ui/fragment/S0;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/S0;->t1(Lcom/auraudio/music/ui/fragment/S0;)Landroid/app/Activity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->moveToPlayView(Landroid/content/Context;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method
