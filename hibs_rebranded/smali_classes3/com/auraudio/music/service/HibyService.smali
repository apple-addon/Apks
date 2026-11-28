.class public Lcom/auraudio/music/service/HibyService;
.super Landroid/app/Service;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/service/HibyService$a;
    }
.end annotation


# static fields
.field public static final b:Lorg/apache/log4j/Logger;

.field public static final c:Ljava/lang/String; = "hiby_foreground_retry"

.field public static volatile d:Z


# instance fields
.field public final a:Landroid/os/IBinder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/service/HibyService;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/service/HibyService;->b:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/service/HibyService$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/service/HibyService$a;-><init>(Lcom/auraudio/music/service/HibyService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/service/HibyService;->a:Landroid/os/IBinder;

    .line 10
    .line 11
    return-void
.end method

.method public static e(Landroid/content/Context;)V
    .locals 4

    .line 1
    sget-boolean v0, Lcom/auraudio/music/service/HibyService;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lh1/v$a;

    .line 7
    .line 8
    const-class v1, Lcom/auraudio/music/service/GroundWorker;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lh1/v$a;-><init>(Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v1, 0x3c

    .line 14
    .line 15
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Lh1/L$a;->s(JLjava/util/concurrent/TimeUnit;)Lh1/L$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lh1/v$a;

    .line 22
    .line 23
    invoke-virtual {v0}, Lh1/L$a;->b()Lh1/L;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lh1/v;

    .line 28
    .line 29
    invoke-static {p0}, Lh1/J;->q(Landroid/content/Context;)Lh1/J;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v1, "hiby_foreground_retry"

    .line 34
    .line 35
    sget-object v2, Lh1/k;->b:Lh1/k;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v2, v0}, Lh1/J;->m(Ljava/lang/String;Lh1/k;Lh1/v;)Lh1/x;

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a()Landroid/app/Notification;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/service/HibyService;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    sput-boolean v0, Lcom/auraudio/music/service/HibyService;->d:Z

    .line 7
    .line 8
    invoke-static {p0}, Lh1/J;->q(Landroid/content/Context;)Lh1/J;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "hiby_foreground_retry"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lh1/J;->g(Ljava/lang/String;)Lh1/x;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public c(Landroid/app/Activity;Landroid/app/Notification;)V
    .locals 0

    .line 1
    const-string p1, "startForeground"

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->i(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget p1, LJ4/p;->z:I

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->b()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    sget-object p2, Lcom/auraudio/music/service/HibyService;->b:Lorg/apache/log4j/Logger;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, Lcom/auraudio/music/service/HibyService;->e(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public d()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/auraudio/music/service/HibyService;->d:Z

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lh1/J;->q(Landroid/content/Context;)Lh1/J;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "hiby_foreground_retry"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lh1/J;->g(Ljava/lang/String;)Lh1/x;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/service/HibyService;->a:Landroid/os/IBinder;

    .line 2
    .line 3
    return-object p1
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    const-string v0, "HibyService onCreate() "

    .line 5
    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->i(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->d()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 p2, 0x1a

    .line 4
    .line 5
    if-lt p1, p2, :cond_1

    .line 6
    .line 7
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LJ4/p;->v()Landroid/app/Notification;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "Failed to create temp notification: "

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    :try_start_0
    sget p3, LJ4/p;->z:I

    .line 20
    .line 21
    invoke-virtual {p0, p3, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->b()V

    .line 25
    .line 26
    .line 27
    const-string p1, "startForeground called in onStartCommand"

    .line 28
    .line 29
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->i(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    new-instance p3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v0, "Failed to start foreground in onStartCommand: "

    .line 40
    .line 41
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->a()Landroid/app/Notification;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    sget p3, LJ4/p;->z:I

    .line 65
    .line 66
    invoke-virtual {p0, p3, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->b()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catch_1
    move-exception p1

    .line 74
    new-instance p3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const-string p1, "Notification not ready, creating temp notification"

    .line 98
    .line 99
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :try_start_2
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->a()Landroid/app/Notification;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-eqz p1, :cond_1

    .line 107
    .line 108
    sget p3, LJ4/p;->z:I

    .line 109
    .line 110
    invoke-virtual {p0, p3, p1}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/auraudio/music/service/HibyService;->b()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_2
    move-exception p1

    .line 118
    new-instance p3, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 141
    return p1
.end method
