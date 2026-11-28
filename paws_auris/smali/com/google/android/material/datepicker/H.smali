.class public final Lcom/google/android/material/datepicker/H;
.super Lׅ/m41;
.source "_"


# instance fields
.field public A1:Lcom/google/android/material/datepicker/Month;

.field public B1:I

.field public C1:Lׅ/zi;

.field public D1:Landroidx/recyclerview/widget/RecyclerView;

.field public E1:Landroidx/recyclerview/widget/RecyclerView;

.field public F1:Landroid/view/View;

.field public G1:Landroid/view/View;

.field public x1:I

.field public y1:Lcom/google/android/material/datepicker/DateSelector;

.field public z1:Lcom/google/android/material/datepicker/CalendarConstraints;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/m41;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final H(Lcom/google/android/material/datepicker/Month;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 4
    .line 5
    check-cast v0, Lcom/google/android/material/datepicker/С;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/google/android/material/datepicker/Month;->P(Lcom/google/android/material/datepicker/Month;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/material/datepicker/Month;->P(Lcom/google/android/material/datepicker/Month;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    sub-int v0, v1, v0

    .line 26
    .line 27
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-le v2, v3, :cond_0

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v2, 0x0

    .line 39
    :goto_0
    if-lez v0, :cond_1

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 49
    .line 50
    add-int/lit8 v0, v1, -0x3

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->J(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    new-instance v0, Lׅ/dj;

    .line 58
    .line 59
    const/4 v2, 0x1

    .line 60
    invoke-direct {v0, v1, v2, p0}, Lׅ/dj;-><init>(IILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    if-eqz v2, :cond_3

    .line 68
    .line 69
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 70
    .line 71
    add-int/lit8 v0, v1, 0x3

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->J(I)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 77
    .line 78
    new-instance v0, Lׅ/dj;

    .line 79
    .line 80
    const/4 v2, 0x1

    .line 81
    invoke-direct {v0, v1, v2, p0}, Lׅ/dj;-><init>(IILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 89
    .line 90
    new-instance v0, Lׅ/dj;

    .line 91
    .line 92
    const/4 v2, 0x1

    .line 93
    invoke-direct {v0, v1, v2, p0}, Lׅ/dj;-><init>(IILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/B;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 7
    .line 8
    :cond_0
    const-string v0, "THEME_RES_ID_KEY"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/google/android/material/datepicker/H;->x1:I

    .line 15
    .line 16
    const-string v0, "GRID_SELECTOR_KEY"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/google/android/material/datepicker/DateSelector;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/android/material/datepicker/H;->y1:Lcom/google/android/material/datepicker/DateSelector;

    .line 25
    .line 26
    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 35
    .line 36
    const-string v0, "CURRENT_MONTH_KEY"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/google/android/material/datepicker/Month;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 45
    .line 46
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    .line 1
    new-instance p3, Landroid/view/ContextThemeWrapper;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/google/android/material/datepicker/H;->x1:I

    .line 8
    .line 9
    invoke-direct {p3, v0, v1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lׅ/zi;

    .line 13
    .line 14
    invoke-direct {v0, p3}, Lׅ/zi;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/android/material/datepicker/H;->C1:Lׅ/zi;

    .line 18
    .line 19
    invoke-virtual {p1, p3}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 26
    .line 27
    const v1, 0x101020d

    .line 28
    .line 29
    .line 30
    invoke-static {p3, v1}, Lcom/google/android/material/datepicker/Р;->P(Landroid/content/Context;I)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    const v2, 0x7f0400fa

    .line 39
    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const v2, 0x7f0400f5

    .line 44
    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    :goto_0
    invoke-virtual {p1, v2, p2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/B;->requireContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const v2, 0x7f0b0325

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    const v6, 0x7f0b0326

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    add-int/2addr v6, v2

    .line 74
    const v2, 0x7f0b0324

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    add-int/2addr v2, v6

    .line 82
    const v6, 0x7f0b0315

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    sget v7, Lcom/google/android/material/datepicker/О;->Х:I

    .line 90
    .line 91
    const v8, 0x7f0b0310

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    mul-int v8, v8, v7

    .line 99
    .line 100
    sub-int/2addr v7, v4

    .line 101
    const v9, 0x7f0b0323

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v9}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    mul-int v9, v9, v7

    .line 109
    .line 110
    add-int/2addr v9, v8

    .line 111
    const v7, 0x7f0b030d

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v7}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    add-int/2addr v2, v6

    .line 119
    add-int/2addr v2, v9

    .line 120
    add-int/2addr v2, p2

    .line 121
    invoke-virtual {p1, v2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 122
    .line 123
    .line 124
    const p2, 0x7f0d0632

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Landroid/widget/GridView;

    .line 132
    .line 133
    new-instance v2, Lׅ/eq0;

    .line 134
    .line 135
    const/4 v6, 0x0

    .line 136
    invoke-direct {v2, v6}, Lׅ/eq0;-><init>(I)V

    .line 137
    .line 138
    .line 139
    invoke-static {p2, v2}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 140
    .line 141
    .line 142
    new-instance v2, Lׅ/ps;

    .line 143
    .line 144
    invoke-direct {v2}, Lׅ/ps;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, v2}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 148
    .line 149
    .line 150
    iget v0, v0, Lcom/google/android/material/datepicker/Month;->x:I

    .line 151
    .line 152
    invoke-virtual {p2, v0}, Landroid/widget/GridView;->setNumColumns(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 156
    .line 157
    .line 158
    const p2, 0x7f0d0636

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 166
    .line 167
    iput-object p2, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 168
    .line 169
    new-instance p2, Lׅ/fq0;

    .line 170
    .line 171
    invoke-direct {p2, p0, v5, v5}, Lׅ/fq0;-><init>(Lcom/google/android/material/datepicker/H;II)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 175
    .line 176
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->N(Lׅ/kc1;)V

    .line 177
    .line 178
    .line 179
    iget-object p2, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 180
    .line 181
    const-string v0, "MONTHS_VIEW_GROUP_TAG"

    .line 182
    .line 183
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    new-instance p2, Lcom/google/android/material/datepicker/С;

    .line 187
    .line 188
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->y1:Lcom/google/android/material/datepicker/DateSelector;

    .line 189
    .line 190
    iget-object v2, p0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 191
    .line 192
    new-instance v3, Lcom/google/android/material/datepicker/у;

    .line 193
    .line 194
    invoke-direct {v3, p0}, Lcom/google/android/material/datepicker/у;-><init>(Lcom/google/android/material/datepicker/H;)V

    .line 195
    .line 196
    .line 197
    invoke-direct {p2, p3, v0, v2, v3}, Lcom/google/android/material/datepicker/С;-><init>(Landroid/view/ContextThemeWrapper;Lcom/google/android/material/datepicker/DateSelector;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/у;)V

    .line 198
    .line 199
    .line 200
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 201
    .line 202
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView;->L(Lׅ/ec1;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p3}, Landroid/view/ContextThemeWrapper;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    const v2, 0x7f0c004f

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    const v2, 0x7f0d0639

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 224
    .line 225
    iput-object v3, p0, Lcom/google/android/material/datepicker/H;->D1:Landroidx/recyclerview/widget/RecyclerView;

    .line 226
    .line 227
    if-eqz v3, :cond_1

    .line 228
    .line 229
    iput-boolean v4, v3, Landroidx/recyclerview/widget/RecyclerView;->a:Z

    .line 230
    .line 231
    new-instance v5, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 232
    .line 233
    invoke-direct {v5, v0}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v5}, Landroidx/recyclerview/widget/RecyclerView;->N(Lׅ/kc1;)V

    .line 237
    .line 238
    .line 239
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->D1:Landroidx/recyclerview/widget/RecyclerView;

    .line 240
    .line 241
    new-instance v3, Lcom/google/android/material/datepicker/e;

    .line 242
    .line 243
    invoke-direct {v3, p0}, Lcom/google/android/material/datepicker/e;-><init>(Lcom/google/android/material/datepicker/H;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->L(Lׅ/ec1;)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->D1:Landroidx/recyclerview/widget/RecyclerView;

    .line 250
    .line 251
    new-instance v3, Lcom/google/android/material/datepicker/К;

    .line 252
    .line 253
    invoke-direct {v3, p0}, Lcom/google/android/material/datepicker/К;-><init>(Lcom/google/android/material/datepicker/H;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->X(Lׅ/hc1;)V

    .line 257
    .line 258
    .line 259
    :cond_1
    const v0, 0x7f0d05ec

    .line 260
    .line 261
    .line 262
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    if-eqz v3, :cond_2

    .line 267
    .line 268
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    .line 273
    .line 274
    const-string v3, "SELECTOR_TOGGLE_TAG"

    .line 275
    .line 276
    invoke-virtual {v0, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    new-instance v3, Lׅ/gf;

    .line 280
    .line 281
    const/4 v5, 0x4

    .line 282
    invoke-direct {v3, v5, p0}, Lׅ/gf;-><init>(ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-static {v0, v3}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 286
    .line 287
    .line 288
    const v3, 0x7f0d05ee

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 296
    .line 297
    const-string v5, "NAVIGATION_PREV_TAG"

    .line 298
    .line 299
    invoke-virtual {v3, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    const v5, 0x7f0d05ed

    .line 303
    .line 304
    .line 305
    invoke-virtual {p1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    check-cast v5, Lcom/google/android/material/button/MaterialButton;

    .line 310
    .line 311
    const-string v6, "NAVIGATION_NEXT_TAG"

    .line 312
    .line 313
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    iput-object v2, p0, Lcom/google/android/material/datepicker/H;->F1:Landroid/view/View;

    .line 321
    .line 322
    const v2, 0x7f0d0631

    .line 323
    .line 324
    .line 325
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    iput-object v2, p0, Lcom/google/android/material/datepicker/H;->G1:Landroid/view/View;

    .line 330
    .line 331
    invoke-virtual {p0, v4}, Lcom/google/android/material/datepicker/H;->Р(I)V

    .line 332
    .line 333
    .line 334
    iget-object v2, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 335
    .line 336
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    invoke-virtual {v2, v4}, Lcom/google/android/material/datepicker/Month;->Р(Landroid/content/Context;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 345
    .line 346
    .line 347
    iget-object v2, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 348
    .line 349
    new-instance v4, Lcom/google/android/material/datepicker/K;

    .line 350
    .line 351
    invoke-direct {v4, p0, p2, v0}, Lcom/google/android/material/datepicker/K;-><init>(Lcom/google/android/material/datepicker/H;Lcom/google/android/material/datepicker/С;Lcom/google/android/material/button/MaterialButton;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v2, v4}, Landroidx/recyclerview/widget/RecyclerView;->x(Lׅ/mc1;)V

    .line 355
    .line 356
    .line 357
    new-instance v2, Lׅ/z1;

    .line 358
    .line 359
    const/4 v4, 0x5

    .line 360
    invoke-direct {v2, v4, p0}, Lׅ/z1;-><init>(ILjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 364
    .line 365
    .line 366
    new-instance v0, Lcom/google/android/material/datepicker/Н;

    .line 367
    .line 368
    const/4 v2, 0x0

    .line 369
    invoke-direct {v0, p0, p2, v2}, Lcom/google/android/material/datepicker/Н;-><init>(Lcom/google/android/material/datepicker/H;Lcom/google/android/material/datepicker/С;I)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 373
    .line 374
    .line 375
    new-instance v0, Lcom/google/android/material/datepicker/Н;

    .line 376
    .line 377
    const/4 v2, 0x1

    .line 378
    invoke-direct {v0, p0, p2, v2}, Lcom/google/android/material/datepicker/Н;-><init>(Lcom/google/android/material/datepicker/H;Lcom/google/android/material/datepicker/С;I)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 382
    .line 383
    .line 384
    :cond_2
    invoke-static {p3, v1}, Lcom/google/android/material/datepicker/Р;->P(Landroid/content/Context;I)Z

    .line 385
    .line 386
    .line 387
    move-result p3

    .line 388
    if-nez p3, :cond_7

    .line 389
    .line 390
    new-instance p3, Lׅ/s11;

    .line 391
    .line 392
    const/16 v0, 0x9

    .line 393
    .line 394
    invoke-direct {p3, v0}, Lׅ/s11;-><init>(I)V

    .line 395
    .line 396
    .line 397
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 398
    .line 399
    iget-object v1, p3, Lׅ/s11;->X:Ljava/lang/Object;

    .line 400
    .line 401
    check-cast v1, Lׅ/cw1;

    .line 402
    .line 403
    iget-object v2, p3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 406
    .line 407
    if-ne v2, v0, :cond_3

    .line 408
    .line 409
    goto :goto_1

    .line 410
    :cond_3
    if-eqz v2, :cond_5

    .line 411
    .line 412
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView;->a0:Ljava/util/ArrayList;

    .line 413
    .line 414
    if-eqz v2, :cond_4

    .line 415
    .line 416
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    :cond_4
    iget-object v2, p3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 422
    .line 423
    const/4 v3, 0x0

    .line 424
    iput-object v3, v2, Landroidx/recyclerview/widget/RecyclerView;->L:Lׅ/s11;

    .line 425
    .line 426
    :cond_5
    iput-object v0, p3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 427
    .line 428
    if-eqz v0, :cond_7

    .line 429
    .line 430
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->L:Lׅ/s11;

    .line 431
    .line 432
    if-nez v2, :cond_6

    .line 433
    .line 434
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->x(Lׅ/mc1;)V

    .line 435
    .line 436
    .line 437
    iget-object v0, p3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 438
    .line 439
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 440
    .line 441
    iput-object p3, v0, Landroidx/recyclerview/widget/RecyclerView;->L:Lׅ/s11;

    .line 442
    .line 443
    new-instance v0, Landroid/widget/Scroller;

    .line 444
    .line 445
    iget-object v1, p3, Lׅ/s11;->A:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 448
    .line 449
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 454
    .line 455
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 456
    .line 457
    .line 458
    invoke-direct {v0, v1, v2}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {p3}, Lׅ/s11;->f()V

    .line 462
    .line 463
    .line 464
    goto :goto_1

    .line 465
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 466
    .line 467
    const-string p2, "An instance of OnFlingListener already set."

    .line 468
    .line 469
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    throw p1

    .line 473
    :cond_7
    :goto_1
    iget-object p3, p0, Lcom/google/android/material/datepicker/H;->E1:Landroidx/recyclerview/widget/RecyclerView;

    .line 474
    .line 475
    iget-object v0, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 476
    .line 477
    iget-object p2, p2, Lcom/google/android/material/datepicker/С;->х:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 478
    .line 479
    iget-object p2, p2, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 480
    .line 481
    invoke-virtual {p2, v0}, Lcom/google/android/material/datepicker/Month;->P(Lcom/google/android/material/datepicker/Month;)I

    .line 482
    .line 483
    .line 484
    move-result p2

    .line 485
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->J(I)V

    .line 486
    .line 487
    .line 488
    return-object p1
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "THEME_RES_ID_KEY"

    .line 2
    .line 3
    iget v1, p0, Lcom/google/android/material/datepicker/H;->x1:I

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    const-string v0, "GRID_SELECTOR_KEY"

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/material/datepicker/H;->y1:Lcom/google/android/material/datepicker/DateSelector;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "CURRENT_MONTH_KEY"

    .line 23
    .line 24
    iget-object v1, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final Н(Lׅ/kq0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/m41;->w1:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Р(I)V
    .locals 4

    .line 1
    iput p1, p0, Lcom/google/android/material/datepicker/H;->B1:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/16 v1, 0x8

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->D1:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 12
    .line 13
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 14
    .line 15
    check-cast p1, Lcom/google/android/material/datepicker/e;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 18
    .line 19
    iget v3, v3, Lcom/google/android/material/datepicker/Month;->X:I

    .line 20
    .line 21
    iget-object p1, p1, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 26
    .line 27
    iget p1, p1, Lcom/google/android/material/datepicker/Month;->X:I

    .line 28
    .line 29
    sub-int/2addr v3, p1

    .line 30
    invoke-virtual {v0, v3}, Lׅ/kc1;->V(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->F1:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->G1:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    const/4 v0, 0x1

    .line 45
    if-ne p1, v0, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->F1:Landroid/view/View;

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->G1:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/google/android/material/datepicker/H;->A1:Lcom/google/android/material/datepicker/Month;

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/H;->H(Lcom/google/android/material/datepicker/Month;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method
