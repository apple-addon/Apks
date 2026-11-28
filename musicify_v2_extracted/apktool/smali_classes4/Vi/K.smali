.class public final LVi/K;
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
    iput p2, p0, LVi/K;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/K;->b:Ljava/lang/Object;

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
    iget v0, p0, LVi/K;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p0, p0, LVi/K;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lnk/e;

    .line 11
    .line 12
    invoke-virtual {p0}, Lnk/e;->cancel()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast p1, Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget-object p0, p0, LVi/K;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 27
    .line 28
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h:I

    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_1
    check-cast p1, LVi/Z$a$a;

    .line 34
    .line 35
    const-string v0, "$this$function"

    .line 36
    .line 37
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 41
    .line 42
    filled-new-array {v0}, [LVi/h;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object p0, p0, LVi/K;->b:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 51
    .line 52
    .line 53
    filled-new-array {v0}, [LVi/h;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 58
    .line 59
    .line 60
    filled-new-array {v0}, [LVi/h;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
