.class Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LvOnClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;

.field private whichView:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;->whichView:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;->whichView:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;->access$000(Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter$LvOnClickListener;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;->mView:Lt5/U$a;

    .line 12
    .line 13
    invoke-interface {v0}, Lt5/U$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
