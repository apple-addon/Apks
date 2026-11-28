.class public Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CoverDataSourceListHolder"
.end annotation


# instance fields
.field private final cbCheck:Landroid/widget/CheckBox;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

.field private final tvDataSourceName:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;Landroid/view/View;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0928

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/widget/TextView;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->tvDataSourceName:Landroid/widget/TextView;

    .line 16
    .line 17
    const p1, 0x7f0a0145

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/CheckBox;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->cbCheck:Landroid/widget/CheckBox;

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const v1, 0x7f0804c4

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/ui/adapters/f;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/f;-><init>(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->tvDataSourceName:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->cbCheck:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->lambda$new$0(Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$new$0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->access$200(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;)Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;->access$200(Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;)Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$E;->getLayoutPosition()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$OnItemClickListener;->onItemClick(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter$CoverDataSourceListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverDataSourceManageListAdapter;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
