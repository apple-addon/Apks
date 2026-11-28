.class public final LK4/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK4/g$j;

.field public final synthetic b:LK4/g$i;


# direct methods
.method public constructor <init>(LK4/g$i;LK4/g$j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK4/t;->b:LK4/g$i;

    .line 5
    .line 6
    iput-object p2, p0, LK4/t;->a:LK4/g$j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LK4/t;->a:LK4/g$j;

    .line 2
    .line 3
    iget-object v0, v0, LK4/g$j;->a:Landroid/os/Messenger;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LK4/t;->b:LK4/g$i;

    .line 10
    .line 11
    iget-object p0, p0, LK4/g$i;->a:LK4/g;

    .line 12
    .line 13
    iget-object p0, p0, LK4/g;->e:LF/a;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LK4/g$c;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-interface {v0, p0, v1}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
