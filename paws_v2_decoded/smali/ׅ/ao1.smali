.class public final Lׅ/ao1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final А:Lׅ/zm0;


# instance fields
.field public final B:Landroid/content/Context;

.field public final В:Lׅ/ug2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "SessionManager"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/ao1;->А:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lׅ/ug2;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ao1;->В:Lׅ/ug2;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ao1;->B:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final A()Lׅ/zn1;
    .locals 6

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    :try_start_0
    iget-object v1, p0, Lׅ/ao1;->В:Lׅ/ug2;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v0, v2}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2}, Lׅ/ey0;->l0(Landroid/os/IBinder;)Lׅ/td0;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lׅ/ey0;->m0(Lׅ/td0;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lׅ/zn1;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-object v1

    .line 33
    :catch_0
    move-exception v1

    .line 34
    const-class v2, Lׅ/ug2;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v3, 0x2

    .line 41
    new-array v3, v3, [Ljava/lang/Object;

    .line 42
    .line 43
    const-string v4, "getWrappedCurrentSession"

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    aput-object v4, v3, v5

    .line 47
    .line 48
    aput-object v2, v3, v0

    .line 49
    .line 50
    const-string v0, "Unable to call %s on %s."

    .line 51
    .line 52
    sget-object v2, Lׅ/ao1;->А:Lׅ/zm0;

    .line 53
    .line 54
    invoke-virtual {v2, v1, v0, v3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    return-object v0
.end method

.method public final B(Z)V
    .locals 6

    .line 1
    sget-object v0, Lׅ/ao1;->А:Lׅ/zm0;

    .line 2
    .line 3
    invoke-static {}, Lׅ/vp0;->x()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    :try_start_0
    const-string v3, "End session for %s"

    .line 9
    .line 10
    iget-object v4, p0, Lׅ/ao1;->B:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    new-array v5, v2, [Ljava/lang/Object;

    .line 17
    .line 18
    aput-object v4, v5, v1

    .line 19
    .line 20
    iget-object v4, v0, Lׅ/zm0;->В:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v3, v5}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    iget-object v3, p0, Lׅ/ao1;->В:Lׅ/ug2;

    .line 30
    .line 31
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    sget v5, Lׅ/wi2;->В:I

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x6

    .line 44
    invoke-virtual {v3, p1, v4}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catch_0
    move-exception p1

    .line 49
    const-class v3, Lׅ/ug2;

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const/4 v4, 0x2

    .line 56
    new-array v4, v4, [Ljava/lang/Object;

    .line 57
    .line 58
    const-string v5, "endCurrentSession"

    .line 59
    .line 60
    aput-object v5, v4, v1

    .line 61
    .line 62
    aput-object v3, v4, v2

    .line 63
    .line 64
    const-string v1, "Unable to call %s on %s."

    .line 65
    .line 66
    invoke-virtual {v0, p1, v1, v4}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final А()Lׅ/rj;
    .locals 2

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/ao1;->A()Lׅ/zn1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    instance-of v1, v0, Lׅ/rj;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lׅ/rj;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method

.method public final В(Lׅ/bo1;Ljava/lang/Class;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lׅ/vp0;->x()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    :try_start_0
    iget-object v1, p0, Lׅ/ao1;->В:Lׅ/ug2;

    .line 8
    .line 9
    new-instance v2, Lׅ/vh2;

    .line 10
    .line 11
    invoke-direct {v2, p1, p2}, Lׅ/vh2;-><init>(Lׅ/bo1;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1, v2}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0, p1}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p1

    .line 26
    const-class p2, Lׅ/ug2;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    new-array v0, v0, [Ljava/lang/Object;

    .line 33
    .line 34
    const-string v1, "addSessionManagerListener"

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    aput-object v1, v0, v2

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    aput-object p2, v0, v1

    .line 41
    .line 42
    const-string p2, "Unable to call %s on %s."

    .line 43
    .line 44
    sget-object v1, Lׅ/ao1;->А:Lׅ/zm0;

    .line 45
    .line 46
    invoke-virtual {v1, p1, p2, v0}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 51
    .line 52
    const-string p2, "SessionManagerListener can\'t be null"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public final х(Lׅ/z4;)V
    .locals 4

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lׅ/zn1;

    .line 5
    .line 6
    invoke-static {}, Lׅ/vp0;->x()V

    .line 7
    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_0
    iget-object v1, p0, Lׅ/ao1;->В:Lׅ/ug2;

    .line 13
    .line 14
    new-instance v2, Lׅ/vh2;

    .line 15
    .line 16
    invoke-direct {v2, p1, v0}, Lׅ/vh2;-><init>(Lׅ/bo1;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, v2}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    invoke-virtual {v1, v0, p1}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception p1

    .line 32
    const-class v0, Lׅ/ug2;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v1, 0x2

    .line 39
    new-array v1, v1, [Ljava/lang/Object;

    .line 40
    .line 41
    const-string v2, "removeSessionManagerListener"

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    aput-object v2, v1, v3

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    aput-object v0, v1, v2

    .line 48
    .line 49
    const-string v0, "Unable to call %s on %s."

    .line 50
    .line 51
    sget-object v2, Lׅ/ao1;->А:Lׅ/zm0;

    .line 52
    .line 53
    invoke-virtual {v2, p1, v0, v1}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
