.class public final Lcom/apple/android/music/utils/i;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/i$a;,
        Lcom/apple/android/music/utils/i$b;,
        Lcom/apple/android/music/utils/i$c;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/i;

.field public static final b:Ljava/lang/String;

.field public static volatile c:Lcom/apple/android/music/utils/o;

.field public static final d:Ljava/util/regex/Pattern;

.field public static final e:Ljava/util/regex/Pattern;

.field public static final f:Ljava/util/regex/Pattern;

.field public static final g:Ljava/util/regex/Pattern;

.field public static volatile h:Lcom/apple/android/music/utils/i$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/utils/i$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/utils/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 7
    .line 8
    const-class v0, Lcom/apple/android/music/utils/i;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/utils/i;->b:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "[\\p{P}\\p{S}\\p{C}\\p{N}]+"

    .line 17
    .line 18
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "compile(...)"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/apple/android/music/utils/i;->d:Ljava/util/regex/Pattern;

    .line 28
    .line 29
    const-string v0, "\\p{Z}+"

    .line 30
    .line 31
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/apple/android/music/utils/i;->e:Ljava/util/regex/Pattern;

    .line 39
    .line 40
    const-string v0, "\\s+(?:[JS]R|I{1,3}|I[VX]|VI{0,3})$"

    .line 41
    .line 42
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/utils/i;->f:Ljava/util/regex/Pattern;

    .line 50
    .line 51
    const-string v0, "^(\\p{L})[^\\s]*(?:\\s+(?:\\p{L}+\\s+(?=\\p{L}))?(?:(\\p{L})\\p{L}*)?)?$"

    .line 52
    .line 53
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/apple/android/music/utils/i;->g:Ljava/util/regex/Pattern;

    .line 61
    .line 62
    new-instance v0, LRb/h;

    .line 63
    .line 64
    const/4 v1, 0x4

    .line 65
    invoke-direct {v0, v1}, LRb/h;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 69
    .line 70
    .line 71
    new-instance v0, LRb/i;

    .line 72
    .line 73
    const/4 v1, 0x6

    .line 74
    invoke-direct {v0, v1}, LRb/i;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/apple/android/music/utils/i;->i:Lai/t;

    .line 82
    .line 83
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final A(Landroid/content/Context;Z)V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Llb/a;->f()Lmb/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v0, Lmb/b;

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v2, Lkotlin/Pair;

    .line 47
    .line 48
    const-string v3, "enabled"

    .line 49
    .line 50
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v3, Lkotlin/Pair;

    .line 58
    .line 59
    const-string v4, "mode"

    .line 60
    .line 61
    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 73
    .line 74
    sget-object v2, LXj/b;->b:LXj/b;

    .line 75
    .line 76
    new-instance v3, Lcom/apple/android/music/F;

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    invoke-direct {v3, v0, v4}, Lcom/apple/android/music/F;-><init>(Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 80
    .line 81
    .line 82
    const-string v0, "AppleMusicApplication"

    .line 83
    .line 84
    invoke-static {v0, v2, v3}, Lcom/apple/android/music/utils/H;->a(Ljava/lang/String;LNj/C;Loi/p;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->sendNotificationAllowExplicitRequest(Landroid/content/Context;Z)V

    .line 88
    .line 89
    .line 90
    invoke-static {p1}, Lja/L0;->g(Z)V

    .line 91
    .line 92
    .line 93
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setExplicitContentAllowed(Z)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    xor-int/2addr p1, v1

    .line 109
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    invoke-interface {p0, p1, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setExplicitContentState(ZJ)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public static B(Landroidx/lifecycle/H;Ljava/lang/Object;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static final C(Lcom/apple/android/music/common/activity/BaseActivity;Lei/g;Ljava/lang/String;)V
    .locals 5

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 13
    .line 14
    const v2, 0x7f140295

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Lcom/apple/android/music/utils/h;

    .line 22
    .line 23
    invoke-direct {v3, p1}, Lcom/apple/android/music/utils/h;-><init>(Lei/g;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 33
    .line 34
    const v2, 0x7f140399

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, La7/c;

    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    invoke-direct {v3, p1, v4}, La7/c;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 57
    .line 58
    sget-object p2, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 59
    .line 60
    if-eqz p2, :cond_0

    .line 61
    .line 62
    iput-object p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 63
    .line 64
    :cond_0
    const/4 p2, 0x0

    .line 65
    iput-boolean p2, p1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 66
    .line 67
    invoke-static {p1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    const-string p2, "b"

    .line 76
    .line 77
    invoke-virtual {p1, p0, p2}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static D(Landroid/content/Context;Lcom/apple/android/music/utils/i$b;)V
    .locals 11

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lja/L0;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 20
    .line 21
    if-eqz p1, :cond_b

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/utils/K0;

    .line 26
    .line 27
    const-string v0, "korAgeVerificationUrl"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p1, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance v1, LJ4/U;

    .line 43
    .line 44
    invoke-direct {v1, v0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/settings/fragment/p;

    .line 48
    .line 49
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings/fragment/p;-><init>(Landroid/content/Context;Lcom/apple/android/music/settings/fragment/p$a;)V

    .line 50
    .line 51
    .line 52
    sget-object v1, Lcom/apple/android/music/utils/i$c;->a:[I

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    aget v2, v1, v2

    .line 59
    .line 60
    const/4 v3, 0x3

    .line 61
    const/4 v4, 0x2

    .line 62
    const/4 v5, 0x1

    .line 63
    const-string v6, "getString(...)"

    .line 64
    .line 65
    if-eq v2, v5, :cond_3

    .line 66
    .line 67
    if-eq v2, v4, :cond_2

    .line 68
    .line 69
    if-eq v2, v3, :cond_1

    .line 70
    .line 71
    const v2, 0x7f140527

    .line 72
    .line 73
    .line 74
    invoke-static {v2, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    const v2, 0x7f14047b

    .line 80
    .line 81
    .line 82
    invoke-static {v2, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    goto :goto_0

    .line 87
    :cond_2
    const v2, 0x7f1407d5

    .line 88
    .line 89
    .line 90
    invoke-static {v2, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    const v2, 0x7f140176

    .line 96
    .line 97
    .line 98
    invoke-static {v2, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :goto_0
    invoke-static {}, Lja/U;->c()Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    const v8, 0x7f140526

    .line 107
    .line 108
    .line 109
    if-nez v7, :cond_7

    .line 110
    .line 111
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    sget-object v9, Lja/L0;->e:LO2/e$a;

    .line 116
    .line 117
    const-string v10, "-1"

    .line 118
    .line 119
    invoke-virtual {v7, v9, v10}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    check-cast v7, Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v7

    .line 129
    if-eqz v7, :cond_7

    .line 130
    .line 131
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    aget p1, v1, p1

    .line 136
    .line 137
    if-eq p1, v5, :cond_6

    .line 138
    .line 139
    if-eq p1, v4, :cond_5

    .line 140
    .line 141
    if-eq p1, v3, :cond_4

    .line 142
    .line 143
    invoke-static {v8, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    goto :goto_1

    .line 148
    :cond_4
    const p1, 0x7f14047a

    .line 149
    .line 150
    .line 151
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    goto :goto_1

    .line 156
    :cond_5
    const p1, 0x7f1407d4

    .line 157
    .line 158
    .line 159
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    goto :goto_1

    .line 164
    :cond_6
    const p1, 0x7f140175

    .line 165
    .line 166
    .line 167
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    goto :goto_1

    .line 172
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    aget p1, v1, p1

    .line 177
    .line 178
    if-eq p1, v5, :cond_a

    .line 179
    .line 180
    if-eq p1, v4, :cond_9

    .line 181
    .line 182
    if-eq p1, v3, :cond_8

    .line 183
    .line 184
    invoke-static {v8, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    goto :goto_1

    .line 189
    :cond_8
    const p1, 0x7f140479

    .line 190
    .line 191
    .line 192
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    goto :goto_1

    .line 197
    :cond_9
    const p1, 0x7f1407d3

    .line 198
    .line 199
    .line 200
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    goto :goto_1

    .line 205
    :cond_a
    const p1, 0x7f140174

    .line 206
    .line 207
    .line 208
    invoke-static {p1, p0, v6}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    :goto_1
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 213
    .line 214
    iput-object p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 215
    .line 216
    invoke-static {p0}, LD1/v;->j(Landroid/content/Context;)Lcom/apple/android/music/common/activity/BaseActivity;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    if-eqz p0, :cond_b

    .line 221
    .line 222
    invoke-virtual {v0}, Lcom/apple/android/music/settings/fragment/p;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    const-string v0, "b"

    .line 231
    .line 232
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    :cond_b
    return-void
.end method

.method public static E(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    new-instance v0, LJ3/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/settings/fragment/p;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/settings/fragment/p;-><init>(Landroid/content/Context;Lcom/apple/android/music/settings/fragment/p$a;)V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x7f1409e6

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v2, 0x7f1409e5

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v0, 0x7f1409f9

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v2, 0x7f1409f8

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_0
    iput-object p1, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/settings/fragment/p;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"

    .line 67
    .line 68
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const-string v0, "b"

    .line 78
    .line 79
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static final F(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/utils/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/q;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/q;->b:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/q;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/q;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/utils/q;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/utils/q;->b:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :try_start_1
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 53
    .line 54
    sget-object p2, LXj/b;->b:LXj/b;

    .line 55
    .line 56
    new-instance v2, Lcom/apple/android/music/utils/r;

    .line 57
    .line 58
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/utils/r;-><init>(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    iput v4, v0, Lcom/apple/android/music/utils/q;->b:I

    .line 62
    .line 63
    invoke-static {p2, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-ne p2, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    return-object p2

    .line 73
    :catch_0
    return-object v3
.end method

.method public static final G(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, ".zip"

    .line 2
    .line 3
    const-string v1, "folderPath"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/io/FileOutputStream;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Ljava/util/zip/ZipOutputStream;

    .line 18
    .line 19
    new-instance v3, Ljava/io/BufferedOutputStream;

    .line 20
    .line 21
    invoke-direct {v3, v1}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 25
    .line 26
    .line 27
    const v1, 0x13880

    .line 28
    .line 29
    .line 30
    new-array v3, v1, [B

    .line 31
    .line 32
    new-instance v4, Ljava/io/File;

    .line 33
    .line 34
    invoke-direct {v4, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    invoke-static {p0}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_0
    invoke-virtual {p0}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/io/File;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_0

    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    new-instance v5, Ljava/io/FileInputStream;

    .line 76
    .line 77
    invoke-direct {v5, v4}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 78
    .line 79
    .line 80
    new-instance v6, Ljava/io/BufferedInputStream;

    .line 81
    .line 82
    invoke-direct {v6, v5, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 83
    .line 84
    .line 85
    new-instance v7, Ljava/util/zip/ZipEntry;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-direct {v7, v4}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2, v7}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 95
    .line 96
    .line 97
    :goto_1
    const/4 v4, 0x0

    .line 98
    invoke-virtual {v6, v3, v4, v1}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    const/4 v8, -0x1

    .line 103
    if-eq v7, v8, :cond_1

    .line 104
    .line 105
    invoke-virtual {v2, v3, v4, v7}, Ljava/util/zip/ZipOutputStream;->write([BII)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual {v2}, Ljava/util/zip/ZipOutputStream;->closeEntry()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5}, Ljava/io/FileInputStream;->close()V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    invoke-virtual {v2}, Ljava/util/zip/ZipOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    .line 119
    return-object v0

    .line 120
    :catch_0
    :cond_3
    const/4 p0, 0x0

    .line 121
    return-object p0
.end method

.method public static a()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "mix"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-static {v0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v0, "ix"

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public static final b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/utils/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/utils/j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/utils/j;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/android/music/utils/j;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v3, :cond_3

    .line 38
    .line 39
    if-eq v2, v5, :cond_2

    .line 40
    .line 41
    if-ne v2, v4, :cond_1

    .line 42
    .line 43
    iget p0, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 44
    .line 45
    iget-boolean p1, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 46
    .line 47
    iget-boolean p2, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 48
    .line 49
    iget-object p3, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p3, Ljava/lang/String;

    .line 52
    .line 53
    iget-object p3, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p3, Landroid/content/Context;

    .line 56
    .line 57
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_b

    .line 61
    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_2
    iget p0, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 71
    .line 72
    iget-boolean p3, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 73
    .line 74
    iget-boolean p2, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 75
    .line 76
    iget-object p1, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, Landroid/content/Context;

    .line 79
    .line 80
    iget-object v2, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 83
    .line 84
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_4

    .line 88
    .line 89
    :cond_3
    iget p0, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 90
    .line 91
    iget-boolean p3, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 92
    .line 93
    iget-boolean p2, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 94
    .line 95
    iget-object p1, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p1, Landroid/content/Context;

    .line 98
    .line 99
    iget-object v2, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    if-eqz p0, :cond_7

    .line 111
    .line 112
    instance-of p4, p0, Lcom/apple/android/music/model/TvEpisode;

    .line 113
    .line 114
    if-eqz p4, :cond_7

    .line 115
    .line 116
    move-object p4, p0

    .line 117
    check-cast p4, Lcom/apple/android/music/model/TvEpisode;

    .line 118
    .line 119
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    if-eqz v2, :cond_7

    .line 124
    .line 125
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v2}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-eqz v2, :cond_7

    .line 134
    .line 135
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 136
    .line 137
    .line 138
    move-result-object p4

    .line 139
    invoke-virtual {p4}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result p4

    .line 147
    sget-object v2, Lja/L0;->a:Lja/L0;

    .line 148
    .line 149
    iput-object p0, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 150
    .line 151
    iput-object p1, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 152
    .line 153
    iput-boolean p2, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 154
    .line 155
    iput-boolean p3, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 156
    .line 157
    iput p4, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 158
    .line 159
    iput v3, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 160
    .line 161
    invoke-virtual {v2, v0}, Lja/L0;->c(Lgi/c;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    if-ne v2, v1, :cond_5

    .line 166
    .line 167
    goto/16 :goto_a

    .line 168
    .line 169
    :cond_5
    move-object v9, v2

    .line 170
    move-object v2, p0

    .line 171
    move p0, p4

    .line 172
    move-object p4, v9

    .line 173
    :goto_1
    check-cast p4, Ljava/lang/Number;

    .line 174
    .line 175
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result p4

    .line 179
    if-gt p0, p4, :cond_6

    .line 180
    .line 181
    :goto_2
    move p4, v3

    .line 182
    goto :goto_3

    .line 183
    :cond_6
    move p4, v6

    .line 184
    :goto_3
    move-object v9, p1

    .line 185
    move p1, p0

    .line 186
    move p0, p4

    .line 187
    move p4, p3

    .line 188
    move p3, p2

    .line 189
    move-object p2, v9

    .line 190
    goto :goto_5

    .line 191
    :cond_7
    if-eqz p0, :cond_9

    .line 192
    .line 193
    instance-of p4, p0, Lcom/apple/android/music/model/Movie;

    .line 194
    .line 195
    if-eqz p4, :cond_9

    .line 196
    .line 197
    move-object p4, p0

    .line 198
    check-cast p4, Lcom/apple/android/music/model/Movie;

    .line 199
    .line 200
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    if-eqz v2, :cond_9

    .line 205
    .line 206
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v2}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    if-eqz v2, :cond_9

    .line 215
    .line 216
    invoke-virtual {p4}, Lcom/apple/android/music/model/BaseShow;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 217
    .line 218
    .line 219
    move-result-object p4

    .line 220
    invoke-virtual {p4}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object p4

    .line 224
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 225
    .line 226
    .line 227
    move-result p4

    .line 228
    sget-object v2, Lja/L0;->a:Lja/L0;

    .line 229
    .line 230
    iput-object p0, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 231
    .line 232
    iput-object p1, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 233
    .line 234
    iput-boolean p2, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 235
    .line 236
    iput-boolean p3, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 237
    .line 238
    iput p4, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 239
    .line 240
    iput v5, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 241
    .line 242
    invoke-virtual {v2, v0}, Lja/L0;->b(Lgi/c;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    if-ne v2, v1, :cond_8

    .line 247
    .line 248
    goto/16 :goto_a

    .line 249
    .line 250
    :cond_8
    move-object v9, v2

    .line 251
    move-object v2, p0

    .line 252
    move p0, p4

    .line 253
    move-object p4, v9

    .line 254
    :goto_4
    check-cast p4, Ljava/lang/Number;

    .line 255
    .line 256
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 257
    .line 258
    .line 259
    move-result p4

    .line 260
    if-gt p0, p4, :cond_6

    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_9
    move-object v2, p0

    .line 264
    move p4, p3

    .line 265
    move p0, v3

    .line 266
    move p3, p2

    .line 267
    move-object p2, p1

    .line 268
    move p1, v6

    .line 269
    :goto_5
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    if-eqz v5, :cond_15

    .line 274
    .line 275
    if-nez p3, :cond_15

    .line 276
    .line 277
    if-eqz p0, :cond_15

    .line 278
    .line 279
    if-eqz v2, :cond_15

    .line 280
    .line 281
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-nez v2, :cond_15

    .line 286
    .line 287
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRatingWarningTitle()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRatingWarningThreshold()I

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 296
    .line 297
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/BagConfig;->getCountryCode()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    iput-object v5, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 305
    .line 306
    if-nez v5, :cond_a

    .line 307
    .line 308
    invoke-static {p2}, LOa/o;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    iput-object v5, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 313
    .line 314
    :cond_a
    iput-object p2, v0, Lcom/apple/android/music/utils/j;->a:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v2, v0, Lcom/apple/android/music/utils/j;->b:Ljava/lang/Object;

    .line 317
    .line 318
    iput-boolean p3, v0, Lcom/apple/android/music/utils/j;->c:Z

    .line 319
    .line 320
    iput-boolean p4, v0, Lcom/apple/android/music/utils/j;->d:Z

    .line 321
    .line 322
    iput p0, v0, Lcom/apple/android/music/utils/j;->e:I

    .line 323
    .line 324
    iput v4, v0, Lcom/apple/android/music/utils/j;->g:I

    .line 325
    .line 326
    new-instance v4, Lei/g;

    .line 327
    .line 328
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-direct {v4, v0}, Lei/g;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 333
    .line 334
    .line 335
    iget-object v0, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v0, Ljava/lang/String;

    .line 338
    .line 339
    if-eqz v0, :cond_b

    .line 340
    .line 341
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    const-string v8, "getDefault(...)"

    .line 346
    .line 347
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    const-string v5, "toUpperCase(...)"

    .line 355
    .line 356
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_b
    const/4 v0, 0x0

    .line 361
    :goto_6
    if-eqz v0, :cond_13

    .line 362
    .line 363
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 364
    .line 365
    .line 366
    move-result v5

    .line 367
    const/16 v8, 0x834

    .line 368
    .line 369
    if-eq v5, v8, :cond_f

    .line 370
    .line 371
    const/16 v8, 0x881

    .line 372
    .line 373
    if-eq v5, v8, :cond_e

    .line 374
    .line 375
    const/16 v8, 0x903

    .line 376
    .line 377
    if-eq v5, v8, :cond_d

    .line 378
    .line 379
    const/16 v8, 0x90d

    .line 380
    .line 381
    if-eq v5, v8, :cond_c

    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_c
    const-string v5, "HU"

    .line 385
    .line 386
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    if-eqz v0, :cond_13

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_d
    const-string v5, "HK"

    .line 394
    .line 395
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    if-nez v0, :cond_10

    .line 400
    .line 401
    goto :goto_8

    .line 402
    :cond_e
    const-string v5, "DE"

    .line 403
    .line 404
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-nez v0, :cond_10

    .line 409
    .line 410
    goto :goto_8

    .line 411
    :cond_f
    const-string v5, "AU"

    .line 412
    .line 413
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-nez v0, :cond_10

    .line 418
    .line 419
    goto :goto_8

    .line 420
    :cond_10
    :goto_7
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-lez v0, :cond_12

    .line 425
    .line 426
    if-lez v7, :cond_12

    .line 427
    .line 428
    if-lt p1, v7, :cond_12

    .line 429
    .line 430
    instance-of p1, p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 431
    .line 432
    if-eqz p1, :cond_11

    .line 433
    .line 434
    move-object p1, p2

    .line 435
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 436
    .line 437
    invoke-static {p1, v4, v2}, Lcom/apple/android/music/utils/i;->C(Lcom/apple/android/music/common/activity/BaseActivity;Lei/g;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    goto :goto_9

    .line 441
    :cond_11
    new-instance p1, Lcom/apple/android/music/shows/ShowAgeGateRatingDialog;

    .line 442
    .line 443
    invoke-direct {p1, v4, v2}, Lcom/apple/android/music/shows/ShowAgeGateRatingDialog;-><init>(Lei/g;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    invoke-virtual {v0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    goto :goto_9

    .line 454
    :cond_12
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 455
    .line 456
    invoke-virtual {v4, p1}, Lei/g;->resumeWith(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    goto :goto_9

    .line 460
    :cond_13
    :goto_8
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 461
    .line 462
    invoke-virtual {v4, p1}, Lei/g;->resumeWith(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    :goto_9
    invoke-virtual {v4}, Lei/g;->a()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object p1

    .line 469
    if-ne p1, v1, :cond_14

    .line 470
    .line 471
    :goto_a
    return-object v1

    .line 472
    :cond_14
    move v9, p4

    .line 473
    move-object p4, p1

    .line 474
    move p1, v9

    .line 475
    move v9, p3

    .line 476
    move-object p3, p2

    .line 477
    move p2, v9

    .line 478
    :goto_b
    check-cast p4, Ljava/lang/Boolean;

    .line 479
    .line 480
    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 481
    .line 482
    .line 483
    move-result p4

    .line 484
    move-object v9, p3

    .line 485
    move p3, p2

    .line 486
    move-object p2, v9

    .line 487
    goto :goto_c

    .line 488
    :cond_15
    move p1, p4

    .line 489
    move p4, v3

    .line 490
    :goto_c
    if-nez p4, :cond_16

    .line 491
    .line 492
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 493
    .line 494
    return-object p0

    .line 495
    :cond_16
    if-nez p1, :cond_18

    .line 496
    .line 497
    if-eqz p0, :cond_17

    .line 498
    .line 499
    goto :goto_d

    .line 500
    :cond_17
    move v3, v6

    .line 501
    :goto_d
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 502
    .line 503
    .line 504
    move-result-object p0

    .line 505
    return-object p0

    .line 506
    :cond_18
    if-nez p0, :cond_1a

    .line 507
    .line 508
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 509
    .line 510
    if-eqz p3, :cond_19

    .line 511
    .line 512
    const-string p3, "context"

    .line 513
    .line 514
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 518
    .line 519
    .line 520
    invoke-static {p2, v3}, Lcom/apple/android/music/utils/i;->E(Landroid/content/Context;Z)V

    .line 521
    .line 522
    .line 523
    goto :goto_e

    .line 524
    :cond_19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 525
    .line 526
    .line 527
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/i;->E(Landroid/content/Context;Z)V

    .line 528
    .line 529
    .line 530
    :cond_1a
    :goto_e
    if-eqz p0, :cond_1b

    .line 531
    .line 532
    goto :goto_f

    .line 533
    :cond_1b
    move v3, v6

    .line 534
    :goto_f
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 535
    .line 536
    .line 537
    move-result-object p0

    .line 538
    return-object p0
.end method

.method public static final d(Ljava/io/File;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    invoke-virtual {v0}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/io/File;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->d(Ljava/io/File;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-void
.end method

.method public static final e()Z
    .locals 5

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_3

    .line 13
    :cond_0
    sget-object v2, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_TURKEY:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {v0, v2, v3}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    sget-object v2, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_GREECE:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {v0, v2, v3}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v0, v3

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    :goto_0
    move v0, v1

    .line 42
    :goto_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v4, "getLanguage(...)"

    .line 67
    .line 68
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "en"

    .line 72
    .line 73
    invoke-static {v2, v4, v3}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    move v2, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move v2, v3

    .line 82
    :goto_2
    if-eqz v0, :cond_5

    .line 83
    .line 84
    if-eqz v2, :cond_4

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    return v3

    .line 88
    :cond_5
    :goto_3
    return v1
.end method

.method public static final f(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/utils/i;->d:Ljava/util/regex/Pattern;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, ""

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v2, Lcom/apple/android/music/utils/i;->e:Ljava/util/regex/Pattern;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, " "

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x1

    .line 38
    sub-int/2addr v2, v3

    .line 39
    const/4 v4, 0x0

    .line 40
    move v5, v4

    .line 41
    move v6, v5

    .line 42
    :goto_0
    const/16 v7, 0x20

    .line 43
    .line 44
    if-gt v5, v2, :cond_5

    .line 45
    .line 46
    if-nez v6, :cond_0

    .line 47
    .line 48
    move v8, v5

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move v8, v2

    .line 51
    :goto_1
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->h(II)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-gtz v8, :cond_1

    .line 60
    .line 61
    move v8, v3

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    move v8, v4

    .line 64
    :goto_2
    if-nez v6, :cond_3

    .line 65
    .line 66
    if-nez v8, :cond_2

    .line 67
    .line 68
    move v6, v3

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    if-nez v8, :cond_4

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    add-int/lit8 v2, v2, -0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    :goto_3
    add-int/2addr v2, v3

    .line 80
    invoke-virtual {v0, v5, v2}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sget-object v2, Lcom/apple/android/music/utils/i;->f:Ljava/util/regex/Pattern;

    .line 89
    .line 90
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    sub-int/2addr v1, v3

    .line 106
    move v2, v4

    .line 107
    move v5, v2

    .line 108
    :goto_4
    if-gt v2, v1, :cond_b

    .line 109
    .line 110
    if-nez v5, :cond_6

    .line 111
    .line 112
    move v6, v2

    .line 113
    goto :goto_5

    .line 114
    :cond_6
    move v6, v1

    .line 115
    :goto_5
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->h(II)I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-gtz v6, :cond_7

    .line 124
    .line 125
    move v6, v3

    .line 126
    goto :goto_6

    .line 127
    :cond_7
    move v6, v4

    .line 128
    :goto_6
    if-nez v5, :cond_9

    .line 129
    .line 130
    if-nez v6, :cond_8

    .line 131
    .line 132
    move v5, v3

    .line 133
    goto :goto_4

    .line 134
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_9
    if-nez v6, :cond_a

    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_a
    add-int/lit8 v1, v1, -0x1

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_b
    :goto_7
    add-int/2addr v1, v3

    .line 144
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    sget-object v1, Lcom/apple/android/music/utils/i;->g:Ljava/util/regex/Pattern;

    .line 153
    .line 154
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    const-string v1, "$1$2"

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    const-string v2, "substring(...)"

    .line 169
    .line 170
    const/4 v5, 0x2

    .line 171
    if-le v1, v5, :cond_c

    .line 172
    .line 173
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :cond_c
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    sub-int/2addr v1, v3

    .line 185
    move v5, v4

    .line 186
    move v6, v5

    .line 187
    :goto_8
    if-gt v5, v1, :cond_12

    .line 188
    .line 189
    if-nez v6, :cond_d

    .line 190
    .line 191
    move v8, v5

    .line 192
    goto :goto_9

    .line 193
    :cond_d
    move v8, v1

    .line 194
    :goto_9
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 195
    .line 196
    .line 197
    move-result v8

    .line 198
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->h(II)I

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    if-gtz v8, :cond_e

    .line 203
    .line 204
    move v8, v3

    .line 205
    goto :goto_a

    .line 206
    :cond_e
    move v8, v4

    .line 207
    :goto_a
    if-nez v6, :cond_10

    .line 208
    .line 209
    if-nez v8, :cond_f

    .line 210
    .line 211
    move v6, v3

    .line 212
    goto :goto_8

    .line 213
    :cond_f
    add-int/lit8 v5, v5, 0x1

    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_10
    if-nez v8, :cond_11

    .line 217
    .line 218
    goto :goto_b

    .line 219
    :cond_11
    add-int/lit8 v1, v1, -0x1

    .line 220
    .line 221
    goto :goto_8

    .line 222
    :cond_12
    :goto_b
    add-int/2addr v1, v3

    .line 223
    invoke-virtual {p0, v5, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-nez v1, :cond_13

    .line 236
    .line 237
    move p0, v4

    .line 238
    goto :goto_e

    .line 239
    :cond_13
    new-instance v1, LGj/n;

    .line 240
    .line 241
    const-string v5, "\\s+"

    .line 242
    .line 243
    invoke-direct {v1, v5}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v1, v4, p0}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-nez v1, :cond_15

    .line 255
    .line 256
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    invoke-interface {p0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    :goto_c
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    if-eqz v5, :cond_15

    .line 269
    .line 270
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    check-cast v5, Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    if-nez v5, :cond_14

    .line 281
    .line 282
    goto :goto_c

    .line 283
    :cond_14
    check-cast p0, Ljava/lang/Iterable;

    .line 284
    .line 285
    invoke-interface {v1}, Ljava/util/ListIterator;->nextIndex()I

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    add-int/2addr v1, v3

    .line 290
    invoke-static {p0, v1}, Lbi/v;->G0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    goto :goto_d

    .line 295
    :cond_15
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 296
    .line 297
    :goto_d
    check-cast p0, Ljava/util/Collection;

    .line 298
    .line 299
    new-array v1, v4, [Ljava/lang/String;

    .line 300
    .line 301
    invoke-interface {p0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    array-length p0, p0

    .line 306
    :goto_e
    if-ne p0, v3, :cond_16

    .line 307
    .line 308
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 309
    .line 310
    .line 311
    move-result p0

    .line 312
    if-le p0, v3, :cond_16

    .line 313
    .line 314
    invoke-virtual {v0, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_16
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    const-string v1, "getDefault(...)"

    .line 326
    .line 327
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, p0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    const-string v0, "toUpperCase(...)"

    .line 335
    .line 336
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    return-object p0
.end method

.method public static final g()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "yyyy-MM-dd"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ljava/time/LocalDate;->now()Ljava/time/LocalDate;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "now(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/time/LocalDate;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "format(...)"

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public static final h(Ljava/lang/String;)Ljava/time/LocalDate;
    .locals 1

    .line 1
    const-string v0, "stringDate"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "yyyy-MM-dd"

    .line 7
    .line 8
    invoke-static {v0}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Ljava/time/LocalDate;->parse(Ljava/lang/CharSequence;Ljava/time/format/DateTimeFormatter;)Ljava/time/LocalDate;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "parse(...)"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public static final i()I
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitOffCountryFlag()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    return v0

    .line 26
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    return v0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method public static final j()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    sget-object v1, Ljava/util/Locale;->SIMPLIFIED_CHINESE:Ljava/util/Locale;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    sget-object v1, Ljava/util/Locale;->TRADITIONAL_CHINESE:Ljava/util/Locale;

    .line 33
    .line 34
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    sget-object v1, Ljava/util/Locale;->CHINESE:Ljava/util/Locale;

    .line 41
    .line 42
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    sget-object v1, Ljava/util/Locale;->JAPANESE:Ljava/util/Locale;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const-string v1, " "

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userLastName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userFirstName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v0, v1, v2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0

    .line 88
    :cond_2
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userFirstName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userLastName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-static {v0, v1, v2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    return-object v0

    .line 117
    :cond_3
    :goto_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userLastName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userFirstName()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-static {v0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0
.end method

.method public static final k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;
    .locals 10

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/Date;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    sub-long/2addr v0, v2

    .line 24
    const/16 p1, 0x3e8

    .line 25
    .line 26
    int-to-long v2, p1

    .line 27
    div-long/2addr v0, v2

    .line 28
    long-to-double v0, v0

    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    cmpg-double p1, v0, v2

    .line 32
    .line 33
    if-gez p1, :cond_1

    .line 34
    .line 35
    move-wide v0, v2

    .line 36
    :cond_1
    const-wide/high16 v2, 0x404e000000000000L    # 60.0

    .line 37
    .line 38
    cmpg-double p1, v0, v2

    .line 39
    .line 40
    const-string v4, "getString(...)"

    .line 41
    .line 42
    if-gez p1, :cond_2

    .line 43
    .line 44
    const p1, 0x7f140b9b

    .line 45
    .line 46
    .line 47
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_2
    const-wide v5, 0x40ac200000000000L    # 3600.0

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    cmpg-double p1, v0, v5

    .line 58
    .line 59
    const-string v7, "getQuantityString(...)"

    .line 60
    .line 61
    const/4 v8, 0x2

    .line 62
    const/4 v9, 0x1

    .line 63
    if-gez p1, :cond_6

    .line 64
    .line 65
    div-double/2addr v0, v2

    .line 66
    double-to-int p1, v0

    .line 67
    if-ge p1, v9, :cond_3

    .line 68
    .line 69
    move p1, v9

    .line 70
    :cond_3
    if-eq p1, v9, :cond_5

    .line 71
    .line 72
    if-eq p1, v8, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const v1, 0x7f120042

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-object p0

    .line 97
    :cond_4
    const p1, 0x7f140b9a

    .line 98
    .line 99
    .line 100
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_5
    const p1, 0x7f140b99

    .line 106
    .line 107
    .line 108
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :cond_6
    const-wide v2, 0x40f5180000000000L    # 86400.0

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    cmpg-double p1, v0, v2

    .line 119
    .line 120
    if-gez p1, :cond_a

    .line 121
    .line 122
    div-double/2addr v0, v5

    .line 123
    double-to-int p1, v0

    .line 124
    if-ge p1, v9, :cond_7

    .line 125
    .line 126
    move p1, v9

    .line 127
    :cond_7
    if-eq p1, v9, :cond_9

    .line 128
    .line 129
    if-eq p1, v8, :cond_8

    .line 130
    .line 131
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const v1, 0x7f120041

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-object p0

    .line 154
    :cond_8
    const p1, 0x7f140b98

    .line 155
    .line 156
    .line 157
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    return-object p0

    .line 162
    :cond_9
    const p1, 0x7f140b97

    .line 163
    .line 164
    .line 165
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0

    .line 170
    :cond_a
    const-wide v5, 0x4122750000000000L    # 604800.0

    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    cmpg-double p1, v0, v5

    .line 176
    .line 177
    if-gez p1, :cond_e

    .line 178
    .line 179
    div-double/2addr v0, v2

    .line 180
    double-to-int p1, v0

    .line 181
    if-ge p1, v9, :cond_b

    .line 182
    .line 183
    move p1, v9

    .line 184
    :cond_b
    if-eq p1, v9, :cond_d

    .line 185
    .line 186
    if-eq p1, v8, :cond_c

    .line 187
    .line 188
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    const v1, 0x7f120040

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-object p0

    .line 211
    :cond_c
    const p1, 0x7f140b96

    .line 212
    .line 213
    .line 214
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0

    .line 219
    :cond_d
    const p1, 0x7f140b95

    .line 220
    .line 221
    .line 222
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :cond_e
    const-wide v2, 0x414409fffbc80000L    # 2626559.9670410156

    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    cmpg-double p1, v0, v2

    .line 233
    .line 234
    if-gez p1, :cond_11

    .line 235
    .line 236
    div-double/2addr v0, v5

    .line 237
    double-to-int p1, v0

    .line 238
    const/4 v0, 0x4

    .line 239
    invoke-static {p1, v9, v0}, Lui/j;->h(III)I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    if-eq p1, v9, :cond_10

    .line 244
    .line 245
    if-eq p1, v8, :cond_f

    .line 246
    .line 247
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    const v1, 0x7f120043

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-static {p0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    return-object p0

    .line 270
    :cond_f
    const p1, 0x7f140b9d

    .line 271
    .line 272
    .line 273
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    return-object p0

    .line 278
    :cond_10
    const p1, 0x7f140b9c

    .line 279
    .line 280
    .line 281
    invoke-static {p1, p0, v4}, LH4/a;->b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :cond_11
    const-string p0, ""

    .line 287
    .line 288
    return-object p0
.end method

.method public static final l(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "toEncrypt"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v0, "md5"

    .line 7
    .line 8
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "getBytes(...)"

    .line 19
    .line 20
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    array-length v1, p0

    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    if-ge v2, v1, :cond_0

    .line 38
    .line 39
    const-string v3, "%02X"

    .line 40
    .line 41
    aget-byte v4, p0, v2

    .line 42
    .line 43
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x1

    .line 52
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    add-int/lit8 v2, v2, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const-string v0, "toString(...)"

    .line 71
    .line 72
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-string v1, "getDefault(...)"

    .line 80
    .line 81
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    const-string v0, "toLowerCase(...)"

    .line 89
    .line 90
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :catch_0
    const-string p0, ""

    .line 95
    .line 96
    return-object p0
.end method

.method public static final m(Ljava/time/LocalDate;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "MMMM d"

    .line 6
    .line 7
    invoke-static {v0, v1}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Ljava/time/format/DecimalStyle;->of(Ljava/util/Locale;)Ljava/time/format/DecimalStyle;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/time/format/DateTimeFormatter;->withDecimalStyle(Ljava/time/format/DecimalStyle;)Ljava/time/format/DateTimeFormatter;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, v0}, Ljava/time/LocalDate;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v0, "format(...)"

    .line 32
    .line 33
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public static final n(ILjava/time/format/TextStyle;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "textStyle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ljava/time/Month;->of(I)Ljava/time/Month;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, p1, v0}, Ljava/time/Month;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "getDisplayName(...)"

    .line 19
    .line 20
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public static final o(Landroid/content/Context;Ljava/time/LocalDateTime;Z)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroid/text/format/DateFormat;->is24HourFormat(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string p0, "H:mm"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/time/LocalDateTime;->getMinute()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    const-string p0, "h a"

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const-string p0, "h:mm a"

    .line 27
    .line 28
    :goto_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p2, p0}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-static {p0, p2}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-static {p2}, Ljava/time/format/DecimalStyle;->of(Ljava/util/Locale;)Ljava/time/format/DecimalStyle;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p0, p2}, Ljava/time/format/DateTimeFormatter;->withDecimalStyle(Ljava/time/format/DecimalStyle;)Ljava/time/format/DateTimeFormatter;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p1, p0}, Ljava/time/LocalDateTime;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p1, "format(...)"

    .line 61
    .line 62
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-object p0
.end method

.method public static final p(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "yyyy"

    .line 6
    .line 7
    invoke-static {v0, v1}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;Ljava/util/Locale;)Ljava/time/format/DateTimeFormatter;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Ljava/time/format/DecimalStyle;->of(Ljava/util/Locale;)Ljava/time/format/DecimalStyle;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/time/format/DateTimeFormatter;->withDecimalStyle(Ljava/time/format/DecimalStyle;)Ljava/time/format/DateTimeFormatter;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-static {p0, v1, v1}, Ljava/time/LocalDate;->of(III)Ljava/time/LocalDate;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0, v0}, Ljava/time/LocalDate;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string v0, "format(...)"

    .line 41
    .line 42
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object p0
.end method

.method public static final q()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, " \ud83c\udd74"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExplicitBadgeTreatment()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v2, "korea"

    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const-string v1, " \u24f3"

    .line 24
    .line 25
    :cond_0
    sget-object v0, Lja/L0;->a:Lja/L0;

    .line 26
    .line 27
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v2, Lja/L0;->h:LO2/e$a;

    .line 32
    .line 33
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public static final r(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "animator_duration_scale"

    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {p0, v0, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/4 v0, 0x0

    .line 19
    cmpg-float p0, p0, v0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    move p0, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    xor-int/2addr p0, v0

    .line 28
    return p0
.end method

.method public static final s()Lcom/apple/android/music/utils/x;
    .locals 3

    .line 1
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v2, Lja/a1;->j:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sget-object v1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, LA/b;->g()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    sget-object v0, Lcom/apple/android/music/utils/x;->HAS_CIP_LINKED_INDICATOR:Lcom/apple/android/music/utils/x;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/utils/i;->c()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    sget-object v0, Lcom/apple/android/music/utils/x;->NOT_CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const-string v2, "cip_code_engagementCheckInProgress"

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    sget-object v0, Lcom/apple/android/music/utils/x;->CIP_CHECK_IN_PROGRESS:Lcom/apple/android/music/utils/x;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    sget-object v0, Lcom/apple/android/music/utils/x;->CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    .line 58
    .line 59
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/utils/i;->c()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    return-object v0
.end method

.method public static final t()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LXa/c;->e()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public static final u()Z
    .locals 2

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRedeemOfferUrl()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    return v1
.end method

.method public static final v(Landroid/content/Context;)Z
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isPanamaEnabledServerSide()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move p0, v1

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return p0

    .line 29
    :cond_1
    return v1
.end method

.method public static final w(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lje/e;->d:Lje/e;

    .line 2
    .line 3
    const-string v1, "getInstance(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget v1, Lje/f;->a:I

    .line 12
    .line 13
    invoke-virtual {v0, p0, v1}, Lje/f;->b(Landroid/content/Context;I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public static final x(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 10
    .line 11
    and-int/lit8 p0, p0, 0x30

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public static final y(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lja/b;->a:Lja/b;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, Lja/b;->f:LO2/e$a;

    .line 21
    .line 22
    invoke-virtual {v0, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v2, -0x1

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v4, Lja/b;->b:LO2/e$a;

    .line 44
    .line 45
    invoke-virtual {v0, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    move-object v3, v0

    .line 50
    check-cast v3, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/4 v4, 0x0

    .line 57
    if-ltz v3, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move-object v0, v4

    .line 61
    :goto_0
    check-cast v0, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    sget-object v3, Lja/b;->c:LO2/e$a;

    .line 75
    .line 76
    invoke-virtual {p0, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    move-object v2, p0

    .line 81
    check-cast v2, Ljava/lang/Number;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-ltz v2, :cond_1

    .line 88
    .line 89
    move-object v4, p0

    .line 90
    :cond_1
    check-cast v4, Ljava/lang/Integer;

    .line 91
    .line 92
    const-string p0, "<this>"

    .line 93
    .line 94
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 95
    .line 96
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const/16 p0, 0xd

    .line 100
    .line 101
    if-eqz v4, :cond_2

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-ge v2, p0, :cond_2

    .line 108
    .line 109
    const/4 p0, 0x1

    .line 110
    return p0

    .line 111
    :cond_2
    if-eqz v0, :cond_3

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-lt v0, p0, :cond_3

    .line 118
    .line 119
    return v1

    .line 120
    :cond_3
    invoke-static {}, Lja/a1;->f()Z

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    return p0
.end method

.method public static final z()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getAgeVerificationExpirationDate()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long v2, v0, v2

    .line 12
    .line 13
    if-lez v2, :cond_0

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    cmp-long v0, v2, v0

    .line 20
    .line 21
    if-gez v0, :cond_0

    .line 22
    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return v0
.end method


# virtual methods
.method public final c()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/i;->i:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LNj/r0;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/utils/i;->h:Lcom/apple/android/music/utils/i$a;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, v0, Lcom/apple/android/music/utils/i$a;->a:Ljava/lang/String;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    monitor-enter p0

    .line 17
    :try_start_0
    sget-object v0, Lcom/apple/android/music/utils/i;->h:Lcom/apple/android/music/utils/i$a;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, v0, Lcom/apple/android/music/utils/i$a;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-object v0

    .line 25
    :cond_1
    :try_start_1
    sget-object v0, Lja/a1;->a:Lja/a1;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v1, Lja/a1;->i:LO2/e$a;

    .line 35
    .line 36
    const-string v2, ""

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    :cond_2
    new-instance v1, Lcom/apple/android/music/utils/i$a;

    .line 52
    .line 53
    invoke-direct {v1, v0}, Lcom/apple/android/music/utils/i$a;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sput-object v1, Lcom/apple/android/music/utils/i;->h:Lcom/apple/android/music/utils/i$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return-object v0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    monitor-exit p0

    .line 62
    throw v0
.end method
