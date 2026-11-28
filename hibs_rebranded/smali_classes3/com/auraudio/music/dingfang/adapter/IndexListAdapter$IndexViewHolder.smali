.class Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IndexViewHolder"
.end annotation


# instance fields
.field album_img:Landroid/widget/ImageView;

.field album_name:Landroid/widget/TextView;

.field album_singer:Landroid/widget/TextView;

.field item_view:Landroid/view/View;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;Landroid/view/View;)V
    .locals 0
    .param p1    # Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;->this$0:Lcom/auraudio/music/dingfang/adapter/IndexListAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;->item_view:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a0089

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/widget/ImageView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;->album_img:Landroid/widget/ImageView;

    .line 18
    .line 19
    const p1, 0x7f0a008f

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/TextView;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;->album_name:Landroid/widget/TextView;

    .line 29
    .line 30
    const p1, 0x7f0a0095

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/dingfang/adapter/IndexListAdapter$IndexViewHolder;->album_singer:Landroid/widget/TextView;

    .line 40
    .line 41
    return-void
.end method
