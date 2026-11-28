.class public Lcom/auraudio/music/Activity/PrameticEqualizerActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;,
        Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;,
        Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroid/widget/CheckBox;

.field public c:Landroid/widget/CheckBox;

.field public d:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

.field public e:Landroid/widget/TextView;

.field public f:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

.field public g:Landroid/widget/TextView;

.field public h:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

.field public i:Landroid/widget/TextView;

.field public j:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

.field public k:Landroid/widget/TextView;

.field public l:Landroid/widget/Spinner;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/widget/CheckBox;LE4/a;I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, LE4/a;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p3, v1}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-lt v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 22
    .line 23
    .line 24
    :goto_0
    new-instance v0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;

    .line 25
    .line 26
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;-><init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final b(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;Landroid/widget/TextView;Ljava/lang/String;LE4/a;I)V
    .locals 8

    .line 1
    move-object v0, p4

    .line 2
    check-cast v0, LE4/j;

    .line 3
    .line 4
    invoke-virtual {v0}, LE4/j;->z()F

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-virtual {v0}, LE4/j;->y()F

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v0}, LE4/j;->A()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->e(FFF)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p4}, LE4/a;->c()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, p5, v0}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoFloat(ILjava/lang/String;)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setValue(F)V

    .line 57
    .line 58
    .line 59
    :goto_0
    new-instance v0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;

    .line 60
    .line 61
    move-object v2, v0

    .line 62
    move-object v3, p0

    .line 63
    move-object v4, p4

    .line 64
    move v5, p5

    .line 65
    move-object v6, p2

    .line 66
    move-object v7, p3

    .line 67
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;-><init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;ILandroid/widget/TextView;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final c(Landroid/widget/Spinner;LE4/a;I)V
    .locals 4

    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, LE4/f;

    .line 3
    .line 4
    invoke-virtual {v0}, LE4/f;->y()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    new-array v1, v1, [Ljava/lang/String;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-ge v2, v3, :cond_0

    .line 20
    .line 21
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Ljava/lang/String;

    .line 26
    .line 27
    aput-object v3, v1, v2

    .line 28
    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v1, Landroid/widget/ArrayAdapter;

    .line 33
    .line 34
    const v2, 0x7f0d0234

    .line 35
    .line 36
    .line 37
    invoke-direct {v1, p0, v2, v0}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 38
    .line 39
    .line 40
    const v0, 0x7f0d0233

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p2}, LE4/a;->c()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, p3, v1}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    move-object v1, p2

    .line 62
    check-cast v1, LE4/f;

    .line 63
    .line 64
    invoke-virtual {v1}, LE4/f;->y()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-ltz v0, :cond_1

    .line 73
    .line 74
    add-int/lit8 v1, v1, -0x1

    .line 75
    .line 76
    if-gt v0, v1, :cond_1

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 79
    .line 80
    .line 81
    :cond_1
    new-instance v0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;

    .line 82
    .line 83
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$b;-><init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final d()V
    .locals 10

    .line 1
    const v0, 0x7f0a02f7

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a02e5

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/CheckBox;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b:Landroid/widget/CheckBox;

    .line 22
    .line 23
    const v0, 0x7f0a02e6

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/CheckBox;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->c:Landroid/widget/CheckBox;

    .line 33
    .line 34
    const v0, 0x7f0a02e7

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->d:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 44
    .line 45
    const v0, 0x7f0a02f4

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->f:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 55
    .line 56
    const v0, 0x7f0a02e1

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->h:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 66
    .line 67
    const v0, 0x7f0a02ee

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->j:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 77
    .line 78
    const v0, 0x7f0a02e8

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Landroid/widget/TextView;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->e:Landroid/widget/TextView;

    .line 88
    .line 89
    const v0, 0x7f0a02f5

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroid/widget/TextView;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->g:Landroid/widget/TextView;

    .line 99
    .line 100
    const v0, 0x7f0a02e2

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    check-cast v0, Landroid/widget/TextView;

    .line 108
    .line 109
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->i:Landroid/widget/TextView;

    .line 110
    .line 111
    const v0, 0x7f0a02ef

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Landroid/widget/TextView;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->k:Landroid/widget/TextView;

    .line 121
    .line 122
    const v0, 0x7f0a02ed

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Landroid/widget/Spinner;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->l:Landroid/widget/Spinner;

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const-string v1, "DspInfo"

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    const-string v2, "DspPosition"

    .line 144
    .line 145
    const/4 v3, -0x1

    .line 146
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    const/4 v2, 0x0

    .line 151
    const/4 v4, 0x0

    .line 152
    invoke-static {v1, v2, v4}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, LE4/b;->a()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_0

    .line 165
    .line 166
    if-ne v0, v3, :cond_1

    .line 167
    .line 168
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    const v3, 0x7f1304ed

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-static {p0, v2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 183
    .line 184
    .line 185
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_b

    .line 194
    .line 195
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    move-object v8, v2

    .line 200
    check-cast v8, LE4/a;

    .line 201
    .line 202
    invoke-virtual {v8}, LE4/a;->c()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const-string v3, "this"

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-eqz v2, :cond_3

    .line 213
    .line 214
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->a:Landroid/widget/TextView;

    .line 215
    .line 216
    invoke-virtual {v8}, LE4/a;->d()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    goto :goto_0

    .line 224
    :cond_3
    move-object v2, v8

    .line 225
    check-cast v2, LE4/k;

    .line 226
    .line 227
    invoke-virtual {v2}, LE4/k;->e()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-static {v2}, Lcom/auraudio/music/tools/DSPCtrl;->getViewType(Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    const/16 v3, 0x67

    .line 236
    .line 237
    if-eq v2, v3, :cond_9

    .line 238
    .line 239
    const/16 v3, 0x69

    .line 240
    .line 241
    if-eq v2, v3, :cond_5

    .line 242
    .line 243
    const/16 v3, 0x6c

    .line 244
    .line 245
    if-eq v2, v3, :cond_4

    .line 246
    .line 247
    goto :goto_0

    .line 248
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->l:Landroid/widget/Spinner;

    .line 249
    .line 250
    invoke-virtual {p0, v2, v8, v0}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->c(Landroid/widget/Spinner;LE4/a;I)V

    .line 251
    .line 252
    .line 253
    goto :goto_0

    .line 254
    :cond_5
    invoke-virtual {v8}, LE4/a;->c()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    const-string v3, "freq"

    .line 259
    .line 260
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    const/4 v3, 0x1

    .line 265
    if-eqz v2, :cond_6

    .line 266
    .line 267
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->d:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 268
    .line 269
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setDecimalPlace(I)V

    .line 270
    .line 271
    .line 272
    iget-object v5, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->d:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 273
    .line 274
    iget-object v6, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->e:Landroid/widget/TextView;

    .line 275
    .line 276
    const-string v7, "Hz"

    .line 277
    .line 278
    move-object v4, p0

    .line 279
    move v9, v0

    .line 280
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;Landroid/widget/TextView;Ljava/lang/String;LE4/a;I)V

    .line 281
    .line 282
    .line 283
    goto :goto_0

    .line 284
    :cond_6
    invoke-virtual {v8}, LE4/a;->c()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    const-string v4, "Q"

    .line 289
    .line 290
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_7

    .line 295
    .line 296
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->f:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 297
    .line 298
    const/4 v3, 0x2

    .line 299
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setDecimalPlace(I)V

    .line 300
    .line 301
    .line 302
    iget-object v5, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->f:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 303
    .line 304
    iget-object v6, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->g:Landroid/widget/TextView;

    .line 305
    .line 306
    const-string v7, "s"

    .line 307
    .line 308
    move-object v4, p0

    .line 309
    move v9, v0

    .line 310
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;Landroid/widget/TextView;Ljava/lang/String;LE4/a;I)V

    .line 311
    .line 312
    .line 313
    goto :goto_0

    .line 314
    :cond_7
    invoke-virtual {v8}, LE4/a;->c()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    const-string v4, "boost"

    .line 319
    .line 320
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    if-eqz v2, :cond_8

    .line 325
    .line 326
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->h:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 327
    .line 328
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setDecimalPlace(I)V

    .line 329
    .line 330
    .line 331
    iget-object v5, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->h:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 332
    .line 333
    iget-object v6, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->i:Landroid/widget/TextView;

    .line 334
    .line 335
    const-string v7, "dB"

    .line 336
    .line 337
    move-object v4, p0

    .line 338
    move v9, v0

    .line 339
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;Landroid/widget/TextView;Ljava/lang/String;LE4/a;I)V

    .line 340
    .line 341
    .line 342
    goto/16 :goto_0

    .line 343
    .line 344
    :cond_8
    invoke-virtual {v8}, LE4/a;->c()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    const-string v4, "preamp"

    .line 349
    .line 350
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    if-eqz v2, :cond_2

    .line 355
    .line 356
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->j:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 357
    .line 358
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->setDecimalPlace(I)V

    .line 359
    .line 360
    .line 361
    iget-object v5, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->j:Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;

    .line 362
    .line 363
    iget-object v6, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->k:Landroid/widget/TextView;

    .line 364
    .line 365
    const-string v7, "dB"

    .line 366
    .line 367
    move-object v4, p0

    .line 368
    move v9, v0

    .line 369
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;Landroid/widget/TextView;Ljava/lang/String;LE4/a;I)V

    .line 370
    .line 371
    .line 372
    goto/16 :goto_0

    .line 373
    .line 374
    :cond_9
    invoke-virtual {v8}, LE4/a;->d()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    iget-object v3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b:Landroid/widget/CheckBox;

    .line 383
    .line 384
    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    if-eqz v2, :cond_a

    .line 401
    .line 402
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->b:Landroid/widget/CheckBox;

    .line 403
    .line 404
    invoke-virtual {p0, v2, v8, v0}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->a(Landroid/widget/CheckBox;LE4/a;I)V

    .line 405
    .line 406
    .line 407
    goto/16 :goto_0

    .line 408
    .line 409
    :cond_a
    invoke-virtual {v8}, LE4/a;->d()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    iget-object v3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->c:Landroid/widget/CheckBox;

    .line 418
    .line 419
    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-eqz v2, :cond_2

    .line 436
    .line 437
    iget-object v2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->c:Landroid/widget/CheckBox;

    .line 438
    .line 439
    invoke-virtual {p0, v2, v8, v0}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->a(Landroid/widget/CheckBox;LE4/a;I)V

    .line 440
    .line 441
    .line 442
    goto/16 :goto_0

    .line 443
    .line 444
    :cond_b
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d004e

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;->d()V

    .line 11
    .line 12
    .line 13
    const p1, 0x7f0a02f6

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
