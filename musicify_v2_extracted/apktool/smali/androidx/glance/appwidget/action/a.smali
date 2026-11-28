.class public final Landroidx/glance/appwidget/action/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(La3/h;LZ2/o1;)Landroid/content/Intent;
    .locals 2

    .line 1
    instance-of v0, p0, La3/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    check-cast p0, La3/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    instance-of v0, p0, La3/j;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    iget-object p1, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 28
    .line 29
    check-cast p0, La3/j;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    instance-of p1, p0, La3/l;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    check-cast p0, La3/l;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    return-object v1

    .line 48
    :cond_2
    instance-of p1, p0, La3/i;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    new-instance p1, Landroid/content/Intent;

    .line 53
    .line 54
    check-cast p0, La3/i;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-direct {p1, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_3
    new-instance p0, Lai/n;

    .line 71
    .line 72
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 73
    .line 74
    .line 75
    throw p0
.end method

.method public static final b(LY2/a;LZ2/o1;ILoi/l;)Landroid/content/Intent;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY2/a;",
            "LZ2/o1;",
            "I",
            "Loi/l<",
            "-",
            "LY2/c;",
            "+",
            "LY2/c;",
            ">;)",
            "Landroid/content/Intent;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, LY2/g;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, LY2/g;

    .line 6
    .line 7
    invoke-interface {p0}, LY2/g;->getParameters()LY2/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    check-cast p3, LY2/c;

    .line 16
    .line 17
    invoke-static {p0, p1, p3}, Landroidx/glance/appwidget/action/a;->e(LY2/g;LZ2/o1;LY2/c;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    if-nez p3, :cond_0

    .line 26
    .line 27
    sget-object p3, La3/d;->CALLBACK:La3/d;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/content/Intent;->getFlags()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1, p2, p3, v0}, La3/c;->b(LZ2/o1;ILa3/d;Ljava/lang/String;)Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    :cond_0
    return-object p0

    .line 45
    :cond_1
    instance-of v0, p0, La3/o;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    check-cast p0, La3/o;

    .line 50
    .line 51
    invoke-static {p0, p1}, Landroidx/glance/appwidget/action/a;->d(La3/o;LZ2/o1;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-interface {p0}, La3/o;->b()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_2

    .line 60
    .line 61
    sget-object p0, La3/d;->FOREGROUND_SERVICE:La3/d;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object p0, La3/d;->SERVICE:La3/d;

    .line 65
    .line 66
    :goto_0
    invoke-static {p3, p1, p2, p0}, La3/c;->a(Landroid/content/Intent;LZ2/o1;ILa3/d;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_3
    instance-of v0, p0, La3/h;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    check-cast p0, La3/h;

    .line 76
    .line 77
    invoke-static {p0, p1}, Landroidx/glance/appwidget/action/a;->a(La3/h;LZ2/o1;)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    sget-object p3, La3/d;->BROADCAST:La3/d;

    .line 82
    .line 83
    invoke-static {p0, p1, p2, p3}, La3/c;->a(Landroid/content/Intent;LZ2/o1;ILa3/d;)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_4
    instance-of v0, p0, La3/g;

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    if-nez v0, :cond_8

    .line 92
    .line 93
    instance-of p3, p0, LY2/e;

    .line 94
    .line 95
    if-eqz p3, :cond_6

    .line 96
    .line 97
    iget-object p3, p1, LZ2/o1;->n:Landroid/content/ComponentName;

    .line 98
    .line 99
    if-eqz p3, :cond_5

    .line 100
    .line 101
    check-cast p0, LY2/e;

    .line 102
    .line 103
    iget-object p0, p0, LY2/e;->a:Ljava/lang/String;

    .line 104
    .line 105
    new-instance v0, Landroid/content/Intent;

    .line 106
    .line 107
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, p3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    const-string v0, "ACTION_TRIGGER_LAMBDA"

    .line 115
    .line 116
    invoke-virtual {p3, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    const-string v0, "EXTRA_ACTION_KEY"

    .line 121
    .line 122
    invoke-virtual {p3, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    const-string p3, "EXTRA_APPWIDGET_ID"

    .line 127
    .line 128
    iget v0, p1, LZ2/o1;->b:I

    .line 129
    .line 130
    invoke-virtual {p0, p3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    sget-object p3, La3/d;->BROADCAST:La3/d;

    .line 135
    .line 136
    invoke-static {p0, p1, p2, p3}, La3/c;->a(Landroid/content/Intent;LZ2/o1;ILa3/d;)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 142
    .line 143
    const-string p1, "In order to use LambdaAction, actionBroadcastReceiver must be provided"

    .line 144
    .line 145
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :cond_6
    instance-of p3, p0, La3/f;

    .line 150
    .line 151
    if-eqz p3, :cond_7

    .line 152
    .line 153
    check-cast p0, La3/f;

    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    new-instance p3, LSb/J4;

    .line 159
    .line 160
    const/4 v0, 0x1

    .line 161
    invoke-direct {p3, p0, v0}, LSb/J4;-><init>(Ljava/lang/Object;I)V

    .line 162
    .line 163
    .line 164
    invoke-static {v1, p1, p2, p3}, Landroidx/glance/appwidget/action/a;->b(LY2/a;LZ2/o1;ILoi/l;)Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    return-object p0

    .line 169
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    new-instance p2, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    const-string p3, "Cannot create fill-in Intent for action type: "

    .line 174
    .line 175
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p1

    .line 193
    :cond_8
    sget p2, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;->a:I

    .line 194
    .line 195
    check-cast p0, La3/g;

    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    invoke-interface {p3, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    check-cast p0, LY2/c;

    .line 205
    .line 206
    invoke-static {p1, p0}, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver$a;->a(LZ2/o1;LY2/c;)Landroid/content/Intent;

    .line 207
    .line 208
    .line 209
    throw v1
.end method

.method public static final c(LY2/a;LZ2/o1;ILoi/l;I)Landroid/app/PendingIntent;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY2/a;",
            "LZ2/o1;",
            "I",
            "Loi/l<",
            "-",
            "LY2/c;",
            "+",
            "LY2/c;",
            ">;I)",
            "Landroid/app/PendingIntent;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, LY2/g;

    .line 2
    .line 3
    const/high16 v1, 0x8000000

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p0, LY2/g;

    .line 9
    .line 10
    invoke-interface {p0}, LY2/g;->getParameters()LY2/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    check-cast p3, LY2/c;

    .line 19
    .line 20
    iget-object v0, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {p0, p1, p3}, Landroidx/glance/appwidget/action/a;->e(LY2/g;LZ2/o1;LY2/c;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    sget-object v3, La3/d;->CALLBACK:La3/d;

    .line 33
    .line 34
    invoke-virtual {p3}, Landroid/content/Intent;->getFlags()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-static {p1, p2, v3, v4}, La3/c;->b(LZ2/o1;ILa3/d;Ljava/lang/String;)Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p3, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    or-int p1, p4, v1

    .line 52
    .line 53
    invoke-interface {p0}, LY2/g;->a()Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {v0, v2, p3, p1, p0}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_1
    instance-of v0, p0, La3/o;

    .line 63
    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    check-cast p0, La3/o;

    .line 67
    .line 68
    invoke-static {p0, p1}, Landroidx/glance/appwidget/action/a;->d(La3/o;LZ2/o1;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    sget-object v0, La3/d;->CALLBACK:La3/d;

    .line 79
    .line 80
    invoke-virtual {p3}, Landroid/content/Intent;->getFlags()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-static {p1, p2, v0, v3}, La3/c;->b(LZ2/o1;ILa3/d;Ljava/lang/String;)Landroid/net/Uri;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p3, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 93
    .line 94
    .line 95
    :cond_2
    invoke-interface {p0}, La3/o;->b()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_3

    .line 100
    .line 101
    iget-object p0, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 102
    .line 103
    const/high16 p1, 0xc000000

    .line 104
    .line 105
    invoke-static {p0, v2, p3, p1}, Landroid/app/PendingIntent;->getForegroundService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_3
    iget-object p0, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 111
    .line 112
    or-int p1, p4, v1

    .line 113
    .line 114
    invoke-static {p0, v2, p3, p1}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    return-object p0

    .line 119
    :cond_4
    instance-of v0, p0, La3/h;

    .line 120
    .line 121
    if-eqz v0, :cond_6

    .line 122
    .line 123
    iget-object p3, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 124
    .line 125
    check-cast p0, La3/h;

    .line 126
    .line 127
    invoke-static {p0, p1}, Landroidx/glance/appwidget/action/a;->a(La3/h;LZ2/o1;)Landroid/content/Intent;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-nez v0, :cond_5

    .line 136
    .line 137
    sget-object v0, La3/d;->CALLBACK:La3/d;

    .line 138
    .line 139
    invoke-virtual {p0}, Landroid/content/Intent;->getFlags()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-static {p1, p2, v0, v3}, La3/c;->b(LZ2/o1;ILa3/d;Ljava/lang/String;)Landroid/net/Uri;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 152
    .line 153
    .line 154
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    or-int p1, p4, v1

    .line 157
    .line 158
    invoke-static {p3, v2, p0, p1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_6
    instance-of v0, p0, La3/g;

    .line 164
    .line 165
    const/4 v3, 0x0

    .line 166
    if-nez v0, :cond_b

    .line 167
    .line 168
    instance-of p3, p0, LY2/e;

    .line 169
    .line 170
    if-eqz p3, :cond_8

    .line 171
    .line 172
    iget-object p3, p1, LZ2/o1;->n:Landroid/content/ComponentName;

    .line 173
    .line 174
    if-eqz p3, :cond_7

    .line 175
    .line 176
    check-cast p0, LY2/e;

    .line 177
    .line 178
    iget-object v0, p0, LY2/e;->a:Ljava/lang/String;

    .line 179
    .line 180
    new-instance v3, Landroid/content/Intent;

    .line 181
    .line 182
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v3, p3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    const-string v3, "ACTION_TRIGGER_LAMBDA"

    .line 190
    .line 191
    invoke-virtual {p3, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    const-string v3, "EXTRA_ACTION_KEY"

    .line 196
    .line 197
    invoke-virtual {p3, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 198
    .line 199
    .line 200
    move-result-object p3

    .line 201
    const-string v0, "EXTRA_APPWIDGET_ID"

    .line 202
    .line 203
    iget v3, p1, LZ2/o1;->b:I

    .line 204
    .line 205
    invoke-virtual {p3, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    sget-object v0, La3/d;->CALLBACK:La3/d;

    .line 210
    .line 211
    iget-object p0, p0, LY2/e;->a:Ljava/lang/String;

    .line 212
    .line 213
    invoke-static {p1, p2, v0, p0}, La3/c;->b(LZ2/o1;ILa3/d;Ljava/lang/String;)Landroid/net/Uri;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-virtual {p3, p0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 218
    .line 219
    .line 220
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    or-int p0, p4, v1

    .line 223
    .line 224
    iget-object p1, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 225
    .line 226
    invoke-static {p1, v2, p3, p0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    return-object p0

    .line 231
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 232
    .line 233
    const-string p1, "In order to use LambdaAction, actionBroadcastReceiver must be provided"

    .line 234
    .line 235
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p0

    .line 239
    :cond_8
    instance-of p3, p0, La3/f;

    .line 240
    .line 241
    if-eqz p3, :cond_a

    .line 242
    .line 243
    check-cast p0, La3/f;

    .line 244
    .line 245
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    new-instance p3, LSb/J4;

    .line 249
    .line 250
    const/4 v0, 0x1

    .line 251
    invoke-direct {p3, p0, v0}, LSb/J4;-><init>(Ljava/lang/Object;I)V

    .line 252
    .line 253
    .line 254
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 255
    .line 256
    const/16 v0, 0x1f

    .line 257
    .line 258
    if-lt p0, v0, :cond_9

    .line 259
    .line 260
    const/high16 p4, 0x2000000

    .line 261
    .line 262
    :cond_9
    invoke-static {v3, p1, p2, p3, p4}, Landroidx/glance/appwidget/action/a;->c(LY2/a;LZ2/o1;ILoi/l;I)Landroid/app/PendingIntent;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    return-object p0

    .line 267
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 268
    .line 269
    new-instance p2, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    const-string p3, "Cannot create PendingIntent for action type: "

    .line 272
    .line 273
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    throw p1

    .line 291
    :cond_b
    iget-object p2, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 292
    .line 293
    sget p2, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;->a:I

    .line 294
    .line 295
    check-cast p0, La3/g;

    .line 296
    .line 297
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    invoke-interface {p3, v3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    check-cast p0, LY2/c;

    .line 305
    .line 306
    invoke-static {p1, p0}, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver$a;->a(LZ2/o1;LY2/c;)Landroid/content/Intent;

    .line 307
    .line 308
    .line 309
    throw v3
.end method

.method public static final d(La3/o;LZ2/o1;)Landroid/content/Intent;
    .locals 2

    .line 1
    instance-of v0, p0, La3/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    check-cast p0, La3/q;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    instance-of v0, p0, La3/p;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    iget-object p1, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 28
    .line 29
    check-cast p0, La3/p;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    instance-of p1, p0, La3/r;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    check-cast p0, La3/r;

    .line 43
    .line 44
    iget-object p0, p0, La3/r;->a:Landroid/content/Intent;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_2
    new-instance p0, Lai/n;

    .line 48
    .line 49
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p0
.end method

.method public static final e(LY2/g;LZ2/o1;LY2/c;)Landroid/content/Intent;
    .locals 3

    .line 1
    instance-of v0, p0, LY2/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance p1, Landroid/content/Intent;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 9
    .line 10
    .line 11
    check-cast p0, LY2/i;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    instance-of v0, p0, LY2/h;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    iget-object p1, p1, LZ2/o1;->a:Landroid/content/Context;

    .line 28
    .line 29
    check-cast p0, LY2/h;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    move-object p0, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of p1, p0, La3/m;

    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    check-cast p0, La3/m;

    .line 44
    .line 45
    iget-object p0, p0, La3/m;->a:Landroid/content/Intent;

    .line 46
    .line 47
    :goto_0
    invoke-virtual {p2}, LY2/c;->a()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/util/Map$Entry;

    .line 79
    .line 80
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, LY2/c$a;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v1, v1, LY2/c$a;->a:Ljava/lang/String;

    .line 91
    .line 92
    new-instance v2, Lkotlin/Pair;

    .line 93
    .line 94
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    const/4 p1, 0x0

    .line 102
    new-array p1, p1, [Lkotlin/Pair;

    .line 103
    .line 104
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, [Lkotlin/Pair;

    .line 109
    .line 110
    array-length p2, p1

    .line 111
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, [Lkotlin/Pair;

    .line 116
    .line 117
    invoke-static {p1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 126
    .line 127
    new-instance p2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v0, "Action type not defined in app widget package: "

    .line 130
    .line 131
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p1
.end method
