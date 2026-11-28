.class public final synthetic LJ3/p;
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
    iput p2, p0, LJ3/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ3/p;->b:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LJ3/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ3/p;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/replay/ReplayFragment;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->e1()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, LJ3/p;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LJ3/K;

    .line 17
    .line 18
    invoke-virtual {p0}, LJ3/K;->D()LJ3/b$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, LJ3/w;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LJ3/w;-><init>(LJ3/b$a;)V

    .line 25
    .line 26
    .line 27
    const/16 v2, 0x404

    .line 28
    .line 29
    invoke-virtual {p0, v0, v2, v1}, LJ3/K;->I(LJ3/b$a;ILC3/w$a;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LJ3/K;->f:LC3/w;

    .line 33
    .line 34
    invoke-virtual {p0}, LC3/w;->d()V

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
