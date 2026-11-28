.class public final Lvg/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LVe/j<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LVe/F;

.field public final synthetic b:Lvg/u;


# direct methods
.method public constructor <init>(Lvg/u;LVe/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/s;->b:Lvg/u;

    .line 5
    .line 6
    iput-object p2, p0, Lvg/s;->a:LVe/F;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)LVe/k;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "FirebaseCrashlytics"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lvg/s;->b:Lvg/u;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    invoke-static {v1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    .line 18
    sget-object p0, Lvg/u;->s:Lvg/m;

    .line 19
    .line 20
    iget-object p1, v3, Lvg/u;->g:LBg/g;

    .line 21
    .line 22
    iget-object p1, p1, LBg/g;->c:Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Ljava/io/File;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object p0, v3, Lvg/u;->m:Lvg/S;

    .line 53
    .line 54
    iget-object p0, p0, Lvg/S;->b:LBg/e;

    .line 55
    .line 56
    iget-object p0, p0, LBg/e;->b:LBg/g;

    .line 57
    .line 58
    iget-object p1, p0, LBg/g;->e:Ljava/io/File;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1}, LBg/e;->a(Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, LBg/g;->f:Ljava/io/File;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {p1}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, LBg/e;->a(Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, p0, LBg/g;->g:Ljava/io/File;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0}, LBg/g;->f([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, LBg/e;->a(Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, v3, Lvg/u;->q:LVe/l;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, LVe/l;->d(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v2}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :cond_1
    const/4 v0, 0x3

    .line 108
    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    iget-object v0, v3, Lvg/u;->b:Lvg/E;

    .line 116
    .line 117
    if-eqz p1, :cond_2

    .line 118
    .line 119
    iget-object p1, v0, Lvg/E;->g:LVe/l;

    .line 120
    .line 121
    invoke-virtual {p1, v2}, LVe/l;->d(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object p1, v3, Lvg/u;->e:Lwg/i;

    .line 125
    .line 126
    iget-object p1, p1, Lwg/i;->a:Lwg/b;

    .line 127
    .line 128
    new-instance v0, Lvg/r;

    .line 129
    .line 130
    invoke-direct {v0, p0}, Lvg/r;-><init>(Lvg/s;)V

    .line 131
    .line 132
    .line 133
    iget-object p0, p0, Lvg/s;->a:LVe/F;

    .line 134
    .line 135
    invoke-virtual {p0, p1, v0}, LVe/F;->q(Ljava/util/concurrent/Executor;LVe/j;)LVe/k;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 144
    .line 145
    const-string p1, "An invalid data collection token was used."

    .line 146
    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p0
.end method
