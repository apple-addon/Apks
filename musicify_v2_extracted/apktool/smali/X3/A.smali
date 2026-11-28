.class public final synthetic LX3/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LX3/I;Ljava/lang/Object;J)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LX3/A;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX3/A;->c:Ljava/lang/Object;

    iput-object p2, p0, LX3/A;->d:Ljava/lang/Object;

    iput-wide p3, p0, LX3/A;->b:J

    return-void
.end method

.method public synthetic constructor <init>(Lvg/z;JLjava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LX3/A;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX3/A;->c:Ljava/lang/Object;

    iput-wide p2, p0, LX3/A;->b:J

    iput-object p4, p0, LX3/A;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LX3/A;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-wide v1, p0, LX3/A;->b:J

    .line 4
    .line 5
    iget-object v3, p0, LX3/A;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LX3/A;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lvg/z;

    .line 13
    .line 14
    iget-object p0, v3, Lvg/z;->h:Lvg/u;

    .line 15
    .line 16
    iget-object v3, p0, Lvg/u;->n:Lvg/D;

    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    iget-object v3, v3, Lvg/D;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p0, p0, Lvg/u;->i:Lxg/f;

    .line 30
    .line 31
    iget-object p0, p0, Lxg/f;->b:Lxg/d;

    .line 32
    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface {p0, v1, v2, v0}, Lxg/d;->e(JLjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :pswitch_0
    check-cast v3, LX3/I;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget p0, LC3/d0;->a:I

    .line 45
    .line 46
    iget-object p0, v3, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 47
    .line 48
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 49
    .line 50
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 51
    .line 52
    invoke-interface {v3, v1, v2, v0}, LJ3/a;->s(JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->T:Landroid/view/Surface;

    .line 56
    .line 57
    if-ne v1, v0, :cond_1

    .line 58
    .line 59
    new-instance v0, LF9/b;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-direct {v0, v1}, LF9/b;-><init>(I)V

    .line 63
    .line 64
    .line 65
    const/16 v1, 0x1a

    .line 66
    .line 67
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 68
    .line 69
    invoke-virtual {p0, v1, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
