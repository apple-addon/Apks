.class public final synthetic LI3/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LI3/n0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/n0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI3/n0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LI3/n0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI3/n0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lqg/a;

    .line 9
    .line 10
    iget v1, v0, Lqg/a;->c:I

    .line 11
    .line 12
    invoke-static {v1}, Landroid/os/Process;->setThreadPriority(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lqg/a;->d:Landroid/os/StrictMode$ThreadPolicy;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p0, p0, LI3/n0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    iget-object v0, p0, LI3/n0;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Landroidx/media3/exoplayer/h$a;

    .line 33
    .line 34
    iget-object v0, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 35
    .line 36
    iget-object v0, v0, Landroidx/media3/exoplayer/h;->h:LJ3/a;

    .line 37
    .line 38
    iget-object p0, p0, LI3/n0;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Landroid/util/Pair;

    .line 41
    .line 42
    iget-object v1, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object p0, p0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, LR3/v$b;

    .line 53
    .line 54
    invoke-interface {v0, v1, p0}, Landroidx/media3/exoplayer/drm/j;->onDrmKeysRestored(ILR3/v$b;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
