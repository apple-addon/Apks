.class public LP6/g1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/g1$c;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Landroid/widget/SeekBar;

.field public c:Landroid/widget/SeekBar;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/content/Context;

.field public g:Ljava/lang/String;

.field public h:LP6/g1$c;

.field public i:Landroid/view/View$OnClickListener;

.field public j:I

.field public k:I

.field public l:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, LP6/g1;->j:I

    const v1, 0x30d40

    sub-int/2addr v1, v0

    .line 3
    iput v1, p0, LP6/g1;->k:I

    .line 4
    iput v0, p0, LP6/g1;->l:I

    .line 5
    iput-object p1, p0, LP6/g1;->f:Landroid/content/Context;

    .line 6
    invoke-virtual {p0}, LP6/g1;->l()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 8
    iput v0, p0, LP6/g1;->j:I

    const v1, 0x30d40

    sub-int/2addr v1, v0

    .line 9
    iput v1, p0, LP6/g1;->k:I

    .line 10
    iput v0, p0, LP6/g1;->l:I

    .line 11
    iput-object p1, p0, LP6/g1;->f:Landroid/content/Context;

    .line 12
    iput-object p2, p0, LP6/g1;->g:Ljava/lang/String;

    .line 13
    invoke-virtual {p0}, LP6/g1;->l()V

    return-void
.end method

.method public static synthetic a(LP6/g1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/g1;->n(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/g1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/g1;->m(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/g1;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LP6/g1;)I
    .locals 0

    .line 1
    iget p0, p0, LP6/g1;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(LP6/g1;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/g1;->f:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LP6/g1;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/g1;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LP6/g1;)I
    .locals 0

    .line 1
    iget p0, p0, LP6/g1;->l:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(LP6/g1;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LP6/g1;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/g1;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public j()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/g1;->a:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    const v0, 0x7f08021e

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x5

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    const v0, 0x7f080220

    .line 28
    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    const v0, 0x7f08021d

    .line 32
    .line 33
    .line 34
    return v0
.end method

.method public final l()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    iget-object v3, p0, LP6/g1;->a:LP6/A;

    .line 5
    .line 6
    if-nez v3, :cond_2

    .line 7
    .line 8
    new-instance v3, LP6/A;

    .line 9
    .line 10
    iget-object v4, p0, LP6/g1;->f:Landroid/content/Context;

    .line 11
    .line 12
    const v5, 0x7f140154

    .line 13
    .line 14
    .line 15
    const/16 v6, 0x60

    .line 16
    .line 17
    invoke-direct {v3, v4, v5, v6}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 18
    .line 19
    .line 20
    iput-object v3, p0, LP6/g1;->a:LP6/A;

    .line 21
    .line 22
    const v4, 0x7f0d00eb

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v4}, LP6/A;->o(I)V

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, LP6/g1;->a:LP6/A;

    .line 29
    .line 30
    invoke-virtual {v3}, LP6/A;->s()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v4, p0, LP6/g1;->g:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    iget-object v5, p0, LP6/g1;->a:LP6/A;

    .line 39
    .line 40
    iget-object v5, v5, LP6/A;->f:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v4, p0, LP6/g1;->a:LP6/A;

    .line 46
    .line 47
    invoke-virtual {v4, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v4, p0, LP6/g1;->a:LP6/A;

    .line 51
    .line 52
    iget-object v4, v4, LP6/A;->c:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance v5, LP6/e1;

    .line 55
    .line 56
    invoke-direct {v5, p0}, LP6/e1;-><init>(LP6/g1;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, LP6/g1;->a:LP6/A;

    .line 63
    .line 64
    iget-object v4, v4, LP6/A;->d:Landroid/widget/TextView;

    .line 65
    .line 66
    new-instance v5, LP6/f1;

    .line 67
    .line 68
    invoke-direct {v5, p0}, LP6/f1;-><init>(LP6/g1;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    const v4, 0x7f0a07c5

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    check-cast v4, Landroid/widget/SeekBar;

    .line 82
    .line 83
    iput-object v4, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 84
    .line 85
    const v4, 0x7f0a07c6

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Landroid/widget/SeekBar;

    .line 93
    .line 94
    iput-object v4, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 95
    .line 96
    const v4, 0x7f0a08ee

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Landroid/widget/TextView;

    .line 104
    .line 105
    iput-object v4, p0, LP6/g1;->d:Landroid/widget/TextView;

    .line 106
    .line 107
    const v4, 0x7f0a08f7

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    check-cast v3, Landroid/widget/TextView;

    .line 115
    .line 116
    iput-object v3, p0, LP6/g1;->e:Landroid/widget/TextView;

    .line 117
    .line 118
    iget-object v3, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 119
    .line 120
    iget-object v4, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 121
    .line 122
    new-array v5, v1, [Landroid/widget/SeekBar;

    .line 123
    .line 124
    aput-object v3, v5, v0

    .line 125
    .line 126
    aput-object v4, v5, v2

    .line 127
    .line 128
    :goto_0
    if-ge v0, v1, :cond_1

    .line 129
    .line 130
    aget-object v3, v5, v0

    .line 131
    .line 132
    iget-object v4, p0, LP6/g1;->f:Landroid/content/Context;

    .line 133
    .line 134
    invoke-virtual {p0}, LP6/g1;->k()I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    invoke-virtual {v4, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v3, v4}, Landroid/widget/AbsSeekBar;->setThumb(Landroid/graphics/drawable/Drawable;)V

    .line 143
    .line 144
    .line 145
    add-int/2addr v0, v2

    .line 146
    goto :goto_0

    .line 147
    :cond_1
    iget-object v0, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 148
    .line 149
    iget v1, p0, LP6/g1;->j:I

    .line 150
    .line 151
    rsub-int/lit8 v1, v1, 0xa

    .line 152
    .line 153
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/r2;->a(Landroid/widget/SeekBar;I)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 157
    .line 158
    iget v1, p0, LP6/g1;->k:I

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 161
    .line 162
    .line 163
    :cond_2
    return-void
.end method

.method public final synthetic m(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g1;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic n(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g1;->o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final o()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/g1;->a:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/g1;->a:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/g1;->h:LP6/g1$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/widget/ProgressBar;->getProgress()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, LP6/g1;->j:I

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    iget-object v1, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p0, LP6/g1;->l:I

    .line 21
    .line 22
    add-int/2addr v1, v2

    .line 23
    iget-object v2, p0, LP6/g1;->h:LP6/g1$c;

    .line 24
    .line 25
    invoke-interface {v2, v1, v0}, LP6/g1$c;->a(II)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object v0, p0, LP6/g1;->a:LP6/A;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, LP6/g1;->a:LP6/A;

    .line 43
    .line 44
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public q(IIILP6/g1$c;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iput-object p4, p0, LP6/g1;->h:LP6/g1$c;

    .line 4
    .line 5
    iget-object p4, p0, LP6/g1;->a:LP6/A;

    .line 6
    .line 7
    if-eqz p4, :cond_1

    .line 8
    .line 9
    div-int p4, p3, p2

    .line 10
    .line 11
    rem-int v2, p3, p2

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    add-int/2addr p4, v2

    .line 19
    iget-object v2, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 20
    .line 21
    iget v3, p0, LP6/g1;->l:I

    .line 22
    .line 23
    sub-int/2addr p4, v3

    .line 24
    invoke-virtual {v2, p4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 25
    .line 26
    .line 27
    iget-object p4, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 28
    .line 29
    iget v2, p0, LP6/g1;->l:I

    .line 30
    .line 31
    sub-int v2, p1, v2

    .line 32
    .line 33
    invoke-virtual {p4, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 34
    .line 35
    .line 36
    iget-object p4, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 37
    .line 38
    iget v2, p0, LP6/g1;->j:I

    .line 39
    .line 40
    sub-int v2, p2, v2

    .line 41
    .line 42
    invoke-virtual {p4, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 43
    .line 44
    .line 45
    iget-object p4, p0, LP6/g1;->d:Landroid/widget/TextView;

    .line 46
    .line 47
    iget-object v2, p0, LP6/g1;->f:Landroid/content/Context;

    .line 48
    .line 49
    const v3, 0x7f1304b9

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    new-array v3, v1, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object p2, v3, v0

    .line 63
    .line 64
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p4, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, LP6/g1;->e:Landroid/widget/TextView;

    .line 72
    .line 73
    iget-object p4, p0, LP6/g1;->f:Landroid/content/Context;

    .line 74
    .line 75
    const v2, 0x7f130660

    .line 76
    .line 77
    .line 78
    invoke-virtual {p4, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-array v1, v1, [Ljava/lang/Object;

    .line 87
    .line 88
    aput-object p1, v1, v0

    .line 89
    .line 90
    invoke-static {p4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, LP6/g1;->b:Landroid/widget/SeekBar;

    .line 98
    .line 99
    new-instance p2, LP6/g1$a;

    .line 100
    .line 101
    invoke-direct {p2, p0, p3}, LP6/g1$a;-><init>(LP6/g1;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, LP6/g1;->c:Landroid/widget/SeekBar;

    .line 108
    .line 109
    new-instance p2, LP6/g1$b;

    .line 110
    .line 111
    invoke-direct {p2, p0}, LP6/g1$b;-><init>(LP6/g1;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, LP6/g1;->a:LP6/A;

    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_1

    .line 124
    .line 125
    iget-object p1, p0, LP6/g1;->a:LP6/A;

    .line 126
    .line 127
    invoke-virtual {p1}, LP6/A;->show()V

    .line 128
    .line 129
    .line 130
    :cond_1
    return-void
.end method
