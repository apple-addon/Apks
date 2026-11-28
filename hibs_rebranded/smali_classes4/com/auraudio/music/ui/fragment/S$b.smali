.class public Lcom/auraudio/music/ui/fragment/S$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/S;->T1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->E1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->E1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->E1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/S;->G1(Lcom/auraudio/music/ui/fragment/S;I)I

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->N1(Lcom/auraudio/music/ui/fragment/S;)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/S;->M1(Lcom/auraudio/music/ui/fragment/S;I)I

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 53
    .line 54
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/S;->O1(Lcom/auraudio/music/ui/fragment/S;)Landroid/app/Activity;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const/4 v2, 0x0

    .line 59
    const-string v3, "albumHeight"

    .line 60
    .line 61
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 66
    .line 67
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/S;->P1(Lcom/auraudio/music/ui/fragment/S;)Landroidx/recyclerview/widget/GridLayoutManager;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/S;->H1(Lcom/auraudio/music/ui/fragment/S;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;->b0(I)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 81
    .line 82
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/S;->F1(Lcom/auraudio/music/ui/fragment/S;)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 87
    .line 88
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/S;->H1(Lcom/auraudio/music/ui/fragment/S;)I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    div-int/2addr v1, v2

    .line 93
    if-eq v0, v1, :cond_0

    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 100
    .line 101
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/S;->O1(Lcom/auraudio/music/ui/fragment/S;)Landroid/app/Activity;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 109
    .line 110
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->C1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->udpateAlbumHeight()V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S$b;->a:Lcom/auraudio/music/ui/fragment/S;

    .line 118
    .line 119
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S;->E1(Lcom/auraudio/music/ui/fragment/S;)Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    new-instance v1, Lcom/auraudio/music/ui/fragment/S$b$a;

    .line 124
    .line 125
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/S$b$a;-><init>(Lcom/auraudio/music/ui/fragment/S$b;)V

    .line 126
    .line 127
    .line 128
    const-wide/16 v2, 0x64

    .line 129
    .line 130
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 131
    .line 132
    .line 133
    :cond_0
    return-void
.end method
