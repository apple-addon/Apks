.class public final synthetic LSa/h;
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
    iput p1, p0, LSa/h;->a:I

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
    .locals 8

    .line 1
    iget p0, p0, LSa/h;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->a()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->c()Lz0/t0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :pswitch_1
    invoke-static {}, Lcom/apple/android/music/radio2/RadioViewModel;->j()Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_2
    new-instance p0, Lz3/w$c$a;

    .line 22
    .line 23
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 24
    .line 25
    .line 26
    sget-object v0, LUf/m0;->g:LUf/m0;

    .line 27
    .line 28
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 29
    .line 30
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 31
    .line 32
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 33
    .line 34
    new-instance v0, Lz3/w$f$a;

    .line 35
    .line 36
    invoke-direct {v0}, Lz3/w$f$a;-><init>()V

    .line 37
    .line 38
    .line 39
    sget-object v7, Lz3/w$h;->d:Lz3/w$h;

    .line 40
    .line 41
    new-instance v1, Lz3/y$a;

    .line 42
    .line 43
    invoke-direct {v1}, Lz3/y$a;-><init>()V

    .line 44
    .line 45
    .line 46
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    iput-object v2, v1, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 49
    .line 50
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    iput-object v2, v1, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 53
    .line 54
    new-instance v6, Lz3/y;

    .line 55
    .line 56
    invoke-direct {v6, v1}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Lz3/w;

    .line 60
    .line 61
    new-instance v3, Lz3/w$d;

    .line 62
    .line 63
    invoke-direct {v3, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 64
    .line 65
    .line 66
    new-instance v5, Lz3/w$f;

    .line 67
    .line 68
    invoke-direct {v5, v0}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 69
    .line 70
    .line 71
    const-string v2, "ROOT_MEDIA_ITEM"

    .line 72
    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-direct/range {v1 .. v7}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 75
    .line 76
    .line 77
    return-object v1

    .line 78
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->a()Lbk/c;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 84
    .line 85
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->h()Lkotlin/Unit;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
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
