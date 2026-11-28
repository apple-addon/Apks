.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter$1;->this$1:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/auraudio/music/dingfang/CardView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CardView;->getCustomData()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CardView;->getCustomData()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter$1;->this$1:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2300(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;J)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
