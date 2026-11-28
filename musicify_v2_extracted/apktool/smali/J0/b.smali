.class public final synthetic LJ0/b;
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
    iput p1, p0, LJ0/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;)V
    .locals 0

    .line 2
    const/4 p1, 0x4

    iput p1, p0, LJ0/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget p0, p0, LJ0/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lw0/q0;->a:Lz0/E1;

    .line 7
    .line 8
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    .line 10
    return-object p0

    .line 11
    :pswitch_0
    new-instance p0, Lcom/apple/android/music/library3/Q0;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lna/c;

    .line 17
    .line 18
    invoke-direct {v0}, Landroidx/room/f;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lna/d;

    .line 22
    .line 23
    invoke-direct {v0}, Landroidx/room/f;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lna/e;

    .line 27
    .line 28
    invoke-direct {v0}, Landroidx/room/f;-><init>()V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->b()Lz0/r0;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_2
    invoke-static {}, Lcom/apple/applemediaservices/onboardingkit/PrivacyLinkWithModalKt;->f()Lz0/t0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :pswitch_3
    new-instance p0, Landroidx/lifecycle/W;

    .line 43
    .line 44
    invoke-direct {p0}, Landroidx/lifecycle/W;-><init>()V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_4
    sget-object p0, LJ0/c;->a:Lz0/E1;

    .line 49
    .line 50
    sget-object p0, LJ0/a;->a:LJ0/a;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
