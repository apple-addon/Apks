.class public final synthetic Lׅ/tv;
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
    iput p5, p0, Lׅ/tv;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/tv;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/tv;->X:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/tv;->x:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lׅ/tv;->y:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget v0, p0, Lׅ/tv;->B:I

    .line 2
    .line 3
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/tv;->y:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/tv;->x:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/tv;->X:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/tv;->A:Ljava/lang/Object;

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast v5, Lׅ/x10;

    .line 17
    .line 18
    check-cast v3, Lׅ/zp1;

    .line 19
    .line 20
    check-cast v2, Landroid/preference/Preference;

    .line 21
    .line 22
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 23
    .line 24
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v4

    .line 28
    check-cast v0, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v5, v5, Lׅ/x10;->r:Lׅ/ci0;

    .line 35
    .line 36
    invoke-virtual {v5, v0}, Lׅ/zf0;->у(I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, v3, Lׅ/zp1;->Y:Lׅ/jp1;

    .line 40
    .line 41
    invoke-virtual {v0, v2, v4}, Lׅ/jp1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    return-object v1

    .line 45
    :pswitch_0
    check-cast v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 46
    .line 47
    check-cast v4, Lׅ/wv;

    .line 48
    .line 49
    check-cast v3, Lׅ/kk;

    .line 50
    .line 51
    check-cast v2, Lcom/maxmpz/widget/player/DraggableSourceBehavior;

    .line 52
    .line 53
    iget-object v0, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 54
    .line 55
    const/high16 v5, 0x3f800000    # 1.0f

    .line 56
    .line 57
    const/4 v6, 0x0

    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    new-instance v0, Lׅ/g4;

    .line 61
    .line 62
    iget-object v4, v4, Lׅ/wv;->А:Lׅ/vv;

    .line 63
    .line 64
    invoke-direct {v0, v4, v6, v3}, Lׅ/g4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 65
    .line 66
    .line 67
    const-wide/16 v3, 0x64

    .line 68
    .line 69
    invoke-virtual {v0, v3, v4}, Lׅ/e5;->X(J)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    check-cast v0, Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {v0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 76
    .line 77
    .line 78
    iget-object v0, v4, Lׅ/wv;->А:Lׅ/vv;

    .line 79
    .line 80
    invoke-virtual {v0, v6}, Landroid/view/View;->setAlpha(F)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Lׅ/kk;->invoke()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :goto_0
    iget-object v0, v2, Lcom/maxmpz/widget/player/DraggableSourceBehavior;->y:Lׅ/xv;

    .line 87
    .line 88
    const/4 v3, 0x0

    .line 89
    if-eqz v0, :cond_1

    .line 90
    .line 91
    check-cast v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->x1()Ljava/util/ArrayList;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move-object v0, v3

    .line 99
    :goto_1
    if-eqz v0, :cond_8

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_2

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_2
    iget-object v2, v2, Lcom/maxmpz/widget/player/DraggableSourceBehavior;->о:Lׅ/xf0;

    .line 109
    .line 110
    invoke-virtual {v2}, Lׅ/xf0;->х()Lׅ/wf0;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :cond_3
    :goto_2
    invoke-virtual {v2}, Lׅ/wf0;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_8

    .line 119
    .line 120
    invoke-virtual {v2}, Lׅ/wf0;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Lׅ/tx;

    .line 125
    .line 126
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-eqz v6, :cond_4

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    const/4 v7, 0x0

    .line 138
    :cond_5
    if-ge v7, v6, :cond_6

    .line 139
    .line 140
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    add-int/lit8 v7, v7, 0x1

    .line 145
    .line 146
    check-cast v8, Lׅ/tx;

    .line 147
    .line 148
    invoke-interface {v8}, Lׅ/tx;->K()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    invoke-interface {v4}, Lׅ/tx;->K()I

    .line 153
    .line 154
    .line 155
    move-result v9

    .line 156
    if-ne v8, v9, :cond_5

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    :goto_3
    const-string v6, "null cannot be cast to non-null type android.view.View"

    .line 160
    .line 161
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    check-cast v4, Landroid/view/View;

    .line 165
    .line 166
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    const-string v6, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 171
    .line 172
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    check-cast v4, Landroid/view/ViewGroup;

    .line 176
    .line 177
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    const v7, 0x7f0d01d7

    .line 182
    .line 183
    .line 184
    if-ne v6, v7, :cond_3

    .line 185
    .line 186
    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    cmpg-float v6, v6, v5

    .line 191
    .line 192
    if-nez v6, :cond_7

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_7
    new-instance v6, Lׅ/g4;

    .line 196
    .line 197
    invoke-direct {v6, v4, v5, v3}, Lׅ/g4;-><init>(Landroid/view/View;FLkotlin/jvm/functions/Function0;)V

    .line 198
    .line 199
    .line 200
    const-wide/16 v7, 0x96

    .line 201
    .line 202
    invoke-virtual {v6, v7, v8}, Lׅ/e5;->X(J)V

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_8
    :goto_4
    return-object v1

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
