.class public final synthetic LJ3/L0;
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
    iput p2, p0, LJ3/L0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ3/L0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ3/L0;->c:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, LJ3/L0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/L0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LR3/F;

    .line 9
    .line 10
    iget-object p0, p0, LJ3/L0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LZ3/F;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LR3/F;->t(LZ3/F;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LJ3/L0;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Landroid/media/metrics/NetworkEvent;

    .line 21
    .line 22
    iget-object p0, p0, LJ3/L0;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LJ3/O0;

    .line 25
    .line 26
    iget-object p0, p0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 27
    .line 28
    invoke-static {p0, v0}, LJ3/v0;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
