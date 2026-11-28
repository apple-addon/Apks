.class public final synthetic Lׅ/zs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/yp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/zs1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    iget p1, p0, Lׅ/zs1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const-string v1, "pref root_hier_immediate"

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static/range {v0 .. v5}, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 17
    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :pswitch_0
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 22
    .line 23
    iget-object p2, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 24
    .line 25
    const v0, 0x7f0d015b

    .line 26
    .line 27
    .line 28
    invoke-static {p2, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string v0, "settings"

    .line 33
    .line 34
    const v1, 0x7f0d0049

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-interface {p2, v1, v2, v2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lׅ/js1;->q(Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :pswitch_1
    check-cast p2, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_0

    .line 52
    .line 53
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 54
    .line 55
    iget-object p2, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 56
    .line 57
    new-instance v0, Lׅ/at1;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-direct {v0, p1, v1}, Lׅ/at1;-><init>(Lׅ/yp1;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 64
    .line 65
    .line 66
    :cond_0
    const/4 p1, 0x1

    .line 67
    return p1

    .line 68
    :pswitch_2
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 69
    .line 70
    iget-object v0, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const/16 v5, 0x10

    .line 74
    .line 75
    const-string v1, "pref show_cue_source"

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    const/4 v3, 0x1

    .line 79
    invoke-static/range {v0 .. v5}, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :pswitch_3
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 84
    .line 85
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 86
    .line 87
    const p2, 0x7f0d015b

    .line 88
    .line 89
    .line 90
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const/4 p2, 0x0

    .line 95
    const/4 v0, 0x0

    .line 96
    const v1, 0x7f0d0049

    .line 97
    .line 98
    .line 99
    const/16 v2, 0x10

    .line 100
    .line 101
    invoke-interface {p1, v1, v2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :pswitch_4
    iget-object p1, p0, Lׅ/zs1;->B:Lׅ/yp1;

    .line 106
    .line 107
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 108
    .line 109
    const p2, 0x7f0d015b

    .line 110
    .line 111
    .line 112
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const/4 p2, 0x0

    .line 117
    const/4 v0, 0x0

    .line 118
    const v1, 0x7f0d0049

    .line 119
    .line 120
    .line 121
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
