.class public final synthetic Lׅ/yt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/xp1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/xp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/yt1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yt1;->A:Lׅ/xp1;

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
    .locals 4

    .line 1
    iget v0, p0, Lׅ/yt1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "lyrics_custom_url"

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/yt1;->A:Lׅ/xp1;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lׅ/b40;->t1:Lׅ/av1;

    .line 17
    .line 18
    iget v1, v1, Lׅ/qg0;->А:I

    .line 19
    .line 20
    const/4 v2, 0x6

    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    iget-object v0, p0, Lׅ/yt1;->A:Lׅ/xp1;

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/js1;->e()V

    .line 33
    .line 34
    .line 35
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 36
    .line 37
    const v1, 0x7f0d015b

    .line 38
    .line 39
    .line 40
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const/4 v1, 0x0

    .line 45
    const-string v2, "settings"

    .line 46
    .line 47
    const v3, 0x7f0d0049

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
