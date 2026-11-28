.class public final LS6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/k<",
        "LV6/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LT6/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, LT6/a;->e:I

    .line 5
    .line 6
    new-instance v0, LT6/a$a;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, v0, LT6/a$a;->d:Landroid/content/Context;

    .line 12
    .line 13
    iget-object p1, v0, LT6/a$a;->a:Ljava/util/Date;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Ljava/util/Date;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, v0, LT6/a$a;->a:Ljava/util/Date;

    .line 23
    .line 24
    :cond_0
    iget-object p1, v0, LT6/a$a;->b:Ljava/text/SimpleDateFormat;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 29
    .line 30
    const-string v1, "yyyy-MM-dd hh:mm:ss.SSS"

    .line 31
    .line 32
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 33
    .line 34
    invoke-direct {p1, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, v0, LT6/a$a;->b:Ljava/text/SimpleDateFormat;

    .line 38
    .line 39
    :cond_1
    iget-object p1, v0, LT6/a$a;->c:LU6/a;

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    new-instance p1, Landroid/os/HandlerThread;

    .line 44
    .line 45
    const-string v1, "FileLogger"

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-direct {p1, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 52
    .line 53
    .line 54
    new-instance v1, LU6/a$a;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v2, v0, LT6/a$a;->d:Landroid/content/Context;

    .line 61
    .line 62
    invoke-direct {v1, v2, p1}, LU6/a$a;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LU6/a;

    .line 66
    .line 67
    invoke-direct {p1, v1}, LU6/a;-><init>(LU6/a$a;)V

    .line 68
    .line 69
    .line 70
    iput-object p1, v0, LT6/a$a;->c:LU6/a;

    .line 71
    .line 72
    :cond_2
    new-instance p1, LT6/a;

    .line 73
    .line 74
    invoke-direct {p1, v0}, LT6/a;-><init>(LT6/a$a;)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, LS6/a;->a:LT6/a;

    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, LV6/a;

    .line 2
    .line 3
    iget v0, p1, LV6/a;->a:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    iget-object p0, p0, LS6/a;->a:LT6/a;

    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    iget-object p0, p0, LT6/a;->a:LU6/a;

    .line 11
    .line 12
    iget-object p0, p0, LU6/a;->a:LU6/a$a;

    .line 13
    .line 14
    sget-object p0, LU6/a$a;->e:LR6/a;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p0}, Ljava/io/Writer;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    :cond_0
    return-void

    .line 22
    :cond_1
    const/4 v1, -0x2

    .line 23
    if-ne v0, v1, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, LT6/a;->a:LU6/a;

    .line 26
    .line 27
    iget-object p0, p0, LU6/a;->a:LU6/a$a;

    .line 28
    .line 29
    invoke-virtual {p0}, LU6/a$a;->b()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    iget-object v3, p0, LT6/a;->c:Ljava/util/Date;

    .line 46
    .line 47
    invoke-virtual {v3, v1, v2}, Ljava/util/Date;->setTime(J)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, LT6/a;->b:Ljava/text/SimpleDateFormat;

    .line 51
    .line 52
    invoke-virtual {v1, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v1, " "

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget v1, p1, LV6/a;->f:I

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, "-"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget v1, p1, LV6/a;->e:I

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v1, "/"

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, LT6/a;->d:Landroid/content/Context;

    .line 85
    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    const-string v1, "NO CONTEXT"

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    :goto_0
    iget v1, p1, LV6/a;->a:I

    .line 102
    .line 103
    packed-switch v1, :pswitch_data_0

    .line 104
    .line 105
    .line 106
    const-string v1, " Unknown"

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :pswitch_0
    const-string v1, " A/"

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :pswitch_1
    const-string v1, " E/"

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :pswitch_2
    const-string v1, " W/"

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :pswitch_3
    const-string v1, " I/"

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :pswitch_4
    const-string v1, " D/"

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :pswitch_5
    const-string v1, " V/"

    .line 125
    .line 126
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v1, p1, LV6/a;->b:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v1, ": "

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    iget-object v1, p1, LV6/a;->c:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iget-object p0, p0, LT6/a;->a:LU6/a;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    sget-boolean v1, LU6/a$a;->d:Z

    .line 154
    .line 155
    iget-object p0, p0, LU6/a;->a:LU6/a$a;

    .line 156
    .line 157
    iget-boolean p1, p1, LV6/a;->d:Z

    .line 158
    .line 159
    invoke-virtual {p0, v0, p1}, LU6/a$a;->a(Ljava/lang/String;Z)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
