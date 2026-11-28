.class public Lcom/maxmpz/audioplayer/preference/SettingsActivityManageSpace;
.super Lcom/maxmpz/audioplayer/preference/SettingsActivity;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/Menu;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "open_path"

    .line 8
    .line 9
    const-string v2, "space"

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->onCreate(Landroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->X:Z

    .line 19
    .line 20
    return-void
.end method

.method public final А(Landroid/view/Menu;)V
    .locals 0

    .line 1
    return-void
.end method
