.class public final LJ4/A;
.super LJ4/o1;
.source "MusicApp"


# instance fields
.field public final t:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "LJ4/A1$a;",
            "LK4/d;",
            ">;"
        }
    .end annotation
.end field

.field public final u:LJ4/x;


# direct methods
.method public constructor <init>(Landroid/content/Context;LJ4/x;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, LJ4/o1;-><init>(Landroid/content/Context;LJ4/B;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LJ4/A;->t:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance p1, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, LJ4/A;->u:LJ4/x;

    .line 17
    .line 18
    sget-object p0, LUf/m0;->g:LUf/m0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final h()LJ4/B;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/A;->u:LJ4/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l0()LJ4/s4;
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/o1;->j:LK4/d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o1$c;->b:LJ4/s4;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/HashSet;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/s4;->a:LUf/L;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, LJ4/r4;->e:LUf/l0;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_0

    .line 27
    .line 28
    new-instance v2, LJ4/r4;

    .line 29
    .line 30
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-direct {v2, v3}, LJ4/r4;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p0, LJ4/s4;

    .line 50
    .line 51
    invoke-direct {p0, v0}, LJ4/s4;-><init>(Ljava/util/HashSet;)V

    .line 52
    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 56
    .line 57
    iget-object p0, p0, LJ4/o1$c;->b:LJ4/s4;

    .line 58
    .line 59
    return-object p0
.end method

.method public final p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/o1;->j:LK4/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ4/A;->l0()LJ4/s4;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, v1, LJ4/s4;->a:LUf/L;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-super {p0, p1, p2}, LJ4/o1;->p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    if-eqz v0, :cond_4

    .line 24
    .line 25
    new-instance v1, LZf/v;

    .line 26
    .line 27
    invoke-direct {v1}, LZf/b;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v2, p1, LJ4/r4;->b:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v3, LJ4/z;

    .line 33
    .line 34
    invoke-direct {v3, p0, p1, p2, v1}, LJ4/z;-><init>(LJ4/A;LJ4/r4;Landroid/os/Bundle;LZf/v;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_3

    .line 42
    .line 43
    iget-object p0, v0, LK4/d;->a:LK4/d$f;

    .line 44
    .line 45
    iget-object p1, p0, LK4/d$e;->b:Landroid/media/browse/MediaBrowser;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/media/browse/MediaBrowser;->isConnected()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, LK4/d$e;->f:LK4/d$i;

    .line 54
    .line 55
    if-nez p1, :cond_1

    .line 56
    .line 57
    const-string p1, "The connected service doesn\'t support sendCustomAction."

    .line 58
    .line 59
    invoke-static {p1}, LC3/x;->f(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, LK4/d$e;->d:LK4/d$a;

    .line 63
    .line 64
    new-instance p1, LK4/e;

    .line 65
    .line 66
    invoke-direct {p1, v3, v2, p2}, LK4/e;-><init>(LJ4/z;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 70
    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_1
    new-instance v0, LK4/d$d;

    .line 74
    .line 75
    iget-object v4, p0, LK4/d$e;->d:LK4/d$a;

    .line 76
    .line 77
    invoke-direct {v0, v2, p2, v3, v4}, LK4/d$d;-><init>(Ljava/lang/String;Landroid/os/Bundle;LJ4/z;LK4/d$a;)V

    .line 78
    .line 79
    .line 80
    :try_start_0
    iget-object v4, p0, LK4/d$e;->g:Landroid/os/Messenger;

    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    new-instance v5, Landroid/os/Bundle;

    .line 86
    .line 87
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v6, "data_custom_action"

    .line 91
    .line 92
    invoke-virtual {v5, v6, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v6, "data_custom_action_extras"

    .line 96
    .line 97
    invoke-virtual {v5, v6, p2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 98
    .line 99
    .line 100
    sget-object v6, Ld/b;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 101
    .line 102
    invoke-static {v0, v6}, LK4/c;->a(Landroid/os/Parcelable;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v6, "data_result_receiver"

    .line 107
    .line 108
    invoke-virtual {v5, v6, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 109
    .line 110
    .line 111
    const/16 v0, 0x9

    .line 112
    .line 113
    invoke-virtual {p1, v0, v5, v4}, LK4/d$i;->a(ILandroid/os/Bundle;Landroid/os/Messenger;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 114
    .line 115
    .line 116
    return-object v1

    .line 117
    :catch_0
    move-exception p1

    .line 118
    new-instance v0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const-string v4, "Remote error sending a custom action: action="

    .line 121
    .line 122
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v4, ", extras="

    .line 129
    .line 130
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sget-object v4, LC3/x;->a:Ljava/lang/Object;

    .line 141
    .line 142
    monitor-enter v4

    .line 143
    :try_start_1
    invoke-static {v0, p1}, LC3/x;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 147
    iget-object p0, p0, LK4/d$e;->d:LK4/d$a;

    .line 148
    .line 149
    new-instance p1, LK4/f;

    .line 150
    .line 151
    invoke-direct {p1, v3, v2, p2}, LK4/f;-><init>(LJ4/z;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 155
    .line 156
    .line 157
    return-object v1

    .line 158
    :catchall_0
    move-exception p0

    .line 159
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 160
    throw p0

    .line 161
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    new-instance p1, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    const-string v0, "Cannot send a custom action ("

    .line 166
    .line 167
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v0, ") with extras "

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string p2, " because the browser is not connected to the service."

    .line 182
    .line 183
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p0

    .line 194
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 195
    .line 196
    const-string p1, "action cannot be empty"

    .line 197
    .line 198
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw p0

    .line 202
    :cond_4
    const/4 p0, -0x4

    .line 203
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    return-object p0
.end method

.method public final release()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/A;->t:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LK4/d;

    .line 22
    .line 23
    invoke-virtual {v2}, LK4/d;->a()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 28
    .line 29
    .line 30
    invoke-super {p0}, LJ4/o1;->release()V

    .line 31
    .line 32
    .line 33
    return-void
.end method
