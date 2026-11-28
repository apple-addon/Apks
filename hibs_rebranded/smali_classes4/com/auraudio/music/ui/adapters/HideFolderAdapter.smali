.class public Lcom/auraudio/music/ui/adapters/HideFolderAdapter;
.super Landroidx/recyclerview/widget/RecyclerView$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;,
        Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$g<",
        "Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;",
        ">;"
    }
.end annotation


# instance fields
.field private mContext:Landroid/content/Context;

.field private mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/m;",
            ">;"
        }
    .end annotation
.end field

.field private mListener:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mListener:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mContext:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$g;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters/HideFolderAdapter;Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->lambda$onBindViewHolder$0(Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$onBindViewHolder$0(Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$E;->getAdapterPosition()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, -0x1

    .line 6
    if-eq p1, p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LH4/m;

    .line 15
    .line 16
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mListener:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-interface {p2, p1}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$OnItemClickListener;->onRemoveItemClick(LH4/m;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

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
    check-cast p1, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;I)V

    return-void
.end method

.method public onBindViewHolder(Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LH4/m;

    .line 3
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;->textView:Landroid/widget/TextView;

    invoke-virtual {p2}, LH4/m;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;->textViewRight:Landroid/widget/TextView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mContext:Landroid/content/Context;

    const v1, 0x7f130585

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 5
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;->textViewRight:Landroid/widget/TextView;

    new-instance v0, Lcom/auraudio/music/ui/adapters/o;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/o;-><init>(Lcom/auraudio/music/ui/adapters/HideFolderAdapter;Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;)V

    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;

    move-result-object p1

    return-object p1
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;
    .locals 3

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0d01b8

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    if-eqz p2, :cond_0

    .line 4
    new-instance p2, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p2, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 5
    new-instance p1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, 0x1

    invoke-direct {p1, v1, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const p1, 0x7f0801b7

    .line 6
    invoke-virtual {p2, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 7
    move-object p1, v0

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 8
    :cond_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;

    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/HideFolderAdapter;Landroid/view/View;)V

    return-object p1
.end method

.method public updateData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->mData:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
