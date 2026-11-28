.class public LP6/F1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/F1$o;,
        LP6/F1$r;,
        LP6/F1$p;,
        LP6/F1$q;,
        LP6/F1$m;,
        LP6/F1$s;,
        LP6/F1$n;,
        LP6/F1$t;
    }
.end annotation


# static fields
.field public static J:Ljava/lang/String; = "SMARTLINK_START"

.field public static K:Ljava/lang/String; = "SMARTLINK_SUCCESS"

.field public static L:Ljava/lang/String; = "SMARTLINK_END"

.field public static M:Ljava/lang/String; = "HibyMusic_Login_Success"

.field public static N:Ljava/lang/String; = "HibyMusic_loginOut"

.field public static final O:Ljava/lang/String; = "SettingMenu"


# instance fields
.field public A:Z

.field public B:LP6/F1$t;

.field public C:Landroid/os/Handler;

.field public D:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public E:Landroid/widget/RelativeLayout;

.field public F:Lq/rorbin/badgeview/QBadgeView;

.field public G:Ljava/lang/String;

.field public H:LS7/c;

.field public I:LP6/V1;

.field public a:Landroid/content/Context;

.field public b:Landroid/widget/ImageView;

.field public c:Landroid/widget/TextView;

.field public d:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public e:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public f:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public g:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public h:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public i:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public j:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public k:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public l:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public m:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public n:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public o:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public p:Landroid/widget/ImageView;

.field public q:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public r:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public s:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public t:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public u:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public v:Lcom/auraudio/music/ui/widgets/SettingItem;

.field public w:Landroid/widget/Button;

.field public x:LP6/F1$o;

.field public y:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

.field public z:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LP6/F1;->A:Z

    .line 6
    .line 7
    new-instance v0, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LP6/F1;->C:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, LP6/F1;->F:Lq/rorbin/badgeview/QBadgeView;

    .line 16
    .line 17
    const-string v0, "https://otaserver.hiby.com/app/tv/getTvQrcodeInfo"

    .line 18
    .line 19
    iput-object v0, p0, LP6/F1;->G:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(LP6/F1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/F1;->w(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/F1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/F1;->x(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/F1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/F1;->J()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LP6/F1;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LP6/F1;)Lcom/auraudio/music/ui/widgets/SettingItem;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LP6/F1;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/F1;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LP6/F1;)Lq/rorbin/badgeview/QBadgeView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/F1;->F:Lq/rorbin/badgeview/QBadgeView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(LP6/F1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/F1;->F()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LP6/F1;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/F1;->p(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(LP6/F1;)Lcom/auraudio/music/ui/widgets/SettingItem;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LP6/F1;->K()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LP6/F1;->P()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LP6/F1;->M()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LP6/F1;->I()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LP6/F1;->O()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LP6/F1;->F:Lq/rorbin/badgeview/QBadgeView;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/UpdateTool;->isShowMenuBadge()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 v1, 0x8

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public C(LP6/F1$t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/F1;->B:LP6/F1$t;

    .line 2
    .line 3
    return-void
.end method

.method public final D(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 2
    .line 3
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v1, Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1, v0, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public E(Z)V
    .locals 3

    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object v0, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LP6/F1;->o:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "miku"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    if-nez p1, :cond_2

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v1, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const v2, 0x7f060353

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 99
    .line 100
    .line 101
    :cond_2
    iget-object v0, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 107
    .line 108
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 112
    .line 113
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 117
    .line 118
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, LP6/F1;->o:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 122
    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 126
    .line 127
    .line 128
    :cond_3
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 129
    .line 130
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->setBackground(Z)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final F()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/F1;->I:LP6/V1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, LP6/V1;->b:LP6/A;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, LP6/V1;

    .line 15
    .line 16
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-direct {v0, v1}, LP6/V1;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LP6/F1;->I:LP6/V1;

    .line 22
    .line 23
    invoke-virtual {v0}, LP6/V1;->m()LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final G()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public H()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/F1;->x:LP6/F1$o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LP6/F1;->x:LP6/F1$o;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final I()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/F1;->t:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SettingItemTool;->getAutoMatchString(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final J()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/F1;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x3

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const v1, 0x7f08039f

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v1, 0x7f080173

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final K()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "equalizer"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "preset"

    .line 21
    .line 22
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p0, v0}, LP6/F1;->p(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    iget-object v1, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object v0, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 72
    .line 73
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f13026d

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_0
    return-void
.end method

.method public L()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LP6/F1;->e:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v1, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 68
    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-object v1, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 115
    .line 116
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget-object v1, p0, LP6/F1;->j:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 134
    .line 135
    .line 136
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v1, p0, LP6/F1;->m:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_icon()Landroid/widget/ImageView;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 147
    .line 148
    .line 149
    return-void
.end method

.method public final M()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f13026d

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "Mseb_is_open"

    .line 28
    .line 29
    iget-object v3, p0, LP6/F1;->a:Landroid/content/Context;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-virtual {v0, v1, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedMSEBSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const v2, 0x7f1303fe

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    :goto_0
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 83
    .line 84
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :goto_2
    return-void
.end method

.method public N()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/F1;->J()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final O()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/F1;->v:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SettingItemTool;->getNotificationString(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final P()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f13026d

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "PEQ_ISOPEN"

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v0, v1, v3, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getInstance()Lcom/auraudio/music/soundeffect/SoundEffectManager;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectManager;->getSelectedPEQSoundEffectConfig()Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const v2, 0x7f1303fe

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/soundeffect/SoundEffectConfig;->getName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto :goto_1

    .line 70
    :cond_0
    :goto_0
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_1
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :goto_2
    return-void
.end method

.method public final Q()V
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
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/F1;->b:Landroid/widget/ImageView;

    .line 12
    .line 13
    const v1, 0x7f080304

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    new-instance v1, LP6/F1$j;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LP6/F1$j;-><init>(LP6/F1;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public R(Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const v0, 0x7f080304

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    new-instance v1, LP6/F1$c;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, LP6/F1$c;-><init>(LP6/F1;Landroid/widget/ImageView;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->userCover(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final S()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f13026d

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, LP6/F1$i;

    .line 28
    .line 29
    invoke-direct {v1, p0}, LP6/F1$i;-><init>(LP6/F1;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, LE5/r;->f(LE5/r$c;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final T()V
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
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 12
    .line 13
    const v1, 0x7f130778

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :goto_0
    iget-object v1, p0, LP6/F1;->c:Landroid/widget/TextView;

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final c(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, LP6/F1$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/F1$b;-><init>(LP6/F1;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final d(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LP6/F1$a;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LP6/F1$a;-><init>(LP6/F1;Landroid/view/ViewGroup;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final m(Lcom/auraudio/music/ui/widgets/SettingItem;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/SettingItem;->getSetting_item_sleeptime()Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LP6/F1;->q(Landroid/content/Context;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMaxWidth(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public n(Z)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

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
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 20
    .line 21
    const/high16 v3, 0x41700000    # 15.0f

    .line 22
    .line 23
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    int-to-float v3, v3

    .line 28
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 34
    .line 35
    .line 36
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    const v3, 0x7f130153

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const v3, 0x7f130265

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v2, LP6/F1$k;

    .line 59
    .line 60
    invoke-direct {v2, p0, p1, v0}, LP6/F1$k;-><init>(LP6/F1;ZLP6/A;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 67
    .line 68
    new-instance v1, LP6/F1$l;

    .line 69
    .line 70
    invoke-direct {v1, p0, v0}, LP6/F1$l;-><init>(LP6/F1;LP6/A;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LP6/A;->show()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final o()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, LP6/F1;->H:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f080304

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LT7/d;->e:LT7/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LW7/e;

    .line 39
    .line 40
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, LP6/F1;->H:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, LP6/F1;->H:LS7/c;

    .line 63
    .line 64
    return-object v0
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/UserLoginEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->isLogin()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p0}, LP6/F1;->Q()V

    .line 4
    invoke-virtual {p0}, LP6/F1;->T()V

    .line 5
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    move-result-object v0

    iput-object v0, p0, LP6/F1;->y:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->clearUser()V

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, LP6/F1;->Q()V

    .line 9
    invoke-virtual {p0}, LP6/F1;->T()V

    .line 10
    :cond_1
    :goto_0
    iget-object v0, p0, LP6/F1;->B:LP6/F1$t;

    if-eqz v0, :cond_2

    .line 11
    invoke-interface {v0, p1}, LP6/F1$t;->a(Lcom/auraudio/music/smartplayer/event/UserLoginEvent;)V

    :cond_2
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p0}, LP6/F1;->J()V

    return-void
.end method

.method public final p(I)Ljava/lang/String;
    .locals 1

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    goto :goto_0

    .line 6
    :pswitch_0
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 7
    .line 8
    const v0, 0x7f13027b

    .line 9
    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 17
    .line 18
    const v0, 0x7f130279

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :pswitch_2
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 27
    .line 28
    const v0, 0x7f130277

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    goto :goto_0

    .line 36
    :pswitch_3
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 37
    .line 38
    const v0, 0x7f130276

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :pswitch_4
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 47
    .line 48
    const v0, 0x7f130275

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_0

    .line 56
    :pswitch_5
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 57
    .line 58
    const v0, 0x7f130274

    .line 59
    .line 60
    .line 61
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    goto :goto_0

    .line 66
    :pswitch_6
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 67
    .line 68
    const v0, 0x7f130272

    .line 69
    .line 70
    .line 71
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    goto :goto_0

    .line 76
    :pswitch_7
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 77
    .line 78
    const v0, 0x7f130271

    .line 79
    .line 80
    .line 81
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    goto :goto_0

    .line 86
    :pswitch_8
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 87
    .line 88
    const v0, 0x7f130273

    .line 89
    .line 90
    .line 91
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :goto_0
    return-object p1

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final q(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    mul-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    div-int/lit8 p1, p1, 0x5

    .line 8
    .line 9
    return p1
.end method

.method public r()Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/F1;->v()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LP6/F1;->z:Landroid/view/View;

    .line 6
    .line 7
    return-object v0
.end method

.method public final s()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/F1;->E:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    new-instance v1, LP6/F1$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/F1$e;-><init>(LP6/F1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/F1;->E:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    new-instance v1, LP6/F1$f;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LP6/F1$f;-><init>(LP6/F1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LP6/F1;->D:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 22
    .line 23
    new-instance v1, LP6/F1$g;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LP6/F1$g;-><init>(LP6/F1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LP6/F1;->w:Landroid/widget/Button;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, LP6/F1;->c(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LP6/F1;->e:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 57
    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    iget-object v0, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, LP6/F1;->j:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, LP6/F1;->m:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 74
    .line 75
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 79
    .line 80
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 89
    .line 90
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, LP6/F1;->o:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 94
    .line 95
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 99
    .line 100
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, LP6/F1;->D:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 104
    .line 105
    invoke-virtual {p0, v0}, LP6/F1;->d(Landroid/view/ViewGroup;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final t(Landroid/view/View;)V
    .locals 5

    .line 1
    const v0, 0x7f0a0517

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 9
    .line 10
    iput-object v0, p0, LP6/F1;->q:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/SettingItem;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, LP6/F1$r;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LP6/F1$r;-><init>(LP6/F1;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LP6/F1;->q:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 29
    .line 30
    new-instance v2, LP6/F1$h;

    .line 31
    .line 32
    invoke-direct {v2, p0, v0}, LP6/F1$h;-><init>(LP6/F1;Lcom/kyleduo/switchbutton/SwitchButton;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    const-string v4, "ShowLyricSetting"

    .line 46
    .line 47
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {v0, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v0, LP6/F1$p;

    .line 55
    .line 56
    invoke-direct {v0, p0}, LP6/F1$p;-><init>(LP6/F1;)V

    .line 57
    .line 58
    .line 59
    const v1, 0x7f0a00cd

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 67
    .line 68
    iput-object v1, p0, LP6/F1;->t:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LP6/F1;->I()V

    .line 74
    .line 75
    .line 76
    const v1, 0x7f0a084c

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 84
    .line 85
    iput-object v1, p0, LP6/F1;->u:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    const v1, 0x7f0a05dd

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 98
    .line 99
    iput-object p1, p0, LP6/F1;->v:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, LP6/F1;->O()V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final u()V
    .locals 3

    .line 1
    new-instance v0, LP6/F1$q;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/F1$q;-><init>(LP6/F1;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LP6/F1;->e:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LP6/F1;->o:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v1, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v1, p0, LP6/F1;->j:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 46
    .line 47
    new-instance v2, LP6/F1$m;

    .line 48
    .line 49
    invoke-direct {v2, p0}, LP6/F1$m;-><init>(LP6/F1;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, LP6/F1;->b:Landroid/widget/ImageView;

    .line 56
    .line 57
    new-instance v2, LP6/F1$s;

    .line 58
    .line 59
    invoke-direct {v2, p0}, LP6/F1$s;-><init>(LP6/F1;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LP6/F1;->w:Landroid/widget/Button;

    .line 66
    .line 67
    new-instance v2, LP6/F1$n;

    .line 68
    .line 69
    invoke-direct {v2, p0}, LP6/F1$n;-><init>(LP6/F1;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object v1, p0, LP6/F1;->m:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 91
    .line 92
    new-instance v1, LP6/E1;

    .line 93
    .line 94
    invoke-direct {v1, p0}, LP6/E1;-><init>(LP6/F1;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final v()Landroid/view/View;
    .locals 7

    .line 1
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x7f0a07a9

    .line 8
    .line 9
    .line 10
    const v2, 0x7f0a07a8

    .line 11
    .line 12
    .line 13
    const v3, 0x7f0a07a7

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 20
    .line 21
    const v5, 0x7f0d0275

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v5, v4}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 30
    .line 31
    const v5, 0x7f0d0274

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v5, v4}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    check-cast v5, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    check-cast v6, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 55
    .line 56
    invoke-virtual {p0, v4}, LP6/F1;->m(Lcom/auraudio/music/ui/widgets/SettingItem;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v5}, LP6/F1;->m(Lcom/auraudio/music/ui/widgets/SettingItem;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v6}, LP6/F1;->m(Lcom/auraudio/music/ui/widgets/SettingItem;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_1

    .line 70
    .line 71
    invoke-virtual {p0, v0}, LP6/F1;->D(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    new-instance v4, Landroid/content/IntentFilter;

    .line 75
    .line 76
    invoke-direct {v4}, Landroid/content/IntentFilter;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v5, "eq_state_change"

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v5, "equalizer_enable"

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v5, p0, LP6/F1;->x:LP6/F1$o;

    .line 90
    .line 91
    if-nez v5, :cond_2

    .line 92
    .line 93
    new-instance v5, LP6/F1$o;

    .line 94
    .line 95
    invoke-direct {v5, p0}, LP6/F1$o;-><init>(LP6/F1;)V

    .line 96
    .line 97
    .line 98
    iput-object v5, p0, LP6/F1;->x:LP6/F1$o;

    .line 99
    .line 100
    iget-object v5, p0, LP6/F1;->a:Landroid/content/Context;

    .line 101
    .line 102
    if-eqz v5, :cond_2

    .line 103
    .line 104
    invoke-static {v5}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    iget-object v6, p0, LP6/F1;->x:LP6/F1$o;

    .line 109
    .line 110
    invoke-virtual {v5, v6, v4}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    iget-object v4, p0, LP6/F1;->a:Landroid/content/Context;

    .line 114
    .line 115
    invoke-static {v4}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    const/4 v5, 0x0

    .line 120
    if-eqz v4, :cond_3

    .line 121
    .line 122
    new-instance v4, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 123
    .line 124
    iget-object v6, p0, LP6/F1;->a:Landroid/content/Context;

    .line 125
    .line 126
    check-cast v6, Landroid/app/Activity;

    .line 127
    .line 128
    invoke-direct {v4, v6}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v4}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    const v6, 0x7f0a09b4

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    check-cast v6, Landroid/widget/LinearLayout;

    .line 147
    .line 148
    if-eqz v6, :cond_3

    .line 149
    .line 150
    invoke-virtual {v6, v5, v4, v5, v5}, Landroid/view/View;->setPadding(IIII)V

    .line 151
    .line 152
    .line 153
    :cond_3
    const v4, 0x7f0a050b

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    check-cast v4, Landroid/widget/ImageView;

    .line 161
    .line 162
    iput-object v4, p0, LP6/F1;->b:Landroid/widget/ImageView;

    .line 163
    .line 164
    invoke-virtual {p0}, LP6/F1;->Q()V

    .line 165
    .line 166
    .line 167
    const v4, 0x7f0a050e

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    check-cast v4, Landroid/widget/TextView;

    .line 175
    .line 176
    iput-object v4, p0, LP6/F1;->c:Landroid/widget/TextView;

    .line 177
    .line 178
    invoke-virtual {p0}, LP6/F1;->T()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, LP6/F1;->B()V

    .line 182
    .line 183
    .line 184
    const v4, 0x7f0a0a2c

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    check-cast v4, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 192
    .line 193
    iput-object v4, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 194
    .line 195
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    const/16 v6, 0x8

    .line 200
    .line 201
    if-eqz v4, :cond_4

    .line 202
    .line 203
    iget-object v4, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 204
    .line 205
    invoke-static {v4, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 206
    .line 207
    .line 208
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-eqz v4, :cond_5

    .line 213
    .line 214
    iget-object v4, p0, LP6/F1;->d:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 215
    .line 216
    invoke-static {v4, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 217
    .line 218
    .line 219
    :cond_5
    const v4, 0x7f0a07b2

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    check-cast v4, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 227
    .line 228
    iput-object v4, p0, LP6/F1;->e:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 229
    .line 230
    const v4, 0x7f0a015c

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    check-cast v4, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 238
    .line 239
    iput-object v4, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 240
    .line 241
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    if-eqz v4, :cond_6

    .line 246
    .line 247
    iget-object v4, p0, LP6/F1;->n:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 248
    .line 249
    invoke-static {v4, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 250
    .line 251
    .line 252
    :cond_6
    const v4, 0x7f0a0070

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    check-cast v4, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 260
    .line 261
    iput-object v4, p0, LP6/F1;->j:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 262
    .line 263
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    check-cast v3, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 268
    .line 269
    iput-object v3, p0, LP6/F1;->f:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 270
    .line 271
    invoke-virtual {p0}, LP6/F1;->K()V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    check-cast v2, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 279
    .line 280
    iput-object v2, p0, LP6/F1;->g:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 281
    .line 282
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenPEQ()Z

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    if-eqz v3, :cond_7

    .line 287
    .line 288
    const/4 v3, 0x0

    .line 289
    goto :goto_1

    .line 290
    :cond_7
    const/16 v3, 0x8

    .line 291
    .line 292
    :goto_1
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0}, LP6/F1;->P()V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 303
    .line 304
    iput-object v1, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 305
    .line 306
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenPEQ()Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_8

    .line 311
    .line 312
    iget-object v1, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 313
    .line 314
    invoke-static {v1, v5}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 315
    .line 316
    .line 317
    goto :goto_2

    .line 318
    :cond_8
    iget-object v1, p0, LP6/F1;->h:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 319
    .line 320
    invoke-static {v1, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 321
    .line 322
    .line 323
    :goto_2
    invoke-virtual {p0}, LP6/F1;->M()V

    .line 324
    .line 325
    .line 326
    const v1, 0x7f0a00c0

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 334
    .line 335
    iput-object v1, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 336
    .line 337
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    if-eqz v1, :cond_9

    .line 342
    .line 343
    iget-object v1, p0, LP6/F1;->k:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 344
    .line 345
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    :cond_9
    const v1, 0x7f0a000e

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 356
    .line 357
    iput-object v1, p0, LP6/F1;->l:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 358
    .line 359
    invoke-virtual {p0}, LP6/F1;->S()V

    .line 360
    .line 361
    .line 362
    const v1, 0x7f0a00ae

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 370
    .line 371
    iput-object v1, p0, LP6/F1;->o:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 372
    .line 373
    if-eqz v1, :cond_a

    .line 374
    .line 375
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 376
    .line 377
    .line 378
    :cond_a
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsProHomeApp()Z

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    if-eqz v1, :cond_b

    .line 383
    .line 384
    const v1, 0x7f0a01ca

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-static {v1, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 392
    .line 393
    .line 394
    :cond_b
    const v1, 0x7f0a07a6

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 402
    .line 403
    iput-object v1, p0, LP6/F1;->m:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 404
    .line 405
    invoke-static {}, Lcom/auraudio/music/tools/UpdateTool;->isShowMenuBadge()Z

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    if-eqz v1, :cond_c

    .line 410
    .line 411
    new-instance v1, Lq/rorbin/badgeview/QBadgeView;

    .line 412
    .line 413
    iget-object v2, p0, LP6/F1;->a:Landroid/content/Context;

    .line 414
    .line 415
    invoke-direct {v1, v2}, Lq/rorbin/badgeview/QBadgeView;-><init>(Landroid/content/Context;)V

    .line 416
    .line 417
    .line 418
    iput-object v1, p0, LP6/F1;->F:Lq/rorbin/badgeview/QBadgeView;

    .line 419
    .line 420
    iget-object v2, p0, LP6/F1;->m:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 421
    .line 422
    invoke-virtual {v1, v2}, Lq/rorbin/badgeview/QBadgeView;->c(Landroid/view/View;)Lq/rorbin/badgeview/a;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    const-string v2, "NEW"

    .line 427
    .line 428
    invoke-interface {v1, v2}, Lq/rorbin/badgeview/a;->e(Ljava/lang/String;)Lq/rorbin/badgeview/a;

    .line 429
    .line 430
    .line 431
    move-result-object v1

    .line 432
    const/high16 v2, 0x40c00000    # 6.0f

    .line 433
    .line 434
    const/4 v3, 0x1

    .line 435
    invoke-interface {v1, v2, v3}, Lq/rorbin/badgeview/a;->w(FZ)Lq/rorbin/badgeview/a;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    const v2, 0x800015

    .line 440
    .line 441
    .line 442
    invoke-interface {v1, v2}, Lq/rorbin/badgeview/a;->p(I)Lq/rorbin/badgeview/a;

    .line 443
    .line 444
    .line 445
    :cond_c
    const v1, 0x7f0a069b

    .line 446
    .line 447
    .line 448
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 453
    .line 454
    iput-object v1, p0, LP6/F1;->i:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 455
    .line 456
    const v1, 0x7f0a031d

    .line 457
    .line 458
    .line 459
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    check-cast v1, Landroid/widget/Button;

    .line 464
    .line 465
    iput-object v1, p0, LP6/F1;->w:Landroid/widget/Button;

    .line 466
    .line 467
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 468
    .line 469
    .line 470
    move-result v1

    .line 471
    if-eqz v1, :cond_d

    .line 472
    .line 473
    const v1, 0x7f0a0782

    .line 474
    .line 475
    .line 476
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 481
    .line 482
    iput-object v1, p0, LP6/F1;->D:Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 483
    .line 484
    const v1, 0x7f0a050a

    .line 485
    .line 486
    .line 487
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 488
    .line 489
    .line 490
    move-result-object v1

    .line 491
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 492
    .line 493
    iput-object v1, p0, LP6/F1;->E:Landroid/widget/RelativeLayout;

    .line 494
    .line 495
    invoke-virtual {p0}, LP6/F1;->s()V

    .line 496
    .line 497
    .line 498
    :cond_d
    const v1, 0x7f0a07b3

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    check-cast v1, Lcom/auraudio/music/ui/widgets/SettingItem;

    .line 506
    .line 507
    if-eqz v1, :cond_e

    .line 508
    .line 509
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 510
    .line 511
    .line 512
    new-instance v2, LP6/D1;

    .line 513
    .line 514
    invoke-direct {v2, p0}, LP6/D1;-><init>(LP6/F1;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 518
    .line 519
    .line 520
    :cond_e
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 521
    .line 522
    .line 523
    move-result v1

    .line 524
    if-eqz v1, :cond_f

    .line 525
    .line 526
    invoke-virtual {p0, v0}, LP6/F1;->t(Landroid/view/View;)V

    .line 527
    .line 528
    .line 529
    :cond_f
    invoke-virtual {p0}, LP6/F1;->u()V

    .line 530
    .line 531
    .line 532
    const v1, 0x7f0a0234

    .line 533
    .line 534
    .line 535
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    check-cast v1, Landroid/widget/ImageView;

    .line 540
    .line 541
    iput-object v1, p0, LP6/F1;->p:Landroid/widget/ImageView;

    .line 542
    .line 543
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    if-eqz v1, :cond_10

    .line 548
    .line 549
    iget-object v1, p0, LP6/F1;->p:Landroid/widget/ImageView;

    .line 550
    .line 551
    invoke-static {v1, v6}, Lcom/auraudio/music/tools/Util;->setViewVisibility(Landroid/view/View;I)V

    .line 552
    .line 553
    .line 554
    :cond_10
    invoke-virtual {p0}, LP6/F1;->J()V

    .line 555
    .line 556
    .line 557
    iget-object v1, p0, LP6/F1;->p:Landroid/widget/ImageView;

    .line 558
    .line 559
    new-instance v2, LP6/F1$d;

    .line 560
    .line 561
    invoke-direct {v2, p0}, LP6/F1$d;-><init>(LP6/F1;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 565
    .line 566
    .line 567
    return-object v0
.end method

.method public final synthetic w(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 9
    .line 10
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    iget-object v1, p0, LP6/F1;->a:Landroid/content/Context;

    .line 13
    .line 14
    const-class v2, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic x(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v1, Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LP6/F1;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public y(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/F1;->I:LP6/V1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p1, LP6/V1;->b:LP6/A;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LP6/F1;->I:LP6/V1;

    .line 14
    .line 15
    invoke-virtual {p1}, LP6/V1;->m()LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, LP6/F1;->I:LP6/V1;

    .line 24
    .line 25
    invoke-virtual {p0}, LP6/F1;->F()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public z()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/F1;->G()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
