.class public final synthetic LG4/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/r;
.implements LC3/w$a;
.implements LDh/e;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/g0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LG4/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;LR3/t;)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LG4/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/s;)V
    .locals 0

    .line 3
    const/4 p1, 0x7

    iput p1, p0, LG4/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Ljava/lang/Object;)Ltb/c$a;
    .locals 0

    .line 1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance p0, Ltb/c$a;

    .line 5
    .line 6
    invoke-direct {p0}, Ltb/c$a;-><init>()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget p0, p0, LG4/f;->a:I

    .line 2
    .line 3
    sparse-switch p0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Integer;

    .line 7
    .line 8
    const-class p0, Ls8/k;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_5

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v0, "1"

    .line 37
    .line 38
    invoke-static {v0}, Ls8/k;->a(Ljava/lang/String;)Ljava/io/File;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    array-length v1, v0

    .line 56
    const/4 v2, 0x0

    .line 57
    move v3, v2

    .line 58
    :goto_0
    if-ge v3, v1, :cond_3

    .line 59
    .line 60
    aget-object v4, v0, v3

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const-string v6, "."

    .line 67
    .line 68
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_2

    .line 73
    .line 74
    const-string v6, "."

    .line 75
    .line 76
    invoke-virtual {v5, v6}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-virtual {v5, v2, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    goto :goto_1

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_5

    .line 87
    :cond_2
    :goto_1
    invoke-static {p1, v4, v5}, Ls8/k;->d(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    sget-object v0, LWh/a;->c:LOh/f;

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    new-instance v0, LG4/c;

    .line 108
    .line 109
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 110
    .line 111
    .line 112
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 113
    .line 114
    invoke-virtual {p1, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 115
    .line 116
    .line 117
    monitor-exit p0

    .line 118
    goto :goto_4

    .line 119
    :cond_4
    :goto_2
    monitor-exit p0

    .line 120
    goto :goto_4

    .line 121
    :cond_5
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    :goto_4
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 123
    .line 124
    return-void

    .line 125
    :goto_5
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    throw p1

    .line 127
    :sswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 128
    .line 129
    sget p0, Lcom/apple/android/music/library/fragments/Y;->Z:I

    .line 130
    .line 131
    return-void

    .line 132
    :sswitch_1
    check-cast p1, Lcom/apple/android/music/figarometrics/events/Event;

    .line 133
    .line 134
    sget-object p0, LN8/j;->h:LHd/b;

    .line 135
    .line 136
    return-void

    .line 137
    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv6/e;

    .line 2
    .line 3
    iget-object p0, p1, Lv6/e;->b:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public createExtractors()[LZ3/n;
    .locals 2

    .line 1
    new-instance p0, LG4/g;

    .line 2
    .line 3
    invoke-direct {p0}, LG4/g;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    new-array v0, v0, [LZ3/n;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/p;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->m(Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
