.class public final synthetic Lׅ/jq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lcom/auris/audioplayer/preference/SettingsActivity;

.field public final synthetic А:[Z

.field public final synthetic В:Z


# direct methods
.method public synthetic constructor <init>(ZLcom/auris/audioplayer/preference/SettingsActivity;[Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lׅ/jq1;->В:Z

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/jq1;->B:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/jq1;->А:[Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 3

    .line 1
    iget-boolean p1, p0, Lׅ/jq1;->В:Z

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
    goto :goto_0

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
    const-string v0, ":settings:fragment_args_key"

    .line 21
    .line 22
    const-string v1, "bluetooth_disable_absolute_volume"

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    new-instance v2, Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, ":settings:show_fragment_args"

    .line 36
    .line 37
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object v0, p0, Lׅ/jq1;->B:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lׅ/jq1;->А:[Z

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    array-length v1, p1

    .line 51
    if-ne v1, v0, :cond_1

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    aput-boolean v0, p1, v1

    .line 55
    .line 56
    :cond_1
    return v0
.end method
