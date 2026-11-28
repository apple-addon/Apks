.class public final LEi/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;
.implements Lle/n;
.implements Lt6/b;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LEi/i;Ljava/util/List;LEi/S;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LEi/S;->a:I

    const-string v0, "classifierDescriptor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LEi/S;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LEi/S;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LEi/S;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LEi/S;->a:I

    iput-object p1, p0, LEi/S;->b:Ljava/lang/Object;

    iput-object p2, p0, LEi/S;->c:Ljava/lang/Object;

    iput-object p3, p0, LEi/S;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public A()V
    .locals 3

    .line 1
    sget v0, Lcom/apple/android/music/navigation/deeplink/z;->b:I

    .line 2
    .line 3
    sget-object v0, Lja/c;->a:Lja/c;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    sget-object v2, Lja/c;->d:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LEi/S;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LU5/G;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, v0}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lge/K;

    .line 4
    .line 5
    iget-object v0, p0, LEi/S;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lbe/Q;

    .line 8
    .line 9
    iget v0, v0, Lbe/Q;->G:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    const-string v0, "Not active connection"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lne/m;->j(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LEi/S;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lbe/e$d;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lge/j;

    .line 32
    .line 33
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object p0, p0, LEi/S;->d:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 49
    .line 50
    .line 51
    const/16 p0, 0xc

    .line 52
    .line 53
    invoke-virtual {p1, v1, p0}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    invoke-virtual {p2, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LEi/S;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJd/c;

    .line 4
    .line 5
    iget-object v0, v0, LJd/c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    iget-object v1, p0, LEi/S;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, LZh/a;

    .line 12
    .line 13
    invoke-interface {v1}, LZh/a;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LOd/d;

    .line 18
    .line 19
    iget-object p0, p0, LEi/S;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LEi/N;

    .line 22
    .line 23
    invoke-virtual {p0}, LEi/N;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LNd/e;

    .line 28
    .line 29
    new-instance v2, LNd/d;

    .line 30
    .line 31
    invoke-direct {v2, v0, v1, p0}, LNd/d;-><init>(Landroid/content/Context;LOd/d;LNd/e;)V

    .line 32
    .line 33
    .line 34
    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, LEi/S;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "NavDeepLinkRequest{"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LEi/S;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Landroid/net/Uri;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const-string v2, " uri="

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, p0, LEi/S;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    const-string v2, " action="

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object p0, p0, LEi/S;->d:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Ljava/lang/String;

    .line 53
    .line 54
    if-eqz p0, :cond_2

    .line 55
    .line 56
    const-string v1, " mimetype="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    :cond_2
    const-string p0, " }"

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const-string v0, "toString(...)"

    .line 74
    .line 75
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public u(I)V
    .locals 5

    .line 1
    const-string v0, "install_referrer"

    .line 2
    .line 3
    sget-object v1, Lja/c;->a:Lja/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    sget-object v3, Lja/c;->d:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v1, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LEi/S;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lt6/a;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, LEi/S;->d:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/music/navigation/deeplink/z;

    .line 29
    .line 30
    :try_start_0
    invoke-virtual {v1}, Lt6/a;->h1()LMf/c;

    .line 31
    .line 32
    .line 33
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-object v3, v3, LMf/c;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Landroid/os/Bundle;

    .line 37
    .line 38
    :try_start_1
    sget v4, Lcom/apple/android/music/navigation/deeplink/z;->b:I

    .line 39
    .line 40
    const-string v4, "install_version"

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    const-string v4, "google_play_instant"

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {p1, v0}, Lcom/apple/android/music/navigation/deeplink/z;->a(Lcom/apple/android/music/navigation/deeplink/z;Ljava/lang/String;)Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    :goto_0
    invoke-static {p1}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_0

    .line 72
    .line 73
    sget v0, Lcom/apple/android/music/navigation/deeplink/z;->b:I

    .line 74
    .line 75
    :cond_0
    instance-of v0, p1, Lai/q$a;

    .line 76
    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    move-object p1, v2

    .line 80
    :cond_1
    check-cast p1, Landroid/net/Uri;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    sget p1, Lcom/apple/android/music/navigation/deeplink/z;->b:I

    .line 84
    .line 85
    move-object p1, v2

    .line 86
    :goto_1
    sget v0, Lcom/apple/android/music/navigation/deeplink/z;->b:I

    .line 87
    .line 88
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    const/4 v0, 0x3

    .line 92
    iput v0, v1, Lt6/a;->b:I

    .line 93
    .line 94
    iget-object v0, v1, Lt6/a;->e:Lt6/a$a;

    .line 95
    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    const/4 v0, 0x2

    .line 99
    const-string v3, "InstallReferrerClient"

    .line 100
    .line 101
    invoke-static {v3, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 102
    .line 103
    .line 104
    iget-object v0, v1, Lt6/a;->c:Landroid/content/Context;

    .line 105
    .line 106
    iget-object v3, v1, Lt6/a;->e:Lt6/a$a;

    .line 107
    .line 108
    invoke-virtual {v0, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 109
    .line 110
    .line 111
    iput-object v2, v1, Lt6/a;->e:Lt6/a$a;

    .line 112
    .line 113
    :cond_3
    iput-object v2, v1, Lt6/a;->d:LTd/a;

    .line 114
    .line 115
    iget-object p0, p0, LEi/S;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, LU5/G;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    return-void
.end method
