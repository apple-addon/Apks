.class public abstract Lׅ/in0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public A:Ljava/lang/reflect/Method;

.field public final B:Lׅ/uz0;

.field public А:Landroid/media/session/MediaSessionManager;

.field public final В:Lcom/maxmpz/audioplayer/player/PlayerService;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/uz0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/in0;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/in0;->B:Lׅ/uz0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/in0;->А:Landroid/media/session/MediaSessionManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :try_start_0
    iget-object v2, p0, Lׅ/in0;->A:Ljava/lang/reflect/Method;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v1, v3, v4

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    aput-object v1, v3, v4

    .line 19
    .line 20
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    const-string v2, "LongVolumeKeyHelper"

    .line 26
    .line 27
    const-string v3, ""

    .line 28
    .line 29
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    iput-object v1, p0, Lׅ/in0;->А:Landroid/media/session/MediaSessionManager;

    .line 33
    .line 34
    iput-object v1, p0, Lׅ/in0;->A:Ljava/lang/reflect/Method;

    .line 35
    .line 36
    return-void
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "equals"

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const-string p2, "hashCode"

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    move-object p2, p0

    .line 34
    check-cast p2, Lׅ/h01;

    .line 35
    .line 36
    iget-object v0, p2, Lׅ/h01;->х:Lׅ/О;

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v1, 0x0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_2
    const-string v0, "onVolumeKeyLongPress"

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_9

    .line 60
    .line 61
    if-eqz p3, :cond_9

    .line 62
    .line 63
    array-length p1, p3

    .line 64
    const/4 v2, 0x1

    .line 65
    if-ne p1, v2, :cond_9

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    aget-object p3, p3, p1

    .line 69
    .line 70
    instance-of v3, p3, Landroid/view/KeyEvent;

    .line 71
    .line 72
    if-eqz v3, :cond_9

    .line 73
    .line 74
    check-cast p3, Landroid/view/KeyEvent;

    .line 75
    .line 76
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-nez v3, :cond_9

    .line 81
    .line 82
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_9

    .line 87
    .line 88
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 89
    .line 90
    .line 91
    move-result p3

    .line 92
    const/16 v3, 0x18

    .line 93
    .line 94
    const/high16 v4, 0x20000000

    .line 95
    .line 96
    iget-object p2, p2, Lׅ/in0;->B:Lׅ/uz0;

    .line 97
    .line 98
    if-eq p3, v3, :cond_6

    .line 99
    .line 100
    const/16 v3, 0x19

    .line 101
    .line 102
    if-eq p3, v3, :cond_3

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const-string p3, "KEYCODE_VOLUME_DOWN"

    .line 106
    .line 107
    invoke-static {v2, v0, p3, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget-object p3, Lׅ/p20;->A0:Lׅ/mt1;

    .line 111
    .line 112
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 113
    .line 114
    if-nez p3, :cond_5

    .line 115
    .line 116
    sget-object p3, Lׅ/p20;->B0:Lׅ/mt1;

    .line 117
    .line 118
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 119
    .line 120
    if-eqz p3, :cond_4

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    const/4 v4, 0x0

    .line 124
    :cond_5
    :goto_0
    const p3, 0x7f0d00d0

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, p3, p1, v4, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_6
    const-string p3, "KEYCODE_VOLUME_UP"

    .line 136
    .line 137
    invoke-static {v2, v0, p3, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object p3, Lׅ/p20;->A0:Lׅ/mt1;

    .line 141
    .line 142
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 143
    .line 144
    if-nez p3, :cond_8

    .line 145
    .line 146
    sget-object p3, Lׅ/p20;->B0:Lׅ/mt1;

    .line 147
    .line 148
    iget-boolean p3, p3, Lׅ/hh;->А:Z

    .line 149
    .line 150
    if-eqz p3, :cond_7

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_7
    const/4 v4, 0x0

    .line 154
    :cond_8
    :goto_1
    const p3, 0x7f0d00cf

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p3, v4, p1, v1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 162
    .line 163
    .line 164
    :cond_9
    :goto_2
    return-object v1
.end method

.method public final В()V
    .locals 11

    .line 1
    const-class v0, Landroid/media/session/MediaSessionManager;

    .line 2
    .line 3
    const-string v1, "LongVolumeKeyHelper"

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/in0;->В:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/in0;->B:Lׅ/uz0;

    .line 8
    .line 9
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v5, 0x1a

    .line 12
    .line 13
    if-ge v4, v5, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v4, p0, Lׅ/in0;->А:Landroid/media/session/MediaSessionManager;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :try_start_0
    const-string v4, "android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 22
    .line 23
    invoke-virtual {v2, v4}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    const-string v0, "onHandleStartService FAIL no permission"

    .line 30
    .line 31
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-virtual {v2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroid/media/session/MediaSessionManager;

    .line 42
    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    const-string v4, "android.media.session.MediaSessionManager$OnVolumeKeyLongPressListener"

    .line 46
    .line 47
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const-string v5, "setOnVolumeKeyLongPressListener"

    .line 52
    .line 53
    const/4 v6, 0x2

    .line 54
    new-array v7, v6, [Ljava/lang/Class;

    .line 55
    .line 56
    const/4 v8, 0x0

    .line 57
    aput-object v4, v7, v8

    .line 58
    .line 59
    const-class v9, Landroid/os/Handler;

    .line 60
    .line 61
    const/4 v10, 0x1

    .line 62
    aput-object v9, v7, v10

    .line 63
    .line 64
    invoke-virtual {v0, v5, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    new-array v7, v10, [Ljava/lang/Class;

    .line 77
    .line 78
    aput-object v4, v7, v8

    .line 79
    .line 80
    invoke-static {v5, v7, p0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    new-array v5, v6, [Ljava/lang/Object;

    .line 85
    .line 86
    aput-object v4, v5, v8

    .line 87
    .line 88
    aput-object v3, v5, v10

    .line 89
    .line 90
    invoke-virtual {v0, v2, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    iput-object v2, p0, Lׅ/in0;->А:Landroid/media/session/MediaSessionManager;

    .line 94
    .line 95
    iput-object v0, p0, Lׅ/in0;->A:Ljava/lang/reflect/Method;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    :cond_3
    :goto_0
    return-void

    .line 98
    :goto_1
    const/4 v2, 0x0

    .line 99
    iput-object v2, p0, Lׅ/in0;->А:Landroid/media/session/MediaSessionManager;

    .line 100
    .line 101
    iput-object v2, p0, Lׅ/in0;->A:Ljava/lang/reflect/Method;

    .line 102
    .line 103
    const-string v2, ""

    .line 104
    .line 105
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 106
    .line 107
    .line 108
    return-void
.end method
