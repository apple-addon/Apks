.class public final synthetic LC3/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC3/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/H;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/H;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, LC3/H;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/H;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/media3/exoplayer/h$a;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 11
    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/h;->h:LJ3/a;

    .line 13
    .line 14
    iget-object p0, p0, LC3/H;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Landroid/util/Pair;

    .line 17
    .line 18
    iget-object v1, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object p0, p0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LR3/v$b;

    .line 29
    .line 30
    invoke-interface {v0, v1, p0}, Landroidx/media3/exoplayer/drm/j;->onDrmSessionReleased(ILR3/v$b;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_0
    iget-object v0, p0, LC3/H;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, LC3/F$c;

    .line 37
    .line 38
    iget-object v0, v0, LC3/F$c;->a:LC3/F;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LC3/H;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Landroid/content/Context;

    .line 46
    .line 47
    const-string v1, "connectivity"

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    const/4 v3, 0x0

    .line 57
    if-nez v1, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    :try_start_0
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 61
    .line 62
    .line 63
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    const/4 v3, 0x1

    .line 65
    if-eqz v1, :cond_6

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->getType()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    const/4 v5, 0x2

    .line 79
    const/16 v6, 0x9

    .line 80
    .line 81
    const/4 v7, 0x6

    .line 82
    const/4 v8, 0x4

    .line 83
    if-eqz v4, :cond_5

    .line 84
    .line 85
    if-eq v4, v3, :cond_4

    .line 86
    .line 87
    if-eq v4, v8, :cond_5

    .line 88
    .line 89
    if-eq v4, v2, :cond_5

    .line 90
    .line 91
    if-eq v4, v7, :cond_3

    .line 92
    .line 93
    if-eq v4, v6, :cond_2

    .line 94
    .line 95
    const/16 v3, 0x8

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    const/4 v3, 0x7

    .line 99
    goto :goto_0

    .line 100
    :cond_3
    :pswitch_1
    move v3, v2

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    :pswitch_2
    move v3, v5

    .line 103
    goto :goto_0

    .line 104
    :cond_5
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->getSubtype()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    packed-switch v1, :pswitch_data_1

    .line 109
    .line 110
    .line 111
    :pswitch_3
    move v3, v7

    .line 112
    goto :goto_0

    .line 113
    :pswitch_4
    move v3, v6

    .line 114
    goto :goto_0

    .line 115
    :pswitch_5
    move v3, v8

    .line 116
    goto :goto_0

    .line 117
    :pswitch_6
    const/4 v3, 0x3

    .line 118
    :catch_0
    :cond_6
    :goto_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 119
    .line 120
    const/16 v4, 0x1f

    .line 121
    .line 122
    if-lt v1, v4, :cond_7

    .line 123
    .line 124
    if-ne v3, v2, :cond_7

    .line 125
    .line 126
    :try_start_1
    const-string v1, "phone"

    .line 127
    .line 128
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Landroid/telephony/TelephonyManager;

    .line 133
    .line 134
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    new-instance v1, LC3/E;

    .line 138
    .line 139
    invoke-direct {v1, v0}, LC3/E;-><init>(LC3/F;)V

    .line 140
    .line 141
    .line 142
    iget-object v3, v0, LC3/F;->a:Ljava/util/concurrent/Executor;

    .line 143
    .line 144
    invoke-static {p0, v3, v1}, LC3/C;->c(Landroid/telephony/TelephonyManager;Ljava/util/concurrent/Executor;LC3/E;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p0, v1}, LC3/D;->e(Landroid/telephony/TelephonyManager;LC3/E;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :catch_1
    invoke-virtual {v0, v2}, LC3/F;->c(I)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_7
    invoke-virtual {v0, v3}, LC3/F;->c(I)V

    .line 156
    .line 157
    .line 158
    :goto_1
    return-void

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_1
        :pswitch_5
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method
