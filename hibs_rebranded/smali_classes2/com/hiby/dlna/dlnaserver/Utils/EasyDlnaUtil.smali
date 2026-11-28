.class public Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final DMPSERVICE_INTENT_NAME_STRING:Ljava/lang/String; = "com.hiby.dlna.dlnaserver.service.DMPService"

.field public static final DMSSERVICE_INTENT_NAME_STRING:Ljava/lang/String; = "com.hiby.dlna.dlnaserver.service.DMSService"

.field public static final TAG_STRING:Ljava/lang/String; = "DlnaServer"

.field private static bDlnaStartd:Z = false

.field public static dlnaIp:Ljava/lang/String; = null

.field private static globalNotificationId:I = -0x1

.field private static refCount:I = 0x0

.field private static status:I = -0x1


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "dlnaserver"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->status:I
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    const-string v1, "DlnaServer"

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getHostIp()Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "DlnaServer"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_5

    .line 13
    .line 14
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Ljava/net/NetworkInterface;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/net/NetworkInterface;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v5, "eth"

    .line 25
    .line 26
    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/net/NetworkInterface;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const-string v5, "wlan"

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {v3}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    :cond_2
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Ljava/net/InetAddress;

    .line 60
    .line 61
    instance-of v5, v4, Ljava/net/Inet4Address;

    .line 62
    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v4, v1

    .line 67
    :goto_1
    if-nez v4, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {v4}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_0

    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    const-string v5, ":"

    .line 81
    .line 82
    invoke-virtual {v3, v5}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    const/4 v5, -0x1

    .line 87
    if-ne v3, v5, :cond_0

    .line 88
    .line 89
    new-instance v2, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v3, "getHostip = "

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    return-object v0

    .line 118
    :cond_5
    return-object v1

    .line 119
    :catch_0
    const-string v2, "fail to get host ip :\n"

    .line 120
    .line 121
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    return-object v1
.end method

.method public static getNotificationId()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->globalNotificationId:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    sput v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->globalNotificationId:I

    .line 6
    .line 7
    return v0
.end method

.method public static killDlna()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static native native_startDLNA(Ljava/lang/String;I)I
.end method

.method private static native native_stopDLNA()I
.end method

.method public static netStateChange(Landroid/content/Context;)I
    .locals 5

    .line 1
    sget v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->status:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-string v2, "DlnaServer"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string p0, "DlnaService [netStateChange] is not init correctly"

    .line 9
    .line 10
    invoke-static {v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->getHostIp()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    const-string v0, "Dlna [netStateChange] ip is not available\n"

    .line 21
    .line 22
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    sget-boolean v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->bDlnaStartd:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {p0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->stopDLNA(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return v1

    .line 33
    :cond_2
    sget-object v1, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->dlnaIp:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v3, 0x0

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v4, "Dlna [netStateChange] ip changed to "

    .line 48
    .line 49
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->dlnaIp:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->stopDLNA(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p0}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->startDLNA(Landroid/content/Context;)I

    .line 68
    .line 69
    .line 70
    :cond_3
    return v3
.end method

.method public static putPreference(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 2

    if-eqz p0, :cond_0

    .line 1
    const-string v0, "DlnaServer"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 2
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 3
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_0
    return-void
.end method

.method public static putPreference(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    if-eqz p0, :cond_0

    .line 5
    const-string v0, "DlnaServer"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 6
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 8
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_0
    return-void
.end method

.method public static startDLNA(Landroid/content/Context;)I
    .locals 4

    .line 1
    sget p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->status:I

    .line 2
    .line 3
    const-string v0, "DlnaServer"

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string p0, "Dlna [startDLNA] is not init correctly"

    .line 9
    .line 10
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    sget-boolean p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->bDlnaStartd:Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 21
    .line 22
    add-int/2addr p0, v3

    .line 23
    sput p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->getHostIp()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-nez p0, :cond_2

    .line 31
    .line 32
    const-string p0, "Ip is unavailable,startDLNA fails"

    .line 33
    .line 34
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    return v1

    .line 38
    :cond_2
    sput-object p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->dlnaIp:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {p0, v2}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->native_startDLNA(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-ne p0, v1, :cond_3

    .line 45
    .line 46
    const-string p0, "native startDlna fails"

    .line 47
    .line 48
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_3
    sput-boolean v3, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->bDlnaStartd:Z

    .line 53
    .line 54
    sget p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 55
    .line 56
    add-int/2addr p0, v3

    .line 57
    sput p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 58
    .line 59
    return v2
.end method

.method public static stopDLNA(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->status:I

    .line 2
    .line 3
    const-string v0, "DlnaServer"

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string p0, "Dlna [stopDLNA] is not init correctly"

    .line 8
    .line 9
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-boolean p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->bDlnaStartd:Z

    .line 14
    .line 15
    if-nez p0, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    sget p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 19
    .line 20
    add-int/lit8 p0, p0, -0x1

    .line 21
    .line 22
    sput p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->refCount:I

    .line 23
    .line 24
    invoke-static {}, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->native_stopDLNA()I

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    sput-boolean p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->bDlnaStartd:Z

    .line 29
    .line 30
    const-string p0, "Dlna stopDlna"

    .line 31
    .line 32
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    sput-object p0, Lcom/hiby/dlna/dlnaserver/Utils/EasyDlnaUtil;->dlnaIp:Ljava/lang/String;

    .line 37
    .line 38
    const-string p0, "native stopDlna"

    .line 39
    .line 40
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method
