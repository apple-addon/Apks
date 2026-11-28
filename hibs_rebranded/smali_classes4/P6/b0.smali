.class public LP6/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/b0$b;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/SeekBar;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public final k:I

.field public final l:I

.field public m:Landroid/widget/EditText;

.field public n:D

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:Landroid/os/Handler;

.field public u:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xc

    .line 5
    .line 6
    iput v0, p0, LP6/b0;->k:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, LP6/b0;->l:I

    .line 10
    .line 11
    iput v0, p0, LP6/b0;->o:I

    .line 12
    .line 13
    iput v0, p0, LP6/b0;->p:I

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    iput v0, p0, LP6/b0;->q:I

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput v0, p0, LP6/b0;->r:I

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    iput v0, p0, LP6/b0;->s:I

    .line 23
    .line 24
    new-instance v0, Landroid/os/Handler;

    .line 25
    .line 26
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LP6/b0;->t:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v0, LP6/Z;

    .line 32
    .line 33
    invoke-direct {v0, p0}, LP6/Z;-><init>(LP6/b0;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LP6/b0;->u:Ljava/lang/Runnable;

    .line 37
    .line 38
    iput-object p1, p0, LP6/b0;->a:Landroid/content/Context;

    .line 39
    .line 40
    invoke-virtual {p0}, LP6/b0;->q()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static synthetic a(LP6/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/b0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->u(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/b0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->w(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->t()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LP6/b0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->D(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(LP6/b0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->y(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LP6/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LP6/b0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LP6/b0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->z(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LP6/b0;->u:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, LP6/b0;->u:Ljava/lang/Runnable;

    .line 23
    .line 24
    const-wide/16 v2, 0x3e8

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final B()V
    .locals 4

    .line 1
    iget v0, p0, LP6/b0;->o:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, LP6/b0;->o:I

    .line 13
    .line 14
    iget-object v0, p0, LP6/b0;->d:Landroid/view/View;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, LP6/b0;->p:I

    .line 21
    .line 22
    iget v0, p0, LP6/b0;->o:I

    .line 23
    .line 24
    iget-object v1, p0, LP6/b0;->a:Landroid/content/Context;

    .line 25
    .line 26
    const/high16 v2, 0x41f00000    # 30.0f

    .line 27
    .line 28
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    sub-int/2addr v0, v1

    .line 33
    int-to-double v0, v0

    .line 34
    const-wide/high16 v2, 0x4028000000000000L    # 12.0

    .line 35
    .line 36
    div-double/2addr v0, v2

    .line 37
    iput-wide v0, p0, LP6/b0;->n:D

    .line 38
    .line 39
    return-void
.end method

.method public final C(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/b0;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, LP6/b0;->D(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LP6/b0;->y(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final D(I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, "dB"

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, LP6/b0;->g:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/b0;->g:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final f(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, LP6/b0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/b0$a;-><init>(LP6/b0;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final l()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/b0;->t:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LP6/Y;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/Y;-><init>(LP6/b0;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v2, 0x3c

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public m()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b0;->b:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdCompensate()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final o()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/b0;->j:Landroid/widget/TextView;

    .line 2
    .line 3
    new-instance v1, LP6/W;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/W;-><init>(LP6/b0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a0173

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    const v0, 0x7f0a0899

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object v0, p0, LP6/b0;->f:Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object v2, p0, LP6/b0;->a:Landroid/content/Context;

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const v3, 0x7f130232

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f0a0788

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/SeekBar;

    .line 50
    .line 51
    iput-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 52
    .line 53
    new-instance v2, LP6/b0$b;

    .line 54
    .line 55
    invoke-direct {v2, p0}, LP6/b0$b;-><init>(LP6/b0;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 59
    .line 60
    .line 61
    const v0, 0x7f0a096c

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroid/widget/TextView;

    .line 69
    .line 70
    iput-object v0, p0, LP6/b0;->g:Landroid/widget/TextView;

    .line 71
    .line 72
    const v0, 0x7f0a01d2

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, LP6/b0;->d:Landroid/view/View;

    .line 80
    .line 81
    const v0, 0x7f0a0406

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroid/widget/ImageView;

    .line 89
    .line 90
    iput-object v0, p0, LP6/b0;->e:Landroid/widget/ImageView;

    .line 91
    .line 92
    const v0, 0x7f0a0118

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/TextView;

    .line 100
    .line 101
    iput-object v0, p0, LP6/b0;->i:Landroid/widget/TextView;

    .line 102
    .line 103
    const v0, 0x7f0a011d

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/TextView;

    .line 111
    .line 112
    iput-object v0, p0, LP6/b0;->j:Landroid/widget/TextView;

    .line 113
    .line 114
    iget-object v0, p0, LP6/b0;->i:Landroid/widget/TextView;

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    const v0, 0x7f0a0316

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Landroid/widget/EditText;

    .line 127
    .line 128
    iput-object v0, p0, LP6/b0;->m:Landroid/widget/EditText;

    .line 129
    .line 130
    const v0, 0x7f0a0830

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/widget/TextView;

    .line 138
    .line 139
    const-string v2, "0dB"

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    const v0, 0x7f0a099d

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/TextView;

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 154
    .line 155
    .line 156
    const v0, 0x7f0a02db

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p1, Landroid/widget/TextView;

    .line 164
    .line 165
    const-string v0, "+12dB"

    .line 166
    .line 167
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, LP6/b0;->s()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, LP6/b0;->o()V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-eqz p1, :cond_0

    .line 181
    .line 182
    invoke-virtual {p0}, LP6/b0;->r()V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 186
    .line 187
    const/4 v0, 0x0

    .line 188
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 189
    .line 190
    .line 191
    iget-object p1, p0, LP6/b0;->m:Landroid/widget/EditText;

    .line 192
    .line 193
    const/4 v0, 0x1

    .line 194
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 195
    .line 196
    .line 197
    iget-object p1, p0, LP6/b0;->m:Landroid/widget/EditText;

    .line 198
    .line 199
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 200
    .line 201
    .line 202
    :cond_0
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/b0;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LP6/b0;->b:LP6/A;

    .line 14
    .line 15
    new-instance v1, LP6/a0;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LP6/a0;-><init>(LP6/b0;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/b0;->b:LP6/A;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LP6/b0;->a:Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, LP6/b0;->b:LP6/A;

    .line 38
    .line 39
    const v1, 0x7f0d00f4

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object v0, p0, LP6/b0;->b:LP6/A;

    .line 47
    .line 48
    const v1, 0x7f0d00f3

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object v0, p0, LP6/b0;->b:LP6/A;

    .line 55
    .line 56
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, LP6/b0;->c:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {p0, v0}, LP6/b0;->p(Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, LP6/b0;->B()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LP6/b0;->f(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP6/b0;->j:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LP6/b0;->f(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s()V
    .locals 5

    .line 1
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LP6/b0;->n()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LP6/b0;->t:Landroid/os/Handler;

    .line 23
    .line 24
    new-instance v2, LP6/X;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, LP6/X;-><init>(LP6/b0;I)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v3, 0xc8

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final synthetic t()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, LP6/b0;->C(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic u(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/b0;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/b0;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, LP6/b0;->z(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final synthetic v()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/b0;->l()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic w(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/b0;->C(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic x()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b0;->h:Landroid/widget/SeekBar;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, LP6/b0;->z(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final y(I)V
    .locals 5

    .line 1
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    if-ge p1, v1, :cond_0

    .line 10
    .line 11
    iget-wide v1, p0, LP6/b0;->n:D

    .line 12
    .line 13
    int-to-double v3, p1

    .line 14
    mul-double v1, v1, v3

    .line 15
    .line 16
    double-to-int p1, v1

    .line 17
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 18
    .line 19
    iget p1, p0, LP6/b0;->q:I

    .line 20
    .line 21
    iget v1, p0, LP6/b0;->r:I

    .line 22
    .line 23
    if-eq p1, v1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v1, p0, LP6/b0;->e:Landroid/widget/ImageView;

    .line 30
    .line 31
    const v2, 0x7f080496

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    iget p1, p0, LP6/b0;->r:I

    .line 38
    .line 39
    iput p1, p0, LP6/b0;->q:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-wide v1, p0, LP6/b0;->n:D

    .line 43
    .line 44
    int-to-double v3, p1

    .line 45
    mul-double v1, v1, v3

    .line 46
    .line 47
    double-to-int p1, v1

    .line 48
    iget v1, p0, LP6/b0;->p:I

    .line 49
    .line 50
    sub-int/2addr p1, v1

    .line 51
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 52
    .line 53
    iget p1, p0, LP6/b0;->q:I

    .line 54
    .line 55
    iget v1, p0, LP6/b0;->s:I

    .line 56
    .line 57
    if-eq p1, v1, :cond_1

    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object v1, p0, LP6/b0;->e:Landroid/widget/ImageView;

    .line 64
    .line 65
    const v2, 0x7f080497

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    iget p1, p0, LP6/b0;->s:I

    .line 72
    .line 73
    iput p1, p0, LP6/b0;->q:I

    .line 74
    .line 75
    :cond_1
    :goto_0
    iget-object p1, p0, LP6/b0;->d:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final z(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacDsdCompensate(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
