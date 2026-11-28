.class public final LJ4/u;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:J

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:LJ4/A1$a;

.field public final f:LJ4/t4;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x24

    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LJ4/u;->g:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LJ4/u;->h:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LJ4/u;->i:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LJ4/u;->j:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LJ4/u;->k:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LJ4/u;->l:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "LJ4/A1$a;",
            "LJ4/t4;",
            "TV;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/u;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, LJ4/u;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LJ4/u;->e:LJ4/A1$a;

    .line 9
    .line 10
    iput-object p5, p0, LJ4/u;->f:LJ4/t4;

    .line 11
    .line 12
    iput-object p6, p0, LJ4/u;->c:Ljava/lang/Object;

    .line 13
    .line 14
    iput p7, p0, LJ4/u;->d:I

    .line 15
    .line 16
    return-void
.end method

.method public static a(ILandroid/os/Bundle;)LJ4/u;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, LJ4/u;->g:Ljava/lang/String;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    sget-object v1, LJ4/u;->h:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    .line 13
    .line 14
    move-result-wide v5

    .line 15
    invoke-virtual {p1, v1, v5, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v5

    .line 19
    sget-object v1, LJ4/u;->i:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v3, 0x0

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    move-object v7, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v1}, LJ4/A1$a;->a(Landroid/os/Bundle;)LJ4/A1$a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object v7, v1

    .line 35
    :goto_0
    sget-object v1, LJ4/u;->l:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-static {v1}, LJ4/t4;->a(Landroid/os/Bundle;)LJ4/t4;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :goto_1
    move-object v8, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    if-eqz v4, :cond_2

    .line 50
    .line 51
    new-instance v1, LJ4/t4;

    .line 52
    .line 53
    invoke-direct {v1, v4}, LJ4/t4;-><init>(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move-object v8, v3

    .line 58
    :goto_2
    sget-object v1, LJ4/u;->k:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    if-eq v10, v0, :cond_7

    .line 65
    .line 66
    const/4 v1, 0x2

    .line 67
    sget-object v9, LJ4/u;->j:Ljava/lang/String;

    .line 68
    .line 69
    if-eq v10, v1, :cond_8

    .line 70
    .line 71
    const/4 v1, 0x3

    .line 72
    if-eq v10, v1, :cond_4

    .line 73
    .line 74
    const/4 p0, 0x4

    .line 75
    if-ne v10, p0, :cond_3

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_4
    invoke-virtual {p1, v9}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_5

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    invoke-static {p1}, Lz3/i;->a(Landroid/os/IBinder;)LUf/E;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 96
    .line 97
    new-instance v1, LUf/E$a;

    .line 98
    .line 99
    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 100
    .line 101
    .line 102
    :goto_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-ge v2, v3, :cond_6

    .line 107
    .line 108
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Landroid/os/Bundle;

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    invoke-static {p0, v3}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v1, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    add-int/2addr v2, v0

    .line 125
    goto :goto_3

    .line 126
    :cond_6
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    :cond_7
    :goto_4
    move-object v9, v3

    .line 131
    goto :goto_5

    .line 132
    :cond_8
    invoke-virtual {p1, v9}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-nez p1, :cond_9

    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_9
    invoke-static {p0, p1}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    goto :goto_4

    .line 144
    :goto_5
    new-instance v3, LJ4/u;

    .line 145
    .line 146
    invoke-direct/range {v3 .. v10}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    return-object v3
.end method

.method public static b(I)LJ4/u;
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(I)",
            "LJ4/u<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v5, LJ4/t4;

    .line 2
    .line 3
    const-string v0, "no error message provided"

    .line 4
    .line 5
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v5, v0, p0, v1}, LJ4/t4;-><init>(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LJ4/u;

    .line 11
    .line 12
    iget v1, v5, LJ4/t4;->a:I

    .line 13
    .line 14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    const/4 v7, 0x4

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    invoke-direct/range {v0 .. v7}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static c(Lz3/w;LJ4/A1$a;)LJ4/u;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/w;",
            "LJ4/A1$a;",
            ")",
            "LJ4/u<",
            "Lz3/w;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, LJ4/u;->e(Lz3/w;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ4/u;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v7, 0x2

    .line 12
    const/4 v1, 0x0

    .line 13
    move-object v6, p0

    .line 14
    move-object v4, p1

    .line 15
    invoke-direct/range {v0 .. v7}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static d(Ljava/util/List;LJ4/A1$a;)LJ4/u;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;",
            "LJ4/A1$a;",
            ")",
            "LJ4/u<",
            "LUf/E<",
            "Lz3/w;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lz3/w;

    .line 16
    .line 17
    invoke-static {v1}, LJ4/u;->e(Lz3/w;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v2, LJ4/u;

    .line 22
    .line 23
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    invoke-static {p0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    const/4 v9, 0x3

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v6, p1

    .line 35
    invoke-direct/range {v2 .. v9}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    return-object v2
.end method

.method public static e(Lz3/w;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz3/w;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    const-string v2, "mediaId must not be empty"

    .line 10
    .line 11
    invoke-static {v2, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 15
    .line 16
    iget-object v0, p0, Lz3/y;->r:Ljava/lang/Boolean;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    move v0, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v2

    .line 24
    :goto_0
    const-string v3, "mediaMetadata must specify isBrowsable"

    .line 25
    .line 26
    invoke-static {v3, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lz3/y;->s:Ljava/lang/Boolean;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v1, v2

    .line 35
    :goto_1
    const-string p0, "mediaMetadata must specify isPlayable"

    .line 36
    .line 37
    invoke-static {p0, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
