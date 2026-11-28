.class public Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lt5/I;


# instance fields
.field public a:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public b:Landroid/widget/Button;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ImageButton;

.field public h:I

.field public i:Lt5/I$a;

.field public j:I

.field public k:I

.field public l:I

.field public m:LM6/y1;

.field public n:LM6/z1;

.field public o:LM6/x1;

.field public p:LM6/A1;

.field public q:Lt5/J;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->h:I

    .line 6
    .line 7
    sget-object v0, Lt5/I$a;->e:Lt5/I$a;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->i:Lt5/I$a;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->j:I

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->k:I

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->l:I

    .line 19
    .line 20
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 6
    .line 7
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;-><init>(Lt5/I;Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->w3(Z)V

    return-void
.end method


# virtual methods
.method public A1(Lt5/I$a;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->s()Landroidx/fragment/app/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lt5/I$a;->a:Lt5/I$a;

    .line 10
    .line 11
    const v2, 0x7f0a0568

    .line 12
    .line 13
    .line 14
    if-ne p1, v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->m:LM6/y1;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    new-instance v1, LM6/y1;

    .line 21
    .line 22
    invoke-direct {v1}, LM6/y1;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->m:LM6/y1;

    .line 26
    .line 27
    invoke-virtual {v1, p0}, LM6/y1;->u1(Lt5/I;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->m:LM6/y1;

    .line 31
    .line 32
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    sget-object v1, Lt5/I$a;->b:Lt5/I$a;

    .line 40
    .line 41
    if-ne p1, v1, :cond_4

    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 44
    .line 45
    if-nez v1, :cond_3

    .line 46
    .line 47
    new-instance v1, LM6/z1;

    .line 48
    .line 49
    invoke-direct {v1}, LM6/z1;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 53
    .line 54
    invoke-virtual {v1, p0}, LM6/z1;->w1(Lt5/I;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 58
    .line 59
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_2

    .line 66
    .line 67
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 68
    .line 69
    invoke-virtual {v3}, Landroid/view/View;->isEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_2

    .line 74
    .line 75
    const/4 v3, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const/4 v3, 0x0

    .line 78
    :goto_0
    invoke-virtual {v1, v3}, LM6/z1;->u1(Z)V

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 82
    .line 83
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 90
    .line 91
    invoke-virtual {v0}, LM6/z1;->y1()V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    sget-object v1, Lt5/I$a;->c:Lt5/I$a;

    .line 96
    .line 97
    if-ne p1, v1, :cond_6

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->o:LM6/x1;

    .line 100
    .line 101
    if-nez v1, :cond_5

    .line 102
    .line 103
    new-instance v1, LM6/x1;

    .line 104
    .line 105
    invoke-direct {v1}, LM6/x1;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->o:LM6/x1;

    .line 109
    .line 110
    invoke-virtual {v1, p0}, LM6/x1;->z1(Lt5/I;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->o:LM6/x1;

    .line 114
    .line 115
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_6
    sget-object v1, Lt5/I$a;->d:Lt5/I$a;

    .line 123
    .line 124
    if-ne p1, v1, :cond_8

    .line 125
    .line 126
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->p:LM6/A1;

    .line 127
    .line 128
    if-nez v1, :cond_7

    .line 129
    .line 130
    new-instance v1, LM6/A1;

    .line 131
    .line 132
    invoke-direct {v1}, LM6/A1;-><init>()V

    .line 133
    .line 134
    .line 135
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->p:LM6/A1;

    .line 136
    .line 137
    invoke-virtual {v1, p0}, LM6/A1;->C1(Lt5/I;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->p:LM6/A1;

    .line 141
    .line 142
    invoke-virtual {v0, v2, v1}, Landroidx/fragment/app/D;->C(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/D;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Landroidx/fragment/app/D;->q()I

    .line 146
    .line 147
    .line 148
    :cond_8
    :goto_1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->i:Lt5/I$a;

    .line 149
    .line 150
    return-void
.end method

.method public P1(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->n:LM6/z1;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    invoke-virtual {p1, p2}, LM6/z1;->u1(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public a0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 20
    .line 21
    const/16 v0, 0x8

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "\u539f\u4ef7\uff1a\u00a5"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/16 v0, 0x10

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFlags(I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 67
    .line 68
    const v0, -0x777778

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 72
    .line 73
    .line 74
    :cond_1
    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a012b

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_3

    .line 9
    .line 10
    const v0, 0x7f0a03a6

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const v0, 0x7f0a03e9

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->a:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-lez p1, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->i:Lt5/I$a;

    .line 32
    .line 33
    sget-object v0, Lt5/I$a;->b:Lt5/I$a;

    .line 34
    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->A1(Lt5/I$a;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 46
    .line 47
    const-string v0, "http://www.auraudio.com"

    .line 48
    .line 49
    invoke-interface {p1, v0}, Lt5/J;->startWebsite(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 54
    .line 55
    invoke-interface {p1}, Lt5/J;->startSubscribe()V

    .line 56
    .line 57
    .line 58
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0049

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->initPresenter()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->v3()V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a01ec

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/J;->OnActivityDestory()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->a:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->h:I

    .line 15
    .line 16
    iget p2, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->k:I

    .line 17
    .line 18
    if-eq p1, p2, :cond_0

    .line 19
    .line 20
    sget-object p1, Lt5/I$a;->b:Lt5/I$a;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->A1(Lt5/I$a;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 27
    .line 28
    .line 29
    :goto_0
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/J;->OnActivityPause()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->q:Lt5/J;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/J;->OnActivityResume()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public r1()Lt5/I$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->i:Lt5/I$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v3()V
    .locals 4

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
    new-instance v1, LB4/R2;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LB4/R2;-><init>(Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a094a

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    const v1, 0x7f1303e6

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 31
    .line 32
    .line 33
    const v0, 0x7f0a03e9

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/ImageButton;

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f1300fa

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f0a012b

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/Button;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 69
    .line 70
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/tools/TeenModeManager;->getInstance()Lcom/auraudio/music/tools/TeenModeManager;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lcom/auraudio/music/tools/TeenModeManager;->isTeenModeEnabled()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    const/4 v2, 0x0

    .line 84
    const/16 v3, 0x8

    .line 85
    .line 86
    if-eqz v1, :cond_0

    .line 87
    .line 88
    const/16 v1, 0x8

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    const/4 v1, 0x0

    .line 92
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    const v0, 0x7f0a03a6

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->$(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Landroid/widget/TextView;

    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->e:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    const v0, 0x7f0a0585

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Landroid/widget/TextView;

    .line 117
    .line 118
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 119
    .line 120
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_1

    .line 125
    .line 126
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportMmqOfCurrentDevices()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_1

    .line 131
    .line 132
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->f:Landroid/widget/TextView;

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 138
    .line 139
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/QualityAuthFunctionActivity;->b:Landroid/widget/Button;

    .line 148
    .line 149
    const v2, 0x7f08048b

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 153
    .line 154
    .line 155
    :goto_1
    return-void
.end method

.method public final synthetic w3(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
