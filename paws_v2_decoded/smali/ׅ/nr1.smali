.class public final synthetic Lׅ/nr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/lo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nr1;->B:Lׅ/lo1;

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
    .locals 12

    .line 1
    iget p1, p0, Lׅ/nr1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const v2, 0x7f0d0049

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0d015b

    .line 9
    .line 10
    .line 11
    iget-object v4, p0, Lׅ/nr1;->B:Lׅ/lo1;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    packed-switch p1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    iget-object v6, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    const-string v7, "pref root_hier_immediate"

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    invoke-static/range {v6 .. v11}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 26
    .line 27
    .line 28
    return v5

    .line 29
    :pswitch_0
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 30
    .line 31
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "settings"

    .line 36
    .line 37
    invoke-interface {p1, v2, v1, v1, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v1}, Lׅ/yq1;->t(Z)V

    .line 41
    .line 42
    .line 43
    return v5

    .line 44
    :pswitch_1
    check-cast p2, Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_0

    .line 51
    .line 52
    iget-object p1, v4, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 53
    .line 54
    new-instance p2, Lׅ/or1;

    .line 55
    .line 56
    invoke-direct {p2, v4, v5}, Lׅ/or1;-><init>(Lׅ/lo1;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 60
    .line 61
    .line 62
    :cond_0
    return v5

    .line 63
    :pswitch_2
    iget-object v6, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 64
    .line 65
    const/4 v10, 0x0

    .line 66
    const/16 v11, 0x10

    .line 67
    .line 68
    const-string v7, "pref show_cue_source"

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    const/4 v9, 0x1

    .line 72
    invoke-static/range {v6 .. v11}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 73
    .line 74
    .line 75
    return v5

    .line 76
    :pswitch_3
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 77
    .line 78
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const/16 p2, 0x10

    .line 83
    .line 84
    invoke-interface {p1, v2, p2, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return v5

    .line 88
    :pswitch_4
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 89
    .line 90
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-interface {p1, v2, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return v5

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
