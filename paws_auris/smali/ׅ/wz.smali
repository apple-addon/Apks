.class public final Lׅ/wz;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final y:Ljava/lang/Object;

.field public static volatile у:Lׅ/wz;


# instance fields
.field public final A:Lׅ/qz;

.field public final B:Lׅ/n9;

.field public final X:I

.field public final x:Lׅ/at;

.field public volatile А:I

.field public final В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public final Х:Lׅ/ec0;

.field public final х:Lׅ/vz;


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
    sput-object v0, Lׅ/wz;->y:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lׅ/r60;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    iput v1, p0, Lׅ/wz;->А:I

    .line 13
    .line 14
    iget-object v1, p1, Lׅ/rz;->B:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lׅ/vz;

    .line 17
    .line 18
    iput-object v1, p0, Lׅ/wz;->х:Lׅ/vz;

    .line 19
    .line 20
    iget v2, p1, Lׅ/rz;->В:I

    .line 21
    .line 22
    iput v2, p0, Lׅ/wz;->X:I

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/rz;->А:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lׅ/at;

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/wz;->x:Lׅ/at;

    .line 29
    .line 30
    new-instance p1, Lׅ/n9;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {p1, v3}, Lׅ/n9;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lׅ/wz;->B:Lׅ/n9;

    .line 37
    .line 38
    new-instance p1, Lׅ/ec0;

    .line 39
    .line 40
    const/16 v4, 0xa

    .line 41
    .line 42
    invoke-direct {p1, v4}, Lׅ/ec0;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lׅ/wz;->Х:Lׅ/ec0;

    .line 46
    .line 47
    new-instance p1, Lׅ/qz;

    .line 48
    .line 49
    invoke-direct {p1, p0}, Lׅ/qz;-><init>(Lׅ/wz;)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lׅ/wz;->A:Lׅ/qz;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-interface {v4}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 59
    .line 60
    .line 61
    if-nez v2, :cond_0

    .line 62
    .line 63
    :try_start_0
    iput v3, p0, Lׅ/wz;->А:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_0
    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lׅ/wz;->B()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_1

    .line 89
    .line 90
    :try_start_1
    new-instance v0, Lׅ/pz;

    .line 91
    .line 92
    invoke-direct {v0, p1}, Lׅ/pz;-><init>(Lׅ/qz;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v1, v0}, Lׅ/vz;->B(Lׅ/cy0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :catchall_1
    move-exception p1

    .line 100
    invoke-virtual {p0, p1}, Lׅ/wz;->A(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    return-void
.end method

.method public static В()Lׅ/wz;
    .locals 4

    .line 1
    sget-object v0, Lׅ/wz;->y:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/wz;->у:Lׅ/wz;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v2, 0x0

    .line 11
    :goto_0
    const-string v3, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-object v1

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    invoke-direct {v1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v1

    .line 25
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v1
.end method


# virtual methods
.method public final A(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/wz;->B:Lׅ/n9;

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget v2, v0, Lׅ/n9;->X:I

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    :try_start_0
    iput v2, p0, Lׅ/wz;->А:I

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/n9;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ge v0, v2, :cond_0

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lׅ/uz;

    .line 49
    .line 50
    iget-object v3, v2, Lׅ/uz;->B:Lׅ/eo;

    .line 51
    .line 52
    new-instance v4, Lׅ/tz;

    .line 53
    .line 54
    invoke-direct {v4, v2, p1}, Lׅ/tz;-><init>(Lׅ/uz;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v4}, Lׅ/eo;->execute(Ljava/lang/Runnable;)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    return-void

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public final B()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget v0, p0, Lׅ/wz;->А:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 19
    .line 20
    .line 21
    return v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    iget-object v1, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public final А()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/wz;->X:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/wz;->B()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget v0, p0, Lׅ/wz;->А:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    :try_start_1
    iput v1, p0, Lׅ/wz;->А:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    .line 44
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/wz;->A:Lׅ/qz;

    .line 54
    .line 55
    iget-object v1, v0, Lׅ/qz;->А:Lׅ/wz;

    .line 56
    .line 57
    :try_start_2
    new-instance v2, Lׅ/pz;

    .line 58
    .line 59
    invoke-direct {v2, v0}, Lׅ/pz;-><init>(Lׅ/qz;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v1, Lׅ/wz;->х:Lׅ/vz;

    .line 63
    .line 64
    invoke-interface {v0, v2}, Lׅ/vz;->B(Lׅ/cy0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    invoke-virtual {v1, v0}, Lׅ/wz;->A(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    iget-object v1, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 81
    .line 82
    .line 83
    throw v0

    .line 84
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string v1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading"

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v0
.end method

.method public final Х(Lׅ/yu0;)V
    .locals 3

    .line 1
    invoke-static {}, Lׅ/cm2;->f()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/eo;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v2, v0}, Lׅ/eo;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "initCallback cannot be null"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lׅ/vs;->К(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lׅ/uz;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lׅ/uz;->В:Lׅ/yu0;

    .line 22
    .line 23
    iput-object v1, v0, Lׅ/uz;->B:Lׅ/eo;

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 32
    .line 33
    .line 34
    :try_start_0
    iget p1, p0, Lׅ/wz;->А:I

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-ne p1, v2, :cond_0

    .line 38
    .line 39
    new-instance p1, Lׅ/tz;

    .line 40
    .line 41
    invoke-direct {p1, v0}, Lׅ/tz;-><init>(Lׅ/uz;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1}, Lׅ/eo;->execute(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget p1, p0, Lׅ/wz;->А:I

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    if-ne p1, v2, :cond_1

    .line 52
    .line 53
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v2, "Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause."

    .line 56
    .line 57
    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lׅ/tz;

    .line 61
    .line 62
    invoke-direct {v2, v0, p1}, Lׅ/tz;-><init>(Lׅ/uz;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Lׅ/eo;->execute(Ljava/lang/Runnable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object p1, p0, Lׅ/wz;->B:Lׅ/n9;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Lׅ/n9;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    :goto_0
    iget-object p1, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :goto_1
    iget-object v0, p0, Lׅ/wz;->В:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public final х(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lׅ/wz;->B()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-eqz v0, :cond_15

    .line 13
    .line 14
    if-ltz p2, :cond_14

    .line 15
    .line 16
    if-ltz p3, :cond_13

    .line 17
    .line 18
    if-gt p2, p3, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_1
    const-string v3, "start should be <= than end"

    .line 24
    .line 25
    invoke-static {v3, v0}, Lׅ/vs;->y(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_2
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-gt p2, v3, :cond_3

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    const/4 v3, 0x0

    .line 41
    :goto_2
    const-string v4, "start should be < than charSequence length"

    .line 42
    .line 43
    invoke-static {v4, v3}, Lׅ/vs;->y(Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-gt p3, v3, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/4 v2, 0x0

    .line 54
    :goto_3
    const-string v3, "end should be < than charSequence length"

    .line 55
    .line 56
    invoke-static {v3, v2}, Lׅ/vs;->y(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    if-ne p2, p3, :cond_6

    .line 66
    .line 67
    :cond_5
    move-object v4, p1

    .line 68
    goto/16 :goto_c

    .line 69
    .line 70
    :cond_6
    iget-object v2, p0, Lׅ/wz;->A:Lׅ/qz;

    .line 71
    .line 72
    iget-object v3, v2, Lׅ/qz;->В:Lׅ/ft0;

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    instance-of v2, p1, Lׅ/kw1;

    .line 78
    .line 79
    if-eqz v2, :cond_7

    .line 80
    .line 81
    move-object v4, p1

    .line 82
    check-cast v4, Lׅ/kw1;

    .line 83
    .line 84
    invoke-virtual {v4}, Lׅ/kw1;->В()V

    .line 85
    .line 86
    .line 87
    :cond_7
    const-class v4, Lׅ/s42;

    .line 88
    .line 89
    if-nez v2, :cond_9

    .line 90
    .line 91
    :try_start_0
    instance-of v5, p1, Landroid/text/Spannable;

    .line 92
    .line 93
    if-eqz v5, :cond_8

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_8
    instance-of v5, p1, Landroid/text/Spanned;

    .line 97
    .line 98
    if-eqz v5, :cond_a

    .line 99
    .line 100
    move-object v5, p1

    .line 101
    check-cast v5, Landroid/text/Spanned;

    .line 102
    .line 103
    add-int/lit8 v6, p2, -0x1

    .line 104
    .line 105
    add-int/lit8 v7, p3, 0x1

    .line 106
    .line 107
    invoke-interface {v5, v6, v7, v4}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-gt v5, p3, :cond_a

    .line 112
    .line 113
    new-instance v0, Lׅ/z42;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-boolean v1, v0, Lׅ/z42;->B:Z

    .line 119
    .line 120
    new-instance v5, Landroid/text/SpannableString;

    .line 121
    .line 122
    invoke-direct {v5, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    iput-object v5, v0, Lׅ/z42;->A:Landroid/text/Spannable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :goto_4
    move-object v4, p1

    .line 129
    goto/16 :goto_b

    .line 130
    .line 131
    :catchall_0
    move-exception v0

    .line 132
    move-object p2, v0

    .line 133
    goto :goto_4

    .line 134
    :cond_9
    :goto_5
    :try_start_1
    new-instance v0, Lׅ/z42;

    .line 135
    .line 136
    move-object v5, p1

    .line 137
    check-cast v5, Landroid/text/Spannable;

    .line 138
    .line 139
    invoke-direct {v0, v5}, Lׅ/z42;-><init>(Landroid/text/Spannable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 140
    .line 141
    .line 142
    :cond_a
    :goto_6
    if-eqz v0, :cond_c

    .line 143
    .line 144
    :try_start_2
    iget-object v5, v0, Lׅ/z42;->A:Landroid/text/Spannable;

    .line 145
    .line 146
    invoke-interface {v5, p2, p3, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    check-cast v4, [Lׅ/s42;

    .line 151
    .line 152
    if-eqz v4, :cond_c

    .line 153
    .line 154
    array-length v5, v4

    .line 155
    if-lez v5, :cond_c

    .line 156
    .line 157
    array-length v5, v4

    .line 158
    :goto_7
    if-ge v1, v5, :cond_c

    .line 159
    .line 160
    aget-object v6, v4, v1

    .line 161
    .line 162
    iget-object v7, v0, Lׅ/z42;->A:Landroid/text/Spannable;

    .line 163
    .line 164
    invoke-interface {v7, v6}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    iget-object v8, v0, Lׅ/z42;->A:Landroid/text/Spannable;

    .line 169
    .line 170
    invoke-interface {v8, v6}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    if-eq v7, p3, :cond_b

    .line 175
    .line 176
    invoke-virtual {v0, v6}, Lׅ/z42;->removeSpan(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_b
    invoke-static {v7, p2}, Ljava/lang/Math;->min(II)I

    .line 180
    .line 181
    .line 182
    move-result p2

    .line 183
    invoke-static {v8, p3}, Ljava/lang/Math;->max(II)I

    .line 184
    .line 185
    .line 186
    move-result p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 187
    add-int/lit8 v1, v1, 0x1

    .line 188
    .line 189
    goto :goto_7

    .line 190
    :cond_c
    move v5, p2

    .line 191
    move v6, p3

    .line 192
    if-eq v5, v6, :cond_d

    .line 193
    .line 194
    :try_start_3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 195
    .line 196
    .line 197
    move-result p2

    .line 198
    if-lt v5, p2, :cond_e

    .line 199
    .line 200
    :cond_d
    move-object v4, p1

    .line 201
    goto :goto_a

    .line 202
    :cond_e
    new-instance v9, Lׅ/i7;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 203
    .line 204
    :try_start_4
    iget-object p2, v3, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast p2, Lׅ/ec0;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 207
    .line 208
    const/16 p3, 0x10

    .line 209
    .line 210
    :try_start_5
    invoke-direct {v9, v0, p3, p2}, Lׅ/i7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 211
    .line 212
    .line 213
    const/4 v8, 0x0

    .line 214
    const v7, 0x7fffffff

    .line 215
    .line 216
    .line 217
    move-object v4, p1

    .line 218
    :try_start_6
    invoke-virtual/range {v3 .. v9}, Lׅ/ft0;->r(Ljava/lang/CharSequence;IIIZLׅ/f00;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    check-cast p1, Lׅ/z42;

    .line 223
    .line 224
    if-eqz p1, :cond_10

    .line 225
    .line 226
    iget-object p1, p1, Lׅ/z42;->A:Landroid/text/Spannable;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 227
    .line 228
    if-eqz v2, :cond_f

    .line 229
    .line 230
    move-object p2, v4

    .line 231
    check-cast p2, Lׅ/kw1;

    .line 232
    .line 233
    invoke-virtual {p2}, Lׅ/kw1;->B()V

    .line 234
    .line 235
    .line 236
    :cond_f
    return-object p1

    .line 237
    :catchall_1
    move-exception v0

    .line 238
    :goto_8
    move-object p2, v0

    .line 239
    goto :goto_b

    .line 240
    :cond_10
    if-eqz v2, :cond_12

    .line 241
    .line 242
    :goto_9
    move-object p1, v4

    .line 243
    check-cast p1, Lׅ/kw1;

    .line 244
    .line 245
    invoke-virtual {p1}, Lׅ/kw1;->B()V

    .line 246
    .line 247
    .line 248
    return-object v4

    .line 249
    :catchall_2
    move-exception v0

    .line 250
    move-object v4, p1

    .line 251
    goto :goto_8

    .line 252
    :catchall_3
    move-exception v0

    .line 253
    move-object v4, p1

    .line 254
    move-object p1, v0

    .line 255
    move-object p2, p1

    .line 256
    goto :goto_b

    .line 257
    :goto_a
    if-eqz v2, :cond_12

    .line 258
    .line 259
    goto :goto_9

    .line 260
    :goto_b
    if-eqz v2, :cond_11

    .line 261
    .line 262
    move-object p1, v4

    .line 263
    check-cast p1, Lׅ/kw1;

    .line 264
    .line 265
    invoke-virtual {p1}, Lׅ/kw1;->B()V

    .line 266
    .line 267
    .line 268
    :cond_11
    throw p2

    .line 269
    :cond_12
    :goto_c
    return-object v4

    .line 270
    :cond_13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 271
    .line 272
    const-string p2, "end cannot be negative"

    .line 273
    .line 274
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p1

    .line 278
    :cond_14
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 279
    .line 280
    const-string p2, "start cannot be negative"

    .line 281
    .line 282
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw p1

    .line 286
    :cond_15
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 287
    .line 288
    const-string p2, "Not initialized yet"

    .line 289
    .line 290
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p1
.end method
