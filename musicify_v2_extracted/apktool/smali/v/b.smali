.class public final Lv/b;
.super Landroidx/lifecycle/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv/b$c;,
        Lv/b$b;,
        Lv/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/lifecycle/H<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:Landroid/net/Uri;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lv/b$c;

.field public final c:Lv/b$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/net/Uri$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "content"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "androidx.car.app.connection"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lv/b;->d:Landroid/net/Uri;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/H;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, Lv/b$c;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p0, p1}, Lv/b$c;-><init>(Lv/b;Landroid/content/ContentResolver;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lv/b;->b:Lv/b$c;

    .line 16
    .line 17
    new-instance p1, Lv/b$b;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lv/b$b;-><init>(Lv/b;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lv/b;->c:Lv/b$b;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final onActive()V
    .locals 9

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "androidx.car.app.connection.action.CAR_CONNECTION_UPDATED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v2, 0x21

    .line 11
    .line 12
    iget-object v3, p0, Lv/b;->c:Lv/b$b;

    .line 13
    .line 14
    iget-object v4, p0, Lv/b;->a:Landroid/content/Context;

    .line 15
    .line 16
    if-lt v1, v2, :cond_0

    .line 17
    .line 18
    invoke-static {v4, v3, v0}, Lv/b$a;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v4, v3, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    :goto_0
    const-string v0, "CarConnectionState"

    .line 26
    .line 27
    filled-new-array {v0}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    iget-object v1, p0, Lv/b;->b:Lv/b$c;

    .line 34
    .line 35
    const/16 v2, 0x2a

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    sget-object v4, Lv/b;->d:Landroid/net/Uri;

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-virtual/range {v1 .. v8}, Landroid/content/AsyncQueryHandler;->startQuery(ILjava/lang/Object;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final onInactive()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/b;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lv/b;->c:Lv/b$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lv/b;->b:Lv/b$c;

    .line 9
    .line 10
    const/16 v0, 0x2a

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/AsyncQueryHandler;->cancelOperation(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
