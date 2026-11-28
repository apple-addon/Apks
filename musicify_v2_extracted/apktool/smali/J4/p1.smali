.class public final synthetic LJ4/p1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:LJ4/o1$b;


# direct methods
.method public synthetic constructor <init>(LJ4/o1$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/p1;->a:LJ4/o1$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/p1;->a:LJ4/o1$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget p1, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LJ4/o1$b;->e:LJ4/o1;

    .line 12
    .line 13
    iget-object p1, p0, LJ4/o1;->n:LJ4/o1$d;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1, p1}, LJ4/o1;->i(ZLJ4/o1$d;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return v0
.end method
