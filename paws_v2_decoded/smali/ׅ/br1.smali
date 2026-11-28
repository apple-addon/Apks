.class public final synthetic Lׅ/br1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic A:Landroid/content/pm/PackageInfo;

.field public final synthetic B:Lׅ/cr1;

.field public final synthetic А:Landroid/content/pm/PackageManager;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cr1;Landroid/content/pm/PackageManager;Landroid/content/pm/PackageInfo;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/br1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/br1;->B:Lׅ/cr1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/br1;->А:Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/br1;->A:Landroid/content/pm/PackageInfo;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 2

    .line 1
    iget p1, p0, Lׅ/br1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/br1;->А:Landroid/content/pm/PackageManager;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/br1;->A:Landroid/content/pm/PackageInfo;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/br1;->B:Lׅ/cr1;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    :try_start_0
    iget-object v1, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    const-string v0, "SettingsHelperGeneral"

    .line 29
    .line 30
    const-string v1, ""

    .line 31
    .line 32
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :goto_0
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :pswitch_0
    iget-object p1, p0, Lׅ/br1;->А:Landroid/content/pm/PackageManager;

    .line 38
    .line 39
    iget-object v0, p0, Lׅ/br1;->A:Landroid/content/pm/PackageInfo;

    .line 40
    .line 41
    iget-object v1, p0, Lׅ/br1;->B:Lׅ/cr1;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object v1, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 47
    .line 48
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catchall_1
    move-exception p1

    .line 59
    const-string v0, "SettingsHelperGeneral"

    .line 60
    .line 61
    const-string v1, ""

    .line 62
    .line 63
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :goto_1
    const/4 p1, 0x1

    .line 67
    return p1

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
