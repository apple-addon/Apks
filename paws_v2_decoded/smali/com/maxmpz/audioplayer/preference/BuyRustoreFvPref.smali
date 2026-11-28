.class public final Lcom/maxmpz/audioplayer/preference/BuyRustoreFvPref;
.super Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;
.source "_"


# instance fields
.field public final E:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/dk1;->k:Lׅ/dk1;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f02056b

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/BuyRustoreFvPref;->E:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final K()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final X()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/ww0;->i(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->X()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lׅ/ww0;->i(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x1

    .line 30
    return v0
.end method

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

.method public getHide_pref()Z
    .locals 1

    .line 1
    sget-object v0, Lׅ/q20;->y0:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    and-int/lit8 v0, v0, 0x4

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public getStoreIconRes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/BuyRustoreFvPref;->E:I

    .line 2
    .line 3
    return v0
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

.method public setHide_pref(Z)V
    .locals 1

    .line 1
    sget-object p1, Lׅ/q20;->y0:Lׅ/yf0;

    .line 2
    .line 3
    iget v0, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    or-int/lit8 v0, v0, 0x4

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
