.class public Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"


# static fields
.field public static final synthetic I:I


# instance fields
.field public D:F

.field public final E:Lׅ/cr0;

.field public final F:Lׅ/cr0;

.field public final G:Lׅ/f50;

.field public f:Lׅ/ur0;

.field public g:Lׅ/ar0;

.field public h:Lׅ/tr0;

.field public i:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

.field public j:Z

.field public k:Z

.field public l:Lcom/maxmpz/widget/base/FastButton;

.field public m:Landroid/view/ViewGroup;

.field public final n:Ljava/util/ArrayList;

.field public q:Landroid/widget/SeekBar;

.field public r:Landroid/widget/TextView;

.field public s:Lׅ/dr0;

.field public t:Lׅ/tr0;

.field public final u:Ljava/util/HashMap;

.field public final v:Ljava/util/HashMap;

.field public w:Lׅ/ul0;

.field public z:Lcom/maxmpz/widget/base/FastLayout;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->n:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->u:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->v:Ljava/util/HashMap;

    .line 24
    .line 25
    new-instance v0, Lׅ/cr0;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, Lׅ/cr0;-><init>(Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;I)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->E:Lׅ/cr0;

    .line 32
    .line 33
    new-instance v0, Lׅ/cr0;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct {v0, p0, v1}, Lׅ/cr0;-><init>(Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;I)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->F:Lׅ/cr0;

    .line 40
    .line 41
    new-instance v0, Lׅ/f50;

    .line 42
    .line 43
    const/16 v1, 0xf

    .line 44
    .line 45
    invoke-direct {v0, v1, p0}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->G:Lׅ/f50;

    .line 49
    .line 50
    return-void
.end method

.method public static К(Lׅ/tr0;I)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/tr0;->B()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    if-gez p1, :cond_0

    .line 11
    .line 12
    iget p1, p0, Lׅ/tr0;->P:I

    .line 13
    .line 14
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    int-to-float p1, p1

    .line 20
    iget p0, p0, Lׅ/tr0;->р:I

    .line 21
    .line 22
    int-to-float p0, p0

    .line 23
    div-float/2addr p1, p0

    .line 24
    const/high16 p0, 0x42c80000    # 100.0f

    .line 25
    .line 26
    mul-float p1, p1, p0

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, "%"

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    const-string p0, "-"

    .line 46
    .line 47
    return-object p0
.end method


# virtual methods
.method public final H(Z)V
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 7
    .line 8
    if-eq p1, v1, :cond_2

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 11
    .line 12
    iget v1, v1, Lׅ/tr0;->P:I

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->r:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 20
    .line 21
    invoke-static {v1, v0}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->К(Lׅ/tr0;I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->n:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x0

    .line 36
    :cond_1
    :goto_0
    if-ge v2, v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    check-cast v3, Lׅ/tr0;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 49
    .line 50
    if-eq v3, v4, :cond_1

    .line 51
    .line 52
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->u:Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Landroid/widget/SeekBar;

    .line 59
    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    iget v5, v3, Lׅ/tr0;->P:I

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->v:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Landroid/widget/TextView;

    .line 74
    .line 75
    if-eqz v4, :cond_1

    .line 76
    .line 77
    invoke-static {v3, v0}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->К(Lׅ/tr0;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    return-void
.end method

.method public final K(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->w:Lׅ/ul0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->w:Lׅ/ul0;

    .line 7
    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->k:Z

    .line 12
    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    :goto_0
    return-void

    .line 16
    :cond_2
    :try_start_0
    new-instance v0, Lׅ/ul0;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->i:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 19
    .line 20
    invoke-direct {v0, v1, p1}, Lׅ/ul0;-><init>(Landroid/content/Context;Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->w:Lׅ/ul0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    const-string v0, "MediaRouteControllerActivity"

    .line 28
    .line 29
    const-string v1, "Error creating media controller in setMediaSession."

    .line 30
    .line 31
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->k:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->f:Lׅ/ur0;

    .line 8
    .line 9
    sget-object v1, Lׅ/nr0;->А:Lׅ/nr0;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->g:Lׅ/ar0;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Lׅ/ur0;->В(Lׅ/nr0;Lׅ/or0;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->f:Lׅ/ur0;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    sget-object v0, Lׅ/ur0;->А:Lׅ/q80;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v2, v0, Lׅ/q80;->d:Lׅ/ls0;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    iget-object v0, v2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lׅ/ls0;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lׅ/fs0;

    .line 41
    .line 42
    iget-object v1, v0, Lׅ/fs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v0, v0, Lׅ/q80;->e:Lׅ/ls0;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lׅ/fs0;

    .line 52
    .line 53
    iget-object v1, v0, Lׅ/fs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 54
    .line 55
    :cond_2
    :goto_0
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->K(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->Н()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const v2, 0x7f0d0232

    .line 11
    .line 12
    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 18
    .line 19
    invoke-virtual {v2}, Lׅ/tr0;->X()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->f:Lׅ/ur0;

    .line 27
    .line 28
    if-ne v0, v1, :cond_2

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    const/4 v0, 0x1

    .line 33
    :goto_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lׅ/ur0;->y(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p1, v0, v3}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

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
    iput-object p0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->i:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lׅ/ur0;->A(Landroid/content/Context;)Lׅ/ur0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->f:Lׅ/ur0;

    .line 22
    .line 23
    new-instance p1, Lׅ/ar0;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p1, v0, p0}, Lׅ/ar0;-><init>(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->g:Lׅ/ar0;

    .line 30
    .line 31
    invoke-static {}, Lׅ/ur0;->х()Lׅ/tr0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 36
    .line 37
    const p1, 0x7f0d0232

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->l:Lcom/maxmpz/widget/base/FastButton;

    .line 47
    .line 48
    const v1, 0x7f08042f

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->l:Lcom/maxmpz/widget/base/FastButton;

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    const p1, 0x7f0d0234

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 67
    .line 68
    const v1, 0x7f080436

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    const p1, 0x7f0d0233

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const/16 v1, 0x8

    .line 85
    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const v3, 0x1010033

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v3, p1, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_2

    .line 103
    .line 104
    iget v2, p1, Landroid/util/TypedValue;->type:I

    .line 105
    .line 106
    const/4 v4, 0x4

    .line 107
    if-ne v2, v4, :cond_1

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/util/TypedValue;->getFloat()F

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    goto :goto_0

    .line 114
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    const-string v4, "resolveFloatFromAttr bad attr=0x"

    .line 117
    .line 118
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v3, " tv="

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    const-string v2, "AUtils"

    .line 141
    .line 142
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 143
    .line 144
    .line 145
    :cond_2
    const/4 p1, 0x0

    .line 146
    :goto_0
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->D:F

    .line 147
    .line 148
    const p1, 0x7f0d0627

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    check-cast p1, Landroid/view/ViewGroup;

    .line 156
    .line 157
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->m:Landroid/view/ViewGroup;

    .line 158
    .line 159
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 160
    .line 161
    .line 162
    const p1, 0x7f0d0631

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    check-cast p1, Landroid/widget/SeekBar;

    .line 170
    .line 171
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 172
    .line 173
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 174
    .line 175
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    const v1, 0x7f0d0632

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Landroid/widget/TextView;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->r:Landroid/widget/TextView;

    .line 188
    .line 189
    new-instance v1, Lׅ/dr0;

    .line 190
    .line 191
    invoke-direct {v1, p0}, Lׅ/dr0;-><init>(Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;)V

    .line 192
    .line 193
    .line 194
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->s:Lׅ/dr0;

    .line 195
    .line 196
    invoke-virtual {p1, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 197
    .line 198
    .line 199
    const v1, 0x7f0d0629

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 207
    .line 208
    iput-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->z:Lcom/maxmpz/widget/base/FastLayout;

    .line 209
    .line 210
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->u:Ljava/util/HashMap;

    .line 211
    .line 212
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 213
    .line 214
    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 218
    .line 219
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->r:Landroid/widget/TextView;

    .line 220
    .line 221
    iget-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->v:Ljava/util/HashMap;

    .line 222
    .line 223
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->j:Z

    .line 227
    .line 228
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->f:Lׅ/ur0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->g:Lׅ/ar0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/ur0;->X(Lׅ/or0;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->K(Landroid/support/v4/media/session/MediaSessionCompat$Token;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->k:Z

    .line 14
    .line 15
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onDetachedFromWindow()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne p1, v0, :cond_2

    .line 19
    .line 20
    const/4 p1, -0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    const/4 p1, 0x1

    .line 23
    :goto_1
    invoke-virtual {p2, p1}, Lׅ/tr0;->К(I)V

    .line 24
    .line 25
    .line 26
    return v1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x18

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 16
    return p1
.end method

.method public final Н()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/tr0;->X()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_d

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/tr0;->A()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->j:Z

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/tr0;->A:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->l:Lcom/maxmpz/widget/base/FastButton;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 37
    .line 38
    iget-boolean v3, v3, Lׅ/tr0;->у:Z

    .line 39
    .line 40
    const/16 v4, 0x8

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/16 v3, 0x8

    .line 47
    .line 48
    :goto_0
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 52
    .line 53
    invoke-virtual {v0}, Lׅ/tr0;->B()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v3, -0x1

    .line 58
    if-ne v0, v1, :cond_3

    .line 59
    .line 60
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->m:Landroid/view/ViewGroup;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-ne v0, v4, :cond_4

    .line 67
    .line 68
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->m:Landroid/view/ViewGroup;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 74
    .line 75
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 76
    .line 77
    iget v4, v4, Lׅ/tr0;->р:I

    .line 78
    .line 79
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 83
    .line 84
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 85
    .line 86
    iget v4, v4, Lׅ/tr0;->P:I

    .line 87
    .line 88
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->r:Landroid/widget/TextView;

    .line 92
    .line 93
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 94
    .line 95
    invoke-static {v4, v3}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->К(Lׅ/tr0;I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->m:Landroid/view/ViewGroup;

    .line 104
    .line 105
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->h:Lׅ/tr0;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    instance-of v4, v0, Lׅ/qr0;

    .line 114
    .line 115
    const/4 v5, 0x0

    .line 116
    if-eqz v4, :cond_5

    .line 117
    .line 118
    check-cast v0, Lׅ/qr0;

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_5
    move-object v0, v5

    .line 122
    :goto_2
    if-eqz v0, :cond_6

    .line 123
    .line 124
    iget-object v0, v0, Lׅ/qr0;->C:Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    :cond_6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->n:Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 133
    .line 134
    .line 135
    if-eqz v5, :cond_7

    .line 136
    .line 137
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 138
    .line 139
    .line 140
    :cond_7
    iget-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->i:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 141
    .line 142
    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    iget-object v5, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->z:Lcom/maxmpz/widget/base/FastLayout;

    .line 147
    .line 148
    invoke-virtual {v5}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 149
    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    :goto_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-ge v5, v6, :cond_c

    .line 157
    .line 158
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    check-cast v6, Lׅ/tr0;

    .line 163
    .line 164
    if-eqz v6, :cond_b

    .line 165
    .line 166
    const v7, 0x7f040057

    .line 167
    .line 168
    .line 169
    iget-object v8, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->z:Lcom/maxmpz/widget/base/FastLayout;

    .line 170
    .line 171
    invoke-virtual {v4, v7, v8, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Landroid/view/ViewGroup;

    .line 176
    .line 177
    iget-boolean v8, v6, Lׅ/tr0;->X:Z

    .line 178
    .line 179
    const v9, 0x7f0d061f

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    check-cast v9, Landroid/widget/TextView;

    .line 187
    .line 188
    invoke-virtual {v9, v8}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 189
    .line 190
    .line 191
    iget-object v10, v6, Lׅ/tr0;->A:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v9, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    const v9, 0x7f0d0631

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    check-cast v9, Landroid/widget/SeekBar;

    .line 204
    .line 205
    const v10, 0x7f0d0632

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    check-cast v10, Landroid/widget/TextView;

    .line 213
    .line 214
    invoke-virtual {v9, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    iget-object v11, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->u:Ljava/util/HashMap;

    .line 218
    .line 219
    invoke-virtual {v11, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    iget-object v11, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->v:Ljava/util/HashMap;

    .line 223
    .line 224
    invoke-virtual {v11, v6, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v9, v8}, Landroid/view/View;->setEnabled(Z)V

    .line 228
    .line 229
    .line 230
    if-eqz v8, :cond_9

    .line 231
    .line 232
    invoke-virtual {v6}, Lׅ/tr0;->B()I

    .line 233
    .line 234
    .line 235
    move-result v11

    .line 236
    if-ne v11, v1, :cond_8

    .line 237
    .line 238
    iget v11, v6, Lׅ/tr0;->р:I

    .line 239
    .line 240
    invoke-virtual {v9, v11}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 241
    .line 242
    .line 243
    iget v11, v6, Lׅ/tr0;->P:I

    .line 244
    .line 245
    invoke-virtual {v9, v11}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 246
    .line 247
    .line 248
    iget-object v11, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->s:Lׅ/dr0;

    .line 249
    .line 250
    invoke-virtual {v9, v11}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 251
    .line 252
    .line 253
    invoke-static {v6, v3}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->К(Lׅ/tr0;I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v10, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    goto :goto_4

    .line 261
    :cond_8
    const/16 v6, 0x64

    .line 262
    .line 263
    invoke-virtual {v9, v6}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v9, v6}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v9, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 270
    .line 271
    .line 272
    :cond_9
    :goto_4
    const v6, 0x7f0d062a

    .line 273
    .line 274
    .line 275
    invoke-virtual {v7, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 276
    .line 277
    .line 278
    move-result-object v6

    .line 279
    check-cast v6, Landroid/widget/ImageView;

    .line 280
    .line 281
    if-eqz v8, :cond_a

    .line 282
    .line 283
    const/16 v8, 0xff

    .line 284
    .line 285
    goto :goto_5

    .line 286
    :cond_a
    const/high16 v8, 0x437f0000    # 255.0f

    .line 287
    .line 288
    iget v9, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->D:F

    .line 289
    .line 290
    mul-float v9, v9, v8

    .line 291
    .line 292
    float-to-int v8, v9

    .line 293
    :goto_5
    invoke-virtual {v6, v8}, Landroid/widget/ImageView;->setImageAlpha(I)V

    .line 294
    .line 295
    .line 296
    iget-object v6, p0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->z:Lcom/maxmpz/widget/base/FastLayout;

    .line 297
    .line 298
    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 299
    .line 300
    .line 301
    :cond_b
    add-int/lit8 v5, v5, 0x1

    .line 302
    .line 303
    goto/16 :goto_3

    .line 304
    .line 305
    :cond_c
    :goto_6
    return-void

    .line 306
    :cond_d
    :goto_7
    invoke-static {p0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 311
    .line 312
    .line 313
    return-void
.end method
