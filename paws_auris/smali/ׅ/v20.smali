.class public final Lׅ/v20;
.super Lׅ/c5;
.source "_"


# instance fields
.field public final synthetic K:Lׅ/hl;


# direct methods
.method public constructor <init>(Lׅ/hl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/v20;->K:Lׅ/hl;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    invoke-direct {p0, p1}, Lׅ/c5;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final C(I)Lׅ/n1;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lׅ/v20;->K:Lׅ/hl;

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, v1, Lׅ/hl;->К:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget p1, v1, Lׅ/hl;->K:I

    .line 10
    .line 11
    :goto_0
    const/high16 v0, -0x80000000

    .line 12
    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/v20;->о(I)Lׅ/n1;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final e(IILandroid/os/Bundle;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/v20;->K:Lׅ/hl;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/hl;->y:Lcom/google/android/material/chip/Chip;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq p1, v2, :cond_12

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    if-eq p2, p3, :cond_b

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eq p2, v2, :cond_8

    .line 16
    .line 17
    const/16 v2, 0x40

    .line 18
    .line 19
    const/high16 v5, 0x10000

    .line 20
    .line 21
    if-eq p2, v2, :cond_4

    .line 22
    .line 23
    const/16 v2, 0x80

    .line 24
    .line 25
    if-eq p2, v2, :cond_2

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 28
    .line 29
    const/16 v1, 0x10

    .line 30
    .line 31
    if-ne p2, v1, :cond_1

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_0
    if-ne p1, p3, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0, v4}, Landroid/view/View;->playSoundEffect(I)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return v4

    .line 46
    :cond_2
    iget p2, v0, Lׅ/hl;->К:I

    .line 47
    .line 48
    if-ne p2, p1, :cond_3

    .line 49
    .line 50
    iput v3, v0, Lׅ/hl;->К:I

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1, v5}, Lׅ/hl;->К(II)V

    .line 56
    .line 57
    .line 58
    return p3

    .line 59
    :cond_3
    return v4

    .line 60
    :cond_4
    iget-object p2, v0, Lׅ/hl;->x:Landroid/view/accessibility/AccessibilityManager;

    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_7

    .line 67
    .line 68
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-nez p2, :cond_5

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_5
    iget p2, v0, Lׅ/hl;->К:I

    .line 76
    .line 77
    if-eq p2, p1, :cond_7

    .line 78
    .line 79
    if-eq p2, v3, :cond_6

    .line 80
    .line 81
    iput v3, v0, Lׅ/hl;->К:I

    .line 82
    .line 83
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p2, v5}, Lׅ/hl;->К(II)V

    .line 87
    .line 88
    .line 89
    :cond_6
    iput p1, v0, Lׅ/hl;->К:I

    .line 90
    .line 91
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 92
    .line 93
    .line 94
    const p2, 0x8000

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p1, p2}, Lׅ/hl;->К(II)V

    .line 98
    .line 99
    .line 100
    return p3

    .line 101
    :cond_7
    :goto_0
    return v4

    .line 102
    :cond_8
    iget p2, v0, Lׅ/hl;->K:I

    .line 103
    .line 104
    if-eq p2, p1, :cond_9

    .line 105
    .line 106
    return v4

    .line 107
    :cond_9
    iput v3, v0, Lׅ/hl;->K:I

    .line 108
    .line 109
    if-ne p1, p3, :cond_a

    .line 110
    .line 111
    iget-object p2, v0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 112
    .line 113
    iput-boolean v4, p2, Lcom/google/android/material/chip/Chip;->O:Z

    .line 114
    .line 115
    invoke-virtual {p2}, Landroid/view/View;->refreshDrawableState()V

    .line 116
    .line 117
    .line 118
    :cond_a
    const/16 p2, 0x8

    .line 119
    .line 120
    invoke-virtual {v0, p1, p2}, Lׅ/hl;->К(II)V

    .line 121
    .line 122
    .line 123
    return p3

    .line 124
    :cond_b
    iget-object p2, v0, Lׅ/hl;->y:Lcom/google/android/material/chip/Chip;

    .line 125
    .line 126
    invoke-virtual {p2}, Landroid/view/View;->isFocused()Z

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    const/4 v1, 0x0

    .line 131
    if-nez p3, :cond_c

    .line 132
    .line 133
    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-nez p2, :cond_c

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_c
    iget p2, v0, Lׅ/hl;->K:I

    .line 141
    .line 142
    if-ne p2, p1, :cond_d

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_d
    const/16 p3, 0x8

    .line 146
    .line 147
    const/4 v2, 0x1

    .line 148
    const/high16 v3, -0x80000000

    .line 149
    .line 150
    if-eq p2, v3, :cond_f

    .line 151
    .line 152
    iput v3, v0, Lׅ/hl;->K:I

    .line 153
    .line 154
    if-ne p2, v2, :cond_e

    .line 155
    .line 156
    iget-object v4, v0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 157
    .line 158
    iput-boolean v1, v4, Lcom/google/android/material/chip/Chip;->O:Z

    .line 159
    .line 160
    invoke-virtual {v4}, Landroid/view/View;->refreshDrawableState()V

    .line 161
    .line 162
    .line 163
    :cond_e
    invoke-virtual {v0, p2, p3}, Lׅ/hl;->К(II)V

    .line 164
    .line 165
    .line 166
    :cond_f
    if-ne p1, v3, :cond_10

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_10
    iput p1, v0, Lׅ/hl;->K:I

    .line 170
    .line 171
    if-ne p1, v2, :cond_11

    .line 172
    .line 173
    iget-object p2, v0, Lׅ/hl;->Н:Lcom/google/android/material/chip/Chip;

    .line 174
    .line 175
    iput-boolean v2, p2, Lcom/google/android/material/chip/Chip;->O:Z

    .line 176
    .line 177
    invoke-virtual {p2}, Landroid/view/View;->refreshDrawableState()V

    .line 178
    .line 179
    .line 180
    :cond_11
    invoke-virtual {v0, p1, p3}, Lׅ/hl;->К(II)V

    .line 181
    .line 182
    .line 183
    const/4 v1, 0x1

    .line 184
    :goto_1
    return v1

    .line 185
    :cond_12
    invoke-virtual {v1, p2, p3}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    return p1
.end method

.method public final о(I)Lׅ/n1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v20;->K:Lׅ/hl;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/hl;->у(I)Lׅ/n1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 8
    .line 9
    invoke-static {p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lׅ/n1;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lׅ/n1;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
