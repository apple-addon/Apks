.class public Lcom/apple/android/music/connect/view/ConnectPostView;
.super Landroid/view/ViewGroup;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/common/R0;

.field public b:I

.field public final c:Landroidx/databinding/ViewDataBinding;

.field public final d:Landroidx/databinding/ViewDataBinding;

.field public final e:Landroidx/databinding/ViewDataBinding;

.field public final f:Landroidx/databinding/ViewDataBinding;

.field public final g:Landroidx/databinding/ViewDataBinding;

.field public final h:Landroidx/databinding/ViewDataBinding;

.field public j:Lcom/apple/android/music/model/ConnectPost;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/connect/view/ConnectPostView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/connect/view/ConnectPostView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    .line 5
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01dd

    const/4 v0, 0x0

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 6
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d9

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 7
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->c:Landroidx/databinding/ViewDataBinding;

    .line 8
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d4

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 9
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->d:Landroidx/databinding/ViewDataBinding;

    .line 10
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d5

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 11
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->e:Landroidx/databinding/ViewDataBinding;

    .line 12
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d6

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 13
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->f:Landroidx/databinding/ViewDataBinding;

    .line 14
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d7

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 15
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->g:Landroidx/databinding/ViewDataBinding;

    .line 16
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01d8

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object p2

    .line 17
    iput-object p2, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->h:Landroidx/databinding/ViewDataBinding;

    .line 18
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01de

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 19
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    const p3, 0x7f0d01dc

    invoke-static {p1, p3, p0, v0, p2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    return-void
.end method


# virtual methods
.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    move p3, p2

    .line 7
    move p4, p3

    .line 8
    :goto_0
    if-ge p3, p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p5

    .line 14
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p5}, Landroid/view/View;->getMeasuredWidth()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {p5, p2, p4, v1, v0}, Lcom/apple/android/music/utils/f1;->k(Landroid/view/View;IIII)V

    .line 23
    .line 24
    .line 25
    add-int/2addr p4, v0

    .line 26
    add-int/lit8 p3, p3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewGroup;->measureChildren(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    if-ge v0, p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v1, v2

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/high16 p2, 0x40000000    # 2.0f

    .line 25
    .line 26
    invoke-static {v1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public setController(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->a:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget-object v3, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 15
    .line 16
    invoke-static {v2}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/16 v3, 0x5f

    .line 21
    .line 22
    invoke-virtual {v2, v3, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public setPosition(I)V
    .locals 5

    .line 1
    iput p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->b:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget-object v3, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 15
    .line 16
    invoke-static {v2}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/16 v4, 0x150

    .line 25
    .line 26
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public setPostCollectionItem(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    instance-of v0, p1, Lcom/apple/android/music/model/ConnectPost;

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/music/model/ConnectPost;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/apple/android/music/model/ConnectPost;->message:Ljava/lang/String;

    .line 17
    .line 18
    const/16 v1, 0x150

    .line 19
    .line 20
    const/16 v2, 0x5f

    .line 21
    .line 22
    const/16 v3, 0x5c

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->c:Landroidx/databinding/ViewDataBinding;

    .line 27
    .line 28
    invoke-virtual {v0, v3, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->a:Lcom/apple/android/music/common/R0;

    .line 32
    .line 33
    invoke-virtual {v0, v2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->b:I

    .line 37
    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 46
    .line 47
    .line 48
    iget-object p1, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 49
    .line 50
    const v4, 0x7f0a07fa

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost;->getTarget()Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost;->getTarget()Lcom/apple/android/music/model/ConnectPost$PostTarget;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost$PostTarget;->getType()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/4 v0, 0x1

    .line 90
    if-eq p1, v0, :cond_3

    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    if-eq p1, v0, :cond_2

    .line 94
    .line 95
    const/16 v0, 0x9

    .line 96
    .line 97
    if-eq p1, v0, :cond_1

    .line 98
    .line 99
    const/16 v0, 0x2a

    .line 100
    .line 101
    if-eq p1, v0, :cond_3

    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->f:Landroidx/databinding/ViewDataBinding;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->e:Landroidx/databinding/ViewDataBinding;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->h:Landroidx/databinding/ViewDataBinding;

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->d:Landroidx/databinding/ViewDataBinding;

    .line 113
    .line 114
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 115
    .line 116
    invoke-virtual {p1, v3, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->a:Lcom/apple/android/music/common/R0;

    .line 120
    .line 121
    invoke-virtual {p1, v2, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    iget v0, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->b:I

    .line 125
    .line 126
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p1, v1, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 134
    .line 135
    .line 136
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost;->getImageUrl()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_5

    .line 149
    .line 150
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->j:Lcom/apple/android/music/model/ConnectPost;

    .line 151
    .line 152
    iget-object v0, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->g:Landroidx/databinding/ViewDataBinding;

    .line 153
    .line 154
    invoke-virtual {v0, v3, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/apple/android/music/connect/view/ConnectPostView;->a:Lcom/apple/android/music/common/R0;

    .line 158
    .line 159
    invoke-virtual {v0, v2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 163
    .line 164
    .line 165
    iget-object p1, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 166
    .line 167
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 168
    .line 169
    .line 170
    :cond_5
    return-void
.end method
