.class public Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/CoverListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CoverListHolder"
.end annotation


# instance fields
.field private final checkImg:Landroid/widget/ImageView;

.field private final checkView:Landroid/view/View;

.field private final coverItem:Landroid/widget/ImageView;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;Landroid/view/View;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a0455

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/ImageView;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->coverItem:Landroid/widget/ImageView;

    .line 16
    .line 17
    const v1, 0x7f0a0452

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/ImageView;

    .line 25
    .line 26
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->checkImg:Landroid/widget/ImageView;

    .line 27
    .line 28
    const v2, 0x7f0a017b

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->checkView:Landroid/view/View;

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->x()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-virtual {p2, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$300(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$300(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Landroid/widget/RelativeLayout$LayoutParams;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$300(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    const/high16 v3, 0x41200000    # 10.0f

    .line 95
    .line 96
    const/high16 v4, 0x40800000    # 4.0f

    .line 97
    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    int-to-float p1, p2

    .line 101
    mul-float v1, v1, v4

    .line 102
    .line 103
    mul-float v1, v1, v3

    .line 104
    .line 105
    sub-float/2addr p1, v1

    .line 106
    const/high16 p2, 0x40c00000    # 6.0f

    .line 107
    .line 108
    div-float/2addr p1, p2

    .line 109
    float-to-int p1, p1

    .line 110
    iput p1, v2, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    .line 111
    .line 112
    iput p1, v2, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_0
    int-to-float p1, p2

    .line 116
    mul-float v1, v1, v4

    .line 117
    .line 118
    mul-float v1, v1, v3

    .line 119
    .line 120
    sub-float/2addr p1, v1

    .line 121
    const/high16 p2, 0x40400000    # 3.0f

    .line 122
    .line 123
    div-float/2addr p1, p2

    .line 124
    float-to-int p1, p1

    .line 125
    iput p1, v2, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    .line 126
    .line 127
    iput p1, v2, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 128
    .line 129
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 130
    .line 131
    .line 132
    new-instance p1, Lcom/auraudio/music/ui/adapters/l;

    .line 133
    .line 134
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/l;-><init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->coverItem:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->checkView:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->lambda$new$0(Landroid/view/View;)V

    return-void
.end method

.method private synthetic lambda$new$0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$400(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$400(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;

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
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$OnItemClickListener;->onItemClick(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
