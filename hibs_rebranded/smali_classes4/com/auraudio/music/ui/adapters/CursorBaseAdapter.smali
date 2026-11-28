.class public abstract Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;
.super Landroidx/cursoradapter/widget/a;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/fragment/N0$k;


# instance fields
.field private comHandler:Landroid/os/Handler;

.field public currentHeight:I

.field public currentSongPos:I

.field private mContext:Landroid/content/Context;

.field public mGridView:Landroid/widget/GridView;

.field public mListView:Landroid/widget/ListView;

.field private mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/Cursor;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/cursoradapter/widget/a;-><init>(Landroid/content/Context;Landroid/database/Cursor;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, -0x1

    .line 5
    iput p2, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentHeight:I

    .line 6
    .line 7
    new-instance p2, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->comHandler:Landroid/os/Handler;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, p0, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public getGridViewScrollY()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    neg-int v2, v2

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    mul-int v1, v1, v0

    .line 31
    .line 32
    add-int/2addr v2, v1

    .line 33
    return v2
.end method

.method public getScrollY()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    neg-int v2, v2

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    mul-int v1, v1, v0

    .line 31
    .line 32
    add-int/2addr v2, v1

    .line 33
    return v2
.end method

.method public jumpToCurrentSongPos()V
    .locals 6

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "currentSongPos:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget v2, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentSongPos:I

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "mListView.getScrollY():"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->getScrollY()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/Recorder;->GetInstacne()Lcom/auraudio/music/tools/Recorder;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lcom/auraudio/music/tools/Recorder;->get_which_menu_option()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    const/4 v2, 0x1

    .line 58
    const-wide/16 v3, 0x1f4

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    if-ne v1, v2, :cond_1

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    const-string v1, "gridView not null"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentHeight:I

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->getGridViewScrollY()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-ne v0, v1, :cond_0

    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 81
    .line 82
    invoke-static {v0, v5}, Lcom/auraudio/music/tools/Util;->jumpToCurrentSongPos(Landroid/widget/GridView;I)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mGridView:Landroid/widget/GridView;

    .line 87
    .line 88
    iget v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentSongPos:I

    .line 89
    .line 90
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->jumpToCurrentSongPos(Landroid/widget/GridView;I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->comHandler:Landroid/os/Handler;

    .line 94
    .line 95
    new-instance v1, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$1;

    .line 96
    .line 97
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 105
    .line 106
    if-eqz v0, :cond_3

    .line 107
    .line 108
    iget v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentHeight:I

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->getScrollY()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-ne v0, v1, :cond_2

    .line 115
    .line 116
    iget v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentHeight:I

    .line 117
    .line 118
    if-lez v0, :cond_2

    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 121
    .line 122
    invoke-static {v0, v5}, Lcom/auraudio/music/tools/Util;->jumpToCurrentSongPos(Landroid/widget/ListView;I)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 127
    .line 128
    iget v1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentSongPos:I

    .line 129
    .line 130
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/Util;->jumpToCurrentSongPos(Landroid/widget/ListView;I)V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->comHandler:Landroid/os/Handler;

    .line 134
    .line 135
    new-instance v1, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$2;

    .line 136
    .line 137
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 141
    .line 142
    .line 143
    :cond_3
    :goto_0
    return-void
.end method

.method public removePlayStateListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
