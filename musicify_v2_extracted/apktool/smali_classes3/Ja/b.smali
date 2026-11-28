.class public final LJa/b;
.super Landroid/widget/ArrayAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJa/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/widget/ArrayAdapter<",
        "LK7/a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Landroid/widget/ArrayAdapter;->getItem(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LK7/a;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/widget/ArrayAdapter;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const v0, 0x7f0d03d0

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p2, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    new-instance v0, LJa/b$a;

    .line 27
    .line 28
    invoke-direct {v0}, LJa/b$a;-><init>()V

    .line 29
    .line 30
    .line 31
    const v2, 0x7f0a0ad7

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    iput-object v2, v0, LJa/b$a;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    const v2, 0x7f0a02e9

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    iput-object v2, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const v2, 0x7f0a08d9

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    iput-object v2, v0, LJa/b$a;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    const v2, 0x7f0a01f3

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Landroidx/appcompat/widget/AppCompatRadioButton;

    .line 72
    .line 73
    iput-object v2, v0, LJa/b$a;->d:Landroidx/appcompat/widget/AppCompatRadioButton;

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, LJa/b$a;->d:Landroidx/appcompat/widget/AppCompatRadioButton;

    .line 79
    .line 80
    invoke-virtual {v1, p3}, Landroid/view/View;->setClickable(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, LJa/b$a;

    .line 92
    .line 93
    :goto_0
    iget-object v1, v0, LJa/b$a;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    iget-object v2, p1, LK7/a;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p1, LK7/a;->b:Ljava/lang/String;

    .line 101
    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    iget-object v1, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 112
    .line 113
    invoke-virtual {v1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    iget-object v1, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 117
    .line 118
    iget-object v2, p1, LK7/a;->b:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    iget v1, p1, LK7/a;->i:I

    .line 124
    .line 125
    if-eqz v1, :cond_2

    .line 126
    .line 127
    iget-object v1, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 128
    .line 129
    invoke-virtual {p0}, Landroid/widget/ArrayAdapter;->getContext()Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    iget v2, p1, LK7/a;->i:I

    .line 134
    .line 135
    invoke-virtual {p0, v2}, Landroid/content/Context;->getColor(I)I

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_2
    iget-object v1, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    invoke-virtual {p0}, Landroid/widget/ArrayAdapter;->getContext()Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const v2, 0x7f0603f2

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v2}, Landroid/content/Context;->getColor(I)I

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    invoke-virtual {v1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_3
    :goto_1
    iget-object p0, v0, LJa/b$a;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 161
    .line 162
    const/16 v1, 0x8

    .line 163
    .line 164
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 165
    .line 166
    .line 167
    :goto_2
    iget-object p0, v0, LJa/b$a;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 168
    .line 169
    iget-object v1, p1, LK7/a;->e:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    iget-boolean p0, p1, LK7/a;->g:Z

    .line 175
    .line 176
    if-eqz p0, :cond_4

    .line 177
    .line 178
    iget-object p0, v0, LJa/b$a;->d:Landroidx/appcompat/widget/AppCompatRadioButton;

    .line 179
    .line 180
    const/4 p1, 0x1

    .line 181
    invoke-virtual {p0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 182
    .line 183
    .line 184
    return-object p2

    .line 185
    :cond_4
    iget-object p0, v0, LJa/b$a;->d:Landroidx/appcompat/widget/AppCompatRadioButton;

    .line 186
    .line 187
    invoke-virtual {p0, p3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 188
    .line 189
    .line 190
    return-object p2
.end method
