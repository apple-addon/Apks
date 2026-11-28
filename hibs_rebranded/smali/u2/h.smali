.class public Lu2/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu2/h$d;,
        Lu2/h$e;,
        Lu2/h$f;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String; = "failed"

.field public static final j:Ljava/lang/String; = "scheme_failed"


# instance fields
.field public a:Landroid/app/Activity;

.field public volatile b:Lcom/alipay/android/app/IAlixPay;

.field public final c:Ljava/lang/Object;

.field public d:Z

.field public e:Lu2/h$f;

.field public final f:Ls2/a;

.field public g:Z

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ls2/a;Lu2/h$f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/alipay/android/app/IAlixPay;

    .line 5
    .line 6
    iput-object v0, p0, Lu2/h;->c:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lu2/h;->g:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lu2/h;->h:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p1, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 15
    .line 16
    iput-object p2, p0, Lu2/h;->f:Ls2/a;

    .line 17
    .line 18
    iput-object p3, p0, Lu2/h;->e:Lu2/h$f;

    .line 19
    .line 20
    const-string p1, "mspl"

    .line 21
    .line 22
    const-string p2, "alipaySdk"

    .line 23
    .line 24
    invoke-static {p1, p2}, Lu2/e;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic b(Lu2/h;Lcom/alipay/android/app/IAlixPay;)Lcom/alipay/android/app/IAlixPay;
    .locals 0

    .line 1
    iput-object p1, p0, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic g(Lu2/h;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lu2/h;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic h(Lu2/h;)Ls2/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lu2/h;->f:Ls2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static k(Ljava/lang/String;Landroid/content/Context;Ls2/a;)Z
    .locals 5

    .line 1
    const-string v0, "BSADetectFail"

    .line 2
    .line 3
    const-string v1, "biz"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v4, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity"

    .line 12
    .line 13
    invoke-virtual {v3, p0, v4}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v3, p0, v2}, Landroid/content/Intent;->resolveActivityInfo(Landroid/content/pm/PackageManager;I)Landroid/content/pm/ActivityInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    invoke-static {p2, v1, v0}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    return v2

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :goto_0
    invoke-static {p2, v1, v0, p0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    return v2
.end method

.method public static synthetic l(Lu2/h;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(Lu2/h;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lu2/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic n(Lu2/h;)Lu2/h$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lu2/h;->e:Lu2/h$f;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ls2/a;)Landroid/util/Pair;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ls2/a;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p3

    .line 2
    new-instance v4, Landroid/content/Intent;

    invoke-direct {v4}, Landroid/content/Intent;-><init>()V

    move-object/from16 v0, p2

    .line 3
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    invoke-static/range {p2 .. p2}, Lu2/n;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    const-string v0, "biz"

    const-string v7, "PgBindStarting"

    .line 6
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, ""

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v9, "|"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v9, 0x0

    if-eqz v2, :cond_0

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v10

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v3, v0, v7, v8}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v7, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v7}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    :try_start_0
    invoke-static {}, Lg2/a;->J()Lg2/a;

    move-result-object v0

    invoke-virtual {v0}, Lg2/a;->p()Z

    move-result v0

    if-nez v0, :cond_2

    .line 9
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v7, "biz"

    const-string v8, "stSrv"

    if-eqz v0, :cond_1

    .line 10
    :try_start_1
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    const-string v0, "null"

    :goto_1
    :try_start_2
    invoke-static {v3, v7, v8, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    :cond_2
    const-string v0, "biz"

    const-string v7, "stSrv"

    const-string v8, "skipped"

    .line 11
    invoke-static {v3, v0, v7, v8}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :goto_2
    :try_start_3
    const-string v7, "biz"

    const-string v8, "TryStartServiceEx"

    .line 12
    invoke-static {v3, v7, v8, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    :goto_3
    invoke-static {}, Lg2/a;->J()Lg2/a;

    move-result-object v0

    invoke-virtual {v0}, Lg2/a;->l()Z

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_3

    const-string v0, "biz"

    const-string v8, "bindFlg"

    const-string v10, "imp"

    .line 14
    invoke-static {v3, v0, v8, v10}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v0, 0x41

    goto :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_18

    :cond_3
    const/4 v0, 0x1

    .line 15
    :goto_4
    new-instance v8, Lu2/h$e;

    const/4 v10, 0x0

    invoke-direct {v8, v1, v10}, Lu2/h$e;-><init>(Lu2/h;Lu2/h$a;)V

    .line 16
    iget-object v11, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v11

    invoke-virtual {v11, v4, v8, v0}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v0, :cond_13

    .line 17
    iget-object v4, v1, Lu2/h;->c:Ljava/lang/Object;

    monitor-enter v4

    .line 18
    :try_start_4
    iget-object v0, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-nez v0, :cond_4

    .line 19
    :try_start_5
    iget-object v0, v1, Lu2/h;->c:Ljava/lang/Object;

    invoke-static {}, Lg2/a;->J()Lg2/a;

    move-result-object v11

    invoke-virtual {v11}, Lg2/a;->s()I

    move-result v11

    int-to-long v11, v11

    invoke-virtual {v0, v11, v12}, Ljava/lang/Object;->wait(J)V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception v0

    goto/16 :goto_17

    :catch_0
    move-exception v0

    :try_start_6
    const-string v11, "biz"

    const-string v12, "BindWaitTimeoutEx"

    .line 20
    invoke-static {v3, v11, v12, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    :cond_4
    :goto_5
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 22
    iget-object v4, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    if-nez v4, :cond_6

    :try_start_7
    const-string v0, "biz"

    const-string v5, "ClientBindFailed"

    const-string v6, ""

    .line 23
    invoke-static {v3, v0, v5, v6}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    const-string v0, "alipaySdk"

    const-string v5, "bindServiceTimeout"

    .line 24
    :try_start_8
    iget-object v6, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v7, v1, Lu2/h;->f:Ls2/a;

    invoke-static {v0, v5, v6, v7}, Lu2/n;->u(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 25
    new-instance v5, Landroid/util/Pair;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    const-string v0, "failed"

    :try_start_9
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v5, v0, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 26
    :try_start_a
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v8}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    goto :goto_6

    :catchall_3
    move-exception v0

    .line 27
    invoke-static {v0}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 28
    :goto_6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "biz"

    const-string v6, "PgBindEnd"

    invoke-static {v3, v4, v6, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v4, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v4}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    iput-object v10, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 31
    iget-boolean v0, v1, Lu2/h;->d:Z

    if-eqz v0, :cond_5

    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    if-eqz v0, :cond_5

    .line 32
    invoke-virtual {v0, v9}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 33
    iput-boolean v9, v1, Lu2/h;->d:Z

    :cond_5
    return-object v5

    :catchall_4
    move-exception v0

    move-object v6, v8

    goto/16 :goto_11

    .line 34
    :cond_6
    :try_start_b
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v11
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    const-string v0, "biz"

    const-string v13, "PgBinded"

    .line 35
    :try_start_c
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, ""

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-static {v3, v0, v13, v14}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    iget-object v0, v1, Lu2/h;->e:Lu2/h$f;

    if-eqz v0, :cond_7

    .line 37
    invoke-interface {v0}, Lu2/h$f;->b()V

    .line 38
    :cond_7
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getRequestedOrientation()I

    move-result v0

    if-nez v0, :cond_8

    .line 39
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0, v7}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 40
    iput-boolean v7, v1, Lu2/h;->d:Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 41
    :cond_8
    :try_start_d
    invoke-interface {v4}, Lcom/alipay/android/app/IAlixPay;->getVersion()I

    move-result v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    goto :goto_7

    :catchall_5
    move-exception v0

    move-object v7, v0

    .line 42
    :try_start_e
    invoke-static {v7}, Lu2/e;->e(Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    .line 43
    :goto_7
    new-instance v7, Lu2/h$d;

    invoke-direct {v7, v1, v10}, Lu2/h$d;-><init>(Lu2/h;Lu2/h$a;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    const/4 v13, 0x3

    if-lt v0, v13, :cond_9

    .line 44
    :try_start_f
    invoke-interface {v4, v7, v2, v10}, Lcom/alipay/android/app/IAlixPay;->registerCallback03(Lcom/alipay/android/app/IRemoteServiceCallback;Ljava/lang/String;Ljava/util/Map;)V

    goto :goto_8

    :catchall_6
    move-exception v0

    move-object v6, v8

    goto/16 :goto_12

    .line 45
    :cond_9
    invoke-interface {v4, v7}, Lcom/alipay/android/app/IAlixPay;->registerCallback(Lcom/alipay/android/app/IRemoteServiceCallback;)V

    .line 46
    :goto_8
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v14
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    const-string v9, "biz"

    const-string v10, "PgBindPay"

    .line 47
    :try_start_10
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    move-object/from16 v16, v8

    :try_start_11
    const-string v8, ""

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v3, v9, v10, v8}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v8, 0x3

    if-lt v0, v8, :cond_a

    const-string v8, "biz"

    const-string v9, "bind_pay"

    const/4 v10, 0x0

    .line 48
    invoke-interface {v4, v8, v9, v10}, Lcom/alipay/android/app/IAlixPay;->r03(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    goto :goto_9

    :catchall_7
    move-exception v0

    move-object/from16 v6, v16

    goto/16 :goto_12

    :cond_a
    :goto_9
    const/4 v8, 0x2

    if-lt v0, v8, :cond_b

    .line 49
    :try_start_12
    invoke-static/range {p3 .. p3}, Ls2/a;->f(Ls2/a;)Ljava/util/HashMap;

    move-result-object v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    const-string v8, "ts_bind"

    .line 50
    :try_start_13
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    const-string v5, "ts_bend"

    .line 51
    :try_start_14
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    const-string v5, "ts_pay"

    .line 52
    :try_start_15
    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    invoke-interface {v4, v2, v0}, Lcom/alipay/android/app/IAlixPay;->pay02(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    :goto_a
    move-object v5, v0

    move-object/from16 v6, v16

    goto/16 :goto_e

    :catchall_8
    move-exception v0

    goto :goto_b

    .line 54
    :cond_b
    invoke-interface {v4, v2}, Lcom/alipay/android/app/IAlixPay;->Pay(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_8

    goto :goto_a

    .line 55
    :goto_b
    :try_start_16
    iget-object v5, v1, Lu2/h;->f:Ls2/a;

    if-eqz v5, :cond_d

    invoke-virtual {v5}, Ls2/a;->t()Z

    move-result v5

    if-nez v5, :cond_d

    const-string v5, "biz"

    const-string v6, "ClientBindException"

    .line 56
    invoke-static {v3, v5, v6, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_7

    const-string v0, "alipaySdk"

    const-string v5, "bindServiceEx"

    .line 57
    :try_start_17
    iget-object v6, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v8, v1, Lu2/h;->f:Ls2/a;

    invoke-static {v0, v5, v6, v8}, Lu2/n;->u(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 58
    invoke-static {}, Lg2/a;->J()Lg2/a;

    move-result-object v0

    invoke-virtual {v0}, Lg2/a;->B()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 59
    new-instance v5, Landroid/util/Pair;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_7

    const-string v0, "failed"

    :try_start_18
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v0, v6}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_7

    .line 60
    :try_start_19
    invoke-interface {v4, v7}, Lcom/alipay/android/app/IAlixPay;->unregisterCallback(Lcom/alipay/android/app/IRemoteServiceCallback;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    goto :goto_c

    :catchall_9
    move-exception v0

    move-object v4, v0

    .line 61
    invoke-static {v4}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 62
    :goto_c
    :try_start_1a
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    move-object/from16 v6, v16

    invoke-virtual {v0, v6}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a

    goto :goto_d

    :catchall_a
    move-exception v0

    .line 63
    invoke-static {v0}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 64
    :goto_d
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "biz"

    const-string v6, "PgBindEnd"

    invoke-static {v3, v4, v6, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v4, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v4}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 66
    iput-object v2, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 67
    iget-boolean v0, v1, Lu2/h;->d:Z

    if-eqz v0, :cond_c

    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    if-eqz v0, :cond_c

    const/4 v2, 0x0

    .line 68
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 69
    iput-boolean v2, v1, Lu2/h;->d:Z

    :cond_c
    return-object v5

    :cond_d
    move-object/from16 v6, v16

    .line 70
    :try_start_1b
    invoke-static {}, La2/b;->a()Ljava/lang/String;

    move-result-object v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    move-object v5, v0

    .line 71
    :goto_e
    :try_start_1c
    invoke-interface {v4, v7}, Lcom/alipay/android/app/IAlixPay;->unregisterCallback(Lcom/alipay/android/app/IRemoteServiceCallback;)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_b

    goto :goto_f

    :catchall_b
    move-exception v0

    move-object v4, v0

    .line 72
    invoke-static {v4}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 73
    :goto_f
    :try_start_1d
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v6}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_c

    goto :goto_10

    :catchall_c
    move-exception v0

    .line 74
    invoke-static {v0}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 75
    :goto_10
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "biz"

    const-string v6, "PgBindEnd"

    invoke-static {v3, v4, v6, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v4, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v4}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 77
    iput-object v2, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 78
    iget-boolean v0, v1, Lu2/h;->d:Z

    if-eqz v0, :cond_e

    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    if-eqz v0, :cond_e

    const/4 v2, 0x0

    .line 79
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 80
    iput-boolean v2, v1, Lu2/h;->d:Z

    .line 81
    :cond_e
    new-instance v0, Landroid/util/Pair;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v5, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :catchall_d
    move-exception v0

    goto :goto_12

    :goto_11
    const/4 v7, 0x0

    :goto_12
    :try_start_1e
    const-string v5, "biz"

    const-string v8, "ClientBindFailed"

    const-string v9, "in_bind"

    .line 82
    invoke-static {v3, v5, v8, v0, v9}, Lc2/a;->f(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 83
    new-instance v5, Landroid/util/Pair;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_10

    const-string v0, "failed"

    :try_start_1f
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {v5, v0, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_10

    if-eqz v7, :cond_f

    .line 84
    :try_start_20
    invoke-interface {v4, v7}, Lcom/alipay/android/app/IAlixPay;->unregisterCallback(Lcom/alipay/android/app/IRemoteServiceCallback;)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_e

    goto :goto_13

    :catchall_e
    move-exception v0

    move-object v4, v0

    .line 85
    invoke-static {v4}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 86
    :cond_f
    :goto_13
    :try_start_21
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v6}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_f

    goto :goto_14

    :catchall_f
    move-exception v0

    .line 87
    invoke-static {v0}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 88
    :goto_14
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "biz"

    const-string v6, "PgBindEnd"

    invoke-static {v3, v4, v6, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v4, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v4}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 90
    iput-object v2, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 91
    iget-boolean v0, v1, Lu2/h;->d:Z

    if-eqz v0, :cond_10

    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    if-eqz v0, :cond_10

    const/4 v2, 0x0

    .line 92
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 93
    iput-boolean v2, v1, Lu2/h;->d:Z

    :cond_10
    return-object v5

    :catchall_10
    move-exception v0

    move-object v5, v0

    if-eqz v7, :cond_11

    .line 94
    :try_start_22
    invoke-interface {v4, v7}, Lcom/alipay/android/app/IAlixPay;->unregisterCallback(Lcom/alipay/android/app/IRemoteServiceCallback;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_11

    goto :goto_15

    :catchall_11
    move-exception v0

    move-object v4, v0

    .line 95
    invoke-static {v4}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 96
    :cond_11
    :goto_15
    :try_start_23
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, v6}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_12

    goto :goto_16

    :catchall_12
    move-exception v0

    .line 97
    invoke-static {v0}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 98
    :goto_16
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "biz"

    const-string v6, "PgBindEnd"

    invoke-static {v3, v4, v6, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v4, v3, Ls2/a;->d:Ljava/lang/String;

    invoke-static {v0, v3, v2, v4}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 100
    iput-object v2, v1, Lu2/h;->b:Lcom/alipay/android/app/IAlixPay;

    .line 101
    iget-boolean v0, v1, Lu2/h;->d:Z

    if-eqz v0, :cond_12

    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    if-eqz v0, :cond_12

    const/4 v2, 0x0

    .line 102
    invoke-virtual {v0, v2}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 103
    iput-boolean v2, v1, Lu2/h;->d:Z

    :cond_12
    throw v5

    .line 104
    :goto_17
    :try_start_24
    monitor-exit v4
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_2

    throw v0

    .line 105
    :cond_13
    :try_start_25
    new-instance v0, Ljava/lang/Throwable;

    const-string v2, "bindService fail"

    invoke-direct {v0, v2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    :goto_18
    const-string v2, "biz"

    const-string v4, "ClientBindServiceFailed"

    .line 106
    invoke-static {v3, v2, v4, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    iget-object v0, v1, Lu2/h;->a:Landroid/app/Activity;

    iget-object v2, v1, Lu2/h;->f:Ls2/a;

    const-string v3, "alipaySdk"

    const-string v4, "bindServiceFail"

    invoke-static {v3, v4, v0, v2}, Lu2/n;->u(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 108
    new-instance v0, Landroid/util/Pair;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v3, "failed"

    invoke-direct {v0, v3, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x20

    .line 7
    .line 8
    invoke-static {v1}, Lu2/n;->g(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-object v4, p0, Lu2/h;->f:Ls2/a;

    .line 17
    .line 18
    new-instance v5, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v6, "|"

    .line 27
    .line 28
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const-string v6, "biz"

    .line 39
    .line 40
    const-string v7, "BSAStart"

    .line 41
    .line 42
    invoke-static {v4, v6, v7, v5}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v4, p0, Lu2/h;->f:Ls2/a;

    .line 46
    .line 47
    invoke-static {v4, v1}, Ls2/a$a;->d(Ls2/a;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, Lu2/h$a;

    .line 51
    .line 52
    invoke-direct {v4, p0, v0}, Lu2/h$a;-><init>(Lu2/h;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object v5, Lcom/alipay/sdk/app/APayEntranceActivity;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 56
    .line 57
    invoke-virtual {v5, v1, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :try_start_0
    iget-object v5, p0, Lu2/h;->f:Ls2/a;

    .line 61
    .line 62
    invoke-static {v5}, Ls2/a;->f(Ls2/a;)Ljava/util/HashMap;

    .line 63
    .line 64
    .line 65
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    const-string v6, "ts_intent"

    .line 67
    .line 68
    :try_start_1
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v5, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    new-instance v2, Lorg/json/JSONObject;

    .line 76
    .line 77
    invoke-direct {v2, v5}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v2

    .line 82
    :try_start_2
    iget-object v3, p0, Lu2/h;->f:Ls2/a;

    .line 83
    .line 84
    const-string v5, "biz"

    .line 85
    .line 86
    const-string v6, "BSALocEx"

    .line 87
    .line 88
    invoke-static {v3, v5, v6, v2}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    :goto_0
    new-instance v3, Landroid/content/Intent;

    .line 93
    .line 94
    iget-object v5, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 95
    .line 96
    const-class v6, Lcom/alipay/sdk/app/APayEntranceActivity;

    .line 97
    .line 98
    invoke-direct {v3, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 99
    .line 100
    .line 101
    const-string v5, "ap_order_info"

    .line 102
    .line 103
    invoke-virtual {v3, v5, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 104
    .line 105
    .line 106
    const-string v5, "ap_target_packagename"

    .line 107
    .line 108
    invoke-virtual {v3, v5, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 109
    .line 110
    .line 111
    const-string p2, "ap_session"

    .line 112
    .line 113
    invoke-virtual {v3, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 114
    .line 115
    .line 116
    if-eqz v2, :cond_0

    .line 117
    .line 118
    const-string p2, "ap_local_info"

    .line 119
    .line 120
    :try_start_3
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v3, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :catchall_1
    move-exception p1

    .line 129
    goto/16 :goto_5

    .line 130
    .line 131
    :catch_0
    move-exception p1

    .line 132
    goto/16 :goto_6

    .line 133
    .line 134
    :cond_0
    :goto_1
    new-instance p2, Landroid/os/Handler;

    .line 135
    .line 136
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-direct {p2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 141
    .line 142
    .line 143
    new-instance v1, Lu2/h$b;

    .line 144
    .line 145
    invoke-direct {v1, p0, v4}, Lu2/h$b;-><init>(Lu2/h;Lcom/alipay/sdk/app/APayEntranceActivity$a;)V

    .line 146
    .line 147
    .line 148
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Lg2/a;->s()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    int-to-long v4, v2

    .line 157
    invoke-virtual {p2, v1, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 158
    .line 159
    .line 160
    iget-object p2, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 161
    .line 162
    iget-object v1, p0, Lu2/h;->f:Ls2/a;

    .line 163
    .line 164
    iget-object v2, v1, Ls2/a;->d:Ljava/lang/String;

    .line 165
    .line 166
    invoke-static {p2, v1, p1, v2}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p1}, Lg2/a;->G()Z

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-eqz p1, :cond_1

    .line 178
    .line 179
    new-instance p1, Landroid/os/Handler;

    .line 180
    .line 181
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 186
    .line 187
    .line 188
    new-instance p2, Lu2/h$c;

    .line 189
    .line 190
    invoke-direct {p2, p0, v3, v0}, Lu2/h$c;-><init>(Lu2/h;Landroid/content/Intent;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_1
    :try_start_4
    iget-object p1, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 198
    .line 199
    if-eqz p1, :cond_2

    .line 200
    .line 201
    invoke-virtual {p1, v3}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :catchall_2
    move-exception p1

    .line 206
    goto :goto_4

    .line 207
    :cond_2
    iget-object p1, p0, Lu2/h;->f:Ls2/a;

    .line 208
    .line 209
    const-string p2, "biz"

    .line 210
    .line 211
    const-string v1, "ErrActNull"

    .line 212
    .line 213
    const-string v2, ""

    .line 214
    .line 215
    invoke-static {p1, p2, v1, v2}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iget-object p1, p0, Lu2/h;->f:Ls2/a;

    .line 219
    .line 220
    invoke-virtual {p1}, Ls2/a;->a()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    if-eqz p1, :cond_3

    .line 225
    .line 226
    invoke-virtual {p1, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 227
    .line 228
    .line 229
    :cond_3
    :goto_2
    :try_start_5
    monitor-enter v0
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 230
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V

    .line 231
    .line 232
    .line 233
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 234
    :try_start_7
    iget-object p1, p0, Lu2/h;->h:Ljava/lang/String;
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 235
    .line 236
    const-string p2, "unknown"

    .line 237
    .line 238
    :try_start_8
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 239
    .line 240
    invoke-static {v0, p1}, Lu2/l;->d(Ls2/a;Ljava/lang/String;)Ljava/util/Map;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    const-string v1, "resultStatus"

    .line 245
    .line 246
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 251
    .line 252
    if-nez v0, :cond_4

    .line 253
    .line 254
    const-string p2, "null"

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_4
    move-object p2, v0

    .line 258
    goto :goto_3

    .line 259
    :catchall_3
    move-exception v0

    .line 260
    :try_start_9
    iget-object v1, p0, Lu2/h;->f:Ls2/a;

    .line 261
    .line 262
    const-string v2, "biz"

    .line 263
    .line 264
    const-string v3, "BSAStatEx"

    .line 265
    .line 266
    invoke-static {v1, v2, v3, v0}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 267
    .line 268
    .line 269
    :goto_3
    iget-object v0, p0, Lu2/h;->f:Ls2/a;
    :try_end_9
    .catch Ljava/lang/InterruptedException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 270
    .line 271
    const-string v1, "biz"

    .line 272
    .line 273
    :try_start_a
    new-instance v2, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    const-string v3, "BSADone-"

    .line 279
    .line 280
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    invoke-static {v0, v1, p2}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    if-eqz p2, :cond_5

    .line 298
    .line 299
    iget-object p1, p0, Lu2/h;->f:Ls2/a;

    .line 300
    .line 301
    const-string p2, "biz"

    .line 302
    .line 303
    const-string v0, "BSAEmpty"

    .line 304
    .line 305
    invoke-static {p1, p2, v0}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 306
    .line 307
    .line 308
    const-string p1, "scheme_failed"

    .line 309
    .line 310
    goto :goto_7

    .line 311
    :catchall_4
    move-exception p1

    .line 312
    :try_start_b
    monitor-exit v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 313
    :try_start_c
    throw p1

    .line 314
    :goto_4
    iget-object p2, p0, Lu2/h;->f:Ls2/a;

    .line 315
    .line 316
    const-string v0, "biz"

    .line 317
    .line 318
    const-string v1, "ErrActEx"

    .line 319
    .line 320
    invoke-static {p2, v0, v1, p1}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 321
    .line 322
    .line 323
    throw p1
    :try_end_c
    .catch Ljava/lang/InterruptedException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 324
    :goto_5
    iget-object p2, p0, Lu2/h;->f:Ls2/a;

    .line 325
    .line 326
    const-string v0, "biz"

    .line 327
    .line 328
    const-string v1, "BSAEx"

    .line 329
    .line 330
    invoke-static {p2, v0, v1, p1}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 331
    .line 332
    .line 333
    iget-object p1, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 334
    .line 335
    iget-object p2, p0, Lu2/h;->f:Ls2/a;

    .line 336
    .line 337
    const-string v0, "alipaySdk"

    .line 338
    .line 339
    const-string v1, "startActivityEx"

    .line 340
    .line 341
    invoke-static {v0, v1, p1, p2}, Lu2/n;->u(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ls2/a;)V

    .line 342
    .line 343
    .line 344
    const-string p1, "scheme_failed"

    .line 345
    .line 346
    goto :goto_7

    .line 347
    :goto_6
    iget-object p2, p0, Lu2/h;->f:Ls2/a;

    .line 348
    .line 349
    const-string v0, "biz"

    .line 350
    .line 351
    const-string v1, "BSAWaiting"

    .line 352
    .line 353
    invoke-static {p2, v0, v1, p1}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    sget-object p1, La2/c;->j:La2/c;

    .line 357
    .line 358
    invoke-virtual {p1}, La2/c;->d()I

    .line 359
    .line 360
    .line 361
    move-result p2

    .line 362
    invoke-virtual {p1}, La2/c;->a()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    const-string v0, ""

    .line 367
    .line 368
    invoke-static {p2, p1, v0}, La2/b;->b(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object p1

    .line 372
    :cond_5
    :goto_7
    return-object p1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;Landroid/content/pm/PackageInfo;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p3, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p3, ""

    .line 7
    .line 8
    :goto_0
    const-string v0, "mspl"

    .line 9
    .line 10
    const-string v1, "pay payInvokeAct"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lu2/e;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, "|"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    const-string v1, "biz"

    .line 38
    .line 39
    const-string v2, "PgWltVer"

    .line 40
    .line 41
    invoke-static {v0, v1, v2, p3}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object p3, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 45
    .line 46
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 47
    .line 48
    iget-object v1, v0, Ls2/a;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {p3, v0, p1, v1}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1, p2}, Lu2/h;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Landroid/content/pm/PackageInfo;Lu2/n$c;)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget v1, p3, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    const-string v2, "pay bind or scheme"

    .line 9
    .line 10
    const-string v3, "mspl"

    .line 11
    .line 12
    invoke-static {v3, v2}, Lu2/e;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lu2/h;->f:Ls2/a;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, v2, Ls2/a;->g:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 28
    .line 29
    iget-object v0, v0, Ls2/a;->g:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v2, "auth"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :cond_1
    const-string v2, "failed"

    .line 42
    .line 43
    const-string v4, "biz"

    .line 44
    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    iget-object v5, p0, Lu2/h;->f:Ls2/a;

    .line 48
    .line 49
    invoke-static {v5, p2}, Lu2/n;->R(Ls2/a;Ljava/lang/String;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    if-eqz p4, :cond_2

    .line 56
    .line 57
    :try_start_0
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v5}, Lg2/a;->H()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0, p4}, Lu2/h;->j(Lu2/n$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    :catchall_0
    :cond_2
    iget-object p4, p0, Lu2/h;->f:Ls2/a;

    .line 71
    .line 72
    const-string v5, "BindSkipByL"

    .line 73
    .line 74
    invoke-static {p4, v4, v5}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    move-object v5, v2

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    if-eqz p4, :cond_4

    .line 80
    .line 81
    :try_start_1
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5}, Lg2/a;->x()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-nez v5, :cond_4

    .line 90
    .line 91
    invoke-virtual {p0, p4}, Lu2/h;->j(Lu2/n$c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    .line 93
    .line 94
    :catchall_1
    :cond_4
    iget-object p4, p0, Lu2/h;->f:Ls2/a;

    .line 95
    .line 96
    invoke-virtual {p0, p1, p2, p4}, Lu2/h;->a(Ljava/lang/String;Ljava/lang/String;Ls2/a;)Landroid/util/Pair;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    iget-object v5, p4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v5, Ljava/lang/String;

    .line 103
    .line 104
    :try_start_2
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_5

    .line 109
    .line 110
    iget-object p4, p4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p4, Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 115
    .line 116
    .line 117
    move-result p4

    .line 118
    if-eqz p4, :cond_5

    .line 119
    .line 120
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    invoke-virtual {p4}, Lg2/a;->v()Z

    .line 125
    .line 126
    .line 127
    move-result p4

    .line 128
    if-eqz p4, :cond_5

    .line 129
    .line 130
    iget-object p4, p0, Lu2/h;->f:Ls2/a;

    .line 131
    .line 132
    const-string v6, "BindRetry"

    .line 133
    .line 134
    invoke-static {p4, v4, v6}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iget-object p4, p0, Lu2/h;->f:Ls2/a;

    .line 138
    .line 139
    invoke-virtual {p0, p1, p2, p4}, Lu2/h;->a(Ljava/lang/String;Ljava/lang/String;Ls2/a;)Landroid/util/Pair;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    iget-object p4, p4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast p4, Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 146
    .line 147
    move-object v5, p4

    .line 148
    goto :goto_1

    .line 149
    :catchall_2
    move-exception p4

    .line 150
    iget-object v6, p0, Lu2/h;->f:Ls2/a;

    .line 151
    .line 152
    const-string v7, "BindRetryEx"

    .line 153
    .line 154
    invoke-static {v6, v4, v7, p4}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    :cond_5
    :goto_1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v6, "pay bind result: "

    .line 163
    .line 164
    invoke-virtual {p4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p4

    .line 174
    invoke-static {v3, p4}, Lu2/e;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    iget-object p4, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 178
    .line 179
    iget-object v3, p0, Lu2/h;->f:Ls2/a;

    .line 180
    .line 181
    iget-object v6, v3, Ls2/a;->d:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {p4, v3, p1, v6}, Lc2/a;->b(Landroid/content/Context;Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p4

    .line 190
    if-eqz p4, :cond_7

    .line 191
    .line 192
    const-string p4, "com.eg.android.AlipayGphone"

    .line 193
    .line 194
    invoke-virtual {p4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result p4

    .line 198
    if-nez p4, :cond_6

    .line 199
    .line 200
    iget-object p1, p0, Lu2/h;->f:Ls2/a;

    .line 201
    .line 202
    new-instance p3, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string p2, "|"

    .line 211
    .line 212
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    const-string p3, "BSPNotStartByAlipay"

    .line 223
    .line 224
    invoke-static {p1, v4, p3, p2}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    return-object v5

    .line 228
    :cond_6
    const/16 p4, 0x1cc

    .line 229
    .line 230
    if-lt v1, p4, :cond_7

    .line 231
    .line 232
    if-nez v0, :cond_7

    .line 233
    .line 234
    iget-object p4, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 235
    .line 236
    if-eqz p4, :cond_7

    .line 237
    .line 238
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 239
    .line 240
    invoke-static {p2, p4, v0}, Lu2/h;->k(Ljava/lang/String;Landroid/content/Context;Ls2/a;)Z

    .line 241
    .line 242
    .line 243
    move-result p4

    .line 244
    if-eqz p4, :cond_7

    .line 245
    .line 246
    invoke-virtual {p0, p1, p2, p3}, Lu2/h;->d(Ljava/lang/String;Ljava/lang/String;Landroid/content/pm/PackageInfo;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    return-object p1

    .line 251
    :cond_7
    return-object v5
.end method

.method public f(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {v2}, Lg2/a;->t()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-boolean v3, v3, Lg2/a;->g:Z

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    :cond_0
    sget-object v2, La2/a;->d:Ljava/util/List;

    .line 23
    .line 24
    :cond_1
    iget-object v3, p0, Lu2/h;->f:Ls2/a;

    .line 25
    .line 26
    iget-object v4, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lu2/n;->t(Ls2/a;Landroid/content/Context;Ljava/util/List;)Lu2/n$c;

    .line 29
    .line 30
    .line 31
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 32
    const-string v3, "failed"

    .line 33
    .line 34
    if-eqz v2, :cond_8

    .line 35
    .line 36
    :try_start_1
    iget-object v4, p0, Lu2/h;->f:Ls2/a;

    .line 37
    .line 38
    invoke-virtual {v2, v4}, Lu2/n$c;->b(Ls2/a;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-nez v4, :cond_8

    .line 43
    .line 44
    invoke-virtual {v2}, Lu2/n$c;->a()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_2
    iget-object v4, v2, Lu2/n$c;->a:Landroid/content/pm/PackageInfo;

    .line 53
    .line 54
    invoke-static {v4}, Lu2/n;->w(Landroid/content/pm/PackageInfo;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    return-object v3

    .line 61
    :cond_3
    iget-object v3, v2, Lu2/n$c;->a:Landroid/content/pm/PackageInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    if-eqz v3, :cond_5

    .line 64
    .line 65
    const-string v4, "com.eg.android.AlipayGphone"

    .line 66
    .line 67
    :try_start_2
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    iget-object v3, v2, Lu2/n$c;->a:Landroid/content/pm/PackageInfo;

    .line 77
    .line 78
    iget-object v0, v3, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception v3

    .line 82
    goto :goto_3

    .line 83
    :cond_5
    :goto_0
    invoke-static {}, Lu2/n;->D()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    :goto_1
    iget-object v3, v2, Lu2/n$c;->a:Landroid/content/pm/PackageInfo;

    .line 88
    .line 89
    if-eqz v3, :cond_6

    .line 90
    .line 91
    move-object v1, v3

    .line 92
    :cond_6
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v3}, Lg2/a;->m()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    if-eqz v3, :cond_9

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 106
    if-lez v4, :cond_9

    .line 107
    .line 108
    :try_start_3
    new-instance v4, Lorg/json/JSONObject;

    .line 109
    .line 110
    invoke-direct {v4, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    if-eqz v3, :cond_9

    .line 118
    .line 119
    invoke-virtual {v3}, Lorg/json/JSONObject;->length()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-lez v4, :cond_9

    .line 124
    .line 125
    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    :catch_0
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    if-eqz v5, :cond_9

    .line 134
    .line 135
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-eqz v1, :cond_7

    .line 146
    .line 147
    iget v7, v1, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 148
    .line 149
    if-lt v7, v6, :cond_7

    .line 150
    .line 151
    :try_start_4
    invoke-virtual {v3, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-static {}, Lg2/a;->J()Lg2/a;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    iget-object v7, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 164
    .line 165
    invoke-virtual {v6, v7, v5}, Lg2/a;->k(Landroid/content/Context;I)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    iput-boolean v5, p0, Lu2/h;->g:Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 170
    .line 171
    if-eqz v5, :cond_7

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :catchall_1
    nop

    .line 175
    goto :goto_4

    .line 176
    :cond_8
    :goto_2
    return-object v3

    .line 177
    :catchall_2
    move-exception v3

    .line 178
    move-object v2, v1

    .line 179
    :goto_3
    iget-object v4, p0, Lu2/h;->f:Ls2/a;

    .line 180
    .line 181
    const-string v5, "biz"

    .line 182
    .line 183
    const-string v6, "CheckClientSignEx"

    .line 184
    .line 185
    invoke-static {v4, v5, v6, v3}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 186
    .line 187
    .line 188
    :cond_9
    :goto_4
    iget-object v3, p0, Lu2/h;->f:Ls2/a;

    .line 189
    .line 190
    invoke-static {v3}, Lu2/n;->J(Ls2/a;)Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez p2, :cond_a

    .line 195
    .line 196
    iget-boolean p2, p0, Lu2/h;->g:Z

    .line 197
    .line 198
    if-eqz p2, :cond_b

    .line 199
    .line 200
    :cond_a
    if-nez v3, :cond_b

    .line 201
    .line 202
    iget-object p2, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 203
    .line 204
    iget-object v3, p0, Lu2/h;->f:Ls2/a;

    .line 205
    .line 206
    invoke-static {v0, p2, v3}, Lu2/h;->k(Ljava/lang/String;Landroid/content/Context;Ls2/a;)Z

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-eqz p2, :cond_b

    .line 211
    .line 212
    invoke-virtual {p0, p1, v0, v1}, Lu2/h;->d(Ljava/lang/String;Ljava/lang/String;Landroid/content/pm/PackageInfo;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    return-object p1

    .line 217
    :cond_b
    invoke-virtual {p0, p1, v0, v1, v2}, Lu2/h;->e(Ljava/lang/String;Ljava/lang/String;Landroid/content/pm/PackageInfo;Lu2/n$c;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    return-object p1
.end method

.method public i()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 3
    .line 4
    iput-object v0, p0, Lu2/h;->e:Lu2/h$f;

    .line 5
    .line 6
    return-void
.end method

.method public final j(Lu2/n$c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p1, Lu2/n$c;->a:Landroid/content/pm/PackageInfo;

    .line 5
    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return-void

    .line 9
    :cond_1
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Landroid/content/Intent;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "com.alipay.android.app.TransProcessPayActivity"

    .line 17
    .line 18
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object p1, p0, Lu2/h;->a:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v0, p0, Lu2/h;->f:Ls2/a;

    .line 29
    .line 30
    const-string v1, "biz"

    .line 31
    .line 32
    const-string v2, "StartLaunchAppTransEx"

    .line 33
    .line 34
    invoke-static {v0, v1, v2, p1}, Lc2/a;->e(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    const-wide/16 v0, 0xc8

    .line 38
    .line 39
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
