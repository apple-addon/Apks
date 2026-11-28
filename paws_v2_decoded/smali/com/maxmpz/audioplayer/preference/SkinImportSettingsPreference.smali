.class public final Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;
.super Lcom/maxmpz/audioplayer/preference/SkinActionPreference;
.source "_"

# interfaces
.implements Lׅ/m2;


# instance fields
.field public x:Lׅ/iv1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f080707

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0106ed

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setIcon(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public onActivityDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;->x:Lׅ/iv1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/pv1;->В()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;->x:Lׅ/iv1;

    .line 10
    .line 11
    return-void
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

.method public final onClick()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->getSkinInfo()Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v3

    .line 22
    :goto_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    instance-of v4, v2, Lׅ/f71;

    .line 31
    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    check-cast v2, Lׅ/f71;

    .line 36
    .line 37
    invoke-interface {v2}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    :goto_1
    if-eqz v0, :cond_5

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_2
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;->x:Lׅ/iv1;

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2}, Lׅ/pv1;->В()V

    .line 53
    .line 54
    .line 55
    :cond_3
    new-instance v2, Lׅ/iv1;

    .line 56
    .line 57
    invoke-direct {v2, v1, v0, v3}, Lׅ/iv1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/g71;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Lׅ/pv1;->В()V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0d015b

    .line 64
    .line 65
    .line 66
    invoke-static {v1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, v2, Lׅ/pv1;->X:Lcom/maxmpz/widget/MsgBus;

    .line 71
    .line 72
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 73
    .line 74
    .line 75
    new-instance v0, Lׅ/dz0;

    .line 76
    .line 77
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 78
    .line 79
    const/16 v4, 0x1d

    .line 80
    .line 81
    if-lt v3, v4, :cond_4

    .line 82
    .line 83
    const-string v3, "application/json"

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    const-string v3, "application/*"

    .line 87
    .line 88
    :goto_2
    invoke-direct {v0, v3}, Lׅ/dz0;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v1, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/dz0;)Z

    .line 92
    .line 93
    .line 94
    iput-object v2, p0, Lcom/maxmpz/audioplayer/preference/SkinImportSettingsPreference;->x:Lׅ/iv1;

    .line 95
    .line 96
    :cond_5
    :goto_3
    return-void
.end method
