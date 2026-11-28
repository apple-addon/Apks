.class public final LKa/c;
.super Lcom/apple/android/music/common/g;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:I

.field public final f:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/common/w0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKa/c;->d:Landroid/content/Context;

    .line 5
    .line 6
    iput p2, p0, LKa/c;->e:I

    .line 7
    .line 8
    new-instance p1, LF/a;

    .line 9
    .line 10
    const/4 p2, 0x4

    .line 11
    invoke-direct {p1, p2}, LF/b0;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LKa/c;->f:LF/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final r()Z
    .locals 3

    .line 1
    iget-object p0, p0, LKa/c;->f:LF/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LF/a;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF/a$e;

    .line 8
    .line 9
    invoke-virtual {p0}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x1

    .line 14
    :goto_0
    move-object v1, p0

    .line 15
    check-cast v1, LF/e;

    .line 16
    .line 17
    invoke-virtual {v1}, LF/e;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, LF/e;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/apple/android/music/common/w0;

    .line 28
    .line 29
    instance-of v2, v1, LKa/a;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    check-cast v1, LKa/a;

    .line 34
    .line 35
    iget-boolean v1, v1, LKa/a;->g:Z

    .line 36
    .line 37
    :goto_1
    and-int/2addr v0, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    return v0
.end method

.method public final release()V
    .locals 2

    .line 1
    iget-object p0, p0, LKa/c;->f:LF/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LF/a;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF/a$e;

    .line 8
    .line 9
    invoke-virtual {p0}, LF/a$e;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :goto_0
    move-object v0, p0

    .line 14
    check-cast v0, LF/e;

    .line 15
    .line 16
    invoke-virtual {v0}, LF/e;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, LF/e;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/common/w0;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->release()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public final removeItem(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final t(Lcom/apple/android/medialibrary/results/l;I)V
    .locals 3

    .line 1
    new-instance v0, LKa/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, v0, LKa/a;->e:I

    .line 8
    .line 9
    iget-object v1, p0, LKa/c;->d:Landroid/content/Context;

    .line 10
    .line 11
    iput-object v1, v0, LKa/a;->c:Landroid/content/Context;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq p2, v2, :cond_5

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq p2, v2, :cond_4

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    if-eq p2, v2, :cond_3

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    if-eq p2, v2, :cond_3

    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    if-eq p2, v2, :cond_2

    .line 27
    .line 28
    const/16 v2, 0x1b

    .line 29
    .line 30
    if-eq p2, v2, :cond_1

    .line 31
    .line 32
    const/16 v2, 0x1e

    .line 33
    .line 34
    if-eq p2, v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 38
    .line 39
    .line 40
    const p1, 0x7f140a02

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 52
    .line 53
    .line 54
    const p1, 0x7f140a0a

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 66
    .line 67
    .line 68
    const p1, 0x7f14020f

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 80
    .line 81
    .line 82
    const p1, 0x7f14018d

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 94
    .line 95
    .line 96
    const p1, 0x7f140b04

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_5
    invoke-virtual {v0, p1}, LKa/a;->n(Lcom/apple/android/medialibrary/results/l;)V

    .line 108
    .line 109
    .line 110
    const p1, 0x7f140b09

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v0, p1}, LKa/a;->setTitle(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :goto_0
    iget-object p0, p0, LKa/c;->f:LF/a;

    .line 121
    .line 122
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p0, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    return-void
.end method
