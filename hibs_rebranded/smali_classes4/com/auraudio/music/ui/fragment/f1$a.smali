.class public Lcom/auraudio/music/ui/fragment/f1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/f1;->E1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/f1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/f1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(II)V
    .locals 3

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
    const-string v2, "dtop()   from->"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "   to->"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 34
    .line 35
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/f1;->B1(Lcom/auraudio/music/ui/fragment/f1;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    if-ltz p1, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-gt p1, v0, :cond_0

    .line 51
    .line 52
    if-ltz p2, :cond_0

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-gt p2, v0, :cond_0

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 65
    .line 66
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 67
    .line 68
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->move(II)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 72
    .line 73
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 79
    .line 80
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 81
    .line 82
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->move(II)Z

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/f1$a;->a:Lcom/auraudio/music/ui/fragment/f1;

    .line 86
    .line 87
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/g1;->r:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 88
    .line 89
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/f1;->B1(Lcom/auraudio/music/ui/fragment/f1;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 90
    .line 91
    .line 92
    :cond_0
    return-void
.end method
