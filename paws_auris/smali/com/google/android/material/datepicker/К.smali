.class public final Lcom/google/android/material/datepicker/К;
.super Lׅ/hc1;
.source "_"


# instance fields
.field public final B:Ljava/util/Calendar;

.field public final synthetic А:Lcom/google/android/material/datepicker/H;

.field public final В:Ljava/util/Calendar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/H;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/К;->А:Lcom/google/android/material/datepicker/H;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, Lׅ/a62;->x(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/google/android/material/datepicker/К;->В:Ljava/util/Calendar;

    .line 12
    .line 13
    invoke-static {p1}, Lׅ/a62;->x(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/google/android/material/datepicker/К;->B:Ljava/util/Calendar;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lׅ/qc1;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/ec1;

    .line 6
    .line 7
    instance-of v3, v2, Lcom/google/android/material/datepicker/e;

    .line 8
    .line 9
    if-eqz v3, :cond_6

    .line 10
    .line 11
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->о:Lׅ/kc1;

    .line 12
    .line 13
    instance-of v4, v3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    goto/16 :goto_6

    .line 18
    .line 19
    :cond_0
    check-cast v2, Lcom/google/android/material/datepicker/e;

    .line 20
    .line 21
    iget-object v2, v2, Lcom/google/android/material/datepicker/e;->A:Lcom/google/android/material/datepicker/H;

    .line 22
    .line 23
    check-cast v3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 24
    .line 25
    iget-object v4, v0, Lcom/google/android/material/datepicker/К;->А:Lcom/google/android/material/datepicker/H;

    .line 26
    .line 27
    iget-object v5, v4, Lcom/google/android/material/datepicker/H;->y1:Lcom/google/android/material/datepicker/DateSelector;

    .line 28
    .line 29
    invoke-interface {v5}, Lcom/google/android/material/datepicker/DateSelector;->А()Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/4 v8, 0x0

    .line 38
    :goto_0
    if-ge v8, v6, :cond_6

    .line 39
    .line 40
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    add-int/lit8 v8, v8, 0x1

    .line 45
    .line 46
    check-cast v9, Lׅ/r31;

    .line 47
    .line 48
    iget-object v10, v9, Lׅ/r31;->В:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v9, v9, Lׅ/r31;->B:Ljava/lang/Object;

    .line 51
    .line 52
    if-eqz v10, :cond_5

    .line 53
    .line 54
    if-nez v9, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    check-cast v10, Ljava/lang/Long;

    .line 58
    .line 59
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 60
    .line 61
    .line 62
    move-result-wide v10

    .line 63
    iget-object v12, v0, Lcom/google/android/material/datepicker/К;->В:Ljava/util/Calendar;

    .line 64
    .line 65
    invoke-virtual {v12, v10, v11}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 66
    .line 67
    .line 68
    check-cast v9, Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v9

    .line 74
    iget-object v11, v0, Lcom/google/android/material/datepicker/К;->B:Ljava/util/Calendar;

    .line 75
    .line 76
    invoke-virtual {v11, v9, v10}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 77
    .line 78
    .line 79
    const/4 v9, 0x1

    .line 80
    invoke-virtual {v12, v9}, Ljava/util/Calendar;->get(I)I

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    iget-object v12, v2, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 85
    .line 86
    iget-object v12, v12, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 87
    .line 88
    iget v12, v12, Lcom/google/android/material/datepicker/Month;->X:I

    .line 89
    .line 90
    sub-int/2addr v10, v12

    .line 91
    invoke-virtual {v11, v9}, Ljava/util/Calendar;->get(I)I

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    iget-object v11, v2, Lcom/google/android/material/datepicker/H;->z1:Lcom/google/android/material/datepicker/CalendarConstraints;

    .line 96
    .line 97
    iget-object v11, v11, Lcom/google/android/material/datepicker/CalendarConstraints;->B:Lcom/google/android/material/datepicker/Month;

    .line 98
    .line 99
    iget v11, v11, Lcom/google/android/material/datepicker/Month;->X:I

    .line 100
    .line 101
    sub-int/2addr v9, v11

    .line 102
    invoke-virtual {v3, v10}, Landroidx/recyclerview/widget/LinearLayoutManager;->р(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    invoke-virtual {v3, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;->р(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    iget v13, v3, Landroidx/recyclerview/widget/GridLayoutManager;->g:I

    .line 111
    .line 112
    div-int/2addr v10, v13

    .line 113
    div-int/2addr v9, v13

    .line 114
    move v13, v10

    .line 115
    :goto_1
    if-gt v13, v9, :cond_5

    .line 116
    .line 117
    iget v14, v3, Landroidx/recyclerview/widget/GridLayoutManager;->g:I

    .line 118
    .line 119
    mul-int v14, v14, v13

    .line 120
    .line 121
    invoke-virtual {v3, v14}, Landroidx/recyclerview/widget/LinearLayoutManager;->р(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v14

    .line 125
    if-nez v14, :cond_2

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_2
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 129
    .line 130
    .line 131
    move-result v15

    .line 132
    iget-object v7, v4, Lcom/google/android/material/datepicker/H;->C1:Lׅ/zi;

    .line 133
    .line 134
    iget-object v7, v7, Lׅ/zi;->A:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v7, Lׅ/e3;

    .line 137
    .line 138
    iget-object v7, v7, Lׅ/e3;->B:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v7, Landroid/graphics/Rect;

    .line 141
    .line 142
    iget v7, v7, Landroid/graphics/Rect;->top:I

    .line 143
    .line 144
    add-int/2addr v15, v7

    .line 145
    invoke-virtual {v14}, Landroid/view/View;->getBottom()I

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    iget-object v14, v4, Lcom/google/android/material/datepicker/H;->C1:Lׅ/zi;

    .line 150
    .line 151
    iget-object v14, v14, Lׅ/zi;->A:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v14, Lׅ/e3;

    .line 154
    .line 155
    iget-object v14, v14, Lׅ/e3;->B:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v14, Landroid/graphics/Rect;

    .line 158
    .line 159
    iget v14, v14, Landroid/graphics/Rect;->bottom:I

    .line 160
    .line 161
    sub-int/2addr v7, v14

    .line 162
    if-ne v13, v10, :cond_3

    .line 163
    .line 164
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    invoke-virtual {v11}, Landroid/view/View;->getWidth()I

    .line 169
    .line 170
    .line 171
    move-result v16

    .line 172
    div-int/lit8 v16, v16, 0x2

    .line 173
    .line 174
    add-int v16, v16, v14

    .line 175
    .line 176
    move/from16 v14, v16

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_3
    const/4 v14, 0x0

    .line 180
    :goto_2
    if-ne v13, v9, :cond_4

    .line 181
    .line 182
    invoke-virtual {v12}, Landroid/view/View;->getLeft()I

    .line 183
    .line 184
    .line 185
    move-result v16

    .line 186
    invoke-virtual {v12}, Landroid/view/View;->getWidth()I

    .line 187
    .line 188
    .line 189
    move-result v17

    .line 190
    div-int/lit8 v17, v17, 0x2

    .line 191
    .line 192
    add-int v17, v17, v16

    .line 193
    .line 194
    :goto_3
    move/from16 v0, v17

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 198
    .line 199
    .line 200
    move-result v17

    .line 201
    goto :goto_3

    .line 202
    :goto_4
    int-to-float v14, v14

    .line 203
    int-to-float v15, v15

    .line 204
    int-to-float v0, v0

    .line 205
    int-to-float v7, v7

    .line 206
    move/from16 v19, v0

    .line 207
    .line 208
    iget-object v0, v4, Lcom/google/android/material/datepicker/H;->C1:Lׅ/zi;

    .line 209
    .line 210
    iget-object v0, v0, Lׅ/zi;->x:Ljava/lang/Object;

    .line 211
    .line 212
    move-object/from16 v21, v0

    .line 213
    .line 214
    check-cast v21, Landroid/graphics/Paint;

    .line 215
    .line 216
    move-object/from16 v16, p1

    .line 217
    .line 218
    move/from16 v20, v7

    .line 219
    .line 220
    move/from16 v17, v14

    .line 221
    .line 222
    move/from16 v18, v15

    .line 223
    .line 224
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 225
    .line 226
    .line 227
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 228
    .line 229
    move-object/from16 v0, p0

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_5
    move-object/from16 v0, p0

    .line 233
    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_6
    :goto_6
    return-void
.end method
