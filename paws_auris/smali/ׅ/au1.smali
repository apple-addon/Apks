.class public final synthetic Lׅ/au1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/vr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/vr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/au1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/au1;->B:Lׅ/vr1;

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
    iget p1, p0, Lׅ/au1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/au1;->B:Lׅ/vr1;

    .line 7
    .line 8
    iget-object p2, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v0, Lׅ/wr1;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-direct {v0, p1, v1}, Lׅ/wr1;-><init>(Lׅ/js1;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :pswitch_0
    check-cast p2, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v1, p0, Lׅ/au1;->B:Lׅ/vr1;

    .line 28
    .line 29
    iget-object p1, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 30
    .line 31
    const p2, 0x7f0d015d

    .line 32
    .line 33
    .line 34
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    const v2, 0x7f0d005b

    .line 41
    .line 42
    .line 43
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lׅ/c40;->e:Lׅ/av1;

    .line 47
    .line 48
    invoke-virtual {p1, v3}, Lׅ/qg0;->у(I)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 52
    .line 53
    const/4 p2, 0x0

    .line 54
    invoke-virtual {p1, p2}, Lׅ/y40;->С(Z)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_1
    iget-object p1, p0, Lׅ/au1;->B:Lׅ/vr1;

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 61
    .line 62
    const p2, 0x7f0d015d

    .line 63
    .line 64
    .line 65
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/4 p2, 0x0

    .line 70
    const-string v0, "settings"

    .line 71
    .line 72
    const v1, 0x7f0d012d

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_2
    iget-object p1, p0, Lׅ/au1;->B:Lׅ/vr1;

    .line 80
    .line 81
    iget-object p2, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 82
    .line 83
    new-instance v0, Lׅ/bu1;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-direct {v0, p1, v1}, Lׅ/bu1;-><init>(Lׅ/vr1;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :pswitch_3
    iget-object p1, p0, Lׅ/au1;->B:Lׅ/vr1;

    .line 94
    .line 95
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 96
    .line 97
    const p2, 0x7f0d015b

    .line 98
    .line 99
    .line 100
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const/4 p2, 0x0

    .line 105
    sget-object v0, Lׅ/hv0;->A:Lׅ/hv0;

    .line 106
    .line 107
    const v1, 0x7f0d004a

    .line 108
    .line 109
    .line 110
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    nop

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
