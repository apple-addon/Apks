.class public final Lcom/apple/android/music/navigation/deeplink/A;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/navigation/deeplink/A$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/navigation/deeplink/A;

.field public static b:Lcom/apple/android/music/navigation/deeplink/A$a;

.field public static c:LNj/s;

.field public static d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/A;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/navigation/deeplink/A;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/navigation/deeplink/A;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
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

.method public static b(ILandroid/content/Intent;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/A;->c:LNj/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/D;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/navigation/deeplink/D;-><init>(ILandroid/content/Intent;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LNj/x0;->m0(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    sput-object p0, Lcom/apple/android/music/navigation/deeplink/A;->c:LNj/s;

    .line 15
    .line 16
    sput-object p0, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    sput-boolean p0, Lcom/apple/android/music/navigation/deeplink/A;->d:Z

    .line 20
    .line 21
    return-void
.end method

.method public static c(ILandroid/content/Intent;Landroidx/fragment/app/t;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    iget-boolean v1, v0, Lcom/apple/android/music/navigation/deeplink/A$a;->c:Z

    .line 9
    .line 10
    if-eqz v1, :cond_5

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    iget v2, v0, Lcom/apple/android/music/navigation/deeplink/A$a;->a:I

    .line 14
    .line 15
    if-ge v2, v1, :cond_5

    .line 16
    .line 17
    const-string v1, "music_user_token"

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :cond_1
    new-instance v2, Landroid/net/Uri$Builder;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/net/Uri$Builder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "musicsdk"

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v3, v0, Lcom/apple/android/music/navigation/deeplink/A$a;->b:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v4, "authenticateresult"

    .line 51
    .line 52
    invoke-virtual {v2, v4}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const-string v4, "usertoken"

    .line 72
    .line 73
    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v2, v4, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :goto_1
    const-string v1, "music_user_token_error"

    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_4

    .line 88
    .line 89
    sget-object v4, LCa/d;->UNKNOWN:LCa/d;

    .line 90
    .line 91
    invoke-virtual {v4}, LCa/d;->a()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    invoke-virtual {p1, v1, v5}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, LCa/d;->a()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-virtual {p1, v1, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v2, v1, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 111
    .line 112
    .line 113
    :cond_4
    :goto_2
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    const-string v2, "build(...)"

    .line 118
    .line 119
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-static {p2, v3, v1}, Lcom/apple/android/music/navigation/deeplink/A;->d(Landroidx/fragment/app/t;Ljava/lang/String;Landroid/net/Uri;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    invoke-static {p0, p1}, Lcom/apple/android/music/navigation/deeplink/A;->b(ILandroid/content/Intent;)V

    .line 126
    .line 127
    .line 128
    if-eqz v0, :cond_7

    .line 129
    .line 130
    iget-boolean p0, v0, Lcom/apple/android/music/navigation/deeplink/A$a;->c:Z

    .line 131
    .line 132
    if-eqz p0, :cond_6

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_6
    const/4 p0, 0x1

    .line 136
    invoke-virtual {p2, p0}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    .line 137
    .line 138
    .line 139
    :cond_7
    :goto_3
    return-void
.end method

.method public static d(Landroidx/fragment/app/t;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v0, Landroid/content/Intent;

    .line 14
    .line 15
    const-string v1, "android.intent.action.VIEW"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    const/high16 p1, 0x10000000

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p0

    .line 36
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, Ljava/lang/Throwable;

    .line 44
    .line 45
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Llb/b;->k()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v3, "SecurityException! musicSDK return uri: "

    .line 56
    .line 57
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p2, ", storefront: "

    .line 64
    .line 65
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-direct {v0, p2, p0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :catch_1
    :cond_1
    :goto_0
    return-void
.end method

.method public static final e(Landroidx/fragment/app/t;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "sdk_auth_result_code"

    .line 24
    .line 25
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    const-string v1, "sdk_auth_result_data"

    .line 29
    .line 30
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    invoke-virtual {p0, p2, p1}, Landroidx/fragment/app/G;->g0(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v1, v0}, Lcom/apple/android/music/navigation/deeplink/A;->b(ILandroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "sdk_auth_result_key"

    .line 52
    .line 53
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/4 p1, 0x4

    .line 57
    const p2, 0x7f0a0970

    .line 58
    .line 59
    .line 60
    invoke-static {p0, p2, v0, p1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public static f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/t;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "url"

    .line 7
    .line 8
    const-string v2, "https://finance-app.itunes.apple.com/sdkSubscribe"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "developer_token"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "sdk_app_package"

    .line 19
    .line 20
    invoke-virtual {v0, p0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string p0, "sdk_app_name"

    .line 24
    .line 25
    invoke-virtual {v0, p0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    invoke-static {p3, v0, p0}, Lcom/apple/android/music/navigation/deeplink/A;->e(Landroidx/fragment/app/t;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/navigation/deeplink/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/navigation/deeplink/B;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/navigation/deeplink/B;->c:I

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
    iput v1, v0, Lcom/apple/android/music/navigation/deeplink/B;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/B;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/navigation/deeplink/B;-><init>(Lcom/apple/android/music/navigation/deeplink/A;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/navigation/deeplink/B;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/navigation/deeplink/B;->c:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v3, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance p0, LNj/s;

    .line 56
    .line 57
    invoke-direct {p0}, LNj/s;-><init>()V

    .line 58
    .line 59
    .line 60
    sput-object p0, Lcom/apple/android/music/navigation/deeplink/A;->c:LNj/s;

    .line 61
    .line 62
    :try_start_1
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/C;

    .line 63
    .line 64
    invoke-direct {v1, p0, v4}, Lcom/apple/android/music/navigation/deeplink/C;-><init>(LNj/s;Lkotlin/coroutines/Continuation;)V

    .line 65
    .line 66
    .line 67
    iput v3, v0, Lcom/apple/android/music/navigation/deeplink/B;->c:I

    .line 68
    .line 69
    const-wide/32 v5, 0x493e0

    .line 70
    .line 71
    .line 72
    invoke-static {v5, v6, v1, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, p1, :cond_3

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/navigation/deeplink/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    .line 81
    sput-object v4, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 82
    .line 83
    sput-object v4, Lcom/apple/android/music/navigation/deeplink/A;->c:LNj/s;

    .line 84
    .line 85
    sput-boolean v2, Lcom/apple/android/music/navigation/deeplink/A;->d:Z

    .line 86
    .line 87
    return-object p0

    .line 88
    :goto_2
    sput-object v4, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 89
    .line 90
    sput-object v4, Lcom/apple/android/music/navigation/deeplink/A;->c:LNj/s;

    .line 91
    .line 92
    sput-boolean v2, Lcom/apple/android/music/navigation/deeplink/A;->d:Z

    .line 93
    .line 94
    throw p0
.end method
