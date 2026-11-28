.class public final synthetic LL0/p;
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
    iput p1, p0, LL0/p;->a:I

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
    .locals 1

    .line 1
    iget p0, p0, LL0/p;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->b()LAh/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    const/16 p0, 0x30

    .line 12
    .line 13
    int-to-float p0, p0

    .line 14
    new-instance v0, LO1/f;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_1
    sget-object p0, Lgk/A;->b:Lgk/A$a;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_2
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->c()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :pswitch_3
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;->a()Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->s()Lkotlin/Unit;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :pswitch_6
    sget-object p0, LL0/q;->a:Lz0/E1;

    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
