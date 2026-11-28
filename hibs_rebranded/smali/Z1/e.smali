.class public LZ1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile g:LZ1/e; = null

.field public static h:Z = false


# instance fields
.field public a:LZ1/a;

.field public b:LZ1/a;

.field public c:LZ1/a;

.field public d:LZ1/a;

.field public e:LZ1/c;

.field public f:Landroid/content/BroadcastReceiver;


# direct methods
.method public static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZ1/a;

    .line 5
    .line 6
    const-string v1, "udid"

    .line 7
    .line 8
    invoke-direct {v0, v1}, LZ1/a;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LZ1/e;->a:LZ1/a;

    .line 12
    .line 13
    new-instance v0, LZ1/a;

    .line 14
    .line 15
    const-string v1, "oaid"

    .line 16
    .line 17
    invoke-direct {v0, v1}, LZ1/a;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LZ1/e;->b:LZ1/a;

    .line 21
    .line 22
    new-instance v0, LZ1/a;

    .line 23
    .line 24
    const-string v1, "vaid"

    .line 25
    .line 26
    invoke-direct {v0, v1}, LZ1/a;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LZ1/e;->d:LZ1/a;

    .line 30
    .line 31
    new-instance v0, LZ1/a;

    .line 32
    .line 33
    const-string v1, "aaid"

    .line 34
    .line 35
    invoke-direct {v0, v1}, LZ1/a;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LZ1/e;->c:LZ1/a;

    .line 39
    .line 40
    new-instance v0, LZ1/c;

    .line 41
    .line 42
    invoke-direct {v0}, LZ1/c;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LZ1/e;->e:LZ1/c;

    .line 46
    .line 47
    return-void
.end method

.method public static a(Landroid/database/Cursor;)LZ1/d;
    .locals 3

    .line 1
    new-instance v0, LZ1/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LZ1/d;-><init>(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    const-string p0, "parseValue fail, cursor is null."

    .line 11
    .line 12
    :goto_0
    invoke-static {p0}, LZ1/e;->e(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-interface {p0}, Landroid/database/Cursor;->isClosed()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    const-string p0, "parseValue fail, cursor is closed."

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 26
    .line 27
    .line 28
    const-string v1, "value"

    .line 29
    .line 30
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-ltz v1, :cond_2

    .line 35
    .line 36
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iput-object v1, v0, LZ1/d;->a:Ljava/lang/String;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const-string v1, "parseValue fail, index < 0."

    .line 44
    .line 45
    invoke-static {v1}, LZ1/e;->e(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    const-string v1, "code"

    .line 49
    .line 50
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-ltz v1, :cond_3

    .line 55
    .line 56
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, v0, LZ1/d;->b:I

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const-string v1, "parseCode fail, index < 0."

    .line 64
    .line 65
    invoke-static {v1}, LZ1/e;->e(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_2
    const-string v1, "expired"

    .line 69
    .line 70
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-ltz v1, :cond_4

    .line 75
    .line 76
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    iput-wide v1, v0, LZ1/d;->c:J

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    const-string p0, "parseExpired fail, index < 0."

    .line 84
    .line 85
    invoke-static {p0}, LZ1/e;->e(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :goto_3
    return-object v0
.end method

.method public static final b()LZ1/e;
    .locals 2

    .line 1
    sget-object v0, LZ1/e;->g:LZ1/e;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LZ1/e;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LZ1/e;->g:LZ1/e;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LZ1/e;

    .line 13
    .line 14
    invoke-direct {v1}, LZ1/e;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LZ1/e;->g:LZ1/e;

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
    sget-object v0, LZ1/e;->g:LZ1/e;

    .line 27
    .line 28
    return-object v0
.end method

.method public static d(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_1
    iget-object p1, p0, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 14
    .line 15
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 16
    .line 17
    and-int/lit8 p1, p1, 0x1

    .line 18
    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_2
    iget-object p0, p0, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 23
    .line 24
    return-object p0
.end method

.method public static e(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-boolean v0, LZ1/e;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "OpenIdManager"

    .line 6
    .line 7
    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static f(Z)V
    .locals 0

    .line 1
    sput-boolean p0, LZ1/e;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public static g(Landroid/content/Context;)Z
    .locals 8

    .line 1
    const-string v0, "querySupport version : 1.0.8"

    .line 2
    .line 3
    invoke-static {v0}, LZ1/e;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "content://com.meizu.flyme.openidsdk/"

    .line 7
    .line 8
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 p0, 0x1

    .line 19
    new-array v5, p0, [Ljava/lang/String;

    .line 20
    .line 21
    const-string v3, "supported"

    .line 22
    .line 23
    aput-object v3, v5, v0

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    if-eqz v7, :cond_2

    .line 33
    .line 34
    invoke-static {v7}, LZ1/e;->a(Landroid/database/Cursor;)LZ1/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v2, v1, LZ1/d;->b:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    const/16 v3, 0x3e8

    .line 41
    .line 42
    if-ne v3, v2, :cond_0

    .line 43
    .line 44
    const-string v2, "0"

    .line 45
    .line 46
    :try_start_1
    iget-object v1, v1, LZ1/d;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    goto :goto_3

    .line 57
    :catch_0
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 60
    :cond_1
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 61
    .line 62
    .line 63
    return v0

    .line 64
    :cond_2
    if-eqz v7, :cond_3

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_1
    :try_start_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "querySupport, Exception : "

    .line 70
    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0}, LZ1/e;->e(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    :goto_2
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 91
    .line 92
    .line 93
    :cond_3
    return v0

    .line 94
    :goto_3
    if-eqz v7, :cond_4

    .line 95
    .line 96
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 97
    .line 98
    .line 99
    :cond_4
    throw p0
.end method

.method public static j(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v0, "getAppVersion, Exception : "

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, LZ1/e;->e(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method


# virtual methods
.method public final c(Landroid/content/Context;LZ1/a;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    const-string p1, "getId, openId = null."

    .line 5
    .line 6
    :goto_0
    invoke-static {p1}, LZ1/e;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p2}, LZ1/a;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object p1, p2, LZ1/a;->b:Ljava/lang/String;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_1
    const/4 v1, 0x1

    .line 20
    invoke-virtual {p0, p1, v1}, LZ1/e;->h(Landroid/content/Context;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_2

    .line 25
    .line 26
    const-string p1, "getId, isSupported = false."

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {p0, p1, p2}, LZ1/e;->i(Landroid/content/Context;LZ1/a;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final h(Landroid/content/Context;Z)Z
    .locals 3

    .line 1
    iget-object v0, p0, LZ1/e;->e:LZ1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ1/c;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LZ1/e;->e:LZ1/c;

    .line 12
    .line 13
    invoke-virtual {p1}, LZ1/c;->e()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x0

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    const-string v1, "com.meizu.flyme.openidsdk"

    .line 27
    .line 28
    invoke-static {p2, v1}, LZ1/e;->d(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    return v0

    .line 39
    :cond_2
    invoke-static {p2, v1}, LZ1/e;->j(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object v0, p0, LZ1/e;->e:LZ1/c;

    .line 44
    .line 45
    invoke-virtual {v0}, LZ1/c;->b()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, LZ1/e;->e:LZ1/c;

    .line 52
    .line 53
    invoke-virtual {v0, p2}, LZ1/c;->c(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string p2, "use same version cache, safeVersion : "

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, LZ1/e;->e(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, LZ1/e;->e:LZ1/c;

    .line 73
    .line 74
    invoke-virtual {p1}, LZ1/c;->e()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_3
    iget-object v0, p0, LZ1/e;->e:LZ1/c;

    .line 80
    .line 81
    invoke-virtual {v0, p2}, LZ1/c;->d(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, LZ1/e;->g(Landroid/content/Context;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    const-string v0, "query support, result : "

    .line 93
    .line 94
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-static {p2}, LZ1/e;->e(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object p2, p0, LZ1/e;->e:LZ1/c;

    .line 102
    .line 103
    invoke-virtual {p2, p1}, LZ1/c;->a(Z)V

    .line 104
    .line 105
    .line 106
    return p1
.end method

.method public final i(Landroid/content/Context;LZ1/a;)Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "queryId : "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p2, LZ1/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, LZ1/e;->e(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "content://com.meizu.flyme.openidsdk/"

    .line 21
    .line 22
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v0, 0x0

    .line 27
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v7, 0x1

    .line 32
    new-array v5, v7, [Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p2, LZ1/a;->c:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    aput-object v3, v5, v8

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 43
    .line 44
    .line 45
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    :try_start_1
    invoke-static {v1}, LZ1/e;->a(Landroid/database/Cursor;)LZ1/d;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-object v0, v2, LZ1/d;->a:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p2, v0}, LZ1/a;->c(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-wide v3, v2, LZ1/d;->c:J

    .line 58
    .line 59
    invoke-virtual {p2, v3, v4}, LZ1/a;->b(J)V

    .line 60
    .line 61
    .line 62
    iget v3, v2, LZ1/d;->b:I

    .line 63
    .line 64
    invoke-virtual {p2, v3}, LZ1/a;->a(I)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    iget-object v4, p2, LZ1/a;->c:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v4, " errorCode : "

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget p2, p2, LZ1/a;->d:I

    .line 83
    .line 84
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {p2}, LZ1/e;->e(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget p2, v2, LZ1/d;->b:I

    .line 95
    .line 96
    const/16 v2, 0x3e8

    .line 97
    .line 98
    if-eq p2, v2, :cond_1

    .line 99
    .line 100
    invoke-virtual {p0, p1}, LZ1/e;->k(Landroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, p1, v8}, LZ1/e;->h(Landroid/content/Context;Z)Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-nez p2, :cond_1

    .line 108
    .line 109
    invoke-virtual {p0, p1, v7}, LZ1/e;->h(Landroid/content/Context;Z)Z

    .line 110
    .line 111
    .line 112
    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    const-string p2, "not support, forceQuery isSupported: "

    .line 114
    .line 115
    :try_start_2
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_0
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    goto :goto_1

    .line 124
    :catchall_0
    move-exception p1

    .line 125
    move-object v0, v1

    .line 126
    goto :goto_5

    .line 127
    :catch_0
    move-exception p1

    .line 128
    move-object p2, v0

    .line 129
    move-object v0, v1

    .line 130
    goto :goto_2

    .line 131
    :cond_0
    invoke-virtual {p0, p1, v8}, LZ1/e;->h(Landroid/content/Context;Z)Z

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    if-eqz p2, :cond_1

    .line 136
    .line 137
    invoke-virtual {p0, p1, v7}, LZ1/e;->h(Landroid/content/Context;Z)Z

    .line 138
    .line 139
    .line 140
    move-result p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 141
    const-string p2, "forceQuery isSupported : "

    .line 142
    .line 143
    :try_start_3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    goto :goto_0

    .line 148
    :goto_1
    invoke-static {p1}, LZ1/e;->e(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 149
    .line 150
    .line 151
    :cond_1
    if-eqz v1, :cond_3

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :catchall_1
    move-exception p1

    .line 155
    goto :goto_5

    .line 156
    :catch_1
    move-exception p1

    .line 157
    move-object p2, v0

    .line 158
    :goto_2
    :try_start_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    const-string v2, "queryId, Exception : "

    .line 161
    .line 162
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-static {p1}, LZ1/e;->e(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 177
    .line 178
    .line 179
    if-eqz v0, :cond_2

    .line 180
    .line 181
    move-object v1, v0

    .line 182
    move-object v0, p2

    .line 183
    :goto_3
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_2
    move-object v0, p2

    .line 188
    :cond_3
    :goto_4
    return-object v0

    .line 189
    :goto_5
    if-eqz v0, :cond_4

    .line 190
    .line 191
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 192
    .line 193
    .line 194
    :cond_4
    throw p1
.end method

.method public final declared-synchronized k(Landroid/content/Context;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LZ1/e;->f:Landroid/content/BroadcastReceiver;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/alipay/sdk/m/i0/e;

    .line 19
    .line 20
    invoke-direct {v1}, Lcom/alipay/sdk/m/i0/e;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, LZ1/e;->f:Landroid/content/BroadcastReceiver;

    .line 24
    .line 25
    const-string v2, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE"

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit p0

    .line 35
    throw p1
.end method
