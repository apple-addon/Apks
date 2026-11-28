.class public abstract Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;
.super Lcom/auris/audioplayer/preference/ProgressPreference;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic l:I


# instance fields
.field public final i:Lׅ/kd;

.field public final j:Landroid/os/Handler;

.field public final k:Lׅ/Н;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/ProgressPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->i:Lׅ/kd;

    .line 6
    .line 7
    new-instance p2, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->j:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance p2, Lׅ/Н;

    .line 19
    .line 20
    const/16 p3, 0x8

    .line 21
    .line 22
    invoke-direct {p2, p3, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->k:Lׅ/Н;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lׅ/je;

    .line 32
    .line 33
    const/4 p3, 0x0

    .line 34
    invoke-direct {p2, p0, p3, p1}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->j:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->B()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public X()Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    const/16 v1, 0xe5

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    xor-int/2addr v0, v2

    .line 14
    return v0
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
    iget-object p1, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->j:Landroid/os/Handler;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->k:Lׅ/Н;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 p3, 0x64

    .line 14
    .line 15
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public В()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->i:Lׅ/kd;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/kd;->A()V

    .line 7
    .line 8
    .line 9
    sget-boolean v0, Lׅ/vs;->о:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/BaseRestoreFvPurchasePref;->X()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 29
    .line 30
    .line 31
    return-void
.end method
