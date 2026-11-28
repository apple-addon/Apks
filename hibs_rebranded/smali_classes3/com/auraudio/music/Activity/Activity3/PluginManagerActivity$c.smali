.class public Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;
.super Lo4/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;->i:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lo4/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public G(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;->i:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->w3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lt5/N;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1, p2}, Lt5/N;->onSlideRemoveFinsh(Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Ln4/f;)Ln4/f;
    .locals 4

    .line 1
    if-eq p1, p2, :cond_0

    .line 2
    .line 3
    check-cast p3, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 4
    .line 5
    invoke-virtual {p3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->cloneInfo()Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p3, 0x7f0a0422

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    check-cast p3, Ljava/lang/Boolean;

    .line 17
    .line 18
    const v0, 0x7f0a0421

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Boolean;

    .line 26
    .line 27
    const v1, 0x7f0a0420

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/Boolean;

    .line 35
    .line 36
    const v2, 0x7f0a0423

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Ljava/lang/Boolean;

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v3, "getDataItemData toView : is_can_re_move: "

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v3, ",is_can_move: "

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v3, ",is_can_change_recycler: "

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v3, ",is_can_remove_item: "

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const-string v3, "PluginManagerActivity"

    .line 87
    .line 88
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {p1, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanChangeRecycler(Z)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanReDrag(Z)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result p3

    .line 109
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanMove(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCanSlideRemove(Z)V

    .line 117
    .line 118
    .line 119
    const/4 p2, 0x0

    .line 120
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    return-object p1

    .line 124
    :cond_0
    return-object p3
.end method

.method public i()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    invoke-super {p0}, Lo4/c;->i()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public n()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public v(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lo4/c;->v(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 2
    .line 3
    .line 4
    if-eq p1, p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$g;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lh4/a;

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2, p3}, Lh4/a;->getItem(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;->i:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->w3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lt5/N;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0, p1, p2, p3, p4}, Lt5/N;->onDragFinish(Landroidx/recyclerview/widget/RecyclerView;Lcom/auraudio/music/tools/DspPluginItemInfo;II)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity$c;->i:Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->w3(Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;)Lt5/N;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1, p3, p4}, Lt5/N;->onSlideChangePosition(II)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void
.end method
