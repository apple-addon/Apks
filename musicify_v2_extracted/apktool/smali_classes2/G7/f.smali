.class public final synthetic LG7/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG7/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG7/f;->b:Ljava/lang/Object;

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
    .locals 12

    .line 1
    iget-object v0, p0, LG7/f;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LG7/f;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object v1, p1

    .line 9
    check-cast v1, LX0/c;

    .line 10
    .line 11
    const-string p0, "$this$drawWithContent"

    .line 12
    .line 13
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 17
    .line 18
    .line 19
    check-cast v0, Lla/D1;

    .line 20
    .line 21
    iget-object v2, v0, Lla/D1;->a:LV0/v;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    const-wide/16 v3, 0x0

    .line 26
    .line 27
    const-wide/16 v5, 0x0

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/16 v11, 0x7e

    .line 32
    .line 33
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    check-cast v0, Lz0/t0;

    .line 45
    .line 46
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 53
    .line 54
    const-string p0, "listener"

    .line 55
    .line 56
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    check-cast v0, LY9/f;

    .line 60
    .line 61
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onRemoteSessionJoined(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_2
    check-cast p1, LI/c;

    .line 68
    .line 69
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    check-cast p0, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    check-cast v0, LWb/A;

    .line 80
    .line 81
    iget-object p1, v0, LWb/A;->e:Lz0/z0;

    .line 82
    .line 83
    invoke-virtual {p1, p0}, Lz0/p1;->o(F)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_3
    check-cast p1, Ljava/lang/String;

    .line 90
    .line 91
    check-cast v0, Lcom/apple/android/music/commerce/WebViewModel;

    .line 92
    .line 93
    invoke-static {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->access$initiateRequest(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
