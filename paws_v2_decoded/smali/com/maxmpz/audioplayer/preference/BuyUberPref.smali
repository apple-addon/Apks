.class public final Lcom/maxmpz/audioplayer/preference/BuyUberPref;
.super Lcom/maxmpz/audioplayer/preference/ProgressPreference;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic m:I


# instance fields
.field public final i:Lׅ/kd;

.field public final j:Landroid/os/Handler;

.field public final k:Lׅ/Н;

.field public l:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p1}, Lׅ/ww0;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    sget-object p2, Lׅ/dk1;->k:Lׅ/dk1;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p2, Lׅ/y31;->k:Lׅ/y31;

    .line 15
    .line 16
    :goto_0
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 17
    .line 18
    new-instance p2, Landroid/os/Handler;

    .line 19
    .line 20
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 25
    .line 26
    .line 27
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->j:Landroid/os/Handler;

    .line 28
    .line 29
    new-instance p2, Lׅ/Н;

    .line 30
    .line 31
    const/16 v0, 0xf

    .line 32
    .line 33
    invoke-direct {p2, v0, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->k:Lׅ/Н;

    .line 37
    .line 38
    new-instance p2, Lׅ/je;

    .line 39
    .line 40
    invoke-direct {p2, p1, p0}, Lׅ/je;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/preference/BuyUberPref;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->j:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->l:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->l:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/kd;->X()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final getIap()Lׅ/kd;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 2
    .line 3
    return-object v0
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

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0669

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->j:Landroid/os/Handler;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->k:Lׅ/Н;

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

.method public final update()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/kd;->O:Z

    .line 4
    .line 5
    const-string v2, "\n"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v4}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x7f080851

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const v3, 0x7f080a43

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {p0, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 65
    .line 66
    .line 67
    new-instance v1, Lׅ/dw1;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const v5, 0x7f0809f7

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-direct {v1, v3}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget v0, v0, Lׅ/kd;->x:I

    .line 91
    .line 92
    const v3, 0x7f0802c4

    .line 93
    .line 94
    .line 95
    if-eq v0, v4, :cond_5

    .line 96
    .line 97
    const/4 v4, 0x2

    .line 98
    if-eq v0, v4, :cond_4

    .line 99
    .line 100
    const/4 v4, 0x7

    .line 101
    if-eq v0, v4, :cond_3

    .line 102
    .line 103
    const/16 v4, 0x8

    .line 104
    .line 105
    if-eq v0, v4, :cond_2

    .line 106
    .line 107
    const/16 v4, 0x9

    .line 108
    .line 109
    if-eq v0, v4, :cond_1

    .line 110
    .line 111
    const/4 v0, 0x0

    .line 112
    goto :goto_0

    .line 113
    :cond_1
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_0

    .line 118
    :cond_2
    const v0, 0x7f0808b4

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    goto :goto_0

    .line 126
    :cond_3
    const v0, 0x7f08030d

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    goto :goto_0

    .line 134
    :cond_4
    const v0, 0x7f080531

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_0

    .line 142
    :cond_5
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    :goto_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-static {v2}, Lׅ/qf0;->Х(Landroid/content/Context;)Lׅ/jz1;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v1, v0, v2}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    return-void
.end method

.method public final В()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->l:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->i:Lׅ/kd;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/kd;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BuyUberPref;->update()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
