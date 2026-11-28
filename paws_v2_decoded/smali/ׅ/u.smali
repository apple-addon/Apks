.class public final synthetic Lׅ/u;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/w;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/w;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/u;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/u;->A:Lׅ/w;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/u;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/u;->A:Lׅ/w;

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/w;->O:Lׅ/og0;

    .line 11
    .line 12
    iget v3, v0, Lׅ/w;->K:I

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    if-ne v3, v4, :cond_3

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2}, Lׅ/og0;->В()Landroid/graphics/PointF;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-boolean v2, v2, Lׅ/og0;->y:Z

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/w;->A:Lׅ/v;

    .line 30
    .line 31
    instance-of v2, v0, Lׅ/aj0;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    check-cast v0, Lׅ/aj0;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/aj0;->y:Lׅ/f51;

    .line 38
    .line 39
    iget-wide v2, v0, Lׅ/f51;->В:D

    .line 40
    .line 41
    double-to-float v2, v2

    .line 42
    neg-float v2, v2

    .line 43
    iget-wide v5, v0, Lׅ/f51;->B:D

    .line 44
    .line 45
    double-to-float v0, v5

    .line 46
    neg-float v0, v0

    .line 47
    invoke-interface {v1, v2, v0, v4}, Lׅ/en1;->В(FFZ)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget v0, v3, Landroid/graphics/PointF;->x:F

    .line 52
    .line 53
    iget v2, v3, Landroid/graphics/PointF;->y:F

    .line 54
    .line 55
    invoke-interface {v1, v0, v2, v4}, Lׅ/en1;->В(FFZ)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget v2, v3, Landroid/graphics/PointF;->x:F

    .line 60
    .line 61
    iget v3, v3, Landroid/graphics/PointF;->y:F

    .line 62
    .line 63
    invoke-interface {v1, v2, v3, v4}, Lׅ/en1;->В(FFZ)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lׅ/w;->e:Lׅ/u;

    .line 67
    .line 68
    iget-object v0, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-interface {v0, v1}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    return-void

    .line 76
    :pswitch_0
    iget-object v0, p0, Lׅ/u;->A:Lׅ/w;

    .line 77
    .line 78
    iget-object v1, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 79
    .line 80
    iget v2, v0, Lׅ/w;->K:I

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    if-eq v2, v3, :cond_4

    .line 84
    .line 85
    const/4 v4, 0x4

    .line 86
    if-ne v2, v4, :cond_b

    .line 87
    .line 88
    :cond_4
    if-nez v1, :cond_5

    .line 89
    .line 90
    goto/16 :goto_3

    .line 91
    .line 92
    :cond_5
    iget-object v2, v0, Lׅ/w;->о:Lׅ/kg0;

    .line 93
    .line 94
    invoke-interface {v2}, Lׅ/kg0;->В()Landroid/graphics/PointF;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget v2, v2, Landroid/graphics/PointF;->x:F

    .line 99
    .line 100
    const/4 v4, 0x0

    .line 101
    const/4 v5, 0x0

    .line 102
    invoke-interface {v1, v2, v4, v5}, Lׅ/en1;->у(FFI)V

    .line 103
    .line 104
    .line 105
    iget-object v2, v0, Lׅ/w;->о:Lׅ/kg0;

    .line 106
    .line 107
    invoke-interface {v2}, Lׅ/kg0;->isDone()Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_a

    .line 112
    .line 113
    invoke-virtual {v0}, Lׅ/w;->x()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Lׅ/w;->X()V

    .line 117
    .line 118
    .line 119
    iget-object v2, v0, Lׅ/w;->A:Lׅ/v;

    .line 120
    .line 121
    if-eqz v2, :cond_8

    .line 122
    .line 123
    invoke-interface {v2}, Lׅ/ys1;->p()F

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    cmpg-float v7, v6, v4

    .line 128
    .line 129
    if-nez v7, :cond_6

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_6
    invoke-interface {v2}, Lׅ/ys1;->К()F

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    neg-float v7, v6

    .line 137
    mul-float v7, v7, v2

    .line 138
    .line 139
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    const/high16 v7, 0x3e800000    # 0.25f

    .line 144
    .line 145
    div-float v7, v2, v7

    .line 146
    .line 147
    cmpl-float v6, v6, v4

    .line 148
    .line 149
    if-lez v6, :cond_7

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_7
    const/4 v3, 0x0

    .line 153
    :goto_1
    iget-object v6, v0, Lׅ/w;->O:Lׅ/og0;

    .line 154
    .line 155
    invoke-virtual {v6, v2, v4, v7, v3}, Lׅ/og0;->B(FFFZ)V

    .line 156
    .line 157
    .line 158
    const/4 v2, 0x2

    .line 159
    iput v2, v0, Lׅ/w;->K:I

    .line 160
    .line 161
    iget-object v2, v0, Lׅ/w;->e:Lׅ/u;

    .line 162
    .line 163
    iget-object v3, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 164
    .line 165
    if-eqz v3, :cond_8

    .line 166
    .line 167
    invoke-interface {v3, v2}, Lׅ/b22;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 168
    .line 169
    .line 170
    invoke-interface {v3, v2}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 171
    .line 172
    .line 173
    :cond_8
    :goto_2
    iget-boolean v2, v0, Lׅ/w;->H:Z

    .line 174
    .line 175
    if-eqz v2, :cond_b

    .line 176
    .line 177
    instance-of v2, v1, Lׅ/m61;

    .line 178
    .line 179
    if-eqz v2, :cond_9

    .line 180
    .line 181
    check-cast v1, Lׅ/m61;

    .line 182
    .line 183
    check-cast v1, Lcom/maxmpz/widget/list/PowerList;

    .line 184
    .line 185
    iget-object v2, v1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 186
    .line 187
    invoke-virtual {v2}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-virtual {v1}, Lcom/maxmpz/widget/list/PowerList;->X()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-virtual {v2, v3, v1}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    if-eqz v1, :cond_9

    .line 200
    .line 201
    iget-object v1, v1, Lׅ/s51;->A:Landroid/view/View;

    .line 202
    .line 203
    if-eqz v1, :cond_9

    .line 204
    .line 205
    invoke-virtual {v1}, Landroid/view/View;->requestFocus()Z

    .line 206
    .line 207
    .line 208
    :cond_9
    iput-boolean v5, v0, Lׅ/w;->H:Z

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_a
    iget-object v1, v0, Lׅ/w;->d:Lׅ/u;

    .line 212
    .line 213
    iget-object v0, v0, Lׅ/w;->Р:Lׅ/p51;

    .line 214
    .line 215
    if-eqz v0, :cond_b

    .line 216
    .line 217
    invoke-interface {v0, v1}, Lׅ/b22;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 218
    .line 219
    .line 220
    :cond_b
    :goto_3
    return-void

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
