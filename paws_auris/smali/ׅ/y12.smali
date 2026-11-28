.class public final Lׅ/y12;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/gu0;


# instance fields
.field public A:Lׅ/tt0;

.field public B:Lׅ/ot0;

.field public final synthetic X:Lcom/google/android/material/appbar/MaterialToolbar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/appbar/MaterialToolbar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/y12;->X:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/y12;->B:Lׅ/ot0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/ot0;->y:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/y12;->B:Lׅ/ot0;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lׅ/ot0;->getItem(I)Landroid/view/MenuItem;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 25
    .line 26
    if-ne v2, v3, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lׅ/y12;->X(Lׅ/tt0;)Z

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_1
    return-void
.end method

.method public final B(Lׅ/ny1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final X(Lׅ/tt0;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/y12;->X:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 4
    .line 5
    instance-of v2, v1, Lׅ/ym;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    check-cast v1, Lׅ/ym;

    .line 10
    .line 11
    check-cast v1, Lׅ/vt0;

    .line 12
    .line 13
    iget-object v1, v1, Lׅ/vt0;->B:Landroid/view/CollapsibleActionView;

    .line 14
    .line 15
    invoke-interface {v1}, Landroid/view/CollapsibleActionView;->onActionViewCollapsed()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 30
    .line 31
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, 0x1

    .line 38
    sub-int/2addr v3, v4

    .line 39
    :goto_0
    if-ltz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroid/view/View;

    .line 46
    .line 47
    invoke-virtual {v0, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v3, v3, -0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 59
    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    iput-boolean v1, p1, Lׅ/tt0;->k:Z

    .line 63
    .line 64
    iget-object p1, p1, Lׅ/tt0;->о:Lׅ/ot0;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Lׅ/ot0;->Р(Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->b()V

    .line 70
    .line 71
    .line 72
    return v4
.end method

.method public final x()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final y(Lׅ/tt0;)Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/y12;->X:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->o:I

    .line 4
    .line 5
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 6
    .line 7
    const v3, 0x800003

    .line 8
    .line 9
    .line 10
    const/4 v4, 0x2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Lׅ/d7;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const/4 v6, 0x0

    .line 20
    const v7, 0x7f01003c

    .line 21
    .line 22
    .line 23
    invoke-direct {v2, v5, v6, v7}, Lׅ/d7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 24
    .line 25
    .line 26
    iput-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 27
    .line 28
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->H:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    invoke-virtual {v2, v5}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 34
    .line 35
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->Р:Ljava/lang/CharSequence;

    .line 36
    .line 37
    invoke-virtual {v2, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    and-int/lit8 v5, v1, 0x70

    .line 45
    .line 46
    or-int/2addr v5, v3

    .line 47
    iput v5, v2, Lׅ/z12;->В:I

    .line 48
    .line 49
    iput v4, v2, Lׅ/z12;->B:I

    .line 50
    .line 51
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 52
    .line 53
    invoke-virtual {v5, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    .line 55
    .line 56
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 57
    .line 58
    new-instance v5, Lׅ/z1;

    .line 59
    .line 60
    const/16 v6, 0x8

    .line 61
    .line 62
    invoke-direct {v5, v6, v0}, Lׅ/z1;-><init>(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 69
    .line 70
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-eq v2, v0, :cond_2

    .line 75
    .line 76
    instance-of v5, v2, Landroid/view/ViewGroup;

    .line 77
    .line 78
    if-eqz v5, :cond_1

    .line 79
    .line 80
    check-cast v2, Landroid/view/ViewGroup;

    .line 81
    .line 82
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 83
    .line 84
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    iget-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->P:Lׅ/d7;

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-virtual {p1}, Lׅ/tt0;->getActionView()Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iput-object v2, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 97
    .line 98
    iput-object p1, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 99
    .line 100
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-eq v2, v0, :cond_4

    .line 105
    .line 106
    instance-of v5, v2, Landroid/view/ViewGroup;

    .line 107
    .line 108
    if-eqz v5, :cond_3

    .line 109
    .line 110
    check-cast v2, Landroid/view/ViewGroup;

    .line 111
    .line 112
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 113
    .line 114
    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-static {}, Lcom/google/android/material/appbar/MaterialToolbar;->х()Lׅ/z12;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    and-int/lit8 v1, v1, 0x70

    .line 122
    .line 123
    or-int/2addr v1, v3

    .line 124
    iput v1, v2, Lׅ/z12;->В:I

    .line 125
    .line 126
    iput v4, v2, Lׅ/z12;->B:I

    .line 127
    .line 128
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 136
    .line 137
    .line 138
    :cond_4
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    const/4 v2, 0x1

    .line 143
    sub-int/2addr v1, v2

    .line 144
    :goto_0
    if-ltz v1, :cond_6

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    check-cast v5, Lׅ/z12;

    .line 155
    .line 156
    iget v5, v5, Lׅ/z12;->B:I

    .line 157
    .line 158
    if-eq v5, v4, :cond_5

    .line 159
    .line 160
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 161
    .line 162
    if-eq v3, v5, :cond_5

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 165
    .line 166
    .line 167
    iget-object v5, v0, Lcom/google/android/material/appbar/MaterialToolbar;->n:Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 176
    .line 177
    .line 178
    iput-boolean v2, p1, Lׅ/tt0;->k:Z

    .line 179
    .line 180
    iget-object p1, p1, Lׅ/tt0;->о:Lׅ/ot0;

    .line 181
    .line 182
    const/4 v1, 0x0

    .line 183
    invoke-virtual {p1, v1}, Lׅ/ot0;->Р(Z)V

    .line 184
    .line 185
    .line 186
    iget-object p1, v0, Lcom/google/android/material/appbar/MaterialToolbar;->р:Landroid/view/View;

    .line 187
    .line 188
    instance-of v1, p1, Lׅ/ym;

    .line 189
    .line 190
    if-eqz v1, :cond_7

    .line 191
    .line 192
    check-cast p1, Lׅ/ym;

    .line 193
    .line 194
    check-cast p1, Lׅ/vt0;

    .line 195
    .line 196
    iget-object p1, p1, Lׅ/vt0;->B:Landroid/view/CollapsibleActionView;

    .line 197
    .line 198
    invoke-interface {p1}, Landroid/view/CollapsibleActionView;->onActionViewExpanded()V

    .line 199
    .line 200
    .line 201
    :cond_7
    invoke-virtual {v0}, Lcom/google/android/material/appbar/MaterialToolbar;->b()V

    .line 202
    .line 203
    .line 204
    return v2
.end method

.method public final А(Landroid/content/Context;Lׅ/ot0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/y12;->B:Lׅ/ot0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/y12;->A:Lׅ/tt0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lׅ/ot0;->A(Lׅ/tt0;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object p2, p0, Lׅ/y12;->B:Lׅ/ot0;

    .line 13
    .line 14
    return-void
.end method

.method public final В(Lׅ/ot0;Z)V
    .locals 0

    .line 1
    return-void
.end method
