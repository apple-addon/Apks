.class public Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;
    }
.end annotation


# static fields
.field public static final INTENT_BD_CONFIG:Ljava/lang/String; = "bdConfig"


# instance fields
.field private clientConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
            ">;"
        }
    .end annotation
.end field

.field private mActivity:Landroid/app/Activity;

.field private mView:Lt5/n$a;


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

.method public static synthetic a(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->lambda$getItemList$1(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->lambda$initDialogContentUI$0(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->lambda$getItemList$2(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V

    return-void
.end method

.method private doAddServer(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance p1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string p2, ""

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;->setId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 37
    .line 38
    const/4 p2, 0x0

    .line 39
    invoke-interface {p1, p2, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;->getId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const/4 v1, 0x0

    .line 73
    :goto_0
    if-nez v1, :cond_3

    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    iput-object p1, v1, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;->accessToken:Ljava/lang/String;

    .line 77
    .line 78
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->persisClientConfigs(Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 84
    .line 85
    iget-object p2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {p1, p2}, Lt5/n$a;->f(Ljava/util/List;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method private getItemList(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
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
    iget-object v2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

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
    new-instance v3, Lcom/auraudio/music/Presenter/k1;

    .line 18
    .line 19
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/k1;-><init>(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V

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
    iget-object v2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    const v3, 0x7f1301de

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lcom/auraudio/music/Presenter/l1;

    .line 43
    .line 44
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/Presenter/l1;-><init>(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V

    .line 45
    .line 46
    .line 47
    const p1, 0x7f0803e5

    .line 48
    .line 49
    .line 50
    invoke-direct {v1, p1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;-><init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    return-object v0
.end method

.method private initData()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->loadConfigs()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lt5/n$a;->f(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private initDialogContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V
    .locals 3

    .line 1
    invoke-direct {p0, p4}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->getItemList(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)Ljava/util/List;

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
    new-instance p1, Lcom/auraudio/music/Presenter/j1;

    .line 34
    .line 35
    invoke-direct {p1, p4, p2}, Lcom/auraudio/music/Presenter/j1;-><init>(Ljava/util/List;LP6/A;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private synthetic lambda$getItemList$1(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->toBcs(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getItemList$2(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->loginOut(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->persisClientConfigs(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lt5/n$a;->f(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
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

.method public static loadConfigs()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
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
    const-string v1, "persisBdConfigs"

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
    new-instance v2, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$1;

    .line 29
    .line 30
    invoke-direct {v2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$1;-><init>()V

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

.method public static persisClientConfigs(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;",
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
    const-string v1, "persisBdConfigs"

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

.method private toBcs(Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v1, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickServerAddButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/n$a;->Z0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onDestroy()V
    .locals 0

    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 2
    .line 3
    const-string p2, ""

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lt5/n$a;->Z0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->showOptionMenu(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onItemOptionClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->showOptionMenu(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->initData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onServerAdded(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->doAddServer(Ljava/lang/String;Ljava/lang/String;)V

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

.method public setView(Lt5/n$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mView:Lt5/n$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->initData()V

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->clientConfigs:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;

    .line 42
    .line 43
    iget-object v1, p2, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;->accessToken:Ljava/lang/String;

    .line 44
    .line 45
    invoke-direct {p0, p1, v0, v1, p2}, Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter;->initDialogContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Lcom/auraudio/music/Presenter/BaiduCloudListActivityPresenter$ClientConfig;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, LP6/A;->show()V

    .line 49
    .line 50
    .line 51
    return-void
.end method
