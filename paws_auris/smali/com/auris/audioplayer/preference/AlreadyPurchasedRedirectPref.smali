.class public final Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;
.super Lcom/auris/audioplayer/preference/RedirectPreference;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic l:I


# instance fields
.field public final i:Z

.field public final j:Lׅ/eb0;

.field public final k:Lׅ/Н;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/RedirectPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 6
    .line 7
    iput-object v1, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->j:Lׅ/eb0;

    .line 8
    .line 9
    new-instance v1, Lׅ/Н;

    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-direct {v1, v2, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->k:Lׅ/Н;

    .line 16
    .line 17
    sget-object v1, Lׅ/wa1;->p0:[I

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p1, p2, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput-boolean p2, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->i:Z

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setShouldDisableView(Z)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->k:Lׅ/Н;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->j:Lׅ/eb0;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/eb0;->В:Lׅ/x8;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->B()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final X()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->i:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 7
    .line 8
    iget v0, v0, Lׅ/qg0;->А:I

    .line 9
    .line 10
    const/16 v2, 0xe5

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-lt v0, v2, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    return v3

    .line 30
    :cond_2
    return v1
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->В(Lׅ/sw;I)I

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

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0669

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->j:Lׅ/eb0;

    .line 7
    .line 8
    iget-object p2, p1, Lׅ/eb0;->В:Lׅ/x8;

    .line 9
    .line 10
    iget-object p3, p0, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->k:Lׅ/Н;

    .line 11
    .line 12
    invoke-virtual {p2, p3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 p4, 0x64

    .line 16
    .line 17
    invoke-virtual {p1, p3, p4, p5}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-super {p0}, Lcom/auris/audioplayer/preference/RedirectPreference;->В()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/AlreadyPurchasedRedirectPref;->X()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 17
    .line 18
    iget v0, v0, Lׅ/qg0;->А:I

    .line 19
    .line 20
    const/16 v1, 0xe5

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    if-lt v0, v1, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    xor-int/2addr v0, v2

    .line 29
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method
