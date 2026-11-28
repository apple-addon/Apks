.class public final synthetic LM/b;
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
    iput p1, p0, LM/b;->a:I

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
    .locals 0

    .line 1
    iget p0, p0, LM/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "Unexpected call to default provider"

    .line 7
    .line 8
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 9
    .line 10
    .line 11
    new-instance p0, Lai/h;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 14
    .line 15
    .line 16
    throw p0

    .line 17
    :pswitch_0
    invoke-static {}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->f()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :pswitch_1
    sget-object p0, Lgk/C;->b:Ldk/f;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/songcredits/SongCreditsViewModel;->c()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_3
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->e()Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_4
    new-instance p0, Lcom/apple/android/music/typeadapter/MultiplyFcStructureTypeAdapter;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/typeadapter/MultiplyFcStructureTypeAdapter;-><init>()V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->o()Lkotlin/Unit;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_6
    const/4 p0, 0x0

    .line 47
    return-object p0

    .line 48
    nop

    .line 49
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
