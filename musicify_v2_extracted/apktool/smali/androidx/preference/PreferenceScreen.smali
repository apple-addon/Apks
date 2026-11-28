.class public final Landroidx/preference/PreferenceScreen;
.super Landroidx/preference/PreferenceGroup;
.source "MusicApp"


# instance fields
.field public final v0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const v0, 0x7f040483

    .line 2
    .line 3
    .line 4
    const v1, 0x101008b

    .line 5
    .line 6
    .line 7
    invoke-static {p1, v0, v1}, Lm2/i;->a(Landroid/content/Context;II)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-direct {p0, p1, p2, v0}, Landroidx/preference/PreferenceGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Landroidx/preference/PreferenceScreen;->v0:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final w()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/preference/Preference;->y:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/preference/Preference;->H:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/preference/PreferenceGroup;->q0:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object p0, p0, Landroidx/preference/Preference;->b:LW4/f;

    .line 19
    .line 20
    iget-object p0, p0, LW4/f;->j:Landroidx/preference/b;

    .line 21
    .line 22
    if-eqz p0, :cond_4

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    move-object v1, p0

    .line 26
    :goto_0
    if-nez v0, :cond_2

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    instance-of v2, v1, Landroidx/preference/b$f;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    move-object v0, v1

    .line 35
    check-cast v0, Landroidx/preference/b$f;

    .line 36
    .line 37
    invoke-interface {v0}, Landroidx/preference/b$f;->a()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    if-nez v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    instance-of v1, v1, Landroidx/preference/b$f;

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroidx/preference/b$f;

    .line 61
    .line 62
    invoke-interface {v0}, Landroidx/preference/b$f;->a()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    :cond_3
    if-nez v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    instance-of v0, v0, Landroidx/preference/b$f;

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Landroidx/preference/b$f;

    .line 81
    .line 82
    invoke-interface {p0}, Landroidx/preference/b$f;->a()Z

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    return-void
.end method
