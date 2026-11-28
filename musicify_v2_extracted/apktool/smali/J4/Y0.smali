.class public final synthetic LJ4/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/Y0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/Y0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/Y0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/Y0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LX3/J$a;

    .line 9
    .line 10
    invoke-interface {p0}, LX3/J$a;->d()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, LJ4/Y0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LJ4/e1;

    .line 17
    .line 18
    iget-object v0, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LJ4/e1;->d:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, LJ4/e1;->o:LJ4/e1$d;

    .line 29
    .line 30
    :cond_0
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 31
    .line 32
    iget-object p0, p0, LJ4/z1;->f:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
