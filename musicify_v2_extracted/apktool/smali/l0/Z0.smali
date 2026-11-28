.class public final synthetic Ll0/Z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ll0/Z0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Ll0/Z0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Ll0/Z0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Ll0/Z0;->a:I

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    check-cast p2, Ljava/util/List;

    .line 15
    .line 16
    check-cast p3, Landroid/os/Bundle;

    .line 17
    .line 18
    const-string p1, "entities"

    .line 19
    .line 20
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "extras"

    .line 24
    .line 25
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 31
    .line 32
    .line 33
    sget v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 34
    .line 35
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lwa/B0;

    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {v1}, Lwa/B0;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const/4 v1, 0x0

    .line 59
    :goto_0
    const-string v2, "intent_key_tab_id"

    .line 60
    .line 61
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lwa/B0;

    .line 77
    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    const-string v2, "intent_key_selected_year"

    .line 81
    .line 82
    invoke-interface {v1}, Lwa/B0;->getYear()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    instance-of v2, v1, Lwa/m;

    .line 90
    .line 91
    if-eqz v2, :cond_1

    .line 92
    .line 93
    check-cast v1, Lwa/m;

    .line 94
    .line 95
    const-string v2, "intent_key_selected_month"

    .line 96
    .line 97
    iget v1, v1, Lwa/m;->f:I

    .line 98
    .line 99
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 100
    .line 101
    .line 102
    :cond_1
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 103
    .line 104
    .line 105
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    invoke-virtual {v0, p0, p2, p1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 108
    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    check-cast p2, Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    check-cast p3, Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    check-cast v0, Ll0/b1;

    .line 130
    .line 131
    if-eqz p2, :cond_2

    .line 132
    .line 133
    iget-object p3, v0, Ll0/b1;->Q:Ll0/m1;

    .line 134
    .line 135
    iget-object p3, p3, Ll0/m1;->a:Lk0/e;

    .line 136
    .line 137
    invoke-virtual {p3}, Lk0/e;->b()Lk0/b;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    goto :goto_1

    .line 142
    :cond_2
    iget-object p3, v0, Ll0/b1;->Q:Ll0/m1;

    .line 143
    .line 144
    invoke-virtual {p3}, Ll0/m1;->d()Lk0/b;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    :goto_1
    iget-wide v1, p3, Lk0/b;->d:J

    .line 149
    .line 150
    iget-boolean v3, v0, Ll0/b1;->W:Z

    .line 151
    .line 152
    if-eqz v3, :cond_8

    .line 153
    .line 154
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-ltz v3, :cond_8

    .line 159
    .line 160
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    iget-object p3, p3, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 165
    .line 166
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 167
    .line 168
    .line 169
    move-result p3

    .line 170
    if-le v3, p3, :cond_3

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_3
    sget p3, Lz1/W;->c:I

    .line 174
    .line 175
    const/16 p3, 0x20

    .line 176
    .line 177
    shr-long v3, v1, p3

    .line 178
    .line 179
    long-to-int p3, v3

    .line 180
    const/4 v3, 0x1

    .line 181
    if-ne p0, p3, :cond_4

    .line 182
    .line 183
    const-wide v4, 0xffffffffL

    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    and-long/2addr v1, v4

    .line 189
    long-to-int p3, v1

    .line 190
    if-ne p1, p3, :cond_4

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_4
    invoke-static {p0, p1}, LNj/u0;->d(II)J

    .line 194
    .line 195
    .line 196
    move-result-wide v1

    .line 197
    if-nez p2, :cond_6

    .line 198
    .line 199
    if-ne p0, p1, :cond_5

    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_5
    iget-object p0, v0, Ll0/b1;->U:Lm0/q;

    .line 203
    .line 204
    sget-object p1, Lm0/L;->Selection:Lm0/L;

    .line 205
    .line 206
    invoke-virtual {p0, p1}, Lm0/q;->w(Lm0/L;)V

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_6
    :goto_2
    iget-object p0, v0, Ll0/b1;->U:Lm0/q;

    .line 211
    .line 212
    sget-object p1, Lm0/L;->None:Lm0/L;

    .line 213
    .line 214
    invoke-virtual {p0, p1}, Lm0/q;->w(Lm0/L;)V

    .line 215
    .line 216
    .line 217
    :goto_3
    if-eqz p2, :cond_7

    .line 218
    .line 219
    iget-object p0, v0, Ll0/b1;->Q:Ll0/m1;

    .line 220
    .line 221
    invoke-virtual {p0, v1, v2}, Ll0/m1;->k(J)V

    .line 222
    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_7
    iget-object p0, v0, Ll0/b1;->Q:Ll0/m1;

    .line 226
    .line 227
    invoke-virtual {p0, v1, v2}, Ll0/m1;->j(J)V

    .line 228
    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_8
    :goto_4
    const/4 v3, 0x0

    .line 232
    :goto_5
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
