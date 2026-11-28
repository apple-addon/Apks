.class public final Lcom/apple/android/music/commerce/activities/SonosAppleFragment;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/activities/SonosAppleFragment;",
        "Landroidx/fragment/app/DialogFragment;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:Lq8/l0;

.field public b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroidx/lifecycle/d0;

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$b;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$b;-><init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$c;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$c;-><init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment$b;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v2, Lcom/apple/android/music/commerce/SonosViewModel;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$d;

    .line 36
    .line 37
    invoke-direct {v2, v0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$d;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$e;

    .line 41
    .line 42
    invoke-direct {v3, v0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$e;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$f;

    .line 46
    .line 47
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$f;-><init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment;Lai/k;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->c:Landroidx/lifecycle/d0;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final d1(ILandroid/content/Intent;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d:Z

    .line 8
    .line 9
    new-instance v0, LP9/a;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/music/viewmodel/e;->SONOS_AUTH_RESULT:Lcom/apple/android/music/viewmodel/e;

    .line 12
    .line 13
    new-instance v2, Lcom/apple/android/music/commerce/activities/d;

    .line 14
    .line 15
    invoke-direct {v2, p1, p2}, Lcom/apple/android/music/commerce/activities/d;-><init>(ILandroid/content/Intent;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LO4/w;->f()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-nez p1, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 50
    .line 51
    .line 52
    :goto_1
    return-void
.end method

.method public final e1()Lcom/apple/android/music/commerce/SonosViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->c:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/SonosViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final f1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const-string v1, "url"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v3, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    check-cast v1, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    invoke-virtual {v3, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const-string v0, "request_params"

    .line 65
    .line 66
    invoke-virtual {v2, v0, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->e1()Lcom/apple/android/music/commerce/SonosViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0, v2}, Lcom/apple/android/music/commerce/SonosViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 97
    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 101
    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const v2, 0x7f0807f1

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 119
    .line 120
    const/16 v1, 0x8

    .line 121
    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 125
    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    iget-object v0, v0, Lq8/jg;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 129
    .line 130
    if-eqz v0, :cond_5

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 136
    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 140
    .line 141
    if-eqz v0, :cond_6

    .line 142
    .line 143
    iget-object v0, v0, Lq8/jg;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 144
    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 151
    .line 152
    if-eqz v0, :cond_7

    .line 153
    .line 154
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 155
    .line 156
    if-eqz v0, :cond_7

    .line 157
    .line 158
    iget-object v0, v0, Lq8/jg;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 159
    .line 160
    if-eqz v0, :cond_7

    .line 161
    .line 162
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 166
    .line 167
    if-eqz v0, :cond_8

    .line 168
    .line 169
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 170
    .line 171
    if-eqz v0, :cond_8

    .line 172
    .line 173
    iget-object v0, v0, Lq8/jg;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 174
    .line 175
    if-eqz v0, :cond_8

    .line 176
    .line 177
    const v1, 0x7f140ab7

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 188
    .line 189
    if-eqz v0, :cond_9

    .line 190
    .line 191
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 192
    .line 193
    if-eqz v0, :cond_9

    .line 194
    .line 195
    iget-object v0, v0, Lq8/jg;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    if-eqz v0, :cond_9

    .line 198
    .line 199
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userEmail()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    const v2, 0x7f140ab6

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, v2, v1}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 226
    .line 227
    const/4 v1, 0x0

    .line 228
    if-eqz v0, :cond_a

    .line 229
    .line 230
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 231
    .line 232
    if-eqz v0, :cond_a

    .line 233
    .line 234
    iget-object v0, v0, Lq8/jg;->b0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_a
    move-object v0, v1

    .line 238
    :goto_1
    if-eqz v0, :cond_b

    .line 239
    .line 240
    const v2, 0x7f140399

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    :cond_b
    if-eqz v0, :cond_c

    .line 251
    .line 252
    new-instance v2, La7/f;

    .line 253
    .line 254
    const/4 v3, 0x1

    .line 255
    invoke-direct {v2, p0, v3}, La7/f;-><init>(Landroidx/fragment/app/o;I)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 259
    .line 260
    .line 261
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 262
    .line 263
    if-eqz v0, :cond_d

    .line 264
    .line 265
    iget-object v0, v0, Lq8/l0;->Z:Lq8/jg;

    .line 266
    .line 267
    if-eqz v0, :cond_d

    .line 268
    .line 269
    iget-object v1, v0, Lq8/jg;->Y:Landroid/widget/ImageView;

    .line 270
    .line 271
    :cond_d
    if-eqz v1, :cond_e

    .line 272
    .line 273
    new-instance v0, La7/g;

    .line 274
    .line 275
    const/4 v2, 0x1

    .line 276
    invoke-direct {v0, p0, v2}, La7/g;-><init>(Landroidx/fragment/app/o;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const/16 v0, 0x3ef

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->f1()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/16 v0, 0x3f1

    .line 16
    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d1(ILandroid/content/Intent;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->d1(ILandroid/content/Intent;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment$a;-><init>(Lcom/apple/android/music/commerce/activities/SonosAppleFragment;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d004e

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/l0;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onResume()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_7

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_d

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v3, Landroid/util/DisplayMetrics;

    .line 31
    .line 32
    invoke-direct {v3}, Landroid/util/DisplayMetrics;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    const-string v5, "window"

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v4, v2

    .line 49
    :goto_0
    const-string v5, "null cannot be cast to non-null type android.view.WindowManager"

    .line 50
    .line 51
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v4, Landroid/view/WindowManager;

    .line 55
    .line 56
    invoke-interface {v4}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v4, v3}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const-string v5, "getResources(...)"

    .line 68
    .line 69
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const v5, 0x7f07011e

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    float-to-int v5, v5

    .line 80
    const v6, 0x7f07011b

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    float-to-int v4, v4

    .line 88
    iget v6, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v7}, Lcom/apple/android/music/utils/f1;->i(Landroid/content/Context;)I

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-nez v7, :cond_1

    .line 99
    .line 100
    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    .line 101
    .line 102
    float-to-int v3, v3

    .line 103
    mul-int/lit8 v7, v3, 0x15

    .line 104
    .line 105
    :cond_1
    mul-int/lit8 v7, v7, 0x2

    .line 106
    .line 107
    sub-int/2addr v6, v7

    .line 108
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v0, :cond_2

    .line 113
    .line 114
    invoke-virtual {v0, v5, v3}, Landroid/view/Window;->setLayout(II)V

    .line 115
    .line 116
    .line 117
    :cond_2
    if-eqz v0, :cond_3

    .line 118
    .line 119
    const/16 v3, 0x11

    .line 120
    .line 121
    invoke-virtual {v0, v3}, Landroid/view/Window;->setGravity(I)V

    .line 122
    .line 123
    .line 124
    :cond_3
    if-eqz v0, :cond_4

    .line 125
    .line 126
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    :cond_4
    if-eqz v2, :cond_5

    .line 131
    .line 132
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 133
    .line 134
    :cond_5
    if-eqz v2, :cond_6

    .line 135
    .line 136
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 137
    .line 138
    :cond_6
    if-eqz v0, :cond_d

    .line 139
    .line 140
    invoke-virtual {v0, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_d

    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    if-eqz v0, :cond_8

    .line 162
    .line 163
    const/4 v3, -0x1

    .line 164
    invoke-virtual {v0, v3, v3}, Landroid/view/Window;->setLayout(II)V

    .line 165
    .line 166
    .line 167
    :cond_8
    if-eqz v0, :cond_9

    .line 168
    .line 169
    const/16 v3, 0x50

    .line 170
    .line 171
    invoke-virtual {v0, v3}, Landroid/view/Window;->setGravity(I)V

    .line 172
    .line 173
    .line 174
    :cond_9
    if-eqz v0, :cond_a

    .line 175
    .line 176
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    :cond_a
    if-eqz v2, :cond_b

    .line 181
    .line 182
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 183
    .line 184
    :cond_b
    if-eqz v2, :cond_c

    .line 185
    .line 186
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 187
    .line 188
    :cond_c
    if-eqz v0, :cond_d

    .line 189
    .line 190
    invoke-virtual {v0, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 191
    .line 192
    .line 193
    :cond_d
    :goto_1
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 194
    .line 195
    .line 196
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "sonosauth"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v0, 0x0

    .line 20
    if-eqz p1, :cond_3

    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->a:Lq8/l0;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p1, Lq8/l0;->Y:Lq8/Vf;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p1, Lq8/Vf;->X:Lcom/apple/android/music/common/views/Loader;

    .line 31
    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, LQb/a;->j()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    instance-of p1, p0, Lcom/apple/android/music/commerce/activities/p;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    move-object v0, p0

    .line 58
    check-cast v0, Lcom/apple/android/music/commerce/activities/p;

    .line 59
    .line 60
    :cond_1
    if-eqz v0, :cond_6

    .line 61
    .line 62
    new-instance p0, Lcom/apple/android/music/utils/K0;

    .line 63
    .line 64
    invoke-direct {p0, p2}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    invoke-static {}, LQb/a;->j()Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->f1()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    const-string v1, "content_uri"

    .line 88
    .line 89
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :cond_4
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    if-eqz v0, :cond_6

    .line 103
    .line 104
    new-instance p1, Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->b:Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-virtual {v0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_5

    .line 124
    .line 125
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Ljava/lang/String;

    .line 130
    .line 131
    iget-object v2, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->b:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    new-instance v6, Landroid/os/Bundle;

    .line 142
    .line 143
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->b:Ljava/util/HashMap;

    .line 147
    .line 148
    const-string v1, "deepLink"

    .line 149
    .line 150
    const-string v2, "true"

    .line 151
    .line 152
    invoke-virtual {p1, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    const-string p1, "url"

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v6, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    const-string p1, "bag_key"

    .line 165
    .line 166
    invoke-virtual {v6, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/SonosAppleFragment;->b:Ljava/util/HashMap;

    .line 170
    .line 171
    const-string p2, "request_params"

    .line 172
    .line 173
    invoke-virtual {v6, p2, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 174
    .line 175
    .line 176
    const-string p1, "intentFlag"

    .line 177
    .line 178
    const/high16 p2, 0x2000000

    .line 179
    .line 180
    invoke-virtual {v6, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 181
    .line 182
    .line 183
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    const/4 v7, 0x0

    .line 188
    const/4 v8, 0x0

    .line 189
    const v5, 0x7f0a0a1c

    .line 190
    .line 191
    .line 192
    const/16 v9, 0xc

    .line 193
    .line 194
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 195
    .line 196
    .line 197
    :cond_6
    return-void
.end method
