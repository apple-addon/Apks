.class public final synthetic LU5/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LU5/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/H;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x6

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LU5/H;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LU5/H;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/io/File;

    .line 12
    .line 13
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 14
    .line 15
    const-string p0, "assetFile"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v3, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 21
    .line 22
    invoke-virtual {v3}, LYb/f;->dismissAlertDialog()V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance v0, LO/X0;

    .line 32
    .line 33
    invoke-direct {v0, v3, v1, p1}, LO/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/replayinapp/q;->a(Landroid/content/Context;Ljava/io/File;Loi/l;)Lcom/apple/android/music/ui/modal/d1;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v3, p0}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 47
    .line 48
    sget p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->U0:I

    .line 49
    .line 50
    check-cast v3, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 51
    .line 52
    const/4 p0, -0x1

    .line 53
    if-nez p1, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3, p0}, Landroid/app/Activity;->setResult(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_7

    .line 66
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    const/16 v5, 0x6e

    .line 74
    .line 75
    if-ne v4, v5, :cond_3

    .line 76
    .line 77
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, p0}, Landroid/app/Activity;->setResult(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_7

    .line 84
    :cond_3
    :goto_1
    if-nez p1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eq p0, v0, :cond_b

    .line 92
    .line 93
    :goto_2
    if-nez p1, :cond_5

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    const/16 v0, 0x72

    .line 101
    .line 102
    if-eq p0, v0, :cond_b

    .line 103
    .line 104
    :goto_3
    if-nez p1, :cond_6

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    const/16 v0, 0x6f

    .line 112
    .line 113
    if-ne p0, v0, :cond_7

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_7
    :goto_4
    if-nez p1, :cond_8

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    if-eq p0, v1, :cond_a

    .line 124
    .line 125
    :goto_5
    if-nez p1, :cond_9

    .line 126
    .line 127
    goto :goto_7

    .line 128
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    const/16 p1, 0x70

    .line 133
    .line 134
    if-ne p0, p1, :cond_c

    .line 135
    .line 136
    :cond_a
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 137
    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_b
    :goto_6
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v2}, Landroid/app/Activity;->setResult(I)V

    .line 144
    .line 145
    .line 146
    :cond_c
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_1
    check-cast p1, Lm1/y0$a;

    .line 150
    .line 151
    check-cast v3, Lm1/y0;

    .line 152
    .line 153
    invoke-static {p1, v3, v2, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 154
    .line 155
    .line 156
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0

    .line 159
    :pswitch_2
    check-cast p1, LV0/M;

    .line 160
    .line 161
    const-string p0, "$this$graphicsLayer"

    .line 162
    .line 163
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const/high16 p0, 0x3fa00000    # 1.25f

    .line 167
    .line 168
    invoke-interface {p1, p0}, LV0/M;->r0(F)V

    .line 169
    .line 170
    .line 171
    invoke-interface {p1, p0}, LV0/M;->f1(F)V

    .line 172
    .line 173
    .line 174
    check-cast v3, LV0/b0;

    .line 175
    .line 176
    invoke-interface {p1, v3}, LV0/M;->L(LV0/b0;)V

    .line 177
    .line 178
    .line 179
    invoke-interface {p1, v2}, LV0/M;->v0(Z)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_3
    check-cast v3, Ljava/lang/String;

    .line 186
    .line 187
    check-cast p1, Lo5/a;

    .line 188
    .line 189
    const-string p0, "_connection"

    .line 190
    .line 191
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    const-string p0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 195
    .line 196
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    :try_start_0
    invoke-interface {p0, v0, v3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    new-instance p1, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 206
    .line 207
    .line 208
    :goto_8
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_d

    .line 213
    .line 214
    invoke-interface {p0, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    .line 220
    .line 221
    goto :goto_8

    .line 222
    :catchall_0
    move-exception p1

    .line 223
    goto :goto_9

    .line 224
    :cond_d
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 225
    .line 226
    .line 227
    return-object p1

    .line 228
    :goto_9
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 229
    .line 230
    .line 231
    throw p1

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
