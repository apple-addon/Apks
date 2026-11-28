.class public final synthetic Lׅ/mq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/lo1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/mq1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mq1;->A:Lׅ/lo1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/mq1;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/mq1;->A:Lׅ/lo1;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/yq1;->e()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget-boolean v0, Lׅ/r9;->A:Z

    .line 13
    .line 14
    sget-object v2, Lׅ/p20;->n:Lׅ/mt1;

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lׅ/hh;->у(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lׅ/yq1;->y()V

    .line 20
    .line 21
    .line 22
    iget-object v0, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    const v1, 0x7f0d0034

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    const-string v2, "com.maxmpz.audioplayer/decoder.mod"

    .line 33
    .line 34
    const v3, 0x7f0d050c

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_1
    iget-object v5, p0, Lׅ/mq1;->A:Lׅ/lo1;

    .line 42
    .line 43
    iget-object v0, v5, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 44
    .line 45
    const-string v1, "allow_platform_fx"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/preference/TwoStatePreference;

    .line 52
    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-virtual {v0, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v5, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 60
    .line 61
    const v1, 0x7f0d0035

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const v6, 0x7f0d00f4

    .line 71
    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_0
    return-void

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
