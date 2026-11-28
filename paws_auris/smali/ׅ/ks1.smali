.class public final Lׅ/ks1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public j:I

.field public k:Landroid/widget/ShareActionProvider;

.field public l:Landroid/content/Intent;

.field public final m:Lׅ/q0;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160015

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Lׅ/q0;

    .line 8
    .line 9
    const/16 p2, 0x13

    .line 10
    .line 11
    invoke-direct {p1, p2, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/ks1;->m:Lׅ/q0;

    .line 15
    .line 16
    return-void
.end method

.method public static F()Ljava/lang/String;
    .locals 9

    .line 1
    sget-object v0, Lׅ/e51;->В:Lׅ/e51;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/e51;->В()[Lׅ/zx1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    array-length v2, v0

    .line 13
    if-lez v2, :cond_1

    .line 14
    .line 15
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 16
    .line 17
    const-string v3, "HH:mm:ss.SSS"

    .line 18
    .line 19
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 20
    .line 21
    invoke-direct {v2, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Ljava/util/Date;

    .line 25
    .line 26
    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    array-length v5, v0

    .line 31
    if-ge v4, v5, :cond_1

    .line 32
    .line 33
    aget-object v5, v0, v4

    .line 34
    .line 35
    iget-wide v6, v5, Lׅ/zx1;->х:J

    .line 36
    .line 37
    iget-object v8, v5, Lׅ/zx1;->A:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v3, v6, v7}, Ljava/util/Date;->setTime(J)V

    .line 40
    .line 41
    .line 42
    const-string v6, "==================\n"

    .line 43
    .line 44
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const/16 v6, 0x20

    .line 55
    .line 56
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v7, v5, Lׅ/zx1;->B:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    iget-object v5, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const/16 v5, 0xa

    .line 73
    .line 74
    if-eqz v8, :cond_0

    .line 75
    .line 76
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    :cond_0
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    add-int/lit8 v4, v4, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method


# virtual methods
.method public final G()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/preference/PreferenceGroup;->removeAll()V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lׅ/e51;->В:Lׅ/e51;

    .line 9
    .line 10
    invoke-virtual {v1}, Lׅ/e51;->В()[Lׅ/zx1;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    array-length v3, v1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-lez v3, :cond_2

    .line 22
    .line 23
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 24
    .line 25
    const-string v5, "HH:mm:ss.SSS"

    .line 26
    .line 27
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 28
    .line 29
    invoke-direct {v3, v5, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 30
    .line 31
    .line 32
    new-instance v5, Ljava/util/Date;

    .line 33
    .line 34
    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    move-object v8, v4

    .line 39
    const/4 v7, 0x0

    .line 40
    :goto_0
    array-length v9, v1

    .line 41
    if-ge v7, v9, :cond_1

    .line 42
    .line 43
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 44
    .line 45
    .line 46
    aget-object v8, v1, v7

    .line 47
    .line 48
    new-instance v9, Lcom/auris/audioplayer/preference/LargeRawTextPreference;

    .line 49
    .line 50
    invoke-direct {v9, v0, v4}, Lcom/auris/audioplayer/preference/LargeRawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 51
    .line 52
    .line 53
    iget-wide v10, v8, Lׅ/zx1;->х:J

    .line 54
    .line 55
    iget-object v12, v8, Lׅ/zx1;->A:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v5, v10, v11}, Ljava/util/Date;->setTime(J)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const/16 v10, 0x20

    .line 68
    .line 69
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v11, v8, Lׅ/zx1;->B:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v8, v8, Lׅ/zx1;->А:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    if-eqz v12, :cond_0

    .line 86
    .line 87
    const/16 v8, 0xa

    .line 88
    .line 89
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-virtual {v9, v8}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 100
    .line 101
    .line 102
    iget-object v8, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 103
    .line 104
    invoke-virtual {v8, v9}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 105
    .line 106
    .line 107
    add-int/lit8 v7, v7, 0x1

    .line 108
    .line 109
    move-object v8, v9

    .line 110
    goto :goto_0

    .line 111
    :cond_1
    if-eqz v8, :cond_3

    .line 112
    .line 113
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 114
    .line 115
    new-instance v1, Lׅ/ka;

    .line 116
    .line 117
    const/16 v2, 0x1c

    .line 118
    .line 119
    invoke-direct {v1, p0, v2, v8}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const-wide/16 v2, 0x20

    .line 123
    .line 124
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_2
    new-instance v1, Lcom/auris/audioplayer/preference/LargeRawTextPreference;

    .line 129
    .line 130
    invoke-direct {v1, v0, v4}, Lcom/auris/audioplayer/preference/LargeRawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 131
    .line 132
    .line 133
    const v0, 0x7f080005

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setSummary(I)V

    .line 137
    .line 138
    .line 139
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 142
    .line 143
    .line 144
    :cond_3
    :goto_1
    sget-object v0, Lׅ/e51;->В:Lׅ/e51;

    .line 145
    .line 146
    monitor-enter v0

    .line 147
    :try_start_0
    sget v1, Lׅ/e51;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    .line 149
    monitor-exit v0

    .line 150
    iput v1, p0, Lׅ/ks1;->j:I

    .line 151
    .line 152
    return-void

    .line 153
    :catchall_0
    move-exception v1

    .line 154
    monitor-exit v0

    .line 155
    throw v1
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ks1;->m:Lׅ/q0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lׅ/js1;->O()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ks1;->m:Lׅ/q0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lׅ/js1;->o()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final t()V
    .locals 0

    .line 1
    return-void
.end method

.method public final О(Landroid/view/Menu;)V
    .locals 5

    .line 1
    const v0, 0x7f0d042b

    .line 2
    .line 3
    .line 4
    const v1, 0x7f08014e

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {p1, v2, v0, v2, v1}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 20
    .line 21
    .line 22
    const v0, 0x7f0d0378

    .line 23
    .line 24
    .line 25
    const v3, 0x7f08017a

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v2, v0, v2, v3}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroid/widget/ShareActionProvider;

    .line 42
    .line 43
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 44
    .line 45
    invoke-direct {v0, v3}, Landroid/widget/ShareActionProvider;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lׅ/ks1;->k:Landroid/widget/ShareActionProvider;

    .line 49
    .line 50
    new-instance v0, Landroid/content/Intent;

    .line 51
    .line 52
    const-string v3, "android.intent.action.SEND"

    .line 53
    .line 54
    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 58
    .line 59
    const-string v3, "text/plain"

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 65
    .line 66
    const-string v3, "android.intent.extra.TEXT"

    .line 67
    .line 68
    const-string v4, ""

    .line 69
    .line 70
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lׅ/ks1;->k:Landroid/widget/ShareActionProvider;

    .line 74
    .line 75
    iget-object v3, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 76
    .line 77
    invoke-virtual {v0, v3}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 78
    .line 79
    .line 80
    const v0, 0x7f0d0377

    .line 81
    .line 82
    .line 83
    const v3, 0x7f0808c4

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v2, v0, v2, v3}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1, v2}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lׅ/ks1;->k:Landroid/widget/ShareActionProvider;

    .line 94
    .line 95
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionProvider(Landroid/view/ActionProvider;)Landroid/view/MenuItem;

    .line 96
    .line 97
    .line 98
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 99
    .line 100
    .line 101
    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final С()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/ks1;->G()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ks1;->m:Lׅ/q0;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v2, 0xfa

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, Lׅ/js1;->o()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final о(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d042b

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Lׅ/e51;->В:Lׅ/e51;

    .line 11
    .line 12
    monitor-enter p1

    .line 13
    :try_start_0
    sget-object v0, Lׅ/e51;->B:Lׅ/oy;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/oy;->clear()V

    .line 16
    .line 17
    .line 18
    sget v0, Lׅ/e51;->A:I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    add-int/2addr v0, v1

    .line 22
    sput v0, Lׅ/e51;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p1

    .line 25
    invoke-virtual {p0}, Lׅ/ks1;->G()V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    monitor-exit p1

    .line 31
    throw v0

    .line 32
    :cond_0
    const v0, 0x7f0d0378

    .line 33
    .line 34
    .line 35
    if-ne p1, v0, :cond_1

    .line 36
    .line 37
    invoke-static {}, Lׅ/ks1;->F()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 42
    .line 43
    const-string v1, "clipboard"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/content/ClipboardManager;

    .line 50
    .line 51
    invoke-static {p1, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const v0, 0x7f0d0377

    .line 60
    .line 61
    .line 62
    if-ne p1, v0, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Lׅ/ks1;->k:Landroid/widget/ShareActionProvider;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    iget-object p1, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 69
    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    invoke-static {}, Lׅ/ks1;->F()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object v0, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 77
    .line 78
    const-string v1, "android.intent.extra.SUBJECT"

    .line 79
    .line 80
    iget-object v2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 81
    .line 82
    const v3, 0x7f080577

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 93
    .line 94
    const-string v1, "android.intent.extra.TEXT"

    .line 95
    .line 96
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lׅ/ks1;->k:Landroid/widget/ShareActionProvider;

    .line 100
    .line 101
    iget-object v0, p0, Lׅ/ks1;->l:Landroid/content/Intent;

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 107
    return p1
.end method
