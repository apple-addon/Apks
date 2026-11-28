.class public LK4/g$d$a;
.super Landroid/service/media/MediaBrowserService;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/g$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LK4/g$e;


# direct methods
.method public constructor <init>(LK4/g$e;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK4/g$d$a;->a:LK4/g$e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/service/media/MediaBrowserService;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroid/service/media/MediaBrowserService$BrowserRoot;
    .locals 11

    .line 1
    invoke-static {p3}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v1, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget-object p0, p0, LK4/g$d$a;->a:LK4/g$e;

    .line 16
    .line 17
    iget-object p3, p0, LK4/g$d;->d:LK4/g;

    .line 18
    .line 19
    const/4 v2, -0x1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const-string v4, "extra_client_version"

    .line 24
    .line 25
    invoke-virtual {v1, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Landroid/os/Messenger;

    .line 35
    .line 36
    iget-object v4, p3, LK4/g;->g:LK4/g$k;

    .line 37
    .line 38
    invoke-direct {v3, v4}, Landroid/os/Messenger;-><init>(Landroid/os/Handler;)V

    .line 39
    .line 40
    .line 41
    iput-object v3, p0, LK4/g$d;->c:Landroid/os/Messenger;

    .line 42
    .line 43
    const-string v3, "extra_service_version"

    .line 44
    .line 45
    const/4 v4, 0x2

    .line 46
    invoke-static {v4, v3}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iget-object v4, p0, LK4/g$d;->c:Landroid/os/Messenger;

    .line 51
    .line 52
    invoke-virtual {v4}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    const-string v5, "extra_messenger"

    .line 57
    .line 58
    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 59
    .line 60
    .line 61
    iget-object v4, p3, LK4/g;->h:LK4/A$h;

    .line 62
    .line 63
    if-eqz v4, :cond_2

    .line 64
    .line 65
    invoke-virtual {v4}, LK4/A$h;->a()LK4/b;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-nez v4, :cond_1

    .line 70
    .line 71
    move-object v4, v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-interface {v4}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    :goto_1
    const-string v5, "extra_session_binder"

    .line 78
    .line 79
    invoke-virtual {v3, v5, v4}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    iget-object v4, p0, LK4/g$d;->a:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    :goto_2
    const-string v4, "extra_calling_pid"

    .line 89
    .line 90
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-virtual {v1, v4}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :goto_3
    move v8, v2

    .line 98
    goto :goto_4

    .line 99
    :cond_3
    move-object v3, v0

    .line 100
    goto :goto_3

    .line 101
    :goto_4
    new-instance v5, LK4/g$c;

    .line 102
    .line 103
    iget-object v6, p0, LK4/g$d;->d:LK4/g;

    .line 104
    .line 105
    const/4 v10, 0x0

    .line 106
    move-object v7, p1

    .line 107
    move v9, p2

    .line 108
    invoke-direct/range {v5 .. v10}, LK4/g$c;-><init>(LK4/g;Ljava/lang/String;IILK4/g$j;)V

    .line 109
    .line 110
    .line 111
    iput-object v5, p3, LK4/g;->f:LK4/g$c;

    .line 112
    .line 113
    invoke-virtual {p3, v7, v9, v1}, LK4/g;->c(Ljava/lang/String;ILandroid/os/Bundle;)LK4/g$b;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iput-object v0, p3, LK4/g;->f:LK4/g$c;

    .line 118
    .line 119
    if-nez p1, :cond_4

    .line 120
    .line 121
    move-object p0, v0

    .line 122
    goto :goto_6

    .line 123
    :cond_4
    iget-object p0, p0, LK4/g$d;->c:Landroid/os/Messenger;

    .line 124
    .line 125
    if-eqz p0, :cond_5

    .line 126
    .line 127
    iget-object p0, p3, LK4/g;->d:Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_5
    iget-object p0, p1, LK4/g$b;->b:Landroid/os/Bundle;

    .line 133
    .line 134
    if-nez v3, :cond_6

    .line 135
    .line 136
    move-object v3, p0

    .line 137
    goto :goto_5

    .line 138
    :cond_6
    if-eqz p0, :cond_7

    .line 139
    .line 140
    invoke-virtual {v3, p0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 141
    .line 142
    .line 143
    :cond_7
    :goto_5
    new-instance p0, LK4/g$b;

    .line 144
    .line 145
    iget-object p1, p1, LK4/g$b;->a:Ljava/lang/String;

    .line 146
    .line 147
    invoke-direct {p0, p1, v3}, LK4/g$b;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 148
    .line 149
    .line 150
    :goto_6
    if-nez p0, :cond_8

    .line 151
    .line 152
    return-object v0

    .line 153
    :cond_8
    new-instance p1, Landroid/service/media/MediaBrowserService$BrowserRoot;

    .line 154
    .line 155
    iget-object p2, p0, LK4/g$b;->a:Ljava/lang/String;

    .line 156
    .line 157
    iget-object p0, p0, LK4/g$b;->b:Landroid/os/Bundle;

    .line 158
    .line 159
    invoke-direct {p1, p2, p0}, Landroid/service/media/MediaBrowserService$BrowserRoot;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 160
    .line 161
    .line 162
    return-object p1
.end method

.method public final onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/service/media/MediaBrowserService$Result<",
            "Ljava/util/List<",
            "Landroid/media/browse/MediaBrowser$MediaItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LK4/g$h;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LK4/g$h;-><init>(Landroid/service/media/MediaBrowserService$Result;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK4/g$d$a;->a:LK4/g$e;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance p2, LK4/l;

    .line 12
    .line 13
    invoke-direct {p2, p1, v0}, LK4/l;-><init>(Ljava/lang/String;LK4/g$h;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LK4/g$d;->d:LK4/g;

    .line 17
    .line 18
    iget-object v0, p0, LK4/g;->c:LK4/g$c;

    .line 19
    .line 20
    iput-object v0, p0, LK4/g;->f:LK4/g$c;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, LK4/g;->d(Ljava/lang/String;LK4/g$g;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, LK4/g;->f:LK4/g$c;

    .line 27
    .line 28
    return-void
.end method

.method public final onLoadItem(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/service/media/MediaBrowserService$Result<",
            "Landroid/media/browse/MediaBrowser$MediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LK4/g$h;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LK4/g$h;-><init>(Landroid/service/media/MediaBrowserService$Result;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK4/g$d$a;->a:LK4/g$e;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance p2, LK4/n;

    .line 12
    .line 13
    invoke-direct {p2, p1, v0}, LK4/n;-><init>(Ljava/lang/String;LK4/g$h;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LK4/g$d;->d:LK4/g;

    .line 17
    .line 18
    iget-object v0, p0, LK4/g;->c:LK4/g$c;

    .line 19
    .line 20
    iput-object v0, p0, LK4/g;->f:LK4/g$c;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, LK4/g;->f(Ljava/lang/String;LK4/g$g;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, LK4/g;->f:LK4/g$c;

    .line 27
    .line 28
    return-void
.end method
