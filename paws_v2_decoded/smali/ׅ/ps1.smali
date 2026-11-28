.class public final synthetic Lׅ/ps1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/hq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/hq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ps1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ps1;->B:Lׅ/hq1;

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
    .locals 10

    .line 1
    iget p1, p0, Lׅ/ps1;->В:I

    .line 2
    .line 3
    const v0, 0x7f0d015d

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iget-object v2, p0, Lׅ/ps1;->B:Lׅ/hq1;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    iget-object p1, v2, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance p2, Lׅ/jq1;

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-direct {p2, v2, v0}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return v3

    .line 25
    :pswitch_0
    check-cast p2, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    iget-object v5, p0, Lׅ/ps1;->B:Lׅ/hq1;

    .line 32
    .line 33
    iget-object p1, v5, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const v6, 0x7f0d005b

    .line 42
    .line 43
    .line 44
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object p1, Lׅ/q20;->f:Lׅ/pt1;

    .line 48
    .line 49
    invoke-virtual {p1, v7}, Lׅ/zf0;->у(I)V

    .line 50
    .line 51
    .line 52
    sget-object p1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Lׅ/m30;->c(Z)V

    .line 55
    .line 56
    .line 57
    return v3

    .line 58
    :pswitch_1
    iget-object p1, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 59
    .line 60
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const p2, 0x7f0d012d

    .line 65
    .line 66
    .line 67
    const-string v0, "settings"

    .line 68
    .line 69
    invoke-interface {p1, p2, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    return v3

    .line 73
    :pswitch_2
    iget-object p1, v2, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 74
    .line 75
    new-instance p2, Lׅ/qs1;

    .line 76
    .line 77
    invoke-direct {p2, v2, v1}, Lׅ/qs1;-><init>(Lׅ/hq1;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 81
    .line 82
    .line 83
    return v3

    .line 84
    :pswitch_3
    iget-object p1, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 85
    .line 86
    const p2, 0x7f0d015b

    .line 87
    .line 88
    .line 89
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const p2, 0x7f0d004a

    .line 94
    .line 95
    .line 96
    sget-object v0, Lׅ/cu0;->x:Lׅ/cu0;

    .line 97
    .line 98
    invoke-interface {p1, p2, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    return v3

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
