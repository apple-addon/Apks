.class public final synthetic Lׅ/su;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/su;->B:I

    iput-object p3, p0, Lׅ/su;->X:Ljava/lang/Object;

    iput p1, p0, Lׅ/su;->A:I

    iput-object p4, p0, Lׅ/su;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/js1;Landroid/widget/ListView;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/su;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/su;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/su;->x:Ljava/lang/Object;

    iput p3, p0, Lׅ/su;->A:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/su;->B:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v4, p0, Lׅ/su;->x:Ljava/lang/Object;

    .line 7
    .line 8
    iget v5, p0, Lׅ/su;->A:I

    .line 9
    .line 10
    iget-object v6, p0, Lׅ/su;->X:Ljava/lang/Object;

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast v6, Lׅ/xp1;

    .line 16
    .line 17
    check-cast v4, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 18
    .line 19
    iget-boolean v0, v6, Lׅ/js1;->С:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    if-ne v5, v2, :cond_1

    .line 25
    .line 26
    const v0, 0x7f080826

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4, v2}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-ne v5, v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v4, v2}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f080827

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    if-nez v5, :cond_3

    .line 55
    .line 56
    invoke-virtual {v4, v3}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f08062e

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 66
    .line 67
    .line 68
    :cond_3
    :goto_0
    return-void

    .line 69
    :pswitch_0
    check-cast v6, Lׅ/js1;

    .line 70
    .line 71
    check-cast v4, Landroid/widget/ListView;

    .line 72
    .line 73
    iget-boolean v0, v6, Lׅ/js1;->С:Z

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    invoke-virtual {v4}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    add-int/2addr v7, v0

    .line 87
    sub-int/2addr v7, v2

    .line 88
    if-ge v5, v0, :cond_5

    .line 89
    .line 90
    if-gt v5, v7, :cond_8

    .line 91
    .line 92
    :cond_5
    sub-int/2addr v5, v0

    .line 93
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v0, :cond_8

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-nez v4, :cond_6

    .line 104
    .line 105
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 106
    .line 107
    invoke-direct {v4}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 108
    .line 109
    .line 110
    :cond_6
    :try_start_0
    iget-object v5, v6, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 111
    .line 112
    const v7, 0x101042c

    .line 113
    .line 114
    .line 115
    filled-new-array {v7}, [I

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v5, v7}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v5, v3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-eqz v7, :cond_7

    .line 128
    .line 129
    new-instance v7, Landroid/graphics/drawable/TransitionDrawable;

    .line 130
    .line 131
    new-instance v8, Landroid/graphics/drawable/ColorDrawable;

    .line 132
    .line 133
    invoke-virtual {v5, v3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    invoke-direct {v8, v9}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 138
    .line 139
    .line 140
    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    .line 141
    .line 142
    aput-object v4, v1, v3

    .line 143
    .line 144
    aput-object v8, v1, v2

    .line 145
    .line 146
    invoke-direct {v7, v1}, Landroid/graphics/drawable/TransitionDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 150
    .line 151
    .line 152
    const/16 v0, 0xfa

    .line 153
    .line 154
    invoke-virtual {v7, v0}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 155
    .line 156
    .line 157
    iget-object v0, v6, Lׅ/js1;->B:Landroid/os/Handler;

    .line 158
    .line 159
    new-instance v1, Lׅ/ka;

    .line 160
    .line 161
    const/16 v2, 0x19

    .line 162
    .line 163
    invoke-direct {v1, v6, v2, v7}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    const-wide/16 v2, 0x15e

    .line 167
    .line 168
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 169
    .line 170
    .line 171
    goto :goto_1

    .line 172
    :catchall_0
    move-exception v0

    .line 173
    goto :goto_2

    .line 174
    :cond_7
    :goto_1
    invoke-virtual {v5}, Landroid/content/res/TypedArray;->recycle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    .line 176
    .line 177
    goto :goto_3

    .line 178
    :goto_2
    const-string v1, "SettingsHelperBase"

    .line 179
    .line 180
    const-string v2, ""

    .line 181
    .line 182
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 183
    .line 184
    .line 185
    :cond_8
    :goto_3
    return-void

    .line 186
    :pswitch_1
    check-cast v6, Lׅ/tu;

    .line 187
    .line 188
    iget-object v0, v6, Lׅ/tu;->B:Lׅ/f91;

    .line 189
    .line 190
    invoke-interface {v0, v5, v4}, Lׅ/f91;->х(ILjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    nop

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
