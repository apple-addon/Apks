.class public final synthetic Lׅ/nq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/yq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nq1;->B:Lׅ/yq1;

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
    .locals 3

    .line 1
    iget p1, p0, Lׅ/nq1;->В:I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    const/4 v0, 0x1

    .line 5
    iget-object v1, p0, Lׅ/nq1;->B:Lׅ/yq1;

    .line 6
    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object p1, v1, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance p2, Lׅ/jq1;

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-direct {p2, v1, v2}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    return v0

    .line 22
    :pswitch_0
    iget-object p1, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    invoke-static {p1}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lׅ/v02;->х()V

    .line 29
    .line 30
    .line 31
    return v0

    .line 32
    :pswitch_1
    iget-object p1, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    const v1, 0x7f0d015b

    .line 35
    .line 36
    .line 37
    invoke-static {p1, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const v1, 0x7f0d0049

    .line 42
    .line 43
    .line 44
    const-string v2, "settings"

    .line 45
    .line 46
    invoke-interface {p1, v1, p2, p2, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return v0

    .line 50
    :pswitch_2
    invoke-virtual {v1}, Lׅ/yq1;->f()V

    .line 51
    .line 52
    .line 53
    return v0

    .line 54
    :pswitch_3
    invoke-virtual {v1}, Lׅ/yq1;->e()V

    .line 55
    .line 56
    .line 57
    return v0

    .line 58
    :pswitch_4
    invoke-virtual {v1, v0}, Lׅ/yq1;->k(Z)V

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :pswitch_5
    invoke-virtual {v1, p2}, Lׅ/yq1;->t(Z)V

    .line 63
    .line 64
    .line 65
    return v0

    .line 66
    nop

    .line 67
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
