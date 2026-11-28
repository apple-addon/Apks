.class Lcom/auraudio/music/dingfang/MultiCardViewPager$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/MultiCardViewPager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/MultiCardViewPager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$3;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$3;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$000(Lcom/auraudio/music/dingfang/MultiCardViewPager;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$3;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->populate()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
