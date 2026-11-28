.class public Lm6/C$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/C;->y(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

.field public final synthetic d:LP6/A;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/C$i;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lm6/C$i;->b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 4
    .line 5
    iput-object p3, p0, Lm6/C$i;->c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 6
    .line 7
    iput-object p4, p0, Lm6/C$i;->d:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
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
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lm6/C$i;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p2, p0, Lm6/C$i;->b:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lm6/C;->V(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lm6/C$i;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p1}, Lm6/C;->f0(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lm6/C$i;->c:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 17
    .line 18
    add-int/lit8 p3, p3, -0x1

    .line 19
    .line 20
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    new-instance p3, Lm6/C$i$a;

    .line 33
    .line 34
    invoke-direct {p3, p0, p1}, Lm6/C$i$a;-><init>(Lm6/C$i;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistInfo(Ljava/lang/String;Lc6/a;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object p1, p0, Lm6/C$i;->d:LP6/A;

    .line 41
    .line 42
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 43
    .line 44
    .line 45
    return-void
.end method
