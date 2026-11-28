.class public final Lcom/apple/android/music/download/fragment/DownloadingFragment$a;
.super Landroidx/recyclerview/widget/p$d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/download/fragment/DownloadingFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroid/graphics/drawable/ColorDrawable;

.field public final synthetic e:Landroid/graphics/drawable/Drawable;

.field public final synthetic f:I

.field public final synthetic g:Lcom/apple/android/music/download/fragment/DownloadingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Landroid/graphics/drawable/ColorDrawable;Landroid/graphics/drawable/Drawable;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->g:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->d:Landroid/graphics/drawable/ColorDrawable;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->e:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->f:I

    .line 8
    .line 9
    invoke-direct {p0}, Landroidx/recyclerview/widget/p$d;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/16 p0, 0xc00

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V
    .locals 10

    .line 1
    iget-object v0, p3, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move/from16 v2, p6

    .line 5
    .line 6
    if-ne v2, v1, :cond_4

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    sub-int/2addr v1, v3

    .line 17
    iget-object v3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->d:Landroid/graphics/drawable/ColorDrawable;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    if-eqz p7, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    const v7, 0x7f060081

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getColor(I)I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    invoke-virtual {v3, v6}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 39
    .line 40
    .line 41
    cmpg-float v6, p4, v4

    .line 42
    .line 43
    if-gez v6, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    float-to-int v7, p4

    .line 50
    add-int/2addr v6, v7

    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    invoke-virtual {v3, v6, v7, v8, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    float-to-int v9, p4

    .line 80
    add-int/2addr v8, v9

    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    invoke-virtual {v3, v6, v7, v8, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    invoke-virtual {v3, v5, v5, v5, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 90
    .line 91
    .line 92
    :goto_0
    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 93
    .line 94
    .line 95
    iget-object v3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->e:Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    if-eqz p7, :cond_3

    .line 98
    .line 99
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    const/4 v8, 0x2

    .line 112
    invoke-static {v1, v6, v8, v7}, LG3/f;->a(IIII)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    add-int/2addr v6, v1

    .line 117
    cmpg-float v4, p4, v4

    .line 118
    .line 119
    iget v7, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->f:I

    .line 120
    .line 121
    if-gez v4, :cond_2

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    sub-int/2addr v4, v7

    .line 128
    sub-int/2addr v4, v5

    .line 129
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    sub-int/2addr v0, v7

    .line 134
    goto :goto_1

    .line 135
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    add-int/2addr v4, v7

    .line 140
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    add-int/2addr v0, v7

    .line 145
    add-int/2addr v0, v5

    .line 146
    :goto_1
    invoke-virtual {v3, v4, v1, v0, v6}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    invoke-virtual {v3, v5, v5, v5, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 151
    .line 152
    .line 153
    :goto_2
    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 154
    .line 155
    .line 156
    :cond_4
    invoke-super/range {p0 .. p7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-lez p2, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;->g:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->s1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lcom/apple/android/music/download/DownloadingViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-wide v0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->e:J

    .line 14
    .line 15
    invoke-virtual {p0, p2, v0, v1}, Lcom/apple/android/music/download/DownloadingViewModel;->onSwiped(IJ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
