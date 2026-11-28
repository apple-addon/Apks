.class public abstract Lcom/maxmpz/widget/app/BasePowerWidgetActivity;
.super Landroid/app/Activity;
.source "_"

# interfaces
.implements Lׅ/wb;
.implements Lׅ/m81;
.implements Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;
.implements Lׅ/wu0;
.implements Lׅ/s62;


# instance fields
.field public final A:Lׅ/l2;

.field public B:Lׅ/v81;

.field public H:Z

.field public K:Lcom/maxmpz/widget/MsgBus;

.field public P:Lׅ/u62;

.field public X:Lcom/maxmpz/widget/app/B;

.field public p:Landroid/os/Bundle;

.field public x:Lׅ/v02;

.field public final y:Lׅ/zb;

.field public Р:Z

.field public р:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/l2;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/l2;-><init>(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A:Lׅ/l2;

    .line 10
    .line 11
    new-instance v0, Lׅ/zb;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lׅ/zb;-><init>(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->y:Lׅ/zb;

    .line 17
    .line 18
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    return-void
.end method

.method public static addParentActivityIntentInfo(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 3

    .line 1
    const-string v0, "EXTRA_PARENT_SYSTEMUI_NAVBAR_COLOR"

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x23

    .line 6
    .line 7
    if-ge v1, v2, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroid/view/Window;->getNavigationBarColor()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    const/16 v2, 0x1c

    .line 21
    .line 22
    if-lt v1, v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroid/view/Window;->getNavigationBarDividerColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    nop

    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isSystemUILight(Landroid/content/res/Resources$Theme;)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    const-string v0, "EXTRA_PARENT_SYSTEMUI_NAVBAR_IS_LIGHT"

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {p1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method public static isSystemUILight(Landroid/content/res/Resources$Theme;)Ljava/lang/Boolean;
    .locals 3

    .line 1
    sget-object v0, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 2
    .line 3
    const v1, 0x1010451

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {p0, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 14
    .line 15
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/16 v1, 0x7f

    .line 20
    .line 21
    if-gt p0, v1, :cond_1

    .line 22
    .line 23
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 24
    .line 25
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-gt p0, v1, :cond_1

    .line 30
    .line 31
    iget p0, v0, Landroid/util/TypedValue;->data:I

    .line 32
    .line 33
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-le p0, v1, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_1
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    const/4 p0, 0x0

    .line 47
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/Throwable;Lcom/maxmpz/widget/app/BasePowerWidgetActivity;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "__ThemeManager"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/v02;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Lׅ/v02;->A(Ljava/lang/Throwable;Landroid/app/Activity;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const-string p1, "BasePowerWidgetActivity"

    .line 20
    .line 21
    const-string p2, "Killing process due to critical resource failure !themeManager"

    .line 22
    .line 23
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-static {p1}, Landroid/os/Process;->killProcess(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public abstract B(Lׅ/v02;Landroid/content/res/Resources$Theme;)V
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->attachBaseContext(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-class v1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    check-cast v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->y()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 25
    .line 26
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    const/16 v3, 0x18

    .line 29
    .line 30
    if-lt v2, v3, :cond_5

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSuperResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget v4, v3, Landroid/content/res/Configuration;->orientation:I

    .line 45
    .line 46
    const/4 v5, 0x1

    .line 47
    const/4 v6, 0x2

    .line 48
    if-ne v4, v6, :cond_1

    .line 49
    .line 50
    iget v4, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 51
    .line 52
    int-to-float v4, v4

    .line 53
    iget v7, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 54
    .line 55
    int-to-float v7, v7

    .line 56
    div-float/2addr v4, v7

    .line 57
    const v7, 0x3fb33333    # 1.4f

    .line 58
    .line 59
    .line 60
    cmpg-float v4, v4, v7

    .line 61
    .line 62
    if-gez v4, :cond_1

    .line 63
    .line 64
    iput v5, v3, Landroid/content/res/Configuration;->orientation:I

    .line 65
    .line 66
    :cond_1
    const/16 v4, 0x1e

    .line 67
    .line 68
    if-lt v2, v4, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->К(Landroid/content/res/Configuration;)Z

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-virtual {v0, p1, v3, v5}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->H(Landroid/content/Context;Landroid/content/res/Configuration;Z)I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eq p1, v6, :cond_4

    .line 78
    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    if-eq v3, v1, :cond_3

    .line 82
    .line 83
    iget p1, v3, Landroid/content/res/Configuration;->orientation:I

    .line 84
    .line 85
    iget v5, v1, Landroid/content/res/Configuration;->orientation:I

    .line 86
    .line 87
    if-ne p1, v5, :cond_4

    .line 88
    .line 89
    iget p1, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 90
    .line 91
    iget v5, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 92
    .line 93
    if-ne p1, v5, :cond_4

    .line 94
    .line 95
    iget p1, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 96
    .line 97
    iget v1, v1, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 98
    .line 99
    if-eq p1, v1, :cond_3

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    if-lt v2, v4, :cond_5

    .line 103
    .line 104
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->х(Landroid/content/res/Configuration;)Z

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    :goto_0
    invoke-virtual {v0, v3}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->y()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 116
    .line 117
    :cond_5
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
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A:Lׅ/l2;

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
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->X:Lcom/maxmpz/widget/app/B;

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
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->X:Lcom/maxmpz/widget/app/B;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->X:Lcom/maxmpz/widget/app/B;

    .line 13
    .line 14
    return-object v0
.end method

.method public getBackButtonHelper()Lׅ/zb;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->y:Lׅ/zb;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInOutSaveState()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->p:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLayoutInflater()Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/v81;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/v81;-><init>(Landroid/content/ContextWrapper;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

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
    iget-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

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

.method public final getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getSuperResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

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
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Lׅ/v81;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lׅ/v81;-><init>(Landroid/content/ContextWrapper;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B:Lׅ/v81;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-super {p0, p1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public getViewCache()Lׅ/u62;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->P:Lׅ/u62;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/u62;

    .line 6
    .line 7
    invoke-direct {v0}, Lׅ/u62;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->P:Lׅ/u62;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public isActivityResumed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->H:Z

    .line 2
    .line 3
    return v0
.end method

.method public isActivityStarted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->Р:Z

    .line 2
    .line 3
    return v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    new-instance v5, Lcom/maxmpz/widget/app/ActivityResult;

    .line 7
    .line 8
    invoke-direct {v5, p0, p1, p2, p3}, Lcom/maxmpz/widget/app/ActivityResult;-><init>(Landroid/app/Activity;IILandroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    const v2, 0x7f0d04bc

    .line 12
    .line 13
    .line 14
    move-object v1, p0

    .line 15
    move v3, p1

    .line 16
    move v4, p2

    .line 17
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->x:Lׅ/v02;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->B(Lׅ/v02;Landroid/content/res/Resources$Theme;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onBackPressed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->y:Lׅ/zb;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-boolean v1, Lׅ/zb;->Р:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v2, 0x21

    .line 13
    .line 14
    if-lt v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    iget-boolean v1, v0, Lׅ/zb;->K:Z

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/zb;->y:Lׅ/zl0;

    .line 22
    .line 23
    iget v1, v0, Lׅ/bx;->A:I

    .line 24
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    :goto_0
    const/4 v2, -0x1

    .line 28
    if-ge v2, v1, :cond_2

    .line 29
    .line 30
    iget-object v2, v0, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, [Lׅ/xb;

    .line 33
    .line 34
    aget-object v2, v2, v1

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-interface {v2}, Lׅ/xb;->s0()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    :goto_1
    invoke-virtual {v0}, Lׅ/zl0;->y()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    :goto_2
    invoke-super {p0}, Landroid/app/Activity;->onBackPressed()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 6

    .line 1
    iget v0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->р:Landroid/content/res/Resources;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getSuperResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 23
    .line 24
    .line 25
    iget v2, p1, Landroid/content/res/Configuration;->orientation:I

    .line 26
    .line 27
    const v3, 0x3fb33333    # 1.4f

    .line 28
    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    if-ne v2, v4, :cond_1

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget v5, v1, Landroid/content/res/Configuration;->orientation:I

    .line 36
    .line 37
    if-ne v5, v4, :cond_1

    .line 38
    .line 39
    cmpg-float v4, v0, v3

    .line 40
    .line 41
    if-gez v4, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 v4, 0x1

    .line 48
    if-ne v2, v4, :cond_2

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    .line 53
    .line 54
    if-ne v1, v4, :cond_2

    .line 55
    .line 56
    cmpl-float v0, v0, v3

    .line 57
    .line 58
    if-lez v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_1
    invoke-super {p0, p1}, Landroid/app/Activity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public onContentChanged()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onContentChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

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
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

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
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->p:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const v3, 0x7f0d0182

    .line 24
    .line 25
    .line 26
    move-object v6, p0

    .line 27
    move-object v2, p0

    .line 28
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onDestroy()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->H:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->Р:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const v3, 0x7f0d0189

    .line 11
    .line 12
    .line 13
    move-object v6, p0

    .line 14
    move-object v2, p0

    .line 15
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 19
    .line 20
    iput-object v0, v2, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, v2, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->p:Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    const v2, 0x7f0d0184

    .line 12
    .line 13
    .line 14
    move-object v5, p0

    .line 15
    move-object v1, p0

    .line 16
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onPause()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->H:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const v3, 0x7f0d0187

    .line 9
    .line 10
    .line 11
    move-object v6, p0

    .line 12
    move-object v2, p0

    .line 13
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onResume()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->H:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const v3, 0x7f0d0186

    .line 12
    .line 13
    .line 14
    move-object v6, p0

    .line 15
    move-object v2, p0

    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->p:Landroid/os/Bundle;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const v2, 0x7f0d018a

    .line 8
    .line 9
    .line 10
    move-object v5, p0

    .line 11
    move-object v1, p0

    .line 12
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStart()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->Р:Z

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const v3, 0x7f0d0185

    .line 12
    .line 13
    .line 14
    move-object v6, p0

    .line 15
    move-object v2, p0

    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onStop()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->H:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->Р:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->K:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const v3, 0x7f0d0188

    .line 11
    .line 12
    .line 13
    move-object v6, p0

    .line 14
    move-object v2, p0

    .line 15
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setTheme(I)V
    .locals 3

    .line 1
    const-string p1, "BasePowerWidgetActivity"

    .line 2
    .line 3
    const-string v0, "bad SKIN themeId for me="

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->x:Lׅ/v02;

    .line 14
    .line 15
    check-cast v1, Lׅ/sv1;

    .line 16
    .line 17
    iget-object v1, v1, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-nez v1, :cond_1

    .line 26
    .line 27
    new-instance v1, Ljava/lang/RuntimeException;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1, p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A(Ljava/lang/Throwable;Lcom/maxmpz/widget/app/BasePowerWidgetActivity;)V

    .line 45
    .line 46
    .line 47
    const-string v0, "Killing process due to critical resource failure"

    .line 48
    .line 49
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-super {p0, v1}, Landroid/app/Activity;->setTheme(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :goto_1
    const-string v1, "Skin failure"

    .line 67
    .line 68
    invoke-static {p1, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0, p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A(Ljava/lang/Throwable;Lcom/maxmpz/widget/app/BasePowerWidgetActivity;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public startActivity(Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/app/В;->А(Lcom/maxmpz/widget/app/BasePowerWidgetActivity;Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "http"

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    const-string v1, "https"

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-static {p0, v0, p1}, Lcom/maxmpz/widget/app/В;->x(Landroid/content/Context;Landroid/net/Uri;I)Z

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final А(Landroid/content/res/Resources$Theme;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Landroid/view/Display;->getRoundedCorner(I)Landroid/view/RoundedCorner;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/RoundedCorner;->getRadius()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    const v0, 0x7f01082e

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/maxmpz/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    sget-object v0, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 40
    .line 41
    const v1, 0x7f01020a

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 45
    .line 46
    .line 47
    iget v1, v0, Landroid/util/TypedValue;->resourceId:I

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1, v1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 52
    .line 53
    .line 54
    const v1, 0x7f010209

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 58
    .line 59
    .line 60
    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-virtual {p1, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    new-instance p1, Lcom/maxmpz/widget/base/BadSkinException;

    .line 69
    .line 70
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v1, "bad BasePoweruiStyles attr for me="

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_2
    new-instance p1, Lcom/maxmpz/widget/base/BadSkinException;

    .line 89
    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v1, "bad TopPoweruiStyles attr for me="

    .line 93
    .line 94
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1
.end method

.method public final В(Lׅ/v02;Ljava/lang/String;Landroid/content/res/Resources$Theme;)V
    .locals 11

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    sget-object v1, Lׅ/m91;->k0:[I

    .line 4
    .line 5
    invoke-virtual {p3, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x1

    .line 15
    invoke-virtual {v1, v4, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const/4 v6, 0x4

    .line 20
    invoke-virtual {v1, v6, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    const/4 v7, 0x3

    .line 25
    invoke-virtual {v1, v7, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 30
    .line 31
    .line 32
    if-eqz v3, :cond_a

    .line 33
    .line 34
    if-eqz v5, :cond_9

    .line 35
    .line 36
    invoke-virtual {p3, v5, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    const-string v1, "ThemeManager"

    .line 43
    .line 44
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v5

    .line 58
    invoke-static {v1, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 59
    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    :goto_0
    invoke-static {v5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    :cond_0
    new-instance v8, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v9, "dialog_"

    .line 79
    .line 80
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/16 v9, 0x2e

    .line 84
    .line 85
    invoke-virtual {v5, v9}, Ljava/lang/String;->lastIndexOf(I)I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    add-int/2addr v9, v4

    .line 90
    invoke-virtual {v5, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    if-eqz p2, :cond_1

    .line 98
    .line 99
    invoke-virtual {v8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    :cond_1
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    iget-object p1, p1, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const-string v9, "attr"

    .line 117
    .line 118
    invoke-virtual {v8, v5, v9, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    const-string v8, " for activity="

    .line 123
    .line 124
    if-nez p1, :cond_2

    .line 125
    .line 126
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v9, "getDialogTheme no dialog attr="

    .line 129
    .line 130
    invoke-direct {p1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    :goto_1
    const/4 p1, 0x0

    .line 150
    goto :goto_2

    .line 151
    :cond_2
    sget-object v9, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    invoke-virtual {v10, p1, v9, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_4

    .line 162
    .line 163
    iget p1, v9, Landroid/util/TypedValue;->resourceId:I

    .line 164
    .line 165
    if-eqz p1, :cond_3

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    const-string v9, "getDialogTheme style=0 for attr="

    .line 171
    .line 172
    invoke-direct {p1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    const-string v9, "getDialogTheme can\'t resolve attr="

    .line 195
    .line 196
    invoke-direct {p1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    goto :goto_1

    .line 216
    :goto_2
    if-eqz p1, :cond_8

    .line 217
    .line 218
    invoke-virtual {p3, p1, v2}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p3, v3, v4}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 229
    .line 230
    const/16 v1, 0x23

    .line 231
    .line 232
    if-ge p2, v1, :cond_7

    .line 233
    .line 234
    const-string v1, "EXTRA_PARENT_SYSTEMUI_NAVBAR_COLOR"

    .line 235
    .line 236
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-eqz v3, :cond_5

    .line 241
    .line 242
    :try_start_1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 243
    .line 244
    .line 245
    move-result-object p3

    .line 246
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    invoke-virtual {p3, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 251
    .line 252
    .line 253
    const/16 p3, 0x1d

    .line 254
    .line 255
    if-lt p2, p3, :cond_7

    .line 256
    .line 257
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    const-string p3, "EXTRA_PARENT_SYSTEMUI_NAVBAR_DIVIDER_COLOR"

    .line 262
    .line 263
    invoke-virtual {p1, p3, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    invoke-virtual {p2, p1}, Landroid/view/Window;->setNavigationBarColor(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :catchall_1
    move-exception p1

    .line 272
    const-string p2, "BasePowerWidgetActivity"

    .line 273
    .line 274
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_5
    if-eqz v6, :cond_7

    .line 279
    .line 280
    if-eqz v7, :cond_7

    .line 281
    .line 282
    const-string p2, "EXTRA_PARENT_SYSTEMUI_NAVBAR_IS_LIGHT"

    .line 283
    .line 284
    invoke-virtual {p1, p2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_7

    .line 289
    .line 290
    invoke-virtual {p1, p2, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 291
    .line 292
    .line 293
    move-result p1

    .line 294
    invoke-static {p3}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isSystemUILight(Landroid/content/res/Resources$Theme;)Ljava/lang/Boolean;

    .line 295
    .line 296
    .line 297
    move-result-object p2

    .line 298
    if-eqz p2, :cond_7

    .line 299
    .line 300
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 301
    .line 302
    .line 303
    move-result p2

    .line 304
    if-eq p2, p1, :cond_7

    .line 305
    .line 306
    if-eqz p1, :cond_6

    .line 307
    .line 308
    goto :goto_3

    .line 309
    :cond_6
    move v6, v7

    .line 310
    :goto_3
    invoke-virtual {p3, v6, v4}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 311
    .line 312
    .line 313
    :cond_7
    :goto_4
    return-void

    .line 314
    :cond_8
    new-instance p1, Lcom/maxmpz/widget/base/BadSkinException;

    .line 315
    .line 316
    new-instance p3, Ljava/lang/StringBuilder;

    .line 317
    .line 318
    const-string v0, "bad dialogThemeId for me="

    .line 319
    .line 320
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    const-string v0, " suffix="

    .line 327
    .line 328
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object p2

    .line 338
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw p1

    .line 342
    :cond_9
    new-instance p1, Lcom/maxmpz/widget/base/BadSkinException;

    .line 343
    .line 344
    new-instance p2, Ljava/lang/StringBuilder;

    .line 345
    .line 346
    const-string p3, "bad BasePoweruiStyles for me="

    .line 347
    .line 348
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw p1

    .line 362
    :cond_a
    new-instance p1, Lcom/maxmpz/widget/base/BadSkinException;

    .line 363
    .line 364
    new-instance p2, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    const-string p3, "bad DialogForcedStyle for me="

    .line 367
    .line 368
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object p2

    .line 378
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    throw p1
.end method

.method public final х(I)Z
    .locals 5

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 13
    .line 14
    const/high16 v1, -0x80000000

    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    .line 29
    const/16 v3, 0x23

    .line 30
    .line 31
    if-lt v2, v3, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p1}, Landroid/view/Window;->getNavigationBarColor()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/high16 v4, -0x1000000

    .line 39
    .line 40
    and-int/2addr v3, v4

    .line 41
    if-eq v3, v4, :cond_1

    .line 42
    .line 43
    or-int/lit16 v1, v1, 0x200

    .line 44
    .line 45
    :cond_1
    invoke-virtual {p1}, Landroid/view/Window;->getStatusBarColor()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    and-int/2addr p1, v4

    .line 50
    if-eq p1, v4, :cond_2

    .line 51
    .line 52
    or-int/lit16 v1, v1, 0x400

    .line 53
    .line 54
    :cond_2
    :goto_0
    const/16 p1, 0x1a

    .line 55
    .line 56
    if-ne v2, p1, :cond_3

    .line 57
    .line 58
    const p1, 0x7f010473

    .line 59
    .line 60
    .line 61
    invoke-static {p0, p1}, Lcom/maxmpz/utils/AUtils;->t(Landroid/content/Context;I)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    or-int/lit8 v1, v1, 0x10

    .line 68
    .line 69
    :cond_3
    or-int/lit16 p1, v1, 0x100

    .line 70
    .line 71
    invoke-virtual {v0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    :cond_4
    const/4 p1, 0x1

    .line 75
    return p1

    .line 76
    :catch_0
    move-exception p1

    .line 77
    invoke-virtual {p0, p1, p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->A(Ljava/lang/Throwable;Lcom/maxmpz/widget/app/BasePowerWidgetActivity;)V

    .line 78
    .line 79
    .line 80
    const/4 p1, 0x0

    .line 81
    return p1
.end method
