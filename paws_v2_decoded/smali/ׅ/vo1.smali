.class public final synthetic Lׅ/vo1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final synthetic А:[Z

.field public final synthetic В:Z


# direct methods
.method public synthetic constructor <init>(ZLcom/maxmpz/audioplayer/preference/SettingsActivity;[Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/vo1;->В:Z

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/vo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/vo1;->А:[Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 3

    .line 1
    iget-boolean p1, p0, Lׅ/vo1;->В:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v0, "android.settings.BLUETOOTH_SETTINGS"

    .line 8
    .line 9
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 14
    .line 15
    const-string v0, "android.settings.APPLICATION_DEVELOPMENT_SETTINGS"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v1, 0x25

    .line 23
    .line 24
    if-lt v0, v1, :cond_1

    .line 25
    .line 26
    const-string v0, "bluetooth_development_settings"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string v0, "bluetooth_disable_absolute_volume"

    .line 30
    .line 31
    :goto_0
    const-string v1, ":settings:fragment_args_key"

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    new-instance v2, Landroid/os/Bundle;

    .line 37
    .line 38
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, ":settings:show_fragment_args"

    .line 45
    .line 46
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    :goto_1
    iget-object v0, p0, Lׅ/vo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lׅ/vo1;->А:[Z

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    array-length v1, p1

    .line 60
    if-ne v1, v0, :cond_2

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    aput-boolean v0, p1, v1

    .line 64
    .line 65
    :cond_2
    return v0
.end method
