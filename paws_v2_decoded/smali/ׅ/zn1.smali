.class public abstract Lׅ/zn1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/zm0;


# instance fields
.field public final В:Lׅ/qg2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "Session"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/zn1;->B:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/sh2;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/sh2;-><init>(Lׅ/zn1;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    invoke-static {p1}, Lׅ/ke2;->B(Landroid/content/Context;)Lׅ/bf2;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, p2, p3, v0}, Lׅ/bf2;->r0(Ljava/lang/String;Ljava/lang/String;Lׅ/sh2;)Lׅ/qg2;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lׅ/nu0; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :catch_1
    move-exception p1

    .line 21
    :goto_0
    sget-object p2, Lׅ/ke2;->В:Lׅ/zm0;

    .line 22
    .line 23
    const-class p3, Lׅ/bf2;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [Ljava/lang/Object;

    .line 31
    .line 32
    const-string v1, "newSessionImpl"

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    aput-object v1, v0, v2

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    aput-object p3, v0, v1

    .line 39
    .line 40
    const-string p3, "Unable to call %s on %s."

    .line 41
    .line 42
    invoke-virtual {p2, p1, p3, v0}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    :goto_1
    iput-object p1, p0, Lׅ/zn1;->В:Lׅ/qg2;

    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public final A()Lׅ/td0;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/zn1;->В:Lׅ/qg2;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    :try_start_0
    check-cast v1, Lׅ/hg2;

    .line 8
    .line 9
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v1, v2, v3}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v3}, Lׅ/ey0;->l0(Landroid/os/IBinder;)Lׅ/td0;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-object v3

    .line 29
    :catch_0
    move-exception v1

    .line 30
    const-class v3, Lׅ/qg2;

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x2

    .line 37
    new-array v4, v4, [Ljava/lang/Object;

    .line 38
    .line 39
    const-string v5, "getWrappedObject"

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    aput-object v5, v4, v6

    .line 43
    .line 44
    aput-object v3, v4, v2

    .line 45
    .line 46
    const-string v2, "Unable to call %s on %s."

    .line 47
    .line 48
    sget-object v3, Lׅ/zn1;->B:Lׅ/zm0;

    .line 49
    .line 50
    invoke-virtual {v3, v1, v2, v4}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-object v0
.end method

.method public final B(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/zn1;->В:Lׅ/qg2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    check-cast v0, Lׅ/hg2;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0xd

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1}, Lׅ/kc2;->G(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p1

    .line 22
    const-class v0, Lׅ/qg2;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x2

    .line 29
    new-array v1, v1, [Ljava/lang/Object;

    .line 30
    .line 31
    const-string v2, "notifySessionEnded"

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    aput-object v2, v1, v3

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    aput-object v0, v1, v2

    .line 38
    .line 39
    const-string v0, "Unable to call %s on %s."

    .line 40
    .line 41
    sget-object v2, Lׅ/zn1;->B:Lׅ/zm0;

    .line 42
    .line 43
    invoke-virtual {v2, p1, v0, v1}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final А()I
    .locals 5

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lׅ/zn1;->В:Lׅ/qg2;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    :try_start_0
    move-object v2, v1

    .line 10
    check-cast v2, Lׅ/hg2;

    .line 11
    .line 12
    invoke-virtual {v2}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const/16 v4, 0x11

    .line 17
    .line 18
    invoke-virtual {v2, v4, v3}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/os/Parcel;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 27
    .line 28
    .line 29
    const v2, 0xc952160

    .line 30
    .line 31
    .line 32
    if-lt v3, v2, :cond_0

    .line 33
    .line 34
    check-cast v1, Lׅ/hg2;

    .line 35
    .line 36
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/16 v3, 0x12

    .line 41
    .line 42
    invoke-virtual {v1, v3, v2}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    return v2

    .line 54
    :catch_0
    move-exception v1

    .line 55
    const-class v2, Lׅ/qg2;

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const/4 v3, 0x2

    .line 62
    new-array v3, v3, [Ljava/lang/Object;

    .line 63
    .line 64
    const-string v4, "getSessionStartType"

    .line 65
    .line 66
    aput-object v4, v3, v0

    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    aput-object v2, v3, v4

    .line 70
    .line 71
    const-string v2, "Unable to call %s on %s."

    .line 72
    .line 73
    sget-object v4, Lׅ/zn1;->B:Lׅ/zm0;

    .line 74
    .line 75
    invoke-virtual {v4, v1, v2, v3}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    return v0
.end method

.method public final В()Z
    .locals 6

    .line 1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lׅ/zn1;->В:Lׅ/qg2;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    :try_start_0
    check-cast v1, Lׅ/hg2;

    .line 11
    .line 12
    invoke-virtual {v1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const/4 v4, 0x5

    .line 17
    invoke-virtual {v1, v4, v3}, Lׅ/kc2;->e(ILandroid/os/Parcel;)Landroid/os/Parcel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v3, Lׅ/wi2;->В:I

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x0

    .line 32
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return v3

    .line 36
    :catch_0
    move-exception v1

    .line 37
    const-class v3, Lׅ/qg2;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x2

    .line 44
    new-array v4, v4, [Ljava/lang/Object;

    .line 45
    .line 46
    const-string v5, "isConnected"

    .line 47
    .line 48
    aput-object v5, v4, v0

    .line 49
    .line 50
    aput-object v3, v4, v2

    .line 51
    .line 52
    const-string v2, "Unable to call %s on %s."

    .line 53
    .line 54
    sget-object v3, Lׅ/zn1;->B:Lׅ/zm0;

    .line 55
    .line 56
    invoke-virtual {v3, v1, v2, v4}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    return v0
.end method
