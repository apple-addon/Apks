.class public final Lt6/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lt6/b;

.field public final synthetic b:Lt6/a;


# direct methods
.method public constructor <init>(Lt6/a;Lt6/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt6/a$a;->b:Lt6/a;

    .line 5
    .line 6
    iput-object p2, p0, Lt6/a$a;->a:Lt6/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    const-string p1, "InstallReferrerClient"

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    sget p1, LTd/a$a;->f:I

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string p1, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"

    .line 14
    .line 15
    invoke-interface {p2, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    instance-of v1, p1, LTd/a;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    check-cast p1, LTd/a;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    new-instance p1, LTd/a$a$a;

    .line 27
    .line 28
    invoke-direct {p1, p2}, LDd/a;-><init>(Landroid/os/IBinder;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object p2, p0, Lt6/a$a;->b:Lt6/a;

    .line 32
    .line 33
    iput-object p1, p2, Lt6/a;->d:LTd/a;

    .line 34
    .line 35
    iput v0, p2, Lt6/a;->b:I

    .line 36
    .line 37
    iget-object p0, p0, Lt6/a$a;->a:Lt6/b;

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-interface {p0, p1}, Lt6/b;->u(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    const/4 p1, 0x5

    .line 2
    const-string v0, "InstallReferrerClient"

    .line 3
    .line 4
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lt6/a$a;->b:Lt6/a;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p1, Lt6/a;->d:LTd/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput v0, p1, Lt6/a;->b:I

    .line 14
    .line 15
    iget-object p0, p0, Lt6/a$a;->a:Lt6/b;

    .line 16
    .line 17
    invoke-interface {p0}, Lt6/b;->A()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
