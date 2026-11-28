.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->initListener(Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroidx/drawerlayout/widget/DrawerLayout;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyArtistAlbumListActivity;)Landroid/widget/LinearLayout;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Landroidx/drawerlayout/widget/DrawerLayout;->M(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
