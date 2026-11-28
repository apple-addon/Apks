.class public Lcom/auraudio/music/ui/widgets/CircleIndicator$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/CircleIndicator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/CircleIndicator;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-gtz v0, :cond_0

    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, LH7/a;->g()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, LH7/a;->c()V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, LH7/a;->cancel()V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, LH7/a;->g()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, LH7/a;->c()V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, LH7/a;->cancel()V

    .line 89
    .line 90
    .line 91
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-ltz v0, :cond_3

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 112
    .line 113
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 121
    .line 122
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1, v0}, LH7/a;->n(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 130
    .line 131
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, LH7/a;->r()V

    .line 136
    .line 137
    .line 138
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 139
    .line 140
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_4

    .line 145
    .line 146
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 147
    .line 148
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 153
    .line 154
    .line 155
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 156
    .line 157
    invoke-static {v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1, v0}, LH7/a;->n(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 165
    .line 166
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, LH7/a;->r()V

    .line 171
    .line 172
    .line 173
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;->a:Lcom/auraudio/music/ui/widgets/CircleIndicator;

    .line 174
    .line 175
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e(Lcom/auraudio/music/ui/widgets/CircleIndicator;I)I

    .line 176
    .line 177
    .line 178
    :cond_5
    :goto_0
    return-void
.end method
