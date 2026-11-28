.class public final synthetic Lׅ/fx;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/fx;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/fx;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/fx;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/fx;->x:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lׅ/fx;->y:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lׅ/fx;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/fx;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/j30;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/fx;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/nr1;

    .line 13
    .line 14
    iget-object v2, p0, Lׅ/fx;->y:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroid/preference/Preference;

    .line 17
    .line 18
    const-string v3, "null cannot be cast to non-null type kotlin.Int"

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/fx;->X:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    move-object v3, v4

    .line 26
    check-cast v3, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    iget-object v0, v0, Lׅ/j30;->q:Lׅ/ti0;

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Lׅ/qg0;->у(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, v1, Lׅ/nr1;->V:Lׅ/yq1;

    .line 38
    .line 39
    invoke-virtual {v0, v2, v4}, Lׅ/yq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 43
    .line 44
    return-object v0

    .line 45
    :pswitch_0
    iget-object v0, p0, Lׅ/fx;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 48
    .line 49
    iget-object v1, p0, Lׅ/fx;->X:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lׅ/ix;

    .line 52
    .line 53
    iget-object v2, p0, Lׅ/fx;->x:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Lׅ/pk;

    .line 56
    .line 57
    iget-object v3, p0, Lׅ/fx;->y:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, Lcom/auris/widget/player/DraggableSourceBehavior;

    .line 60
    .line 61
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 62
    .line 63
    const/high16 v4, 0x3f800000    # 1.0f

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    if-nez v0, :cond_0

    .line 67
    .line 68
    new-instance v0, Lׅ/i4;

    .line 69
    .line 70
    iget-object v1, v1, Lׅ/ix;->А:Lׅ/hx;

    .line 71
    .line 72
    invoke-direct {v0, v1, v5, v2}, Lׅ/i4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 73
    .line 74
    .line 75
    const-wide/16 v1, 0x64

    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, Lׅ/h5;->X(J)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    check-cast v0, Landroid/view/View;

    .line 82
    .line 83
    invoke-virtual {v0, v4}, Landroid/view/View;->setAlpha(F)V

    .line 84
    .line 85
    .line 86
    iget-object v0, v1, Lׅ/ix;->А:Lׅ/hx;

    .line 87
    .line 88
    invoke-virtual {v0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lׅ/pk;->invoke()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :goto_0
    iget-object v0, v3, Lcom/auris/widget/player/DraggableSourceBehavior;->y:Lׅ/jx;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    if-eqz v0, :cond_1

    .line 98
    .line 99
    check-cast v0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/auris/widget/player/SubAAButtonsLayout;->w1()Ljava/util/ArrayList;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    move-object v0, v1

    .line 107
    :goto_1
    if-eqz v0, :cond_8

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_2

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_2
    iget-object v2, v3, Lcom/auris/widget/player/DraggableSourceBehavior;->о:Lׅ/og0;

    .line 117
    .line 118
    invoke-virtual {v2}, Lׅ/og0;->х()Lׅ/ng0;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    :cond_3
    :goto_2
    invoke-virtual {v2}, Lׅ/ng0;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_8

    .line 127
    .line 128
    invoke-virtual {v2}, Lׅ/ng0;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    check-cast v3, Lׅ/gz;

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_4

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    const/4 v6, 0x0

    .line 146
    :cond_5
    if-ge v6, v5, :cond_6

    .line 147
    .line 148
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    add-int/lit8 v6, v6, 0x1

    .line 153
    .line 154
    check-cast v7, Lׅ/gz;

    .line 155
    .line 156
    invoke-interface {v7}, Lׅ/gz;->K()I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    invoke-interface {v3}, Lׅ/gz;->K()I

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-ne v7, v8, :cond_5

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_6
    :goto_3
    const-string v5, "null cannot be cast to non-null type android.view.View"

    .line 168
    .line 169
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    check-cast v3, Landroid/view/View;

    .line 173
    .line 174
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    const-string v5, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 179
    .line 180
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    check-cast v3, Landroid/view/ViewGroup;

    .line 184
    .line 185
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    const v6, 0x7f0d01d7

    .line 190
    .line 191
    .line 192
    if-ne v5, v6, :cond_3

    .line 193
    .line 194
    invoke-virtual {v3}, Landroid/view/View;->getAlpha()F

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    cmpg-float v5, v5, v4

    .line 199
    .line 200
    if-nez v5, :cond_7

    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_7
    new-instance v5, Lׅ/i4;

    .line 204
    .line 205
    invoke-direct {v5, v3, v4, v1}, Lׅ/i4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 206
    .line 207
    .line 208
    const-wide/16 v6, 0x96

    .line 209
    .line 210
    invoke-virtual {v5, v6, v7}, Lׅ/h5;->X(J)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_8
    :goto_4
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 215
    .line 216
    return-object v0

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
