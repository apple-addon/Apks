.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;

    .line 19
    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAreaInfoBean;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
