.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->X3()LY7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadingCancelled(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->m1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    const/16 p1, 0x14

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/tools/BitmapTool;->doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p3, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 9
    .line 10
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onLoadingFailed(Ljava/lang/String;Landroid/view/View;LT7/b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    return-void
.end method
