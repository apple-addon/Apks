.class public Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;
.super Landroid/preference/Preference;
.source "_"


# instance fields
.field public A:Lcom/auris/audioplayer/plugin/SkinPageOptions;

.field public B:Lcom/auris/audioplayer/plugin/SkinInfo;

.field public X:Z

.field public x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x1a

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const p1, 0x7f080635

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setTitle(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final onBindView(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->X:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f01062f

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->z(Landroid/content/Context;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v0, 0x7f0d03c1

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 46
    .line 47
    .line 48
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->x:Z

    .line 49
    .line 50
    invoke-static {p1, v0}, Lׅ/ft0;->L(Landroid/view/View;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onClick()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lׅ/k81;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    check-cast v0, Lׅ/k81;

    .line 16
    .line 17
    invoke-interface {v0}, Lׅ/k81;->getPrefHost()Lׅ/l81;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance v3, Lׅ/q0;

    .line 24
    .line 25
    const/16 v1, 0x15

    .line 26
    .line 27
    invoke-direct {v3, v1, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Lׅ/js1;

    .line 33
    .line 34
    const v2, 0x7f080636

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual/range {v1 .. v6}, Lׅ/js1;->j(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lׅ/ft0;->S(Landroid/view/View;Landroid/view/ViewGroup;)Lcom/auris/widget/base/FastLayout;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0d03c1

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public setIndent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->X:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOwnDivider(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->x:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSkinOptions(Lcom/auris/audioplayer/plugin/SkinInfo;Lcom/auris/audioplayer/plugin/SkinPageOptions;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->B:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->A:Lcom/auris/audioplayer/plugin/SkinPageOptions;

    .line 4
    .line 5
    return-void
.end method
