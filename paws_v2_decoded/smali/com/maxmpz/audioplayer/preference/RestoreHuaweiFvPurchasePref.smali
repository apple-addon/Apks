.class public final Lcom/maxmpz/audioplayer/preference/RestoreHuaweiFvPurchasePref;
.super Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/rc0;->k:Lׅ/rc0;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/BaseRestoreFvPurchasePref;->i:Lׅ/kd;

    .line 7
    .line 8
    iget p2, p2, Lׅ/kd;->x:I

    .line 9
    .line 10
    invoke-static {p1, p2}, Lׅ/ww0;->С(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public final В()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
