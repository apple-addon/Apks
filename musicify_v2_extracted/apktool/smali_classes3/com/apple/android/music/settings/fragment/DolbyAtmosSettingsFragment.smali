.class public final Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;
.super Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;
.source "MusicApp"

# interfaces
.implements Landroidx/preference/Preference$c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;",
        "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;",
        "Landroidx/preference/Preference$c;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public k:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final E(Landroidx/preference/Preference;Ljava/io/Serializable;)V
    .locals 5

    .line 1
    const-string v0, "preference"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x1

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    check-cast p1, Landroidx/preference/CheckBoxPreference;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroidx/preference/TwoStatePreference;->H(Z)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;->k:Ljava/util/ArrayList;

    .line 27
    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroidx/preference/CheckBoxPreference;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    iget-object v2, v1, Landroidx/preference/Preference;->x:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v3, p1, Landroidx/preference/Preference;->x:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_2

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-virtual {v1, v2}, Landroidx/preference/TwoStatePreference;->H(Z)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_1

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Landroidx/preference/TwoStatePreference;->H(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_1

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->values()[Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;->k:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    aget-object v1, v2, v1

    .line 92
    .line 93
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setDolbyAtmosState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/b;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Landroidx/preference/b;->b:LW4/f;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string v0, "com.apple.android.music.playback_preferences"

    .line 9
    .line 10
    iput-object v0, p1, LW4/f;->f:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p1, LW4/f;->c:Landroid/content/SharedPreferences;

    .line 14
    .line 15
    :cond_0
    const p1, 0x7f180011

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/preference/b;->d1(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "getDolbyAtmosState(...)"

    .line 30
    .line 31
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const v0, 0x7f140082

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Landroidx/preference/b;->r0(Ljava/lang/String;)Landroidx/preference/Preference;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference"

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast v0, Landroidx/preference/CheckBoxPreference;

    .line 51
    .line 52
    const v2, 0x7f140081

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p0, v2}, Landroidx/preference/b;->r0(Ljava/lang/String;)Landroidx/preference/Preference;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast v2, Landroidx/preference/CheckBoxPreference;

    .line 67
    .line 68
    const v3, 0x7f140085

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p0, v3}, Landroidx/preference/b;->r0(Ljava/lang/String;)Landroidx/preference/Preference;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    check-cast v3, Landroidx/preference/CheckBoxPreference;

    .line 83
    .line 84
    filled-new-array {v0, v2, v3}, [Landroidx/preference/CheckBoxPreference;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;->k:Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-static {}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->values()[Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0, p1}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;->k:Ljava/util/ArrayList;

    .line 103
    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v1, 0x0

    .line 111
    move v2, v1

    .line 112
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_3

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    check-cast v3, Landroidx/preference/CheckBoxPreference;

    .line 123
    .line 124
    if-eqz v3, :cond_1

    .line 125
    .line 126
    if-ne v2, p1, :cond_2

    .line 127
    .line 128
    const/4 v4, 0x1

    .line 129
    goto :goto_1

    .line 130
    :cond_2
    move v4, v1

    .line 131
    :goto_1
    invoke-virtual {v3, v4}, Landroidx/preference/TwoStatePreference;->H(Z)V

    .line 132
    .line 133
    .line 134
    iput-object p0, v3, Landroidx/preference/Preference;->e:Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;

    .line 135
    .line 136
    add-int/lit8 v2, v2, 0x1

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    return-void
.end method
