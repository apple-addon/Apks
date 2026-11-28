.class public final Lׅ/ar1;
.super Lׅ/no1;
.source "_"


# virtual methods
.method public final S()V
    .locals 3

    .line 1
    const-string v0, "move_fp1_to_about"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/ei;

    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lׅ/y31;->k:Lׅ/y31;

    .line 19
    .line 20
    iget-boolean v0, v0, Lׅ/kd;->K:Z

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "isPriceReduced"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d0530

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/no1;->у()Z

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
