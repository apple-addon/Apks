.class public final LDg/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LVe/j<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lwg/i;

.field public final synthetic b:LDg/h;


# direct methods
.method public constructor <init>(LDg/h;Lwg/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDg/g;->b:LDg/h;

    .line 5
    .line 6
    iput-object p2, p0, LDg/g;->a:Lwg/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)LVe/k;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, LDg/g;->a:Lwg/i;

    .line 4
    .line 5
    iget-object p1, p1, Lwg/i;->c:Lwg/b;

    .line 6
    .line 7
    iget-object p1, p1, Lwg/b;->a:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    new-instance v0, LDg/f;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LDg/f;-><init>(LDg/g;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lorg/json/JSONObject;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-object p0, p0, LDg/g;->b:LDg/h;

    .line 28
    .line 29
    iget-object v1, p0, LDg/h;->c:LDg/i;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v2, "settings_version"

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v3, 0x3

    .line 41
    if-eq v2, v3, :cond_0

    .line 42
    .line 43
    new-instance v2, LDg/b;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v2, LDg/l;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-object v1, v1, LDg/i;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Lg1/c;

    .line 57
    .line 58
    invoke-interface {v2, v1, p1}, LDg/j;->a(Lg1/c;Lorg/json/JSONObject;)LDg/d;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-wide v4, v1, LDg/d;->c:J

    .line 63
    .line 64
    iget-object v2, p0, LDg/h;->e:LDg/a;

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    const/4 v6, 0x2

    .line 70
    const-string v7, "FirebaseCrashlytics"

    .line 71
    .line 72
    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 73
    .line 74
    .line 75
    :try_start_0
    const-string v6, "expires_at"

    .line 76
    .line 77
    invoke-virtual {p1, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 78
    .line 79
    .line 80
    new-instance v4, Ljava/io/FileWriter;

    .line 81
    .line 82
    iget-object v2, v2, LDg/a;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Ljava/io/File;

    .line 85
    .line 86
    invoke-direct {v4, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 87
    .line 88
    .line 89
    :try_start_1
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v4, v2}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/io/Writer;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    .line 98
    .line 99
    :catch_0
    :goto_1
    invoke-static {v4}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 100
    .line 101
    .line 102
    goto :goto_3

    .line 103
    :catchall_0
    move-exception p0

    .line 104
    move-object v0, v4

    .line 105
    goto :goto_2

    .line 106
    :catchall_1
    move-exception p0

    .line 107
    goto :goto_2

    .line 108
    :catch_1
    move-object v4, v0

    .line 109
    goto :goto_1

    .line 110
    :goto_2
    invoke-static {v0}, Lvg/h;->b(Ljava/io/Closeable;)V

    .line 111
    .line 112
    .line 113
    throw p0

    .line 114
    :goto_3
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    invoke-static {v7, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 118
    .line 119
    .line 120
    iget-object p1, p0, LDg/h;->b:LDg/k;

    .line 121
    .line 122
    iget-object p1, p1, LDg/k;->f:Ljava/lang/String;

    .line 123
    .line 124
    const-string v2, "com.google.firebase.crashlytics"

    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    iget-object v4, p0, LDg/h;->a:Landroid/content/Context;

    .line 128
    .line 129
    invoke-virtual {v4, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    const-string v3, "existing_instance_identifier"

    .line 138
    .line 139
    invoke-interface {v2, v3, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 140
    .line 141
    .line 142
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, LDg/h;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 146
    .line 147
    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object p0, p0, LDg/h;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    check-cast p0, LVe/l;

    .line 157
    .line 158
    invoke-virtual {p0, v1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_1
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0
.end method
