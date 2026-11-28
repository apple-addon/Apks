.class public final Lׅ/r31;
.super Lׅ/ud;
.source "_"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "0634f220-ddd4-11db-a0fc-0002a5d5c51b"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    const-string v0, "37cc2c00-dddd-11db-8577-0002a5d5c51b"

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 9
    .line 10
    .line 11
    const-string v0, "46D279D9-9BE7-453D-9D7C-EF937F675587"

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lׅ/r31;->В(Landroid/content/Context;Z)V

    .line 3
    .line 4
    .line 5
    new-instance v1, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v2, "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL"

    .line 8
    .line 9
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "android.media.extra.PACKAGE_NAME"

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string v2, "android.media.extra.CONTENT_TYPE"

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    iget v2, p0, Lׅ/ud;->B:I

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    const-string v4, "android.media.extra.AUDIO_SESSION"

    .line 34
    .line 35
    invoke-virtual {v1, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    move-object p1, v2

    .line 48
    :cond_1
    nop

    .line 49
    instance-of v2, p1, Landroid/app/Activity;

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    move-object v2, p1

    .line 54
    check-cast v2, Landroid/app/Activity;

    .line 55
    .line 56
    invoke-virtual {v2, v1, v3}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    const/high16 v2, 0x10000000

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_1
    const-string v2, "PlatformFx"

    .line 70
    .line 71
    const-string v3, ""

    .line 72
    .line 73
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 74
    .line 75
    .line 76
    const v1, 0x7f0805b6

    .line 77
    .line 78
    .line 79
    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final А(Landroid/content/Context;Z)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-string p2, "android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p2, "android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION"

    .line 9
    .line 10
    :goto_0
    invoke-direct {v0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p2, "android.media.extra.PACKAGE_NAME"

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const-string p2, "android.media.extra.CONTENT_TYPE"

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    const-string p2, "android.media.extra.AUDIO_SESSION"

    .line 29
    .line 30
    iget v1, p0, Lׅ/ud;->B:I

    .line 31
    .line 32
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final В(Landroid/content/Context;Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/ud;->В:Z

    .line 2
    .line 3
    if-eq p2, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lׅ/p20;->q:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lׅ/r31;->А(Landroid/content/Context;Z)V

    .line 15
    .line 16
    .line 17
    iput-boolean p2, p0, Lׅ/ud;->В:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object p2, v0

    .line 22
    iput-boolean v1, p0, Lׅ/ud;->В:Z

    .line 23
    .line 24
    const-string v0, "PlatformFx"

    .line 25
    .line 26
    const-string v2, ""

    .line 27
    .line 28
    invoke-static {v0, v2, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-boolean p2, p0, Lׅ/ud;->В:Z

    .line 32
    .line 33
    sget-object v0, Lׅ/p20;->N1:Lׅ/mt1;

    .line 34
    .line 35
    invoke-virtual {v0, p2}, Lׅ/hh;->у(Z)V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lׅ/p20;->Н:Lׅ/p20;

    .line 39
    .line 40
    invoke-virtual {p2, v1}, Lׅ/m30;->c(Z)V

    .line 41
    .line 42
    .line 43
    const p2, 0x7f0d0036

    .line 44
    .line 45
    .line 46
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    const v2, 0x7f0d0101

    .line 55
    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    move-object v1, p0

    .line 59
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method
