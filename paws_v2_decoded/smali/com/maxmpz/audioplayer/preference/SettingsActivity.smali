.class public Lcom/maxmpz/audioplayer/preference/SettingsActivity;
.super Landroid/preference/PreferenceActivity;
.source "_"

# interfaces
.implements Lׅ/xq1;
.implements Lׅ/m81;
.implements Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;
.implements Lׅ/f71;
.implements Lׅ/ss1;
.implements Lׅ/wu0;


# static fields
.field public static final c:Ljava/lang/String;


# instance fields
.field public final A:Landroid/os/Handler;

.field public B:Z

.field public C:Landroid/os/Bundle;

.field public final H:Lׅ/l2;

.field public K:Ljava/lang/String;

.field public O:Ljava/lang/ref/WeakReference;

.field public P:I

.field public X:Z

.field public o:Lׅ/fo1;

.field public p:Z

.field public x:Lׅ/v02;

.field public y:Landroid/content/res/Resources;

.field public О:Ljava/lang/ref/WeakReference;

.field public Р:Lcom/maxmpz/widget/app/B;

.field public final С:Lׅ/eo1;

.field public о:Lׅ/v81;

.field public р:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lׅ/go1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/preference/PreferenceActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Lׅ/l2;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lׅ/l2;-><init>(Landroid/app/Activity;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->H:Lׅ/l2;

    .line 21
    .line 22
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    new-instance v0, Lׅ/eo1;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-direct {v0, p0, v1}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->С:Lׅ/eo1;

    .line 33
    .line 34
    return-void
.end method

.method public static getThemeResId(Landroid/content/Context;)I
    .locals 4

    .line 1
    sget-object v0, Lׅ/p20;->L0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const v2, 0x7f0e02de

    .line 10
    .line 11
    .line 12
    if-eq v0, v1, :cond_4

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    const v3, 0x7f0e02dc

    .line 16
    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    return v3

    .line 21
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v1, 0x1d

    .line 24
    .line 25
    if-lt v0, v1, :cond_1

    .line 26
    .line 27
    return v3

    .line 28
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 37
    .line 38
    and-int/lit8 p0, p0, 0x30

    .line 39
    .line 40
    const/16 v0, 0x10

    .line 41
    .line 42
    if-ne p0, v0, :cond_2

    .line 43
    .line 44
    return v3

    .line 45
    :cond_2
    const/16 v0, 0x20

    .line 46
    .line 47
    if-ne p0, v0, :cond_3

    .line 48
    .line 49
    return v2

    .line 50
    :cond_3
    return v3

    .line 51
    :cond_4
    return v2

    .line 52
    :cond_5
    const p0, 0x7f0e02dd

    .line 53
    .line 54
    .line 55
    return p0
.end method

.method public static isProbablyADarkTheme(Landroid/content/Context;)Z
    .locals 4

    .line 1
    instance-of v0, p0, Landroid/content/ContextWrapper;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Landroid/content/ContextWrapper;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    sget-object v0, Lׅ/p20;->L0:Lׅ/pt1;

    .line 12
    .line 13
    iget v0, v0, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v0, v2, :cond_6

    .line 18
    .line 19
    const/4 v3, 0x2

    .line 20
    if-eq v0, v3, :cond_5

    .line 21
    .line 22
    const/4 v3, 0x3

    .line 23
    if-eq v0, v3, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isSystemUILight(Landroid/content/res/Resources$Theme;)Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 34
    .line 35
    if-ne p0, v0, :cond_1

    .line 36
    .line 37
    return v2

    .line 38
    :cond_1
    return v1

    .line 39
    :cond_2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 40
    .line 41
    const/16 v3, 0x1d

    .line 42
    .line 43
    if-lt v0, v3, :cond_4

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isSystemUILight(Landroid/content/res/Resources$Theme;)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    if-ne p0, v0, :cond_3

    .line 56
    .line 57
    return v2

    .line 58
    :cond_3
    return v1

    .line 59
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 68
    .line 69
    and-int/lit8 p0, p0, 0x30

    .line 70
    .line 71
    const/16 v0, 0x10

    .line 72
    .line 73
    if-ne p0, v0, :cond_5

    .line 74
    .line 75
    return v1

    .line 76
    :cond_5
    return v2

    .line 77
    :cond_6
    return v1
.end method


# virtual methods
.method public final A(Z)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-class p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/app/base/BaseApplication;

    .line 12
    .line 13
    new-instance v0, Landroid/content/Intent;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const-class p1, Lcom/maxmpz/audioplayer/MainActivity;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    const/high16 p1, 0x24000000

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    if-eqz p1, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->О:Ljava/lang/ref/WeakReference;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lׅ/go1;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object p1, v0

    .line 47
    :goto_0
    if-eqz p1, :cond_2

    .line 48
    .line 49
    iget-object v0, p1, Lׅ/go1;->B:Lׅ/yq1;

    .line 50
    .line 51
    :cond_2
    if-eqz v0, :cond_3

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getArguments()Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->b(Landroid/os/Bundle;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/yq1;->р()Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    const p1, 0x7f0d015c

    .line 72
    .line 73
    .line 74
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/4 v4, 0x0

    .line 79
    const/high16 v5, 0x4010000

    .line 80
    .line 81
    const v3, 0x7f0d003e

    .line 82
    .line 83
    .line 84
    move-object v2, p0

    .line 85
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    return-void
.end method

.method public B(Landroid/view/Menu;)V
    .locals 4

    .line 1
    const v0, 0x7f080205

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const v2, 0x7f0d02e7

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-interface {p1, v1, v2, v3, v0}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v0, 0x7f0201b7

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v3}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->attachBaseContext(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSuperResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    instance-of v2, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    check-cast v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 21
    .line 22
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v3, 0x18

    .line 25
    .line 26
    if-lt v2, v3, :cond_0

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-virtual {v0, p1, v1, v3}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H(Landroid/content/Context;Landroid/content/res/Configuration;Z)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v3, 0x2

    .line 34
    if-ne p1, v3, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/16 p1, 0x1e

    .line 41
    .line 42
    if-lt v2, p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->х(Landroid/content/res/Configuration;)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->у()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->y:Landroid/content/res/Resources;

    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->y:Landroid/content/res/Resources;

    .line 59
    .line 60
    return-void
.end method

.method public finish()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getActivityForAlertDialogSupport()Landroid/app/Activity;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getActivityHelper()Lׅ/l2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->H:Lׅ/l2;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlertDialogBuilder()Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getAlertDialogSupport()Lׅ/l81;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->Р:Lcom/maxmpz/widget/app/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/maxmpz/widget/app/B;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/B;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->Р:Lcom/maxmpz/widget/app/B;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->Р:Lcom/maxmpz/widget/app/B;

    .line 13
    .line 14
    return-object v0
.end method

.method public getArguments()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->C:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public getExtraOpenPath()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "obj"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v1, "open_path"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    return-object v1
.end method

.method public getLayoutInflater()Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->о:Lׅ/v81;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/v81;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/v81;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->о:Lׅ/v81;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->о:Lׅ/v81;

    .line 13
    .line 14
    return-object v0
.end method

.method public getMsgBus(I)Lcom/maxmpz/widget/MsgBus;
    .locals 3

    .line 1
    const v0, 0x7f0d015d

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lׅ/wu0;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast v0, Lׅ/wu0;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "app="

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public getPrefHost()Lׅ/g71;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->O:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lׅ/g71;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public final getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->y:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/maxmpz/app/base/BaseApplication;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public getSuperResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "layout_inflater"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public hasSavedState()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->p:Z

    .line 2
    .line 3
    return v0
.end method

.method public final isValidFragment(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-class v0, Lׅ/go1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, p3, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    new-instance v6, Lcom/maxmpz/widget/app/ActivityResult;

    .line 8
    .line 9
    invoke-direct {v6, p0, p1, p2, p3}, Lcom/maxmpz/widget/app/ActivityResult;-><init>(Landroid/app/Activity;IILandroid/content/Intent;)V

    .line 10
    .line 11
    .line 12
    const v3, 0x7f0d04bc

    .line 13
    .line 14
    .line 15
    move-object v2, p0

    .line 16
    move v4, p1

    .line 17
    move v5, p2

    .line 18
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->O:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lׅ/yq1;

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-super {p0, v4, v5, p3}, Landroid/preference/PreferenceActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-super {p0, v4, v5, p3}, Landroid/preference/PreferenceActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/preference/PreferenceActivity;->onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V

    .line 2
    .line 3
    .line 4
    const p2, 0x7f0e0571

    .line 5
    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-virtual {p1, p2, p3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 9
    .line 10
    .line 11
    sget-object p2, Lׅ/p20;->L0:Lׅ/pt1;

    .line 12
    .line 13
    iget p2, p2, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq p2, v2, :cond_4

    .line 19
    .line 20
    const v3, 0x7f0e0574

    .line 21
    .line 22
    .line 23
    if-eq p2, v1, :cond_5

    .line 24
    .line 25
    const v4, 0x7f0e051d

    .line 26
    .line 27
    .line 28
    if-eq p2, v0, :cond_1

    .line 29
    .line 30
    :cond_0
    :goto_0
    const v3, 0x7f0e051d

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 35
    .line 36
    const/16 v5, 0x1d

    .line 37
    .line 38
    if-lt p2, v5, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iget p2, p2, Landroid/content/res/Configuration;->uiMode:I

    .line 50
    .line 51
    and-int/lit8 p2, p2, 0x30

    .line 52
    .line 53
    const/16 v5, 0x10

    .line 54
    .line 55
    if-ne p2, v5, :cond_3

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/16 v5, 0x20

    .line 59
    .line 60
    if-ne p2, v5, :cond_0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    const v3, 0x7f0e0573

    .line 64
    .line 65
    .line 66
    :cond_5
    :goto_1
    invoke-virtual {p1, v3, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 67
    .line 68
    .line 69
    sget-object p2, Lׅ/p20;->M0:Lׅ/pt1;

    .line 70
    .line 71
    iget p2, p2, Lׅ/zf0;->А:I

    .line 72
    .line 73
    if-eq p2, v2, :cond_8

    .line 74
    .line 75
    if-eq p2, v1, :cond_7

    .line 76
    .line 77
    if-eq p2, v0, :cond_6

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_6
    const p3, 0x7f0e0718

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_7
    const p3, 0x7f0e061d

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_8
    const p3, 0x7f0e061c

    .line 89
    .line 90
    .line 91
    :goto_2
    if-eqz p3, :cond_9

    .line 92
    .line 93
    invoke-virtual {p1, p3, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 94
    .line 95
    .line 96
    :cond_9
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const v0, 0x102003f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const v1, 0x102000a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/view/View;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/view/View;

    .line 35
    .line 36
    :cond_0
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public onBackPressed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->В()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A(Z)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onBackPressed()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catch_0
    move-exception v0

    .line 18
    const-string v1, "SettingsActivity"

    .line 19
    .line 20
    const-string v2, ""

    .line 21
    .line 22
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onBuildStartFragmentIntent(Ljava/lang/String;Landroid/os/Bundle;II)Landroid/content/Intent;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/preference/PreferenceActivity;->onBuildStartFragmentIntent(Ljava/lang/String;Landroid/os/Bundle;II)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "no_backstack"

    .line 6
    .line 7
    const/4 p3, 0x1

    .line 8
    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public onContentChanged()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onContentChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const v2, 0x7f0d0183

    .line 9
    .line 10
    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->x:Lׅ/v02;

    .line 19
    .line 20
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lׅ/sv1;

    .line 25
    .line 26
    iget-object v1, v1, Lׅ/sv1;->у:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->K:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    :goto_0
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->p:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    instance-of v5, v4, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 50
    .line 51
    if-eqz v5, :cond_2

    .line 52
    .line 53
    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    :cond_1
    const v4, 0x7f0d015b

    .line 60
    .line 61
    .line 62
    invoke-static {v0, v4}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const v4, 0xf0d0158

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->X:Z

    .line 76
    .line 77
    :cond_2
    const-string v0, "android.intent.category.NOTIFICATION_PREFERENCES"

    .line 78
    .line 79
    invoke-virtual {v3, v0}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    const/16 v4, 0x23

    .line 84
    .line 85
    const/4 v5, 0x0

    .line 86
    const-string v6, "target"

    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    new-instance v0, Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v7, "ui_notify"

    .line 96
    .line 97
    invoke-virtual {v0, v6, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getExtraOpenPath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_7

    .line 111
    .line 112
    invoke-virtual {v0, v4}, Ljava/lang/String;->indexOf(I)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    const/4 v8, -0x1

    .line 117
    if-eq v7, v8, :cond_4

    .line 118
    .line 119
    add-int/lit8 v8, v7, 0x1

    .line 120
    .line 121
    invoke-virtual {v0, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    invoke-virtual {v0, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    goto :goto_1

    .line 130
    :cond_4
    move-object v8, v5

    .line 131
    :goto_1
    if-eqz v0, :cond_5

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_5
    const-string v0, ""

    .line 135
    .line 136
    :goto_2
    const-string v7, "/"

    .line 137
    .line 138
    invoke-virtual {v0, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    array-length v7, v0

    .line 143
    if-lez v7, :cond_6

    .line 144
    .line 145
    aget-object v7, v0, v1

    .line 146
    .line 147
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-nez v7, :cond_6

    .line 152
    .line 153
    aget-object v0, v0, v1

    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-nez v7, :cond_6

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_6
    move-object v0, v5

    .line 167
    goto :goto_5

    .line 168
    :cond_7
    const-string v0, "open"

    .line 169
    .line 170
    invoke-virtual {v3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-nez v7, :cond_c

    .line 179
    .line 180
    const-string v7, "theme"

    .line 181
    .line 182
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    if-eqz v7, :cond_9

    .line 187
    .line 188
    const-string v0, "theme_pak"

    .line 189
    .line 190
    invoke-virtual {v3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_8

    .line 199
    .line 200
    const-string v0, "ui_theme"

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_8
    const-string v0, "ui_theme_opts"

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_9
    const-string v7, "vis"

    .line 207
    .line 208
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    if-eqz v8, :cond_a

    .line 213
    .line 214
    :goto_3
    move-object v0, v7

    .line 215
    goto :goto_4

    .line 216
    :cond_a
    const-string v7, "buy"

    .line 217
    .line 218
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    if-eqz v7, :cond_b

    .line 223
    .line 224
    const-string v0, "buy_methods"

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_b
    const-string v7, "already_purchased"

    .line 228
    .line 229
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_c

    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_c
    move-object v0, v5

    .line 237
    :goto_4
    move-object v8, v5

    .line 238
    :goto_5
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    if-eqz v7, :cond_e

    .line 243
    .line 244
    new-instance v7, Landroid/os/Bundle;

    .line 245
    .line 246
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    invoke-virtual {v7, v9}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v7, v6, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_d

    .line 264
    .line 265
    const-string v0, "hash"

    .line 266
    .line 267
    invoke-virtual {v7, v0, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :cond_d
    move-object v0, v7

    .line 271
    goto :goto_6

    .line 272
    :cond_e
    move-object v0, v5

    .line 273
    :goto_6
    if-eqz v0, :cond_f

    .line 274
    .line 275
    const-string v7, "__search"

    .line 276
    .line 277
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v7

    .line 285
    if-eqz v7, :cond_f

    .line 286
    .line 287
    const/4 v0, 0x1

    .line 288
    goto :goto_7

    .line 289
    :cond_f
    move-object v5, v0

    .line 290
    const/4 v0, 0x0

    .line 291
    :goto_7
    const-string v7, ":android:show_fragment_args"

    .line 292
    .line 293
    const-string v8, "singlepane"

    .line 294
    .line 295
    const-string v9, ":android:show_fragment"

    .line 296
    .line 297
    if-nez v5, :cond_11

    .line 298
    .line 299
    invoke-virtual {v3, v9}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    if-eqz v5, :cond_10

    .line 308
    .line 309
    new-instance v5, Landroid/os/Bundle;

    .line 310
    .line 311
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v5, v6, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    goto :goto_8

    .line 318
    :cond_10
    invoke-virtual {v3, v7}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    :cond_11
    :goto_8
    if-eqz v5, :cond_13

    .line 323
    .line 324
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v6

    .line 328
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    if-eqz v6, :cond_12

    .line 333
    .line 334
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->B:Z

    .line 335
    .line 336
    :cond_12
    sget-object v6, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 337
    .line 338
    invoke-virtual {v3, v9, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v3, v7, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 342
    .line 343
    .line 344
    :cond_13
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    if-eqz v5, :cond_14

    .line 349
    .line 350
    if-eqz v3, :cond_14

    .line 351
    .line 352
    invoke-static {v3}, Lcom/maxmpz/utils/AUtils;->b(Landroid/os/Bundle;)Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    if-eqz v3, :cond_14

    .line 357
    .line 358
    const-string v3, "no_backstack"

    .line 359
    .line 360
    invoke-virtual {v5, v3, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 361
    .line 362
    .line 363
    :cond_14
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 364
    .line 365
    if-lt v3, v4, :cond_15

    .line 366
    .line 367
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    invoke-virtual {v4}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    const/4 v6, 0x3

    .line 376
    invoke-static {v4, v6}, Lׅ/l;->A(Landroid/view/WindowManager$LayoutParams;I)V

    .line 377
    .line 378
    .line 379
    :cond_15
    const/16 v4, 0x1d

    .line 380
    .line 381
    if-lt v3, v4, :cond_16

    .line 382
    .line 383
    sget-object v3, Lׅ/q20;->o0:Lׅ/mt1;

    .line 384
    .line 385
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 386
    .line 387
    if-eqz v3, :cond_16

    .line 388
    .line 389
    invoke-static {p0}, Lׅ/i2;->r(Landroid/app/Activity;)V

    .line 390
    .line 391
    .line 392
    :cond_16
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->onCreate(Landroid/os/Bundle;)V

    .line 393
    .line 394
    .line 395
    if-nez v5, :cond_17

    .line 396
    .line 397
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 398
    .line 399
    .line 400
    return-void

    .line 401
    :cond_17
    iput-object v5, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->C:Landroid/os/Bundle;

    .line 402
    .line 403
    invoke-static {p0}, Lׅ/s21;->Н(Landroid/app/Activity;)Z

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    if-eqz p1, :cond_18

    .line 408
    .line 409
    move-object v4, p0

    .line 410
    goto :goto_9

    .line 411
    :cond_18
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->B:Z

    .line 412
    .line 413
    if-eqz p1, :cond_19

    .line 414
    .line 415
    const p1, 0x7f080693

    .line 416
    .line 417
    .line 418
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setTitle(I)V

    .line 419
    .line 420
    .line 421
    :cond_19
    invoke-virtual {p0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    if-eqz p1, :cond_1a

    .line 426
    .line 427
    invoke-virtual {p1, v2}, Landroid/app/ActionBar;->setDisplayHomeAsUpEnabled(Z)V

    .line 428
    .line 429
    .line 430
    :cond_1a
    iget-object v3, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 431
    .line 432
    const/4 v6, 0x0

    .line 433
    const/4 v7, 0x0

    .line 434
    const v5, 0x7f0d0182

    .line 435
    .line 436
    .line 437
    move-object v8, p0

    .line 438
    move-object v4, p0

    .line 439
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    const p1, 0x1020016

    .line 443
    .line 444
    .line 445
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    if-eqz p1, :cond_1b

    .line 450
    .line 451
    const/16 v2, 0x8

    .line 452
    .line 453
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 454
    .line 455
    .line 456
    :cond_1b
    if-eqz v0, :cond_1c

    .line 457
    .line 458
    new-instance p1, Lׅ/eo1;

    .line 459
    .line 460
    invoke-direct {p1, p0, v1}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 461
    .line 462
    .line 463
    const-wide/16 v0, 0x88

    .line 464
    .line 465
    iget-object v2, v4, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 466
    .line 467
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 468
    .line 469
    .line 470
    :cond_1c
    :goto_9
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "AlwaysShowAction"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->А(Landroid/view/Menu;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->B(Landroid/view/Menu;)V

    .line 5
    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->B:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final onDestroy()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    const v2, 0x7f0d0189

    .line 6
    .line 7
    .line 8
    move-object v5, p0

    .line 9
    move-object v1, p0

    .line 10
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 14
    .line 15
    iput-object v0, v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    iget-boolean v0, v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->B:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "__prefs"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lׅ/l3;

    .line 32
    .line 33
    invoke-virtual {v0}, Lׅ/l3;->В()V

    .line 34
    .line 35
    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 38
    .line 39
    .line 40
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onDestroy()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onIsMultiPane()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x19

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-static {p0, p1, p2, v0}, Lׅ/lz1;->A(Landroid/app/Activity;ILandroid/view/KeyEvent;Lcom/maxmpz/widget/StateBus;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_1
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x19

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-static {p0, p1, p2, v0}, Lׅ/lz1;->A(Landroid/app/Activity;ILandroid/view/KeyEvent;Lcom/maxmpz/widget/StateBus;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_1
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceActivity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const v2, 0x7f0d0184

    .line 9
    .line 10
    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x102002c

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v3, v2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->requestClose(ZZ)V

    .line 13
    .line 14
    .line 15
    return v3

    .line 16
    :cond_0
    const v1, 0x7f0d02e7

    .line 17
    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, v2, v3}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->requestClose(ZZ)V

    .line 22
    .line 23
    .line 24
    return v3

    .line 25
    :cond_1
    const v1, 0x7f0d03c6

    .line 26
    .line 27
    .line 28
    if-ne v0, v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->Х()V

    .line 31
    .line 32
    .line 33
    return v3

    .line 34
    :cond_2
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final onPause()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    const v2, 0x7f0d0187

    .line 6
    .line 7
    .line 8
    move-object v5, p0

    .line 9
    move-object v1, p0

    .line 10
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onPause()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->O:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lׅ/yq1;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2, p3}, Lׅ/yq1;->с(I[Ljava/lang/String;[I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/preference/PreferenceActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->onRestoreInstanceState(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    const-string v0, "SettingsActivity"

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onResume()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const v2, 0x7f0d0186

    .line 9
    .line 10
    .line 11
    move-object v5, p0

    .line 12
    move-object v1, p0

    .line 13
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onStart()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->registerLastStartedNonTempActivity(Landroid/app/Activity;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->registerLastStartedActivity(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f0d0033

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, v0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const v3, 0x7f0d0185

    .line 29
    .line 30
    .line 31
    move-object v6, p0

    .line 32
    move-object v2, p0

    .line 33
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    iget-object v0, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->x:Lׅ/v02;

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object v1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->K:Ljava/lang/String;

    .line 47
    .line 48
    check-cast v0, Lׅ/sv1;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v1, v0}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    iget-object v0, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->y:Landroid/content/res/Resources;

    .line 59
    .line 60
    iget-object v1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->x:Lׅ/v02;

    .line 61
    .line 62
    check-cast v1, Lׅ/sv1;

    .line 63
    .line 64
    iget-object v1, v1, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 65
    .line 66
    iget-object v1, v1, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v1, Landroid/content/res/Resources;

    .line 69
    .line 70
    if-ne v0, v1, :cond_1

    .line 71
    .line 72
    :cond_0
    iget v0, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->P:I

    .line 73
    .line 74
    invoke-static {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getThemeResId(Landroid/content/Context;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eq v0, v1, :cond_2

    .line 79
    .line 80
    :cond_1
    iget-object v0, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 81
    .line 82
    iget-object v1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->С:Lׅ/eo1;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 85
    .line 86
    .line 87
    const-wide/16 v3, 0x30

    .line 88
    .line 89
    invoke-virtual {v0, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 90
    .line 91
    .line 92
    :cond_2
    return-void
.end method

.method public final onStop()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setMediaController(Landroid/media/session/MediaController;)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Landroid/preference/PreferenceActivity;->onStop()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const v3, 0x7f0d0188

    .line 13
    .line 14
    .line 15
    move-object v6, p0

    .line 16
    move-object v2, p0

    .line 17
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public requestClose(ZZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->С:Lׅ/eo1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A(Z)V

    .line 12
    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const p1, 0x7f0d015c

    .line 17
    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    const v2, 0x7f0d02ef

    .line 26
    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    move-object v1, p0

    .line 30
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public setTheme(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getThemeResId(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->P:I

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->setTheme(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public startActivity(Landroid/content/Intent;)V
    .locals 6

    if-eqz p1, :cond_5

    .line 2
    const-string v0, "android.intent.action.VIEW"

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.android.browser.application_id"

    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string v0, "confirm"

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 5
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    .line 6
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->O:Ljava/lang/ref/WeakReference;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lׅ/yq1;

    goto :goto_0

    :cond_1
    move-object v2, v3

    :goto_0
    if-eqz v2, :cond_2

    .line 7
    invoke-virtual {v0}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    move-result-object v4

    .line 8
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v0}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 9
    invoke-virtual {v0}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 10
    iget-object v5, v2, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    invoke-static {v5, v4}, Lׅ/yq1;->Н(Landroid/preference/Preference;Ljava/lang/CharSequence;)Landroid/preference/Preference;

    move-result-object v4

    if-eqz v4, :cond_2

    .line 11
    invoke-virtual {v2, v4}, Lׅ/yq1;->r(Landroid/preference/Preference;)V

    move-object v0, v3

    :cond_2
    if-eqz v0, :cond_4

    .line 12
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/В;->A(Landroid/app/Activity;Landroid/content/Intent;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_1

    .line 13
    :cond_3
    invoke-static {p0, v0, v1}, Lcom/maxmpz/widget/app/В;->x(Landroid/content/Context;Landroid/net/Uri;I)Z

    :cond_4
    :goto_1
    return-void

    .line 14
    :cond_5
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 15
    :try_start_0
    invoke-super {p0, p1}, Landroid/preference/PreferenceActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 16
    const-string v0, "SettingsActivity"

    const-string v1, ""

    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to open: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceActivity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;I)V
    .locals 7

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-super {p0, p1, p2}, Landroid/preference/PreferenceActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    move-object p1, v0

    .line 10
    const-string v0, "SettingsActivity"

    .line 11
    .line 12
    const-string v1, ""

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "Failed to open: "

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 41
    .line 42
    .line 43
    if-ltz p2, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-static {p0, p2, p1, v0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->р:Lcom/maxmpz/widget/MsgBus;

    .line 51
    .line 52
    new-instance v6, Lcom/maxmpz/widget/app/ActivityResult;

    .line 53
    .line 54
    invoke-direct {v6, p0, p2, p1, v0}, Lcom/maxmpz/widget/app/ActivityResult;-><init>(Landroid/app/Activity;IILandroid/content/Intent;)V

    .line 55
    .line 56
    .line 57
    const v3, 0x7f0d04bc

    .line 58
    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    move-object v2, p0

    .line 62
    move v4, p2

    .line 63
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    return-void
.end method

.method public startPreferencePanel(Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/CharSequence;Landroid/app/Fragment;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p5, p6}, Landroid/preference/PreferenceActivity;->startWithFragment(Ljava/lang/String;Landroid/os/Bundle;Landroid/app/Fragment;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public tryToHideKeyboard()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->х()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public А(Landroid/view/Menu;)V
    .locals 3

    .line 1
    const v0, 0x7f0d03c6

    .line 2
    .line 3
    .line 4
    const v1, 0x7f08093b

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {p1, v2, v0, v2, v1}, Landroid/view/Menu;->add(IIII)Landroid/view/MenuItem;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x2

    .line 13
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 14
    .line 15
    .line 16
    const v0, 0x7f020348

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final В()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, v0, Lׅ/fo1;->B:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->О:Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/go1;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/app/Fragment;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    const v4, 0x102000a

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Landroid/widget/ListView;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v2, v3

    .line 38
    :goto_0
    const/4 v4, 0x0

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->х()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iget-object v5, v0, Lׅ/fo1;->A:Landroid/view/View;

    .line 52
    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    invoke-virtual {v5}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const/high16 v6, 0x3f800000    # 1.0f

    .line 60
    .line 61
    invoke-virtual {v5, v6}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    const/high16 v6, 0x437a0000    # 250.0f

    .line 66
    .line 67
    float-to-int v6, v6

    .line 68
    int-to-long v6, v6

    .line 69
    invoke-virtual {v5, v6, v7}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-virtual {v2, v4}, Landroid/app/ActionBar;->setHideOffset(I)V

    .line 77
    .line 78
    .line 79
    iget v0, v0, Lׅ/fo1;->В:F

    .line 80
    .line 81
    invoke-virtual {v2, v0}, Landroid/app/ActionBar;->setElevation(F)V

    .line 82
    .line 83
    .line 84
    iget-object v0, v1, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 85
    .line 86
    new-instance v2, Lׅ/ul0;

    .line 87
    .line 88
    const/16 v5, 0x1b

    .line 89
    .line 90
    invoke-direct {v2, v5, v1}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/high16 v1, 0x3e800000    # 0.25f

    .line 94
    .line 95
    invoke-virtual {v0, v4, v1, v4, v2}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 96
    .line 97
    .line 98
    invoke-static {p0}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0}, Lׅ/l2;->А()V

    .line 105
    .line 106
    .line 107
    :cond_4
    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 108
    .line 109
    return-void
.end method

.method public final Х()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v2, p0

    .line 6
    goto/16 :goto_2

    .line 7
    .line 8
    :cond_0
    const v0, 0x7f0d0037

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0d03ca

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    if-nez v11, :cond_1

    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    const/4 v1, 0x0

    .line 35
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-string v4, "action_bar_container"

    .line 40
    .line 41
    const-string v5, "id"

    .line 42
    .line 43
    const-string v6, "android"

    .line 44
    .line 45
    invoke-virtual {v3, v4, v5, v6}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    :try_start_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 56
    .line 57
    const/16 v5, 0x1c

    .line 58
    .line 59
    if-lt v4, v5, :cond_2

    .line 60
    .line 61
    const/4 v4, 0x1

    .line 62
    invoke-virtual {v3, v4}, Landroid/view/View;->forceHasOverlappingRendering(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    nop

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_0
    invoke-virtual {v3}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4, v0}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-wide/16 v5, 0xfa

    .line 77
    .line 78
    invoke-virtual {v4, v5, v6}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->start()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catchall_1
    nop

    .line 87
    move-object v3, v1

    .line 88
    :cond_3
    :goto_1
    invoke-virtual {v11}, Landroid/app/ActionBar;->getElevation()F

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-nez v3, :cond_4

    .line 93
    .line 94
    invoke-virtual {v11}, Landroid/app/ActionBar;->getHeight()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-virtual {v11, v5}, Landroid/app/ActionBar;->setHideOffset(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v11, v0}, Landroid/app/ActionBar;->setElevation(F)V

    .line 102
    .line 103
    .line 104
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const v5, 0x7f0400dc

    .line 109
    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-virtual {v0, v5, v1, v6}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    move-object v9, v0

    .line 117
    check-cast v9, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 118
    .line 119
    new-instance v0, Lׅ/bd;

    .line 120
    .line 121
    const/4 v5, 0x3

    .line 122
    invoke-direct {v0, v5, p0}, Lׅ/bd;-><init>(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    const v5, 0x7f0d0582

    .line 126
    .line 127
    .line 128
    invoke-virtual {v9, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    const v5, 0x7f0d0583

    .line 136
    .line 137
    .line 138
    invoke-virtual {v9, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    .line 144
    .line 145
    const v0, 0x7f0d0581

    .line 146
    .line 147
    .line 148
    invoke-virtual {v9, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 153
    .line 154
    const v5, 0x7f0d0216

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lcom/maxmpz/widget/base/EditText;

    .line 162
    .line 163
    const v5, 0x1020002

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    check-cast v5, Landroid/view/ViewGroup;

    .line 171
    .line 172
    new-instance v6, Landroid/view/ViewGroup$LayoutParams;

    .line 173
    .line 174
    const/4 v7, -0x1

    .line 175
    invoke-direct {v6, v7, v7}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5, v9, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 179
    .line 180
    .line 181
    iget-object v5, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->О:Ljava/lang/ref/WeakReference;

    .line 182
    .line 183
    if-eqz v5, :cond_5

    .line 184
    .line 185
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    check-cast v5, Lׅ/go1;

    .line 190
    .line 191
    if-eqz v5, :cond_5

    .line 192
    .line 193
    invoke-virtual {v5}, Landroid/app/Fragment;->getView()Landroid/view/View;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    if-eqz v5, :cond_5

    .line 198
    .line 199
    const v1, 0x102000a

    .line 200
    .line 201
    .line 202
    invoke-virtual {v5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Landroid/widget/ListView;

    .line 207
    .line 208
    :cond_5
    move-object v10, v1

    .line 209
    new-instance v7, Lׅ/gr0;

    .line 210
    .line 211
    const/4 v12, 0x3

    .line 212
    move-object v8, v2

    .line 213
    invoke-direct/range {v7 .. v12}, Lׅ/gr0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 214
    .line 215
    .line 216
    iget-object v1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->A:Landroid/os/Handler;

    .line 217
    .line 218
    invoke-virtual {v1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 219
    .line 220
    .line 221
    new-instance v1, Lׅ/fo1;

    .line 222
    .line 223
    invoke-direct {v1, v4, v3, v9, v0}, Lׅ/fo1;-><init>(FLandroid/view/View;Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;Lcom/maxmpz/widget/base/EditText;)V

    .line 224
    .line 225
    .line 226
    iput-object v1, v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 227
    .line 228
    invoke-static {p0}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    if-eqz v0, :cond_6

    .line 233
    .line 234
    invoke-virtual {v0}, Lׅ/l2;->B()V

    .line 235
    .line 236
    .line 237
    :cond_6
    :goto_2
    return-void
.end method

.method public final х()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, v0, Lׅ/fo1;->А:Lcom/maxmpz/widget/base/EditText;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 9
    .line 10
    .line 11
    const-string v1, "input_method"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v1, v0, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    :catchall_0
    :goto_0
    return-void
.end method
