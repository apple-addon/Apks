.class public final Lcom/maxmpz/audioplayer/preference/BuyWebsiteFvPref;
.super Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;
.source "_"


# instance fields
.field public final E:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/l92;->k:Lׅ/l92;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V

    .line 4
    .line 5
    .line 6
    const/high16 p1, 0x7f120000

    .line 7
    .line 8
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/BuyWebsiteFvPref;->E:I

    .line 9
    .line 10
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
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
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
    and-int/lit8 v0, v0, 0x8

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
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/BuyWebsiteFvPref;->E:I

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
    or-int/lit8 v0, v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p8}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iget-object p2, p6, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 6
    .line 7
    iput-boolean p1, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->h:Z

    .line 8
    .line 9
    return-void
.end method
