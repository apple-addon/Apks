.class public final LVi/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LVi/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LVi/J;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object p0, p0, LVi/J;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 15
    .line 16
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f:I

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->V:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 25
    .line 26
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f:I

    .line 27
    .line 28
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->setPlayerSize(II)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 35
    .line 36
    const-string v0, "$this$function"

    .line 37
    .line 38
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 42
    .line 43
    filled-new-array {v0}, [LVi/h;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object p0, p0, LVi/J;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 52
    .line 53
    .line 54
    filled-new-array {v0}, [LVi/h;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
