.class public Lcom/auraudio/music/helpers/AcquirePermissionsHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;,
        Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;,
        Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;
    }
.end annotation


# static fields
.field public static final IS_ENABLED_PERMISSIONS_INTRO:Z

.field public static final PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

.field private static final TAG:Ljava/lang/String; = "AcquirePermissionsHelpe"

.field private static final removePermissionsViewFromActivityRunnable:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mHasFailureRequest:Z

.field private mLogger:Lorg/apache/log4j/Logger;

.field private mRxPermissions:Lp9/b;

.field private supportAllFile:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "android.permission.READ_EXTERNAL_STORAGE"

    .line 2
    .line 3
    const-string v1, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$1;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivityRunnable:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    xor-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    sput-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 5
    .line 6
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mLogger:Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->supportAllFile:Z

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    new-instance v0, Lp9/b;

    .line 18
    .line 19
    invoke-direct {v0, p1}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mRxPermissions:Lp9/b;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->lambda$showPermissionTip$0(LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;)Lorg/apache/log4j/Logger;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mLogger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mHasFailureRequest:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mHasFailureRequest:Z

    .line 2
    .line 3
    return p1
.end method

.method public static acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-interface {p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 14
    .line 15
    const-string v1, "android.permission.BLUETOOTH_ADVERTISE"

    .line 16
    .line 17
    const-string v2, "android.permission.BLUETOOTH_SCAN"

    .line 18
    .line 19
    const-string v3, "android.permission.BLUETOOTH_CONNECT"

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, Lp9/b;

    .line 28
    .line 29
    invoke-direct {p2, p0}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 30
    .line 31
    .line 32
    filled-new-array {v3, v2, v1}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p2, v0}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;

    .line 41
    .line 42
    invoke-direct {v0, p0, p1, p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$6;-><init>(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/helpers/c;

    .line 46
    .line 47
    invoke-direct {v1, p0, p1, p3}, Lcom/auraudio/music/helpers/c;-><init>(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    new-instance p1, Lp9/b;

    .line 55
    .line 56
    invoke-direct {p1, p0}, Lp9/b;-><init>(Landroid/app/Activity;)V

    .line 57
    .line 58
    .line 59
    filled-new-array {v3, v2, v1}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p1, p0}, Lp9/b;->n([Ljava/lang/String;)Lja/B;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$7;

    .line 68
    .line 69
    invoke-direct {p1, p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$7;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 70
    .line 71
    .line 72
    new-instance p2, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$8;

    .line 73
    .line 74
    invoke-direct {p2, p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$8;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1, p2}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const v1, 0x1020002

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/view/ViewGroup;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-int/lit8 v2, v2, -0x1

    .line 26
    .line 27
    :goto_0
    if-ltz v2, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const v5, 0x7f0a0673

    .line 38
    .line 39
    .line 40
    if-ne v4, v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    :goto_1
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const v3, 0x7f0d0257

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v2, 0x7f0a08fb

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Landroid/widget/TextView;

    .line 68
    .line 69
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0a08e2

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroid/widget/TextView;

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    sget-object p2, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivityRunnable:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;

    .line 96
    .line 97
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 101
    .line 102
    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p2, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->access$202(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;

    .line 106
    .line 107
    .line 108
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 109
    .line 110
    invoke-direct {p0, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p2, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;->access$302(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    const-wide/16 v1, 0x4e20

    .line 125
    .line 126
    invoke-virtual {p0, p2, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 127
    .line 128
    .line 129
    return-object v0
.end method

.method public static synthetic b(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->lambda$showQuitTip$1(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->lambda$showPermissionTipDialog$3(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static clearBlueSetting(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isHasBlueToothPermission(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "OPTION"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "UAT_SWITCH"

    .line 19
    .line 20
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "LHDC_SEETTING"

    .line 36
    .line 37
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-string v3, "HIBYLINK_OPEN_STATE"

    .line 53
    .line 54
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string v0, "HL_SERVER_START"

    .line 70
    .line 71
    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 76
    .line 77
    .line 78
    :cond_0
    return-void
.end method

.method public static synthetic d(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->lambda$acquireAndroidSBlueToothPermissions$2(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static hasFilePermission()Z
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isNewFilePermission()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/helpers/a;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/PermssionUtils;->lacksPermissions(Landroid/content/Context;[Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    return v0

    .line 38
    :cond_2
    const/4 v0, 0x1

    .line 39
    return v0
.end method

.method public static hasFloatPermission(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ls6/l;->b(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static isHasBlueToothPermission(Landroid/content/Context;)Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    const-string v0, "android.permission.BLUETOOTH_CONNECT"

    .line 9
    .line 10
    invoke-static {p0, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const-string v0, "android.permission.BLUETOOTH_SCAN"

    .line 17
    .line 18
    invoke-static {p0, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "android.permission.BLUETOOTH_ADVERTISE"

    .line 25
    .line 26
    invoke-static {p0, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :cond_1
    :goto_0
    return v2
.end method

.method private static isNewFilePermission()Z
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x1

    .line 24
    const-string v3, "support_all_files"

    .line 25
    .line 26
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    return v0

    .line 31
    :cond_1
    return v2
.end method

.method private static synthetic lambda$acquireAndroidSBlueToothPermissions$2(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-interface {p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onFailed()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method private synthetic lambda$showPermissionTip$0(LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isNewFilePermission()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-string p5, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"

    .line 13
    .line 14
    invoke-direct {p1, p5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p5, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v0, "package:"

    .line 23
    .line 24
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p5

    .line 40
    invoke-static {p5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object p5

    .line 44
    invoke-virtual {p1, p5}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object p5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 48
    .line 49
    invoke-virtual {p5, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    move-exception p1

    .line 54
    new-instance p5, Landroid/content/Intent;

    .line 55
    .line 56
    const-string v1, "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"

    .line 57
    .line 58
    invoke-direct {p5, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p5, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 94
    .line 95
    .line 96
    :try_start_1
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 97
    .line 98
    invoke-virtual {p1, p5}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catch_1
    move-exception p1

    .line 103
    const/4 p5, 0x0

    .line 104
    iput-boolean p5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->supportAllFile:Z

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v1, "support_all_files"

    .line 111
    .line 112
    iget-object v2, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 113
    .line 114
    invoke-virtual {v0, v1, p5, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 115
    .line 116
    .line 117
    sget-object v5, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    .line 118
    .line 119
    const/4 v8, 0x0

    .line 120
    move-object v3, p0

    .line 121
    move-object v4, p2

    .line 122
    move-object v6, p3

    .line 123
    move-object v7, p4

    .line 124
    invoke-virtual/range {v3 .. v8}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Exception;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_0
    sget-object v2, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    .line 136
    .line 137
    const/4 v5, 0x0

    .line 138
    move-object v0, p0

    .line 139
    move-object v1, p2

    .line 140
    move-object v3, p3

    .line 141
    move-object v4, p4

    .line 142
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 143
    .line 144
    .line 145
    :goto_0
    return-void
.end method

.method private static synthetic lambda$showPermissionTipDialog$3(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;->onNext()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showQuitTip$1(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    invoke-static {p0}, Landroid/os/Process;->killProcess(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static removePermissionsViewFromActivity(Landroid/app/Activity;Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const v0, 0x1020002

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Landroid/view/ViewGroup;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->removePermissionsViewFromActivityRunnable:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$RemovePermissionsViewFromActivityRunnable;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public static requestSettingCanDrawOverlays(Landroid/app/Activity;I)V
    .locals 1

    .line 1
    invoke-static {p0}, Ls6/l;->a(Landroid/content/Context;)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0, p1}, Ls6/k;->h(Landroid/app/Activity;Landroid/content/Intent;I)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private showPermissionTip(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11

    .line 1
    new-instance v6, LP6/A;

    .line 2
    .line 3
    const v0, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x5c

    .line 7
    .line 8
    invoke-direct {v6, p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v6, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v1, v6, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    const v2, 0x7f1306da

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    const/high16 v2, 0x41200000    # 10.0f

    .line 39
    .line 40
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v1, v2, v2, v2, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 48
    .line 49
    .line 50
    const/high16 v0, 0x41700000    # 15.0f

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 53
    .line 54
    .line 55
    const v0, -0x777778

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v6, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 65
    .line 66
    const v7, 0x7f0804d7

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    const/4 v8, 0x1

    .line 75
    invoke-virtual {v0, v8}, Landroid/view/View;->setFocusable(Z)V

    .line 76
    .line 77
    .line 78
    iget-object v0, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 79
    .line 80
    const v1, 0x7f13059c

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 84
    .line 85
    .line 86
    iget-object v9, v6, LP6/A;->c:Landroid/widget/TextView;

    .line 87
    .line 88
    new-instance v10, Lcom/auraudio/music/helpers/d;

    .line 89
    .line 90
    move-object v0, v10

    .line 91
    move-object v1, p0

    .line 92
    move-object v2, v6

    .line 93
    move-object v3, p1

    .line 94
    move-object v4, p2

    .line 95
    move-object v5, p3

    .line 96
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/helpers/d;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v9, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    iget-object p2, v6, LP6/A;->e:Landroid/widget/TextView;

    .line 103
    .line 104
    invoke-virtual {p2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 105
    .line 106
    .line 107
    iget-object p2, v6, LP6/A;->e:Landroid/widget/TextView;

    .line 108
    .line 109
    invoke-virtual {p2, v8}, Landroid/view/View;->setFocusable(Z)V

    .line 110
    .line 111
    .line 112
    iget-object p2, v6, LP6/A;->e:Landroid/widget/TextView;

    .line 113
    .line 114
    const p3, 0x7f1300ec

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    .line 118
    .line 119
    .line 120
    iget-object p2, v6, LP6/A;->e:Landroid/widget/TextView;

    .line 121
    .line 122
    new-instance p3, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$1;

    .line 123
    .line 124
    invoke-direct {p3, p0, v6}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$1;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iget-object p2, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 131
    .line 132
    invoke-virtual {p2, v7}, Landroid/view/View;->setBackgroundResource(I)V

    .line 133
    .line 134
    .line 135
    iget-object p2, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 136
    .line 137
    invoke-virtual {p2, v8}, Landroid/view/View;->setFocusable(Z)V

    .line 138
    .line 139
    .line 140
    iget-object p2, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 141
    .line 142
    const p3, 0x7f130486

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(I)V

    .line 146
    .line 147
    .line 148
    iget-object p2, v6, LP6/A;->d:Landroid/widget/TextView;

    .line 149
    .line 150
    new-instance p3, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;

    .line 151
    .line 152
    invoke-direct {p3, p0, p1, v6}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$2;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;LP6/A;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6}, LP6/A;->show()V

    .line 159
    .line 160
    .line 161
    return-void
.end method

.method private showPermissionTipDialog(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5c

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    const v3, 0x7f1306da

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-direct {v2, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    const/high16 p2, 0x41200000    # 10.0f

    .line 39
    .line 40
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {v2, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 48
    .line 49
    .line 50
    const/high16 p1, 0x41700000    # 15.0f

    .line 51
    .line 52
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 53
    .line 54
    .line 55
    const p1, -0x777778

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 65
    .line 66
    const p2, 0x7f0804d7

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    const/4 v1, 0x1

    .line 75
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 76
    .line 77
    .line 78
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 79
    .line 80
    const v2, 0x7f13059c

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 84
    .line 85
    .line 86
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 87
    .line 88
    new-instance v2, Lcom/auraudio/music/helpers/e;

    .line 89
    .line 90
    invoke-direct {v2, p3, v0}, Lcom/auraudio/music/helpers/e;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 99
    .line 100
    .line 101
    iget-object p1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 104
    .line 105
    .line 106
    iget-object p1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 107
    .line 108
    const v2, 0x7f1300ec

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 112
    .line 113
    .line 114
    iget-object p1, v0, LP6/A;->e:Landroid/widget/TextView;

    .line 115
    .line 116
    new-instance v2, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$11;

    .line 117
    .line 118
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$11;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;LP6/A;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 127
    .line 128
    .line 129
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 130
    .line 131
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 132
    .line 133
    .line 134
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 135
    .line 136
    const p2, 0x7f130486

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 140
    .line 141
    .line 142
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 143
    .line 144
    new-instance p2, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;

    .line 145
    .line 146
    invoke-direct {p2, p0, p3, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$12;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;LP6/A;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, LP6/A;->show()V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method private showQuitTip(Landroid/content/Context;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    .line 20
    const v3, 0x7f130797

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-direct {v2, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    const v3, 0x7f13059d

    .line 36
    .line 37
    .line 38
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const/high16 v3, 0x41200000    # 10.0f

    .line 46
    .line 47
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {v2, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 55
    .line 56
    .line 57
    const/high16 p1, 0x41700000    # 15.0f

    .line 58
    .line 59
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 60
    .line 61
    .line 62
    const p1, -0x777778

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 72
    .line 73
    new-instance v1, Lcom/auraudio/music/helpers/b;

    .line 74
    .line 75
    invoke-direct {v1, v0}, Lcom/auraudio/music/helpers/b;-><init>(LP6/A;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, LP6/A;->show()V

    .line 82
    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 13

    .line 1
    move-object v7, p0

    .line 2
    new-instance v6, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move-object v8, p1

    .line 16
    move-object/from16 v0, p3

    .line 17
    .line 18
    move-object/from16 v1, p4

    .line 19
    .line 20
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    move-object v9, v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    move-object v8, p1

    .line 27
    const/4 v0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v7, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mRxPermissions:Lp9/b;

    .line 30
    .line 31
    move-object v10, p2

    .line 32
    invoke-virtual {v0, p2}, Lp9/b;->o([Ljava/lang/String;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object v11

    .line 36
    new-instance v12, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$5;

    .line 37
    .line 38
    move-object v0, v12

    .line 39
    move-object v1, p0

    .line 40
    move-object/from16 v4, p5

    .line 41
    .line 42
    move-object v5, p1

    .line 43
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$5;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;JLcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Landroid/app/Activity;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v11, v12}, Lja/B;->doOnComplete(Lra/a;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object v11

    .line 50
    new-instance v12, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;

    .line 51
    .line 52
    move-object v0, v12

    .line 53
    move-object v2, p1

    .line 54
    move-object v3, v9

    .line 55
    move-object v4, v6

    .line 56
    move-object v5, p2

    .line 57
    move-object/from16 v6, p5

    .line 58
    .line 59
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$3;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;Landroid/view/View;Ljava/util/List;[Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$4;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$4;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v11, v12, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public checkPermission()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/PermssionUtils;->lacksPermissions(Landroid/content/Context;[Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public checkPermissionsAndAcquire(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 10

    .line 14
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 15
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/PermssionUtils;->lacksPermissions(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    move-result v1

    if-eqz v1, :cond_4

    .line 17
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_disallow_tip"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    const/4 v2, 0x0

    invoke-virtual {v0, v9, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    if-eqz p5, :cond_1

    .line 19
    invoke-interface {p5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onFailed()V

    :cond_1
    return-void

    .line 20
    :cond_2
    sget-boolean v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->IS_ENABLED_PERMISSIONS_INTRO:Z

    if-eqz v0, :cond_3

    .line 21
    invoke-static {p1, p3, p4}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->addPermissionsViewToActivity(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    .line 22
    new-instance v6, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;

    invoke-direct {v6, p0, p1, v0, p5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$9;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    return-void

    .line 23
    :cond_3
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;

    move-object v2, v0

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    move-object v8, p5

    invoke-direct/range {v2 .. v9}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$10;-><init>(Lcom/auraudio/music/helpers/AcquirePermissionsHelper;Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/String;)V

    invoke-direct {p0, p1, p4, v0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->showPermissionTipDialog(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$OnPermissionTipDialogCallback;)V

    goto :goto_0

    .line 24
    :cond_4
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    :goto_0
    return-void
.end method

.method public checkPermissionsAndAcquire(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    const/4 v2, 0x1

    const-string v3, "support_all_files"

    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->supportAllFile:Z

    .line 2
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->isNewFilePermission()Z

    move-result v0

    const v1, 0x7f130511

    const/4 v2, 0x0

    const-string v3, "permission_request_flag"

    if-eqz v0, :cond_2

    .line 3
    invoke-static {}, Lcom/auraudio/music/helpers/a;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz p3, :cond_6

    .line 4
    invoke-interface {p3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;->onSuccess()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p3

    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-virtual {p3, v3, v0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p3

    if-eqz p3, :cond_1

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    return-void

    .line 7
    :cond_1
    iget-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-direct {p0, p3, p1, p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->showPermissionTip(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 8
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    sget-object v6, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->PERMISSIONS_FOR_FILES_RW:[Ljava/lang/String;

    invoke-static {v0, v6}, Lcom/auraudio/music/tools/PermssionUtils;->lacksPermissions(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 10
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p3

    iget-object v0, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-virtual {p3, v3, v0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result p3

    if-eqz p3, :cond_4

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    return-void

    .line 12
    :cond_4
    iget-object p3, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    invoke-direct {p0, p3, p1, p2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->showPermissionTip(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 13
    :cond_5
    iget-object v5, p0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->mActivity:Landroid/app/Activity;

    move-object v4, p0

    move-object v7, p1

    move-object v8, p2

    move-object v9, p3

    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquirePermissions(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    :cond_6
    :goto_0
    return-void
.end method
