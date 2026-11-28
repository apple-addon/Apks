.class public final synthetic Lcom/apple/android/music/commerce/activities/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

.field public final synthetic b:[Landroid/content/Intent;

.field public final synthetic c:I

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;[Landroid/content/Intent;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/e;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/activities/e;->b:[Landroid/content/Intent;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/commerce/activities/e;->c:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/commerce/activities/e;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/e;->a:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "isConsumptionModeOnly"

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, ", requestCode = "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget v2, p0, Lcom/apple/android/music/commerce/activities/e;->c:I

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, ": "

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v4, "StoreBaseActivity"

    .line 47
    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-static {v4, v1, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_9

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_0
    if-eqz p1, :cond_1

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/e;->b:[Landroid/content/Intent;

    .line 74
    .line 75
    array-length v1, p1

    .line 76
    const/4 v6, 0x1

    .line 77
    if-le v1, v6, :cond_2

    .line 78
    .line 79
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivities([Landroid/content/Intent;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_2
    aget-object v1, p1, v5

    .line 85
    .line 86
    if-eqz v1, :cond_9

    .line 87
    .line 88
    const-string v7, "isExternalUrl"

    .line 89
    .line 90
    invoke-virtual {v1, v7}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    new-instance p0, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v1, "start external url "

    .line 99
    .line 100
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    aget-object v1, p1, v5

    .line 104
    .line 105
    const-string v2, "original_url"

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-static {v4, p0, v5}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 125
    .line 126
    .line 127
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 128
    .line 129
    new-instance p0, LG7/a;

    .line 130
    .line 131
    aget-object p1, p1, v5

    .line 132
    .line 133
    invoke-virtual {p1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-direct {p0, p1, v6}, LG7/a;-><init>(Ljava/lang/String;Z)V

    .line 138
    .line 139
    .line 140
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->b(LG7/a;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_1

    .line 144
    .line 145
    :cond_3
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_9

    .line 154
    .line 155
    aget-object v1, p1, v5

    .line 156
    .line 157
    const-string v3, "is_store_page_intent"

    .line 158
    .line 159
    invoke-virtual {v1, v3, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_7

    .line 164
    .line 165
    aget-object v1, p1, v5

    .line 166
    .line 167
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    const-string v3, "bag_key"

    .line 172
    .line 173
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    if-eqz v3, :cond_4

    .line 182
    .line 183
    new-instance p0, Lcom/apple/android/music/utils/K0;

    .line 184
    .line 185
    invoke-direct {p0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_4
    aget-object v1, p1, v5

    .line 193
    .line 194
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-eqz v1, :cond_5

    .line 199
    .line 200
    aget-object p1, p1, v5

    .line 201
    .line 202
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    goto :goto_0

    .line 207
    :cond_5
    new-instance p1, Landroid/os/Bundle;

    .line 208
    .line 209
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 210
    .line 211
    .line 212
    :goto_0
    if-lez v2, :cond_6

    .line 213
    .line 214
    const-string v1, "fragment_requestcode"

    .line 215
    .line 216
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 217
    .line 218
    .line 219
    :cond_6
    const-string v1, "fragment_cancelable"

    .line 220
    .line 221
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/activities/e;->d:Z

    .line 222
    .line 223
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 224
    .line 225
    .line 226
    const p0, 0x7f0a0a5b

    .line 227
    .line 228
    .line 229
    invoke-static {v0, p0, p1}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_7
    if-lez v2, :cond_8

    .line 234
    .line 235
    aget-object p0, p1, v5

    .line 236
    .line 237
    invoke-virtual {p0}, Landroid/content/Intent;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    aget-object p0, p1, v5

    .line 241
    .line 242
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_8
    aget-object p0, p1, v5

    .line 247
    .line 248
    invoke-virtual {p0}, Landroid/content/Intent;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    aget-object p0, p1, v5

    .line 252
    .line 253
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 254
    .line 255
    .line 256
    :cond_9
    :goto_1
    const/4 p0, 0x0

    .line 257
    return-object p0
.end method
