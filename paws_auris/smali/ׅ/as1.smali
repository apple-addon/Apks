.class public final synthetic Lׅ/as1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/js1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/as1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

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
    .locals 2

    .line 1
    iget p1, p0, Lׅ/as1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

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
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 22
    .line 23
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lׅ/y02;->х()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_1
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 36
    .line 37
    const p2, 0x7f0d015b

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 p2, 0x0

    .line 45
    const-string v0, "settings"

    .line 46
    .line 47
    const v1, 0x7f0d0049

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :pswitch_2
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 55
    .line 56
    invoke-virtual {p1}, Lׅ/js1;->b()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :pswitch_3
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 61
    .line 62
    invoke-virtual {p1}, Lׅ/js1;->a()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :pswitch_4
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 67
    .line 68
    const/4 p2, 0x1

    .line 69
    invoke-virtual {p1, p2}, Lׅ/js1;->h(Z)V

    .line 70
    .line 71
    .line 72
    return p2

    .line 73
    :pswitch_5
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/js1;

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    invoke-virtual {p1, p2}, Lׅ/js1;->q(Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    nop

    .line 81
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
