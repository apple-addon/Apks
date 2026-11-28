.class public LP6/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/view/View;

.field public f:Landroid/view/View;

.field public g:Landroid/view/View;

.field public h:Landroid/view/View;

.field public i:Landroid/view/View;

.field public j:Landroid/view/View;

.field public k:Landroid/view/View;

.field public l:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/m0;->a:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {p0}, LP6/m0;->d()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, LP6/m0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/m0$a;-><init>(LP6/m0;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public b()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/m0;->b:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a01d8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LP6/m0;->d:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a01dc

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LP6/m0;->e:Landroid/view/View;

    .line 18
    .line 19
    const v0, 0x7f0a01d6

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, LP6/m0;->f:Landroid/view/View;

    .line 27
    .line 28
    const v0, 0x7f0a01d7

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, LP6/m0;->g:Landroid/view/View;

    .line 36
    .line 37
    const v0, 0x7f0a01da

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, LP6/m0;->h:Landroid/view/View;

    .line 45
    .line 46
    const v0, 0x7f0a01dd

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, LP6/m0;->i:Landroid/view/View;

    .line 54
    .line 55
    const v0, 0x7f0a01d9

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, LP6/m0;->j:Landroid/view/View;

    .line 63
    .line 64
    const v0, 0x7f0a01db

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, LP6/m0;->k:Landroid/view/View;

    .line 72
    .line 73
    const v0, 0x7f0a01de

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, LP6/m0;->l:Landroid/view/View;

    .line 81
    .line 82
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/m0;->a:Landroid/content/Context;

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
    iput-object v0, p0, LP6/m0;->b:LP6/A;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LP6/m0;->b:LP6/A;

    .line 20
    .line 21
    const v1, 0x7f0d00e1

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LP6/m0;->b:LP6/A;

    .line 28
    .line 29
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, LP6/m0;->c:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, LP6/m0;->c(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LP6/m0;->f()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-virtual {p0}, LP6/m0;->e()V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/m0;->d:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP6/m0;->d:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/m0;->e:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/m0;->f:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LP6/m0;->g:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LP6/m0;->h:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LP6/m0;->i:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LP6/m0;->j:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LP6/m0;->k:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LP6/m0;->l:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, LP6/m0;->a(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/m0;->d:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP6/m0;->e:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/m0;->f:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/m0;->g:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LP6/m0;->h:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LP6/m0;->i:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LP6/m0;->j:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LP6/m0;->k:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LP6/m0;->l:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final g(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/m0;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "preset"

    .line 12
    .line 13
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LP6/m0;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v0, v2, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, LH4/D;

    .line 30
    .line 31
    sget-object v1, LH4/D;->j:Ljava/lang/String;

    .line 32
    .line 33
    const/16 v2, 0x1c

    .line 34
    .line 35
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, LP6/m0;->b:LP6/A;

    .line 42
    .line 43
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    const/16 p1, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    const/4 p1, 0x7

    .line 16
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_2
    const/4 p1, 0x6

    .line 21
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_3
    const/4 p1, 0x5

    .line 26
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_4
    const/4 p1, 0x4

    .line 31
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_5
    const/4 p1, 0x3

    .line 36
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_6
    const/4 p1, 0x0

    .line 41
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_7
    const/4 p1, 0x2

    .line 46
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_8
    const/4 p1, 0x1

    .line 51
    invoke-virtual {p0, p1}, LP6/m0;->g(I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x7f0a01d6
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
