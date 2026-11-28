.class public Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;,
        Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;,
        Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;",
        ">;"
    }
.end annotation


# instance fields
.field private datas:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;",
            ">;"
        }
    .end annotation
.end field

.field private final inflater:Landroid/view/LayoutInflater;

.field private itemClickListener:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->datas:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->inflater:Landroid/view/LayoutInflater;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;)Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->itemClickListener:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->lambda$onBindViewHolder$0(ILandroid/widget/CompoundButton;Z)V

    return-void
.end method

.method private synthetic lambda$onBindViewHolder$0(ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->itemClickListener:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2, p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;->onItemClick(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public getDatas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->datas:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;I)V

    return-void
.end method

.method public onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;I)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->datas:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;

    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->access$000(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)Landroid/widget/TextView;

    move-result-object v1

    iget-object v2, v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->access$100(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)Landroid/widget/CheckBox;

    move-result-object v1

    iget-boolean v0, v0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceBean;->disabled:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->access$100(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)Landroid/widget/CheckBox;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/ui/adapters/e;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/ui/adapters/e;-><init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;I)V

    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;
    .locals 2

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->inflater:Landroid/view/LayoutInflater;

    const v0, 0x7f0d01be

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    .line 3
    new-instance p2, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;

    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;-><init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;Landroid/view/View;)V

    return-object p2
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->itemClickListener:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;

    .line 2
    .line 3
    return-void
.end method
