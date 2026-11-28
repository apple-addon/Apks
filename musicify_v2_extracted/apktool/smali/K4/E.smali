.class public final LK4/E;
.super Landroid/media/VolumeProvider;
.source "MusicApp"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;IIILjava/lang/String;I)V
    .locals 0

    .line 1
    iput p6, p0, LK4/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK4/E;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3, p4, p5}, Landroid/media/VolumeProvider;-><init>(IIILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAdjustVolume(I)V
    .locals 2

    .line 1
    iget v0, p0, LK4/E;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK4/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lw3/d;

    .line 9
    .line 10
    check-cast p0, LN4/d;

    .line 11
    .line 12
    iget-object v0, p0, LN4/d;->f:LN4/a$c;

    .line 13
    .line 14
    iget-object v0, v0, LN4/a$c;->c:LN4/a;

    .line 15
    .line 16
    new-instance v1, LN4/c;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1}, LN4/c;-><init>(LN4/d;I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, v0, LN4/a;->a:LN4/a$b;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    iget-object p0, p0, LK4/E;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LK4/F;

    .line 30
    .line 31
    check-cast p0, LJ4/f3;

    .line 32
    .line 33
    new-instance v0, LJ4/e3;

    .line 34
    .line 35
    iget-object v1, p0, LJ4/f3;->g:LJ4/n4;

    .line 36
    .line 37
    invoke-direct {v0, p1, v1}, LJ4/e3;-><init>(ILJ4/n4;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LJ4/f3;->f:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-static {p0, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSetVolumeTo(I)V
    .locals 2

    .line 1
    iget v0, p0, LK4/E;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK4/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lw3/d;

    .line 9
    .line 10
    check-cast p0, LN4/d;

    .line 11
    .line 12
    iget-object v0, p0, LN4/d;->f:LN4/a$c;

    .line 13
    .line 14
    iget-object v0, v0, LN4/a$c;->c:LN4/a;

    .line 15
    .line 16
    new-instance v1, LN4/b;

    .line 17
    .line 18
    invoke-direct {v1, p0, p1}, LN4/b;-><init>(LN4/d;I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, v0, LN4/a;->a:LN4/a$b;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    iget-object p0, p0, LK4/E;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LK4/F;

    .line 30
    .line 31
    check-cast p0, LJ4/f3;

    .line 32
    .line 33
    new-instance v0, LJ4/d3;

    .line 34
    .line 35
    iget-object v1, p0, LJ4/f3;->g:LJ4/n4;

    .line 36
    .line 37
    invoke-direct {v0, p1, v1}, LJ4/d3;-><init>(ILJ4/n4;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LJ4/f3;->f:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-static {p0, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
