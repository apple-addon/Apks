.class public Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/S$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$a;,
        Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;,
        Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$b;,
        Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/ImageButton;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/CheckBox;

.field public f:Landroid/widget/Button;

.field public g:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

.field public h:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public i:Lcom/auraudio/music/ui/adapters3/r;

.field public j:Lt5/S;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/ImageButton;

.field public m:Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LB4/w3;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LB4/w3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->m:Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->e:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/S;->setView(Lt5/S$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 5

    .line 1
    const v0, 0x7f0a094a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a03e9

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ImageButton;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 28
    .line 29
    const v2, 0x7f1300fa

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 46
    .line 47
    new-instance v3, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$a;

    .line 48
    .line 49
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0a0991

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->c:Landroid/widget/TextView;

    .line 65
    .line 66
    const v0, 0x7f0a0202

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->d:Landroid/view/View;

    .line 74
    .line 75
    new-instance v3, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;

    .line 76
    .line 77
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    const v0, 0x7f0a0a27

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Landroid/widget/CheckBox;

    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->e:Landroid/widget/CheckBox;

    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->e:Landroid/widget/CheckBox;

    .line 99
    .line 100
    const v4, 0x7f0804c4

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v3, v4}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 104
    .line 105
    .line 106
    const v0, 0x7f0a0a22

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Landroid/widget/TextView;

    .line 114
    .line 115
    const/4 v3, 0x4

    .line 116
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f0a0a21

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Landroid/widget/TextView;

    .line 127
    .line 128
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    const v0, 0x7f0a0a24

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Landroid/widget/TextView;

    .line 139
    .line 140
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    const v0, 0x7f0a0a26

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/widget/TextView;

    .line 151
    .line 152
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->k:Landroid/widget/TextView;

    .line 153
    .line 154
    new-instance v3, LB4/u3;

    .line 155
    .line 156
    invoke-direct {v3, p0}, LB4/u3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    const v0, 0x7f0a03ed

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Landroid/widget/ImageButton;

    .line 170
    .line 171
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 181
    .line 182
    const v3, 0x7f08049d

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 189
    .line 190
    new-instance v2, LB4/v3;

    .line 191
    .line 192
    invoke-direct {v2, p0}, LB4/v3;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 204
    .line 205
    const v2, 0x7f130103

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 213
    .line 214
    .line 215
    const v0, 0x7f0a0768

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Landroid/widget/Button;

    .line 223
    .line 224
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->f:Landroid/widget/Button;

    .line 225
    .line 226
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$b;

    .line 227
    .line 228
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 232
    .line 233
    .line 234
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->f:Landroid/widget/Button;

    .line 239
    .line 240
    const v3, 0x7f08048b

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 244
    .line 245
    .line 246
    const v0, 0x7f0a0762

    .line 247
    .line 248
    .line 249
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    check-cast v0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 254
    .line 255
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->g:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 256
    .line 257
    new-instance v0, Lcom/auraudio/music/ui/adapters3/r;

    .line 258
    .line 259
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters3/r;-><init>(Landroid/content/Context;)V

    .line 260
    .line 261
    .line 262
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->i:Lcom/auraudio/music/ui/adapters3/r;

    .line 263
    .line 264
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;

    .line 265
    .line 266
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters3/r;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/r$d;)V

    .line 270
    .line 271
    .line 272
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->g:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 273
    .line 274
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->i:Lcom/auraudio/music/ui/adapters3/r;

    .line 275
    .line 276
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 277
    .line 278
    .line 279
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 280
    .line 281
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 282
    .line 283
    .line 284
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->h:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 285
    .line 286
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->g:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 287
    .line 288
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 289
    .line 290
    .line 291
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->g:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 294
    .line 295
    .line 296
    return-void
.end method

.method private synthetic lambda$initUI$0(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/S;->onClickCancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->B3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->lambda$initUI$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->D3(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Landroidx/recyclerview/widget/LinearLayoutManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->h:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;)Lt5/S;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final B3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/S;->onBackPressed()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final C3()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->f:Landroid/widget/Button;

    .line 13
    .line 14
    const v2, 0x7f08010a

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0, v2}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->d:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->k:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->l:Landroid/widget/ImageButton;

    .line 31
    .line 32
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final synthetic D3(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/S;->updateData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final E3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->m:Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addSDcardListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final F3()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->m:Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeSDcardListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnSdCardListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public W1(Ljava/util/List;Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->e:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {v0, p3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->i:Lcom/auraudio/music/ui/adapters3/r;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters3/r;->f(Ljava/util/List;Ljava/util/List;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public j1(ZLjava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->b:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->a:Landroid/widget/TextView;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0056

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->initPresenter()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->C3()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->E3()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/S;->onDestory()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->F3()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne v0, p1, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->j:Lt5/S;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/S;->onBackPressed()V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public setCheckBoxClickListener(Lt5/S$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->i:Lcom/auraudio/music/ui/adapters3/r;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/r;->setCheckBoxClickListener(Lt5/S$b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->i:Lcom/auraudio/music/ui/adapters3/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public y1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;->h:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPosition(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
