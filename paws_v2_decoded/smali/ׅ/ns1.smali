.class public final synthetic Lׅ/ns1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ko1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ko1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ns1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ns1;->A:Lׅ/ko1;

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
    iget v0, p0, Lׅ/ns1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/ns1;->A:Lׅ/ko1;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const-string v0, "lyrics_custom_url"

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v2, Lׅ/p20;->u1:Lׅ/pt1;

    .line 18
    .line 19
    iget v2, v2, Lׅ/zf0;->А:I

    .line 20
    .line 21
    const/4 v3, 0x6

    .line 22
    if-ne v2, v3, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_0
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    invoke-virtual {v2}, Lׅ/yq1;->h()V

    .line 30
    .line 31
    .line 32
    iget-object v0, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    const v2, 0x7f0d015b

    .line 35
    .line 36
    .line 37
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v2, 0x7f0d0049

    .line 42
    .line 43
    .line 44
    const-string v3, "settings"

    .line 45
    .line 46
    invoke-interface {v0, v2, v1, v1, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
