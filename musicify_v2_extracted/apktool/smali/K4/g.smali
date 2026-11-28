.class public abstract LK4/g;
.super Landroid/app/Service;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/g$i;,
        LK4/g$c;,
        LK4/g$k;,
        LK4/g$f;,
        LK4/g$e;,
        LK4/g$d;,
        LK4/g$g;,
        LK4/g$j;,
        LK4/g$b;,
        LK4/g$h;
    }
.end annotation


# instance fields
.field public a:LK4/g$f;

.field public final b:LK4/g$i;

.field public final c:LK4/g$c;

.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LK4/g$c;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Landroid/os/IBinder;",
            "LK4/g$c;",
            ">;"
        }
    .end annotation
.end field

.field public f:LK4/g$c;

.field public final g:LK4/g$k;

.field public h:LK4/A$h;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK4/g$i;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LK4/g$i;-><init>(LK4/g;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK4/g;->b:LK4/g$i;

    .line 10
    .line 11
    new-instance v1, LK4/g$c;

    .line 12
    .line 13
    const/4 v4, -0x1

    .line 14
    const/4 v5, -0x1

    .line 15
    const-string v3, "android.media.session.MediaController"

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v2, p0

    .line 19
    invoke-direct/range {v1 .. v6}, LK4/g$c;-><init>(LK4/g;Ljava/lang/String;IILK4/g$j;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, v2, LK4/g;->c:LK4/g$c;

    .line 23
    .line 24
    new-instance p0, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p0, v2, LK4/g;->d:Ljava/util/ArrayList;

    .line 30
    .line 31
    new-instance p0, LF/a;

    .line 32
    .line 33
    invoke-direct {p0}, LF/a;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p0, v2, LK4/g;->e:LF/a;

    .line 37
    .line 38
    new-instance p0, LK4/g$k;

    .line 39
    .line 40
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, LK4/g$k;->a:LK4/g;

    .line 51
    .line 52
    iput-object p0, v2, LK4/g;->g:LK4/g$k;

    .line 53
    .line 54
    return-void
.end method

.method public static a(Ljava/util/List;Landroid/os/Bundle;)Ljava/util/List;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_1
    const-string v0, "android.media.browse.extra.PAGE"

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-string v2, "android.media.browse.extra.PAGE_SIZE"

    .line 16
    .line 17
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    if-ne p1, v1, :cond_2

    .line 24
    .line 25
    :goto_0
    return-object p0

    .line 26
    :cond_2
    mul-int v1, p1, v0

    .line 27
    .line 28
    add-int v2, v1, p1

    .line 29
    .line 30
    if-ltz v0, :cond_5

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    if-lt p1, v0, :cond_5

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-lt v1, p1, :cond_3

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-le v2, p1, :cond_4

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    :cond_4
    invoke-interface {p0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_5
    :goto_1
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 58
    .line 59
    return-object p0
.end method


# virtual methods
.method public b(Ljava/lang/String;Landroid/os/Bundle;LK4/j;)V
    .locals 0

    .line 1
    invoke-virtual {p3}, LK4/g$g;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract c(Ljava/lang/String;ILandroid/os/Bundle;)LK4/g$b;
.end method

.method public abstract d(Ljava/lang/String;LK4/g$g;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "Ljava/util/List<",
            "LK4/d$h;",
            ">;>;)V"
        }
    .end annotation
.end method

.method public final dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public e(Ljava/lang/String;LK4/g$g;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "Ljava/util/List<",
            "LK4/d$h;",
            ">;>;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 p3, 0x1

    .line 2
    iput p3, p2, LK4/g$g;->e:I

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, LK4/g;->d(Ljava/lang/String;LK4/g$g;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public f(Ljava/lang/String;LK4/g$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "LK4/d$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 p0, 0x2

    .line 2
    iput p0, p2, LK4/g$g;->e:I

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-virtual {p2, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g(Ljava/lang/String;Landroid/os/Bundle;LK4/i;)V
    .locals 0

    .line 1
    const/4 p0, 0x4

    .line 2
    iput p0, p3, LK4/g$g;->e:I

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-virtual {p3, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public h(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final j(Ljava/lang/String;LK4/g$c;Landroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    new-instance v0, LK4/g$a;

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
    move-object v6, p4

    .line 9
    invoke-direct/range {v0 .. v6}, LK4/g$a;-><init>(LK4/g;Ljava/lang/String;LK4/g$c;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    iput-object v3, v1, LK4/g;->f:LK4/g$c;

    .line 13
    .line 14
    if-nez v5, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1, v2, v0}, LK4/g;->d(Ljava/lang/String;LK4/g$g;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v1, v2, v0, v5}, LK4/g;->e(Ljava/lang/String;LK4/g$g;Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    const/4 p0, 0x0

    .line 24
    iput-object p0, v1, LK4/g;->f:LK4/g$c;

    .line 25
    .line 26
    invoke-virtual {v0}, LK4/g$g;->b()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    new-instance p1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string p2, "onLoadChildren must call detach() or sendResult() before returning for package="

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p2, v3, LK4/g$c;->a:Ljava/lang/String;

    .line 43
    .line 44
    const-string p3, " id="

    .line 45
    .line 46
    invoke-static {p1, p2, p3, v2}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p0, p0, LK4/g;->a:LK4/g$f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK4/g$d;->b:LK4/g$d$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroid/service/media/MediaBrowserService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final onCreate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK4/g$f;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LK4/g$f;-><init>(LK4/g;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK4/g;->a:LK4/g$f;

    .line 10
    .line 11
    new-instance v1, LK4/g$e$a;

    .line 12
    .line 13
    invoke-direct {v1, v0, p0}, LK4/g$e$a;-><init>(LK4/g$e;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, v0, LK4/g$d;->b:LK4/g$d$a;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/service/media/MediaBrowserService;->onCreate()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LK4/g;->g:LK4/g$k;

    .line 3
    .line 4
    iput-object v0, p0, LK4/g$k;->a:LK4/g;

    .line 5
    .line 6
    return-void
.end method
