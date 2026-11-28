.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->F3(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->a:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 21
    .line 22
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 27
    .line 28
    iget-object v3, v3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->q:LS7/c;

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
