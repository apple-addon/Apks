.class public Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<VH:",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;"
    }
.end annotation


# instance fields
.field private logger:Lorg/apache/log4j/Logger;

.field protected mContext:Landroid/content/Context;

.field mLastExecutionTime:J

.field protected mLoadingUuid:Ljava/lang/String;

.field protected mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;

    .line 5
    .line 6
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->logger:Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLastExecutionTime:J

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public addPlayStateListener()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->initPlayStateListener()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getItemCount()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public initPlayStateListener()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 11
    .line 12
    new-instance v2, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter$1;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1, p0, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public notifyDataSetChanged2()V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLastExecutionTime:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x14

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-gtz v4, :cond_0

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->logger:Lorg/apache/log4j/Logger;

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "tag-n debug 9-27 duration : "

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, "  ingore this notify"

    .line 30
    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    iput-wide v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLastExecutionTime:J

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public removePlayStateListener()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setFocusMoveLisener(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setLoadingItem(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mLoadingUuid:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->notifyDataSetChanged2()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPlayEventAdapterRefreshListener(Lcom/auraudio/music/ui/fragment/R1$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mUpdatePlayStateListener:Lcom/auraudio/music/ui/fragment/R1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/fragment/R1;->f(Lcom/auraudio/music/ui/fragment/R1$b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
