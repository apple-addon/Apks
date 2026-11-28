.class public LM6/L0;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/b$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/L0$j;,
        LM6/L0$i;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String; = "HiByLinkSettingsFragmen"


# instance fields
.field public a:Landroid/widget/LinearLayout;

.field public b:Landroid/view/View;

.field public c:Landroid/content/Context;

.field public d:Landroid/os/Handler;

.field public e:Ljava/lang/String;

.field public f:LO6/k;

.field public g:Z

.field public h:Lt5/t0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM6/L0$j;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, LM6/L0$j;-><init>(LM6/L0$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/L0;->d:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, LM6/L0;->g:Z

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic A1(LM6/L0;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LM6/L0;->g2(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/L0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/L0;->V1(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/L0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/L0;->Z1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/L0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/L0;->U1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(LM6/L0;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/L0;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(LM6/L0;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/L0;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(LM6/L0;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic M1(LM6/L0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/L0;->T1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(LM6/L0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/L0;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic O1(LM6/L0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/L0;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic P1(LM6/L0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/L0;->d:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q1(LM6/L0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/L0;->a2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(LM6/L0;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM6/L0;->W1(ILjava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private U1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/L0;->h:Lt5/t0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/t0;->s0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a037e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object p1, p0, LM6/L0;->a:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic u1(LM6/L0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/L0;->b2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/L0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/L0;->X1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/L0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/L0;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(LM6/L0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z1(LM6/L0;)LO6/k;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/L0;->f:LO6/k;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final T1(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0855

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, LM6/L0;->b:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, LM6/L0;->t1(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LM6/L0;->a:Landroid/widget/LinearLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LM6/L0;->a:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LM6/L0;->b:Landroid/view/View;

    .line 30
    .line 31
    return-void
.end method

.method public final V1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0, p2}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, LM6/L0$i;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p2, p0, v0}, LM6/L0$i;-><init>(LM6/L0;LM6/L0$a;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LM6/L0;->c:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {p1}, LE4/b;->a()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, v1, p1, p2}, Lcom/auraudio/music/tools/HiByLinkSettingViewCtrl;->createView(Landroid/content/Context;Ljava/util/List;Lt5/c;)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const p2, 0x7f0a0856

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    check-cast p2, LO6/k;

    .line 40
    .line 41
    iput-object p2, p0, LM6/L0;->f:LO6/k;

    .line 42
    .line 43
    :cond_0
    invoke-virtual {p0, p1}, LM6/L0;->T1(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final W1(ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getGetJsonString(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LM6/L0$d;

    .line 13
    .line 14
    invoke-direct {v1, p0, p3, p1, p2}, LM6/L0$d;-><init>(LM6/L0;Ljava/lang/String;ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final X1(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getGetJsonString(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LM6/L0$e;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, LM6/L0$e;-><init>(LM6/L0;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final Z1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM6/L0;->f2()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "ui_main"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getGetJsonString(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LM6/L0$b;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LM6/L0$b;-><init>(LM6/L0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public a0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/L0;->T1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final a2()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LM6/L0;->c:Landroid/content/Context;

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
    iget-object v1, p0, LM6/L0;->c:Landroid/content/Context;

    .line 14
    .line 15
    const v2, 0x7f0d0206

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const v2, 0x7f0a0947

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroid/widget/TextView;

    .line 31
    .line 32
    const v3, 0x7f13030b

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 42
    .line 43
    const/4 v2, 0x4

    .line 44
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 48
    .line 49
    const v2, 0x7f13025e

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 53
    .line 54
    .line 55
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 56
    .line 57
    const v2, 0x7f1300ec

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 61
    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 65
    .line 66
    .line 67
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 68
    .line 69
    new-instance v2, LM6/L0$g;

    .line 70
    .line 71
    invoke-direct {v2, p0, v0}, LM6/L0$g;-><init>(LM6/L0;LP6/A;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v2, LM6/L0$h;

    .line 80
    .line 81
    invoke-direct {v2, p0, v0}, LM6/L0$h;-><init>(LM6/L0;LP6/A;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, LP6/A;->show()V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final b2(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/L0;->a:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a0855

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LM6/L0;->a:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LM6/L0;->b:Landroid/view/View;

    .line 28
    .line 29
    return-void
.end method

.method public c2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/L0;->b:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const v1, 0x7f0a0855

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/View;

    .line 13
    .line 14
    iget-object v1, p0, LM6/L0;->b:Landroid/view/View;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-direct {p0}, LM6/L0;->U1()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0, v0}, LM6/L0;->b2(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public e2(Lt5/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0;->h:Lt5/t0;

    .line 2
    .line 3
    return-void
.end method

.method public final f2()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/L0;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, LM6/L0;->d:Landroid/os/Handler;

    .line 5
    .line 6
    new-instance v1, LM6/L0$c;

    .line 7
    .line 8
    invoke-direct {v1, p0}, LM6/L0$c;-><init>(LM6/L0;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v2, 0x7d0

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g2(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f140154

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v6, v0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;IZ)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v1, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    new-instance p2, LM6/L0$f;

    .line 24
    .line 25
    invoke-direct {p2, p0, p1, p3}, LM6/L0$f;-><init>(LM6/L0;ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6, p2}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p4, v0, p3}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v3, p0, LM6/L0;->c:Landroid/content/Context;

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    const/4 v1, 0x0

    .line 43
    move-object v4, v6

    .line 44
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/tools/DSPCtrl;->creatView(ILE4/b;Landroid/content/Context;LP6/A;Z)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v6, p1}, LP6/A;->p(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6}, LP6/A;->show()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LM6/L0;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f0d0184

    .line 12
    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    invoke-static {p1, p2, p3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1}, LM6/L0;->initUI(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LM6/L0;->Z1()V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/L0;->d:Landroid/os/Handler;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, LM6/L0;->d:Landroid/os/Handler;

    .line 13
    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->clear()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DSPCtrl;->onActivityDestroy()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final t1(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 2
    .line 3
    .line 4
    new-instance v0, LM6/L0$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LM6/L0$a;-><init>(LM6/L0;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
