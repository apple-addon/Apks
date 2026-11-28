.class public Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HiFiSearchInfoViewHolder"
.end annotation


# instance fields
.field containerView:Landroid/widget/RelativeLayout;

.field coverView:Landroid/widget/ImageView;

.field formatLayout:Landroid/widget/LinearLayout;

.field mmqImageView:Landroid/widget/ImageView;

.field optionImageView:Landroid/widget/ImageView;

.field public primaryText:Landroid/widget/TextView;

.field secondaryText:Landroid/widget/TextView;

.field thirdText:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a005d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    const v0, 0x7f0a04b5

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 25
    .line 26
    const v0, 0x7f0a04b7

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->secondaryText:Landroid/widget/TextView;

    .line 36
    .line 37
    const v0, 0x7f0a04b4

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/ImageView;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->coverView:Landroid/widget/ImageView;

    .line 47
    .line 48
    const v0, 0x7f0a04b9

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/ImageView;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->mmqImageView:Landroid/widget/ImageView;

    .line 58
    .line 59
    const v0, 0x7f0a06cc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v0, 0x7f0a01fb

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/LinearLayout;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->formatLayout:Landroid/widget/LinearLayout;

    .line 80
    .line 81
    const v0, 0x7f0a04b6

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Landroid/widget/TextView;

    .line 89
    .line 90
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->thirdText:Landroid/widget/TextView;

    .line 91
    .line 92
    return-void
.end method
