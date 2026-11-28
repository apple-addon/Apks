.class public final Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"


# static fields
.field public static final Companion:Lׅ/ad0;


# instance fields
.field public f:I

.field public g:Lׅ/dd0;

.field public h:Lׅ/sc0;

.field public i:Ljava/lang/Thread;

.field public volatile j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ad0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static К(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->h:Lׅ/sc0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v1, v0, Lׅ/sc0;->X:Z

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    const-string v1, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/app/Activity;->checkSelfPermission(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    filled-new-array {v1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->p(Lׅ/sc0;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final H()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Thread;

    .line 14
    .line 15
    new-instance v1, Lׅ/vc0;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v1, p0, v2}, Lׅ/vc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 19
    .line 20
    .line 21
    const-string v2, "huawei-migration-report"

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final K(IILkotlin/jvm/functions/Function0;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lׅ/xc0;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p2, p3, v0}, Lׅ/xc0;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final P(Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x6

    .line 2
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 3
    .line 4
    const v0, 0x7f080325

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    const p1, 0x7f0d0020

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0d0234

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 32
    .line 33
    .line 34
    new-instance p1, Lׅ/uc0;

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    invoke-direct {p1, p0, v1}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f080896

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0, v1, p1}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 44
    .line 45
    .line 46
    const p1, 0x7f0d0232

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 50
    .line 51
    .line 52
    const p1, 0x7f0d0563

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0d0233

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Lׅ/uc0;

    .line 62
    .line 63
    const/4 v1, 0x4

    .line 64
    invoke-direct {p1, p0, v1}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 65
    .line 66
    .line 67
    const v1, 0x7f080205

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0, v1, p1}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public canCollapseDialog(Z)Z
    .locals 1

    .line 1
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public onBackButtonIntercepted()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Н()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "access"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Ljava/lang/Thread;

    .line 29
    .line 30
    new-instance v1, Lׅ/zc0;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, p1, v2}, Lׅ/zc0;-><init>(Landroid/content/Context;I)V

    .line 34
    .line 35
    .line 36
    const-string p1, "huawei-migration-report"

    .line 37
    .line 38
    invoke-direct {v0, v1, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "notice"

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    if-nez p1, :cond_3

    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    :cond_3
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Р(Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x3

    .line 7
    if-ne v0, v2, :cond_1

    .line 8
    .line 9
    :cond_0
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 10
    .line 11
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x6

    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-ne p1, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 20
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Р(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x1

    .line 5
    if-eq p1, p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->h:Lׅ/sc0;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    :goto_0
    return-void

    .line 13
    :cond_1
    array-length p2, p3

    .line 14
    if-nez p2, :cond_2

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_2
    const/4 p2, 0x0

    .line 18
    aget p2, p3, p2

    .line 19
    .line 20
    if-nez p2, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->p(Lׅ/sc0;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_3
    :goto_1
    const p1, 0x7f08031b

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->P(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final p(Lׅ/sc0;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->g:Lׅ/dd0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x3

    .line 7
    iput v1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 11
    .line 12
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 18
    .line 19
    .line 20
    const v3, 0x7f0d0234

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 24
    .line 25
    .line 26
    new-instance v3, Lׅ/uc0;

    .line 27
    .line 28
    const/4 v5, 0x5

    .line 29
    invoke-direct {v3, p0, v5}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 30
    .line 31
    .line 32
    const v5, 0x7f0d0233

    .line 33
    .line 34
    .line 35
    const v6, 0x7f080169

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v5, v6, v3}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 39
    .line 40
    .line 41
    iget-wide v5, p1, Lׅ/sc0;->B:J

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-wide/16 v7, 0x0

    .line 48
    .line 49
    invoke-static {p0, v7, v8}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-static {p0, v5, v6}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const/4 v6, 0x2

    .line 58
    new-array v6, v6, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v7, v6, v2

    .line 61
    .line 62
    aput-object v5, v6, v4

    .line 63
    .line 64
    const v2, 0x7f080313

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v2, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lׅ/kk;

    .line 75
    .line 76
    invoke-direct {v2, v0, p1, p0, v1}, Lׅ/kk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Ljava/lang/Thread;

    .line 80
    .line 81
    new-instance v0, Lׅ/ka;

    .line 82
    .line 83
    const/16 v1, 0xb

    .line 84
    .line 85
    invoke-direct {v0, v2, v1, p0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const-string v1, "huawei-migration-copy"

    .line 89
    .line 90
    invoke-direct {p1, v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->i:Ljava/lang/Thread;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final Н()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v2, :cond_2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v0, v3, :cond_1

    .line 9
    .line 10
    const/4 v3, 0x3

    .line 11
    if-eq v0, v3, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x6

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iput v1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 31
    .line 32
    const v0, 0x7f0d0233

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->i:Ljava/lang/Thread;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-ne v0, v2, :cond_3

    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final О()Landroid/widget/TextView;
    .locals 1

    .line 1
    const v0, 0x7f0d026b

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
    return-object v0
.end method

.method public final Р(Z)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "notice"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_4

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance p1, Ljava/io/File;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "migration"

    .line 23
    .line 24
    invoke-direct {p1, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Ljava/io/File;

    .line 28
    .line 29
    const-string v1, "swapped"

    .line 30
    .line 31
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {p1, v1}, Lׅ/th;->b(Ljava/io/File;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lׅ/mr;->a(Ljava/util/ArrayList;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iput-boolean v1, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v1

    .line 65
    const-string v3, "HuaweiMigrationActivity"

    .line 66
    .line 67
    const-string v4, ""

    .line 68
    .line 69
    invoke-static {v3, v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v3, Ljava/lang/Thread;

    .line 77
    .line 78
    new-instance v4, Lׅ/m;

    .line 79
    .line 80
    const/16 v5, 0x8

    .line 81
    .line 82
    invoke-direct {v4, v1, v0, p1, v5}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    const-string p1, "huawei-migration-report"

    .line 86
    .line 87
    invoke-direct {v3, v4, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    .line 91
    .line 92
    .line 93
    :cond_1
    const/4 p1, 0x7

    .line 94
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 95
    .line 96
    const v0, 0x7f080323

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 100
    .line 101
    .line 102
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 107
    .line 108
    .line 109
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v1, "com.maxmpz.audioplayer.huawei"

    .line 114
    .line 115
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 120
    .line 121
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 122
    .line 123
    .line 124
    move-result v1
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 125
    if-eq v0, v1, :cond_2

    .line 126
    .line 127
    const/4 v2, 0x1

    .line 128
    goto :goto_1

    .line 129
    :catch_0
    nop

    .line 130
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    if-eqz v2, :cond_3

    .line 135
    .line 136
    const v1, 0x7f080322

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    const v1, 0x7f080321

    .line 141
    .line 142
    .line 143
    :goto_2
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 148
    .line 149
    .line 150
    const v0, 0x7f0d0020

    .line 151
    .line 152
    .line 153
    const v1, 0x7f0d0234

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 157
    .line 158
    .line 159
    new-instance v0, Lׅ/uc0;

    .line 160
    .line 161
    const/4 v2, 0x6

    .line 162
    invoke-direct {v0, p0, v2}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 163
    .line 164
    .line 165
    const v2, 0x7f080001

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, v1, v2, v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 169
    .line 170
    .line 171
    const v0, 0x7f0d0563

    .line 172
    .line 173
    .line 174
    const v1, 0x7f0d0233

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 178
    .line 179
    .line 180
    new-instance v0, Lׅ/uc0;

    .line 181
    .line 182
    invoke-direct {v0, p0, p1}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 183
    .line 184
    .line 185
    const p1, 0x7f0805d3

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, v1, p1, v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 189
    .line 190
    .line 191
    const p1, 0x7f0d0232

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->р()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public final р()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 6
    .line 7
    const v2, 0x7f080325

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const v3, 0x7f080310

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 32
    .line 33
    .line 34
    const v0, 0x7f0d0234

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 38
    .line 39
    .line 40
    const v0, 0x7f0d0232

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 44
    .line 45
    .line 46
    const v0, 0x7f0d0563

    .line 47
    .line 48
    .line 49
    const v2, 0x7f0d0233

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v2, v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Lׅ/uc0;

    .line 56
    .line 57
    invoke-direct {v0, p0, v1}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 58
    .line 59
    .line 60
    const v1, 0x7f080169

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v2, v1, v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Lׅ/dd0;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Lׅ/dd0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->g:Lׅ/dd0;

    .line 72
    .line 73
    new-instance v1, Lׅ/yb0;

    .line 74
    .line 75
    const/4 v2, 0x3

    .line 76
    invoke-direct {v1, p0, v2, v0}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance v0, Ljava/lang/Thread;

    .line 80
    .line 81
    new-instance v2, Lׅ/ka;

    .line 82
    .line 83
    const/16 v3, 0xb

    .line 84
    .line 85
    invoke-direct {v2, v1, v3, p0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const-string v1, "huawei-migration-inspect"

    .line 89
    .line 90
    invoke-direct {v0, v2, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->i:Ljava/lang/Thread;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 96
    .line 97
    .line 98
    return-void
.end method
