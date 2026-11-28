.class public final Lcom/auris/audioplayer/preference/EditButtonsRedirPref;
.super Lcom/auris/audioplayer/preference/RawTextPreference;
.source "_"


# static fields
.field public static final synthetic j:I


# instance fields
.field public final h:I

.field public final i:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    iput v1, p0, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->h:I

    .line 7
    .line 8
    sget-object v1, Lׅ/wa1;->e:[I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, p2, v1, v2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const v1, 0x7f0d001f

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, p0, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->i:I

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0}, Lׅ/hg0;->H(Landroid/preference/Preference;Z)V

    .line 28
    .line 29
    .line 30
    new-instance p2, Lׅ/yy;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-direct {p2, v0}, Lׅ/yy;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lׅ/wv1;

    .line 44
    .line 45
    iget p1, p1, Lׅ/wv1;->x:I

    .line 46
    .line 47
    iput p1, p0, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->h:I

    .line 48
    .line 49
    return-void
.end method


# virtual methods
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

.method public final onClick()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/PrefBase;->A:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ft0;->Р()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f0d015c

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const v4, 0x7f0d02ef

    .line 24
    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v3, p0

    .line 28
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/preference/Preference;->getIntent()Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 54
    .line 55
    new-instance v1, Lׅ/Н;

    .line 56
    .line 57
    const/16 v2, 0x15

    .line 58
    .line 59
    invoke-direct {v1, v2, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2}, Lׅ/y02;->В(Landroid/content/Context;)Lׅ/y02;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Lׅ/wv1;

    .line 71
    .line 72
    iget v2, v2, Lׅ/wv1;->x:I

    .line 73
    .line 74
    iget v4, v3, Lcom/auris/audioplayer/preference/EditButtonsRedirPref;->h:I

    .line 75
    .line 76
    if-eq v4, v2, :cond_1

    .line 77
    .line 78
    const-wide/16 v4, 0x1f4

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    const-wide/16 v4, 0x96

    .line 82
    .line 83
    :goto_0
    invoke-virtual {v0, v1, v4, v5}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 84
    .line 85
    .line 86
    return-void
.end method
