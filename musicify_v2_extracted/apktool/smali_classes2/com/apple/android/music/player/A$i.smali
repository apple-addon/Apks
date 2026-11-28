.class public final Lcom/apple/android/music/player/A$i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->Y(Lq8/m9;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/A$i;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/A$i;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    instance-of p4, p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 13
    .line 14
    const/4 p5, 0x0

    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p3, p5

    .line 21
    :goto_0
    const/4 p4, 0x0

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    iget p3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move p3, p4

    .line 28
    :goto_1
    sub-int/2addr p2, p3

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    instance-of p6, p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 34
    .line 35
    if-eqz p6, :cond_2

    .line 36
    .line 37
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move-object p3, p5

    .line 41
    :goto_2
    if-eqz p3, :cond_3

    .line 42
    .line 43
    iget p3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move p3, p4

    .line 47
    :goto_3
    sub-int/2addr p2, p3

    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    sub-int/2addr p2, p3

    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    sub-int/2addr p2, p3

    .line 58
    iget-boolean p3, p0, Lcom/apple/android/music/player/A$i;->a:Z

    .line 59
    .line 60
    iget-boolean p0, p0, Lcom/apple/android/music/player/A$i;->b:Z

    .line 61
    .line 62
    if-nez p3, :cond_9

    .line 63
    .line 64
    if-eqz p0, :cond_6

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    instance-of p3, p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 71
    .line 72
    if-eqz p3, :cond_4

    .line 73
    .line 74
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    move-object p0, p5

    .line 78
    :goto_4
    if-eqz p0, :cond_5

    .line 79
    .line 80
    iget p0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_5
    move p0, p4

    .line 84
    :goto_5
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    :goto_6
    add-int/2addr p3, p0

    .line 89
    goto :goto_e

    .line 90
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    instance-of p6, p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 99
    .line 100
    if-eqz p6, :cond_7

    .line 101
    .line 102
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_7
    move-object p3, p5

    .line 106
    :goto_7
    if-eqz p3, :cond_8

    .line 107
    .line 108
    iget p3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_8
    move p3, p4

    .line 112
    :goto_8
    sub-int/2addr p0, p3

    .line 113
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    :goto_9
    sub-int p3, p0, p3

    .line 118
    .line 119
    goto :goto_e

    .line 120
    :cond_9
    if-eqz p0, :cond_c

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 127
    .line 128
    .line 129
    move-result-object p3

    .line 130
    instance-of p6, p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 131
    .line 132
    if-eqz p6, :cond_a

    .line 133
    .line 134
    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 135
    .line 136
    goto :goto_a

    .line 137
    :cond_a
    move-object p3, p5

    .line 138
    :goto_a
    if-eqz p3, :cond_b

    .line 139
    .line 140
    iget p3, p3, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 141
    .line 142
    goto :goto_b

    .line 143
    :cond_b
    move p3, p4

    .line 144
    :goto_b
    sub-int/2addr p0, p3

    .line 145
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 146
    .line 147
    .line 148
    move-result p3

    .line 149
    goto :goto_9

    .line 150
    :cond_c
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    instance-of p3, p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 155
    .line 156
    if-eqz p3, :cond_d

    .line 157
    .line 158
    check-cast p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 159
    .line 160
    goto :goto_c

    .line 161
    :cond_d
    move-object p0, p5

    .line 162
    :goto_c
    if-eqz p0, :cond_e

    .line 163
    .line 164
    iget p0, p0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 165
    .line 166
    goto :goto_d

    .line 167
    :cond_e
    move p0, p4

    .line 168
    :goto_d
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 169
    .line 170
    .line 171
    move-result p3

    .line 172
    goto :goto_6

    .line 173
    :goto_e
    int-to-float p0, p3

    .line 174
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotX(F)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    instance-of p3, p0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 182
    .line 183
    if-eqz p3, :cond_f

    .line 184
    .line 185
    move-object p5, p0

    .line 186
    check-cast p5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 187
    .line 188
    :cond_f
    if-eqz p5, :cond_10

    .line 189
    .line 190
    iget p4, p5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 191
    .line 192
    :cond_10
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    add-int/2addr p0, p4

    .line 197
    int-to-float p0, p0

    .line 198
    int-to-float p2, p2

    .line 199
    const/high16 p3, 0x40000000    # 2.0f

    .line 200
    .line 201
    div-float/2addr p2, p3

    .line 202
    add-float/2addr p2, p0

    .line 203
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotY(F)V

    .line 204
    .line 205
    .line 206
    return-void
.end method
