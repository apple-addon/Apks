.class public abstract Lׅ/er0;
.super Landroid/app/Service;
.source "_"


# static fields
.field public static final P:Z


# instance fields
.field public final A:Lׅ/yf0;

.field public B:Lׅ/s11;

.field public final H:Lׅ/x8;

.field public K:Lׅ/sq0;

.field public final X:Lׅ/sq0;

.field public final x:Ljava/util/ArrayList;

.field public final y:Lׅ/k9;

.field public Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "MBServiceCompat"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lׅ/er0;->P:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 9

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/yf0;

    .line 5
    .line 6
    const/16 v1, 0x9

    .line 7
    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/er0;->A:Lׅ/yf0;

    .line 12
    .line 13
    new-instance v2, Lׅ/sq0;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const-string v4, "android.media.session.MediaController"

    .line 18
    .line 19
    const/4 v5, -0x1

    .line 20
    const/4 v6, -0x1

    .line 21
    move-object v3, p0

    .line 22
    invoke-direct/range {v2 .. v8}, Lׅ/sq0;-><init>(Lׅ/er0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/yf0;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, v3, Lׅ/er0;->X:Lׅ/sq0;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, v3, Lׅ/er0;->x:Ljava/util/ArrayList;

    .line 33
    .line 34
    new-instance v0, Lׅ/k9;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v0, v1}, Lׅ/lv1;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, v3, Lׅ/er0;->y:Lׅ/k9;

    .line 41
    .line 42
    new-instance v0, Lׅ/x8;

    .line 43
    .line 44
    invoke-direct {v0}, Lׅ/x8;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v3, v0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 48
    .line 49
    iput-object v0, v3, Lׅ/er0;->H:Lׅ/x8;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Lׅ/sq0;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    new-instance v0, Lׅ/rq0;

    .line 2
    .line 3
    move-object v4, p1

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v5, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lׅ/rq0;-><init>(Lׅ/er0;Ljava/lang/String;Lׅ/sq0;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    iput-object v3, v1, Lׅ/er0;->K:Lׅ/sq0;

    .line 12
    .line 13
    if-nez v5, :cond_0

    .line 14
    .line 15
    move-object p1, v1

    .line 16
    check-cast p1, Lcom/auris/audioplayer/data/external/BrowserService;

    .line 17
    .line 18
    sget-object p2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-virtual {p1, v2, v0}, Lcom/auris/audioplayer/data/external/BrowserService;->А(Ljava/lang/String;Lׅ/ar0;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, v2, v0}, Lׅ/er0;->А(Ljava/lang/String;Lׅ/ar0;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    const/4 p1, 0x0

    .line 28
    iput-object p1, v1, Lׅ/er0;->K:Lׅ/sq0;

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/ar0;->B()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    new-instance p2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    const-string p3, "onLoadChildren must call detach() or sendResult() before returning for package="

    .line 42
    .line 43
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p3, v3, Lׅ/sq0;->В:Ljava/lang/String;

    .line 47
    .line 48
    const-string v0, " id="

    .line 49
    .line 50
    invoke-static {p2, p3, v0, v2}, Lׅ/fw1;->Р(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public abstract B(Ljava/lang/String;Landroid/os/Bundle;)Lׅ/i7;
.end method

.method public final dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/uq0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/service/media/MediaBrowserService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public onCreate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1c

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    new-instance v0, Lׅ/zq0;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lׅ/zq0;-><init>(Lׅ/er0;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v1, 0x1a

    .line 19
    .line 20
    if-lt v0, v1, :cond_1

    .line 21
    .line 22
    new-instance v0, Lׅ/yq0;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lׅ/yq0;-><init>(Lׅ/er0;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/16 v1, 0x17

    .line 31
    .line 32
    if-lt v0, v1, :cond_2

    .line 33
    .line 34
    new-instance v0, Lׅ/wq0;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lׅ/wq0;-><init>(Lׅ/er0;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    new-instance v0, Lׅ/s11;

    .line 43
    .line 44
    invoke-direct {v0, p0}, Lׅ/s11;-><init>(Lׅ/er0;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 48
    .line 49
    :goto_0
    iget-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 50
    .line 51
    invoke-virtual {v0}, Lׅ/s11;->c()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/er0;->H:Lׅ/x8;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lׅ/x8;->B:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public abstract А(Ljava/lang/String;Lׅ/ar0;)V
.end method

.method public final В(Ljava/lang/String;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/er0;->B:Lׅ/s11;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/uq0;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Landroid/service/media/MediaBrowserService;->notifyChildrenChanged(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lׅ/s11;->y:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v1, Lׅ/er0;

    .line 15
    .line 16
    iget-object v1, v1, Lׅ/er0;->H:Lׅ/x8;

    .line 17
    .line 18
    new-instance v2, Lׅ/kk2;

    .line 19
    .line 20
    const/16 v3, 0xe

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-direct {v2, v0, p1, v3, v4}, Lׅ/kk2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v0, "parentId cannot be null in notifyChildrenChanged"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method
