.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->K3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lf6/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p3}, Lf6/f;->getItem(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lp6/c;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->K3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lf6/f;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget p1, p1, Lf6/f;->c:I

    .line 20
    .line 21
    if-ne p1, p3, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$i;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 30
    .line 31
    invoke-static {p1, p3}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->I3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
