.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->f()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public b:Landroid/view/animation/Animation$AnimationListener;

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->a:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->a(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;Z)Z

    .line 14
    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->a:Z

    .line 17
    .line 18
    xor-int/2addr p1, v0

    .line 19
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->a:Z

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-static {p1, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->e(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;Landroid/widget/TextView;)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 45
    .line 46
    iget-object v2, v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    sub-int/2addr v1, v2

    .line 53
    invoke-static {p1, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->d(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;I)I

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->a:Z

    .line 65
    .line 66
    const/16 v2, 0x15e

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 71
    .line 72
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    new-instance v10, Landroid/view/animation/RotateAnimation;

    .line 77
    .line 78
    const/4 v8, 0x1

    .line 79
    const/high16 v9, 0x3f000000    # 0.5f

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    const/high16 v5, 0x43340000    # 180.0f

    .line 83
    .line 84
    const/4 v6, 0x1

    .line 85
    const/high16 v7, 0x3f000000    # 0.5f

    .line 86
    .line 87
    move-object v3, v10

    .line 88
    invoke-direct/range {v3 .. v9}, Landroid/view/animation/RotateAnimation;-><init>(FFIFIF)V

    .line 89
    .line 90
    .line 91
    int-to-long v3, v2

    .line 92
    invoke-virtual {v10, v3, v4}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v10, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 99
    .line 100
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c:Landroid/widget/ImageView;

    .line 101
    .line 102
    invoke-virtual {v0, v10}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 107
    .line 108
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    neg-int v1, v1

    .line 113
    new-instance v10, Landroid/view/animation/RotateAnimation;

    .line 114
    .line 115
    const/4 v8, 0x1

    .line 116
    const/high16 v9, 0x3f000000    # 0.5f

    .line 117
    .line 118
    const/high16 v4, 0x43340000    # 180.0f

    .line 119
    .line 120
    const/4 v5, 0x0

    .line 121
    const/4 v6, 0x1

    .line 122
    const/high16 v7, 0x3f000000    # 0.5f

    .line 123
    .line 124
    move-object v3, v10

    .line 125
    invoke-direct/range {v3 .. v9}, Landroid/view/animation/RotateAnimation;-><init>(FFIFIF)V

    .line 126
    .line 127
    .line 128
    int-to-long v3, v2

    .line 129
    invoke-virtual {v10, v3, v4}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10, v0}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 136
    .line 137
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-virtual {v0, v10}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 140
    .line 141
    .line 142
    :goto_0
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;

    .line 143
    .line 144
    invoke-direct {v0, p0, p1, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;II)V

    .line 145
    .line 146
    .line 147
    int-to-long v1, v2

    .line 148
    invoke-virtual {v0, v1, v2}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->c:Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;

    .line 152
    .line 153
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->b:Landroid/view/animation/Animation$AnimationListener;

    .line 159
    .line 160
    if-nez p1, :cond_3

    .line 161
    .line 162
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$b;

    .line 163
    .line 164
    invoke-direct {p1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;)V

    .line 165
    .line 166
    .line 167
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->b:Landroid/view/animation/Animation$AnimationListener;

    .line 168
    .line 169
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;->b:Landroid/view/animation/Animation$AnimationListener;

    .line 170
    .line 171
    invoke-virtual {v0, p1}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 172
    .line 173
    .line 174
    return-void
.end method
