.class public Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/q0;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mView:Lt5/q0$a;

.field private webdavConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc7/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->lambda$initDialogContentUI$0(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->lambda$getItemList$3(Lc7/n;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->lambda$getItemList$1(Lc7/n;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->lambda$getItemList$2(Lc7/n;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private doAddServer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    move-object v0, p5

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p6

    .line 6
    move v5, p4

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->saveWebDavConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lt5/q0$a;->f(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private getItemList(Lc7/n;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc7/n;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    const v3, 0x7f1301a4

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Lcom/auraudio/music/Presenter/P5;

    .line 18
    .line 19
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/P5;-><init>(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;)V

    .line 20
    .line 21
    .line 22
    const v4, 0x7f080218

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    const v3, 0x7f13024b

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lcom/auraudio/music/Presenter/Q5;

    .line 43
    .line 44
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/Q5;-><init>(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;)V

    .line 45
    .line 46
    .line 47
    const v4, 0x7f08029d

    .line 48
    .line 49
    .line 50
    invoke-direct {v1, v4, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    const v3, 0x7f1301de

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    new-instance v3, Lcom/auraudio/music/Presenter/R5;

    .line 68
    .line 69
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/R5;-><init>(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;)V

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0803e5

    .line 73
    .line 74
    .line 75
    invoke-direct {v1, p1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    return-object v0
.end method

.method private initData()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->loadWebdavConfigs()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lt5/q0$a;->f(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private initDialogContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Lc7/n;)V
    .locals 3

    .line 1
    invoke-direct {p0, p4}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->getItemList(Lc7/n;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p2}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0a0258

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/widget/ListView;

    .line 17
    .line 18
    iget-object v1, p2, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Lcom/auraudio/music/ui/adapters/DialogAdapter2;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-direct {p3, p1, p4, v1, v2}, Lcom/auraudio/music/ui/adapters/DialogAdapter2;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Lcom/auraudio/music/Presenter/O5;

    .line 34
    .line 35
    invoke-direct {p1, p4, p2}, Lcom/auraudio/music/Presenter/O5;-><init>(Ljava/util/List;LP6/A;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private synthetic lambda$getItemList$1(Lc7/n;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->toWebDav(Lc7/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getItemList$2(Lc7/n;Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lc7/n;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lc7/n;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lc7/n;->d()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lc7/n;->c()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {p1}, Lc7/n;->b()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {p1}, Lc7/n;->g()Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-interface/range {v0 .. v6}, Lt5/q0$a;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private synthetic lambda$getItemList$3(Lc7/n;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->persisWebDavConfigs(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p1, p2}, Lt5/q0$a;->f(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$initDialogContentUI$0(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->onClickListener:Landroid/view/View$OnClickListener;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static loadWebdavConfigs()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc7/n;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "webdavConfigs"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter$1;

    .line 29
    .line 30
    invoke-direct {v2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter$1;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    return-object v0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public static persisWebDavConfigs(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lc7/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/google/gson/Gson;

    .line 14
    .line 15
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v1, "webdavConfigs"

    .line 23
    .line 24
    invoke-interface {v0, v1, p0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static saveWebDavConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/List<",
            "Lc7/n;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->loadWebdavConfigs()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance p0, Lc7/n$a;

    .line 12
    .line 13
    invoke-direct {p0}, Lc7/n$a;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lc7/n$a;->i(Ljava/lang/String;)Lc7/n$a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0, p2}, Lc7/n$a;->f(Ljava/lang/String;)Lc7/n$a;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0, p3}, Lc7/n$a;->h(Ljava/lang/String;)Lc7/n$a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lc7/n$a;->e()Lc7/n;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance p1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string p2, ""

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 43
    .line 44
    .line 45
    move-result-wide p2

    .line 46
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0, p1}, Lc7/n;->l(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p4}, Lc7/n;->j(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p5}, Lc7/n;->k(Z)V

    .line 60
    .line 61
    .line 62
    const/4 p1, 0x0

    .line 63
    invoke-interface {v0, p1, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lc7/n;

    .line 82
    .line 83
    invoke-virtual {v2}, Lc7/n;->c()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    invoke-virtual {v2, p1}, Lc7/n;->n(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, p2}, Lc7/n;->i(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, p3}, Lc7/n;->m(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, p4}, Lc7/n;->j(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, p5}, Lc7/n;->k(Z)V

    .line 106
    .line 107
    .line 108
    :cond_2
    :goto_0
    invoke-static {v0}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->persisWebDavConfigs(Ljava/util/List;)V

    .line 109
    .line 110
    .line 111
    return-object v0
.end method

.method private toWebDav(Lc7/n;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/WebdavActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "INTENT_WEBDAV_CONFIG_ID"

    .line 11
    .line 12
    invoke-virtual {p1}, Lc7/n;->c()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickServerAddButton()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 2
    .line 3
    const-string v5, ""

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const-string v1, ""

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    const-string v3, ""

    .line 11
    .line 12
    const-string v4, ""

    .line 13
    .line 14
    invoke-interface/range {v0 .. v6}, Lt5/q0$a;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lc7/n;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->toWebDav(Lc7/n;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->showOptionMenu(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onItemOptionClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->showOptionMenu(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->initData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onServerAdded(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->doAddServer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public setView(Lt5/q0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mView:Lt5/q0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->initData()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public showOptionMenu(Landroid/content/Context;I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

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
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->webdavConfigs:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lc7/n;

    .line 42
    .line 43
    invoke-virtual {p2}, Lc7/n;->b()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-direct {p0, p1, v0, v1, p2}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->initDialogContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Lc7/n;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, LP6/A;->show()V

    .line 51
    .line 52
    .line 53
    return-void
.end method
