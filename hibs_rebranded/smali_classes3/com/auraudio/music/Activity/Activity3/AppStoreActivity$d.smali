.class public Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 8

    .line 1
    const/high16 v0, 0x41700000    # 15.0f

    .line 2
    .line 3
    const/high16 v1, 0x41500000    # 13.0f

    .line 4
    .line 5
    const v2, 0x7f0603eb

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0603ea

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    if-eq p1, v4, :cond_0

    .line 17
    .line 18
    goto/16 :goto_0

    .line 19
    .line 20
    :cond_0
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 21
    .line 22
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->w3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I

    .line 23
    .line 24
    .line 25
    move-result v7

    .line 26
    if-nez v7, :cond_1

    .line 27
    .line 28
    new-instance v6, Landroid/view/animation/TranslateAnimation;

    .line 29
    .line 30
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 31
    .line 32
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->y3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    int-to-float v7, v7

    .line 37
    invoke-direct {v6, v5, v7, v5, v5}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 45
    .line 46
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->z3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-virtual {v5, v7, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 58
    .line 59
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->A3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v3, v5, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 67
    .line 68
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->z3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 76
    .line 77
    invoke-static {v1}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->A3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 86
    .line 87
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->w3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-ne v7, v4, :cond_3

    .line 92
    .line 93
    new-instance v6, Landroid/view/animation/TranslateAnimation;

    .line 94
    .line 95
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 96
    .line 97
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->y3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    int-to-float v7, v7

    .line 102
    invoke-direct {v6, v7, v5, v5, v5}, Landroid/view/animation/TranslateAnimation;-><init>(FFFF)V

    .line 103
    .line 104
    .line 105
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    iget-object v7, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 110
    .line 111
    invoke-static {v7}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->z3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-virtual {v5, v7, v2}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 116
    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 123
    .line 124
    invoke-static {v5}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->A3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-virtual {v2, v5, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 129
    .line 130
    .line 131
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 132
    .line 133
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->z3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->A3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/TextView;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 147
    .line 148
    .line 149
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 150
    .line 151
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->x3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;I)I

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v4}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 155
    .line 156
    .line 157
    const-wide/16 v0, 0x12c

    .line 158
    .line 159
    invoke-virtual {v6, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;

    .line 163
    .line 164
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;->B3(Lcom/auraudio/music/Activity/Activity3/AppStoreActivity;)Landroid/widget/ImageView;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1, v6}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 169
    .line 170
    .line 171
    return-void
.end method
