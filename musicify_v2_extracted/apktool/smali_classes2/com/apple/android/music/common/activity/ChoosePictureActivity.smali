.class public Lcom/apple/android/music/common/activity/ChoosePictureActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;
    }
.end annotation


# static fields
.field public static final synthetic d1:I


# instance fields
.field public S0:Landroid/net/Uri;

.field public T0:Lcom/apple/android/music/common/views/PanningZoomView;

.field public U0:Landroid/graphics/Bitmap;

.field public V0:Landroid/view/View;

.field public W0:I

.field public X0:Lcom/apple/android/music/common/views/Loader;

.field public Y0:Z

.field public Z0:Landroid/net/Uri;

.field public a1:Z

.field public b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

.field public final c1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;-><init>(Lcom/apple/android/music/common/activity/ChoosePictureActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->c1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;

    .line 10
    .line 11
    return-void
.end method

.method public static Y0(Landroid/graphics/BitmapFactory$Options;II)I
    .locals 3

    .line 1
    iget v0, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 2
    .line 3
    iget p0, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-gt v0, p2, :cond_1

    .line 7
    .line 8
    if-le p0, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    return v1

    .line 12
    :cond_1
    :goto_0
    div-int/lit8 v0, v0, 0x2

    .line 13
    .line 14
    div-int/lit8 p0, p0, 0x2

    .line 15
    .line 16
    :goto_1
    div-int v2, v0, v1

    .line 17
    .line 18
    if-le v2, p2, :cond_2

    .line 19
    .line 20
    div-int v2, p0, v1

    .line 21
    .line 22
    if-le v2, p1, :cond_2

    .line 23
    .line 24
    mul-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    return v1
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d023b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lk/d;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const-string v0, "Image"

    .line 11
    .line 12
    const-string v1, "save"

    .line 13
    .line 14
    const-string v2, "Mode"

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iput v2, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 34
    .line 35
    invoke-virtual {p1, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->Y0:Z

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->S0:Landroid/net/Uri;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iput v2, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 61
    .line 62
    invoke-virtual {p1, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->Y0:Z

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->S0:Landroid/net/Uri;

    .line 77
    .line 78
    :goto_0
    const p1, 0x7f0a040b

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lcom/apple/android/music/common/views/Loader;

    .line 86
    .line 87
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->X0:Lcom/apple/android/music/common/views/Loader;

    .line 88
    .line 89
    const p1, 0x7f0a025c

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Lcom/apple/android/music/common/views/PanningZoomView;

    .line 97
    .line 98
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 99
    .line 100
    const p1, 0x7f0a0af3

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    .line 108
    .line 109
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lk/h;

    .line 114
    .line 115
    iget-object v1, v0, Lk/h;->k:Ljava/lang/Object;

    .line 116
    .line 117
    instance-of v2, v1, Landroid/app/Activity;

    .line 118
    .line 119
    if-nez v2, :cond_2

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_2
    invoke-virtual {v0}, Lk/h;->G()V

    .line 123
    .line 124
    .line 125
    iget-object v2, v0, Lk/h;->L:Lk/a;

    .line 126
    .line 127
    instance-of v4, v2, Lk/y;

    .line 128
    .line 129
    if-nez v4, :cond_9

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    iput-object v4, v0, Lk/h;->M:Lo/g;

    .line 133
    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    invoke-virtual {v2}, Lk/a;->h()V

    .line 137
    .line 138
    .line 139
    :cond_3
    iput-object v4, v0, Lk/h;->L:Lk/a;

    .line 140
    .line 141
    if-eqz p1, :cond_5

    .line 142
    .line 143
    new-instance v2, Lk/v;

    .line 144
    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    check-cast v1, Landroid/app/Activity;

    .line 148
    .line 149
    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    goto :goto_1

    .line 154
    :cond_4
    iget-object v1, v0, Lk/h;->Q:Ljava/lang/CharSequence;

    .line 155
    .line 156
    :goto_1
    iget-object v4, v0, Lk/h;->y:Lk/h$h;

    .line 157
    .line 158
    invoke-direct {v2, p1, v1, v4}, Lk/v;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V

    .line 159
    .line 160
    .line 161
    iput-object v2, v0, Lk/h;->L:Lk/a;

    .line 162
    .line 163
    iget-object v1, v0, Lk/h;->y:Lk/h$h;

    .line 164
    .line 165
    iget-object v2, v2, Lk/v;->c:Lk/v$e;

    .line 166
    .line 167
    iput-object v2, v1, Lk/h$h;->b:Lk/v$e;

    .line 168
    .line 169
    invoke-virtual {p1, v3}, Landroidx/appcompat/widget/Toolbar;->setBackInvokedCallbackEnabled(Z)V

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_5
    iget-object p1, v0, Lk/h;->y:Lk/h$h;

    .line 174
    .line 175
    iput-object v4, p1, Lk/h$h;->b:Lk/v$e;

    .line 176
    .line 177
    :goto_2
    invoke-virtual {v0}, Lk/h;->h()V

    .line 178
    .line 179
    .line 180
    :goto_3
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p1, v3}, Lk/a;->m(Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-eqz p1, :cond_6

    .line 192
    .line 193
    const-string v0, "titleOfPage"

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_6

    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_6
    const p1, 0x7f140491

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    :goto_4
    iget p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 212
    .line 213
    const/4 v0, 0x0

    .line 214
    if-eqz p1, :cond_8

    .line 215
    .line 216
    const/4 v1, 0x2

    .line 217
    if-eq p1, v1, :cond_7

    .line 218
    .line 219
    const p1, 0x7f0a025a

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 227
    .line 228
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_7
    const p1, 0x7f0a0259

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 240
    .line 241
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_8
    const p1, 0x7f0a025b

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    iput-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 253
    .line 254
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 259
    .line 260
    const-string p1, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    .line 261
    .line 262
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw p0
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->c1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$a;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-object v1, v0, Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 3

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0775

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->a1:Z

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/PanningZoomView;->a(Z)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->X0:Lcom/apple/android/music/common/views/Loader;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Landroid/graphics/Rect;

    .line 31
    .line 32
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lcom/apple/android/music/common/views/PanningZoomView;->b(Landroid/graphics/Rect;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->T0:Lcom/apple/android/music/common/views/PanningZoomView;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 47
    .line 48
    invoke-direct {v1}, Landroid/os/AsyncTask;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p0, v1, Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;->a:Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 52
    .line 53
    iput-object p1, v1, Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;->b:Landroid/graphics/Rect;

    .line 54
    .line 55
    iput-object v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->b1:Lcom/apple/android/music/common/activity/ChoosePictureActivity$b;

    .line 56
    .line 57
    new-array p0, v2, [Ljava/lang/Void;

    .line 58
    .line 59
    invoke-virtual {v1, p0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    return v0

    .line 63
    :cond_2
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->V0:Landroid/view/View;

    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/common/activity/A;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/activity/A;-><init>(Lcom/apple/android/music/common/activity/ChoosePictureActivity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Le/i;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "Mode"

    .line 5
    .line 6
    iget v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->W0:I

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    const-string v0, "save"

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->Y0:Z

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/activity/ChoosePictureActivity;->S0:Landroid/net/Uri;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v0, "Image"

    .line 25
    .line 26
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final w0()I
    .locals 0

    .line 1
    const p0, 0x7f0f0009

    .line 2
    .line 3
    .line 4
    return p0
.end method
