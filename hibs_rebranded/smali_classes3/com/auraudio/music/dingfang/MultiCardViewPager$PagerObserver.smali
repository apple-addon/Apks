.class Lcom/auraudio/music/dingfang/MultiCardViewPager$PagerObserver;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/MultiCardViewPager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PagerObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/dingfang/MultiCardViewPager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$PagerObserver;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/MultiCardViewPager;Lcom/auraudio/music/dingfang/MultiCardViewPager$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MultiCardViewPager$PagerObserver;-><init>(Lcom/auraudio/music/dingfang/MultiCardViewPager;)V

    return-void
.end method


# virtual methods
.method public onChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$PagerObserver;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->dataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onInvalidated()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$PagerObserver;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->dataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
