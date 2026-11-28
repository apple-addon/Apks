.class public final synthetic Lׅ/wr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/cs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wr1;->B:Lׅ/cs1;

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
    .locals 4

    .line 1
    iget p1, p0, Lׅ/wr1;->В:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/wr1;->B:Lׅ/cs1;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lׅ/yq1;->k(Z)V

    .line 10
    .line 11
    .line 12
    return v1

    .line 13
    :pswitch_0
    iget-object p1, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v2, Lׅ/tq1;

    .line 16
    .line 17
    const/4 v3, 0x7

    .line 18
    invoke-direct {v2, v0, v3, p2}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return v1

    .line 25
    :pswitch_1
    iget-object p1, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 26
    .line 27
    const p2, 0x7f0d0034

    .line 28
    .line 29
    .line 30
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 p2, 0x0

    .line 35
    const/4 v0, 0x0

    .line 36
    const v2, 0x7f0d0222

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v2, p2, p2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :pswitch_2
    iget-object p1, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 44
    .line 45
    new-instance p2, Lׅ/xr1;

    .line 46
    .line 47
    invoke-direct {p2, v0, v1}, Lׅ/xr1;-><init>(Lׅ/cs1;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
