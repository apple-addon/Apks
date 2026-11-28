.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/d$q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->F3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->G3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;)Landroid/widget/TextView;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumSubInfoBean;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity$e;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAlbumListMallActivity;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
