.class public final synthetic Lׅ/yr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/yp1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/yr1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yr1;->A:Lׅ/yp1;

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
    iget v0, p0, Lׅ/yr1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/yr1;->A:Lׅ/yp1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/js1;->a()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget-boolean v0, Lׅ/w9;->A:Z

    .line 13
    .line 14
    sget-object v1, Lׅ/b40;->m:Lׅ/xu1;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lׅ/ih;->у(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/yr1;->A:Lׅ/yp1;

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/js1;->y()V

    .line 22
    .line 23
    .line 24
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 25
    .line 26
    const v1, 0x7f0d0034

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    const-string v2, "com.auris.audioplayer/decoder.mod"

    .line 35
    .line 36
    const v3, 0x7f0d050c

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_1
    iget-object v5, p0, Lׅ/yr1;->A:Lׅ/yp1;

    .line 44
    .line 45
    iget-object v0, v5, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 46
    .line 47
    const-string v1, "allow_platform_fx"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/preference/TwoStatePreference;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 59
    .line 60
    .line 61
    iget-object v0, v5, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 62
    .line 63
    const v1, 0x7f0d0035

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    const/4 v8, 0x0

    .line 71
    const/4 v9, 0x0

    .line 72
    const v6, 0x7f0d00f4

    .line 73
    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_0
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
