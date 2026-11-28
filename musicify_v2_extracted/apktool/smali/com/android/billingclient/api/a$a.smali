.class public final Lcom/android/billingclient/api/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public volatile a:LBh/b;

.field public final b:Landroid/content/Context;

.field public volatile c:Ls6/n;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Lcom/android/billingclient/api/b;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->c:Ls6/n;

    .line 4
    .line 5
    if-eqz v1, :cond_4

    .line 6
    .line 7
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 8
    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->c:Ls6/n;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/android/billingclient/api/a$a;->c:Ls6/n;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/android/billingclient/api/a$a;->b()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    new-instance v3, Lcom/android/billingclient/api/h;

    .line 31
    .line 32
    invoke-direct {v3, v1, v0, v2, p0}, Lcom/android/billingclient/api/h;-><init>(LBh/b;Landroid/content/Context;Ls6/n;Lcom/android/billingclient/api/a$a;)V

    .line 33
    .line 34
    .line 35
    return-object v3

    .line 36
    :cond_0
    new-instance v3, Lcom/android/billingclient/api/b;

    .line 37
    .line 38
    invoke-direct {v3, v1, v0, v2, p0}, Lcom/android/billingclient/api/b;-><init>(LBh/b;Landroid/content/Context;Ls6/n;Lcom/android/billingclient/api/a$a;)V

    .line 39
    .line 40
    .line 41
    return-object v3

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/android/billingclient/api/a$a;->b()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    new-instance v2, Lcom/android/billingclient/api/h;

    .line 51
    .line 52
    invoke-direct {v2, v1, v0, p0}, Lcom/android/billingclient/api/h;-><init>(LBh/b;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V

    .line 53
    .line 54
    .line 55
    return-object v2

    .line 56
    :cond_2
    new-instance v2, Lcom/android/billingclient/api/b;

    .line 57
    .line 58
    invoke-direct {v2, v1, v0, p0}, Lcom/android/billingclient/api/b;-><init>(LBh/b;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V

    .line 59
    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    const-string v0, "Pending purchases for one-time products must be supported."

    .line 65
    .line 66
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    const-string v0, "Please provide a valid listener for purchases updates."

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public final b()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object p0, p0, Lcom/android/billingclient/api/a$a;->b:Landroid/content/Context;

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/16 v2, 0x80

    .line 13
    .line 14
    invoke-virtual {v1, p0, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 19
    .line 20
    const-string v1, "com.google.android.play.billingclient.enableBillingOverridesTesting"

    .line 21
    .line 22
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return p0

    .line 27
    :catch_0
    const-string p0, "BillingClient"

    .line 28
    .line 29
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return v0
.end method
