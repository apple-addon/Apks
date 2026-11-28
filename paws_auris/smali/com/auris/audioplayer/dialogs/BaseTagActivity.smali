.class public abstract Lcom/auris/audioplayer/dialogs/BaseTagActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"


# instance fields
.field public f:Ljava/lang/String;

.field public g:I

.field public h:J

.field public i:Z

.field public j:Lcom/auris/audioplayer/scanner/TagAndMeta;

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final K()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->i:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v1, p0, Lcom/auris/audioplayer/common/BaseActivity;->o:Lcom/auris/widget/StateBus;

    .line 10
    .line 11
    const v2, 0x7f0d00a2

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lׅ/z22;

    .line 19
    .line 20
    invoke-static {v0}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, v2, Lׅ/ac;->B:Landroid/app/Activity;

    .line 32
    .line 33
    const v4, 0x7f08030c

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2}, Lcom/auris/widget/base/DialogBehavior;->К()V

    .line 41
    .line 42
    .line 43
    iput-object v3, v2, Lcom/auris/widget/base/DialogBehavior;->j:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v2, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 46
    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    new-instance v3, Landroid/os/Handler;

    .line 50
    .line 51
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 56
    .line 57
    .line 58
    iput-object v3, v2, Lcom/auris/widget/base/DialogBehavior;->a:Landroid/os/Handler;

    .line 59
    .line 60
    :cond_2
    iget-object v2, v2, Lcom/auris/widget/base/DialogBehavior;->m:Lׅ/wu;

    .line 61
    .line 62
    const/16 v4, 0xfa

    .line 63
    .line 64
    int-to-long v4, v4

    .line 65
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 66
    .line 67
    .line 68
    :goto_0
    new-instance v2, Lׅ/te;

    .line 69
    .line 70
    invoke-direct {v2, p0, v0, v1}, Lׅ/te;-><init>(Lcom/auris/audioplayer/dialogs/BaseTagActivity;Ljava/lang/String;Lׅ/z22;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-boolean p1, p0, Lcom/auris/audioplayer/BaseDialogActivity;->d:Z

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const-string p1, "debug path"

    .line 17
    .line 18
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 19
    .line 20
    iput v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-wide/16 v1, 0x0

    .line 32
    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    const-string v3, "obj"

    .line 36
    .line 37
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    instance-of v4, p1, Landroid/os/Bundle;

    .line 42
    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    check-cast p1, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_2
    instance-of v3, p1, Lcom/auris/widget/player/data/IdAndPath;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    check-cast p1, Lcom/auris/widget/player/data/IdAndPath;

    .line 56
    .line 57
    iget-wide v3, p1, Lcom/auris/widget/player/data/IdAndPath;->B:J

    .line 58
    .line 59
    iget-object p1, p1, Lcom/auris/widget/player/data/IdAndPath;->A:Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    instance-of v3, p1, Ljava/lang/CharSequence;

    .line 63
    .line 64
    if-eqz v3, :cond_4

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    :goto_0
    move-wide v3, v1

    .line 71
    goto :goto_1

    .line 72
    :cond_4
    const/4 p1, 0x0

    .line 73
    goto :goto_0

    .line 74
    :goto_1
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_5
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 85
    .line 86
    iput-wide v3, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 87
    .line 88
    invoke-static {p0, p1}, Lׅ/u31;->l(Landroid/content/Context;Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 93
    .line 94
    const/4 v3, -0x1

    .line 95
    if-ne p1, v3, :cond_7

    .line 96
    .line 97
    iget-wide v3, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->h:J

    .line 98
    .line 99
    cmp-long p1, v3, v1

    .line 100
    .line 101
    if-eqz p1, :cond_6

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v0, "onCreate unknown type="

    .line 107
    .line 108
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string v0, "BaseTagActivity"

    .line 121
    .line 122
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_7
    :goto_2
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-boolean v0, p1, Lcom/auris/widget/base/DialogBehavior;->h:Z

    .line 134
    .line 135
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->j:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->j:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->i:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->K()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public y(Lcom/auris/audioplayer/scanner/TagAndMeta;JLׅ/z22;Ljava/lang/String;Lׅ/ue;Lׅ/ft0;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p4

    move-object/from16 v1, p7

    .line 1
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    .line 2
    const-string v3, "RestLibrary"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Lׅ/mg1;

    if-eqz v9, :cond_40

    .line 3
    iget-object v2, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->j:Lcom/auris/audioplayer/scanner/TagAndMeta;

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v2}, Lcom/auris/audioplayer/scanner/TagAndMeta;->close()V

    .line 5
    :cond_0
    iput-object v7, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->j:Lcom/auris/audioplayer/scanner/TagAndMeta;

    const v2, 0x7f0d024b

    .line 6
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    .line 7
    const-string v10, ""

    const/4 v11, 0x1

    const/4 v12, 0x0

    const/16 v3, 0x8

    if-eqz v2, :cond_9

    .line 8
    iget-object v4, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->f:Ljava/lang/String;

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_1
    move-object v4, v10

    :goto_0
    const v5, 0x7f0d0633

    .line 9
    invoke-virtual {v0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/ImageView;

    .line 10
    iget v6, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    invoke-static {v6}, Lׅ/u31;->g(I)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 11
    new-instance v1, Landroid/text/SpannableStringBuilder;

    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    const v6, 0x7f080925

    .line 12
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 13
    invoke-static {v4}, Lׅ/u31;->с(Ljava/lang/String;)Z

    move-result v6

    const-string v13, "\n"

    if-eqz v6, :cond_2

    goto :goto_1

    .line 14
    :cond_2
    invoke-virtual {v1, v13}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v6

    invoke-virtual {v6, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 15
    :goto_1
    invoke-static/range {p5 .. p5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 16
    invoke-virtual {v1, v13}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 17
    new-instance v4, Landroid/text/style/StyleSpan;

    invoke-direct {v4, v11}, Landroid/text/style/StyleSpan;-><init>(I)V

    move-object/from16 v6, p5

    invoke-static {v1, v6, v4}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 18
    :cond_3
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz v5, :cond_9

    .line 19
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    goto/16 :goto_3

    .line 20
    :cond_4
    invoke-static {v4}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_8

    if-eqz v1, :cond_8

    iget-object v6, v1, Lׅ/ft0;->A:Ljava/lang/Object;

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_8

    const v6, 0x7f0d067a

    .line 21
    invoke-virtual {v0, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 22
    invoke-virtual {v6, v11}, Landroid/view/View;->setClickable(Z)V

    .line 23
    invoke-virtual {v6, v11}, Landroid/view/View;->setFocusable(Z)V

    .line 24
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    :cond_5
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 26
    new-instance v6, Landroid/text/SpannableStringBuilder;

    invoke-direct {v6}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 27
    iget-object v13, v1, Lׅ/ft0;->A:Ljava/lang/Object;

    check-cast v13, Ljava/lang/CharSequence;

    new-instance v14, Landroid/text/style/StyleSpan;

    invoke-direct {v14, v11}, Landroid/text/style/StyleSpan;-><init>(I)V

    invoke-static {v6, v13, v14}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 28
    new-instance v13, Landroid/os/Bundle;

    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 29
    const-string v14, "APP"

    const-string v15, "1"

    invoke-virtual {v13, v14, v15}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    new-instance v14, Lׅ/m02;

    invoke-direct {v14, v13}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    invoke-virtual {v6}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v13

    const/16 v15, 0x21

    invoke-virtual {v6, v14, v12, v13, v15}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    const/16 v13, 0xa

    .line 31
    invoke-virtual {v6, v13}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 32
    iget-object v13, v1, Lׅ/ft0;->x:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    if-eqz v13, :cond_6

    goto :goto_2

    .line 33
    :cond_6
    invoke-static {v4}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 34
    :goto_2
    new-instance v14, Landroid/os/Bundle;

    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 35
    invoke-static {v13}, Lׅ/uh;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    .line 36
    invoke-static {v13}, Lׅ/uh;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 37
    const-string v11, "name"

    invoke-virtual {v14, v11, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    invoke-virtual {v9}, Lׅ/mg1;->getFoldersHier()Lׅ/cg1;

    move-result-object v4

    invoke-virtual {v4}, Lׅ/ge;->A0()Landroid/net/Uri;

    move-result-object v4

    const-string v11, "uri"

    invoke-virtual {v14, v11, v4}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 39
    new-instance v4, Lׅ/m02;

    invoke-direct {v4, v14}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    invoke-static {v6, v15, v4}, Lcom/auris/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 40
    invoke-virtual {v6, v13}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 41
    invoke-virtual {v2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz v5, :cond_9

    .line 42
    iget-object v1, v1, Lׅ/ft0;->X:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_7

    .line 43
    invoke-virtual {v5, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 44
    invoke-virtual {v5, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_3

    .line 45
    :cond_7
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_3

    .line 46
    :cond_8
    invoke-virtual {v0, v2, v4}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->у(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz v5, :cond_9

    .line 47
    invoke-virtual {v5, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 48
    :cond_9
    :goto_3
    iget v1, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    invoke-static {v1}, Lׅ/u31;->g(I)Z

    move-result v1

    const v2, 0x7f0d024d

    .line 49
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_a

    .line 50
    iget-object v4, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_a
    const v2, 0x7f0d0256

    .line 51
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const v4, 0x7f0d025a

    .line 52
    invoke-virtual {v0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Landroid/widget/TextView;

    const v4, 0x7f0d0258

    .line 53
    invoke-virtual {v0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    move-object v13, v4

    check-cast v13, Landroid/widget/TextView;

    const v4, 0x7f0d0260

    .line 54
    invoke-virtual {v0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    move-object v14, v4

    check-cast v14, Landroid/widget/TextView;

    const v4, 0x7f0d025f

    .line 55
    invoke-virtual {v0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v4

    const v5, 0x7f0d0252

    .line 56
    invoke-virtual {v0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v5

    move-object v15, v5

    check-cast v15, Landroid/widget/TextView;

    const v5, 0x7f0d024e

    .line 57
    invoke-virtual {v0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    const v6, 0x7f0d0625

    .line 58
    invoke-virtual {v0, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    const v12, 0x7f0d0624

    .line 59
    invoke-virtual {v0, v12}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v12

    if-nez v1, :cond_13

    .line 60
    iget v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->track:I

    if-lez v1, :cond_c

    .line 61
    rem-int/lit16 v1, v1, 0x3e8

    if-lez v1, :cond_b

    .line 62
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    :cond_b
    iget v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->track:I

    div-int/lit16 v1, v1, 0x3e8

    goto :goto_4

    :cond_c
    const/4 v1, 0x0

    :goto_4
    if-eqz v6, :cond_e

    if-eqz v12, :cond_e

    if-eqz v1, :cond_d

    .line 64
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_5

    .line 65
    :cond_d
    invoke-virtual {v6, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_e
    :goto_5
    if-eqz v2, :cond_f

    .line 66
    iget-object v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 67
    sget-object v3, Lׅ/b40;->X0:Lׅ/dv1;

    .line 68
    iget-object v3, v3, Lׅ/fy1;->А:Ljava/lang/String;

    .line 69
    sget-object v4, Lׅ/b40;->Z0:Lׅ/dv1;

    .line 70
    iget-object v5, v4, Lׅ/fy1;->А:Ljava/lang/String;

    .line 71
    invoke-virtual {v9}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    move-result-object v4

    invoke-virtual {v4}, Lׅ/ge;->A0()Landroid/net/Uri;

    move-result-object v6

    const/4 v4, 0x0

    .line 72
    invoke-virtual/range {v0 .. v6}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->Н(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V

    :cond_f
    if-eqz v11, :cond_10

    .line 73
    iget-object v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 74
    sget-object v0, Lׅ/b40;->X0:Lׅ/dv1;

    .line 75
    iget-object v3, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 76
    sget-object v0, Lׅ/b40;->Z0:Lׅ/dv1;

    .line 77
    iget-object v5, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 78
    invoke-virtual {v9}, Lׅ/mg1;->getAlbumArtists()Lׅ/le1;

    move-result-object v0

    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    move-result-object v6

    const/4 v4, 0x0

    move-object/from16 v0, p0

    move-object v2, v11

    .line 79
    invoke-virtual/range {v0 .. v6}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->Н(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V

    goto :goto_6

    :cond_10
    move-object/from16 v0, p0

    :goto_6
    if-eqz v13, :cond_11

    .line 80
    iget-object v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    invoke-virtual {v0, v13, v1}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->у(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v13, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_11
    if-eqz v14, :cond_12

    .line 81
    iget-object v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 82
    sget-object v2, Lׅ/b40;->Y0:Lׅ/dv1;

    .line 83
    iget-object v3, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 84
    invoke-virtual {v9}, Lׅ/mg1;->getComposers()Lׅ/hf1;

    move-result-object v2

    invoke-virtual {v2}, Lׅ/ge;->A0()Landroid/net/Uri;

    move-result-object v6

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v2, v14

    .line 85
    invoke-virtual/range {v0 .. v6}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->Н(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V

    .line 86
    :cond_12
    iget v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->year:I

    if-lez v1, :cond_18

    .line 87
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v15, v1}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->у(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v15, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_7

    :cond_13
    move-object v1, v11

    move-object v11, v14

    if-eqz v2, :cond_14

    .line 88
    iget-object v14, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    invoke-virtual {v0, v2, v14}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->у(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v14

    invoke-virtual {v2, v14}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    :cond_14
    invoke-virtual {v13, v3}, Landroid/view/View;->setVisibility(I)V

    .line 90
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    if-eqz v11, :cond_15

    .line 91
    invoke-virtual {v11, v3}, Landroid/view/View;->setVisibility(I)V

    .line 92
    :cond_15
    invoke-virtual {v15, v3}, Landroid/view/View;->setVisibility(I)V

    .line 93
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    if-eqz v6, :cond_16

    .line 94
    invoke-virtual {v6, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_16
    const v1, 0x7f0d0257

    .line 95
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    const v1, 0x7f0d0259

    .line 96
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    const v1, 0x7f0d0250

    .line 97
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    if-eqz v4, :cond_17

    .line 98
    invoke-virtual {v4, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_17
    const v1, 0x7f0d024f

    .line 99
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    if-eqz v12, :cond_18

    .line 100
    invoke-virtual {v12, v3}, Landroid/view/View;->setVisibility(I)V

    :cond_18
    :goto_7
    const v1, 0x7f0d0253

    .line 101
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_19

    .line 102
    iget-object v1, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 103
    sget-object v3, Lׅ/b40;->W0:Lׅ/dv1;

    .line 104
    iget-object v3, v3, Lׅ/fy1;->А:Ljava/lang/String;

    .line 105
    invoke-virtual {v9}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    move-result-object v4

    invoke-virtual {v4}, Lׅ/ge;->A0()Landroid/net/Uri;

    move-result-object v6

    .line 106
    const-string v4, ";\u001f//"

    const/4 v5, 0x0

    invoke-virtual/range {v0 .. v6}, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->Н(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V

    :cond_19
    const v1, 0x7f0d0264

    .line 107
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_1b

    .line 108
    iget-object v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    if-nez v2, :cond_1a

    goto :goto_8

    :cond_1a
    move-object v10, v2

    :goto_8
    invoke-virtual {v1, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1b
    const v1, 0x7f0d025b

    .line 109
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v2, 0x7f0d0626

    .line 110
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    .line 111
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v4, 0x2

    const/16 v5, 0xa0

    .line 112
    const-string v6, ", "

    if-eqz v1, :cond_35

    iget v9, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    and-int/2addr v9, v4

    if-eqz v9, :cond_35

    .line 113
    invoke-virtual {v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    .line 114
    iget v10, v0, Lcom/auris/audioplayer/dialogs/BaseTagActivity;->g:I

    .line 115
    sget-object v11, Lׅ/l50;->Р:Lׅ/cc0;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10}, Lׅ/cc0;->А(I)Lׅ/l50;

    move-result-object v10

    if-eqz v10, :cond_1d

    .line 116
    iget v11, v10, Lׅ/l50;->A:I

    if-eqz v11, :cond_1d

    .line 117
    invoke-static {v0, v11}, Lׅ/e0;->y(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    if-eqz v11, :cond_1c

    .line 118
    iget-boolean v10, v10, Lׅ/l50;->X:Z

    if-nez v10, :cond_1c

    .line 119
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v11

    const v10, 0x7f010461

    .line 120
    invoke-static {v0, v10}, Lcom/auris/utils/AUtils;->u(Landroid/content/Context;I)I

    move-result v10

    invoke-static {v10}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v10

    invoke-virtual {v11, v10}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    :cond_1c
    if-eqz v2, :cond_1d

    .line 121
    invoke-virtual {v2, v11}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 122
    :cond_1d
    iget-object v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    if-eqz v2, :cond_24

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    .line 123
    :goto_9
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v13

    if-ge v10, v13, :cond_23

    if-nez v11, :cond_1f

    .line 124
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v11

    invoke-static {v11}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v11

    if-eqz v11, :cond_1e

    goto :goto_a

    :cond_1e
    const/4 v11, 0x0

    goto :goto_b

    :cond_1f
    :goto_a
    const/4 v11, 0x1

    :goto_b
    if-nez v12, :cond_21

    .line 125
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    move-result v12

    invoke-static {v12}, Ljava/lang/Character;->isLowerCase(C)Z

    move-result v12

    if-eqz v12, :cond_20

    goto :goto_c

    :cond_20
    const/4 v12, 0x0

    goto :goto_d

    :cond_21
    :goto_c
    const/4 v12, 0x1

    :goto_d
    if-eqz v11, :cond_22

    if-eqz v12, :cond_22

    goto :goto_e

    :cond_22
    add-int/lit8 v10, v10, 0x1

    goto :goto_9

    .line 126
    :cond_23
    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    .line 127
    :goto_e
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    :cond_24
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->durationMS:I

    add-int/lit16 v2, v2, 0x1f4

    div-int/lit16 v2, v2, 0x3e8

    if-lez v2, :cond_26

    .line 129
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_25

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    :cond_25
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 131
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const v10, 0x7f08089f

    .line 132
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    const-string v10, " ("

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v10, 0x0

    .line 134
    invoke-static {v3, v2, v10}, Lcom/auris/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    .line 135
    const-string v2, ")"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    :cond_26
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->sampleRate:I

    if-eqz v2, :cond_28

    .line 137
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_27

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    :cond_27
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->sampleRate:I

    const v10, 0x7f08029e

    .line 139
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v10

    const v11, 0x7f080377

    .line 140
    invoke-virtual {v9, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x1

    .line 141
    invoke-static {v2, v10, v12, v12, v11}, Lׅ/u31;->р(ILjava/lang/String;ZZLjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    :cond_28
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    if-lez v2, :cond_2a

    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_29

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    :cond_29
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const v2, 0x7f0800b7

    .line 146
    invoke-virtual {v9, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    :cond_2a
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->channels:I

    if-lez v2, :cond_2e

    .line 148
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_2b

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    :cond_2b
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->channels:I

    const/4 v12, 0x1

    if-ne v2, v12, :cond_2c

    const v2, 0x7f080387

    .line 150
    invoke-virtual {v9, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_f

    :cond_2c
    if-ne v2, v4, :cond_2d

    const v2, 0x7f080920

    .line 151
    invoke-virtual {v9, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_f

    .line 152
    :cond_2d
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-array v10, v12, [Ljava/lang/Object;

    const/16 v16, 0x0

    aput-object v2, v10, v16

    const v2, 0x7f080183

    invoke-virtual {v9, v2, v10}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    :cond_2e
    :goto_f
    iget v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->bitrate:I

    if-lez v2, :cond_30

    .line 154
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_2f

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    :cond_2f
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const v2, 0x7f0802ce

    .line 157
    invoke-virtual {v9, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_30
    if-eqz v8, :cond_32

    .line 158
    iget v2, v8, Lׅ/z22;->s:I

    if-eqz v2, :cond_32

    .line 159
    iget-boolean v2, v8, Lׅ/z22;->J:Z

    if-eqz v2, :cond_31

    .line 160
    const-string v2, ", Gapless"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    :cond_31
    iget-boolean v2, v8, Lׅ/z22;->e:Z

    if-eqz v2, :cond_32

    .line 162
    const-string v2, ", CUE"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    :cond_32
    iget-boolean v2, v7, Lcom/auris/audioplayer/scanner/TagAndMeta;->hasVideo:Z

    if-eqz v2, :cond_33

    .line 164
    const-string v2, ", Video"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_33
    const-wide/16 v10, 0x400

    .line 165
    div-long v10, p2, v10

    const-wide/16 v12, 0x0

    cmp-long v2, v10, v12

    if-lez v2, :cond_34

    .line 166
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const v2, 0x7f0802cd

    invoke-virtual {v9, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    :cond_34
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_35
    const v1, 0x7f0d05da

    .line 168
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_3b

    const/4 v10, 0x0

    .line 169
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 170
    invoke-virtual {v7}, Lcom/auris/audioplayer/scanner/TagAndMeta;->getExtras()Ljava/util/Map;

    move-result-object v2

    .line 171
    invoke-virtual {v0}, Lcom/auris/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v9, 0x7f0803b6

    .line 172
    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 173
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v10, 0x0

    :cond_36
    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_39

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    .line 174
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    .line 175
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 176
    invoke-static {v12}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_36

    invoke-static {v11}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_36

    .line 177
    const-string v13, "string"

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v7, v12, v13, v14}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v13

    if-eqz v13, :cond_37

    .line 178
    invoke-virtual {v0, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    :cond_37
    if-eqz v10, :cond_38

    .line 179
    invoke-virtual {v12}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v12

    .line 180
    :cond_38
    new-array v10, v4, [Ljava/lang/Object;

    const/16 v16, 0x0

    aput-object v12, v10, v16

    const/4 v12, 0x1

    aput-object v11, v10, v12

    invoke-static {v9, v10}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v10, 0x1

    goto :goto_10

    :cond_39
    if-eqz v10, :cond_3a

    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    sub-int/2addr v2, v4

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 182
    :cond_3a
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_3b

    .line 183
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v10, 0x0

    .line 184
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    goto :goto_11

    :cond_3b
    const/4 v10, 0x0

    :goto_11
    const v1, 0x7f0d025c

    .line 185
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_3f

    .line 186
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    if-eqz v8, :cond_3e

    .line 187
    iget v2, v8, Lׅ/z22;->s:I

    if-eqz v2, :cond_3e

    .line 188
    new-instance v2, Ljava/text/DecimalFormat;

    const-string v7, "#.##"

    invoke-direct {v2, v7}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 189
    iget v7, v8, Lׅ/z22;->M:I

    and-int/2addr v4, v7

    .line 190
    const-string v7, " / Peak: "

    const/4 v9, 0x0

    const-string v10, "dB"

    if-eqz v4, :cond_3c

    .line 191
    const-string v4, "Track Gain: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    iget v4, v8, Lׅ/z22;->N:F

    float-to-double v11, v4

    .line 193
    invoke-virtual {v2, v11, v12}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    iget v4, v8, Lׅ/z22;->Q:F

    cmpl-float v4, v4, v9

    if-eqz v4, :cond_3c

    .line 195
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    iget v4, v8, Lׅ/z22;->Q:F

    float-to-double v11, v4

    .line 197
    invoke-virtual {v2, v11, v12}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    :cond_3c
    iget v4, v8, Lׅ/z22;->M:I

    const/4 v12, 0x1

    and-int/2addr v4, v12

    if-eqz v4, :cond_3e

    .line 199
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v4

    if-lez v4, :cond_3d

    .line 200
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    :cond_3d
    const-string v4, "Album Gain: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    iget v4, v8, Lׅ/z22;->R:F

    float-to-double v11, v4

    .line 203
    invoke-virtual {v2, v11, v12}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    iget v4, v8, Lׅ/z22;->S:F

    cmpl-float v4, v4, v9

    if-eqz v4, :cond_3e

    .line 205
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    iget v4, v8, Lׅ/z22;->S:F

    float-to-double v6, v4

    .line 207
    invoke-virtual {v2, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    :cond_3e
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_3f

    .line 209
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v10, 0x0

    .line 210
    invoke-virtual {v1, v10}, Landroid/view/View;->setVisibility(I)V

    :cond_3f
    return-void

    .line 211
    :cond_40
    new-instance v1, Ljava/lang/AssertionError;

    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    throw v1
.end method

.method public К()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/auris/widget/base/DialogBehavior;->о(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public Н(Ljava/lang/String;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public у(Landroid/widget/TextView;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    return-object p2
.end method
