.class public final synthetic LBc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LBc/a;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget p0, p0, LBc/a;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, LV/x;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->D1(LV/x;)LV/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast p1, Lw0/o4;

    .line 16
    .line 17
    sget p0, Lw0/N2;->a:F

    .line 18
    .line 19
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_1
    check-cast p1, Lgk/g;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion$OffersSerializer;->a(Lgk/g;)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 30
    .line 31
    const-string p0, "it"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    int-to-float p0, p0

    .line 41
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    int-to-float p1, p1

    .line 46
    new-instance v0, LV0/u;

    .line 47
    .line 48
    invoke-direct {v0, p0, p1, v1}, LV0/u;-><init>(FFI)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :pswitch_3
    check-cast p1, LV0/M;

    .line 53
    .line 54
    const-string p0, "$this$graphicsLayer"

    .line 55
    .line 56
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const/16 p0, 0xf

    .line 60
    .line 61
    invoke-interface {p1, p0}, LV0/M;->e(I)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_4
    check-cast p1, Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask;->b(Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/AndroidPurchaseTask$Result;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSExceptionKt;->a(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :pswitch_6
    check-cast p1, Lgk/g;

    .line 82
    .line 83
    const-string p0, "$this$Json"

    .line 84
    .line 85
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iput-boolean v0, p1, Lgk/g;->c:Z

    .line 89
    .line 90
    iput-boolean v0, p1, Lgk/g;->d:Z

    .line 91
    .line 92
    iput-boolean v1, p1, Lgk/g;->e:Z

    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0

    .line 97
    :pswitch_7
    check-cast p1, Lgk/g;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->a(Lgk/g;)Lkotlin/Unit;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_8
    check-cast p1, Ljava/lang/Integer;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    const/4 p1, 0x2

    .line 111
    if-ne p0, p1, :cond_0

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    move v0, v1

    .line 115
    :goto_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0}, Llb/a;->a()LCk/b0;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p0, Landroid/content/Context;

    .line 126
    .line 127
    invoke-static {p0}, LO8/a$a;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    const-string p1, "key_auto_connection"

    .line 136
    .line 137
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 138
    .line 139
    .line 140
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 141
    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_9
    check-cast p1, Ljava/lang/Boolean;

    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->n(Z)Lkotlin/Unit;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :pswitch_a
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;

    .line 158
    .line 159
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
