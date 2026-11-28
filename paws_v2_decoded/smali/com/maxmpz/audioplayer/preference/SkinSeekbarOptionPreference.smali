.class public final Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;
.super Lcom/maxmpz/audioplayer/preference/SeekbarPreference;
.source "_"

# interfaces
.implements Lׅ/an1;


# instance fields
.field public i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

.field public j:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public k:Z

.field public l:Z

.field public m:Lׅ/c20;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v0, 0x1a

    .line 7
    .line 8
    if-lt p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public final getPersistedFloat(F)F
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->shouldPersist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_0
    iget-object v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 17
    .line 18
    iget v3, v1, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 19
    .line 20
    int-to-float v3, v3

    .line 21
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 22
    .line 23
    div-float/2addr v3, v1

    .line 24
    invoke-virtual {v0, v2, v3}, Lׅ/l20;->getFloat(Ljava/lang/String;F)F

    .line 25
    .line 26
    .line 27
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    return p1

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    const-string v1, "SkinSeekbarOptionPreference"

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    float-to-int p1, p1

    .line 40
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->getPersistedInt(I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    int-to-float p1, p1

    .line 45
    return p1

    .line 46
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget p1, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 51
    .line 52
    int-to-float p1, p1

    .line 53
    iget v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 54
    .line 55
    div-float/2addr p1, v0

    .line 56
    :cond_2
    return p1
.end method

.method public final getPersistedInt(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->shouldPersist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 17
    .line 18
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1}, Lׅ/l20;->getInt(Ljava/lang/String;I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget p1, v0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 30
    .line 31
    :cond_2
    return p1
.end method

.method public getSharedPreferences()Landroid/content/SharedPreferences;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onAttachedToActivity()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->j:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setDependency(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-super {p0}, Landroid/preference/Preference;->onAttachedToActivity()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->k:Z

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
    const v1, 0x7f010c23

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->z(Landroid/content/Context;I)I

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
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->l:Z

    .line 49
    .line 50
    invoke-static {p1, v0}, Lׅ/ls0;->W(Landroid/view/View;Z)V

    .line 51
    .line 52
    .line 53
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
    invoke-static {v0, p1}, Lׅ/ls0;->b0(Landroid/view/View;Landroid/view/ViewGroup;)Lcom/maxmpz/widget/base/FastLayout;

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

.method public final persistFloat(F)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->shouldPersist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->getPersistedFloat(F)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    cmpl-float v0, p1, v0

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    iget-boolean v2, v0, Lׅ/l20;->А:Z

    .line 26
    .line 27
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 28
    .line 29
    if-eqz v3, :cond_5

    .line 30
    .line 31
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 32
    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    new-instance v3, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 v3, 0x0

    .line 43
    :goto_0
    iget-object v4, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 44
    .line 45
    iget-object v4, v4, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 46
    .line 47
    if-nez v4, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-virtual {v0, v4, p1}, Lׅ/l20;->B(Ljava/lang/String;F)Lׅ/f20;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    if-eqz v3, :cond_4

    .line 59
    .line 60
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_1
    invoke-virtual {v0}, Lׅ/l20;->Н()V

    .line 64
    .line 65
    .line 66
    :cond_5
    sget-object p1, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 67
    .line 68
    new-instance v0, Lׅ/pi1;

    .line 69
    .line 70
    const/16 v2, 0x16

    .line 71
    .line 72
    invoke-direct {v0, v2, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const-wide/16 v2, 0x20

    .line 76
    .line 77
    invoke-virtual {p1, v0, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 78
    .line 79
    .line 80
    return v1
.end method

.method public final persistInt(I)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->shouldPersist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    not-int v0, p1

    .line 17
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->getPersistedInt(I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x1

    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-boolean v2, v0, Lׅ/l20;->А:Z

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 33
    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    new-instance v3, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 v3, 0x0

    .line 44
    :goto_0
    iget-object v4, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 45
    .line 46
    iget-object v4, v4, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 47
    .line 48
    if-nez v4, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-virtual {v0, p1, v4}, Lׅ/l20;->Х(ILjava/lang/String;)Lׅ/g20;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_4
    :goto_1
    invoke-virtual {v0}, Lׅ/l20;->Н()V

    .line 65
    .line 66
    .line 67
    sget-object p1, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 68
    .line 69
    new-instance v0, Lׅ/pi1;

    .line 70
    .line 71
    const/16 v2, 0x16

    .line 72
    .line 73
    invoke-direct {v0, v2, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const-wide/16 v2, 0x20

    .line 77
    .line 78
    invoke-virtual {p1, v0, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_5
    :goto_2
    const/4 p1, 0x0

    .line 83
    return p1
.end method

.method public scrollToThisForKey(Ljava/lang/CharSequence;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public setIndent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->k:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOwnDivider(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->l:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->i:Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->j:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SkinSeekbarOptionPreference;->m:Lׅ/c20;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p3, p1}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->C:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary2(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->O:Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->Р:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->О:Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->H:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->о:Ljava/lang/String;

    .line 42
    .line 43
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->P:Ljava/lang/String;

    .line 44
    .line 45
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 46
    .line 47
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->p:F

    .line 48
    .line 49
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 50
    .line 51
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->A:I

    .line 52
    .line 53
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Р:I

    .line 54
    .line 55
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->X:I

    .line 56
    .line 57
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->p:I

    .line 58
    .line 59
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->K:I

    .line 60
    .line 61
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->р:F

    .line 62
    .line 63
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->y:F

    .line 64
    .line 65
    iget p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->P:I

    .line 66
    .line 67
    iput p2, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->x:I

    .line 68
    .line 69
    iget-boolean p2, p3, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->o:Z

    .line 70
    .line 71
    if-eqz p2, :cond_0

    .line 72
    .line 73
    const p2, 0x7f0204ff

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->р:Landroid/graphics/drawable/Drawable;

    .line 81
    .line 82
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " key="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, " persistent="

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/preference/Preference;->isPersistent()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method
