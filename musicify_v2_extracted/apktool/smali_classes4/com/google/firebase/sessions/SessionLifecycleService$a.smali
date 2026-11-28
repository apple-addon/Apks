.class public final Lcom/google/firebase/sessions/SessionLifecycleService$a;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/sessions/SessionLifecycleService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Z

.field public b:J

.field public final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/os/Messenger;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LZg/y;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "Firebase.app[SessionFirelogPublisher::class.java]"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v0, LZg/y;

    .line 17
    .line 18
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-class v2, LZg/C;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "Firebase.app[SessionGenerator::class.java]"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v1, LZg/C;

    .line 34
    .line 35
    iget-object v1, v1, LZg/C;->e:LZg/v;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-interface {v0, v1}, LZg/y;->a(LZg/v;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Ljava/util/ArrayList;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_0

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Landroid/os/Messenger;

    .line 64
    .line 65
    const-string v2, "it"

    .line 66
    .line 67
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v1}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b(Landroid/os/Messenger;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    return-void

    .line 75
    :cond_1
    const-string p0, "currentSession"

    .line 76
    .line 77
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 p0, 0x0

    .line 81
    throw p0
.end method

.method public final b(Landroid/os/Messenger;)V
    .locals 2

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, LZg/C;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Firebase.app[SessionGenerator::class.java]"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, LZg/C;

    .line 21
    .line 22
    iget-object v0, v0, LZg/C;->e:LZg/v;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, LZg/v;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->d(Landroid/os/Messenger;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    const-string p0, "currentSession"

    .line 33
    .line 34
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    throw p0

    .line 39
    :cond_1
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-class v1, LZg/t;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, "Firebase.app[SessionDatastore::class.java]"

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v0, LZg/t;

    .line 55
    .line 56
    invoke-interface {v0}, LZg/t;->a()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0, p1, v0}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->d(Landroid/os/Messenger;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    :catch_0
    :cond_2
    return-void
.end method

.method public final c()V
    .locals 11

    .line 1
    const-string v0, "Firebase.app[SessionGenerator::class.java]"

    .line 2
    .line 3
    const-class v1, LZg/C;

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v2, LZg/C;

    .line 17
    .line 18
    iget v3, v2, LZg/C;->d:I

    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    iput v3, v2, LZg/C;->d:I

    .line 23
    .line 24
    new-instance v4, LZg/v;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    iget-object v3, v2, LZg/C;->c:Ljava/lang/String;

    .line 29
    .line 30
    :goto_0
    move-object v8, v3

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-virtual {v2}, LZg/C;->a()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    iget v7, v2, LZg/C;->d:I

    .line 38
    .line 39
    iget-object v3, v2, LZg/C;->a:LZg/L;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide v5

    .line 48
    const-wide/16 v9, 0x3e8

    .line 49
    .line 50
    mul-long/2addr v5, v9

    .line 51
    iget-object v9, v2, LZg/C;->c:Ljava/lang/String;

    .line 52
    .line 53
    invoke-direct/range {v4 .. v9}, LZg/v;-><init>(JILjava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object v4, v2, LZg/C;->e:LZg/v;

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->a()V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-class v2, LZg/t;

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v2, "Firebase.app[SessionDatastore::class.java]"

    .line 72
    .line 73
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast p0, LZg/t;

    .line 77
    .line 78
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast v1, LZg/C;

    .line 90
    .line 91
    iget-object v0, v1, LZg/C;->e:LZg/v;

    .line 92
    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    iget-object v0, v0, LZg/v;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-interface {p0, v0}, LZg/t;->b(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_1
    const-string p0, "currentSession"

    .line 102
    .line 103
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x0

    .line 107
    throw p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    :catch_0
    return-void
.end method

.method public final d(Landroid/os/Messenger;Ljava/lang/String;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SessionUpdateExtra"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x3

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {v2, p2, v1, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;III)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Messenger;->send(Landroid/os/Message;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "msg"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-wide v1, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b:J

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    cmp-long v1, v1, v3

    .line 14
    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget v1, p1, Landroid/os/Message;->what:I

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eq v1, v2, :cond_3

    .line 25
    .line 26
    const/4 v0, 0x2

    .line 27
    if-eq v1, v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq v1, v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object v1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object v1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 47
    .line 48
    const-string v2, "msg.replyTo"

    .line 49
    .line 50
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b(Landroid/os/Messenger;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 57
    .line 58
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    iput-wide v0, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b:J

    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 79
    .line 80
    .line 81
    iget-boolean v1, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->a:Z

    .line 82
    .line 83
    if-nez v1, :cond_4

    .line 84
    .line 85
    iput-boolean v2, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->a:Z

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c()V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_4
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 93
    .line 94
    .line 95
    move-result-wide v1

    .line 96
    iget-wide v3, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b:J

    .line 97
    .line 98
    sub-long/2addr v1, v3

    .line 99
    sget-object v3, Lbh/f;->c:Lbh/f$b;

    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    const-class v4, Lbh/f;

    .line 109
    .line 110
    invoke-virtual {v3, v4}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "Firebase.app[SessionsSettings::class.java]"

    .line 115
    .line 116
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    check-cast v3, Lbh/f;

    .line 120
    .line 121
    iget-object v4, v3, Lbh/f;->a:LDg/a;

    .line 122
    .line 123
    iget-object v4, v4, LDg/a;->a:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v4, Landroid/os/Bundle;

    .line 126
    .line 127
    const-string v5, "firebase_sessions_sessions_restart_timeout"

    .line 128
    .line 129
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    if-eqz v6, :cond_5

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    sget-object v5, LHj/c;->SECONDS:LHj/c;

    .line 140
    .line 141
    invoke-static {v4, v5}, LGj/a;->u(ILHj/c;)J

    .line 142
    .line 143
    .line 144
    move-result-wide v4

    .line 145
    new-instance v6, LHj/a;

    .line 146
    .line 147
    invoke-direct {v6, v4, v5}, LHj/a;-><init>(J)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_5
    move-object v6, v0

    .line 152
    :goto_0
    const-wide/16 v4, 0x0

    .line 153
    .line 154
    if-eqz v6, :cond_6

    .line 155
    .line 156
    sget v7, LHj/a;->d:I

    .line 157
    .line 158
    iget-wide v6, v6, LHj/a;->a:J

    .line 159
    .line 160
    cmp-long v8, v6, v4

    .line 161
    .line 162
    if-lez v8, :cond_6

    .line 163
    .line 164
    invoke-static {v6, v7}, LHj/a;->r(J)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-nez v8, :cond_6

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_6
    iget-object v3, v3, Lbh/f;->b:Lbh/b;

    .line 172
    .line 173
    invoke-virtual {v3}, Lbh/b;->b()Lbh/h;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    iget-object v3, v3, Lbh/h;->b:Lbh/e;

    .line 178
    .line 179
    if-eqz v3, :cond_a

    .line 180
    .line 181
    iget-object v3, v3, Lbh/e;->c:Ljava/lang/Integer;

    .line 182
    .line 183
    if-eqz v3, :cond_7

    .line 184
    .line 185
    sget v0, LHj/a;->d:I

    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    sget-object v3, LHj/c;->SECONDS:LHj/c;

    .line 192
    .line 193
    invoke-static {v0, v3}, LGj/a;->u(ILHj/c;)J

    .line 194
    .line 195
    .line 196
    move-result-wide v6

    .line 197
    new-instance v0, LHj/a;

    .line 198
    .line 199
    invoke-direct {v0, v6, v7}, LHj/a;-><init>(J)V

    .line 200
    .line 201
    .line 202
    :cond_7
    if-eqz v0, :cond_8

    .line 203
    .line 204
    sget v3, LHj/a;->d:I

    .line 205
    .line 206
    iget-wide v6, v0, LHj/a;->a:J

    .line 207
    .line 208
    cmp-long v0, v6, v4

    .line 209
    .line 210
    if-lez v0, :cond_8

    .line 211
    .line 212
    invoke-static {v6, v7}, LHj/a;->r(J)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-nez v0, :cond_8

    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_8
    sget v0, LHj/a;->d:I

    .line 220
    .line 221
    const/16 v0, 0x1e

    .line 222
    .line 223
    sget-object v3, LHj/c;->MINUTES:LHj/c;

    .line 224
    .line 225
    invoke-static {v0, v3}, LGj/a;->u(ILHj/c;)J

    .line 226
    .line 227
    .line 228
    move-result-wide v6

    .line 229
    :goto_1
    invoke-static {v6, v7}, LHj/a;->n(J)J

    .line 230
    .line 231
    .line 232
    move-result-wide v3

    .line 233
    cmp-long v0, v1, v3

    .line 234
    .line 235
    if-lez v0, :cond_9

    .line 236
    .line 237
    invoke-virtual {p0}, Lcom/google/firebase/sessions/SessionLifecycleService$a;->c()V

    .line 238
    .line 239
    .line 240
    :cond_9
    :goto_2
    invoke-virtual {p1}, Landroid/os/Message;->getWhen()J

    .line 241
    .line 242
    .line 243
    move-result-wide v0

    .line 244
    iput-wide v0, p0, Lcom/google/firebase/sessions/SessionLifecycleService$a;->b:J

    .line 245
    .line 246
    return-void

    .line 247
    :cond_a
    const-string p0, "sessionConfigs"

    .line 248
    .line 249
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    throw v0
.end method
