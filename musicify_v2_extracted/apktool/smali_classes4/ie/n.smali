.class public final synthetic Lie/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lie/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lie/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lie/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lie/n;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lie/n;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lie/n;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ls6/b;

    .line 9
    .line 10
    iget-object v1, p0, Lie/n;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ls6/c;

    .line 13
    .line 14
    iget-object p0, p0, Lie/n;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/android/billingclient/api/h;

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, Lcom/android/billingclient/api/h;->L(Lcom/android/billingclient/api/h;Ls6/b;Ls6/c;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lie/n;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lie/a;

    .line 25
    .line 26
    const-string v1, "google.message_id"

    .line 27
    .line 28
    iget-object v2, v0, Lie/a;->a:Landroid/content/Intent;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    const-string v1, "message_id"

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_0
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x0

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-static {v2}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 55
    .line 56
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v3, "google.message_id"

    .line 60
    .line 61
    iget-object v4, v0, Lie/a;->a:Landroid/content/Intent;

    .line 62
    .line 63
    invoke-virtual {v4, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-nez v3, :cond_2

    .line 68
    .line 69
    const-string v3, "message_id"

    .line 70
    .line 71
    invoke-virtual {v4, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    :cond_2
    const-string v4, "google.message_id"

    .line 76
    .line 77
    invoke-virtual {v1, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, v0, Lie/a;->a:Landroid/content/Intent;

    .line 81
    .line 82
    const-string v3, "google.product_id"

    .line 83
    .line 84
    invoke-virtual {v0, v3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_3

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    :cond_3
    if-eqz v2, :cond_4

    .line 100
    .line 101
    const-string v0, "google.product_id"

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    :cond_4
    const-string v0, "supports_message_handled"

    .line 111
    .line 112
    const/4 v2, 0x1

    .line 113
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lie/n;->b:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Landroid/content/Context;

    .line 119
    .line 120
    invoke-static {v0}, Lie/z;->a(Landroid/content/Context;)Lie/z;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v2, Lie/v;

    .line 125
    .line 126
    monitor-enter v0

    .line 127
    :try_start_0
    iget v3, v0, Lie/z;->d:I

    .line 128
    .line 129
    add-int/lit8 v4, v3, 0x1

    .line 130
    .line 131
    iput v4, v0, Lie/z;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    monitor-exit v0

    .line 134
    const/4 v4, 0x2

    .line 135
    invoke-direct {v2, v3, v4, v1}, Lie/w;-><init>(IILandroid/os/Bundle;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v2}, Lie/z;->b(Lie/w;)LVe/F;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :goto_0
    sget-object v1, Lie/m;->a:Lie/m;

    .line 143
    .line 144
    new-instance v2, LHi/K;

    .line 145
    .line 146
    iget-object p0, p0, Lie/n;->d:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast p0, Ljava/util/concurrent/CountDownLatch;

    .line 149
    .line 150
    const/4 v3, 0x3

    .line 151
    invoke-direct {v2, p0, v3}, LHi/K;-><init>(Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v1, v2}, LVe/F;->c(Ljava/util/concurrent/Executor;LVe/e;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :catchall_0
    move-exception p0

    .line 159
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 160
    throw p0

    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
