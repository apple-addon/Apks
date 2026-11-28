.class public final Lcom/maxmpz/audioplayer/preference/RestoreOtherFvPurchasePref;
.super Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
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
