.class public Lcom/auraudio/music/widget/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/Activity;

.field public c:LP6/A;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/RadioGroup;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/widget/z;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/widget/z;->b:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/widget/z;->d()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/z;)Landroid/widget/RadioGroup;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/z;->e:Landroid/widget/RadioGroup;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/widget/z;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/z;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/widget/z;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/widget/z;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->b:Landroid/app/Activity;

    .line 16
    .line 17
    const v1, 0x7f0d0277

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/widget/z;->d:Landroid/view/View;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->d:Landroid/view/View;

    .line 34
    .line 35
    const v1, 0x7f0a071f

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/RadioGroup;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/widget/z;->e:Landroid/widget/RadioGroup;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 47
    .line 48
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 49
    .line 50
    const v1, 0x7f130621

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/widget/z;->f()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/auraudio/music/widget/z;->e()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/widget/z;->d:Landroid/view/View;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 70
    .line 71
    invoke-virtual {v0}, LP6/A;->show()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 2
    .line 3
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/widget/z$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/z$a;-><init>(Lcom/auraudio/music/widget/z;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->c:LP6/A;

    .line 14
    .line 15
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/widget/z$b;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/z$b;-><init>(Lcom/auraudio/music/widget/z;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final f()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/z;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getPluginTypeInSP(Landroid/content/Context;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const v2, -0x562fa7d5

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x3

    .line 20
    if-eq v1, v2, :cond_2

    .line 21
    .line 22
    const v2, -0x4ddfdcf3

    .line 23
    .line 24
    .line 25
    if-eq v1, v2, :cond_1

    .line 26
    .line 27
    const v2, 0x55f6de58

    .line 28
    .line 29
    .line 30
    if-eq v1, v2, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v1, "type_smb_plugin_smbj_rpc"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const-string v1, "type_smb_plugin_jcifs"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const-string v1, "type_smb_plugin_jcifs_ng"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    :goto_0
    const/4 v0, -0x1

    .line 64
    :goto_1
    if-eq v0, v3, :cond_5

    .line 65
    .line 66
    if-eq v0, v4, :cond_4

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->e:Landroid/widget/RadioGroup;

    .line 69
    .line 70
    const v1, 0x7f0a06e3

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->check(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->e:Landroid/widget/RadioGroup;

    .line 78
    .line 79
    const v1, 0x7f0a06e4

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->check(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/widget/z;->e:Landroid/widget/RadioGroup;

    .line 87
    .line 88
    const v1, 0x7f0a06e2

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->check(I)V

    .line 92
    .line 93
    .line 94
    :goto_2
    return-void
.end method
