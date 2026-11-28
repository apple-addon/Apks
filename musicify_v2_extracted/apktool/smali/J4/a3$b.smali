.class public final LJ4/a3$b;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/a3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:LJ4/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ4/k<",
            "LK4/B$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Looper;LJ4/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Looper;",
            "LJ4/k<",
            "LK4/B$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJ4/a3$b;->a:LJ4/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 1

    .line 1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ4/q2$e;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3$b;->a:LJ4/k;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, LJ4/q2$d;->B()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, LJ4/k;->o(LJ4/q2$e;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
