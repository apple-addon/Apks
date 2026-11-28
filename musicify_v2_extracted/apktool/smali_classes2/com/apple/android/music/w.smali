.class public final Lcom/apple/android/music/w;
.super Lcom/apple/android/music/o;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/AppleMusicApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/w;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/w;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p0, v0, Lcom/apple/android/music/AppleMusicApplication;->M:Z

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p0, 0x1

    .line 22
    iput-boolean p0, v0, Lcom/apple/android/music/AppleMusicApplication;->M:Z

    .line 23
    .line 24
    :try_start_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v1, LKf/i;

    .line 31
    .line 32
    new-instance v2, LKf/p;

    .line 33
    .line 34
    invoke-direct {v2, p0}, LKf/p;-><init>(Landroid/content/Context;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v1, v2}, LKf/i;-><init>(LKf/p;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, LKf/q;

    .line 41
    .line 42
    invoke-direct {p0, p1}, LKf/q;-><init>(Landroid/app/Activity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p0}, LKf/i;->a(LKf/q;)LVe/F;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance p1, LI3/B;

    .line 50
    .line 51
    invoke-direct {p1, v0}, LI3/B;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, LVe/F;->d(LVe/f;)LVe/F;

    .line 55
    .line 56
    .line 57
    new-instance p1, LBa/g;

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    invoke-direct {p1, v0, v2, v1}, LBa/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, LA6/c;

    .line 64
    .line 65
    invoke-direct {v1, p1}, LA6/c;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v1}, LVe/F;->f(LVe/g;)LVe/F;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catch_0
    new-instance p0, Lcom/apple/android/music/u;

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-direct {p0, p1}, Lcom/apple/android/music/u;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0, p0}, LC3/b;->j(Ljava/lang/Object;Loi/a;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    return-void
.end method
