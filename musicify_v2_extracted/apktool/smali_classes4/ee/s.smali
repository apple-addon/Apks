.class public final Lee/s;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lge/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MediaSessionUtils"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lee/s;->a:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public static a(Lde/L;)Ljava/util/List;
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p0}, Lde/L;->e()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    const-class p0, Lde/L;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "getNotificationActions"

    .line 13
    .line 14
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget-object v0, Lee/s;->a:Lge/b;

    .line 19
    .line 20
    const-string v1, "Unable to call %s on %s."

    .line 21
    .line 22
    invoke-virtual {v0, v1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method
