.class public Lcom/auraudio/music/onlinesource/sonyhires/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/c$n;,
        Lcom/auraudio/music/onlinesource/sonyhires/c$l;,
        Lcom/auraudio/music/onlinesource/sonyhires/c$m;,
        Lcom/auraudio/music/onlinesource/sonyhires/c$k;
    }
.end annotation


# static fields
.field public static q:Lcom/auraudio/music/onlinesource/sonyhires/c; = null

.field public static r:I = 0x3c


# instance fields
.field public a:Lcom/auraudio/music/onlinesource/sonyhires/c$n;

.field public b:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public c:Z

.field public d:Z

.field public e:LP6/A;

.field public f:Landroid/app/Dialog;

.field public g:J

.field public h:Ljava/lang/String;

.field public i:Z

.field public j:J

.field public k:I

.field public l:Ljava/lang/String;

.field public m:Ljava/text/SimpleDateFormat;

.field public n:LP6/A;

.field public o:LP6/A;

.field public p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->h:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->i:Z

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    iput-wide v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->j:J

    .line 17
    .line 18
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->k:I

    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->l:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 23
    .line 24
    const-string v1, "yyyy-MM-dd HH:mm:ss"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->m:Ljava/text/SimpleDateFormat;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->B()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->M()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static synthetic G(Landroid/app/Activity;ILP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p3, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyVipInfoActivity;

    .line 4
    .line 5
    invoke-direct {p3, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "startGrade"

    .line 9
    .line 10
    invoke-virtual {p3, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic H(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->F(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Landroid/app/Activity;ILP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->G(Landroid/app/Activity;ILP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->D(Landroid/content/Context;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->I(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->E(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic f(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->H(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(Lcom/auraudio/music/onlinesource/sonyhires/c;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic j(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->R(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/onlinesource/sonyhires/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/onlinesource/sonyhires/c;)Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic n(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic o(Lcom/auraudio/music/onlinesource/sonyhires/c;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic p(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->s(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/onlinesource/sonyhires/c;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->g:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic r(Lcom/auraudio/music/onlinesource/sonyhires/c;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static w(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/webkit/CookieSyncManager;->createInstance(Landroid/content/Context;)Landroid/webkit/CookieSyncManager;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/webkit/CookieManager;->removeSessionCookie()V

    .line 13
    .line 14
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v1, 0x16

    .line 18
    .line 19
    if-lt v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Landroid/webkit/CookieManager;->removeAllCookies(Landroid/webkit/ValueCallback;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/webkit/CookieManager;->flush()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroid/webkit/CookieManager;->removeAllCookie()V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Landroid/webkit/CookieSyncManager;->getInstance()Landroid/webkit/CookieSyncManager;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Landroid/webkit/CookieSyncManager;->sync()V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-static {}, Landroid/webkit/WebStorage;->getInstance()Landroid/webkit/WebStorage;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Landroid/webkit/WebStorage;->deleteAllData()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static z()Lcom/auraudio/music/onlinesource/sonyhires/c;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/onlinesource/sonyhires/c;->q:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/onlinesource/sonyhires/c;->q:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/onlinesource/sonyhires/c;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/onlinesource/sonyhires/c;->q:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/onlinesource/sonyhires/c;->q:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$n;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$n;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/c$n;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$b;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$n;

    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$n;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$n;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public C()Z
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->hasLogin()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isBindSonyHires()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :goto_0
    return v0
.end method

.method public final synthetic D(Landroid/content/Context;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p1, Landroid/app/Activity;

    .line 6
    .line 7
    const-string v0, "sonyHires"

    .line 8
    .line 9
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 13
    .line 14
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic E(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    iput-boolean p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->d:Z

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->u(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 8
    .line 9
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic F(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    iput-boolean p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->d:Z

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->v(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 8
    .line 9
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic I(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const p2, 0x7f130158

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move-object v0, v1

    .line 58
    move-object v2, v0

    .line 59
    :cond_2
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v4, "url"

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isMobile()Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/c$j;

    .line 95
    .line 96
    move-object v5, v3

    .line 97
    move-object v6, p0

    .line 98
    move-object v7, p1

    .line 99
    move-object v9, p3

    .line 100
    move-object v10, p2

    .line 101
    invoke-direct/range {v5 .. v10}, Lcom/auraudio/music/onlinesource/sonyhires/c$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, p2, v0, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getTrackPlayUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public K(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    const p2, 0x7f130158

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$d;

    .line 19
    .line 20
    invoke-direct {v0, p0, p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, p3, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->J(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public L(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/user/Callback<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const p2, 0x7f130158

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/c$c;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/c$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final M()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$m;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "android.net.wifi.WIFI_AP_STATE_CHANGED"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 32
    .line 33
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public N(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x60

    .line 18
    .line 19
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    const-string v1, "\u6e29\u99a8\u63d0\u793a"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Landroid/widget/TextView;

    .line 38
    .line 39
    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    const v1, 0x7f130642

    .line 43
    .line 44
    .line 45
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    const/high16 v1, 0x41200000    # 10.0f

    .line 53
    .line 54
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 59
    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 63
    .line 64
    .line 65
    const/high16 v1, 0x41700000    # 15.0f

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 68
    .line 69
    .line 70
    const v1, -0x777778

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 82
    .line 83
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 84
    .line 85
    const-string v1, "\u53d6\u6d88"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 91
    .line 92
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 93
    .line 94
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/c$a;

    .line 95
    .line 96
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 103
    .line 104
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 105
    .line 106
    const-string v1, "\u786e\u5b9a"

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 112
    .line 113
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 114
    .line 115
    new-instance v1, Lh6/u;

    .line 116
    .line 117
    invoke-direct {v1, p0, p1}, Lh6/u;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->o:LP6/A;

    .line 124
    .line 125
    invoke-virtual {p1}, LP6/A;->show()V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public O(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->d:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 26
    .line 27
    new-instance v1, LP6/A;

    .line 28
    .line 29
    const v2, 0x7f140154

    .line 30
    .line 31
    .line 32
    const/16 v3, 0x60

    .line 33
    .line 34
    invoke-direct {v1, p1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 44
    .line 45
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 46
    .line 47
    const-string v2, "\u6e29\u99a8\u63d0\u793a"

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    const v2, 0x7f130642

    .line 58
    .line 59
    .line 60
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    const/high16 v2, 0x41200000    # 10.0f

    .line 68
    .line 69
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 77
    .line 78
    .line 79
    const/high16 v0, 0x41700000    # 15.0f

    .line 80
    .line 81
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 82
    .line 83
    .line 84
    const v0, -0x777778

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 96
    .line 97
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 98
    .line 99
    const-string v1, "\u6ce8\u518c"

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 105
    .line 106
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 107
    .line 108
    const-string v1, "\u767b\u5f55"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 114
    .line 115
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 116
    .line 117
    new-instance v1, Lh6/y;

    .line 118
    .line 119
    invoke-direct {v1, p0, p1, p2}, Lh6/y;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 126
    .line 127
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 128
    .line 129
    new-instance v1, Lh6/z;

    .line 130
    .line 131
    invoke-direct {v1, p0, p1, p2}, Lh6/z;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 138
    .line 139
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$e;

    .line 140
    .line 141
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v0}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->e:LP6/A;

    .line 148
    .line 149
    invoke-virtual {p1}, LP6/A;->show()V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public P(Landroid/app/Activity;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    const v2, 0x7f1306da

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const/16 v2, 0xc8

    .line 33
    .line 34
    if-ne p2, v2, :cond_0

    .line 35
    .line 36
    const v2, 0x7f130644

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const v2, 0x7f130638

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const/high16 v2, 0x41200000    # 10.0f

    .line 51
    .line 52
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 61
    .line 62
    .line 63
    const/high16 v2, 0x41700000    # 15.0f

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 66
    .line 67
    .line 68
    const v2, -0x777778

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 78
    .line 79
    const v2, 0x7f1300ec

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 83
    .line 84
    .line 85
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 86
    .line 87
    const v2, 0x7f13049c

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 94
    .line 95
    new-instance v2, Lh6/w;

    .line 96
    .line 97
    invoke-direct {v2, p1, p2, v0}, Lh6/w;-><init>(Landroid/app/Activity;ILP6/A;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 104
    .line 105
    new-instance p2, Lh6/x;

    .line 106
    .line 107
    invoke-direct {p2, v0}, Lh6/x;-><init>(LP6/A;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, LP6/A;->show()V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public Q(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f140154

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x5e

    .line 18
    .line 19
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 29
    .line 30
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 31
    .line 32
    const v1, 0x7f1306da

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroid/widget/TextView;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    const v1, 0x7f130516

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    const/high16 v1, 0x41200000    # 10.0f

    .line 58
    .line 59
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x0

    .line 67
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 68
    .line 69
    .line 70
    const/high16 p1, 0x41700000    # 15.0f

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 73
    .line 74
    .line 75
    const p1, -0x777778

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 82
    .line 83
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 87
    .line 88
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 89
    .line 90
    const v0, 0x7f13049c

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 97
    .line 98
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 99
    .line 100
    new-instance v0, Lh6/v;

    .line 101
    .line 102
    invoke-direct {v0, p0}, Lh6/v;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->n:LP6/A;

    .line 109
    .line 110
    invoke-virtual {p1}, LP6/A;->show()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final R(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const v1, 0x7f13036d

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, "......"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p1, v0}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public S()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->p:Lcom/auraudio/music/onlinesource/sonyhires/c$m;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final s(Ljava/lang/String;)V
    .locals 12

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->g:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->j:J

    .line 9
    .line 10
    long-to-int v1, v0

    .line 11
    div-int/lit16 v1, v1, 0x3e8

    .line 12
    .line 13
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->k:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->m:Ljava/text/SimpleDateFormat;

    .line 16
    .line 17
    new-instance v1, Ljava/util/Date;

    .line 18
    .line 19
    iget-wide v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->g:J

    .line 20
    .line 21
    invoke-direct {v1, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v9

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->l:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->m:Ljava/text/SimpleDateFormat;

    .line 31
    .line 32
    new-instance v1, Ljava/util/Date;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    move-object v7, v0

    .line 60
    move-object v6, v1

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-string v0, ""

    .line 63
    .line 64
    move-object v6, v0

    .line 65
    move-object v7, v6

    .line 66
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->h:Ljava/lang/String;

    .line 71
    .line 72
    iget v8, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->k:I

    .line 73
    .line 74
    move-object v11, p1

    .line 75
    invoke-virtual/range {v4 .. v11}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->addPlayRecord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "skip"

    .line 79
    .line 80
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 87
    .line 88
    .line 89
    move-result-wide v0

    .line 90
    iput-wide v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->g:J

    .line 91
    .line 92
    :cond_1
    return-void
.end method

.method public t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 2

    .line 1
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f130158

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/lang/Exception;

    .line 14
    .line 15
    const-string v0, "not network"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->onError(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->hasLogin()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isBindSonyHires()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->b:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/c$b;

    .line 54
    .line 55
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;Landroid/app/Activity;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateSonyVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/4 p1, 0x1

    .line 63
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->c:Z

    .line 64
    .line 65
    invoke-interface {p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->isLogin()V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance p1, Ljava/lang/Exception;

    .line 78
    .line 79
    const-string v0, "not login"

    .line 80
    .line 81
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->onError(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    return-void
.end method

.method public final u(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "http://connect-test.sonyselect.cn/oauth/authorize?response_type=code&client_id=hibymusic&redirect_uri=https://auraudioservertest.hiby.com"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "https://connect.sonyselect.com.cn/oauth/authorize?response_type=code&client_id=FD73642B7F4&redirect_uri=https://auraudioserver.auraudio.com"

    .line 11
    .line 12
    :goto_0
    new-instance v1, LP6/N0;

    .line 13
    .line 14
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/c$f;

    .line 15
    .line 16
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 17
    .line 18
    .line 19
    const v3, 0x7f140154

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, p1, v0, v2, v3}, LP6/N0;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/c$g;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final v(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "http://connect-test.sonyselect.cn/oauth/register.html?client_id=hibymusic&redirect_uri=https://auraudioservertest.hiby.com"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "https://connect.sonyselect.com.cn/oauth/register.html?client_id=FD73642B7F4&redirect_uri=https://auraudioserver.auraudio.com"

    .line 11
    .line 12
    :goto_0
    new-instance v1, LP6/N0;

    .line 13
    .line 14
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/c$h;

    .line 15
    .line 16
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 17
    .line 18
    .line 19
    const v3, 0x7f140154

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, p1, v0, v2, v3}, LP6/N0;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/N0$a;I)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/c$i;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/onlinesource/sonyhires/c$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final x()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->f:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method public y()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/c;->i:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v0, "pause"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->s(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/c;->S()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
