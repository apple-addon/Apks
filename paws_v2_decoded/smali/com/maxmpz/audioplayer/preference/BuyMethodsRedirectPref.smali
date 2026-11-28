.class public final Lcom/maxmpz/audioplayer/preference/BuyMethodsRedirectPref;
.super Lcom/maxmpz/audioplayer/preference/RedirectPreference;
.source "_"


# instance fields
.field public final i:Z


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
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lׅ/m91;->r0:[I

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {v1, v2, p1, p2, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iput-boolean p2, v0, Lcom/maxmpz/audioplayer/preference/BuyMethodsRedirectPref;->i:Z

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 24
    .line 25
    .line 26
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
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyMethodsRedirectPref;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 6
    .line 7
    iget v0, v0, Lׅ/zf0;->А:I

    .line 8
    .line 9
    const/16 v1, 0xe5

    .line 10
    .line 11
    if-lt v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/RedirectPreference;->В()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
