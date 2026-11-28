.class public final synthetic LCk/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LCk/p;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LCk/p;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->s()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->g()Lw9/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_1
    sget p0, Lcom/apple/android/music/library2/b;->f0:I

    .line 17
    .line 18
    new-instance p0, Lh8/a;

    .line 19
    .line 20
    const v0, 0x7f0a06fa

    .line 21
    .line 22
    .line 23
    const v1, 0x7f0a06b3

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0a00d2

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, v0, v1, v2}, Lh8/a;-><init>(III)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lh8/a;

    .line 33
    .line 34
    const v1, 0x7f0a0651

    .line 35
    .line 36
    .line 37
    const v3, 0x7f0a0655

    .line 38
    .line 39
    .line 40
    invoke-direct {v0, v1, v3, v2}, Lh8/a;-><init>(III)V

    .line 41
    .line 42
    .line 43
    filled-new-array {p0, v0}, [Lh8/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :pswitch_2
    sget-object p0, LTa/s;->a:LTa/s;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    sget-object p0, LTa/s;->d:LQj/l0;

    .line 58
    .line 59
    iget-object p0, p0, LQj/l0;->a:LQj/j0;

    .line 60
    .line 61
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, LTa/a;

    .line 66
    .line 67
    iget-object p0, p0, LTa/a;->a:Ljava/lang/Enum;

    .line 68
    .line 69
    check-cast p0, LTa/g;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->d()Lkotlin/Unit;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_4
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->n()Lkotlin/Unit;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :pswitch_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
