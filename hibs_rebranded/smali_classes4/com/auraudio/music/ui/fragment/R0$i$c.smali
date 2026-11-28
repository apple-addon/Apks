.class public Lcom/auraudio/music/ui/fragment/R0$i$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0$i;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/R0$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0$i;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->b:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->a:I

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    invoke-virtual {p4}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result p4

    .line 33
    sub-int/2addr p2, p4

    .line 34
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    :goto_0
    add-int/2addr p1, p3

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 41
    .line 42
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 43
    .line 44
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 45
    .line 46
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 47
    .line 48
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 49
    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->a:I

    .line 57
    .line 58
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 59
    .line 60
    iget-object p4, p4, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 61
    .line 62
    iget-object p4, p4, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 63
    .line 64
    invoke-virtual {p4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getDirPathList()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    sub-int/2addr p2, p4

    .line 73
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->a:I

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->originalIndex2RealIndex(I)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    goto :goto_0

    .line 89
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 94
    .line 95
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 96
    .line 97
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 98
    .line 99
    .line 100
    move-result-object p3

    .line 101
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 102
    .line 103
    .line 104
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 105
    .line 106
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 107
    .line 108
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 113
    .line 114
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 115
    .line 116
    iget-boolean p4, p3, Lcom/auraudio/music/ui/fragment/R0;->D:Z

    .line 117
    .line 118
    const/4 p5, 0x0

    .line 119
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    invoke-static {p2, p4, p5, p3, p1}, Lcom/auraudio/music/tools/Util;->checkInfo_Player_Playlist(Landroid/content/Context;ZZLcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-nez p2, :cond_2

    .line 128
    .line 129
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 130
    .line 131
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 132
    .line 133
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->A1(Lcom/auraudio/music/ui/fragment/R0;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playRealIndex(I)Z

    .line 138
    .line 139
    .line 140
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->b:LP6/A;

    .line 141
    .line 142
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$c;->c:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 146
    .line 147
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0$i;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->moveToPlayView(Landroid/content/Context;)V

    .line 154
    .line 155
    .line 156
    return-void
.end method
