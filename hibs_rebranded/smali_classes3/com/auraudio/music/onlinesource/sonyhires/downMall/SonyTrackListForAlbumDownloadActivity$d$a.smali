.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;->display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d$a;->a:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d$a;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity;)Landroid/widget/ImageView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyTrackListForAlbumDownloadActivity$d$a;->a:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    const/16 v2, 0x14

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v1, v2, v3}, Lcom/auraudio/music/tools/BitmapTool;->doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
