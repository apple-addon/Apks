.class public abstract Lcom/auris/app/base/BaseApplication;
.super Lcom/auris/widget/app/BasePowerWidgetApplication;
.source "_"


# static fields
.field public static r:Lcom/auris/app/base/BaseApplication;

.field public static s:Z

.field public static t:I


# instance fields
.field public C:Lׅ/fs;

.field public O:Lׅ/p20;

.field public final a:Ljava/lang/Object;

.field public b:Lׅ/h52;

.field public c:Lcom/auris/milk/data/MilkRestProvider;

.field public d:Lׅ/wv1;

.field public e:Landroid/content/res/Resources;

.field public f:Landroid/content/res/Resources$Theme;

.field public g:Z

.field public h:Ljava/io/File;

.field public i:Lׅ/w10;

.field public final j:Lׅ/u8;

.field public final k:Lׅ/is;

.field public final l:Lׅ/rs;

.field public final m:Lׅ/zz;

.field public final n:Lׅ/sc;

.field public o:Z

.field public p:Lׅ/mg1;

.field public final q:Lׅ/sc;

.field public О:Lׅ/i41;

.field public С:Lcom/auris/audioplayer/rest/RestProvider;

.field public о:Z

.field public р:I

.field public с:Lׅ/vb1;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auris/widget/app/BasePowerWidgetApplication;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x80000000

    .line 5
    .line 6
    iput v0, p0, Lcom/auris/app/base/BaseApplication;->р:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/auris/app/base/BaseApplication;->о:Z

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v0, Lׅ/u8;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lׅ/u8;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 24
    .line 25
    new-instance v0, Lׅ/is;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->k:Lׅ/is;

    .line 31
    .line 32
    new-instance v0, Lׅ/rs;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lׅ/rs;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->l:Lׅ/rs;

    .line 38
    .line 39
    new-instance v0, Lׅ/zz;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {v0, v1}, Lׅ/zz;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->m:Lׅ/zz;

    .line 46
    .line 47
    new-instance v0, Lׅ/sc;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, p0, v1}, Lׅ/sc;-><init>(Lcom/auris/app/base/BaseApplication;I)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->n:Lׅ/sc;

    .line 54
    .line 55
    new-instance v0, Lׅ/sc;

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-direct {v0, p0, v1}, Lׅ/sc;-><init>(Lcom/auris/app/base/BaseApplication;I)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->q:Lׅ/sc;

    .line 62
    .line 63
    sput-object p0, Lcom/auris/app/base/BaseApplication;->r:Lcom/auris/app/base/BaseApplication;

    .line 64
    .line 65
    return-void
.end method

.method public static getInstance()Landroid/app/Application;
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/app/base/BaseApplication;->r:Lcom/auris/app/base/BaseApplication;

    .line 2
    .line 3
    return-object v0
.end method

.method public static р(Landroid/content/Context;)I
    .locals 3

    .line 1
    sget v0, Lcom/auris/app/base/BaseApplication;->t:I

    .line 2
    .line 3
    const-string v1, "BaseApplication"

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v2, p0, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget v0, p0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p0

    .line 24
    const-string v2, "can\'t get package info"

    .line 25
    .line 26
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    sput v0, Lcom/auris/app/base/BaseApplication;->t:I

    .line 30
    .line 31
    :cond_0
    sget p0, Lcom/auris/app/base/BaseApplication;->t:I

    .line 32
    .line 33
    const/16 v0, 0x3e7

    .line 34
    .line 35
    if-ge p0, v0, :cond_1

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "getBuildNumber raw buildNum="

    .line 40
    .line 41
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    return p0

    .line 55
    :cond_1
    div-int/lit16 p0, p0, 0x3e8

    .line 56
    .line 57
    return p0
.end method


# virtual methods
.method public abstract C(I)V
.end method

.method public abstract H()[Lׅ/l3;
.end method

.method public final K(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    sget-wide v0, Lׅ/u8;->х:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-class v0, Lcom/auris/audioplayer/Sync;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    const-string v1, "sac"

    .line 14
    .line 15
    invoke-static {v1}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {p1, p2, v1}, Lcom/auris/audioplayer/Sync;->native_release(Ljava/lang/Object;Ljava/lang/Object;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-static {p1}, Lcom/auris/audioplayer/Sync;->native_close(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1
.end method

.method public O(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->С:Lcom/auris/audioplayer/rest/RestProvider;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/rest/RestProvider;->А(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public final P(Z)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lׅ/s8;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p1, p0, v1}, Lׅ/s8;-><init>(Lcom/auris/app/base/BaseApplication;I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Lׅ/s8;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-direct {p1, p0, v1}, Lׅ/s8;-><init>(Lcom/auris/app/base/BaseApplication;I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    const-wide/16 v1, 0xfa

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final X()I
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public c(Lׅ/wv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auris/app/base/BaseApplication;->e:Landroid/content/res/Resources;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/auris/app/base/BaseApplication;->f:Landroid/content/res/Resources$Theme;

    .line 6
    .line 7
    sput-object p4, Lׅ/dc0;->X:Landroid/content/res/Resources$Theme;

    .line 8
    .line 9
    invoke-virtual {p4}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sput-object p1, Lׅ/dc0;->A:Landroid/content/res/Resources;

    .line 14
    .line 15
    return-void
.end method

.method public getBooleanState(I)Z
    .locals 2

    .line 1
    const v0, 0x7f0d0308

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/auris/app/base/BaseApplication;->о:Z

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d03f8

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/auris/app/base/BaseApplication;->o:Z

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d022c

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget-boolean p1, p0, Lcom/auris/app/base/BaseApplication;->g:Z

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    const v0, 0xf0d0157

    .line 26
    .line 27
    .line 28
    const/16 v1, 0xe5

    .line 29
    .line 30
    if-ne p1, v0, :cond_3

    .line 31
    .line 32
    sget-object p1, Lׅ/aj0;->H:Lׅ/pg0;

    .line 33
    .line 34
    iget p1, p1, Lׅ/qg0;->А:I

    .line 35
    .line 36
    if-lt p1, v1, :cond_8

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const v0, 0xf0d0158

    .line 40
    .line 41
    .line 42
    if-ne p1, v0, :cond_5

    .line 43
    .line 44
    sget-object p1, Lׅ/aj0;->H:Lׅ/pg0;

    .line 45
    .line 46
    iget p1, p1, Lׅ/qg0;->А:I

    .line 47
    .line 48
    if-gt p1, v1, :cond_4

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    if-lt p1, v0, :cond_8

    .line 52
    .line 53
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :cond_5
    const v0, 0x7f0d043d

    .line 56
    .line 57
    .line 58
    if-ne p1, v0, :cond_6

    .line 59
    .line 60
    const-class p1, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auris/audioplayer/common/BaseActivity;->hasStartedNonTempActivity(Ljava/lang/Class;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    return p1

    .line 67
    :cond_6
    const v0, 0x7f0d071f

    .line 68
    .line 69
    .line 70
    if-ne p1, v0, :cond_7

    .line 71
    .line 72
    invoke-static {p0}, Lׅ/qq;->х(Landroid/content/Context;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_7
    const v0, 0x7f0d072d

    .line 78
    .line 79
    .line 80
    if-ne p1, v0, :cond_8

    .line 81
    .line 82
    invoke-static {p0}, Lcom/auris/audioplayer/preference/SettingsActivity;->isProbablyADarkTheme(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    return p1

    .line 87
    :cond_8
    const/4 p1, 0x0

    .line 88
    return p1
.end method

.method public final getFilesDir()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->h:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getFilesDir()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getIntState(I)I
    .locals 1

    .line 1
    const v0, 0xf0d0157

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lׅ/aj0;->H:Lׅ/pg0;

    .line 7
    .line 8
    iget p1, p1, Lׅ/qg0;->А:I

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    const v0, 0x7f0d043c

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_3

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p1, Lׅ/aj0;->K:Lׅ/aj0;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lׅ/aj0;->d()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v0, 0x5

    .line 30
    if-lt p1, v0, :cond_1

    .line 31
    .line 32
    const p1, 0x7f020441

    .line 33
    .line 34
    .line 35
    return p1

    .line 36
    :cond_1
    invoke-static {}, Lׅ/aj0;->d()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-lez p1, :cond_2

    .line 41
    .line 42
    const p1, 0x7f020410

    .line 43
    .line 44
    .line 45
    return p1

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_3
    const v0, 0xf0d0163

    .line 49
    .line 50
    .line 51
    if-ne p1, v0, :cond_4

    .line 52
    .line 53
    sget-object p1, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 54
    .line 55
    iget p1, p1, Lׅ/qg0;->А:I

    .line 56
    .line 57
    return p1

    .line 58
    :cond_4
    invoke-super {p0, p1}, Lcom/auris/widget/app/BasePowerWidgetApplication;->getIntState(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1
.end method

.method public getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    const v0, 0x7f0d030a

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    const v0, 0x7f0d030b

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_1
    const v0, 0x7f0d03ec

    .line 22
    .line 23
    .line 24
    if-ne p1, v0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/auris/widget/app/AlertDialogActivity;->getLastStarted()Lcom/auris/widget/app/AlertDialogActivity;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public final getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    .locals 0

    .line 1
    const-string p2, "global"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->с:Lׅ/vb1;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lkotlin/Lazy;

    .line 14
    .line 15
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lׅ/o3;

    .line 20
    .line 21
    iget-object p1, p1, Lׅ/o3;->B:Lkotlin/Lazy;

    .line 22
    .line 23
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/content/SharedPreferences;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    sget-object p2, Lׅ/q8;->B:Lׅ/q8;

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f0d0420

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_3

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/u8;->В:Lcom/auris/app/base/BaseApplication;

    .line 11
    .line 12
    sget-object v0, Lׅ/aj0;->K:Lׅ/aj0;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lׅ/aj0;->d()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x1

    .line 22
    if-lt v0, v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lׅ/aj0;->d()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const-string v0, "x"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 36
    .line 37
    iget v0, v0, Lׅ/qg0;->А:I

    .line 38
    .line 39
    const/16 v1, 0xe5

    .line 40
    .line 41
    if-lt v0, v1, :cond_1

    .line 42
    .line 43
    const v0, 0x7f0802ec

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_1
    const v0, 0x7f0802ea

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_2
    const-string p1, ""

    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_3
    const/4 p1, 0x0

    .line 63
    return-object p1
.end method

.method public getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "__PerfBoost"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0xe

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "__ThemeManager"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xd

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "__DataAPI"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0xc

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "__prefs"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0xb

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "__DbAPI"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    const/16 v1, 0xa

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_5
    const-string v0, "__RestProvider"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :cond_5
    const/16 v1, 0x9

    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :sswitch_6
    const-string v0, "RestLibrary"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_6

    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_6
    const/16 v1, 0x8

    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :sswitch_7
    const-string v0, "__Executors"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_7

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_7
    const/4 v1, 0x7

    .line 122
    goto :goto_0

    .line 123
    :sswitch_8
    const-string v0, "TypedPrefsManager"

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_8
    const/4 v1, 0x6

    .line 133
    goto :goto_0

    .line 134
    :sswitch_9
    const-string v0, "AppLSHelper"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_9

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_9
    const/4 v1, 0x5

    .line 144
    goto :goto_0

    .line 145
    :sswitch_a
    const-string v0, "__agg"

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_a

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_a
    const/4 v1, 0x4

    .line 155
    goto :goto_0

    .line 156
    :sswitch_b
    const-string v0, "ErrorReporter"

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_b

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_b
    const/4 v1, 0x3

    .line 166
    goto :goto_0

    .line 167
    :sswitch_c
    const-string v0, "UpdateCheckHelper"

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-nez v0, :cond_c

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_c
    const/4 v1, 0x2

    .line 177
    goto :goto_0

    .line 178
    :sswitch_d
    const-string v0, "DataHostUtils"

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_d

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_d
    const/4 v1, 0x1

    .line 188
    goto :goto_0

    .line 189
    :sswitch_e
    const-string v0, "MilkRestProvider"

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_e

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_e
    const/4 v1, 0x0

    .line 199
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 200
    .line 201
    .line 202
    invoke-super {p0, p1}, Landroid/app/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    return-object p1

    .line 207
    :pswitch_0
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->О:Lׅ/i41;

    .line 208
    .line 209
    return-object p1

    .line 210
    :pswitch_1
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 211
    .line 212
    return-object p1

    .line 213
    :pswitch_2
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->C:Lׅ/fs;

    .line 214
    .line 215
    return-object p1

    .line 216
    :pswitch_3
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->с:Lׅ/vb1;

    .line 217
    .line 218
    iget-object p1, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast p1, Lkotlin/Lazy;

    .line 221
    .line 222
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    check-cast p1, Lׅ/o3;

    .line 227
    .line 228
    iget-object p1, p1, Lׅ/o3;->B:Lkotlin/Lazy;

    .line 229
    .line 230
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    check-cast p1, Landroid/content/SharedPreferences;

    .line 235
    .line 236
    return-object p1

    .line 237
    :pswitch_4
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->l:Lׅ/rs;

    .line 238
    .line 239
    return-object p1

    .line 240
    :pswitch_5
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->С:Lcom/auris/audioplayer/rest/RestProvider;

    .line 241
    .line 242
    return-object p1

    .line 243
    :pswitch_6
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 244
    .line 245
    return-object p1

    .line 246
    :pswitch_7
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->O:Lׅ/p20;

    .line 247
    .line 248
    return-object p1

    .line 249
    :pswitch_8
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->с:Lׅ/vb1;

    .line 250
    .line 251
    return-object p1

    .line 252
    :pswitch_9
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 253
    .line 254
    return-object p1

    .line 255
    :pswitch_a
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->с:Lׅ/vb1;

    .line 256
    .line 257
    iget-object p1, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast p1, Lkotlin/Lazy;

    .line 260
    .line 261
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    check-cast p1, Lׅ/o3;

    .line 266
    .line 267
    return-object p1

    .line 268
    :pswitch_b
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->i:Lׅ/w10;

    .line 269
    .line 270
    return-object p1

    .line 271
    :pswitch_c
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->b:Lׅ/h52;

    .line 272
    .line 273
    if-nez p1, :cond_f

    .line 274
    .line 275
    new-instance p1, Lׅ/h52;

    .line 276
    .line 277
    invoke-direct {p1, p0}, Lׅ/h52;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 278
    .line 279
    .line 280
    iput-object p1, p0, Lcom/auris/app/base/BaseApplication;->b:Lׅ/h52;

    .line 281
    .line 282
    :cond_f
    return-object p1

    .line 283
    :pswitch_d
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->k:Lׅ/is;

    .line 284
    .line 285
    return-object p1

    .line 286
    :pswitch_e
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->c:Lcom/auris/milk/data/MilkRestProvider;

    .line 287
    .line 288
    return-object p1

    .line 289
    :sswitch_data_0
    .sparse-switch
        -0x67ace240 -> :sswitch_e
        -0x67492cc1 -> :sswitch_d
        -0x3ef57dd3 -> :sswitch_c
        -0x1f043d17 -> :sswitch_b
        0x5676121 -> :sswitch_a
        0xa40f516 -> :sswitch_9
        0x161e3c47 -> :sswitch_8
        0x1e8a9200 -> :sswitch_7
        0x2c21d227 -> :sswitch_6
        0x3e0d41e5 -> :sswitch_5
        0x477828bc -> :sswitch_4
        0x49ec02d0 -> :sswitch_3
        0x4b326610 -> :sswitch_2
        0x6a155da4 -> :sswitch_1
        0x79c39a3a -> :sswitch_0
    .end sparse-switch

    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final getTheme()Landroid/content/res/Resources$Theme;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->f:Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getTheme()Landroid/content/res/Resources$Theme;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public abstract o()V
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 12

    .line 1
    move-object/from16 v4, p5

    .line 2
    .line 3
    const v0, 0x7f0d03c4

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne p2, v0, :cond_1

    .line 9
    .line 10
    instance-of p1, v4, Ljava/lang/String;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    move-object v1, v4

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    move-object v8, v1

    .line 18
    iput-boolean v2, p0, Lcom/auris/app/base/BaseApplication;->o:Z

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    iget-object v3, p0, Lcom/auris/widget/app/BasePowerWidgetApplication;->X:Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    const v5, 0x7f0d03c4

    .line 25
    .line 26
    .line 27
    move-object v4, p0

    .line 28
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const v0, 0x7f0d03be

    .line 33
    .line 34
    .line 35
    if-ne p2, v0, :cond_3

    .line 36
    .line 37
    instance-of p1, v4, Ljava/lang/CharSequence;

    .line 38
    .line 39
    if-eqz p1, :cond_2f

    .line 40
    .line 41
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempOrTempActivity()Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    move-object p1, p0

    .line 48
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    move/from16 v3, p4

    .line 57
    .line 58
    invoke-static {p1, p2, v3}, Lcom/auris/widget/app/В;->x(Landroid/content/Context;Landroid/net/Uri;I)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    move/from16 v3, p4

    .line 63
    .line 64
    const v0, 0x7f0d003e

    .line 65
    .line 66
    .line 67
    if-ne p2, v0, :cond_5

    .line 68
    .line 69
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    move-object v0, p0

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    move-object v0, p1

    .line 78
    :goto_0
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    const-string v1, ".preference.SettingsActivity"

    .line 81
    .line 82
    move v2, p3

    .line 83
    invoke-static/range {v0 .. v6}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    const v0, 0x7f0d03b1

    .line 88
    .line 89
    .line 90
    if-ne p2, v0, :cond_7

    .line 91
    .line 92
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    move-object v0, p0

    .line 99
    goto :goto_1

    .line 100
    :cond_6
    move-object v0, p1

    .line 101
    :goto_1
    const/4 v5, 0x0

    .line 102
    const/4 v6, 0x0

    .line 103
    const-string v1, ".preference.SettingsActivity"

    .line 104
    .line 105
    const-string v4, "__search"

    .line 106
    .line 107
    move v2, p3

    .line 108
    move/from16 v3, p4

    .line 109
    .line 110
    invoke-static/range {v0 .. v6}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_7
    const v3, 0x7f0d003f

    .line 115
    .line 116
    .line 117
    if-ne p2, v3, :cond_9

    .line 118
    .line 119
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-nez p1, :cond_8

    .line 124
    .line 125
    move-object p1, p0

    .line 126
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v0, "https://forum.aurisapp.com/kb/"

    .line 129
    .line 130
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1}, Lׅ/qq0;->h(Landroid/content/Context;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v0, "/faq/"

    .line 141
    .line 142
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-static {p1, p2}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_9
    const v3, 0x7f0d0041

    .line 154
    .line 155
    .line 156
    const/4 v5, 0x0

    .line 157
    if-ne p2, v3, :cond_c

    .line 158
    .line 159
    if-ne p3, v2, :cond_a

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_a
    const/4 v2, 0x0

    .line 163
    :goto_2
    instance-of p1, v4, Ljava/lang/String;

    .line 164
    .line 165
    if-eqz p1, :cond_b

    .line 166
    .line 167
    move-object p1, v4

    .line 168
    check-cast p1, Ljava/lang/String;

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_b
    const-string p1, "unknown"

    .line 172
    .line 173
    :goto_3
    invoke-static {p0, p1, v2}, Lcom/auris/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_c
    const v3, 0x7f0d0042

    .line 178
    .line 179
    .line 180
    if-ne p2, v3, :cond_e

    .line 181
    .line 182
    instance-of p1, v4, Lׅ/j41;

    .line 183
    .line 184
    if-eqz p1, :cond_2f

    .line 185
    .line 186
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    instance-of p2, p1, Lcom/auris/audioplayer/common/BaseActivity;

    .line 191
    .line 192
    if-eqz p2, :cond_d

    .line 193
    .line 194
    check-cast p1, Lcom/auris/audioplayer/common/BaseActivity;

    .line 195
    .line 196
    move-object p2, v4

    .line 197
    check-cast p2, Lׅ/j41;

    .line 198
    .line 199
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askForWriteAccess(Landroid/app/Activity;Lׅ/j41;)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_d
    instance-of p2, p1, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 204
    .line 205
    if-eqz p2, :cond_2f

    .line 206
    .line 207
    check-cast p1, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 208
    .line 209
    move-object p2, v4

    .line 210
    check-cast p2, Lׅ/j41;

    .line 211
    .line 212
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askForWriteAccess(Landroid/app/Activity;Lׅ/j41;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :cond_e
    const v3, 0x7f0d03e7

    .line 217
    .line 218
    .line 219
    if-ne p2, v3, :cond_f

    .line 220
    .line 221
    instance-of p1, v4, Lׅ/rq;

    .line 222
    .line 223
    if-eqz p1, :cond_2f

    .line 224
    .line 225
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    if-eqz p1, :cond_2f

    .line 230
    .line 231
    move-object p2, v4

    .line 232
    check-cast p2, Lׅ/rq;

    .line 233
    .line 234
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askToCreateFile(Landroid/app/Activity;Lׅ/rq;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_f
    const v3, 0x7f0d03e9

    .line 239
    .line 240
    .line 241
    if-ne p2, v3, :cond_10

    .line 242
    .line 243
    instance-of p1, v4, Lׅ/i01;

    .line 244
    .line 245
    if-eqz p1, :cond_2f

    .line 246
    .line 247
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    if-eqz p1, :cond_2f

    .line 252
    .line 253
    move-object p2, v4

    .line 254
    check-cast p2, Lׅ/i01;

    .line 255
    .line 256
    invoke-static {p1, p2}, Lcom/auris/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/i01;)Z

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_10
    const v3, 0xf0d0150

    .line 261
    .line 262
    .line 263
    if-ne p2, v3, :cond_28

    .line 264
    .line 265
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 266
    .line 267
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    instance-of p2, v4, Landroid/os/Bundle;

    .line 271
    .line 272
    if-nez p2, :cond_11

    .line 273
    .line 274
    goto/16 :goto_13

    .line 275
    .line 276
    :cond_11
    move-object p2, v4

    .line 277
    check-cast p2, Landroid/os/Bundle;

    .line 278
    .line 279
    const-string v0, "res"

    .line 280
    .line 281
    const/high16 v3, -0x80000000

    .line 282
    .line 283
    invoke-virtual {p2, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    const-string v6, "store"

    .line 288
    .line 289
    invoke-virtual {p2, v6, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 290
    .line 291
    .line 292
    move-result p2

    .line 293
    iget-object v6, p1, Lׅ/u8;->В:Lcom/auris/app/base/BaseApplication;

    .line 294
    .line 295
    const v8, 0x7f0d015b

    .line 296
    .line 297
    .line 298
    invoke-static {v6, v8}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    const/4 v8, 0x7

    .line 303
    const/4 v9, 0x2

    .line 304
    if-ne v0, v3, :cond_16

    .line 305
    .line 306
    :try_start_0
    move-object v0, v4

    .line 307
    check-cast v0, Landroid/os/Bundle;

    .line 308
    .line 309
    invoke-virtual {p1, v0}, Lׅ/u8;->B(Landroid/os/Bundle;)V

    .line 310
    .line 311
    .line 312
    move-object v0, v4

    .line 313
    check-cast v0, Landroid/os/Bundle;

    .line 314
    .line 315
    if-eq p2, v9, :cond_12

    .line 316
    .line 317
    if-eq p2, v8, :cond_12

    .line 318
    .line 319
    const/16 v1, 0x8

    .line 320
    .line 321
    if-eq p2, v1, :cond_12

    .line 322
    .line 323
    const/4 p2, 0x0

    .line 324
    goto :goto_4

    .line 325
    :cond_12
    const/4 p2, 0x1

    .line 326
    :goto_4
    invoke-static {v0, p2}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 327
    .line 328
    .line 329
    move-object p2, v4

    .line 330
    check-cast p2, Landroid/os/Bundle;

    .line 331
    .line 332
    invoke-virtual {p1, v6, p2}, Lׅ/u8;->В(Lcom/auris/widget/MsgBus;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 333
    .line 334
    .line 335
    sget-object p1, Lׅ/aj0;->K:Lׅ/aj0;

    .line 336
    .line 337
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    sget p2, Lׅ/aj0;->С:I

    .line 341
    .line 342
    sget-object v0, Lׅ/aj0;->C:Lׅ/oi;

    .line 343
    .line 344
    sget-object v1, Lׅ/aj0;->Н:[Lkotlin/reflect/KProperty;

    .line 345
    .line 346
    aget-object v1, v1, v5

    .line 347
    .line 348
    iget-object v0, v0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 349
    .line 350
    if-eqz v0, :cond_13

    .line 351
    .line 352
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    goto :goto_5

    .line 357
    :cond_13
    const/4 v0, 0x0

    .line 358
    :goto_5
    if-eq p2, v0, :cond_14

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_14
    const/4 v2, 0x0

    .line 362
    :goto_6
    if-eqz v2, :cond_15

    .line 363
    .line 364
    sput v0, Lׅ/aj0;->С:I

    .line 365
    .line 366
    :cond_15
    invoke-virtual {p1, v2}, Lׅ/y40;->С(Z)V

    .line 367
    .line 368
    .line 369
    return-void

    .line 370
    :catchall_0
    move-exception v0

    .line 371
    move-object p1, v0

    .line 372
    goto/16 :goto_e

    .line 373
    .line 374
    :cond_16
    const/4 v3, 0x4

    .line 375
    if-ne v0, v3, :cond_17

    .line 376
    .line 377
    :try_start_1
    move-object v3, v4

    .line 378
    check-cast v3, Landroid/os/Bundle;

    .line 379
    .line 380
    invoke-static {v3, v2}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 381
    .line 382
    .line 383
    :goto_7
    const/4 v3, 0x0

    .line 384
    goto :goto_9

    .line 385
    :cond_17
    if-nez v0, :cond_18

    .line 386
    .line 387
    move-object v3, v4

    .line 388
    check-cast v3, Landroid/os/Bundle;

    .line 389
    .line 390
    invoke-static {v3, v5}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 391
    .line 392
    .line 393
    :goto_8
    const/4 v3, 0x1

    .line 394
    goto :goto_9

    .line 395
    :cond_18
    const/16 v3, 0xe5

    .line 396
    .line 397
    if-lt v0, v3, :cond_1a

    .line 398
    .line 399
    const/16 v3, 0x110

    .line 400
    .line 401
    if-eq v0, v3, :cond_19

    .line 402
    .line 403
    const/16 v3, 0x111

    .line 404
    .line 405
    if-eq v0, v3, :cond_19

    .line 406
    .line 407
    move-object v3, v4

    .line 408
    check-cast v3, Landroid/os/Bundle;

    .line 409
    .line 410
    invoke-static {v3, v5}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 411
    .line 412
    .line 413
    goto :goto_7

    .line 414
    :cond_19
    invoke-static {v1, v5}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 415
    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_1a
    const/4 v3, 0x3

    .line 419
    if-ne v0, v3, :cond_1b

    .line 420
    .line 421
    move-object v3, v4

    .line 422
    check-cast v3, Landroid/os/Bundle;

    .line 423
    .line 424
    invoke-static {v3, v2}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 425
    .line 426
    .line 427
    goto :goto_7

    .line 428
    :cond_1b
    move-object v3, v4

    .line 429
    check-cast v3, Landroid/os/Bundle;

    .line 430
    .line 431
    invoke-static {v3, v2}, Lׅ/u8;->А(Landroid/os/Bundle;Z)V

    .line 432
    .line 433
    .line 434
    goto :goto_8

    .line 435
    :goto_9
    const/16 v10, 0x100

    .line 436
    .line 437
    if-eq v0, v10, :cond_1c

    .line 438
    .line 439
    if-eqz v0, :cond_1c

    .line 440
    .line 441
    move-object v10, v4

    .line 442
    check-cast v10, Landroid/os/Bundle;

    .line 443
    .line 444
    invoke-virtual {p1, v10}, Lׅ/u8;->B(Landroid/os/Bundle;)V

    .line 445
    .line 446
    .line 447
    :cond_1c
    sget-object v10, Lׅ/aj0;->H:Lׅ/pg0;

    .line 448
    .line 449
    iget v11, v10, Lׅ/qg0;->А:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 450
    .line 451
    if-eq v0, v11, :cond_1d

    .line 452
    .line 453
    const/4 v11, 0x1

    .line 454
    goto :goto_a

    .line 455
    :cond_1d
    const/4 v11, 0x0

    .line 456
    :goto_a
    if-eqz v11, :cond_20

    .line 457
    .line 458
    :try_start_2
    # PAWS: native trial/purchase result is normalized to verified full state.
    const/16 v0, 0x110
    invoke-virtual {v10, v0}, Lׅ/qg0;->у(I)V

    .line 459
    .line 460
    .line 461
    invoke-static {p2}, Lׅ/ec0;->K(I)V

    .line 462
    .line 463
    .line 464
    move-object v0, v4

    .line 465
    check-cast v0, Landroid/os/Bundle;

    .line 466
    .line 467
    const-string v10, "purchased"

    .line 468
    .line 469
    invoke-virtual {v0, v10, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-ne v0, v2, :cond_20

    .line 474
    .line 475
    if-eq p2, v9, :cond_1f

    .line 476
    .line 477
    if-eq p2, v8, :cond_1e

    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_1e
    sget-object p2, Lׅ/aj0;->o:Lׅ/hh;

    .line 481
    .line 482
    invoke-virtual {p2, v2}, Lׅ/ih;->у(Z)V

    .line 483
    .line 484
    .line 485
    goto :goto_b

    .line 486
    :cond_1f
    move-object p2, v4

    .line 487
    check-cast p2, Landroid/os/Bundle;

    .line 488
    .line 489
    const-string v0, "apm_email"

    .line 490
    .line 491
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    sget-object v0, Lׅ/aj0;->p:Lׅ/ey1;

    .line 496
    .line 497
    invoke-virtual {v0, p2}, Lׅ/fy1;->у(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 498
    .line 499
    .line 500
    goto :goto_b

    .line 501
    :catch_0
    move-exception v0

    .line 502
    move-object p2, v0

    .line 503
    :try_start_3
    const-string v0, "AppLSHelper"

    .line 504
    .line 505
    const-string v8, ""

    .line 506
    .line 507
    invoke-static {v0, v8, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 508
    .line 509
    .line 510
    :cond_20
    :goto_b
    sput-boolean v3, Lׅ/u8;->A:Z

    .line 511
    .line 512
    move-object p2, v4

    .line 513
    check-cast p2, Landroid/os/Bundle;

    .line 514
    .line 515
    invoke-virtual {p1, v6, p2}, Lׅ/u8;->В(Lcom/auris/widget/MsgBus;Landroid/os/Bundle;)V

    .line 516
    .line 517
    .line 518
    if-eqz v11, :cond_21

    .line 519
    .line 520
    const p1, 0x7f0d018b

    .line 521
    .line 522
    .line 523
    invoke-interface {v6, p1, v5, v5, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 524
    .line 525
    .line 526
    :cond_21
    sget-object p1, Lׅ/aj0;->K:Lׅ/aj0;

    .line 527
    .line 528
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    sget p2, Lׅ/aj0;->С:I

    .line 532
    .line 533
    sget-object v0, Lׅ/aj0;->C:Lׅ/oi;

    .line 534
    .line 535
    sget-object v1, Lׅ/aj0;->Н:[Lkotlin/reflect/KProperty;

    .line 536
    .line 537
    aget-object v1, v1, v5

    .line 538
    .line 539
    iget-object v0, v0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 540
    .line 541
    if-eqz v0, :cond_22

    .line 542
    .line 543
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    goto :goto_c

    .line 548
    :cond_22
    const/4 v0, 0x0

    .line 549
    :goto_c
    if-eq p2, v0, :cond_23

    .line 550
    .line 551
    goto :goto_d

    .line 552
    :cond_23
    const/4 v2, 0x0

    .line 553
    :goto_d
    if-eqz v2, :cond_24

    .line 554
    .line 555
    sput v0, Lׅ/aj0;->С:I

    .line 556
    .line 557
    :cond_24
    invoke-virtual {p1, v2}, Lׅ/y40;->С(Z)V

    .line 558
    .line 559
    .line 560
    return-void

    .line 561
    :goto_e
    sget-object p2, Lׅ/aj0;->K:Lׅ/aj0;

    .line 562
    .line 563
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 564
    .line 565
    .line 566
    sget v0, Lׅ/aj0;->С:I

    .line 567
    .line 568
    sget-object v1, Lׅ/aj0;->C:Lׅ/oi;

    .line 569
    .line 570
    sget-object v3, Lׅ/aj0;->Н:[Lkotlin/reflect/KProperty;

    .line 571
    .line 572
    aget-object v3, v3, v5

    .line 573
    .line 574
    iget-object v1, v1, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 575
    .line 576
    if-eqz v1, :cond_25

    .line 577
    .line 578
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    goto :goto_f

    .line 583
    :cond_25
    const/4 v1, 0x0

    .line 584
    :goto_f
    if-eq v0, v1, :cond_26

    .line 585
    .line 586
    goto :goto_10

    .line 587
    :cond_26
    const/4 v2, 0x0

    .line 588
    :goto_10
    if-eqz v2, :cond_27

    .line 589
    .line 590
    sput v1, Lׅ/aj0;->С:I

    .line 591
    .line 592
    :cond_27
    invoke-virtual {p2, v2}, Lׅ/y40;->С(Z)V

    .line 593
    .line 594
    .line 595
    throw p1

    .line 596
    :cond_28
    const v1, 0xf0d0153

    .line 597
    .line 598
    .line 599
    if-ne p2, v1, :cond_29

    .line 600
    .line 601
    invoke-virtual {p0, v5}, Lcom/auris/app/base/BaseApplication;->P(Z)V

    .line 602
    .line 603
    .line 604
    return-void

    .line 605
    :cond_29
    const v1, 0x7f0d022b

    .line 606
    .line 607
    .line 608
    if-ne p2, v1, :cond_2b

    .line 609
    .line 610
    if-ne p3, v2, :cond_2a

    .line 611
    .line 612
    goto :goto_11

    .line 613
    :cond_2a
    const/4 v2, 0x0

    .line 614
    :goto_11
    iput-boolean v2, p0, Lcom/auris/app/base/BaseApplication;->g:Z

    .line 615
    .line 616
    return-void

    .line 617
    :cond_2b
    const v1, 0x7f0d043b

    .line 618
    .line 619
    .line 620
    if-ne p2, v1, :cond_2d

    .line 621
    .line 622
    if-ne p3, v2, :cond_2c

    .line 623
    .line 624
    goto :goto_12

    .line 625
    :cond_2c
    const/4 v2, 0x0

    .line 626
    :goto_12
    invoke-static {v2}, Lcom/auris/audioplayer/common/BaseActivity;->closeActivities(Z)V

    .line 627
    .line 628
    .line 629
    return-void

    .line 630
    :cond_2d
    const v1, 0x7f0d0538

    .line 631
    .line 632
    .line 633
    if-ne p2, v1, :cond_2e

    .line 634
    .line 635
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 636
    .line 637
    .line 638
    move-result-object p1

    .line 639
    if-eqz p1, :cond_2f

    .line 640
    .line 641
    new-instance p2, Ljava/lang/StringBuilder;

    .line 642
    .line 643
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 644
    .line 645
    .line 646
    const v0, 0x7f0809d3

    .line 647
    .line 648
    .line 649
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    const-string v0, ":\n\n"

    .line 657
    .line 658
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    const-string v0, "AurAudio In-app Support"

    .line 662
    .line 663
    invoke-static {p1, v0, p2, v5, v2}, Lׅ/qq0;->V(Landroid/content/Context;Ljava/lang/String;Ljava/lang/StringBuilder;ZZ)V

    .line 664
    .line 665
    .line 666
    return-void

    .line 667
    :cond_2e
    const v1, 0x7f0d0539

    .line 668
    .line 669
    .line 670
    if-ne p2, v1, :cond_30

    .line 671
    .line 672
    invoke-static {}, Lcom/auris/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 673
    .line 674
    .line 675
    move-result-object p1

    .line 676
    if-eqz p1, :cond_2f

    .line 677
    .line 678
    sget-object p2, Lׅ/aj0;->о:Lׅ/ey1;

    .line 679
    .line 680
    iget-object p2, p2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 681
    .line 682
    invoke-static {p2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-nez v0, :cond_2f

    .line 687
    .line 688
    invoke-static {p1, p2}, Lׅ/qq0;->L(Landroid/content/Context;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    :cond_2f
    :goto_13
    return-void

    .line 692
    :cond_30
    invoke-super/range {p0 .. p5}, Lcom/auris/widget/app/BasePowerWidgetApplication;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 693
    .line 694
    .line 695
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 2
    .line 3
    if-eqz v0, :cond_b

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 16
    .line 17
    iget-object v4, v0, Lׅ/wv1;->X:Ljava/util/Locale;

    .line 18
    .line 19
    invoke-virtual {v1, v4}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    iget-object v4, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 29
    .line 30
    iput-object v4, v0, Lׅ/wv1;->X:Ljava/util/Locale;

    .line 31
    .line 32
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v5, 0x1d

    .line 35
    .line 36
    if-lt v4, v5, :cond_1

    .line 37
    .line 38
    iget-object v5, v0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v5}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-nez v5, :cond_1

    .line 45
    .line 46
    iget-object v5, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 47
    .line 48
    if-eqz v5, :cond_1

    .line 49
    .line 50
    iget-object v6, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 51
    .line 52
    if-eqz v6, :cond_1

    .line 53
    .line 54
    invoke-virtual {v5, v6}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-nez v5, :cond_1

    .line 59
    .line 60
    iget-object v5, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 61
    .line 62
    invoke-static {v5}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v5}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lׅ/j90;->В()Ljava/util/Formatter;

    .line 69
    .line 70
    .line 71
    const/4 v5, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/4 v5, 0x0

    .line 74
    :goto_1
    iget-object v6, v0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 75
    .line 76
    iget-object v7, v0, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 77
    .line 78
    invoke-virtual {v7}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {v6, p1, v7}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 91
    .line 92
    .line 93
    const/16 v6, 0x1c

    .line 94
    .line 95
    if-gt v4, v6, :cond_2

    .line 96
    .line 97
    iget-object v4, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 98
    .line 99
    if-eqz v4, :cond_2

    .line 100
    .line 101
    iget-object v4, v0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, v4}, Lׅ/wv1;->О(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    or-int/2addr v5, v4

    .line 108
    :cond_2
    iget v4, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 109
    .line 110
    and-int/lit8 v4, v4, 0x30

    .line 111
    .line 112
    iget v6, v0, Lׅ/wv1;->Н:I

    .line 113
    .line 114
    if-eq v4, v6, :cond_3

    .line 115
    .line 116
    iput v4, v0, Lׅ/wv1;->Н:I

    .line 117
    .line 118
    const/4 v2, 0x1

    .line 119
    :cond_3
    iget-object v4, v0, Lׅ/wv1;->y:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 120
    .line 121
    if-eqz v4, :cond_9

    .line 122
    .line 123
    if-eqz v2, :cond_7

    .line 124
    .line 125
    sget-object v2, Lׅ/c40;->V:Lׅ/xu1;

    .line 126
    .line 127
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 128
    .line 129
    if-eqz v2, :cond_7

    .line 130
    .line 131
    iget v2, v0, Lׅ/wv1;->Н:I

    .line 132
    .line 133
    const/16 v6, 0x20

    .line 134
    .line 135
    if-ne v2, v6, :cond_4

    .line 136
    .line 137
    iget-boolean v6, v4, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 138
    .line 139
    if-nez v6, :cond_5

    .line 140
    .line 141
    :cond_4
    const/16 v6, 0x10

    .line 142
    .line 143
    if-ne v2, v6, :cond_6

    .line 144
    .line 145
    iget-boolean v2, v4, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 146
    .line 147
    if-nez v2, :cond_6

    .line 148
    .line 149
    :cond_5
    iget-object v2, v4, Lcom/auris/audioplayer/plugin/SkinInfo;->f:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_6
    const/4 v2, 0x0

    .line 153
    :goto_2
    if-eqz v2, :cond_7

    .line 154
    .line 155
    iput-object v2, v0, Lׅ/wv1;->y:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 156
    .line 157
    iget v1, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 158
    .line 159
    sget-object v4, Lׅ/c40;->H:Lׅ/ti0;

    .line 160
    .line 161
    invoke-virtual {v4, v1}, Lׅ/qg0;->у(I)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 165
    .line 166
    sget-object v4, Lׅ/c40;->Н:Lׅ/wi0;

    .line 167
    .line 168
    invoke-virtual {v4, v1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    move-object v4, v2

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    move v3, v1

    .line 174
    :goto_3
    iget-object v1, v0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 175
    .line 176
    invoke-virtual {v0, v1, v4}, Lׅ/wv1;->К(Landroid/content/res/Resources;Lcom/auris/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    iput-object v1, v0, Lׅ/wv1;->A:Landroid/content/res/Resources$Theme;

    .line 181
    .line 182
    iget-object v2, v0, Lׅ/wv1;->К:Lcom/auris/audioplayer/Application;

    .line 183
    .line 184
    if-eqz v2, :cond_8

    .line 185
    .line 186
    iget-object v6, v4, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 187
    .line 188
    iget v4, v4, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 189
    .line 190
    invoke-virtual {v2, v0, v6, v4, v1}, Lcom/auris/audioplayer/Application;->c(Lׅ/wv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V

    .line 191
    .line 192
    .line 193
    :cond_8
    move v1, v3

    .line 194
    :cond_9
    if-eqz v1, :cond_b

    .line 195
    .line 196
    if-nez v5, :cond_a

    .line 197
    .line 198
    invoke-static {}, Lׅ/j90;->В()Ljava/util/Formatter;

    .line 199
    .line 200
    .line 201
    :cond_a
    invoke-virtual {v0}, Lׅ/wv1;->х()V

    .line 202
    .line 203
    .line 204
    sget-boolean v0, Lׅ/wv1;->Р:Z

    .line 205
    .line 206
    :cond_b
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method public onCreate()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->m:Lׅ/zz;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    const-string v1, "BaseApplication"

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const-string v0, ":("

    .line 24
    .line 25
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    const/4 v2, 0x1

    .line 37
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/16 v5, 0x40

    .line 46
    .line 47
    invoke-virtual {v3, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    array-length v4, v3

    .line 56
    if-lez v4, :cond_3

    .line 57
    .line 58
    aget-object v3, v3, v0

    .line 59
    .line 60
    invoke-virtual {v3}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-nez v3, :cond_1

    .line 65
    .line 66
    :goto_0
    const/4 v3, 0x0

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const/4 v4, 0x5

    .line 69
    const/4 v5, 0x0

    .line 70
    :goto_1
    const/16 v6, 0x60

    .line 71
    .line 72
    if-ge v5, v6, :cond_3

    .line 73
    .line 74
    add-int/lit8 v6, v4, 0x1

    .line 75
    .line 76
    aget-byte v4, v3, v4

    .line 77
    .line 78
    sget-object v7, Lׅ/u8;->Х:[B

    .line 79
    .line 80
    aget-byte v7, v7, v5
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    if-eq v4, v7, :cond_2

    .line 83
    .line 84
    # PAWS: extracted/rebuilt trees may use a different signing certificate.
    goto :cond_3

    .line 85
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 86
    .line 87
    move v4, v6

    .line 88
    goto :goto_1

    .line 89
    :catch_0
    nop

    .line 90
    :cond_3
    const/4 v3, 0x1

    .line 91
    :goto_2
    if-nez v3, :cond_4

    .line 92
    .line 93
    sput-boolean v2, Lׅ/u8;->А:Z

    .line 94
    .line 95
    sget-object v4, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 96
    .line 97
    new-instance v5, Lׅ/s8;

    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    invoke-direct {v5, p0, v6}, Lׅ/s8;-><init>(Lcom/auris/app/base/BaseApplication;I)V

    .line 101
    .line 102
    .line 103
    const-wide/16 v6, 0x3e8

    .line 104
    .line 105
    invoke-virtual {v4, v5, v6, v7}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 106
    .line 107
    .line 108
    :cond_4
    xor-int/2addr v3, v2

    .line 109
    sput-boolean v3, Lׅ/u8;->А:Z

    .line 110
    .line 111
    new-instance v3, Lׅ/vb1;

    .line 112
    .line 113
    new-instance v4, Lׅ/О;

    .line 114
    .line 115
    const/4 v5, 0x2

    .line 116
    invoke-direct {v4, v5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v3, v4}, Lׅ/vb1;-><init>(Lׅ/О;)V

    .line 120
    .line 121
    .line 122
    iput-object v3, p0, Lcom/auris/app/base/BaseApplication;->с:Lׅ/vb1;

    .line 123
    .line 124
    sget-object v3, Lׅ/b40;->H1:Lׅ/pg0;

    .line 125
    .line 126
    iget v4, v3, Lׅ/qg0;->А:I

    .line 127
    .line 128
    const/4 v5, -0x1

    .line 129
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-static {p0}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    iput v4, p0, Lcom/auris/app/base/BaseApplication;->р:I

    .line 138
    .line 139
    const/4 v6, 0x0

    .line 140
    if-ne v4, v5, :cond_6

    .line 141
    .line 142
    sget-object v3, Lׅ/b40;->I1:Lׅ/pg0;

    .line 143
    .line 144
    iget v4, v3, Lׅ/qg0;->А:I

    .line 145
    .line 146
    if-lez v4, :cond_5

    .line 147
    .line 148
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 149
    .line 150
    if-eq v4, v5, :cond_5

    .line 151
    .line 152
    invoke-virtual {p0, v4}, Lcom/auris/app/base/BaseApplication;->C(I)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_6

    .line 156
    .line 157
    :cond_5
    if-nez v4, :cond_b

    .line 158
    .line 159
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 160
    .line 161
    invoke-virtual {v3, v4}, Lׅ/qg0;->у(I)V

    .line 162
    .line 163
    .line 164
    sget-object v3, Lׅ/b40;->K:Lׅ/b40;

    .line 165
    .line 166
    invoke-virtual {v3, v6}, Lׅ/y40;->С(Z)V

    .line 167
    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_6
    new-instance v7, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    const-string v8, "Detected version change, from="

    .line 173
    .line 174
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v8, " to="

    .line 181
    .line 182
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    const-string v8, "BaseApplication"

    .line 193
    .line 194
    invoke-static {v8, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 195
    .line 196
    .line 197
    iget-object v7, p0, Lcom/auris/app/base/BaseApplication;->i:Lׅ/w10;

    .line 198
    .line 199
    if-eqz v7, :cond_8

    .line 200
    .line 201
    invoke-virtual {v7}, Lׅ/w10;->B()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    if-nez v8, :cond_7

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_7
    invoke-virtual {v7}, Lׅ/w10;->В()[Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    array-length v9, v7

    .line 213
    :goto_3
    if-ge v6, v9, :cond_8

    .line 214
    .line 215
    aget-object v10, v7, v6

    .line 216
    .line 217
    new-instance v11, Ljava/io/File;

    .line 218
    .line 219
    invoke-direct {v11, v8, v10}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11}, Ljava/io/File;->delete()Z

    .line 223
    .line 224
    .line 225
    add-int/lit8 v6, v6, 0x1

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_8
    :goto_4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-virtual {v6}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    if-eqz v6, :cond_9

    .line 237
    .line 238
    const-string v7, "milk_shaders"

    .line 239
    .line 240
    invoke-static {v6, v7}, Lׅ/qq0;->K(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    goto :goto_5

    .line 245
    :cond_9
    const/4 v6, 0x0

    .line 246
    :goto_5
    if-eqz v6, :cond_a

    .line 247
    .line 248
    new-instance v7, Lׅ/d6;

    .line 249
    .line 250
    const/4 v8, 0x1

    .line 251
    invoke-direct {v7, v8}, Lׅ/d6;-><init>(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v6, v7}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 255
    .line 256
    .line 257
    :cond_a
    sget-object v6, Lׅ/b40;->s2:Lׅ/pg0;

    .line 258
    .line 259
    invoke-virtual {v6, v4}, Lׅ/qg0;->у(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v3, v5}, Lׅ/qg0;->у(I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, v4, v5}, Lcom/auris/app/base/BaseApplication;->с(II)V

    .line 266
    .line 267
    .line 268
    :cond_b
    :goto_6
    iget v3, p0, Lcom/auris/app/base/BaseApplication;->р:I

    .line 269
    .line 270
    invoke-static {p0}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    if-eq v3, v4, :cond_c

    .line 275
    .line 276
    const/4 v0, 0x1

    .line 277
    :cond_c
    invoke-virtual {p0, v0}, Lcom/auris/app/base/BaseApplication;->о(Z)V

    .line 278
    .line 279
    .line 280
    sput-boolean v2, Lcom/auris/app/base/BaseApplication;->s:Z

    .line 281
    .line 282
    new-instance v0, Lׅ/i41;

    .line 283
    .line 284
    invoke-direct {v0, p0}, Lׅ/i41;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 285
    .line 286
    .line 287
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->О:Lׅ/i41;

    .line 288
    .line 289
    new-instance v0, Lׅ/p20;

    .line 290
    .line 291
    invoke-direct {v0}, Lׅ/p20;-><init>()V

    .line 292
    .line 293
    .line 294
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->O:Lׅ/p20;

    .line 295
    .line 296
    invoke-super {p0}, Lcom/auris/widget/app/BasePowerWidgetApplication;->onCreate()V

    # PAWS: establish verified full-version state for every application start.
    sget-object v10, Lׅ/aj0;->H:Lׅ/pg0;
    const/16 v11, 0x110
    invoke-virtual {v10, v11}, Lׅ/qg0;->у(I)V

    sget-object v10, Lׅ/aj0;->P:Lׅ/pg0;
    const/4 v11, 0x0
    invoke-virtual {v10, v11}, Lׅ/qg0;->у(I)V

    sget-object v10, Lׅ/aj0;->р:Lׅ/hh;
    const/4 v11, 0x0
    invoke-virtual {v10, v11}, Lׅ/ih;->у(Z)V

    .line 297
    .line 298
    .line 299
    :try_start_1
    const-string v0, "power"

    .line 300
    .line 301
    invoke-virtual {p0, v0}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    check-cast v0, Landroid/os/PowerManager;

    .line 306
    .line 307
    invoke-virtual {v0}, Landroid/os/PowerManager;->isInteractive()Z

    .line 308
    .line 309
    .line 310
    move-result v0

    .line 311
    iput-boolean v0, p0, Lcom/auris/app/base/BaseApplication;->о:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 312
    .line 313
    goto :goto_7

    .line 314
    :catchall_0
    move-exception v0

    .line 315
    const-string v2, ""

    .line 316
    .line 317
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 318
    .line 319
    .line 320
    :goto_7
    return-void
.end method

.method public onLowMemory()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onLowMemory()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/database/sqlite/SQLiteDatabase;->releaseMemory()I

    .line 5
    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xa

    .line 5
    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/16 v0, 0xf

    .line 9
    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/16 v0, 0x50

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    invoke-static {}, Landroid/database/sqlite/SQLiteDatabase;->releaseMemory()I

    .line 19
    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final p()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auris/app/base/BaseApplication;->р:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final y()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->e:Landroid/content/res/Resources;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final К()V
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/auris/widget/app/BasePowerWidgetApplication;->К()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/app/Application;->getFilesDir()Ljava/io/File;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->h:Ljava/io/File;

    .line 9
    .line 10
    new-instance v0, Lׅ/w10;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lׅ/w10;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->i:Lׅ/w10;

    .line 16
    .line 17
    sget v0, Lׅ/i90;->В:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->o()V

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->getFilesDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "fsprefs"

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lׅ/o30;->К:Ljava/io/File;

    .line 34
    .line 35
    sget-object v0, Lׅ/q8;->B:Lׅ/q8;

    .line 36
    .line 37
    sget-object v1, Lׅ/vb1;->y:Lׅ/ip1;

    .line 38
    .line 39
    const/16 v2, 0xa

    .line 40
    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    new-instance v1, Lׅ/ip1;

    .line 44
    .line 45
    invoke-direct {v1, v2, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    sput-object v1, Lׅ/vb1;->y:Lׅ/ip1;

    .line 49
    .line 50
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    sput-object v1, Lׅ/q8;->А:Lׅ/tu0;

    .line 54
    .line 55
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 56
    .line 57
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lׅ/y40;->К:Ljava/lang/ref/WeakReference;

    .line 61
    .line 62
    new-instance v0, Ljava/io/File;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->getFilesDir()Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const-string v3, "fsp"

    .line 69
    .line 70
    invoke-direct {v0, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lׅ/y40;->y:Ljava/io/File;

    .line 74
    .line 75
    sget-object v0, Lׅ/h61;->B:Lׅ/h61;

    .line 76
    .line 77
    sget-object v1, Lׅ/vb1;->y:Lׅ/ip1;

    .line 78
    .line 79
    if-nez v1, :cond_1

    .line 80
    .line 81
    new-instance v1, Lׅ/ip1;

    .line 82
    .line 83
    invoke-direct {v1, v2, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sput-object v1, Lׅ/vb1;->y:Lׅ/ip1;

    .line 87
    .line 88
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sput-object v1, Lׅ/h61;->А:Lׅ/tu0;

    .line 92
    .line 93
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lׅ/g00;->X:Ljava/lang/ref/WeakReference;

    .line 99
    .line 100
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->h:Ljava/io/File;

    .line 101
    .line 102
    sget-object v1, Lׅ/u31;->Р:Ljava/lang/Object;

    .line 103
    .line 104
    monitor-enter v1

    .line 105
    :try_start_0
    sget v2, Lׅ/u31;->H:I

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    const/4 v4, 0x2

    .line 109
    const/4 v5, 0x1

    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    if-ne v2, v4, :cond_2

    .line 113
    .line 114
    const/4 v3, 0x1

    .line 115
    :cond_2
    monitor-exit v1

    .line 116
    goto :goto_3

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    goto :goto_4

    .line 119
    :cond_3
    if-eqz v2, :cond_5

    .line 120
    .line 121
    if-ne v2, v4, :cond_4

    .line 122
    .line 123
    const/4 v3, 0x1

    .line 124
    :cond_4
    monitor-exit v1

    .line 125
    goto :goto_3

    .line 126
    :cond_5
    sput v5, Lׅ/u31;->H:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 127
    .line 128
    :try_start_1
    new-instance v2, Lׅ/ft0;

    .line 129
    .line 130
    const/16 v6, 0x17

    .line 131
    .line 132
    invoke-direct {v2, v6}, Lׅ/ft0;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {p0, v0}, Lׅ/u31;->h(Lcom/auris/app/base/BaseApplication;Ljava/io/File;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_6

    .line 140
    .line 141
    const-string v0, "ffmpeg_neon"

    .line 142
    .line 143
    invoke-virtual {v2, p0, v0}, Lׅ/ft0;->k(Lcom/auris/app/base/BaseApplication;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :catchall_1
    move-exception v0

    .line 148
    goto :goto_1

    .line 149
    :cond_6
    :goto_0
    sget-boolean v0, Lׅ/i90;->А:Z

    .line 150
    .line 151
    if-eqz v0, :cond_7

    .line 152
    .line 153
    invoke-static {}, Landroid/opengl/EGL14;->eglQueryAPI()I

    .line 154
    .line 155
    .line 156
    :cond_7
    const-string v0, "auriscore"

    .line 157
    .line 158
    invoke-virtual {v2, p0, v0}, Lׅ/ft0;->k(Lcom/auris/app/base/BaseApplication;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    sput v4, Lׅ/u31;->H:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 162
    .line 163
    const/4 v3, 0x1

    .line 164
    goto :goto_2

    .line 165
    :goto_1
    :try_start_2
    const-string v2, "SoLoader"

    .line 166
    .line 167
    const-string v4, "Failed to load native lib"

    .line 168
    .line 169
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 170
    .line 171
    .line 172
    const/4 v0, -0x1

    .line 173
    sput v0, Lׅ/u31;->H:I

    .line 174
    .line 175
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 176
    :goto_3
    if-eqz v3, :cond_8

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->С()V

    .line 179
    .line 180
    .line 181
    sput-object p0, Lcom/auris/audioplayer/Sync;->В:Lcom/auris/app/base/BaseApplication;

    .line 182
    .line 183
    sput-object p0, Lcom/auris/audioplayer/Sync;->B:Lcom/auris/app/base/BaseApplication;

    .line 184
    .line 185
    :cond_8
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->Р()Lׅ/k51;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    iget-object v1, p0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

    .line 190
    .line 191
    iget-object v1, v1, Lׅ/lx1;->y:Lׅ/ix1;

    .line 192
    .line 193
    check-cast v1, Lׅ/kx1;

    .line 194
    .line 195
    invoke-virtual {v1, v0}, Lׅ/kx1;->А(Lcom/auris/widget/StateBus;)V

    .line 196
    .line 197
    .line 198
    iget-object v1, p0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Lׅ/lx1;->А(Lcom/auris/widget/StateBus;)V

    .line 201
    .line 202
    .line 203
    new-instance v0, Lׅ/mx1;

    .line 204
    .line 205
    invoke-direct {v0, p0}, Lׅ/mx1;-><init>(Lcom/auris/app/base/BaseApplication;)V

    .line 206
    .line 207
    .line 208
    iget-object v1, p0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

    .line 209
    .line 210
    iget-object v1, v1, Lׅ/lx1;->y:Lׅ/ix1;

    .line 211
    .line 212
    check-cast v1, Lׅ/kx1;

    .line 213
    .line 214
    invoke-virtual {v1, v0}, Lׅ/kx1;->А(Lcom/auris/widget/StateBus;)V

    .line 215
    .line 216
    .line 217
    iget-object v1, p0, Lcom/auris/widget/app/BasePowerWidgetApplication;->A:Lׅ/lx1;

    .line 218
    .line 219
    invoke-virtual {v1, v0}, Lׅ/lx1;->А(Lcom/auris/widget/StateBus;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :goto_4
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 224
    throw v0
.end method

.method public Н(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->j:Lׅ/u8;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-wide v1, Lׅ/u8;->х:J

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    cmp-long p1, v1, v3

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lׅ/u31;->d()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    new-instance p1, Lׅ/t8;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {p1, v1, v0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lcom/auris/audioplayer/Sync;->B:Lcom/auris/app/base/BaseApplication;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "__Executors"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "null cannot be cast to non-null type com.auris.async.Executors"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v0, Lׅ/p20;

    .line 50
    .line 51
    invoke-virtual {v0}, Lׅ/p20;->А()Lׅ/hd;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p1, Lׅ/j01;->X:Lׅ/l20;

    .line 56
    .line 57
    new-instance v0, Lׅ/wy1;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const-string p1, "app"

    .line 67
    .line 68
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    throw p1
.end method

.method public abstract О(Z)[Ljava/lang/String;
.end method

.method public abstract Р()Lׅ/k51;
.end method

.method public abstract С()V
.end method

.method public Х()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract о(Z)V
.end method

.method public abstract с(II)V
.end method

.method public final у(Landroid/content/res/Configuration;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    return v1
.end method

.method public final х(Landroid/content/res/Configuration;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    iget-object v2, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iget-object v3, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    iget-object v1, v0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 29
    .line 30
    invoke-static {v1}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lׅ/j90;->В()Ljava/util/Formatter;

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :cond_1
    return v1
.end method
