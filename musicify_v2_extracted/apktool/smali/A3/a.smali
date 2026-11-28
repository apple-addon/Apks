.class public final synthetic LA3/a;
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
    iput p2, p0, LA3/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LA3/a;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LA3/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LA3/a;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ljb/j;

    .line 9
    .line 10
    iget-object p0, v0, Ljb/j;->b:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BagInMemoryStore;->clear()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast v0, Lcom/google/android/exoplayer2/source/hls/HlsSampleStreamWrapper$Callback;

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/google/android/exoplayer2/source/hls/HlsSampleStreamWrapper$Callback;->onPrepared()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 23
    .line 24
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    .line 26
    check-cast v0, Loi/l;

    .line 27
    .line 28
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_2
    check-cast v0, LX3/e$a;

    .line 33
    .line 34
    iget-object p0, v0, LX3/e$a;->b:LX3/e;

    .line 35
    .line 36
    iget-object p0, p0, LX3/e;->h:LX3/J$a;

    .line 37
    .line 38
    invoke-interface {p0}, LX3/J$a;->a()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_3
    check-cast v0, LJ4/a3;

    .line 43
    .line 44
    iget-object p0, v0, LJ4/a3;->f:LJ4/G2;

    .line 45
    .line 46
    iget-object p0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 47
    .line 48
    new-instance v1, LA3/b;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v1, v0, v2}, LA3/b;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_4
    check-cast v0, LA3/c;

    .line 59
    .line 60
    iget-object p0, v0, LA3/c;->a:Landroid/content/Context;

    .line 61
    .line 62
    iget-object v0, v0, LA3/c;->b:LA3/c$a;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
