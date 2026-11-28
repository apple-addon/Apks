.class public final Landroidx/car/app/utils/RemoteUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/car/app/utils/RemoteUtils$b;,
        Landroidx/car/app/utils/RemoteUtils$SurfaceCallbackStub;,
        Landroidx/car/app/utils/RemoteUtils$a;
    }
.end annotation


# direct methods
.method public static a()Landroidx/car/app/IOnDoneCallback;
    .locals 2

    .line 1
    new-instance v0, Landroidx/car/app/utils/RemoteUtils$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/car/app/utils/RemoteUtils$1;-><init>(Landroidx/car/app/r;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static b(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V
    .locals 1

    .line 1
    new-instance v0, LJ4/Z1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LJ4/Z1;-><init>(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Landroidx/car/app/utils/j;->b(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static c(Landroidx/lifecycle/u;Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V
    .locals 1

    .line 1
    new-instance v0, Landroidx/car/app/utils/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/car/app/utils/a;-><init>(Landroidx/lifecycle/u;Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Landroidx/car/app/utils/j;->b(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static d(Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroidx/car/app/utils/RemoteUtils$b<",
            "*>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "CarApp"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Landroidx/car/app/utils/RemoteUtils$b;->call()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_2

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catch_0
    move-exception p1

    .line 12
    :try_start_1
    new-instance v0, Landroidx/car/app/q;

    .line 13
    .line 14
    const-string v1, "Remote "

    .line 15
    .line 16
    const-string v2, " call failed"

    .line 17
    .line 18
    invoke-static {v1, p0, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :catch_1
    move-exception p0

    .line 27
    throw p0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 28
    :catch_2
    return-void
.end method

.method public static e(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, " onFailure"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LJ4/T2;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2}, LJ4/T2;-><init>(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Landroidx/car/app/utils/RemoteUtils;->d(Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$b;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static f(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    const-string v0, " onSuccess"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LOd/l;

    .line 8
    .line 9
    invoke-direct {v1, p0, p2, p1}, LOd/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Landroidx/car/app/utils/RemoteUtils;->d(Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$b;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
