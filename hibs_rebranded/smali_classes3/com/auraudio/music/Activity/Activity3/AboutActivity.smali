.class public Lcom/auraudio/music/Activity/Activity3/AboutActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;
    }
.end annotation


# static fields
.field public static Y:Ljava/lang/String; = "https://space.bilibili.com/365202270?spm_id_from=333.1296.0.0"


# instance fields
.field public C:Landroid/widget/TextView;

.field public D:Landroid/widget/TextView;

.field public E:Landroid/widget/TextView;

.field public H:Landroid/widget/TextView;

.field public I:Landroid/widget/ImageView;

.field public K:Lcom/auraudio/music/ui/widgets/MyTextView;

.field public L:Lcom/auraudio/music/ui/widgets/MyTextView;

.field public M:Landroid/widget/TextView;

.field public O:Lq/rorbin/badgeview/QBadgeView;

.field public Q:I

.field public T:I

.field public X:LP6/A;

.field public a:Landroid/widget/ImageButton;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public j:Landroid/view/View;

.field public k:Landroid/view/View;

.field public l:Landroid/view/View;

.field public m:Landroid/view/View;

.field public n:Landroid/view/View;

.field public o:Landroid/view/View;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:Ljava/lang/String;

.field public t:Ljava/lang/String;

.field public u:Ljava/lang/String;

.field public v:Ljava/lang/String;

.field public w:Landroid/widget/ImageView;

.field public x:Landroid/widget/ImageView;

.field public y:Landroid/widget/ImageView;

.field public z:Landroid/widget/ImageView;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "service@hiby.com"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "www.auraudio.com"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->q:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "http://weibo.com/u/6190468063"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->r:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "https://beian.miit.gov.cn/"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->s:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "https://www.facebook.com/auraudiocom"

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->t:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, "https://tieba.baidu.com/f?kw=%E6%B5%B7%E8%B4%9D%E9%9F%B3%E4%B9%90%E5%AE%98%E6%96%B9&fr=wwwt&qq-pf-to=pcqq.c2c"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->u:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "http://www.auraudio.com/ystk/index_28.aspx"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->v:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q:I

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T:I

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->g4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic D3(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->h4(Landroid/view/View;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->a4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->e4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->N3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)Lq/rorbin/badgeview/QBadgeView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->O:Lq/rorbin/badgeview/QBadgeView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->q4(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h4(Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    const/16 p1, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic i4(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initUI()V
    .locals 6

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
    new-instance v1, LB4/h;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/h;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->a:Landroid/widget/ImageButton;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->a:Landroid/widget/ImageButton;

    .line 34
    .line 35
    const v2, 0x7f1300fa

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const v0, 0x7f0a094a

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/TextView;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->b:Landroid/widget/TextView;

    .line 55
    .line 56
    const v0, 0x7f0a0022

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/TextView;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c:Landroid/widget/TextView;

    .line 66
    .line 67
    const v0, 0x7f0a0973

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c:Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    const v0, 0x7f0a001e

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroid/widget/TextView;

    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->e:Landroid/widget/TextView;

    .line 93
    .line 94
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    const v0, 0x7f0a06aa

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Landroid/widget/ImageView;

    .line 105
    .line 106
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->w:Landroid/widget/ImageView;

    .line 107
    .line 108
    const v0, 0x7f0a0a12

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Landroid/widget/ImageView;

    .line 116
    .line 117
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->x:Landroid/widget/ImageView;

    .line 118
    .line 119
    const v0, 0x7f0a0462

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Landroid/widget/ImageView;

    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->y:Landroid/widget/ImageView;

    .line 129
    .line 130
    const v0, 0x7f0a0450

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/widget/ImageView;

    .line 138
    .line 139
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->z:Landroid/widget/ImageView;

    .line 140
    .line 141
    const v0, 0x7f0a0958

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    check-cast v0, Landroid/widget/TextView;

    .line 149
    .line 150
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->C:Landroid/widget/TextView;

    .line 151
    .line 152
    const v0, 0x7f0a098d

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Landroid/widget/TextView;

    .line 160
    .line 161
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->D:Landroid/widget/TextView;

    .line 162
    .line 163
    const v0, 0x7f0a098c

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    check-cast v0, Landroid/widget/TextView;

    .line 171
    .line 172
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->E:Landroid/widget/TextView;

    .line 173
    .line 174
    const v0, 0x7f0a0913

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Landroid/widget/TextView;

    .line 182
    .line 183
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->H:Landroid/widget/TextView;

    .line 184
    .line 185
    const v0, 0x7f0a016c

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    iput-object v2, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o:Landroid/view/View;

    .line 193
    .line 194
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o:Landroid/view/View;

    .line 199
    .line 200
    invoke-virtual {v2, v3, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 201
    .line 202
    .line 203
    invoke-static {}, Lcom/auraudio/music/tools/UpdateTool;->isShowBadgeCheckUpdate()Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    const/4 v3, 0x0

    .line 208
    if-eqz v2, :cond_0

    .line 209
    .line 210
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-eqz v2, :cond_0

    .line 215
    .line 216
    new-instance v2, Lq/rorbin/badgeview/QBadgeView;

    .line 217
    .line 218
    invoke-direct {v2, p0}, Lq/rorbin/badgeview/QBadgeView;-><init>(Landroid/content/Context;)V

    .line 219
    .line 220
    .line 221
    iput-object v2, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->O:Lq/rorbin/badgeview/QBadgeView;

    .line 222
    .line 223
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v2, v0}, Lq/rorbin/badgeview/QBadgeView;->c(Landroid/view/View;)Lq/rorbin/badgeview/a;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const/high16 v2, 0x40800000    # 4.0f

    .line 232
    .line 233
    invoke-interface {v0, v2, v3}, Lq/rorbin/badgeview/a;->w(FZ)Lq/rorbin/badgeview/a;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-interface {v0, v1}, Lq/rorbin/badgeview/a;->r(I)Lq/rorbin/badgeview/a;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    const v2, 0x800035

    .line 242
    .line 243
    .line 244
    invoke-interface {v0, v2}, Lq/rorbin/badgeview/a;->p(I)Lq/rorbin/badgeview/a;

    .line 245
    .line 246
    .line 247
    :cond_0
    const v0, 0x7f0a0021

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 255
    .line 256
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 257
    .line 258
    const v0, 0x7f0a0020

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 266
    .line 267
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 268
    .line 269
    const v0, 0x7f0a001f

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 277
    .line 278
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 279
    .line 280
    const v0, 0x7f0a0483

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->j:Landroid/view/View;

    .line 288
    .line 289
    const v0, 0x7f0a048c

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->k:Landroid/view/View;

    .line 297
    .line 298
    const v0, 0x7f0a0486

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->l:Landroid/view/View;

    .line 306
    .line 307
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->j:Landroid/view/View;

    .line 308
    .line 309
    new-instance v2, LB4/k;

    .line 310
    .line 311
    invoke-direct {v2, p0}, LB4/k;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 315
    .line 316
    .line 317
    const v0, 0x7f0a048b

    .line 318
    .line 319
    .line 320
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->m:Landroid/view/View;

    .line 325
    .line 326
    const v0, 0x7f0a047f

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->n:Landroid/view/View;

    .line 334
    .line 335
    const v0, 0x7f0a093f

    .line 336
    .line 337
    .line 338
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    check-cast v0, Landroid/widget/TextView;

    .line 343
    .line 344
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->f:Landroid/widget/TextView;

    .line 345
    .line 346
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/AboutActivity$c;

    .line 347
    .line 348
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 352
    .line 353
    .line 354
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsIntProduct()Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    const/16 v2, 0x8

    .line 359
    .line 360
    if-nez v0, :cond_1

    .line 361
    .line 362
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    if-nez v0, :cond_1

    .line 367
    .line 368
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    if-eqz v0, :cond_2

    .line 373
    .line 374
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->f:Landroid/widget/TextView;

    .line 375
    .line 376
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 377
    .line 378
    .line 379
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->x:Landroid/widget/ImageView;

    .line 380
    .line 381
    new-instance v4, LB4/l;

    .line 382
    .line 383
    invoke-direct {v4, p0}, LB4/l;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 387
    .line 388
    .line 389
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->w:Landroid/widget/ImageView;

    .line 390
    .line 391
    new-instance v4, LB4/m;

    .line 392
    .line 393
    invoke-direct {v4, p0}, LB4/m;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 397
    .line 398
    .line 399
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->y:Landroid/widget/ImageView;

    .line 400
    .line 401
    if-eqz v0, :cond_3

    .line 402
    .line 403
    new-instance v4, LB4/n;

    .line 404
    .line 405
    invoke-direct {v4, p0}, LB4/n;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 409
    .line 410
    .line 411
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->z:Landroid/widget/ImageView;

    .line 412
    .line 413
    if-eqz v0, :cond_4

    .line 414
    .line 415
    new-instance v4, LB4/o;

    .line 416
    .line 417
    invoke-direct {v4, p0}, LB4/o;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 421
    .line 422
    .line 423
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->C:Landroid/widget/TextView;

    .line 424
    .line 425
    new-instance v4, LB4/b;

    .line 426
    .line 427
    invoke-direct {v4, p0}, LB4/b;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 431
    .line 432
    .line 433
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->D:Landroid/widget/TextView;

    .line 434
    .line 435
    new-instance v4, LB4/c;

    .line 436
    .line 437
    invoke-direct {v4, p0}, LB4/c;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 441
    .line 442
    .line 443
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->E:Landroid/widget/TextView;

    .line 444
    .line 445
    if-eqz v0, :cond_5

    .line 446
    .line 447
    new-instance v4, LB4/d;

    .line 448
    .line 449
    invoke-direct {v4, p0}, LB4/d;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 453
    .line 454
    .line 455
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->H:Landroid/widget/TextView;

    .line 456
    .line 457
    if-eqz v0, :cond_6

    .line 458
    .line 459
    new-instance v4, LB4/e;

    .line 460
    .line 461
    invoke-direct {v4, p0}, LB4/e;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 465
    .line 466
    .line 467
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    if-nez v0, :cond_7

    .line 472
    .line 473
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->W3()V

    .line 474
    .line 475
    .line 476
    goto :goto_0

    .line 477
    :cond_7
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    const v4, 0x7f1301b5

    .line 482
    .line 483
    .line 484
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    new-array v4, v1, [Ljava/lang/Object;

    .line 489
    .line 490
    const-string v5, "2026"

    .line 491
    .line 492
    aput-object v5, v4, v3

    .line 493
    .line 494
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 499
    .line 500
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 501
    .line 502
    .line 503
    :goto_0
    const v0, 0x7f0a001d

    .line 504
    .line 505
    .line 506
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    check-cast v0, Landroid/widget/ImageView;

    .line 511
    .line 512
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->I:Landroid/widget/ImageView;

    .line 513
    .line 514
    new-instance v4, LB4/i;

    .line 515
    .line 516
    invoke-direct {v4, p0}, LB4/i;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->U3()V

    .line 523
    .line 524
    .line 525
    const v0, 0x7f0a0875

    .line 526
    .line 527
    .line 528
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    check-cast v0, Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 533
    .line 534
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->K:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 535
    .line 536
    const v0, 0x7f0a093d

    .line 537
    .line 538
    .line 539
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    check-cast v0, Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 544
    .line 545
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 546
    .line 547
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->K:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 548
    .line 549
    invoke-virtual {p0, v0, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->r4(Lcom/auraudio/music/ui/widgets/MyTextView;Landroid/content/Context;)V

    .line 550
    .line 551
    .line 552
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 553
    .line 554
    invoke-virtual {p0, v0, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->r4(Lcom/auraudio/music/ui/widgets/MyTextView;Landroid/content/Context;)V

    .line 555
    .line 556
    .line 557
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 558
    .line 559
    if-eqz v0, :cond_8

    .line 560
    .line 561
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    if-eqz v0, :cond_8

    .line 566
    .line 567
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 568
    .line 569
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 574
    .line 575
    .line 576
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 577
    .line 578
    new-instance v1, LB4/j;

    .line 579
    .line 580
    invoke-direct {v1, p0}, LB4/j;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 584
    .line 585
    .line 586
    :cond_8
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isSupportUpdate()Z

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    if-eqz v0, :cond_9

    .line 591
    .line 592
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o:Landroid/view/View;

    .line 593
    .line 594
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 595
    .line 596
    .line 597
    goto :goto_1

    .line 598
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o:Landroid/view/View;

    .line 599
    .line 600
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 601
    .line 602
    .line 603
    :goto_1
    const v0, 0x7f0a0866

    .line 604
    .line 605
    .line 606
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    check-cast v0, Landroid/widget/TextView;

    .line 611
    .line 612
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->M:Landroid/widget/TextView;

    .line 613
    .line 614
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AboutActivity$d;

    .line 615
    .line 616
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 620
    .line 621
    .line 622
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->j4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Y3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->b4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->f4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Z3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->i4(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final N3()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->k4()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T:I

    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T:I

    .line 17
    .line 18
    return-void
.end method

.method public final O3()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->n4()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q:I

    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q:I

    .line 17
    .line 18
    return-void
.end method

.method public final P3()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603eb

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->R3()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const v1, 0x7f060413

    .line 16
    .line 17
    .line 18
    const v2, 0x7f0600d3

    .line 19
    .line 20
    .line 21
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    const v3, 0x7f060393

    .line 25
    .line 26
    .line 27
    if-ne v0, v3, :cond_2

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    return v2
.end method

.method public final Q3()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Git Commint Code : c9a2eefd18\nBuild Time \uff1a20261019\nVersionCode : 5587\nDeviceCode : "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final R3()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0603eb

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "green"

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const v0, 0x7f0600d3

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :cond_1
    const-string v1, "custom"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->u()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    return v0

    .line 44
    :cond_2
    const v0, 0x7f060393

    .line 45
    .line 46
    .line 47
    return v0
.end method

.method public final S3()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "V4.3.11"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const v1, 0x7f130554

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v1, "  International"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :cond_1
    :goto_0
    return-object v1
.end method

.method public final T3()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->K:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->L:Lcom/auraudio/music/ui/widgets/MyTextView;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c:Landroid/widget/TextView;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 15
    .line 16
    .line 17
    const v0, 0x7f0a0876

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    const v2, 0x7f0a093e

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/widget/LinearLayout;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->a:Landroid/widget/ImageButton;

    .line 36
    .line 37
    invoke-virtual {p0, v3, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->x:Landroid/widget/ImageView;

    .line 41
    .line 42
    invoke-virtual {p0, v3, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->w:Landroid/widget/ImageView;

    .line 46
    .line 47
    invoke-virtual {p0, v3, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->I:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p0, v3, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AboutActivity$a;

    .line 62
    .line 63
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$b;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final U3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->k:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->l:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->m:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->n:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->j:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->k:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->l:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->m:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->n:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->j:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public final V3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    const v1, 0x7f13003c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->S3()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final W3()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130768

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f13076a

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f13076c

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const v4, 0x7f13076e

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->R3()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iget-object v5, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->P3()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setHighlightColor(I)V

    .line 56
    .line 57
    .line 58
    new-instance v5, Landroid/text/SpannableString;

    .line 59
    .line 60
    invoke-direct {v5, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    new-instance v6, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    invoke-direct {v6, p0, v7}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/16 v9, 0x100

    .line 74
    .line 75
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 76
    .line 77
    .line 78
    new-instance v6, Landroid/text/style/ForegroundColorSpan;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    invoke-direct {v6, v8}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    const/16 v10, 0x11

    .line 96
    .line 97
    invoke-virtual {v5, v6, v7, v8, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 98
    .line 99
    .line 100
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 101
    .line 102
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-nez v5, :cond_0

    .line 110
    .line 111
    new-instance v5, Landroid/text/SpannableString;

    .line 112
    .line 113
    invoke-direct {v5, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    new-instance v6, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;

    .line 117
    .line 118
    const/4 v8, 0x1

    .line 119
    invoke-direct {v6, p0, v8}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 127
    .line 128
    .line 129
    new-instance v6, Landroid/text/style/ForegroundColorSpan;

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 136
    .line 137
    .line 138
    move-result v8

    .line 139
    invoke-direct {v6, v8}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    const/16 v10, 0x21

    .line 147
    .line 148
    invoke-virtual {v5, v6, v7, v8, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 149
    .line 150
    .line 151
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 152
    .line 153
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    new-instance v5, Landroid/text/SpannableString;

    .line 157
    .line 158
    invoke-direct {v5, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    new-instance v6, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;

    .line 162
    .line 163
    const/4 v8, 0x2

    .line 164
    invoke-direct {v6, p0, v8}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 172
    .line 173
    .line 174
    new-instance v6, Landroid/text/style/ForegroundColorSpan;

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 181
    .line 182
    .line 183
    move-result v8

    .line 184
    invoke-direct {v6, v8}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 192
    .line 193
    .line 194
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 195
    .line 196
    invoke-virtual {v6, v5}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    new-instance v5, Landroid/text/SpannableString;

    .line 200
    .line 201
    invoke-direct {v5, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    new-instance v6, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;

    .line 205
    .line 206
    const/4 v8, 0x3

    .line 207
    invoke-direct {v6, p0, v8}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 211
    .line 212
    .line 213
    move-result v8

    .line 214
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 215
    .line 216
    .line 217
    new-instance v6, Landroid/text/style/ForegroundColorSpan;

    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    invoke-virtual {v8, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    invoke-direct {v6, v4}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    invoke-virtual {v5, v6, v7, v4, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 235
    .line 236
    .line 237
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 238
    .line 239
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->append(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 243
    .line 244
    new-instance v5, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {v4, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 266
    .line 267
    .line 268
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 269
    .line 270
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 275
    .line 276
    .line 277
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->d:Landroid/widget/TextView;

    .line 278
    .line 279
    invoke-virtual {v1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    return-void
.end method

.method public final synthetic X3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->O3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic Y3(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "clipboard"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/content/ClipboardManager;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "http://"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->q:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const v0, 0x7f1301b3

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final synthetic Z3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->r:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic a4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->u:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic b4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic c4(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Y:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic d4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->u:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->r:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic f4(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic g4(Landroid/view/View;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Y:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final initListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->a:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->o:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->h:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->i:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final synthetic j4(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k4()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "HiBy_Music_Test_Mode"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    xor-int/lit8 v2, v0, 0x1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v1, v3, v2, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "\u6d4b\u8bd5\u6a21\u5f0f\u6253\u5f00\uff1a"

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    xor-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final l4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    const-string v1, "4.3.11"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->t:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->p4(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m4(I)V
    .locals 2
    .param p1    # I
        .annotation build Lf/D;
        .end annotation
    .end param

    .line 1
    const v0, 0x7f0a047c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    new-instance v1, LB4/a;

    .line 15
    .line 16
    invoke-direct {v1, v0}, LB4/a;-><init>(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0440

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/ImageView;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final n4()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 20
    .line 21
    const v3, 0x7f1306da

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->Q3()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    const/high16 v3, 0x41200000    # 10.0f

    .line 44
    .line 45
    invoke-static {p0, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 53
    .line 54
    .line 55
    const/high16 v1, 0x41700000    # 15.0f

    .line 56
    .line 57
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 58
    .line 59
    .line 60
    const v1, -0x777778

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 70
    .line 71
    new-instance v2, LB4/f;

    .line 72
    .line 73
    invoke-direct {v2, v0}, LB4/f;-><init>(LP6/A;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, LP6/A;->show()V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public o4()V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x63

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 12
    .line 13
    const v1, 0x7f0d01db

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/skinloader/a;->p()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 56
    .line 57
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 62
    .line 63
    invoke-virtual {v1}, LP6/A;->show()V

    .line 64
    .line 65
    .line 66
    const v1, 0x7f0a01b3

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/TextView;

    .line 74
    .line 75
    new-instance v1, LB4/g;

    .line 76
    .line 77
    invoke-direct {v1, p0}, LB4/g;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    sparse-switch p1, :sswitch_data_0

    .line 7
    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :sswitch_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :sswitch_1
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;)V

    .line 29
    .line 30
    .line 31
    const-string v2, "5587"

    .line 32
    .line 33
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getAppVersion(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :sswitch_2
    new-instance p1, Landroid/content/Intent;

    .line 38
    .line 39
    const-class v0, Lcom/auraudio/music/Activity/Activity3/FeedbackActivity;

    .line 40
    .line 41
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :sswitch_3
    const/4 p1, 0x2

    .line 49
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->isMultipleClick(I)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/4 v1, 0x0

    .line 60
    const-string v2, "debug_mode"

    .line 61
    .line 62
    invoke-virtual {p1, v2, p0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const v1, 0x7f1301dc

    .line 67
    .line 68
    .line 69
    if-eqz p1, :cond_0

    .line 70
    .line 71
    new-instance v3, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const v4, 0x7f130104

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const v4, 0x7f13011a

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {p0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    xor-int/lit8 v3, p1, 0x1

    .line 135
    .line 136
    invoke-virtual {v1, v2, v3, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 137
    .line 138
    .line 139
    xor-int/2addr p1, v0

    .line 140
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->setIsPrintStackTrace(Z)V

    .line 141
    .line 142
    .line 143
    :cond_1
    :goto_1
    return-void

    .line 144
    nop

    .line 145
    :sswitch_data_0
    .sparse-switch
        0x7f0a001e -> :sswitch_3
        0x7f0a0020 -> :sswitch_2
        0x7f0a0022 -> :sswitch_3
        0x7f0a016c -> :sswitch_1
        0x7f0a03e9 -> :sswitch_0
    .end sparse-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->X:LP6/A;

    .line 15
    .line 16
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 17
    .line 18
    .line 19
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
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
    const p1, 0x7f0d001c

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->initUI()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->initListener()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->V3()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->T3()V

    .line 35
    .line 36
    .line 37
    :cond_0
    const p1, 0x7f0a01ec

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public p4(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "android.intent.action.VIEW"

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const v0, 0x7f130041

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public final q4(I)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/UserArguementActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "position"

    .line 14
    .line 15
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public r4(Lcom/auraudio/music/ui/widgets/MyTextView;Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AboutActivity;->R3()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setLinkTextColor(I)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/AboutActivity$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/Activity/Activity3/AboutActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/AboutActivity;Landroid/content/Context;Lcom/auraudio/music/ui/widgets/MyTextView;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
