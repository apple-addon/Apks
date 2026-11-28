.class public LM6/z1;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation


# static fields
.field public static final k:Ljava/lang/String; = "QualityAuthFunctionFrag"


# instance fields
.field public a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public e:I

.field public f:I

.field public g:I

.field public h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public i:Z

.field public j:Lt5/I;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LM6/z1;->e:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput v1, p0, LM6/z1;->f:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    iput v1, p0, LM6/z1;->g:I

    .line 12
    .line 13
    iput-boolean v0, p0, LM6/z1;->i:Z

    .line 14
    .line 15
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0565

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    iput-object v0, p0, LM6/z1;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    const v0, 0x7f0a0569

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 20
    .line 21
    iput-object v0, p0, LM6/z1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 22
    .line 23
    const v0, 0x7f0a0574

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 31
    .line 32
    iput-object v0, p0, LM6/z1;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 33
    .line 34
    const v0, 0x7f0a0571

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 42
    .line 43
    iput-object v0, p0, LM6/z1;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 44
    .line 45
    iget-object v0, p0, LM6/z1;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LM6/z1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LM6/z1;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LM6/z1;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 61
    .line 62
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    const v0, 0x7f0a0584

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 73
    .line 74
    iput-object p1, p0, LM6/z1;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 75
    .line 76
    invoke-virtual {p0}, LM6/z1;->z1()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method private x1(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "android.intent.action.VIEW"

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const v0, 0x7f130041

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "https://www."

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getMmqFlag()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ".co.uk"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p1}, LM6/z1;->x1(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :sswitch_1
    iget-object p1, p0, LM6/z1;->j:Lt5/I;

    .line 40
    .line 41
    sget-object v0, Lt5/I$a;->d:Lt5/I$a;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :sswitch_2
    iget-object p1, p0, LM6/z1;->j:Lt5/I;

    .line 48
    .line 49
    sget-object v0, Lt5/I$a;->a:Lt5/I$a;

    .line 50
    .line 51
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :sswitch_3
    iget-object p1, p0, LM6/z1;->j:Lt5/I;

    .line 56
    .line 57
    sget-object v0, Lt5/I$a;->c:Lt5/I$a;

    .line 58
    .line 59
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void

    .line 63
    :sswitch_data_0
    .sparse-switch
        0x7f0a0565 -> :sswitch_3
        0x7f0a0569 -> :sswitch_2
        0x7f0a0571 -> :sswitch_1
        0x7f0a0574 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p3, 0x7f0d0158

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LM6/z1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM6/z1;->y1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final t1()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    :cond_0
    return v1
.end method

.method public u1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/z1;->i:Z

    .line 2
    .line 3
    invoke-virtual {p0}, LM6/z1;->z1()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w1(Lt5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/z1;->j:Lt5/I;

    .line 2
    .line 3
    return-void
.end method

.method public y1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/z1;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LM6/z1;->t1()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v1, 0x8

    .line 14
    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/z1;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, LM6/z1;->i:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isDisableMqaDecode()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    xor-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    iget-object v1, p0, LM6/z1;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LM6/z1;->h:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LM6/z1$a;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LM6/z1$a;-><init>(LM6/z1;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/16 v1, 0x8

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method
