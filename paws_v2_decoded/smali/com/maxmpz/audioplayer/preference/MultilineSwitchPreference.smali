.class public Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;
.super Landroid/preference/SwitchPreference;
.source "_"

# interfaces
.implements Lׅ/l71;


# instance fields
.field public A:J

.field public final B:Lׅ/n71;

.field public X:Landroid/preference/PreferenceGroup;

.field public x:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-direct {p0, p1, v0, v1, v0}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/preference/SwitchPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->x:F

    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroid/preference/SwitchPreference;->setSingleLineTitle(Z)V

    .line 6
    :cond_0
    new-instance v1, Lׅ/n71;

    invoke-super {p0}, Landroid/preference/SwitchPreference;->getSummary()Ljava/lang/CharSequence;

    move-result-object v5

    const/4 v6, 0x1

    move-object v4, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V

    iput-object v1, v4, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    const/4 p1, 0x1

    .line 7
    invoke-static {p0, p1}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static В(Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->A:J

    .line 6
    .line 7
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-super {p0, v0}, Landroid/preference/SwitchPreference;->callChangeListener(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    xor-int/lit8 p0, p2, 0x1

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final callChangeListener(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/preference/SwitchPreference;->callChangeListener(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getManualCheckTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->A:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getParentGroup()Landroid/preference/PreferenceGroup;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->X:Landroid/preference/PreferenceGroup;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPreferenceHelper()Lׅ/n71;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSummary()Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/n71;->А(Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final getSwitchScale()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->x:F

    .line 2
    .line 3
    return v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/preference/SwitchPreference;->getTitle()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 6
    .line 7
    iget v2, v1, Lׅ/n71;->C:I

    .line 8
    .line 9
    if-lez v2, :cond_0

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/n71;->С:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lׅ/s21;->O(Ljava/lang/String;Ljava/lang/CharSequence;)Lׅ/dw1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public notifyChanged2()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/preference/SwitchPreference;->notifyChanged()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onBindView(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroid/preference/SwitchPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const/4 v5, 0x0

    .line 5
    const/16 v6, 0x20

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    move-object v1, p1

    .line 13
    invoke-static/range {v0 .. v6}, Lׅ/n71;->A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;

    .line 14
    .line 15
    .line 16
    move-object p1, v1

    .line 17
    check-cast p1, Landroid/view/ViewGroup;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Р(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/Switch;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->x:F

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->x:F

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iget-wide v2, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->A:J

    .line 42
    .line 43
    sub-long/2addr v0, v2

    .line 44
    const-wide/16 v2, 0x64

    .line 45
    .line 46
    cmp-long v4, v0, v2

    .line 47
    .line 48
    if-lez v4, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/widget/Switch;->jumpDrawablesToCurrentState()V

    .line 51
    .line 52
    .line 53
    :cond_0
    new-instance v0, Lׅ/gv0;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {v0, p0, v1}, Lׅ/gv0;-><init>(Landroid/view/View$OnClickListener;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/preference/Preference;->isEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public onClick()V
    .locals 2

    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->A:J

    .line 4
    invoke-super {p0}, Landroid/preference/SwitchPreference;->onClick()V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/widget/TextView;

    if-eqz v0, :cond_0

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getMovementMethod()Landroid/text/method/MovementMethod;

    move-result-object p1

    instance-of p1, p1, Landroid/text/method/LinkMovementMethod;

    if-eqz p1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->onClick()V

    return-void
.end method

.method public onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/preference/SwitchPreference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lׅ/n71;->х(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public onParentChanged(Landroid/preference/Preference;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/preference/SwitchPreference;->onParentChanged(Landroid/preference/Preference;Z)V

    .line 2
    .line 3
    .line 4
    instance-of p2, p1, Landroid/preference/PreferenceGroup;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Landroid/preference/PreferenceGroup;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->X:Landroid/preference/PreferenceGroup;

    .line 13
    .line 14
    return-void
.end method

.method public final setManualCheckTimestamp(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->A:J

    .line 2
    .line 3
    return-void
.end method

.method public setSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/preference/SwitchPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSummary2(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    iget-object v1, v0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 3
    invoke-virtual {v1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    return-void
.end method

.method public final setSummary2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    invoke-virtual {v0, p1}, Lׅ/n71;->X(Ljava/lang/String;)V

    return-void
.end method

.method public final setSup(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->B:Lׅ/n71;

    .line 2
    .line 3
    iput-object p1, v0, Lׅ/n71;->y:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    return-void
.end method

.method public final setSwitchScale(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->x:F

    .line 2
    .line 3
    return-void
.end method
