.class public final synthetic La7/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, La7/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La7/h;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, La7/h;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, La7/h;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->d1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void

    .line 32
    :pswitch_1
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 33
    .line 34
    check-cast v0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
