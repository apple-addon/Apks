.class public final synthetic Lׅ/uo1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final synthetic А:[Z

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;[ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/uo1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/uo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/uo1;->А:[Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 3

    .line 1
    iget p1, p0, Lׅ/uo1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "android.settings.SOUND_SETTINGS"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    new-instance v0, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, ":settings:fragment_args_key"

    .line 22
    .line 23
    const-string v2, "bluetooth_disable_absolute_volume"

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, ":settings:show_fragment_args"

    .line 29
    .line 30
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lׅ/uo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lׅ/uo1;->А:[Z

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    array-length v1, p1

    .line 44
    if-ne v1, v0, :cond_0

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    aput-boolean v0, p1, v1

    .line 48
    .line 49
    :cond_0
    return v0

    .line 50
    :pswitch_0
    new-instance p1, Landroid/content/Intent;

    .line 51
    .line 52
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 53
    .line 54
    .line 55
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 56
    .line 57
    const/16 v1, 0x1f

    .line 58
    .line 59
    if-lt v0, v1, :cond_1

    .line 60
    .line 61
    const-string v0, "android.settings.BLUETOOTH_SETTINGS"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const-string v0, "android.oneplus.EARPHONE_MODE_SETTINGS"

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string v0, ":settings:fragment_args_key"

    .line 73
    .line 74
    const-string v1, "bluetooth_volume_switch"

    .line 75
    .line 76
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 77
    .line 78
    .line 79
    new-instance v2, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string v0, ":settings:show_fragment_args"

    .line 88
    .line 89
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object v0, p0, Lׅ/uo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 93
    .line 94
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lׅ/uo1;->А:[Z

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    if-eqz p1, :cond_2

    .line 101
    .line 102
    array-length v1, p1

    .line 103
    if-ne v1, v0, :cond_2

    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    aput-boolean v0, p1, v1

    .line 107
    .line 108
    :cond_2
    return v0

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
