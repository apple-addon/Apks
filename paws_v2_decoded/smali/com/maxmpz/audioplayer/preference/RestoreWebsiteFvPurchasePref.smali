.class public final Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;
.super Lcom/maxmpz/audioplayer/preference/ProgressPreference;
.source "_"


# static fields
.field public static final synthetic j:I


# instance fields
.field public final i:Lׅ/k21;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Lׅ/k21;

    .line 6
    .line 7
    new-instance v0, Lׅ/oy0;

    .line 8
    .line 9
    const-string v6, "update()V"

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v1, 0x0

    .line 13
    const-class v3, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;

    .line 14
    .line 15
    const-string v5, "update"

    .line 16
    .line 17
    move-object v4, p0

    .line 18
    invoke-direct/range {v0 .. v6}, Lׅ/oy0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p2, v0}, Lׅ/k21;-><init>(Lׅ/oy0;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, v4, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->i:Lׅ/k21;

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    invoke-static {p1, p2}, Lׅ/ww0;->С(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 32
    .line 33
    .line 34
    new-instance p2, Lׅ/si1;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-direct {p2, v0, p1}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic access$update(Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->X()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->i:Lׅ/k21;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/k21;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Landroid/os/Handler;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final X()V
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/tt0;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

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
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 17
    :goto_1
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 18
    .line 19
    .line 20
    sget-boolean v0, Lׅ/tt0;->p:Z

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 23
    .line 24
    .line 25
    return-void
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

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->i:Lׅ/k21;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Lׅ/k21;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const p1, 0xf0d0154

    .line 12
    .line 13
    .line 14
    if-ne v2, p1, :cond_0

    .line 15
    .line 16
    instance-of p1, v5, Landroid/os/Bundle;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    move-object p5, v5

    .line 21
    check-cast p5, Landroid/os/Bundle;

    .line 22
    .line 23
    const-string p1, "store"

    .line 24
    .line 25
    invoke-virtual {p5, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 p2, 0x2

    .line 30
    if-ne p1, p2, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    sput-boolean p1, Lׅ/tt0;->p:Z

    .line 34
    .line 35
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/PrefBase;->y:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    const p3, 0x7f0d0669

    .line 38
    .line 39
    .line 40
    const/4 p4, 0x0

    .line 41
    invoke-interface {p2, p3, p1, p1, p4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/RestoreWebsiteFvPurchasePref;->X()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
