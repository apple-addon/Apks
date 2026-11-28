.class public final Lcom/apple/android/music/player/fragment/d;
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
    iput p2, p0, Lcom/apple/android/music/player/fragment/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/d;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/d;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/player/fragment/d;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    check-cast v0, Lee/r;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lee/r;->i(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/player/fragment/e;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget p0, Lcom/apple/android/music/player/fragment/e;->k0:I

    .line 24
    .line 25
    iget-boolean p0, v0, Lcom/apple/android/music/player/fragment/e;->h0:Z

    .line 26
    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/e;->W1()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    iput-boolean p0, v0, Lcom/apple/android/music/player/fragment/e;->h0:Z

    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
