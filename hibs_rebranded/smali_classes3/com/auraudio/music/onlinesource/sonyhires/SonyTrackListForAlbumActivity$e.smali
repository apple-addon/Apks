.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->initImageLoader()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e$a;

    .line 8
    .line 9
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$e;Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
