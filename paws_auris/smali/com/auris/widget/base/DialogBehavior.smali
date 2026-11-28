.class public Lcom/auris/widget/base/DialogBehavior;
.super Lׅ/ac;
.source "_"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lׅ/kg;
.implements Lׅ/o22;
.implements Lׅ/sm;
.implements Lׅ/sn1;
.implements Lׅ/ev1;
.implements Landroid/view/View$OnLayoutChangeListener;
.implements Lׅ/yb;


# instance fields
.field public C:Landroid/graphics/PointF;

.field public O:Lׅ/yn1;

.field public a:Landroid/os/Handler;

.field public b:Z

.field public c:Z

.field public d:Landroid/view/ViewGroup;

.field public e:I

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Ljava/lang/CharSequence;

.field public j:Ljava/lang/String;

.field public k:Z

.field public l:Z

.field public final m:Lׅ/wu;

.field public final n:Lׅ/wu;

.field public o:Z

.field public p:Lׅ/wm;

.field public q:Z

.field public О:Lׅ/vm;

.field public С:J

.field public final о:Lׅ/um;

.field public р:Z

.field public с:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/um;

    .line 6
    .line 7
    invoke-direct {v1, p1, p2, p3, p4}, Lׅ/um;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, v0}, Lׅ/ac;-><init>(Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    iput-boolean p2, p0, Lcom/auris/widget/base/DialogBehavior;->р:Z

    .line 15
    .line 16
    const/16 p2, 0x3e8

    .line 17
    .line 18
    iput p2, p0, Lcom/auris/widget/base/DialogBehavior;->e:I

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    iput p2, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    iput-object p2, p0, Lcom/auris/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 25
    .line 26
    new-instance p2, Lׅ/wu;

    .line 27
    .line 28
    const/4 p3, 0x2

    .line 29
    invoke-direct {p2, p0, p3}, Lׅ/wu;-><init>(Lcom/auris/widget/base/DialogBehavior;I)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, Lcom/auris/widget/base/DialogBehavior;->m:Lׅ/wu;

    .line 33
    .line 34
    new-instance p2, Lׅ/wu;

    .line 35
    .line 36
    const/4 p3, 0x3

    .line 37
    invoke-direct {p2, p0, p3}, Lׅ/wu;-><init>(Lcom/auris/widget/base/DialogBehavior;I)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lcom/auris/widget/base/DialogBehavior;->n:Lׅ/wu;

    .line 41
    .line 42
    iput-object v1, p0, Lcom/auris/widget/base/DialogBehavior;->о:Lׅ/um;

    .line 43
    .line 44
    sget-object p2, Lׅ/wa1;->a:[I

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const/4 p3, 0x0

    .line 51
    invoke-virtual {p2, p3, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result p3

    .line 55
    iput-boolean p3, p0, Lcom/auris/widget/base/DialogBehavior;->o:Z

    .line 56
    .line 57
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 58
    .line 59
    .line 60
    const p2, 0x101021f

    .line 61
    .line 62
    .line 63
    invoke-static {p1, p2}, Lcom/auris/utils/AUtils;->t(Landroid/content/Context;I)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->l:Z

    .line 68
    .line 69
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_0

    .line 81
    .line 82
    const p2, 0x7f0d0138

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const p2, 0x7f0d0139

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    if-eqz p3, :cond_0

    .line 102
    .line 103
    new-instance p2, Lׅ/wu;

    .line 104
    .line 105
    const/4 p3, 0x0

    .line 106
    invoke-direct {p2, p0, p3}, Lׅ/wu;-><init>(Lcom/auris/widget/base/DialogBehavior;I)V

    .line 107
    .line 108
    .line 109
    const-wide/16 p3, 0x64

    .line 110
    .line 111
    invoke-virtual {p1, p2, p3, p4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 112
    .line 113
    .line 114
    :cond_0
    return-void
.end method

.method public static H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 9
    .line 10
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public static K(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const-class v0, Lcom/auris/widget/base/DialogBehavior;

    .line 18
    .line 19
    const v1, 0x7f0d0138

    .line 20
    .line 21
    .line 22
    invoke-static {v0, p0, v1}, Lׅ/qq0;->С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/auris/widget/base/DialogBehavior;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method


# virtual methods
.method public final C(Ljava/lang/String;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->К()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    if-eq v0, v3, :cond_4

    .line 14
    .line 15
    if-eq v0, v2, :cond_2

    .line 16
    .line 17
    const/4 v5, 0x3

    .line 18
    if-eq v0, v5, :cond_1

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    if-eq v0, v5, :cond_0

    .line 22
    .line 23
    goto :goto_4

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    if-eqz v0, :cond_3

    .line 35
    .line 36
    if-eq v0, v3, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_4
    const/4 v0, 0x0

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    const/4 v0, 0x1

    .line 52
    :goto_1
    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    iput-object v5, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 57
    .line 58
    :goto_2
    iget v5, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 59
    .line 60
    if-eqz v5, :cond_6

    .line 61
    .line 62
    if-eq v5, v3, :cond_6

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    invoke-virtual {v1}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iput-object v3, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 70
    .line 71
    :goto_3
    invoke-virtual {v1, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    iput v2, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 75
    .line 76
    iget-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 77
    .line 78
    if-eqz p1, :cond_8

    .line 79
    .line 80
    iget-object v6, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 81
    .line 82
    if-eqz v6, :cond_8

    .line 83
    .line 84
    if-eqz v0, :cond_7

    .line 85
    .line 86
    invoke-virtual {p0, v4}, Lcom/auris/widget/base/DialogBehavior;->р(Z)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    move-object v0, v6

    .line 91
    check-cast v0, Lׅ/do1;

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Lׅ/do1;->f(I)Z

    .line 94
    .line 95
    .line 96
    :cond_7
    const/4 v10, 0x0

    .line 97
    const/4 v11, 0x1

    .line 98
    const v7, 0x7f0d0156

    .line 99
    .line 100
    .line 101
    const/4 v8, 0x1

    .line 102
    const/4 v9, 0x0

    .line 103
    move-object v5, p0

    .line 104
    invoke-virtual/range {v5 .. v11}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 105
    .line 106
    .line 107
    :cond_8
    :goto_4
    return-void
.end method

.method public final F(IZZ)V
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 2
    .line 3
    if-eqz v1, :cond_d

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const v2, 0x7f0d0133

    .line 10
    .line 11
    .line 12
    if-eq p1, v2, :cond_1

    .line 13
    .line 14
    const v2, 0x7f0d015a

    .line 15
    .line 16
    .line 17
    if-eq p1, v2, :cond_1

    .line 18
    .line 19
    const v2, 0x7f0d0157

    .line 20
    .line 21
    .line 22
    if-eq p1, v2, :cond_1

    .line 23
    .line 24
    const v2, 0x7f0d0159

    .line 25
    .line 26
    .line 27
    if-ne p1, v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 33
    :goto_1
    const/4 v2, 0x4

    .line 34
    if-nez p2, :cond_5

    .line 35
    .line 36
    if-eqz p1, :cond_5

    .line 37
    .line 38
    iget p1, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 39
    .line 40
    if-eq p1, v0, :cond_3

    .line 41
    .line 42
    const/4 p2, 0x2

    .line 43
    if-eq p1, p2, :cond_3

    .line 44
    .line 45
    const/4 p2, 0x3

    .line 46
    if-eq p1, p2, :cond_3

    .line 47
    .line 48
    if-eq p1, v2, :cond_3

    .line 49
    .line 50
    :cond_2
    move-object v0, p0

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    iget-object p1, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 53
    .line 54
    instance-of p2, p1, Lׅ/cv;

    .line 55
    .line 56
    if-eqz p2, :cond_4

    .line 57
    .line 58
    check-cast p1, Lׅ/cv;

    .line 59
    .line 60
    invoke-interface {p1, p3}, Lׅ/cv;->canCollapseDialog(Z)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    :cond_4
    if-nez v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->p()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v6, 0x1

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    move-object v0, p0

    .line 75
    invoke-virtual/range {v0 .. v6}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :goto_2
    iget-boolean p1, v0, Lcom/auris/widget/base/DialogBehavior;->k:Z

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/DialogBehavior;->Р(Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    move-object v0, p0

    .line 86
    if-nez p2, :cond_6

    .line 87
    .line 88
    if-eqz p1, :cond_7

    .line 89
    .line 90
    :cond_6
    if-eqz p2, :cond_a

    .line 91
    .line 92
    if-eqz p1, :cond_a

    .line 93
    .line 94
    :cond_7
    iget p1, v0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 95
    .line 96
    if-eq p1, v2, :cond_8

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_8
    iget-object p1, v0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 100
    .line 101
    if-nez p1, :cond_9

    .line 102
    .line 103
    new-instance p1, Landroid/os/Handler;

    .line 104
    .line 105
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 110
    .line 111
    .line 112
    iput-object p1, v0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 113
    .line 114
    :cond_9
    const/4 p2, 0x0

    .line 115
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget p2, v0, Lcom/auris/widget/base/DialogBehavior;->e:I

    .line 119
    .line 120
    int-to-long p2, p2

    .line 121
    iget-object v1, v0, Lcom/auris/widget/base/DialogBehavior;->n:Lׅ/wu;

    .line 122
    .line 123
    invoke-virtual {p1, v1, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_a
    if-eqz p2, :cond_c

    .line 128
    .line 129
    iget-object p1, v0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 130
    .line 131
    if-nez p1, :cond_b

    .line 132
    .line 133
    new-instance p1, Landroid/os/Handler;

    .line 134
    .line 135
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 140
    .line 141
    .line 142
    iput-object p1, v0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 143
    .line 144
    :cond_b
    new-instance p2, Lׅ/wu;

    .line 145
    .line 146
    const/4 p3, 0x1

    .line 147
    invoke-direct {p2, p0, p3}, Lׅ/wu;-><init>(Lcom/auris/widget/base/DialogBehavior;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 151
    .line 152
    .line 153
    :cond_c
    :goto_3
    return-void

    .line 154
    :cond_d
    move-object v0, p0

    .line 155
    new-instance p1, Ljava/lang/RuntimeException;

    .line 156
    .line 157
    new-instance p2, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    const-string p3, "no scene for dialogFrame="

    .line 160
    .line 161
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget-object p3, v0, Lcom/auris/widget/base/DialogBehavior;->d:Landroid/view/ViewGroup;

    .line 165
    .line 166
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p1
.end method

.method public final M0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final O(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->b:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->b:Z

    .line 6
    .line 7
    iget p1, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/DialogBehavior;->о(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final P()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/cv;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/cv;

    .line 8
    .line 9
    invoke-interface {v0}, Lׅ/cv;->onDialogGotLayout()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->h:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    :cond_1
    :goto_0
    move-object v1, p0

    .line 17
    goto :goto_2

    .line 18
    :cond_2
    iget-object v2, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 19
    .line 20
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 21
    .line 22
    if-eqz v0, :cond_8

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    if-eq v0, v1, :cond_8

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    const/4 v4, 0x0

    .line 29
    if-eq v0, v3, :cond_7

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v5, 0x4

    .line 33
    if-eq v0, v3, :cond_4

    .line 34
    .line 35
    if-eq v0, v5, :cond_4

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    if-eq v0, v1, :cond_3

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    invoke-virtual {p0, v4}, Lcom/auris/widget/base/DialogBehavior;->Р(Z)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_4
    if-ne v0, v5, :cond_5

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_5
    const/4 v1, 0x0

    .line 49
    :goto_1
    if-eqz v2, :cond_6

    .line 50
    .line 51
    invoke-virtual {p0, v4}, Lcom/auris/widget/base/DialogBehavior;->р(Z)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    check-cast v2, Lׅ/do1;

    .line 56
    .line 57
    invoke-virtual {v2, v0}, Lׅ/do1;->f(I)Z

    .line 58
    .line 59
    .line 60
    :cond_6
    invoke-virtual {p0, v4, v1}, Lcom/auris/widget/base/DialogBehavior;->с(ZZ)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_7
    if-eqz v2, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, v4}, Lcom/auris/widget/base/DialogBehavior;->р(Z)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    move-object v1, v2

    .line 71
    check-cast v1, Lׅ/do1;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, Lׅ/do1;->f(I)Z

    .line 74
    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v7, 0x1

    .line 78
    const v3, 0x7f0d0156

    .line 79
    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    const/4 v5, 0x0

    .line 83
    move-object v1, p0

    .line 84
    invoke-virtual/range {v1 .. v7}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 85
    .line 86
    .line 87
    :goto_2
    return-void

    .line 88
    :cond_8
    move-object v1, p0

    .line 89
    iget-boolean v0, v1, Lcom/auris/widget/base/DialogBehavior;->р:Z

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Lcom/auris/widget/base/DialogBehavior;->о(Z)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final Q0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/wm;->Н()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0, v0}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 12
    .line 13
    .line 14
    return v0
.end method

.method public final synthetic T(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final Z0()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->d:Landroid/view/ViewGroup;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/widget/base/DialogBehavior;->о:Lׅ/um;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v2, v1, Lׅ/um;->В:I

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-ne v2, v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget v1, v1, Lׅ/um;->В:I

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    if-ne v1, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public final a0(I)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/DialogBehavior;->р(Z)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public final b0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gtz p5, :cond_0

    .line 3
    .line 4
    const/4 p4, 0x0

    .line 5
    :cond_0
    iput p5, p0, Lcom/auris/widget/base/DialogBehavior;->e:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->К()V

    .line 8
    .line 9
    .line 10
    iget p5, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz p5, :cond_3

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-eq p5, v2, :cond_3

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-eq p5, v3, :cond_2

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq p5, v3, :cond_4

    .line 23
    .line 24
    const/4 v3, 0x4

    .line 25
    if-eq p5, v3, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p5, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 29
    .line 30
    if-eqz p5, :cond_4

    .line 31
    .line 32
    invoke-virtual {p5, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p0, v0}, Lcom/auris/widget/base/DialogBehavior;->O(Z)V

    .line 37
    .line 38
    .line 39
    :cond_3
    const/4 v2, 0x0

    .line 40
    :cond_4
    :goto_0
    iget-object p5, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 41
    .line 42
    const v3, 0x7f0d05e6

    .line 43
    .line 44
    .line 45
    invoke-virtual {p5, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p5

    .line 49
    check-cast p5, Lcom/auris/widget/base/FastLayout;

    .line 50
    .line 51
    const v3, 0x7f0d05e8

    .line 52
    .line 53
    .line 54
    invoke-virtual {p5, v3}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lcom/auris/widget/base/TextView;

    .line 59
    .line 60
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 65
    .line 66
    .line 67
    const v4, 0x7f0d05e9

    .line 68
    .line 69
    .line 70
    invoke-virtual {p5, v4}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Lcom/auris/widget/base/TextView;

    .line 75
    .line 76
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 81
    .line 82
    .line 83
    const v5, 0x7f0d05ea

    .line 84
    .line 85
    .line 86
    invoke-virtual {p5, v5}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, Lcom/auris/widget/base/TextView;

    .line 91
    .line 92
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 97
    .line 98
    .line 99
    if-eqz p1, :cond_5

    .line 100
    .line 101
    const v6, 0x7f0d05e7

    .line 102
    .line 103
    .line 104
    invoke-virtual {p5, v6}, Lcom/auris/widget/base/FastLayout;->k1(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object p5

    .line 108
    check-cast p5, Lcom/auris/widget/base/FastTextView;

    .line 109
    .line 110
    invoke-virtual {p5, p1}, Lcom/auris/widget/base/FastTextView;->E(I)V

    .line 111
    .line 112
    .line 113
    :cond_5
    const/16 p1, 0x8

    .line 114
    .line 115
    if-eqz p2, :cond_6

    .line 116
    .line 117
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 118
    .line 119
    .line 120
    move-result p5

    .line 121
    if-eqz p5, :cond_6

    .line 122
    .line 123
    if-eqz p3, :cond_6

    .line 124
    .line 125
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 126
    .line 127
    .line 128
    move-result p5

    .line 129
    if-eqz p5, :cond_6

    .line 130
    .line 131
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, p1}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_6
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, p1}, Landroid/view/View;->setVisibility(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4, p1}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    :goto_1
    invoke-virtual {p0, v2, p4}, Lcom/auris/widget/base/DialogBehavior;->с(ZZ)V

    .line 169
    .line 170
    .line 171
    return-void
.end method

.method public final d(ZZ)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/DialogBehavior;->l0(Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v2, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 30
    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    :cond_2
    move v5, p1

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lcom/auris/widget/base/DialogBehavior;->р(Z)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    move-object v1, v2

    .line 41
    check-cast v1, Lׅ/do1;

    .line 42
    .line 43
    iget v1, v1, Lׅ/do1;->X:I

    .line 44
    .line 45
    if-ne v3, v1, :cond_4

    .line 46
    .line 47
    :goto_0
    return-void

    .line 48
    :cond_4
    const/high16 v1, -0x80000000

    .line 49
    .line 50
    if-eq v3, v1, :cond_6

    .line 51
    .line 52
    :try_start_0
    iget-object v1, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 53
    .line 54
    const-string v4, "input_method"

    .line 55
    .line 56
    invoke-virtual {v1, v4}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 61
    .line 62
    if-eqz v1, :cond_5

    .line 63
    .line 64
    iget-object v4, p0, Lcom/auris/widget/base/DialogBehavior;->d:Landroid/view/ViewGroup;

    .line 65
    .line 66
    if-eqz v4, :cond_5

    .line 67
    .line 68
    invoke-virtual {v4}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v1, v4, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    const-string v1, "DialogHelper"

    .line 78
    .line 79
    const-string v4, ""

    .line 80
    .line 81
    invoke-static {v1, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_1
    const/4 v4, 0x1

    .line 85
    const/4 v6, 0x1

    .line 86
    move-object v1, p0

    .line 87
    move v5, p1

    .line 88
    move v7, p2

    .line 89
    invoke-virtual/range {v1 .. v7}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    move v5, p1

    .line 94
    invoke-virtual {p0, v5}, Lcom/auris/widget/base/DialogBehavior;->Р(Z)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :goto_2
    invoke-virtual {p0, v5}, Lcom/auris/widget/base/DialogBehavior;->Р(Z)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_7
    move v5, p1

    .line 103
    invoke-virtual {p0, v5}, Lcom/auris/widget/base/DialogBehavior;->Р(Z)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final synthetic g0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final i(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->k:Z

    .line 2
    .line 3
    return-void
.end method

.method public final l0(Z)Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    if-eq v0, v2, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x5

    .line 18
    if-eq v0, p1, :cond_5

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    check-cast v0, Lׅ/do1;

    .line 29
    .line 30
    iget v2, v0, Lׅ/do1;->X:I

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    const v3, 0x7f0d0133

    .line 35
    .line 36
    .line 37
    if-eq v2, v3, :cond_2

    .line 38
    .line 39
    const v3, 0x7f0d015a

    .line 40
    .line 41
    .line 42
    if-eq v2, v3, :cond_2

    .line 43
    .line 44
    const v3, 0x7f0d0157

    .line 45
    .line 46
    .line 47
    if-eq v2, v3, :cond_2

    .line 48
    .line 49
    const v3, 0x7f0d0159

    .line 50
    .line 51
    .line 52
    if-ne v2, v3, :cond_3

    .line 53
    .line 54
    :cond_2
    iget-boolean v0, v0, Lׅ/do1;->a:Z

    .line 55
    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 60
    .line 61
    instance-of v2, v0, Lׅ/cv;

    .line 62
    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    check-cast v0, Lׅ/cv;

    .line 66
    .line 67
    invoke-interface {v0, p1}, Lׅ/cv;->canCollapseDialog(Z)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    return p1

    .line 72
    :cond_4
    return v1

    .line 73
    :cond_5
    :goto_0
    const/4 p1, 0x0

    .line 74
    return p1
.end method

.method public final o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/auris/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->P()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->q:Z

    .line 2
    .line 3
    if-nez p1, :cond_6

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->q:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0}, Lׅ/o2;->В(Landroid/content/Context;)Lׅ/o2;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Lׅ/o2;->B()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-boolean v2, p0, Lcom/auris/widget/base/DialogBehavior;->l:Z

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v0, v2, v2}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/view/ViewGroup;

    .line 36
    .line 37
    new-instance v3, Lׅ/bv;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-direct {v3, p0, v4}, Lׅ/bv;-><init>(Lcom/auris/widget/base/DialogBehavior;Landroid/view/Window$Callback;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v3}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    .line 47
    .line 48
    .line 49
    const v1, 0x7f0d05e4

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Landroid/view/ViewGroup;

    .line 57
    .line 58
    instance-of v3, v1, Lׅ/zz0;

    .line 59
    .line 60
    if-nez v3, :cond_2

    .line 61
    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v2, "bad dialog_frame, OnInterceptTouchListenerSupport required dialogFrame="

    .line 65
    .line 66
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v1, Ljava/lang/Exception;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v2, "DialogHelper"

    .line 82
    .line 83
    invoke-static {v2, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_2
    invoke-virtual {v1, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 91
    .line 92
    .line 93
    iput-object v1, p0, Lcom/auris/widget/base/DialogBehavior;->d:Landroid/view/ViewGroup;

    .line 94
    .line 95
    invoke-static {v1}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    iput-object v3, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 100
    .line 101
    if-nez v3, :cond_3

    .line 102
    .line 103
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_3
    const v0, 0x7f0d03d1

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/auris/widget/base/Shim;

    .line 115
    .line 116
    iput-object p0, v0, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 117
    .line 118
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->о:Lׅ/um;

    .line 119
    .line 120
    iget v4, v0, Lׅ/um;->В:I

    .line 121
    .line 122
    if-eqz v4, :cond_4

    .line 123
    .line 124
    new-instance v4, Lׅ/vm;

    .line 125
    .line 126
    invoke-direct {v4, p0, v1, p0, v0}, Lׅ/vm;-><init>(Lׅ/sm;Landroid/view/View;Lׅ/sn1;Lׅ/um;)V

    .line 127
    .line 128
    .line 129
    iput-object v4, p0, Lcom/auris/widget/base/DialogBehavior;->О:Lׅ/vm;

    .line 130
    .line 131
    new-instance v0, Lׅ/wm;

    .line 132
    .line 133
    invoke-direct {v0, p0, v1, v4}, Lׅ/wm;-><init>(Lׅ/o22;Landroid/view/View;Lׅ/vm;)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 137
    .line 138
    iput-object v3, v4, Lׅ/vm;->A:Lׅ/yn1;

    .line 139
    .line 140
    move-object v0, v1

    .line 141
    check-cast v0, Lׅ/zz0;

    .line 142
    .line 143
    new-instance v3, Lׅ/c5;

    .line 144
    .line 145
    const/16 v4, 0x17

    .line 146
    .line 147
    invoke-direct {v3, v4, p0}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 151
    .line 152
    iput-object v3, v0, Lcom/auris/widget/base/FastLayout;->О:Lׅ/a01;

    .line 153
    .line 154
    new-instance v0, Lׅ/we;

    .line 155
    .line 156
    const/4 v3, 0x1

    .line 157
    invoke-direct {v0, v3, p0}, Lׅ/we;-><init>(ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 161
    .line 162
    .line 163
    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_5

    .line 168
    .line 169
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    iput-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->P()V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_5
    invoke-virtual {v2, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 182
    .line 183
    .line 184
    :goto_0
    invoke-virtual {p0, p0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 185
    .line 186
    .line 187
    :cond_6
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final p()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_0
    const v0, 0x7f0d0158

    .line 20
    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    const v0, 0x7f0d0156

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :cond_2
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->b:Z

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    const v0, 0x7f0d0155

    .line 32
    .line 33
    .line 34
    return v0

    .line 35
    :cond_3
    const v0, 0x7f0d0154

    .line 36
    .line 37
    .line 38
    return v0
.end method

.method public final r0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/cv;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/cv;

    .line 8
    .line 9
    invoke-interface {v0}, Lׅ/cv;->onBackButtonIntercepted()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 15
    .line 16
    .line 17
    return v1
.end method

.method public final u()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    return v1
.end method

.method public final x(Lׅ/yn1;IZZZZ)V
    .locals 0

    .line 1
    iput-boolean p4, p0, Lcom/auris/widget/base/DialogBehavior;->k:Z

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    if-nez p6, :cond_1

    .line 5
    .line 6
    check-cast p1, Lׅ/do1;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lׅ/do1;->f(I)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-virtual {p0, p2, p4, p1}, Lcom/auris/widget/base/DialogBehavior;->F(IZZ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    iget-object p6, p0, Lcom/auris/widget/base/DialogBehavior;->о:Lׅ/um;

    .line 22
    .line 23
    if-eqz p5, :cond_2

    .line 24
    .line 25
    iget p5, p6, Lׅ/um;->Х:F

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget p5, p6, Lׅ/um;->х:F

    .line 29
    .line 30
    :goto_0
    if-eqz p3, :cond_3

    .line 31
    .line 32
    move-object p3, p0

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    const/4 p3, 0x0

    .line 35
    :goto_1
    check-cast p1, Lׅ/do1;

    .line 36
    .line 37
    invoke-virtual {p1, p2, p5, p4, p3}, Lׅ/do1;->X(IFZLׅ/sn1;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final y(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->p:Lׅ/wm;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lׅ/wm;->H(Landroid/view/MotionEvent;)V

    .line 7
    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v1, v1}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final К()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auris/widget/base/DialogBehavior;->m:Lׅ/wu;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public final О(ILjava/lang/String;Lcom/auris/widget/app/AlertDialogActivity;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 2
    .line 3
    const v1, 0x7f0d0490

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auris/widget/base/FastTextView;->E(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    const/4 p3, 0x1

    .line 22
    const/4 v1, 0x0

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    :goto_1
    const p2, 0x7f0d0156

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    instance-of v2, p2, Lׅ/zn1;

    .line 39
    .line 40
    if-nez v2, :cond_3

    .line 41
    .line 42
    new-instance v4, Lׅ/zn1;

    .line 43
    .line 44
    invoke-direct {v4, v0, p3}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Lׅ/yu0;->Р(Landroid/view/View;)Lׅ/yn1;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    const/4 v10, 0x0

    .line 54
    move-object v3, p2

    .line 55
    check-cast v3, Lׅ/do1;

    .line 56
    .line 57
    const v5, 0x7f0d0156

    .line 58
    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-virtual/range {v3 .. v10}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 69
    .line 70
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_3
    move-object v4, p2

    .line 75
    check-cast v4, Lׅ/zn1;

    .line 76
    .line 77
    :goto_2
    if-eqz p1, :cond_4

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    const/16 v1, 0x8

    .line 81
    .line 82
    :goto_3
    invoke-virtual {v4, v1}, Lׅ/zn1;->А(I)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final Р(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x5

    .line 2
    iput v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 5
    .line 6
    instance-of v1, v0, Lׅ/cv;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Lׅ/cv;

    .line 12
    .line 13
    invoke-interface {v1, p1}, Lׅ/cv;->onDialogCollapsed(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 17
    .line 18
    .line 19
    iget-boolean p1, p0, Lcom/auris/widget/base/DialogBehavior;->l:Z

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {v0, p1, p1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final С(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    const/4 v4, 0x0

    .line 8
    const/16 v6, 0x3e8

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v5, 0x1

    .line 12
    move-object v1, p0

    .line 13
    invoke-virtual/range {v1 .. v6}, Lcom/auris/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final о(Z)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->К()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->h:Z

    .line 6
    .line 7
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    iget-object v3, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eq v0, v2, :cond_2

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    if-eq v0, v2, :cond_1

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    if-eq v0, v2, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {v3, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    iput-object v4, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iget-object v0, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iput-object v4, p0, Lcom/auris/widget/base/DialogBehavior;->i:Ljava/lang/CharSequence;

    .line 52
    .line 53
    :cond_3
    :goto_0
    iput v1, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 54
    .line 55
    iget-object v6, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 56
    .line 57
    if-eqz v6, :cond_4

    .line 58
    .line 59
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/auris/widget/base/DialogBehavior;->p()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    const/4 v8, 0x1

    .line 70
    move-object v5, p0

    .line 71
    move v11, p1

    .line 72
    invoke-virtual/range {v5 .. v11}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_4
    move-object v5, p0

    .line 77
    move v11, p1

    .line 78
    iput-boolean v11, v5, Lcom/auris/widget/base/DialogBehavior;->р:Z

    .line 79
    .line 80
    return-void
.end method

.method public final р(Z)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/high16 p1, -0x80000000

    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->o:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const p1, 0x7f0d0159

    .line 28
    .line 29
    .line 30
    return p1

    .line 31
    :cond_2
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->o:Z

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    const p1, 0x7f0d0157

    .line 39
    .line 40
    .line 41
    return p1

    .line 42
    :cond_4
    iget-boolean v0, p0, Lcom/auris/widget/base/DialogBehavior;->o:Z

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    if-eqz p1, :cond_5

    .line 47
    .line 48
    :goto_0
    const p1, 0x7f0d015a

    .line 49
    .line 50
    .line 51
    return p1

    .line 52
    :cond_5
    const/4 p1, 0x0

    .line 53
    return p1
.end method

.method public final с(ZZ)V
    .locals 9

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    const/4 p2, 0x4

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, 0x3

    .line 7
    :goto_0
    iput p2, p0, Lcom/auris/widget/base/DialogBehavior;->f:I

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/auris/widget/base/DialogBehavior;->g:Z

    .line 10
    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    if-ne p2, v0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 18
    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    new-instance p1, Landroid/os/Handler;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 31
    .line 32
    :cond_1
    const/4 p2, 0x0

    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget p2, p0, Lcom/auris/widget/base/DialogBehavior;->e:I

    .line 37
    .line 38
    int-to-long v0, p2

    .line 39
    iget-object p2, p0, Lcom/auris/widget/base/DialogBehavior;->n:Lׅ/wu;

    .line 40
    .line 41
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    iget-object v3, p0, Lcom/auris/widget/base/DialogBehavior;->O:Lׅ/yn1;

    .line 46
    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x1

    .line 51
    const v4, 0x7f0d0158

    .line 52
    .line 53
    .line 54
    const/4 v5, 0x1

    .line 55
    const/4 v6, 0x0

    .line 56
    move-object v2, p0

    .line 57
    invoke-virtual/range {v2 .. v8}, Lcom/auris/widget/base/DialogBehavior;->x(Lׅ/yn1;IZZZZ)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method
