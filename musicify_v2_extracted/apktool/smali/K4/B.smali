.class public final LK4/B;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/B$a;,
        LK4/B$b;,
        LK4/B$c;,
        LK4/B$d;
    }
.end annotation


# static fields
.field public static final b:Ljava/lang/Object;

.field public static volatile c:LK4/B;


# instance fields
.field public a:LK4/B$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LK4/B;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Landroid/content/Context;)LK4/B;
    .locals 3

    .line 1
    sget-object v0, LK4/B;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LK4/B;->c:LK4/B;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, LK4/B;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v2, LK4/B$a;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p0, v2, LK4/B$a;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v2, LK4/B$a;->b:Landroid/content/ContentResolver;

    .line 29
    .line 30
    iput-object v2, v1, LK4/B;->a:LK4/B$a;

    .line 31
    .line 32
    sput-object v1, LK4/B;->c:LK4/B;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    sget-object p0, LK4/B;->c:LK4/B;

    .line 38
    .line 39
    monitor-exit v0

    .line 40
    return-object p0

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p0
.end method


# virtual methods
.method public final b(LK4/B$b;)Z
    .locals 6

    .line 1
    iget-object p1, p1, LK4/B$b;->a:LK4/B$c;

    .line 2
    .line 3
    iget-object p0, p0, LK4/B;->a:LK4/B$a;

    .line 4
    .line 5
    iget-object v0, p0, LK4/B$a;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget v1, p1, LK4/B$d;->c:I

    .line 8
    .line 9
    iget-object v2, p1, LK4/B$d;->a:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    iget-object v5, p1, LK4/B$d;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v4, v5, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v4
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_0
    const/16 v4, 0x3e8

    .line 26
    .line 27
    if-eq v1, v4, :cond_3

    .line 28
    .line 29
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eq v1, v4, :cond_3

    .line 34
    .line 35
    const-string v1, "android.permission.MEDIA_CONTENT_CONTROL"

    .line 36
    .line 37
    iget v4, p1, LK4/B$d;->b:I

    .line 38
    .line 39
    iget v5, p1, LK4/B$d;->c:I

    .line 40
    .line 41
    invoke-virtual {v0, v1, v4, v5}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const-string v0, "android.permission.STATUS_BAR_SERVICE"

    .line 49
    .line 50
    invoke-virtual {p0, p1, v0}, LK4/B$a;->a(LK4/B$c;Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0, p1, v1}, LK4/B$a;->a(LK4/B$c;Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    iget-object p0, p0, LK4/B$a;->b:Landroid/content/ContentResolver;

    .line 63
    .line 64
    const-string p1, "enabled_notification_listeners"

    .line 65
    .line 66
    invoke-static {p0, p1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_4

    .line 71
    .line 72
    const-string p1, ":"

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    move p1, v3

    .line 79
    :goto_0
    array-length v0, p0

    .line 80
    if-ge p1, v0, :cond_4

    .line 81
    .line 82
    aget-object v0, p0, p1

    .line 83
    .line 84
    invoke-static {v0}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 105
    return p0

    .line 106
    :catch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    const-string p1, "Package "

    .line 109
    .line 110
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string p1, " doesn\'t exist"

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_2
    return v3
.end method
