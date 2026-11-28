.class public Lcom/auraudio/music/Activity/Activity3/ScanActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lt5/Q$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ImageButton;

.field public b:Landroid/view/View;

.field public c:Landroid/view/View;

.field public d:Lt5/Q;

.field public e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public k:Landroid/widget/ImageView;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)Lt5/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method private initButtonListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->a:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->k:Landroid/widget/ImageView;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->l:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->m:Landroid/widget/TextView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->n:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/ScanActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/ScanActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/Q;->setView(Lt5/Q$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 12
    .line 13
    invoke-interface {v0}, Lt5/Q;->onStart()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initUI()V
    .locals 5

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, LB4/o3;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/o3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a03e9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageButton;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->a:Landroid/widget/ImageButton;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->a:Landroid/widget/ImageButton;

    .line 34
    .line 35
    const v1, 0x7f1300fa

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const v0, 0x7f0a01f5

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->b:Landroid/view/View;

    .line 53
    .line 54
    const v0, 0x7f0a01f6

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->c:Landroid/view/View;

    .line 62
    .line 63
    const v0, 0x7f0a094a

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->o:Landroid/widget/TextView;

    .line 73
    .line 74
    const v1, 0x7f1302c2

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->D3()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->C3()V

    .line 84
    .line 85
    .line 86
    const v0, 0x7f0a0062

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 94
    .line 95
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v1, LB4/p3;

    .line 102
    .line 103
    invoke-direct {v1, p0}, LB4/p3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 110
    .line 111
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;

    .line 112
    .line 113
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f0a0064

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    new-instance v1, LB4/q3;

    .line 135
    .line 136
    invoke-direct {v1, p0}, LB4/q3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 143
    .line 144
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;

    .line 145
    .line 146
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 150
    .line 151
    .line 152
    const v0, 0x7f0a0063

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    new-instance v1, LB4/r3;

    .line 168
    .line 169
    invoke-direct {v1, p0}, LB4/r3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 176
    .line 177
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;

    .line 178
    .line 179
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 183
    .line 184
    .line 185
    const v0, 0x7f0a0061

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 193
    .line 194
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    new-instance v1, LB4/s3;

    .line 201
    .line 202
    invoke-direct {v1, p0}, LB4/s3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 209
    .line 210
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;

    .line 211
    .line 212
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 216
    .line 217
    .line 218
    const v0, 0x7f0a0765

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    check-cast v0, Landroid/widget/ImageView;

    .line 226
    .line 227
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->k:Landroid/widget/ImageView;

    .line 228
    .line 229
    const v0, 0x7f0a0766

    .line 230
    .line 231
    .line 232
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Landroid/widget/ImageView;

    .line 237
    .line 238
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->l:Landroid/widget/ImageView;

    .line 239
    .line 240
    const v0, 0x7f0a0964

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    check-cast v0, Landroid/widget/TextView;

    .line 248
    .line 249
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->m:Landroid/widget/TextView;

    .line 250
    .line 251
    const v0, 0x7f0a0965

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    check-cast v0, Landroid/widget/TextView;

    .line 259
    .line 260
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->n:Landroid/widget/TextView;

    .line 261
    .line 262
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_0

    .line 271
    .line 272
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-eqz v0, :cond_1

    .line 281
    .line 282
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->c:Landroid/view/View;

    .line 283
    .line 284
    const/16 v1, 0x8

    .line 285
    .line 286
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 287
    .line 288
    .line 289
    :cond_1
    const v0, 0x7f0a064f

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 297
    .line 298
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    const-string v3, "is_use_parallel_scan"

    .line 307
    .line 308
    const/4 v4, 0x0

    .line 309
    invoke-virtual {v2, v3, p0, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 314
    .line 315
    .line 316
    new-instance v2, LB4/t3;

    .line 317
    .line 318
    invoke-direct {v2, p0}, LB4/t3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1, v2}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 322
    .line 323
    .line 324
    const v1, 0x7f080546

    .line 325
    .line 326
    .line 327
    const v2, 0x7f1304bb

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, p0, v1, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->e(Landroid/content/Context;II)V

    .line 331
    .line 332
    .line 333
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/Q;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->G3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->I3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->J3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->F3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->H3(Landroid/widget/CompoundButton;Z)V

    return-void
.end method


# virtual methods
.method public final B3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->a:Landroid/widget/ImageButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->l:Landroid/widget/ImageView;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->K3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->K3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->K3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->K3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final C3()V
    .locals 2

    .line 1
    const v0, 0x7f0a0066

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setToggleVisible(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$c;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final D3()V
    .locals 2

    .line 1
    const v0, 0x7f0a0067

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->E3()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/ScanActivity$b;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final E3()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v3, 0x2

    .line 24
    if-ne v0, v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    return v1

    .line 29
    :cond_1
    return v2

    .line 30
    :cond_2
    return v1
.end method

.method public F1(ZZ)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->j:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic F3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lt5/Q;->onClickFilterSwitchButton(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic G3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lt5/Q;->onClickFilterSize500Button(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public H0(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->e:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic H3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lt5/Q;->onClickFilterSecond60Button(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic I3(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lt5/Q;->onClickCreateSonglistByM3uButton(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J0(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->i:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic J3(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "is_use_parallel_scan"

    .line 6
    .line 7
    invoke-virtual {p1, v0, p2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final K3(Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/ScanActivity$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/Activity3/ScanActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanActivity;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public n1(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1, p2, p3}, Lt5/Q;->onActivityResult(IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/Q;->onClickScanAppointButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/Q;->onClickScanAllButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/Q;->onClickScanAppointButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/Q;->onClickScanAllButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/Q;->onClickBackButton()V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :sswitch_data_0
    .sparse-switch
        0x7f0a03e9 -> :sswitch_4
        0x7f0a0765 -> :sswitch_3
        0x7f0a0766 -> :sswitch_2
        0x7f0a0964 -> :sswitch_1
        0x7f0a0965 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const v0, 0x7f0603c6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0d0057

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->initUI()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->initButtonListener()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->initPresenter()V

    .line 26
    .line 27
    .line 28
    const p1, 0x7f0a01ec

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/Q;->onStop()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/Q;->onPause()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->d:Lt5/Q;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/Q;->onResume()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public q1(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->g:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public w0(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanActivity;->f:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
