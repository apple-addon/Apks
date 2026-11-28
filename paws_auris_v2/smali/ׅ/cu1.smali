.class public abstract Lׅ/cu1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:I = -0x1

.field public static B:Lׅ/ce0; = null

.field public static final H:Landroid/os/Handler;

.field public static final K:Ljava/util/ArrayList;

.field public static X:Z = false

.field public static x:Z = false

.field public static final y:Lׅ/yt1;

.field public static А:I = -0x1

.field public static В:Landroid/os/IBinder; = null

.field public static final К:Ljava/util/ArrayList;

.field public static final Н:Ljava/util/ArrayList;

.field public static Х:Z = false

.field public static final у:Lׅ/wt1;

.field public static х:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/yt1;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "moe.shizuku.server.IShizukuApplication"

    .line 7
    .line 8
    invoke-virtual {v0, v0, v1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lׅ/cu1;->y:Lׅ/yt1;

    .line 12
    .line 13
    new-instance v0, Lׅ/wt1;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lׅ/cu1;->у:Lׅ/wt1;

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lׅ/cu1;->K:Ljava/util/ArrayList;

    .line 33
    .line 34
    new-instance v0, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lׅ/cu1;->Н:Ljava/util/ArrayList;

    .line 40
    .line 41
    new-instance v0, Landroid/os/Handler;

    .line 42
    .line 43
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lׅ/cu1;->H:Landroid/os/Handler;

    .line 51
    .line 52
    return-void
.end method

.method public static A()I
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/cu1;->х:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lׅ/ae0;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/ae0;->e()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    sput-boolean v0, Lׅ/cu1;->х:Z
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 v0, -0x1

    .line 23
    return v0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    new-instance v1, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v1
.end method

.method public static B(Landroid/os/IBinder;Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    :try_start_0
    const-string v2, "moe.shizuku.server.IShizukuService"

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lׅ/cu1;->y:Lׅ/yt1;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/16 p1, 0xe

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-interface {p0, p1, v0, v1, v2}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {v1}, Landroid/os/Parcel;->readException()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 39
    .line 40
    .line 41
    return p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 47
    .line 48
    .line 49
    throw p0
.end method

.method public static K()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    check-cast v3, Lׅ/zt1;

    .line 18
    .line 19
    iget-object v4, v3, Lׅ/zt1;->B:Landroid/os/Handler;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    iget-object v3, v3, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v3, Lׅ/au1;

    .line 26
    .line 27
    new-instance v5, Lׅ/pi1;

    .line 28
    .line 29
    const/16 v6, 0x12

    .line 30
    .line 31
    invoke-direct {v5, v6, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v3, v3, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Lׅ/au1;

    .line 53
    .line 54
    invoke-interface {v3}, Lׅ/au1;->В()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    sget-object v4, Lׅ/cu1;->H:Landroid/os/Handler;

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v3, Lׅ/au1;

    .line 63
    .line 64
    new-instance v5, Lׅ/pi1;

    .line 65
    .line 66
    const/16 v6, 0x12

    .line 67
    .line 68
    invoke-direct {v5, v6, v3}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    const/4 v0, 0x1

    .line 77
    sput-boolean v0, Lׅ/cu1;->x:Z

    .line 78
    .line 79
    return-void

    .line 80
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    throw v1
.end method

.method public static X()Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/os/IBinder;->pingBinder()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public static x(Lׅ/i11;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/cu1;->K:Ljava/util/ArrayList;

    .line 5
    .line 6
    new-instance v2, Lׅ/rv;

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    invoke-direct {v2, v3, p0}, Lׅ/rv;-><init>(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1, v2}, Lj$/util/Collection$-EL;->removeIf(Ljava/util/Collection;Ljava/util/function/Predicate;)Z

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public static y(Lׅ/au1;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Lׅ/rv;

    .line 5
    .line 6
    const/4 v2, 0x3

    .line 7
    invoke-direct {v1, v2, p0}, Lׅ/rv;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lj$/util/Collection$-EL;->removeIf(Ljava/util/Collection;Ljava/util/function/Predicate;)Z

    .line 11
    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method public static А(Landroid/os/IBinder;Ljava/lang/String;)Z
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "shizuku:attach-api-version"

    .line 7
    .line 8
    const/16 v2, 0xd

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    const-string v1, "shizuku:attach-package-name"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :try_start_0
    const-string v2, "moe.shizuku.server.IShizukuService"

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v2, Lׅ/cu1;->y:Lׅ/yt1;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v0, p1, v2}, Landroid/os/Bundle;->writeToParcel(Landroid/os/Parcel;I)V

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x12

    .line 48
    .line 49
    invoke-interface {p0, v0, p1, v1, v2}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {v1}, Landroid/os/Parcel;->readException()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 60
    .line 61
    .line 62
    return p0

    .line 63
    :catchall_0
    move-exception p0

    .line 64
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    .line 68
    .line 69
    .line 70
    throw p0
.end method

.method public static В(Lׅ/au1;ZLandroid/os/Handler;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    sget-boolean p1, Lׅ/cu1;->x:Z

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    new-instance p1, Lׅ/pi1;

    .line 10
    .line 11
    const/16 v0, 0x12

    .line 12
    .line 13
    invoke-direct {p1, v0, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-ne p1, v0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Lׅ/au1;->В()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p1, Lׅ/cu1;->H:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v0, Lׅ/pi1;

    .line 37
    .line 38
    const/16 v1, 0x12

    .line 39
    .line 40
    invoke-direct {v0, v1, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    sget-object p1, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 47
    .line 48
    monitor-enter p1

    .line 49
    :try_start_0
    new-instance v0, Lׅ/zt1;

    .line 50
    .line 51
    invoke-direct {v0, p0, p2}, Lׅ/zt1;-><init>(Ljava/lang/Object;Landroid/os/Handler;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    monitor-exit p1

    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p0
.end method

.method public static К()Lׅ/ce0;
    .locals 2

    .line 1
    sget-object v0, Lׅ/cu1;->B:Lׅ/ce0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "binder haven\'t been received"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static Н(Lׅ/bu1;Z)V
    .locals 5

    .line 1
    const-string v0, "shizuku:user-service-remove"

    .line 2
    .line 3
    const-string v1, "shizuku:user-service-arg-component"

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v2, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Landroid/content/ComponentName;

    .line 22
    .line 23
    invoke-virtual {v2, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    invoke-virtual {v2, v0, p0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    check-cast p1, Lׅ/ae0;

    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    invoke-virtual {p1, p0, v2}, Lׅ/ae0;->l0(Lׅ/iu1;Landroid/os/Bundle;)I
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p0

    .line 38
    new-instance p1, Ljava/lang/RuntimeException;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_0
    sget-object p1, Lׅ/ju1;->В:Ljava/util/Map;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Landroid/content/ComponentName;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v3, Lׅ/ju1;->В:Ljava/util/Map;

    .line 58
    .line 59
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    check-cast v4, Lׅ/iu1;

    .line 64
    .line 65
    if-nez v4, :cond_1

    .line 66
    .line 67
    new-instance v4, Lׅ/iu1;

    .line 68
    .line 69
    invoke-direct {v4, p0}, Lׅ/iu1;-><init>(Lׅ/bu1;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-static {}, Lׅ/cu1;->х()I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    const/16 v2, 0xe

    .line 80
    .line 81
    if-ge p0, v2, :cond_2

    .line 82
    .line 83
    invoke-static {}, Lׅ/cu1;->х()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    const/16 v2, 0xd

    .line 88
    .line 89
    if-ne p0, v2, :cond_3

    .line 90
    .line 91
    sget p0, Lׅ/cu1;->A:I

    .line 92
    .line 93
    const/4 v2, 0x4

    .line 94
    if-lt p0, v2, :cond_3

    .line 95
    .line 96
    :cond_2
    :try_start_1
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    new-instance v2, Landroid/os/Bundle;

    .line 101
    .line 102
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v1, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-virtual {v2, v0, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 110
    .line 111
    .line 112
    check-cast p0, Lׅ/ae0;

    .line 113
    .line 114
    invoke-virtual {p0, v4, v2}, Lׅ/ae0;->l0(Lׅ/iu1;Landroid/os/Bundle;)I
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 115
    .line 116
    .line 117
    :cond_3
    iget-object p0, v4, Lׅ/iu1;->х:Ljava/util/HashSet;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/util/HashSet;->clear()V

    .line 120
    .line 121
    .line 122
    invoke-static {v4}, Lׅ/ju1;->В(Lׅ/iu1;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :catch_1
    move-exception p0

    .line 127
    new-instance p1, Ljava/lang/RuntimeException;

    .line 128
    .line 129
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    throw p1
.end method

.method public static Х(Landroid/os/IBinder;Ljava/lang/String;)V
    .locals 8

    .line 1
    sget-object v0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_7

    .line 6
    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    if-nez p0, :cond_4

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    sput-object p0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 12
    .line 13
    sput-object p0, Lׅ/cu1;->B:Lׅ/ce0;

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    sput p1, Lׅ/cu1;->А:I

    .line 17
    .line 18
    sget-object v2, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 19
    .line 20
    monitor-enter v2

    .line 21
    :try_start_0
    sget-object p1, Lׅ/cu1;->K:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v3, 0x0

    .line 28
    :goto_0
    if-ge v3, v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    check-cast v4, Lׅ/zt1;

    .line 37
    .line 38
    iget-object v5, v4, Lׅ/zt1;->B:Landroid/os/Handler;

    .line 39
    .line 40
    const/16 v6, 0x13

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    iget-object v4, v4, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v4, Lׅ/i11;

    .line 47
    .line 48
    new-instance v7, Lׅ/pi1;

    .line 49
    .line 50
    invoke-direct {v7, v6, v4}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    if-ne v5, v7, :cond_2

    .line 68
    .line 69
    iget-object v4, v4, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v4, Lׅ/i11;

    .line 72
    .line 73
    iget-object v4, v4, Lׅ/i11;->В:Lׅ/j11;

    .line 74
    .line 75
    invoke-virtual {v4}, Lׅ/j11;->А()V

    .line 76
    .line 77
    .line 78
    iput-object p0, v4, Lׅ/j11;->H:Lׅ/hd0;

    .line 79
    .line 80
    iput-boolean v1, v4, Lׅ/j11;->Р:Z

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    sget-object v5, Lׅ/cu1;->H:Landroid/os/Handler;

    .line 84
    .line 85
    iget-object v4, v4, Lׅ/zt1;->В:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v4, Lׅ/i11;

    .line 88
    .line 89
    new-instance v7, Lׅ/pi1;

    .line 90
    .line 91
    invoke-direct {v7, v6, v4}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    monitor-exit v2

    .line 99
    return-void

    .line 100
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    throw p0

    .line 102
    :cond_4
    if-eqz v0, :cond_5

    .line 103
    .line 104
    sget-object v2, Lׅ/cu1;->у:Lׅ/wt1;

    .line 105
    .line 106
    invoke-interface {v0, v2, v1}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    .line 107
    .line 108
    .line 109
    :cond_5
    sput-object p0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 110
    .line 111
    sget v0, Lׅ/be0;->A:I

    .line 112
    .line 113
    const-string v0, "moe.shizuku.server.IShizukuService"

    .line 114
    .line 115
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_6

    .line 120
    .line 121
    instance-of v2, v0, Lׅ/ce0;

    .line 122
    .line 123
    if-eqz v2, :cond_6

    .line 124
    .line 125
    check-cast v0, Lׅ/ce0;

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    new-instance v0, Lׅ/ae0;

    .line 129
    .line 130
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 131
    .line 132
    .line 133
    iput-object p0, v0, Lׅ/ae0;->A:Landroid/os/IBinder;

    .line 134
    .line 135
    :goto_2
    sput-object v0, Lׅ/cu1;->B:Lׅ/ce0;

    .line 136
    .line 137
    :try_start_1
    sget-object p0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 138
    .line 139
    sget-object v0, Lׅ/cu1;->у:Lׅ/wt1;

    .line 140
    .line 141
    invoke-interface {p0, v0, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :catchall_1
    const-string p0, "ShizukuApplication"

    .line 146
    .line 147
    const-string v0, "attachApplication"

    .line 148
    .line 149
    invoke-static {p0, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    :goto_3
    const/4 p0, 0x1

    .line 153
    :try_start_2
    sget-object v0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 154
    .line 155
    invoke-static {v0, p1}, Lׅ/cu1;->А(Landroid/os/IBinder;Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_7

    .line 160
    .line 161
    sget-object v0, Lׅ/cu1;->В:Landroid/os/IBinder;

    .line 162
    .line 163
    invoke-static {v0, p1}, Lׅ/cu1;->B(Landroid/os/IBinder;Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-nez p1, :cond_7

    .line 168
    .line 169
    sput-boolean p0, Lׅ/cu1;->X:Z

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :catchall_2
    move-exception p1

    .line 173
    goto :goto_5

    .line 174
    :cond_7
    :goto_4
    const-string p1, "ShizukuApplication"

    .line 175
    .line 176
    const-string v0, "attachApplication"

    .line 177
    .line 178
    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 179
    .line 180
    .line 181
    goto :goto_6

    .line 182
    :goto_5
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    const-string v0, "ShizukuApplication"

    .line 187
    .line 188
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    :goto_6
    sget-boolean p1, Lׅ/cu1;->X:Z

    .line 192
    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    sput-boolean p0, Lׅ/cu1;->x:Z

    .line 196
    .line 197
    invoke-static {}, Lׅ/cu1;->K()V

    .line 198
    .line 199
    .line 200
    :cond_8
    :goto_7
    return-void
.end method

.method public static у(Lׅ/lu1;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/cu1;->К:Ljava/util/ArrayList;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lׅ/cu1;->Н:Ljava/util/ArrayList;

    .line 5
    .line 6
    new-instance v2, Lׅ/rv;

    .line 7
    .line 8
    const/4 v3, 0x4

    .line 9
    invoke-direct {v2, v3, p0}, Lׅ/rv;-><init>(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1, v2}, Lj$/util/Collection$-EL;->removeIf(Ljava/util/Collection;Ljava/util/function/Predicate;)Z

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw p0
.end method

.method public static х()I
    .locals 2

    .line 1
    sget v0, Lׅ/cu1;->А:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    :try_start_0
    invoke-static {}, Lׅ/cu1;->К()Lׅ/ce0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/ae0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/ae0;->G()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, Lׅ/cu1;->А:I
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    return v0

    .line 20
    :catch_0
    return v1

    .line 21
    :catch_1
    move-exception v0

    .line 22
    new-instance v1, Ljava/lang/RuntimeException;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw v1
.end method
