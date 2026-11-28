.class public LH2/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "volley"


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

.method public static a(Landroid/content/Context;)LG2/n;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, LH2/t;->c(Landroid/content/Context;LH2/i;)LG2/n;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static b(Landroid/content/Context;I)LG2/n;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, LH2/t;->d(Landroid/content/Context;LH2/i;I)LG2/n;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static c(Landroid/content/Context;LH2/i;)LG2/n;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-static {p0, p1, v0}, LH2/t;->d(Landroid/content/Context;LH2/i;I)LG2/n;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static d(Landroid/content/Context;LH2/i;I)LG2/n;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "volley"

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {p0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "/"

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 39
    .line 40
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    nop

    .line 45
    :goto_0
    if-nez p1, :cond_0

    .line 46
    .line 47
    new-instance p1, LH2/j;

    .line 48
    .line 49
    invoke-direct {p1}, LH2/j;-><init>()V

    .line 50
    .line 51
    .line 52
    :cond_0
    new-instance p0, LH2/c;

    .line 53
    .line 54
    invoke-direct {p0, p1}, LH2/c;-><init>(LH2/i;)V

    .line 55
    .line 56
    .line 57
    const/4 p1, -0x1

    .line 58
    if-gt p2, p1, :cond_1

    .line 59
    .line 60
    new-instance p1, LG2/n;

    .line 61
    .line 62
    new-instance p2, LH2/f;

    .line 63
    .line 64
    invoke-direct {p2, v0}, LH2/f;-><init>(Ljava/io/File;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p1, p2, p0}, LG2/n;-><init>(LG2/c;LG2/g;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    new-instance p1, LG2/n;

    .line 72
    .line 73
    new-instance v1, LH2/f;

    .line 74
    .line 75
    invoke-direct {v1, v0, p2}, LH2/f;-><init>(Ljava/io/File;I)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p1, v1, p0}, LG2/n;-><init>(LG2/c;LG2/g;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    invoke-virtual {p1}, LG2/n;->g()V

    .line 82
    .line 83
    .line 84
    return-object p1
.end method
