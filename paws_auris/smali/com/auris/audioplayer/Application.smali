.class public Lcom/auris/audioplayer/Application;
.super Lcom/auris/app/base/BaseApplication;
.source "_"

# interfaces
.implements Lׅ/r8;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SdCardPath"
    }
.end annotation


# static fields
.field public static final F:[Ljava/lang/String;


# instance fields
.field public final D:Lׅ/oy;

.field public E:Z

.field public final u:Lcom/auris/audioplayer/plugin/NativePluginManager;

.field public v:Lׅ/y8;

.field public w:Lׅ/hs;

.field public z:Lׅ/c6;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "com.auris.auraudioSkins"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auris/audioplayer/Application;->F:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "audioplayer.Application"

    .line 10
    .line 11
    const-string v1, "AurAudio edition: uni"

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    sget-object v0, Lׅ/rs2;->A:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "com.auris.milk.data"

    .line 22
    .line 23
    sput-object v0, Lׅ/rs2;->A:Ljava/lang/String;

    .line 24
    .line 25
    new-instance v1, Landroid/net/Uri$Builder;

    .line 26
    .line 27
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "content"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lׅ/rs2;->А:Landroid/net/Uri;

    .line 45
    .line 46
    :goto_0
    const-string v0, "__DbAPI"

    .line 47
    .line 48
    sput-object v0, Lcom/auris/milk/data/MilkRestProvider;->A:Ljava/lang/String;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auris/app/base/BaseApplication;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auris/audioplayer/plugin/NativePluginManager;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auris/audioplayer/Application;->u:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 10
    .line 11
    new-instance v0, Lׅ/oy;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const-class v2, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v0, v3, v1, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final C(I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/l2;->с(Lcom/auris/audioplayer/Application;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final H()[Lׅ/l3;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [Lׅ/l3;

    .line 3
    .line 4
    sget-object v1, Lׅ/b40;->K:Lׅ/b40;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lׅ/m30;->K:Lׅ/m30;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lׅ/l30;->K:Lׅ/l30;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    return-object v0
.end method

.method public final O(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->O(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :try_start_0
    sget-object v1, Lׅ/d81;->B:Landroid/net/Uri;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, p1, v1, v2}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    const-string v0, "audioplayer.Application"

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final c(Lׅ/wv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auris/app/base/BaseApplication;->c(Lׅ/wv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter p1

    .line 7
    :try_start_0
    iget-object p2, p0, Lcom/auris/audioplayer/Application;->z:Lׅ/c6;

    .line 8
    .line 9
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz p2, :cond_2

    .line 11
    .line 12
    const p1, 0x7f01046f

    .line 13
    .line 14
    .line 15
    const p3, 0x7f010470

    .line 16
    .line 17
    .line 18
    filled-new-array {p1, p3}, [I

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p4, p1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p2, Lׅ/i;->H:Z

    .line 40
    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    if-eqz p4, :cond_0

    .line 44
    .line 45
    iget v0, p2, Lׅ/i;->O:I

    .line 46
    .line 47
    if-ne v0, p4, :cond_1

    .line 48
    .line 49
    :cond_0
    if-eqz p1, :cond_2

    .line 50
    .line 51
    if-eqz p3, :cond_2

    .line 52
    .line 53
    iget p1, p2, Lׅ/i;->о:I

    .line 54
    .line 55
    if-eq p1, p3, :cond_2

    .line 56
    .line 57
    :cond_1
    iput p4, p2, Lׅ/i;->O:I

    .line 58
    .line 59
    iput p3, p2, Lׅ/i;->о:I

    .line 60
    .line 61
    invoke-virtual {p2, p4, p3}, Lׅ/i;->K(II)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void

    .line 65
    :catchall_0
    move-exception p2

    .line 66
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    throw p2
.end method

.method public final getBooleanState(I)Z
    .locals 3

    .line 1
    const v0, 0x7f0d004c

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne p1, v0, :cond_1

    .line 7
    .line 8
    sget p1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    return v1

    .line 14
    :cond_1
    const v0, 0x7f0d035f

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    iget-object p1, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 23
    .line 24
    iget p1, p1, Lׅ/oy;->A:I

    .line 25
    .line 26
    if-lez p1, :cond_2

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_2
    monitor-exit v0

    .line 30
    return v1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1

    .line 34
    :cond_3
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->getBooleanState(I)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d004c

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget p1, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->getIntState(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 2

    .line 1
    const v0, 0x7f0d035f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p1, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 10
    .line 11
    iget v1, p1, Lׅ/oy;->A:I

    .line 12
    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, [Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, [Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 33
    .line 34
    :goto_0
    monitor-exit v0

    .line 35
    return-object p1

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1

    .line 38
    :cond_1
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->getObjectState(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f0d035f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p1, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 10
    .line 11
    iget v1, p1, Lׅ/oy;->A:I

    .line 12
    .line 13
    if-lez v1, :cond_1

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 18
    .line 19
    add-int/lit8 v1, v1, -0x1

    .line 20
    .line 21
    aget-object p1, p1, v1

    .line 22
    .line 23
    check-cast p1, Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "Array is empty."

    .line 31
    .line 32
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    :goto_0
    monitor-exit v0

    .line 38
    return-object p1

    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p1

    .line 41
    :cond_2
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->getStringState(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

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
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "DataCmdExecutor"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x3

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "__AAProvider"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "__NativePluginManager"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :sswitch_3
    const-string v0, "AppScannerSupport"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :pswitch_0
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 65
    .line 66
    monitor-enter p1

    .line 67
    :try_start_0
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->w:Lׅ/hs;

    .line 68
    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    new-instance v0, Lׅ/hs;

    .line 72
    .line 73
    invoke-direct {v0, p0}, Lׅ/hs;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/auris/audioplayer/Application;->w:Lׅ/hs;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    monitor-exit p1

    .line 82
    return-object v0

    .line 83
    :goto_2
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw v0

    .line 85
    :pswitch_1
    iget-object p1, p0, Lcom/auris/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 86
    .line 87
    monitor-enter p1

    .line 88
    :try_start_1
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->z:Lׅ/c6;

    .line 89
    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    new-instance v0, Lׅ/c6;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/auris/app/base/BaseApplication;->getTheme()Landroid/content/res/Resources$Theme;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 99
    .line 100
    invoke-direct {v0, p0, v1, v2}, Lׅ/c6;-><init>(Lcom/auris/audioplayer/Application;Landroid/content/res/Resources$Theme;Lׅ/mg1;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/auris/audioplayer/Application;->z:Lׅ/c6;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    goto :goto_4

    .line 108
    :cond_5
    :goto_3
    monitor-exit p1

    .line 109
    return-object v0

    .line 110
    :goto_4
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    throw v0

    .line 112
    :pswitch_2
    iget-object p1, p0, Lcom/auris/audioplayer/Application;->u:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 113
    .line 114
    return-object p1

    .line 115
    :pswitch_3
    iget-object p1, p0, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 116
    .line 117
    return-object p1

    .line 118
    nop

    .line 119
    :sswitch_data_0
    .sparse-switch
        -0x7b673fae -> :sswitch_3
        -0x79c349dd -> :sswitch_2
        -0x6f30f9ef -> :sswitch_1
        -0x2b8419fd -> :sswitch_0
    .end sparse-switch

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final o()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/mg1;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/mg1;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 7
    .line 8
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 11

    .line 1
    move-object/from16 v3, p5

    .line 2
    .line 3
    const v4, 0x7f0d003b

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x1

    .line 8
    if-ne p2, v4, :cond_3

    .line 9
    .line 10
    if-ne p3, v6, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 16
    .line 17
    if-eqz v2, :cond_c

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget v0, v2, Lׅ/y8;->A:I

    .line 22
    .line 23
    add-int/2addr v0, v6

    .line 24
    iput v0, v2, Lׅ/y8;->A:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget v0, v2, Lׅ/y8;->A:I

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    iput v0, v2, Lׅ/y8;->A:I

    .line 32
    .line 33
    if-gez v0, :cond_2

    .line 34
    .line 35
    iput v5, v2, Lׅ/y8;->A:I

    .line 36
    .line 37
    :cond_2
    iget v0, v2, Lׅ/y8;->A:I

    .line 38
    .line 39
    if-nez v0, :cond_c

    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    iput-wide v3, v2, Lׅ/y8;->х:J

    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    const v4, 0x7f0d0040

    .line 49
    .line 50
    .line 51
    if-ne p2, v4, :cond_8

    .line 52
    .line 53
    instance-of v0, v3, Landroid/os/Bundle;

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    move-object v0, v3

    .line 58
    check-cast v0, Landroid/os/Bundle;

    .line 59
    .line 60
    sget-boolean v2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 61
    .line 62
    sget v2, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 63
    .line 64
    if-eq v2, v6, :cond_c

    .line 65
    .line 66
    new-instance v2, Landroid/content/Intent;

    .line 67
    .line 68
    const-string v3, "com.auris.audioplayer.ACTION_SCAN_DIRS"

    .line 69
    .line 70
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p0}, Lׅ/rs2;->р(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    const-string v2, "ScanDispatcherService"

    .line 91
    .line 92
    const-string v3, ""

    .line 93
    .line 94
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    instance-of v0, v3, Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    move-object v0, v3

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    const-string v0, "unknown"

    .line 107
    .line 108
    :goto_1
    if-nez p3, :cond_6

    .line 109
    .line 110
    const/4 v2, 0x1

    .line 111
    goto :goto_2

    .line 112
    :cond_6
    const/4 v2, 0x0

    .line 113
    :goto_2
    if-ne p4, v6, :cond_7

    .line 114
    .line 115
    const/4 v7, 0x1

    .line 116
    goto :goto_3

    .line 117
    :cond_7
    const/4 v7, 0x0

    .line 118
    :goto_3
    sget-boolean v3, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 119
    .line 120
    const/4 v3, 0x0

    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v6, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    const/4 v9, 0x0

    .line 125
    const/4 v10, 0x1

    .line 126
    move-object v1, p0

    .line 127
    move v4, v2

    .line 128
    move-object v2, v0

    .line 129
    invoke-static/range {v1 .. v10}, Lׅ/rs2;->о(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_8
    const v7, 0x7f0d0331

    .line 134
    .line 135
    .line 136
    if-ne p2, v7, :cond_a

    .line 137
    .line 138
    iget-object v7, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 139
    .line 140
    monitor-enter v7

    .line 141
    :try_start_1
    move-object v0, v3

    .line 142
    check-cast v0, Ljava/lang/String;

    .line 143
    .line 144
    iget-object v2, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 145
    .line 146
    invoke-virtual {v2, v0, v5}, Lׅ/oy;->A(Ljava/lang/Object;Z)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-nez v2, :cond_9

    .line 151
    .line 152
    iget-object v2, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 153
    .line 154
    invoke-virtual {v2, v0}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    goto :goto_4

    .line 158
    :catchall_1
    move-exception v0

    .line 159
    goto :goto_5

    .line 160
    :cond_9
    :goto_4
    monitor-exit v7

    .line 161
    return-void

    .line 162
    :goto_5
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 163
    throw v0

    .line 164
    :cond_a
    const v7, 0x7f0d0332

    .line 165
    .line 166
    .line 167
    if-ne p2, v7, :cond_b

    .line 168
    .line 169
    iget-object v7, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 170
    .line 171
    monitor-enter v7

    .line 172
    :try_start_2
    move-object v0, v3

    .line 173
    check-cast v0, Ljava/lang/String;

    .line 174
    .line 175
    iget-object v2, p0, Lcom/auris/audioplayer/Application;->D:Lׅ/oy;

    .line 176
    .line 177
    invoke-virtual {v2, v0, v5}, Lׅ/oy;->X(Ljava/lang/Object;Z)Z

    .line 178
    .line 179
    .line 180
    monitor-exit v7

    .line 181
    return-void

    .line 182
    :catchall_2
    move-exception v0

    .line 183
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 184
    throw v0

    .line 185
    :cond_b
    const v5, 0x7f0d0186

    .line 186
    .line 187
    .line 188
    if-ne p2, v5, :cond_d

    .line 189
    .line 190
    sget-object v0, Lׅ/b40;->s0:Lׅ/xu1;

    .line 191
    .line 192
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 193
    .line 194
    if-eqz v0, :cond_c

    .line 195
    .line 196
    sget-object v0, Lׅ/b40;->t0:Lׅ/xu1;

    .line 197
    .line 198
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 199
    .line 200
    if-eqz v0, :cond_c

    .line 201
    .line 202
    instance-of v0, v3, Lcom/auris/audioplayer/MainActivity;

    .line 203
    .line 204
    if-eqz v0, :cond_c

    .line 205
    .line 206
    const-string v7, ""

    .line 207
    .line 208
    const-string v8, "audioplayer.Application"

    .line 209
    .line 210
    const v0, 0x7f0d015f

    .line 211
    .line 212
    .line 213
    invoke-super {p0, v0}, Lcom/auris/app/base/BaseApplication;->getIntState(I)I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-ne v0, v6, :cond_c

    .line 218
    .line 219
    :try_start_3
    const-string v0, "RESUME resume_on_resume"

    .line 220
    .line 221
    invoke-static {v6, v8, v7, v0}, Lׅ/e51;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    const v0, 0x7f0d0034

    .line 225
    .line 226
    .line 227
    invoke-static {p0, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const-string v5, "resume_on_resume"

    .line 232
    .line 233
    const v2, 0x7f0d00cd

    .line 234
    .line 235
    .line 236
    const/4 v3, 0x0

    .line 237
    const/4 v4, 0x0

    .line 238
    move-object v1, p0

    .line 239
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :catchall_3
    move-exception v0

    .line 244
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 245
    .line 246
    .line 247
    :cond_c
    return-void

    .line 248
    :cond_d
    invoke-super/range {p0 .. p5}, Lcom/auris/app/base/BaseApplication;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    return-void
.end method

.method public final onCreate()V
    .locals 9

    .line 1
    invoke-super {p0}, Lcom/auris/app/base/BaseApplication;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/wv1;

    .line 5
    .line 6
    invoke-direct {v0, p0, p0}, Lׅ/wv1;-><init>(Lcom/auris/audioplayer/Application;Lcom/auris/audioplayer/Application;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auris/app/base/BaseApplication;->d:Lׅ/wv1;

    .line 10
    .line 11
    sget-object v1, Lׅ/c40;->Н:Lׅ/wi0;

    .line 12
    .line 13
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v2, Lׅ/c40;->H:Lׅ/ti0;

    .line 16
    .line 17
    iget v2, v2, Lׅ/qg0;->А:I

    .line 18
    .line 19
    sget-object v3, Lׅ/c40;->Р:Lׅ/dv1;

    .line 20
    .line 21
    iget-object v3, v3, Lׅ/fy1;->А:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v5, 0x1

    .line 27
    invoke-virtual/range {v0 .. v7}, Lׅ/wv1;->Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auris/audioplayer/plugin/milk/MilkPluginService;->у()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lׅ/u31;->d()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    sget-object v0, Lׅ/b40;->L1:Lׅ/dv1;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-static {v0}, Lׅ/zk;->В(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    sget v0, Lׅ/s41;->о:I

    .line 51
    .line 52
    const/16 v2, 0x100

    .line 53
    .line 54
    if-lt v0, v2, :cond_1

    .line 55
    .line 56
    const/16 v0, 0x18

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/16 v0, 0x8

    .line 60
    .line 61
    :goto_0
    const/high16 v2, 0x100000

    .line 62
    .line 63
    mul-int v0, v0, v2

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auris/audioplayer/scanner/TagReader;->х(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    new-instance v0, Lׅ/y8;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lׅ/y8;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 71
    .line 72
    .line 73
    iput-object v0, p0, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 74
    .line 75
    const-string v2, "BaseApplication"

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v4, p0, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 83
    .line 84
    iget-object v4, v4, Lׅ/mg1;->В:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v4}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Lcom/auris/audioplayer/rest/RestProvider;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 95
    .line 96
    :try_start_1
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto :goto_1

    .line 102
    :catch_1
    move-exception v0

    .line 103
    move-object v4, v3

    .line 104
    :goto_1
    const-string v5, "Failed to acquire RestProvider"

    .line 105
    .line 106
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 107
    .line 108
    .line 109
    :goto_2
    if-nez v4, :cond_3

    .line 110
    .line 111
    new-instance v4, Lcom/auris/audioplayer/rest/RestProvider;

    .line 112
    .line 113
    invoke-direct {v4}, Lcom/auris/audioplayer/rest/RestProvider;-><init>()V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 117
    .line 118
    iget-object v0, v0, Lׅ/mg1;->В:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {p0, v4, v0}, Lcom/auris/utils/AUtils;->k(Lcom/auris/audioplayer/Application;Landroid/content/ContentProvider;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    iput-object v4, p0, Lcom/auris/app/base/BaseApplication;->С:Lcom/auris/audioplayer/rest/RestProvider;

    .line 124
    .line 125
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {}, Lׅ/rs2;->Н()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v0, v5}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    check-cast v5, Lcom/auris/milk/data/MilkRestProvider;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 142
    .line 143
    :try_start_3
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :catch_2
    move-exception v0

    .line 148
    goto :goto_3

    .line 149
    :catch_3
    move-exception v0

    .line 150
    move-object v5, v3

    .line 151
    :goto_3
    const-string v6, "Failed to acquire MilkProvider"

    .line 152
    .line 153
    invoke-static {v2, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 154
    .line 155
    .line 156
    if-nez v5, :cond_4

    .line 157
    .line 158
    new-instance v0, Lcom/auris/milk/data/MilkRestProvider;

    .line 159
    .line 160
    invoke-direct {v0}, Lcom/auris/milk/data/MilkRestProvider;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lׅ/rs2;->Н()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {p0, v0, v2}, Lcom/auris/utils/AUtils;->k(Lcom/auris/audioplayer/Application;Landroid/content/ContentProvider;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    move-object v5, v0

    .line 171
    :cond_4
    :goto_4
    iput-object v5, p0, Lcom/auris/app/base/BaseApplication;->c:Lcom/auris/milk/data/MilkRestProvider;

    .line 172
    .line 173
    iget-object v0, v4, Lcom/auris/audioplayer/rest/RestProvider;->X:Lcom/auris/milk/data/MilkRestProvider;

    .line 174
    .line 175
    if-nez v0, :cond_8

    .line 176
    .line 177
    iput-object v5, v4, Lcom/auris/audioplayer/rest/RestProvider;->X:Lcom/auris/milk/data/MilkRestProvider;

    .line 178
    .line 179
    iget-object v0, p0, Lcom/auris/app/base/BaseApplication;->С:Lcom/auris/audioplayer/rest/RestProvider;

    .line 180
    .line 181
    if-eqz v0, :cond_5

    .line 182
    .line 183
    iget-object v2, p0, Lcom/auris/app/base/BaseApplication;->O:Lׅ/p20;

    .line 184
    .line 185
    if-eqz v2, :cond_5

    .line 186
    .line 187
    new-instance v4, Lׅ/fs;

    .line 188
    .line 189
    invoke-direct {v4, v0, v2}, Lׅ/fs;-><init>(Lcom/auris/audioplayer/rest/RestProvider;Lׅ/p20;)V

    .line 190
    .line 191
    .line 192
    iput-object v4, p0, Lcom/auris/app/base/BaseApplication;->C:Lׅ/fs;

    .line 193
    .line 194
    :cond_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 195
    .line 196
    const/16 v2, 0x1a

    .line 197
    .line 198
    const/4 v4, 0x0

    .line 199
    const/4 v5, 0x1

    .line 200
    const-string v6, ""

    .line 201
    .line 202
    if-ge v0, v2, :cond_6

    .line 203
    .line 204
    :try_start_4
    const-class v0, Landroid/os/UserManager;

    .line 205
    .line 206
    const-string v2, "get"

    .line 207
    .line 208
    new-array v7, v5, [Ljava/lang/Class;

    .line 209
    .line 210
    const-class v8, Landroid/content/Context;

    .line 211
    .line 212
    aput-object v8, v7, v4

    .line 213
    .line 214
    invoke-virtual {v0, v2, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-array v2, v5, [Ljava/lang/Object;

    .line 219
    .line 220
    aput-object p0, v2, v4

    .line 221
    .line 222
    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :catchall_0
    move-exception v0

    .line 227
    const-string v2, "audioplayer.Application"

    .line 228
    .line 229
    invoke-static {v2, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 230
    .line 231
    .line 232
    :cond_6
    :goto_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 233
    .line 234
    const/16 v2, 0x17

    .line 235
    .line 236
    if-lt v0, v2, :cond_7

    .line 237
    .line 238
    if-gt v0, v1, :cond_7

    .line 239
    .line 240
    sget v7, Lׅ/x8;->А:I

    .line 241
    .line 242
    if-lt v0, v2, :cond_7

    .line 243
    .line 244
    if-gt v0, v1, :cond_7

    .line 245
    .line 246
    :try_start_5
    const-class v0, Landroid/media/AudioManager;

    .line 247
    .line 248
    const-string v1, "sAudioPortEventHandler"

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    if-eqz v0, :cond_7

    .line 262
    .line 263
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    const-string v2, "mHandler"

    .line 268
    .line 269
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    const-string v7, "init"

    .line 274
    .line 275
    invoke-virtual {v1, v7, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v1, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    instance-of v3, v1, Landroid/os/Handler;

    .line 293
    .line 294
    if-eqz v3, :cond_7

    .line 295
    .line 296
    check-cast v1, Landroid/os/Handler;

    .line 297
    .line 298
    new-instance v3, Lׅ/x8;

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-direct {v3, v7, v1, v5}, Lׅ/x8;-><init>(Landroid/os/Looper;Ljava/lang/Object;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 308
    .line 309
    .line 310
    goto :goto_6

    .line 311
    :catchall_1
    move-exception v0

    .line 312
    const-string v1, "AudioPortEventHandlerPatcher"

    .line 313
    .line 314
    invoke-static {v1, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 315
    .line 316
    .line 317
    :cond_7
    :goto_6
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 318
    .line 319
    new-instance v1, Lׅ/z8;

    .line 320
    .line 321
    invoke-direct {v1, p0, v4}, Lׅ/z8;-><init>(Lcom/auris/audioplayer/Application;I)V

    .line 322
    .line 323
    .line 324
    const-wide/16 v2, 0x64

    .line 325
    .line 326
    invoke-virtual {v0, v1, v2, v3}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 327
    .line 328
    .line 329
    new-instance v1, Lׅ/z8;

    .line 330
    .line 331
    invoke-direct {v1, p0, v5}, Lׅ/z8;-><init>(Lcom/auris/audioplayer/Application;I)V

    .line 332
    .line 333
    .line 334
    const-wide/16 v2, 0x226

    .line 335
    .line 336
    invoke-virtual {v0, v1, v2, v3}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 337
    .line 338
    .line 339
    new-instance v1, Lׅ/z8;

    .line 340
    .line 341
    const/4 v2, 0x2

    .line 342
    invoke-direct {v1, p0, v2}, Lׅ/z8;-><init>(Lcom/auris/audioplayer/Application;I)V

    .line 343
    .line 344
    .line 345
    const-wide/16 v2, 0x2ee

    .line 346
    .line 347
    invoke-virtual {v0, v1, v2, v3}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :cond_8
    new-instance v0, Ljava/lang/AssertionError;

    .line 352
    .line 353
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 354
    .line 355
    .line 356
    throw v0
.end method

.method public final onLowMemory()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auris/app/base/BaseApplication;->onLowMemory()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->z:Lׅ/c6;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/i;->Х()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const-string v2, "onTrimMemory removed="

    .line 13
    .line 14
    const-string v3, " mapSize="

    .line 15
    .line 16
    invoke-static {v1, v2, v3}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v0, v0, Lׅ/i;->c:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "AAProvider"

    .line 34
    .line 35
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final x()[I
    .locals 1

    .line 1
    const/16 v0, 0x29

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f160026
        0x7f16002f
        0x7f160035
        0x7f160036
        0x7f160034
        0x7f160031
        0x7f160033
        0x7f160030
        0x7f160032
        0x7f160003
        0x7f160012
        0x7f160023
        0x7f160007
        0x7f16000c
        0x7f160006
        0x7f16001f
        0x7f160020
        0x7f160005
        0x7f160009
        0x7f160008
        0x7f16000a
        0x7f160004
        0x7f16000d
        0x7f16000b
        0x7f160038
        0x7f160001
        0x7f160000
        0x7f160016
        0x7f160017
        0x7f16001b
        0x7f160019
        0x7f160018
        0x7f16001c
        0x7f16001a
        0x7f160015
        0x7f160011
        0x7f16001d
        0x7f16001e
        0x7f160014
        0x7f16002e
        0x7f16002d
    .end array-data
.end method

.method public final Н(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auris/audioplayer/Application;->E:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auris/app/base/BaseApplication;->р:I

    .line 6
    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->v:Lׅ/y8;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iput-wide v1, v0, Lׅ/y8;->Х:J

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/auris/audioplayer/Application;->E:Z

    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1}, Lcom/auris/app/base/BaseApplication;->Н(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final О(Z)[Ljava/lang/String;
    .locals 7

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    new-array p1, v2, [Ljava/lang/String;

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/16 v1, 0x1c

    .line 12
    .line 13
    const-string v3, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 14
    .line 15
    if-gt v0, v1, :cond_1

    .line 16
    .line 17
    filled-new-array {v3}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    invoke-static {p0}, Lׅ/qq;->В(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-string v4, "android.permission.POST_NOTIFICATIONS"

    .line 27
    .line 28
    const/16 v5, 0x1f

    .line 29
    .line 30
    const-string v6, "android.permission.BLUETOOTH_CONNECT"

    .line 31
    .line 32
    if-eqz v1, :cond_6

    .line 33
    .line 34
    invoke-static {p0}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_6

    .line 39
    .line 40
    const-string v1, "android.permission.MANAGE_EXTERNAL_STORAGE"

    .line 41
    .line 42
    if-lt v0, v5, :cond_4

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {p0}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    filled-new-array {v6, v4, v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_3
    filled-new-array {v3, v6}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_4
    :goto_0
    invoke-static {p0}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    filled-new-array {v1}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_5
    filled-new-array {v3}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_6
    if-lt v0, v5, :cond_9

    .line 80
    .line 81
    if-eqz p1, :cond_7

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_7
    const/16 p1, 0x21

    .line 85
    .line 86
    if-lt v0, p1, :cond_8

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 93
    .line 94
    if-lt v0, p1, :cond_8

    .line 95
    .line 96
    filled-new-array {v6, v4}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_8
    filled-new-array {v6}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_9
    :goto_1
    new-array p1, v2, [Ljava/lang/String;

    .line 107
    .line 108
    return-object p1
.end method

.method public final Р()Lׅ/k51;
    .locals 1

    .line 1
    new-instance v0, Lׅ/k51;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/k51;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final С()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/Application;->u:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auris/audioplayer/plugin/NativePluginManager;->y()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final о(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Lׅ/qq0;->b(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "milk_presets/"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lׅ/qq0;->K(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final с(II)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lׅ/b40;->H0:Lׅ/ti0;

    .line 6
    .line 7
    iget v3, v2, Lׅ/qg0;->А:I

    .line 8
    .line 9
    const v4, 0xfffbf

    .line 10
    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-static {v4}, Lׅ/b40;->d(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object v3, Lׅ/c40;->H:Lׅ/ti0;

    .line 18
    .line 19
    iget v5, v3, Lׅ/qg0;->А:I

    .line 20
    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    sget v5, Lׅ/la1;->ActivityTheme_Black:I

    .line 24
    .line 25
    invoke-virtual {v3, v5}, Lׅ/qg0;->у(I)V

    .line 26
    .line 27
    .line 28
    :cond_1
    const/16 v5, 0x209

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    if-gt v1, v5, :cond_2

    .line 32
    .line 33
    sget-boolean v5, Lׅ/s41;->o:Z

    .line 34
    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    sget-object v5, Lׅ/b40;->m0:Lׅ/xu1;

    .line 38
    .line 39
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const/16 v5, 0x215

    .line 43
    .line 44
    if-gt v1, v5, :cond_3

    .line 45
    .line 46
    sget-object v5, Lׅ/b40;->B0:Lׅ/av1;

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Lׅ/qg0;->у(I)V

    .line 49
    .line 50
    .line 51
    :cond_3
    const/16 v5, 0x227

    .line 52
    .line 53
    if-ge v1, v5, :cond_4

    .line 54
    .line 55
    sget-object v5, Lׅ/m30;->a:Lׅ/xu1;

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 58
    .line 59
    .line 60
    :cond_4
    const/16 v5, 0x2bd

    .line 61
    .line 62
    const/4 v7, 0x6

    .line 63
    const/16 v8, 0x19

    .line 64
    .line 65
    const/16 v9, 0x17

    .line 66
    .line 67
    const/16 v10, 0x1a

    .line 68
    .line 69
    if-ge v1, v5, :cond_8

    .line 70
    .line 71
    sget-object v5, Lׅ/b40;->U0:Lׅ/av1;

    .line 72
    .line 73
    iget v11, v5, Lׅ/qg0;->А:I

    .line 74
    .line 75
    if-nez v11, :cond_5

    .line 76
    .line 77
    invoke-virtual {v5, v7}, Lׅ/qg0;->у(I)V

    .line 78
    .line 79
    .line 80
    :cond_5
    sget-object v5, Lׅ/b40;->i0:Lׅ/xu1;

    .line 81
    .line 82
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 83
    .line 84
    .line 85
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 86
    .line 87
    if-lt v5, v9, :cond_6

    .line 88
    .line 89
    sget-boolean v11, Lׅ/s41;->В:Z

    .line 90
    .line 91
    if-eqz v11, :cond_6

    .line 92
    .line 93
    if-le v5, v8, :cond_7

    .line 94
    .line 95
    :cond_6
    if-ge v5, v10, :cond_8

    .line 96
    .line 97
    const-string v5, "htc"

    .line 98
    .line 99
    sget-object v11, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v5, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_8

    .line 106
    .line 107
    :cond_7
    sget-object v5, Lׅ/b40;->b1:Lׅ/xu1;

    .line 108
    .line 109
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 110
    .line 111
    .line 112
    :cond_8
    const/16 v5, 0x2bf

    .line 113
    .line 114
    const/4 v11, 0x0

    .line 115
    if-ge v1, v5, :cond_9

    .line 116
    .line 117
    sget-object v5, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 118
    .line 119
    const-string v12, "Flyme"

    .line 120
    .line 121
    invoke-virtual {v5, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_9

    .line 126
    .line 127
    sget-object v5, Lׅ/b40;->F0:Lׅ/av1;

    .line 128
    .line 129
    invoke-virtual {v5, v11}, Lׅ/qg0;->у(I)V

    .line 130
    .line 131
    .line 132
    :cond_9
    const/16 v5, 0x316

    .line 133
    .line 134
    const/16 v12, 0x64

    .line 135
    .line 136
    const/4 v13, 0x5

    .line 137
    if-ge v1, v5, :cond_a

    .line 138
    .line 139
    invoke-static {v4}, Lׅ/b40;->d(I)V

    .line 140
    .line 141
    .line 142
    sget-object v5, Lׅ/c40;->n:Lׅ/av1;

    .line 143
    .line 144
    invoke-virtual {v5, v13}, Lׅ/qg0;->у(I)V

    .line 145
    .line 146
    .line 147
    sget-object v5, Lׅ/c40;->q:Lׅ/av1;

    .line 148
    .line 149
    invoke-virtual {v5, v12}, Lׅ/qg0;->у(I)V

    .line 150
    .line 151
    .line 152
    sget-object v5, Lׅ/c40;->r:Lׅ/av1;

    .line 153
    .line 154
    invoke-virtual {v5, v13}, Lׅ/qg0;->у(I)V

    .line 155
    .line 156
    .line 157
    const/16 v5, 0x96

    .line 158
    .line 159
    sget-object v14, Lׅ/c40;->s:Lׅ/av1;

    .line 160
    .line 161
    invoke-virtual {v14, v5}, Lׅ/qg0;->у(I)V

    .line 162
    .line 163
    .line 164
    invoke-static {v1}, Lׅ/m30;->d(I)V

    .line 165
    .line 166
    .line 167
    :cond_a
    const/16 v5, 0x317

    .line 168
    .line 169
    if-ge v1, v5, :cond_b

    .line 170
    .line 171
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 172
    .line 173
    .line 174
    sget-object v5, Lׅ/b40;->F0:Lׅ/av1;

    .line 175
    .line 176
    invoke-virtual {v5, v11}, Lׅ/qg0;->у(I)V

    .line 177
    .line 178
    .line 179
    :cond_b
    const/16 v5, 0x318

    .line 180
    .line 181
    const/4 v14, 0x4

    .line 182
    const/4 v15, 0x3

    .line 183
    if-ge v1, v5, :cond_e

    .line 184
    .line 185
    sget-boolean v5, Lׅ/s41;->Х:Z

    .line 186
    .line 187
    if-nez v5, :cond_c

    .line 188
    .line 189
    sget-boolean v5, Lׅ/s41;->В:Z

    .line 190
    .line 191
    if-nez v5, :cond_c

    .line 192
    .line 193
    sget-boolean v5, Lׅ/s41;->х:Z

    .line 194
    .line 195
    if-nez v5, :cond_c

    .line 196
    .line 197
    sget-boolean v5, Lׅ/s41;->А:Z

    .line 198
    .line 199
    if-eqz v5, :cond_d

    .line 200
    .line 201
    :cond_c
    sget-object v5, Lׅ/b40;->n0:Lׅ/xu1;

    .line 202
    .line 203
    invoke-virtual {v5, v11}, Lׅ/ih;->у(Z)V

    .line 204
    .line 205
    .line 206
    :cond_d
    sget-object v5, Lׅ/c40;->P:Lׅ/av1;

    .line 207
    .line 208
    invoke-virtual {v5, v11}, Lׅ/qg0;->у(I)V

    .line 209
    .line 210
    .line 211
    sget-object v5, Lׅ/m30;->l0:Lׅ/ti0;

    .line 212
    .line 213
    invoke-virtual {v5, v6}, Lׅ/qg0;->у(I)V

    .line 214
    .line 215
    .line 216
    sget-object v5, Lׅ/m30;->q0:Lׅ/ti0;

    .line 217
    .line 218
    invoke-virtual {v5, v13}, Lׅ/qg0;->у(I)V

    .line 219
    .line 220
    .line 221
    sget-object v5, Lׅ/m30;->r0:Lׅ/ti0;

    .line 222
    .line 223
    invoke-virtual {v5, v15}, Lׅ/qg0;->у(I)V

    .line 224
    .line 225
    .line 226
    sget-object v5, Lׅ/m30;->y0:Lׅ/ti0;

    .line 227
    .line 228
    invoke-virtual {v5, v14}, Lׅ/qg0;->у(I)V

    .line 229
    .line 230
    .line 231
    sget-object v5, Lׅ/m30;->C0:Lׅ/ti0;

    .line 232
    .line 233
    invoke-virtual {v5, v14}, Lׅ/qg0;->у(I)V

    .line 234
    .line 235
    .line 236
    sget-object v5, Lׅ/m30;->G0:Lׅ/ti0;

    .line 237
    .line 238
    invoke-virtual {v5, v14}, Lׅ/qg0;->у(I)V

    .line 239
    .line 240
    .line 241
    sget-object v5, Lׅ/m30;->n0:Lׅ/ti0;

    .line 242
    .line 243
    invoke-virtual {v5, v13}, Lׅ/qg0;->у(I)V

    .line 244
    .line 245
    .line 246
    sget-object v5, Lׅ/m30;->p0:Lׅ/ti0;

    .line 247
    .line 248
    invoke-virtual {v5, v15}, Lׅ/qg0;->у(I)V

    .line 249
    .line 250
    .line 251
    sget-object v5, Lׅ/m30;->m0:Lׅ/ti0;

    .line 252
    .line 253
    invoke-virtual {v5, v15}, Lׅ/qg0;->у(I)V

    .line 254
    .line 255
    .line 256
    sget-object v5, Lׅ/m30;->o0:Lׅ/ti0;

    .line 257
    .line 258
    invoke-virtual {v5, v15}, Lׅ/qg0;->у(I)V

    .line 259
    .line 260
    .line 261
    invoke-static {v4}, Lׅ/b40;->d(I)V

    .line 262
    .line 263
    .line 264
    :cond_e
    const/16 v4, 0x31b

    .line 265
    .line 266
    const/4 v5, 0x0

    .line 267
    if-ge v1, v4, :cond_f

    .line 268
    .line 269
    sget v4, Lׅ/la1;->ActivityTheme_Black:I

    .line 270
    .line 271
    invoke-virtual {v3, v4}, Lׅ/qg0;->у(I)V

    .line 272
    .line 273
    .line 274
    sget-object v3, Lׅ/c40;->Н:Lׅ/wi0;

    .line 275
    .line 276
    invoke-virtual {v3, v5}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    sget-object v3, Lׅ/b40;->n0:Lׅ/xu1;

    .line 280
    .line 281
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 282
    .line 283
    .line 284
    sget-object v3, Lׅ/m30;->m0:Lׅ/ti0;

    .line 285
    .line 286
    iget v4, v3, Lׅ/qg0;->А:I

    .line 287
    .line 288
    sget-object v7, Lׅ/m30;->N0:Lׅ/ti0;

    .line 289
    .line 290
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 291
    .line 292
    .line 293
    iget v4, v3, Lׅ/qg0;->А:I

    .line 294
    .line 295
    sget-object v7, Lׅ/m30;->O0:Lׅ/ti0;

    .line 296
    .line 297
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 298
    .line 299
    .line 300
    iget v4, v3, Lׅ/qg0;->А:I

    .line 301
    .line 302
    sget-object v7, Lׅ/m30;->P0:Lׅ/ti0;

    .line 303
    .line 304
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 305
    .line 306
    .line 307
    iget v4, v3, Lׅ/qg0;->А:I

    .line 308
    .line 309
    sget-object v7, Lׅ/m30;->Q0:Lׅ/ti0;

    .line 310
    .line 311
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 312
    .line 313
    .line 314
    iget v4, v3, Lׅ/qg0;->А:I

    .line 315
    .line 316
    sget-object v7, Lׅ/m30;->R0:Lׅ/ti0;

    .line 317
    .line 318
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 319
    .line 320
    .line 321
    sget-object v4, Lׅ/m30;->u0:Lׅ/ti0;

    .line 322
    .line 323
    invoke-virtual {v4, v13}, Lׅ/qg0;->у(I)V

    .line 324
    .line 325
    .line 326
    iget v4, v3, Lׅ/qg0;->А:I

    .line 327
    .line 328
    sget-object v7, Lׅ/m30;->v0:Lׅ/ti0;

    .line 329
    .line 330
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 331
    .line 332
    .line 333
    sget-object v4, Lׅ/m30;->q0:Lׅ/ti0;

    .line 334
    .line 335
    iget v7, v4, Lׅ/qg0;->А:I

    .line 336
    .line 337
    sget-object v14, Lׅ/m30;->w0:Lׅ/ti0;

    .line 338
    .line 339
    invoke-virtual {v14, v7}, Lׅ/qg0;->у(I)V

    .line 340
    .line 341
    .line 342
    sget-object v7, Lׅ/m30;->r0:Lׅ/ti0;

    .line 343
    .line 344
    iget v14, v7, Lׅ/qg0;->А:I

    .line 345
    .line 346
    sget-object v15, Lׅ/m30;->x0:Lׅ/ti0;

    .line 347
    .line 348
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 349
    .line 350
    .line 351
    iget v14, v3, Lׅ/qg0;->А:I

    .line 352
    .line 353
    sget-object v15, Lׅ/m30;->z0:Lׅ/ti0;

    .line 354
    .line 355
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 356
    .line 357
    .line 358
    iget v14, v4, Lׅ/qg0;->А:I

    .line 359
    .line 360
    sget-object v15, Lׅ/m30;->A0:Lׅ/ti0;

    .line 361
    .line 362
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 363
    .line 364
    .line 365
    iget v14, v7, Lׅ/qg0;->А:I

    .line 366
    .line 367
    sget-object v15, Lׅ/m30;->B0:Lׅ/ti0;

    .line 368
    .line 369
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 370
    .line 371
    .line 372
    iget v14, v3, Lׅ/qg0;->А:I

    .line 373
    .line 374
    sget-object v15, Lׅ/m30;->D0:Lׅ/ti0;

    .line 375
    .line 376
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 377
    .line 378
    .line 379
    iget v14, v4, Lׅ/qg0;->А:I

    .line 380
    .line 381
    sget-object v15, Lׅ/m30;->E0:Lׅ/ti0;

    .line 382
    .line 383
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 384
    .line 385
    .line 386
    iget v14, v7, Lׅ/qg0;->А:I

    .line 387
    .line 388
    sget-object v15, Lׅ/m30;->F0:Lׅ/ti0;

    .line 389
    .line 390
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 391
    .line 392
    .line 393
    iget v14, v3, Lׅ/qg0;->А:I

    .line 394
    .line 395
    sget-object v15, Lׅ/m30;->H0:Lׅ/ti0;

    .line 396
    .line 397
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 398
    .line 399
    .line 400
    iget v14, v4, Lׅ/qg0;->А:I

    .line 401
    .line 402
    sget-object v15, Lׅ/m30;->I0:Lׅ/ti0;

    .line 403
    .line 404
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 405
    .line 406
    .line 407
    iget v14, v7, Lׅ/qg0;->А:I

    .line 408
    .line 409
    sget-object v15, Lׅ/m30;->J0:Lׅ/ti0;

    .line 410
    .line 411
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 412
    .line 413
    .line 414
    sget-object v14, Lׅ/m30;->K0:Lׅ/ti0;

    .line 415
    .line 416
    invoke-virtual {v14, v13}, Lׅ/qg0;->у(I)V

    .line 417
    .line 418
    .line 419
    iget v14, v3, Lׅ/qg0;->А:I

    .line 420
    .line 421
    sget-object v15, Lׅ/m30;->L0:Lׅ/ti0;

    .line 422
    .line 423
    invoke-virtual {v15, v14}, Lׅ/qg0;->у(I)V

    .line 424
    .line 425
    .line 426
    iget v4, v4, Lׅ/qg0;->А:I

    .line 427
    .line 428
    sget-object v14, Lׅ/m30;->s0:Lׅ/ti0;

    .line 429
    .line 430
    invoke-virtual {v14, v4}, Lׅ/qg0;->у(I)V

    .line 431
    .line 432
    .line 433
    iget v4, v7, Lׅ/qg0;->А:I

    .line 434
    .line 435
    sget-object v7, Lׅ/m30;->t0:Lׅ/ti0;

    .line 436
    .line 437
    invoke-virtual {v7, v4}, Lׅ/qg0;->у(I)V

    .line 438
    .line 439
    .line 440
    iget v3, v3, Lׅ/qg0;->А:I

    .line 441
    .line 442
    sget-object v4, Lׅ/m30;->M0:Lׅ/ti0;

    .line 443
    .line 444
    invoke-virtual {v4, v3}, Lׅ/qg0;->у(I)V

    .line 445
    .line 446
    .line 447
    :cond_f
    const/16 v3, 0x31c

    .line 448
    .line 449
    if-ge v1, v3, :cond_10

    .line 450
    .line 451
    sget-object v3, Lׅ/m30;->m0:Lׅ/ti0;

    .line 452
    .line 453
    iget v3, v3, Lׅ/qg0;->А:I

    .line 454
    .line 455
    sget-object v4, Lׅ/m30;->S0:Lׅ/ti0;

    .line 456
    .line 457
    invoke-virtual {v4, v3}, Lׅ/qg0;->у(I)V

    .line 458
    .line 459
    .line 460
    invoke-static {v1}, Lׅ/m30;->d(I)V

    .line 461
    .line 462
    .line 463
    :cond_10
    const/16 v3, 0x31d

    .line 464
    .line 465
    const/4 v4, 0x2

    .line 466
    if-ge v1, v3, :cond_11

    .line 467
    .line 468
    iget v3, v2, Lׅ/qg0;->А:I

    .line 469
    .line 470
    or-int/2addr v3, v4

    .line 471
    invoke-static {v3}, Lׅ/b40;->d(I)V

    .line 472
    .line 473
    .line 474
    :cond_11
    const/16 v3, 0x31e

    .line 475
    .line 476
    const/16 v7, 0x400

    .line 477
    .line 478
    if-ge v1, v3, :cond_12

    .line 479
    .line 480
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 489
    .line 490
    if-lt v14, v10, :cond_12

    .line 491
    .line 492
    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 493
    .line 494
    if-lt v3, v7, :cond_12

    .line 495
    .line 496
    sget-object v3, Lׅ/b40;->I:Lׅ/xu1;

    .line 497
    .line 498
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 499
    .line 500
    .line 501
    :cond_12
    const/16 v3, 0x32a

    .line 502
    .line 503
    if-ge v1, v3, :cond_13

    .line 504
    .line 505
    sget-object v3, Lׅ/b40;->I0:Lׅ/ti0;

    .line 506
    .line 507
    const/4 v14, -0x1

    .line 508
    invoke-virtual {v3, v14}, Lׅ/qg0;->у(I)V

    .line 509
    .line 510
    .line 511
    sget-object v3, Lׅ/b40;->a0:Lׅ/xu1;

    .line 512
    .line 513
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 514
    .line 515
    .line 516
    :cond_13
    const/16 v3, 0x32f

    .line 517
    .line 518
    if-ge v1, v3, :cond_17

    .line 519
    .line 520
    sget-boolean v3, Lׅ/w9;->А:Z

    .line 521
    .line 522
    sget-object v14, Lׅ/b40;->l:Lׅ/xu1;

    .line 523
    .line 524
    invoke-virtual {v14, v3}, Lׅ/ih;->у(Z)V

    .line 525
    .line 526
    .line 527
    sget-boolean v3, Lׅ/w9;->A:Z

    .line 528
    .line 529
    sget-object v14, Lׅ/b40;->m:Lׅ/xu1;

    .line 530
    .line 531
    invoke-virtual {v14, v3}, Lׅ/ih;->у(Z)V

    .line 532
    .line 533
    .line 534
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 535
    .line 536
    if-gt v3, v9, :cond_14

    .line 537
    .line 538
    sget v3, Lׅ/s41;->о:I

    .line 539
    .line 540
    const/16 v9, 0x100

    .line 541
    .line 542
    if-lt v3, v9, :cond_15

    .line 543
    .line 544
    :cond_14
    sget v3, Lׅ/s41;->о:I

    .line 545
    .line 546
    const/16 v9, 0x80

    .line 547
    .line 548
    if-ge v3, v9, :cond_16

    .line 549
    .line 550
    :cond_15
    sget-object v3, Lׅ/b40;->G:Lׅ/xu1;

    .line 551
    .line 552
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 553
    .line 554
    .line 555
    goto :goto_0

    .line 556
    :cond_16
    const/16 v9, 0xc0

    .line 557
    .line 558
    if-lt v3, v9, :cond_17

    .line 559
    .line 560
    sget-object v3, Lׅ/b40;->G:Lׅ/xu1;

    .line 561
    .line 562
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 563
    .line 564
    .line 565
    :cond_17
    :goto_0
    const/16 v3, 0x330

    .line 566
    .line 567
    if-ge v1, v3, :cond_18

    .line 568
    .line 569
    sget-object v3, Lׅ/b40;->h0:Lׅ/xu1;

    .line 570
    .line 571
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 572
    .line 573
    .line 574
    sget-object v3, Lׅ/b40;->Y:Lׅ/xu1;

    .line 575
    .line 576
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 577
    .line 578
    .line 579
    :cond_18
    const/16 v3, 0x331

    .line 580
    .line 581
    if-ge v1, v3, :cond_19

    .line 582
    .line 583
    sget-boolean v9, Lׅ/w9;->А:Z

    .line 584
    .line 585
    sget-object v14, Lׅ/b40;->l:Lׅ/xu1;

    .line 586
    .line 587
    invoke-virtual {v14, v9}, Lׅ/ih;->у(Z)V

    .line 588
    .line 589
    .line 590
    :cond_19
    const/16 v9, 0x1c

    .line 591
    .line 592
    if-ge v1, v3, :cond_1a

    .line 593
    .line 594
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 595
    .line 596
    if-lt v3, v9, :cond_1a

    .line 597
    .line 598
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 599
    .line 600
    .line 601
    :cond_1a
    if-gez v1, :cond_1b

    .line 602
    .line 603
    sget-object v3, Lׅ/b40;->V0:Lׅ/xu1;

    .line 604
    .line 605
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 606
    .line 607
    .line 608
    :cond_1b
    const/16 v3, 0x332

    .line 609
    .line 610
    if-ge v1, v3, :cond_1c

    .line 611
    .line 612
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 613
    .line 614
    if-lt v3, v9, :cond_1c

    .line 615
    .line 616
    sget-boolean v3, Lׅ/s41;->А:Z

    .line 617
    .line 618
    if-eqz v3, :cond_1c

    .line 619
    .line 620
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 621
    .line 622
    .line 623
    :cond_1c
    const/16 v3, 0x336

    .line 624
    .line 625
    const-string v14, "com.auris.audioplayer/output.cc"

    .line 626
    .line 627
    const-string v15, "com.auris.audioplayer/output.athd"

    .line 628
    .line 629
    if-ge v1, v3, :cond_1d

    .line 630
    .line 631
    invoke-static {v14, v11}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 632
    .line 633
    .line 634
    sget-object v3, Lׅ/l30;->O:Lׅ/dv1;

    .line 635
    .line 636
    invoke-virtual {v3, v14}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-static {v15, v5, v4, v11}, Lׅ/u01;->Р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 640
    .line 641
    .line 642
    :cond_1d
    const/16 v3, 0x339

    .line 643
    .line 644
    if-ge v1, v3, :cond_1e

    .line 645
    .line 646
    sget-object v3, Lׅ/m30;->c1:Lׅ/ui0;

    .line 647
    .line 648
    iget-wide v12, v3, Lׅ/zn0;->B:J

    .line 649
    .line 650
    const-wide v17, 0x5f36c9334L

    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    cmp-long v19, v12, v17

    .line 656
    .line 657
    if-lez v19, :cond_1e

    .line 658
    .line 659
    const-wide/16 v17, 0x3e8

    .line 660
    .line 661
    div-long v12, v12, v17

    .line 662
    .line 663
    invoke-virtual {v3, v12, v13}, Lׅ/zn0;->у(J)V

    .line 664
    .line 665
    .line 666
    :cond_1e
    const/16 v3, 0x33c

    .line 667
    .line 668
    if-ge v1, v3, :cond_1f

    .line 669
    .line 670
    sget-boolean v12, Lׅ/s41;->О:Z

    .line 671
    .line 672
    if-eqz v12, :cond_1f

    .line 673
    .line 674
    sget-object v12, Lׅ/b40;->j0:Lׅ/xu1;

    .line 675
    .line 676
    invoke-virtual {v12, v11}, Lׅ/ih;->у(Z)V

    .line 677
    .line 678
    .line 679
    :cond_1f
    if-ge v1, v3, :cond_21

    .line 680
    .line 681
    sget-boolean v3, Lׅ/s41;->K:Z

    .line 682
    .line 683
    if-eqz v3, :cond_20

    .line 684
    .line 685
    const-string v3, "x5"

    .line 686
    .line 687
    sget-object v12, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 688
    .line 689
    invoke-virtual {v3, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    if-eqz v3, :cond_20

    .line 694
    .line 695
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 696
    .line 697
    .line 698
    sget-object v3, Lׅ/b40;->q0:Lׅ/xu1;

    .line 699
    .line 700
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 701
    .line 702
    .line 703
    goto :goto_1

    .line 704
    :cond_20
    sget-boolean v3, Lׅ/s41;->р:Z

    .line 705
    .line 706
    if-eqz v3, :cond_21

    .line 707
    .line 708
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 709
    .line 710
    if-ne v3, v10, :cond_21

    .line 711
    .line 712
    invoke-static {v15, v5, v4, v11}, Lׅ/u01;->Р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 713
    .line 714
    .line 715
    :cond_21
    :goto_1
    const/16 v3, 0x33d

    .line 716
    .line 717
    if-ge v1, v3, :cond_22

    .line 718
    .line 719
    sget-object v3, Lׅ/b40;->n1:Lׅ/xu1;

    .line 720
    .line 721
    iget-boolean v12, v3, Lׅ/ih;->А:Z

    .line 722
    .line 723
    if-eqz v12, :cond_22

    .line 724
    .line 725
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 726
    .line 727
    .line 728
    :cond_22
    const/16 v3, 0x33e

    .line 729
    .line 730
    if-ge v1, v3, :cond_24

    .line 731
    .line 732
    sget-boolean v3, Lׅ/s41;->y:Z

    .line 733
    .line 734
    if-eqz v3, :cond_23

    .line 735
    .line 736
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 737
    .line 738
    if-ne v3, v10, :cond_23

    .line 739
    .line 740
    const-string v3, "LM-G710"

    .line 741
    .line 742
    sget-object v12, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 743
    .line 744
    invoke-virtual {v3, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 745
    .line 746
    .line 747
    move-result v3

    .line 748
    if-eqz v3, :cond_23

    .line 749
    .line 750
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 751
    .line 752
    .line 753
    :cond_23
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 754
    .line 755
    if-lt v3, v9, :cond_24

    .line 756
    .line 757
    const-string v3, "headset"

    .line 758
    .line 759
    invoke-static {v15, v3, v5}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    iget-object v12, v3, Lׅ/j30;->c:Lׅ/ti0;

    .line 764
    .line 765
    iget v12, v12, Lׅ/qg0;->А:I

    .line 766
    .line 767
    const v13, 0x2ee00

    .line 768
    .line 769
    .line 770
    if-le v12, v13, :cond_24

    .line 771
    .line 772
    invoke-virtual {v3, v13}, Lׅ/j30;->e(I)V

    .line 773
    .line 774
    .line 775
    :cond_24
    const/16 v3, 0x33f

    .line 776
    .line 777
    if-ge v1, v3, :cond_25

    .line 778
    .line 779
    sget-object v12, Lׅ/m30;->Z0:Lׅ/ti0;

    .line 780
    .line 781
    invoke-virtual {v12, v6}, Lׅ/qg0;->у(I)V

    .line 782
    .line 783
    .line 784
    :cond_25
    const-string v12, "mt"

    .line 785
    .line 786
    if-ge v1, v3, :cond_26

    .line 787
    .line 788
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 789
    .line 790
    if-lt v3, v9, :cond_26

    .line 791
    .line 792
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 793
    .line 794
    invoke-virtual {v3, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 795
    .line 796
    .line 797
    move-result v3

    .line 798
    if-eqz v3, :cond_26

    .line 799
    .line 800
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 801
    .line 802
    .line 803
    :cond_26
    const/16 v3, 0x341

    .line 804
    .line 805
    if-ge v1, v3, :cond_27

    .line 806
    .line 807
    const-string v3, "chromecast"

    .line 808
    .line 809
    invoke-static {v14, v3, v5}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 810
    .line 811
    .line 812
    move-result-object v3

    .line 813
    iget-object v3, v3, Lׅ/j30;->с:Lׅ/ti0;

    .line 814
    .line 815
    iget v13, v3, Lׅ/qg0;->А:I

    .line 816
    .line 817
    if-eq v13, v6, :cond_27

    .line 818
    .line 819
    const/16 v13, 0x14

    .line 820
    .line 821
    invoke-virtual {v3, v13}, Lׅ/qg0;->у(I)V

    .line 822
    .line 823
    .line 824
    :cond_27
    const/16 v3, 0x347

    .line 825
    .line 826
    if-ge v1, v3, :cond_28

    .line 827
    .line 828
    sget-boolean v3, Lׅ/s41;->K:Z

    .line 829
    .line 830
    if-eqz v3, :cond_28

    .line 831
    .line 832
    sget-object v3, Lׅ/b40;->z0:Lׅ/xu1;

    .line 833
    .line 834
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 835
    .line 836
    .line 837
    :cond_28
    const/16 v3, 0x349

    .line 838
    .line 839
    const-string v13, "com.auris.audioplayer/output.at"

    .line 840
    .line 841
    if-ge v1, v3, :cond_29

    .line 842
    .line 843
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 844
    .line 845
    const-string v14, "FiiO M11"

    .line 846
    .line 847
    invoke-virtual {v3, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 848
    .line 849
    .line 850
    move-result v3

    .line 851
    if-eqz v3, :cond_29

    .line 852
    .line 853
    invoke-static {v13, v11}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 854
    .line 855
    .line 856
    const-string v3, "com.auris.audioplayer/output.osl"

    .line 857
    .line 858
    invoke-static {v3, v11}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 859
    .line 860
    .line 861
    :cond_29
    const/16 v3, 0x34a

    .line 862
    .line 863
    if-ge v1, v3, :cond_2a

    .line 864
    .line 865
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 866
    .line 867
    if-lt v3, v10, :cond_2a

    .line 868
    .line 869
    const-string v3, "ibasso"

    .line 870
    .line 871
    sget-object v14, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 872
    .line 873
    invoke-virtual {v3, v14}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 874
    .line 875
    .line 876
    move-result v3

    .line 877
    if-eqz v3, :cond_2a

    .line 878
    .line 879
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 880
    .line 881
    const-string v14, "rk"

    .line 882
    .line 883
    invoke-virtual {v3, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 884
    .line 885
    .line 886
    move-result v3

    .line 887
    if-eqz v3, :cond_2a

    .line 888
    .line 889
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 890
    .line 891
    .line 892
    :cond_2a
    const/16 v3, 0x34b

    .line 893
    .line 894
    if-ge v1, v3, :cond_2c

    .line 895
    .line 896
    sget-boolean v3, Lׅ/s41;->А:Z

    .line 897
    .line 898
    if-nez v3, :cond_2b

    .line 899
    .line 900
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 901
    .line 902
    const/16 v14, 0x18

    .line 903
    .line 904
    if-lt v3, v14, :cond_2c

    .line 905
    .line 906
    if-gt v3, v8, :cond_2c

    .line 907
    .line 908
    const-string v3, "bq"

    .line 909
    .line 910
    sget-object v8, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 911
    .line 912
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    move-result v3

    .line 916
    if-eqz v3, :cond_2c

    .line 917
    .line 918
    :cond_2b
    sget-object v3, Lׅ/b40;->J1:Lׅ/xu1;

    .line 919
    .line 920
    invoke-virtual {v3, v6}, Lׅ/ih;->у(Z)V

    .line 921
    .line 922
    .line 923
    :cond_2c
    const/16 v3, 0x1d

    .line 924
    .line 925
    if-lez v1, :cond_2d

    .line 926
    .line 927
    const/16 v8, 0x34e

    .line 928
    .line 929
    if-ge v1, v8, :cond_2d

    .line 930
    .line 931
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 932
    .line 933
    if-ne v8, v3, :cond_2d

    .line 934
    .line 935
    sget-boolean v8, Lׅ/s41;->р:Z

    .line 936
    .line 937
    if-eqz v8, :cond_2d

    .line 938
    .line 939
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 940
    .line 941
    .line 942
    :cond_2d
    const/16 v8, 0x34f

    .line 943
    .line 944
    if-lez v1, :cond_2e

    .line 945
    .line 946
    if-ge v1, v8, :cond_2e

    .line 947
    .line 948
    sget-object v14, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 949
    .line 950
    invoke-virtual {v14, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 951
    .line 952
    .line 953
    move-result v12

    .line 954
    if-eqz v12, :cond_2e

    .line 955
    .line 956
    invoke-static {v11}, Lׅ/u01;->Н(Z)Z

    .line 957
    .line 958
    .line 959
    :cond_2e
    const/16 v12, 0x358

    .line 960
    .line 961
    if-ge v1, v12, :cond_2f

    .line 962
    .line 963
    iget v2, v2, Lׅ/qg0;->А:I

    .line 964
    .line 965
    const/high16 v14, 0x40000

    .line 966
    .line 967
    or-int/2addr v2, v14

    .line 968
    invoke-static {v2}, Lׅ/b40;->d(I)V

    .line 969
    .line 970
    .line 971
    :cond_2f
    if-ge v1, v12, :cond_30

    .line 972
    .line 973
    sget-boolean v2, Lׅ/s41;->y:Z

    .line 974
    .line 975
    if-eqz v2, :cond_30

    .line 976
    .line 977
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 978
    .line 979
    if-lt v2, v10, :cond_30

    .line 980
    .line 981
    sget-object v2, Lׅ/b40;->J1:Lׅ/xu1;

    .line 982
    .line 983
    invoke-virtual {v2, v6}, Lׅ/ih;->у(Z)V

    .line 984
    .line 985
    .line 986
    :cond_30
    if-le v1, v8, :cond_31

    .line 987
    .line 988
    const/16 v2, 0x365

    .line 989
    .line 990
    if-ge v1, v2, :cond_31

    .line 991
    .line 992
    invoke-static {v13, v11}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 993
    .line 994
    .line 995
    :cond_31
    const/16 v2, 0x363

    .line 996
    .line 997
    if-ge v1, v2, :cond_34

    .line 998
    .line 999
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1000
    .line 1001
    if-ne v2, v9, :cond_33

    .line 1002
    .line 1003
    sget-boolean v2, Lׅ/s41;->В:Z

    .line 1004
    .line 1005
    if-nez v2, :cond_32

    .line 1006
    .line 1007
    const-string v2, "motorola"

    .line 1008
    .line 1009
    sget-object v8, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 1010
    .line 1011
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    if-eqz v2, :cond_33

    .line 1016
    .line 1017
    :cond_32
    const/4 v2, 0x1

    .line 1018
    goto :goto_2

    .line 1019
    :cond_33
    const/4 v2, 0x0

    .line 1020
    :goto_2
    sget-object v8, Lׅ/b40;->w:Lׅ/xu1;

    .line 1021
    .line 1022
    invoke-virtual {v8, v2}, Lׅ/ih;->у(Z)V

    .line 1023
    .line 1024
    .line 1025
    :cond_34
    const/16 v2, 0x369

    .line 1026
    .line 1027
    if-ge v1, v2, :cond_35

    .line 1028
    .line 1029
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1030
    .line 1031
    if-lt v2, v10, :cond_35

    .line 1032
    .line 1033
    sget-object v2, Lׅ/b40;->b1:Lׅ/xu1;

    .line 1034
    .line 1035
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1036
    .line 1037
    .line 1038
    :cond_35
    const/16 v2, 0x36e

    .line 1039
    .line 1040
    const/16 v8, 0xa

    .line 1041
    .line 1042
    const/16 v12, 0x23

    .line 1043
    .line 1044
    if-ge v1, v2, :cond_38

    .line 1045
    .line 1046
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1047
    .line 1048
    if-ge v2, v12, :cond_38

    .line 1049
    .line 1050
    if-lt v2, v9, :cond_36

    .line 1051
    .line 1052
    sget-boolean v13, Lׅ/s41;->В:Z

    .line 1053
    .line 1054
    if-eqz v13, :cond_36

    .line 1055
    .line 1056
    sget-boolean v13, Lׅ/s41;->р:Z

    .line 1057
    .line 1058
    if-nez v13, :cond_37

    .line 1059
    .line 1060
    :cond_36
    if-lt v2, v9, :cond_38

    .line 1061
    .line 1062
    sget v2, Lׅ/s41;->Р:I

    .line 1063
    .line 1064
    if-ne v2, v8, :cond_38

    .line 1065
    .line 1066
    :cond_37
    invoke-static {v15, v11}, Lׅ/u01;->H(Ljava/lang/String;Z)Z

    .line 1067
    .line 1068
    .line 1069
    :cond_38
    if-gez v1, :cond_3a

    .line 1070
    .line 1071
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1072
    .line 1073
    if-lt v2, v3, :cond_39

    .line 1074
    .line 1075
    const/4 v2, 0x2

    .line 1076
    goto :goto_3

    .line 1077
    :cond_39
    const/4 v2, 0x0

    .line 1078
    :goto_3
    sget-object v9, Lׅ/b40;->L0:Lׅ/av1;

    .line 1079
    .line 1080
    invoke-virtual {v9, v2}, Lׅ/qg0;->у(I)V

    .line 1081
    .line 1082
    .line 1083
    :cond_3a
    const/16 v2, 0x39a

    .line 1084
    .line 1085
    if-ge v1, v2, :cond_3d

    .line 1086
    .line 1087
    sget-object v2, Lׅ/b40;->e:Lׅ/av1;

    .line 1088
    .line 1089
    iget v9, v2, Lׅ/qg0;->А:I

    .line 1090
    .line 1091
    const/16 v13, 0x32

    .line 1092
    .line 1093
    if-eq v9, v13, :cond_3c

    .line 1094
    .line 1095
    const/16 v13, 0x64

    .line 1096
    .line 1097
    if-eq v9, v13, :cond_3b

    .line 1098
    .line 1099
    goto :goto_4

    .line 1100
    :cond_3b
    const/16 v9, 0x65

    .line 1101
    .line 1102
    invoke-virtual {v2, v9}, Lׅ/qg0;->у(I)V

    .line 1103
    .line 1104
    .line 1105
    goto :goto_4

    .line 1106
    :cond_3c
    const/16 v9, 0x33

    .line 1107
    .line 1108
    invoke-virtual {v2, v9}, Lׅ/qg0;->у(I)V

    .line 1109
    .line 1110
    .line 1111
    :cond_3d
    :goto_4
    const/16 v2, 0x320

    .line 1112
    .line 1113
    if-le v1, v2, :cond_41

    .line 1114
    .line 1115
    const/16 v2, 0x390

    .line 1116
    .line 1117
    if-ge v1, v2, :cond_41

    .line 1118
    .line 1119
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v2

    .line 1123
    instance-of v9, v2, Landroid/content/ContextWrapper;

    .line 1124
    .line 1125
    if-eqz v9, :cond_3e

    .line 1126
    .line 1127
    move-object v9, v2

    .line 1128
    check-cast v9, Landroid/content/ContextWrapper;

    .line 1129
    .line 1130
    invoke-virtual {v9}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v9

    .line 1134
    goto :goto_5

    .line 1135
    :cond_3e
    move-object v9, v2

    .line 1136
    :goto_5
    sget-object v13, Lׅ/vb1;->x:Ljava/lang/String;

    .line 1137
    .line 1138
    if-nez v13, :cond_3f

    .line 1139
    .line 1140
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v2

    .line 1144
    const-string v13, "_preferences"

    .line 1145
    .line 1146
    invoke-static {v2, v13}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v2

    .line 1150
    sput-object v2, Lׅ/vb1;->x:Ljava/lang/String;

    .line 1151
    .line 1152
    :cond_3f
    sget-object v2, Lׅ/vb1;->x:Ljava/lang/String;

    .line 1153
    .line 1154
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1155
    .line 1156
    .line 1157
    invoke-virtual {v9, v2, v11}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v2

    .line 1161
    invoke-static {v11}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v9

    .line 1165
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1166
    .line 1167
    .line 1168
    move-result v13

    .line 1169
    const/4 v14, 0x0

    .line 1170
    :goto_6
    if-ge v14, v13, :cond_41

    .line 1171
    .line 1172
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v15

    .line 1176
    add-int/lit8 v14, v14, 0x1

    .line 1177
    .line 1178
    check-cast v15, Ljava/lang/String;

    .line 1179
    .line 1180
    sget-object v16, Lׅ/l30;->K:Lׅ/l30;

    .line 1181
    .line 1182
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1183
    .line 1184
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1185
    .line 1186
    .line 1187
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1188
    .line 1189
    .line 1190
    const-string v8, "buf_preset"

    .line 1191
    .line 1192
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1193
    .line 1194
    .line 1195
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v5

    .line 1199
    invoke-interface {v2, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 1200
    .line 1201
    .line 1202
    move-result v5

    .line 1203
    if-eqz v5, :cond_40

    .line 1204
    .line 1205
    invoke-static {v15}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v5

    .line 1209
    iget v3, v5, Lׅ/y40;->B:I

    .line 1210
    .line 1211
    if-nez v3, :cond_40

    .line 1212
    .line 1213
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1214
    .line 1215
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1216
    .line 1217
    .line 1218
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1219
    .line 1220
    .line 1221
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1222
    .line 1223
    .line 1224
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v3

    .line 1228
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1229
    .line 1230
    .line 1231
    move-result v3

    .line 1232
    iget-object v8, v5, Lׅ/j30;->Н:Lׅ/ti0;

    .line 1233
    .line 1234
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1235
    .line 1236
    .line 1237
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1238
    .line 1239
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1240
    .line 1241
    .line 1242
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1243
    .line 1244
    .line 1245
    const-string v8, "buf_ms"

    .line 1246
    .line 1247
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1248
    .line 1249
    .line 1250
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v3

    .line 1254
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1255
    .line 1256
    .line 1257
    move-result v3

    .line 1258
    iget-object v8, v5, Lׅ/j30;->H:Lׅ/ti0;

    .line 1259
    .line 1260
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1261
    .line 1262
    .line 1263
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1264
    .line 1265
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1266
    .line 1267
    .line 1268
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1269
    .line 1270
    .line 1271
    const-string v8, "dsp_bufs"

    .line 1272
    .line 1273
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1274
    .line 1275
    .line 1276
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v3

    .line 1280
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1281
    .line 1282
    .line 1283
    move-result v3

    .line 1284
    iget-object v8, v5, Lׅ/j30;->Р:Lׅ/ti0;

    .line 1285
    .line 1286
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1287
    .line 1288
    .line 1289
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1290
    .line 1291
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1292
    .line 1293
    .line 1294
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1295
    .line 1296
    .line 1297
    const-string v8, "post_fade_blocks"

    .line 1298
    .line 1299
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1300
    .line 1301
    .line 1302
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v3

    .line 1306
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1307
    .line 1308
    .line 1309
    move-result v3

    .line 1310
    iget-object v8, v5, Lׅ/j30;->P:Lׅ/ti0;

    .line 1311
    .line 1312
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1313
    .line 1314
    .line 1315
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1316
    .line 1317
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1318
    .line 1319
    .line 1320
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1321
    .line 1322
    .line 1323
    const-string v8, "vis_latency_ms"

    .line 1324
    .line 1325
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1326
    .line 1327
    .line 1328
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v3

    .line 1332
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1333
    .line 1334
    .line 1335
    move-result v3

    .line 1336
    iget-object v8, v5, Lׅ/j30;->р:Lׅ/ti0;

    .line 1337
    .line 1338
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1339
    .line 1340
    .line 1341
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1342
    .line 1343
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1347
    .line 1348
    .line 1349
    const-string v8, "no_dvc"

    .line 1350
    .line 1351
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v3

    .line 1358
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1359
    .line 1360
    .line 1361
    move-result v3

    .line 1362
    iget-object v8, v5, Lׅ/j30;->p:Lׅ/qi0;

    .line 1363
    .line 1364
    invoke-virtual {v8, v3}, Lׅ/ih;->у(Z)V

    .line 1365
    .line 1366
    .line 1367
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1368
    .line 1369
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1370
    .line 1371
    .line 1372
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1373
    .line 1374
    .line 1375
    const-string v8, "no_headroom"

    .line 1376
    .line 1377
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1378
    .line 1379
    .line 1380
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v3

    .line 1384
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1385
    .line 1386
    .line 1387
    move-result v3

    .line 1388
    invoke-virtual {v5, v3}, Lׅ/j30;->d(Z)V

    .line 1389
    .line 1390
    .line 1391
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1392
    .line 1393
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1394
    .line 1395
    .line 1396
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1397
    .line 1398
    .line 1399
    const-string v8, "no_equ"

    .line 1400
    .line 1401
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1402
    .line 1403
    .line 1404
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v3

    .line 1408
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1409
    .line 1410
    .line 1411
    move-result v3

    .line 1412
    iget-object v8, v5, Lׅ/j30;->O:Lׅ/qi0;

    .line 1413
    .line 1414
    invoke-virtual {v8, v3}, Lׅ/ih;->у(Z)V

    .line 1415
    .line 1416
    .line 1417
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1418
    .line 1419
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1420
    .line 1421
    .line 1422
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1423
    .line 1424
    .line 1425
    const-string v8, "no_duck"

    .line 1426
    .line 1427
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1428
    .line 1429
    .line 1430
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v3

    .line 1434
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1435
    .line 1436
    .line 1437
    move-result v3

    .line 1438
    iget-object v8, v5, Lׅ/j30;->о:Lׅ/qi0;

    .line 1439
    .line 1440
    invoke-virtual {v8, v3}, Lׅ/ih;->у(Z)V

    .line 1441
    .line 1442
    .line 1443
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1444
    .line 1445
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1446
    .line 1447
    .line 1448
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1449
    .line 1450
    .line 1451
    const-string v8, "float"

    .line 1452
    .line 1453
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1454
    .line 1455
    .line 1456
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v3

    .line 1460
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1461
    .line 1462
    .line 1463
    move-result v3

    .line 1464
    iget-object v8, v5, Lׅ/j30;->o:Lׅ/qi0;

    .line 1465
    .line 1466
    invoke-virtual {v8, v3}, Lׅ/ih;->у(Z)V

    .line 1467
    .line 1468
    .line 1469
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1470
    .line 1471
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1472
    .line 1473
    .line 1474
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1475
    .line 1476
    .line 1477
    const-string v8, "no_af"

    .line 1478
    .line 1479
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1480
    .line 1481
    .line 1482
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v3

    .line 1486
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1487
    .line 1488
    .line 1489
    move-result v3

    .line 1490
    iget-object v8, v5, Lׅ/j30;->С:Lׅ/qi0;

    .line 1491
    .line 1492
    invoke-virtual {v8, v3}, Lׅ/ih;->у(Z)V

    .line 1493
    .line 1494
    .line 1495
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1496
    .line 1497
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1498
    .line 1499
    .line 1500
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1501
    .line 1502
    .line 1503
    const-string v8, "sample_rate"

    .line 1504
    .line 1505
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1506
    .line 1507
    .line 1508
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v3

    .line 1512
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1513
    .line 1514
    .line 1515
    move-result v3

    .line 1516
    invoke-virtual {v5, v3}, Lׅ/j30;->e(I)V

    .line 1517
    .line 1518
    .line 1519
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1520
    .line 1521
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1522
    .line 1523
    .line 1524
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1525
    .line 1526
    .line 1527
    const-string v8, "sample_fmt"

    .line 1528
    .line 1529
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1530
    .line 1531
    .line 1532
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v3

    .line 1536
    invoke-interface {v2, v3, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1537
    .line 1538
    .line 1539
    move-result v3

    .line 1540
    iget-object v8, v5, Lׅ/j30;->с:Lׅ/ti0;

    .line 1541
    .line 1542
    invoke-virtual {v8, v3}, Lׅ/qg0;->у(I)V

    .line 1543
    .line 1544
    .line 1545
    iput v6, v5, Lׅ/y40;->B:I

    .line 1546
    .line 1547
    :cond_40
    const/16 v3, 0x1d

    .line 1548
    .line 1549
    const/4 v5, 0x0

    .line 1550
    const/16 v8, 0xa

    .line 1551
    .line 1552
    goto/16 :goto_6

    .line 1553
    .line 1554
    :cond_41
    sget-object v2, Lׅ/b40;->G1:Lׅ/yn0;

    .line 1555
    .line 1556
    iget-wide v8, v2, Lׅ/zn0;->B:J

    .line 1557
    .line 1558
    const-wide/16 v13, 0x0

    .line 1559
    .line 1560
    cmp-long v3, v8, v13

    .line 1561
    .line 1562
    if-nez v3, :cond_42

    .line 1563
    .line 1564
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1565
    .line 1566
    .line 1567
    move-result-wide v8

    .line 1568
    invoke-virtual {v2, v8, v9}, Lׅ/zn0;->у(J)V

    .line 1569
    .line 1570
    .line 1571
    :cond_42
    if-lez v1, :cond_43

    .line 1572
    .line 1573
    sget-object v2, Lׅ/m30;->f1:Lׅ/xu1;

    .line 1574
    .line 1575
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1576
    .line 1577
    .line 1578
    :cond_43
    const/16 v2, 0x3a0

    .line 1579
    .line 1580
    if-ge v1, v2, :cond_44

    .line 1581
    .line 1582
    sget-object v2, Lׅ/b40;->b0:Lׅ/xu1;

    .line 1583
    .line 1584
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 1585
    .line 1586
    if-eqz v2, :cond_44

    .line 1587
    .line 1588
    sget-object v2, Lׅ/b40;->Z1:Lׅ/av1;

    .line 1589
    .line 1590
    invoke-virtual {v2, v4}, Lׅ/qg0;->у(I)V

    .line 1591
    .line 1592
    .line 1593
    :cond_44
    const/16 v2, 0x20

    .line 1594
    .line 1595
    const/16 v3, 0x1f

    .line 1596
    .line 1597
    if-lez v1, :cond_48

    .line 1598
    .line 1599
    sget-object v5, Lׅ/b40;->W0:Lׅ/dv1;

    .line 1600
    .line 1601
    iget-object v8, v5, Lׅ/fy1;->А:Ljava/lang/String;

    .line 1602
    .line 1603
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1604
    .line 1605
    .line 1606
    move-result v9

    .line 1607
    if-eqz v9, :cond_45

    .line 1608
    .line 1609
    goto :goto_7

    .line 1610
    :cond_45
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1611
    .line 1612
    .line 1613
    move-result-object v8

    .line 1614
    :goto_7
    invoke-virtual {v5, v8}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 1615
    .line 1616
    .line 1617
    sget-object v5, Lׅ/b40;->X0:Lׅ/dv1;

    .line 1618
    .line 1619
    iget-object v8, v5, Lׅ/fy1;->А:Ljava/lang/String;

    .line 1620
    .line 1621
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1622
    .line 1623
    .line 1624
    move-result v9

    .line 1625
    if-eqz v9, :cond_46

    .line 1626
    .line 1627
    goto :goto_8

    .line 1628
    :cond_46
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1629
    .line 1630
    .line 1631
    move-result-object v8

    .line 1632
    :goto_8
    invoke-virtual {v5, v8}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 1633
    .line 1634
    .line 1635
    sget-object v5, Lׅ/b40;->Y0:Lׅ/dv1;

    .line 1636
    .line 1637
    iget-object v8, v5, Lׅ/fy1;->А:Ljava/lang/String;

    .line 1638
    .line 1639
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1640
    .line 1641
    .line 1642
    move-result v9

    .line 1643
    if-eqz v9, :cond_47

    .line 1644
    .line 1645
    goto :goto_9

    .line 1646
    :cond_47
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v8

    .line 1650
    :goto_9
    invoke-virtual {v5, v8}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 1651
    .line 1652
    .line 1653
    :cond_48
    const/16 v5, 0x3a8

    .line 1654
    .line 1655
    if-ge v1, v5, :cond_49

    .line 1656
    .line 1657
    sget-object v5, Lׅ/b40;->p1:Lׅ/xu1;

    .line 1658
    .line 1659
    invoke-virtual {v5, v11}, Lׅ/ih;->у(Z)V

    .line 1660
    .line 1661
    .line 1662
    :cond_49
    const/16 v5, 0x3ad

    .line 1663
    .line 1664
    if-ge v1, v5, :cond_4a

    .line 1665
    .line 1666
    sget-boolean v5, Lׅ/w9;->х:Z

    .line 1667
    .line 1668
    if-eqz v5, :cond_4a

    .line 1669
    .line 1670
    sget-object v5, Lׅ/b40;->e:Lׅ/av1;

    .line 1671
    .line 1672
    iget v5, v5, Lׅ/qg0;->А:I

    .line 1673
    .line 1674
    if-lez v5, :cond_4a

    .line 1675
    .line 1676
    sget-object v5, Lׅ/c40;->O:Lׅ/xu1;

    .line 1677
    .line 1678
    invoke-virtual {v5, v6}, Lׅ/ih;->у(Z)V

    .line 1679
    .line 1680
    .line 1681
    :cond_4a
    const/16 v5, 0x3b4

    .line 1682
    .line 1683
    if-ge v1, v5, :cond_4c

    .line 1684
    .line 1685
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1686
    .line 1687
    if-eq v5, v3, :cond_4b

    .line 1688
    .line 1689
    if-ne v5, v2, :cond_4c

    .line 1690
    .line 1691
    :cond_4b
    sget-object v2, Lׅ/b40;->e:Lׅ/av1;

    .line 1692
    .line 1693
    invoke-virtual {v2, v11}, Lׅ/qg0;->у(I)V

    .line 1694
    .line 1695
    .line 1696
    :cond_4c
    const/16 v2, 0x3b7

    .line 1697
    .line 1698
    if-ge v1, v2, :cond_4d

    .line 1699
    .line 1700
    const/16 v2, 0x7530

    .line 1701
    .line 1702
    sget-object v5, Lׅ/b40;->с:Lׅ/av1;

    .line 1703
    .line 1704
    invoke-virtual {v5, v2}, Lׅ/qg0;->у(I)V

    .line 1705
    .line 1706
    .line 1707
    :cond_4d
    const/16 v2, 0x3cf

    .line 1708
    .line 1709
    if-ge v1, v2, :cond_4f

    .line 1710
    .line 1711
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1712
    .line 1713
    if-ge v2, v3, :cond_4e

    .line 1714
    .line 1715
    sget-object v2, Lׅ/b40;->n1:Lׅ/xu1;

    .line 1716
    .line 1717
    iget-boolean v2, v2, Lׅ/ih;->А:Z

    .line 1718
    .line 1719
    if-eqz v2, :cond_4f

    .line 1720
    .line 1721
    :cond_4e
    sget-object v2, Lׅ/b40;->e:Lׅ/av1;

    .line 1722
    .line 1723
    invoke-virtual {v2, v11}, Lׅ/qg0;->у(I)V

    .line 1724
    .line 1725
    .line 1726
    :cond_4f
    const/16 v2, 0x3bb

    .line 1727
    .line 1728
    if-ge v1, v2, :cond_50

    .line 1729
    .line 1730
    sget-object v2, Lׅ/c40;->Н:Lׅ/wi0;

    .line 1731
    .line 1732
    iget-object v2, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 1733
    .line 1734
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1735
    .line 1736
    .line 1737
    move-result v2

    .line 1738
    if-nez v2, :cond_50

    .line 1739
    .line 1740
    sget-object v2, Lׅ/c40;->i0:Lׅ/xu1;

    .line 1741
    .line 1742
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1743
    .line 1744
    .line 1745
    :cond_50
    const/16 v2, 0x3bd

    .line 1746
    .line 1747
    if-ge v1, v2, :cond_52

    .line 1748
    .line 1749
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1750
    .line 1751
    if-lt v5, v3, :cond_51

    .line 1752
    .line 1753
    sget-boolean v3, Lׅ/s41;->В:Z

    .line 1754
    .line 1755
    if-nez v3, :cond_51

    .line 1756
    .line 1757
    sget-boolean v3, Lׅ/s41;->К:Z

    .line 1758
    .line 1759
    if-nez v3, :cond_51

    .line 1760
    .line 1761
    sget-boolean v3, Lׅ/s41;->у:Z

    .line 1762
    .line 1763
    if-nez v3, :cond_51

    .line 1764
    .line 1765
    sget-boolean v3, Lׅ/s41;->X:Z

    .line 1766
    .line 1767
    if-nez v3, :cond_51

    .line 1768
    .line 1769
    sget-boolean v3, Lׅ/s41;->А:Z

    .line 1770
    .line 1771
    if-nez v3, :cond_51

    .line 1772
    .line 1773
    const/4 v3, 0x1

    .line 1774
    goto :goto_a

    .line 1775
    :cond_51
    const/4 v3, 0x0

    .line 1776
    :goto_a
    xor-int/2addr v3, v6

    .line 1777
    sget-object v5, Lׅ/c40;->l0:Lׅ/xu1;

    .line 1778
    .line 1779
    invoke-virtual {v5, v3}, Lׅ/ih;->у(Z)V

    .line 1780
    .line 1781
    .line 1782
    :cond_52
    if-ge v1, v2, :cond_53

    .line 1783
    .line 1784
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1785
    .line 1786
    const/16 v3, 0x15

    .line 1787
    .line 1788
    if-ne v2, v3, :cond_53

    .line 1789
    .line 1790
    sget-object v2, Lׅ/c40;->i0:Lׅ/xu1;

    .line 1791
    .line 1792
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1793
    .line 1794
    .line 1795
    :cond_53
    invoke-static {v6}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 1796
    .line 1797
    .line 1798
    move-result-object v2

    .line 1799
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1800
    .line 1801
    .line 1802
    move-result v3

    .line 1803
    const/4 v5, 0x0

    .line 1804
    :goto_b
    if-ge v5, v3, :cond_54

    .line 1805
    .line 1806
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1807
    .line 1808
    .line 1809
    move-result-object v8

    .line 1810
    add-int/lit8 v5, v5, 0x1

    .line 1811
    .line 1812
    check-cast v8, Ljava/lang/String;

    .line 1813
    .line 1814
    invoke-static {v8}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 1815
    .line 1816
    .line 1817
    move-result-object v8

    .line 1818
    invoke-static {v8}, Lׅ/u01;->А(Lׅ/j30;)V

    .line 1819
    .line 1820
    .line 1821
    goto :goto_b

    .line 1822
    :cond_54
    sget-object v2, Lׅ/b40;->L1:Lׅ/dv1;

    .line 1823
    .line 1824
    iget-object v3, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 1825
    .line 1826
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1827
    .line 1828
    .line 1829
    move-result v3

    .line 1830
    if-eqz v3, :cond_55

    .line 1831
    .line 1832
    const-string v3, "_default_"

    .line 1833
    .line 1834
    invoke-virtual {v2, v3}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 1835
    .line 1836
    .line 1837
    :cond_55
    const/16 v2, 0x3c1

    .line 1838
    .line 1839
    if-ge v1, v2, :cond_56

    .line 1840
    .line 1841
    sget-object v2, Lׅ/b40;->T1:Lׅ/hh;

    .line 1842
    .line 1843
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1844
    .line 1845
    .line 1846
    :cond_56
    const/16 v2, 0x3c8

    .line 1847
    .line 1848
    const/16 v3, 0x1e

    .line 1849
    .line 1850
    if-ge v1, v2, :cond_57

    .line 1851
    .line 1852
    sget-boolean v5, Lׅ/s41;->х:Z

    .line 1853
    .line 1854
    if-eqz v5, :cond_57

    .line 1855
    .line 1856
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1857
    .line 1858
    if-lt v5, v10, :cond_57

    .line 1859
    .line 1860
    if-ge v5, v3, :cond_57

    .line 1861
    .line 1862
    sget-object v5, Lׅ/b40;->G0:Lׅ/av1;

    .line 1863
    .line 1864
    const/4 v8, 0x3

    .line 1865
    invoke-virtual {v5, v8}, Lׅ/qg0;->у(I)V

    .line 1866
    .line 1867
    .line 1868
    :cond_57
    const/16 v5, 0x3c7

    .line 1869
    .line 1870
    const/16 v8, 0x21

    .line 1871
    .line 1872
    if-ge v1, v5, :cond_58

    .line 1873
    .line 1874
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1875
    .line 1876
    if-ge v5, v3, :cond_59

    .line 1877
    .line 1878
    :cond_58
    if-ge v1, v2, :cond_5a

    .line 1879
    .line 1880
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1881
    .line 1882
    if-ne v2, v3, :cond_5a

    .line 1883
    .line 1884
    :cond_59
    sget-object v2, Lׅ/b40;->h1:Lׅ/xu1;

    .line 1885
    .line 1886
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1887
    .line 1888
    .line 1889
    sget-object v2, Lׅ/b40;->L:Lׅ/xu1;

    .line 1890
    .line 1891
    invoke-virtual {v2, v11}, Lׅ/ih;->у(Z)V

    .line 1892
    .line 1893
    .line 1894
    sget-object v2, Lׅ/b40;->G0:Lׅ/av1;

    .line 1895
    .line 1896
    invoke-virtual {v2, v11}, Lׅ/qg0;->у(I)V

    .line 1897
    .line 1898
    .line 1899
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1900
    .line 1901
    if-lt v2, v8, :cond_5a

    .line 1902
    .line 1903
    sget-object v2, Lׅ/b40;->M:Lׅ/xu1;

    .line 1904
    .line 1905
    invoke-virtual {v2, v6}, Lׅ/ih;->у(Z)V

    .line 1906
    .line 1907
    .line 1908
    :cond_5a
    const/16 v2, 0x3dc

    .line 1909
    .line 1910
    if-ge v1, v2, :cond_5b

    .line 1911
    .line 1912
    invoke-static {}, Lׅ/l2;->Н()Z

    .line 1913
    .line 1914
    .line 1915
    :cond_5b
    const/16 v2, 0x3de

    .line 1916
    .line 1917
    if-ge v1, v2, :cond_5c

    .line 1918
    .line 1919
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1920
    .line 1921
    if-lt v2, v12, :cond_5c

    .line 1922
    .line 1923
    sget-object v2, Lׅ/b40;->t2:Lׅ/xu1;

    .line 1924
    .line 1925
    invoke-virtual {v2, v6}, Lׅ/ih;->у(Z)V

    .line 1926
    .line 1927
    .line 1928
    :cond_5c
    const/16 v2, 0x3e6

    .line 1929
    .line 1930
    if-ge v1, v2, :cond_5d

    .line 1931
    .line 1932
    invoke-static {}, Lׅ/l2;->H()Z

    .line 1933
    .line 1934
    .line 1935
    :cond_5d
    if-lez v1, :cond_5f

    .line 1936
    .line 1937
    const/16 v2, 0x3e8

    .line 1938
    .line 1939
    if-ge v1, v2, :cond_5f

    .line 1940
    .line 1941
    invoke-static {v11}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 1942
    .line 1943
    .line 1944
    move-result-object v2

    .line 1945
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1946
    .line 1947
    .line 1948
    move-result v3

    .line 1949
    const/4 v5, 0x0

    .line 1950
    :cond_5e
    :goto_c
    if-ge v5, v3, :cond_5f

    .line 1951
    .line 1952
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1953
    .line 1954
    .line 1955
    move-result-object v9

    .line 1956
    add-int/lit8 v5, v5, 0x1

    .line 1957
    .line 1958
    check-cast v9, Ljava/lang/String;

    .line 1959
    .line 1960
    invoke-static {v9, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 1961
    .line 1962
    .line 1963
    move-result v10

    .line 1964
    const/4 v12, 0x4

    .line 1965
    if-ne v10, v12, :cond_5e

    .line 1966
    .line 1967
    invoke-static {v9}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 1968
    .line 1969
    .line 1970
    move-result-object v9

    .line 1971
    iget-object v10, v9, Lׅ/j30;->p:Lׅ/qi0;

    .line 1972
    .line 1973
    invoke-virtual {v10, v6}, Lׅ/ih;->у(Z)V

    .line 1974
    .line 1975
    .line 1976
    invoke-virtual {v9, v6}, Lׅ/j30;->d(Z)V

    .line 1977
    .line 1978
    .line 1979
    goto :goto_c

    .line 1980
    :cond_5f
    const/16 v2, 0x3eb

    .line 1981
    .line 1982
    if-ge v1, v2, :cond_61

    .line 1983
    .line 1984
    sget-object v2, Lׅ/c40;->D0:Lׅ/si0;

    .line 1985
    .line 1986
    sget-object v3, Lׅ/c40;->K:[Lkotlin/reflect/KProperty;

    .line 1987
    .line 1988
    aget-object v5, v3, v6

    .line 1989
    .line 1990
    iget-object v5, v2, Lׅ/si0;->А:[I

    .line 1991
    .line 1992
    if-eqz v5, :cond_60

    .line 1993
    .line 1994
    array-length v5, v5

    .line 1995
    const/4 v9, 0x5

    .line 1996
    if-eq v5, v9, :cond_61

    .line 1997
    .line 1998
    :cond_60
    const-string v5, "DefaultPrefs"

    .line 1999
    .line 2000
    const-string v9, "BAD aa_button_port"

    .line 2001
    .line 2002
    invoke-static {v5, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2003
    .line 2004
    .line 2005
    sget-object v5, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 2006
    .line 2007
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2008
    .line 2009
    .line 2010
    invoke-static {}, Lׅ/c40;->e()[I

    .line 2011
    .line 2012
    .line 2013
    move-result-object v5

    .line 2014
    aget-object v3, v3, v6

    .line 2015
    .line 2016
    invoke-virtual {v2, v5}, Lׅ/si0;->К([I)V

    .line 2017
    .line 2018
    .line 2019
    :cond_61
    sget-object v2, Lcom/auris/audioplayer/player/AudioPlatform;->B:Lcom/auris/audioplayer/player/AudioPlatform$Companion;

    .line 2020
    .line 2021
    if-ge v1, v7, :cond_67

    .line 2022
    .line 2023
    sget-object v3, Lׅ/c40;->p0:Lׅ/dy1;

    .line 2024
    .line 2025
    sget-object v5, Lׅ/c40;->K:[Lkotlin/reflect/KProperty;

    .line 2026
    .line 2027
    aget-object v5, v5, v11

    .line 2028
    .line 2029
    iget-object v3, v3, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 2030
    .line 2031
    if-eqz v3, :cond_65

    .line 2032
    .line 2033
    array-length v5, v3

    .line 2034
    if-nez v5, :cond_62

    .line 2035
    .line 2036
    goto :goto_e

    .line 2037
    :cond_62
    new-instance v5, Lׅ/oy;

    .line 2038
    .line 2039
    array-length v7, v3

    .line 2040
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2041
    .line 2042
    .line 2043
    move-result-object v9

    .line 2044
    invoke-virtual {v9}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 2045
    .line 2046
    .line 2047
    move-result-object v9

    .line 2048
    invoke-direct {v5, v6, v7, v9}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 2049
    .line 2050
    .line 2051
    iput v7, v5, Lׅ/oy;->A:I

    .line 2052
    .line 2053
    iget-object v9, v5, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2054
    .line 2055
    invoke-static {v3, v11, v9, v11, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2056
    .line 2057
    .line 2058
    array-length v7, v3

    .line 2059
    div-int/2addr v7, v4

    .line 2060
    sub-int/2addr v7, v6

    .line 2061
    const/4 v4, 0x0

    .line 2062
    :goto_d
    if-ltz v7, :cond_64

    .line 2063
    .line 2064
    mul-int/lit8 v9, v7, 0x2

    .line 2065
    .line 2066
    aget-object v10, v3, v9

    .line 2067
    .line 2068
    if-eqz v10, :cond_63

    .line 2069
    .line 2070
    const-string v12, "settings/audio_output"

    .line 2071
    .line 2072
    invoke-virtual {v10, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2073
    .line 2074
    .line 2075
    move-result v12

    .line 2076
    if-eqz v12, :cond_63

    .line 2077
    .line 2078
    const-string v12, "settings/audio_outputs2"

    .line 2079
    .line 2080
    invoke-virtual {v10, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2081
    .line 2082
    .line 2083
    move-result v12

    .line 2084
    if-nez v12, :cond_63

    .line 2085
    .line 2086
    const-string v12, "settings/audio_output_device_opts"

    .line 2087
    .line 2088
    invoke-virtual {v10, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2089
    .line 2090
    .line 2091
    move-result v10

    .line 2092
    if-nez v10, :cond_63

    .line 2093
    .line 2094
    add-int/lit8 v4, v9, 0x1

    .line 2095
    .line 2096
    invoke-virtual {v5, v9, v4}, Lׅ/oy;->Х(II)V

    .line 2097
    .line 2098
    .line 2099
    const/4 v4, 0x1

    .line 2100
    :cond_63
    add-int/lit8 v7, v7, -0x1

    .line 2101
    .line 2102
    goto :goto_d

    .line 2103
    :cond_64
    if-eqz v4, :cond_65

    .line 2104
    .line 2105
    iget-object v3, v5, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2106
    .line 2107
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2108
    .line 2109
    .line 2110
    move-result-object v3

    .line 2111
    invoke-virtual {v3}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 2112
    .line 2113
    .line 2114
    move-result-object v3

    .line 2115
    iget v4, v5, Lׅ/oy;->A:I

    .line 2116
    .line 2117
    invoke-static {v3, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 2118
    .line 2119
    .line 2120
    move-result-object v3

    .line 2121
    check-cast v3, [Ljava/lang/Object;

    .line 2122
    .line 2123
    iget-object v4, v5, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2124
    .line 2125
    iget v5, v5, Lׅ/oy;->A:I

    .line 2126
    .line 2127
    invoke-static {v4, v11, v3, v11, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2128
    .line 2129
    .line 2130
    check-cast v3, [Ljava/lang/String;

    .line 2131
    .line 2132
    invoke-static {v3}, Lׅ/c40;->f([Ljava/lang/String;)V

    .line 2133
    .line 2134
    .line 2135
    :cond_65
    :goto_e
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2136
    .line 2137
    .line 2138
    move-result v3

    .line 2139
    if-eqz v3, :cond_67

    .line 2140
    .line 2141
    invoke-static {v11}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 2142
    .line 2143
    .line 2144
    move-result-object v3

    .line 2145
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2146
    .line 2147
    .line 2148
    move-result v4

    .line 2149
    const/4 v5, 0x0

    .line 2150
    :goto_f
    if-ge v5, v4, :cond_67

    .line 2151
    .line 2152
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2153
    .line 2154
    .line 2155
    move-result-object v7

    .line 2156
    add-int/lit8 v5, v5, 0x1

    .line 2157
    .line 2158
    check-cast v7, Ljava/lang/String;

    .line 2159
    .line 2160
    invoke-static {v7, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 2161
    .line 2162
    .line 2163
    move-result v9

    .line 2164
    const/4 v10, 0x3

    .line 2165
    if-eqz v9, :cond_66

    .line 2166
    .line 2167
    if-eq v9, v10, :cond_66

    .line 2168
    .line 2169
    goto :goto_f

    .line 2170
    :cond_66
    invoke-static {v7}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 2171
    .line 2172
    .line 2173
    move-result-object v7

    .line 2174
    iget-object v9, v7, Lׅ/j30;->p:Lׅ/qi0;

    .line 2175
    .line 2176
    invoke-virtual {v9, v6}, Lׅ/ih;->у(Z)V

    .line 2177
    .line 2178
    .line 2179
    iget-object v7, v7, Lׅ/j30;->o:Lׅ/qi0;

    .line 2180
    .line 2181
    invoke-virtual {v7, v11}, Lׅ/ih;->у(Z)V

    .line 2182
    .line 2183
    .line 2184
    goto :goto_f

    .line 2185
    :cond_67
    const/16 v3, 0x403

    .line 2186
    .line 2187
    if-ge v1, v3, :cond_6a

    .line 2188
    .line 2189
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2190
    .line 2191
    .line 2192
    move-result v3

    .line 2193
    if-eqz v3, :cond_6a

    .line 2194
    .line 2195
    sget-object v3, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 2196
    .line 2197
    const-string v4, "HiBy"

    .line 2198
    .line 2199
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 2200
    .line 2201
    .line 2202
    move-result v3

    .line 2203
    if-eqz v3, :cond_69

    .line 2204
    .line 2205
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2206
    .line 2207
    if-lt v3, v8, :cond_69

    .line 2208
    .line 2209
    invoke-static {v11}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 2210
    .line 2211
    .line 2212
    move-result-object v3

    .line 2213
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2214
    .line 2215
    .line 2216
    move-result v4

    .line 2217
    const/4 v5, 0x0

    .line 2218
    :cond_68
    :goto_10
    if-ge v5, v4, :cond_69

    .line 2219
    .line 2220
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2221
    .line 2222
    .line 2223
    move-result-object v7

    .line 2224
    add-int/lit8 v5, v5, 0x1

    .line 2225
    .line 2226
    check-cast v7, Ljava/lang/String;

    .line 2227
    .line 2228
    invoke-static {v7, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 2229
    .line 2230
    .line 2231
    move-result v8

    .line 2232
    if-nez v8, :cond_68

    .line 2233
    .line 2234
    invoke-static {v7}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 2235
    .line 2236
    .line 2237
    move-result-object v7

    .line 2238
    iget-object v7, v7, Lׅ/j30;->d:Lׅ/ti0;

    .line 2239
    .line 2240
    invoke-virtual {v7, v11}, Lׅ/qg0;->у(I)V

    .line 2241
    .line 2242
    .line 2243
    goto :goto_10

    .line 2244
    :cond_69
    sget-object v3, Lׅ/b40;->z0:Lׅ/xu1;

    .line 2245
    .line 2246
    invoke-virtual {v3, v11}, Lׅ/ih;->у(Z)V

    .line 2247
    .line 2248
    .line 2249
    :cond_6a
    const/16 v3, 0x405

    .line 2250
    .line 2251
    if-ge v1, v3, :cond_6c

    .line 2252
    .line 2253
    invoke-virtual {v2}, Lcom/auris/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2254
    .line 2255
    .line 2256
    move-result v2

    .line 2257
    if-eqz v2, :cond_6c

    .line 2258
    .line 2259
    sget-boolean v2, Lׅ/s41;->K:Z

    .line 2260
    .line 2261
    if-eqz v2, :cond_6b

    .line 2262
    .line 2263
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2264
    .line 2265
    const/16 v4, 0x1d

    .line 2266
    .line 2267
    if-lt v2, v4, :cond_6c

    .line 2268
    .line 2269
    :cond_6b
    sget-object v2, Lׅ/b40;->B0:Lׅ/av1;

    .line 2270
    .line 2271
    invoke-virtual {v2, v11}, Lׅ/qg0;->у(I)V

    .line 2272
    .line 2273
    .line 2274
    :cond_6c
    if-lez v1, :cond_6e

    .line 2275
    .line 2276
    if-ge v1, v3, :cond_6e

    .line 2277
    .line 2278
    sget-boolean v2, Lׅ/s41;->x:Z

    .line 2279
    .line 2280
    if-nez v2, :cond_6d

    .line 2281
    .line 2282
    goto :goto_12

    .line 2283
    :cond_6d
    invoke-static {v6}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 2284
    .line 2285
    .line 2286
    move-result-object v2

    .line 2287
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 2288
    .line 2289
    .line 2290
    move-result v4

    .line 2291
    const/4 v5, 0x0

    .line 2292
    :goto_11
    if-ge v5, v4, :cond_6e

    .line 2293
    .line 2294
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v7

    .line 2298
    add-int/lit8 v5, v5, 0x1

    .line 2299
    .line 2300
    check-cast v7, Ljava/lang/String;

    .line 2301
    .line 2302
    invoke-static {v7}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 2303
    .line 2304
    .line 2305
    move-result-object v8

    .line 2306
    invoke-static {v7, v6}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2307
    .line 2308
    .line 2309
    move-result-object v9

    .line 2310
    invoke-static {v7, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 2311
    .line 2312
    .line 2313
    move-result v7

    .line 2314
    invoke-static {v8, v9, v7}, Lׅ/u01;->B(Lׅ/j30;Ljava/lang/String;I)V

    .line 2315
    .line 2316
    .line 2317
    goto :goto_11

    .line 2318
    :cond_6e
    :goto_12
    if-ge v1, v3, :cond_70

    .line 2319
    .line 2320
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2321
    .line 2322
    const/16 v4, 0x1d

    .line 2323
    .line 2324
    if-lt v2, v4, :cond_70

    .line 2325
    .line 2326
    sget-boolean v2, Lׅ/s41;->К:Z

    .line 2327
    .line 2328
    if-nez v2, :cond_6f

    .line 2329
    .line 2330
    sget-boolean v2, Lׅ/s41;->у:Z

    .line 2331
    .line 2332
    if-nez v2, :cond_6f

    .line 2333
    .line 2334
    sget-boolean v2, Lׅ/s41;->x:Z

    .line 2335
    .line 2336
    if-nez v2, :cond_6f

    .line 2337
    .line 2338
    const-string v2, "Nothing"

    .line 2339
    .line 2340
    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2341
    .line 2342
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2343
    .line 2344
    .line 2345
    move-result v2

    .line 2346
    if-eqz v2, :cond_70

    .line 2347
    .line 2348
    :cond_6f
    sget-object v2, Lׅ/c40;->m0:Lׅ/xu1;

    .line 2349
    .line 2350
    invoke-virtual {v2, v6}, Lׅ/ih;->у(Z)V

    .line 2351
    .line 2352
    .line 2353
    :cond_70
    const/16 v2, 0x406

    .line 2354
    .line 2355
    if-ge v1, v2, :cond_71

    .line 2356
    .line 2357
    invoke-static {}, Lׅ/u01;->В()Z

    .line 2358
    .line 2359
    .line 2360
    :cond_71
    const/16 v2, 0x401

    .line 2361
    .line 2362
    if-le v1, v2, :cond_7c

    .line 2363
    .line 2364
    const/16 v2, 0x407

    .line 2365
    .line 2366
    if-ge v1, v2, :cond_7c

    .line 2367
    .line 2368
    const-string v26, "pcm_dsd_extra_warmup"

    .line 2369
    .line 2370
    const-string v27, "target_alt_sr_quirk"

    .line 2371
    .line 2372
    const-string v18, "pause_usb_release"

    .line 2373
    .line 2374
    const-string v19, "play_silence_in_background"

    .line 2375
    .line 2376
    const-string v20, "prefer_dsd_raw"

    .line 2377
    .line 2378
    const-string v21, "force_usb_full_speed"

    .line 2379
    .line 2380
    const-string v22, "volume_type"

    .line 2381
    .line 2382
    const-string v23, "dsd_remaster_allow_48k"

    .line 2383
    .line 2384
    const-string v24, "warmup"

    .line 2385
    .line 2386
    const-string v25, "sync_hw_volume"

    .line 2387
    .line 2388
    filled-new-array/range {v18 .. v27}, [Ljava/lang/String;

    .line 2389
    .line 2390
    .line 2391
    move-result-object v2

    .line 2392
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 2393
    .line 2394
    invoke-static {v6}, Lׅ/u01;->х(Z)Ljava/util/ArrayList;

    .line 2395
    .line 2396
    .line 2397
    move-result-object v4

    .line 2398
    invoke-direct {v3, v4}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 2399
    .line 2400
    .line 2401
    sget-object v4, Lׅ/y40;->y:Ljava/io/File;

    .line 2402
    .line 2403
    if-eqz v4, :cond_72

    .line 2404
    .line 2405
    invoke-virtual {v4}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 2406
    .line 2407
    .line 2408
    move-result-object v5

    .line 2409
    goto :goto_13

    .line 2410
    :cond_72
    const/4 v5, 0x0

    .line 2411
    :goto_13
    if-eqz v5, :cond_76

    .line 2412
    .line 2413
    array-length v4, v5

    .line 2414
    const/4 v7, 0x0

    .line 2415
    :goto_14
    if-ge v7, v4, :cond_76

    .line 2416
    .line 2417
    aget-object v8, v5, v7

    .line 2418
    .line 2419
    const-string v9, "foutp-"

    .line 2420
    .line 2421
    invoke-static {v8, v9}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2422
    .line 2423
    .line 2424
    move-result v9

    .line 2425
    if-eqz v9, :cond_74

    .line 2426
    .line 2427
    const/4 v9, 0x6

    .line 2428
    invoke-virtual {v8, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 2429
    .line 2430
    .line 2431
    move-result-object v8

    .line 2432
    invoke-static {v8, v6}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2433
    .line 2434
    .line 2435
    move-result-object v10

    .line 2436
    if-eqz v10, :cond_75

    .line 2437
    .line 2438
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 2439
    .line 2440
    .line 2441
    move-result v10

    .line 2442
    if-nez v10, :cond_73

    .line 2443
    .line 2444
    goto :goto_15

    .line 2445
    :cond_73
    invoke-static {v8, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 2446
    .line 2447
    .line 2448
    move-result v10

    .line 2449
    const/16 v12, 0xff

    .line 2450
    .line 2451
    if-eq v10, v12, :cond_75

    .line 2452
    .line 2453
    invoke-virtual {v3, v8}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 2454
    .line 2455
    .line 2456
    goto :goto_15

    .line 2457
    :cond_74
    const/4 v9, 0x6

    .line 2458
    :cond_75
    :goto_15
    add-int/lit8 v7, v7, 0x1

    .line 2459
    .line 2460
    goto :goto_14

    .line 2461
    :cond_76
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2462
    .line 2463
    .line 2464
    move-result-object v3

    .line 2465
    :cond_77
    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 2466
    .line 2467
    .line 2468
    move-result v4

    .line 2469
    if-eqz v4, :cond_7c

    .line 2470
    .line 2471
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2472
    .line 2473
    .line 2474
    move-result-object v4

    .line 2475
    check-cast v4, Ljava/lang/String;

    .line 2476
    .line 2477
    invoke-static {v4}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    .line 2478
    .line 2479
    .line 2480
    move-result-object v5

    .line 2481
    iget-object v7, v5, Lׅ/y40;->А:Lׅ/k30;

    .line 2482
    .line 2483
    iget v8, v7, Lׅ/k30;->В:I

    .line 2484
    .line 2485
    invoke-static {v4, v6}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v9

    .line 2489
    invoke-virtual {v5}, Lׅ/y40;->H()Ljava/util/LinkedHashMap;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v10

    .line 2493
    const/4 v12, 0x0

    .line 2494
    const/16 v13, 0xa

    .line 2495
    .line 2496
    :goto_17
    if-ge v12, v13, :cond_79

    .line 2497
    .line 2498
    aget-object v14, v2, v12

    .line 2499
    .line 2500
    invoke-virtual {v10, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2501
    .line 2502
    .line 2503
    move-result-object v14

    .line 2504
    check-cast v14, Lׅ/ce;

    .line 2505
    .line 2506
    if-eqz v14, :cond_78

    .line 2507
    .line 2508
    invoke-virtual {v14}, Lׅ/ce;->y()V

    .line 2509
    .line 2510
    .line 2511
    :cond_78
    add-int/lit8 v12, v12, 0x1

    .line 2512
    .line 2513
    goto :goto_17

    .line 2514
    :cond_79
    iget-object v10, v5, Lׅ/j30;->z:Lׅ/ti0;

    .line 2515
    .line 2516
    iget v10, v10, Lׅ/qg0;->А:I

    .line 2517
    .line 2518
    if-lez v10, :cond_7a

    .line 2519
    .line 2520
    const/4 v10, 0x1

    .line 2521
    goto :goto_18

    .line 2522
    :cond_7a
    const/4 v10, 0x0

    .line 2523
    :goto_18
    iget-object v12, v5, Lׅ/j30;->w:Lׅ/qi0;

    .line 2524
    .line 2525
    invoke-virtual {v12, v10}, Lׅ/ih;->у(Z)V

    .line 2526
    .line 2527
    .line 2528
    const-string v10, "com.auris.audioplayer/output.usbx"

    .line 2529
    .line 2530
    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2531
    .line 2532
    .line 2533
    move-result v10

    .line 2534
    if-eqz v10, :cond_7b

    .line 2535
    .line 2536
    iget-object v10, v5, Lׅ/j30;->r:Lׅ/qi0;

    .line 2537
    .line 2538
    invoke-virtual {v10, v6}, Lׅ/ih;->у(Z)V

    .line 2539
    .line 2540
    .line 2541
    :cond_7b
    invoke-static {v4, v6}, Lׅ/u01;->К(Ljava/lang/String;Z)I

    .line 2542
    .line 2543
    .line 2544
    move-result v10

    .line 2545
    invoke-static {v5, v9, v10}, Lׅ/u01;->B(Lׅ/j30;Ljava/lang/String;I)V

    .line 2546
    .line 2547
    .line 2548
    iget v7, v7, Lׅ/k30;->В:I

    .line 2549
    .line 2550
    if-eq v7, v8, :cond_77

    .line 2551
    .line 2552
    invoke-virtual {v5, v11, v11}, Lׅ/y40;->C(ZZ)Z

    .line 2553
    .line 2554
    .line 2555
    move-result v5

    .line 2556
    if-nez v5, :cond_77

    .line 2557
    .line 2558
    const-string v5, "resetShiftedOutputDeviceOpts FAILED to save prefix="

    .line 2559
    .line 2560
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 2561
    .line 2562
    .line 2563
    move-result-object v4

    .line 2564
    const-string v5, "OutputPrefs"

    .line 2565
    .line 2566
    invoke-static {v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2567
    .line 2568
    .line 2569
    goto :goto_16

    .line 2570
    :cond_7c
    sget v2, Lׅ/la1;->ActivityTheme_Black:I

    .line 2571
    .line 2572
    invoke-static {v0, v1, v2, v6}, Lׅ/wv1;->Х(Lcom/auris/audioplayer/Application;IIZ)V

    .line 2573
    .line 2574
    .line 2575
    sget v2, Lׅ/la1;->ActivityTheme_White:I

    .line 2576
    .line 2577
    invoke-static {v0, v1, v2, v6}, Lׅ/wv1;->Х(Lcom/auris/audioplayer/Application;IIZ)V

    .line 2578
    .line 2579
    .line 2580
    sget-object v1, Lׅ/b40;->K:Lׅ/b40;

    .line 2581
    .line 2582
    invoke-virtual {v1, v11}, Lׅ/y40;->С(Z)V

    .line 2583
    .line 2584
    .line 2585
    sget-object v1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 2586
    .line 2587
    invoke-virtual {v1, v11}, Lׅ/y40;->С(Z)V

    .line 2588
    .line 2589
    .line 2590
    sget-object v1, Lׅ/l30;->K:Lׅ/l30;

    .line 2591
    .line 2592
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2593
    .line 2594
    .line 2595
    sget-object v1, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2596
    .line 2597
    new-instance v2, Lׅ/p3;

    .line 2598
    .line 2599
    invoke-direct {v2, v6}, Lׅ/p3;-><init>(I)V

    .line 2600
    .line 2601
    .line 2602
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 2603
    .line 2604
    .line 2605
    sget-object v1, Lׅ/m30;->K:Lׅ/m30;

    .line 2606
    .line 2607
    invoke-virtual {v1, v11}, Lׅ/y40;->С(Z)V

    .line 2608
    .line 2609
    .line 2610
    return-void
.end method
