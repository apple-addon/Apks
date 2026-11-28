.class public Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;
.super Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;
.source "MusicApp"


# instance fields
.field public k:Landroidx/preference/Preference;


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

.method public static e1(Landroidx/fragment/app/t;Landroidx/preference/Preference;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p1, Landroidx/preference/Preference;->x:Ljava/lang/String;

    .line 3
    .line 4
    const v2, 0x7f1400e3

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_0

    .line 18
    .line 19
    :cond_0
    const v1, 0x7f1400e6

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object p1, p1, Landroidx/preference/Preference;->x:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    sget p1, LOa/o;->a:I

    .line 35
    .line 36
    new-instance p1, Ljava/lang/Thread;

    .line 37
    .line 38
    new-instance v1, LOa/j;

    .line 39
    .line 40
    invoke-direct {v1, p0, v0}, LOa/j;-><init>(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    const v1, 0x7f1400e8

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    sget p1, LOa/o;->a:I

    .line 64
    .line 65
    new-instance p1, Ljava/lang/Thread;

    .line 66
    .line 67
    new-instance v0, LOa/l;

    .line 68
    .line 69
    invoke-direct {v0, p0}, LOa/l;-><init>(Landroidx/fragment/app/t;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_2
    const v1, 0x7f1400e5

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    sget p1, LOa/o;->a:I

    .line 93
    .line 94
    new-instance p1, Ljava/lang/Thread;

    .line 95
    .line 96
    new-instance v1, LOa/k;

    .line 97
    .line 98
    invoke-direct {v1, p0, v0}, LOa/k;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    invoke-direct {p1, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_3
    const v0, 0x7f1400e4

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_4

    .line 120
    .line 121
    invoke-static {p0}, LOa/o;->d(Landroidx/fragment/app/t;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_4
    const v0, 0x7f1400e7

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_5

    .line 137
    .line 138
    sget p1, LOa/o;->a:I

    .line 139
    .line 140
    new-instance p1, Ljava/lang/Thread;

    .line 141
    .line 142
    new-instance v0, LOa/n;

    .line 143
    .line 144
    invoke-direct {v0, p0}, LOa/n;-><init>(Landroidx/fragment/app/t;)V

    .line 145
    .line 146
    .line 147
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 151
    .line 152
    .line 153
    :cond_5
    :goto_0
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/b;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Landroidx/preference/b;->b:LW4/f;

    .line 5
    .line 6
    const v0, 0x7f1400c4

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p1, LW4/f;->f:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p1, LW4/f;->c:Landroid/content/SharedPreferences;

    .line 17
    .line 18
    const p1, 0x7f18001e

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/preference/b;->d1(I)V

    .line 22
    .line 23
    .line 24
    const p1, 0x7f1400e7

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, Landroidx/preference/b;->r0(Ljava/lang/String;)Landroidx/preference/Preference;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/settings/fragment/r;

    .line 38
    .line 39
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings/fragment/r;-><init>(Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;Landroidx/preference/Preference;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p1, Landroidx/preference/Preference;->f:Landroidx/preference/Preference$d;

    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x23

    .line 5
    .line 6
    if-eq p1, p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->k:Landroidx/preference/Preference;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->k:Landroidx/preference/Preference;

    .line 24
    .line 25
    invoke-static {p1, p0}, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->e1(Landroidx/fragment/app/t;Landroidx/preference/Preference;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method
