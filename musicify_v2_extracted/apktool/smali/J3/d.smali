.class public final synthetic LJ3/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$b;
.implements LJ4/i4$f;
.implements LDh/g;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ3/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lz3/q;)V
    .locals 2

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    new-instance v0, LJ3/b$b;

    .line 4
    .line 5
    iget-object v1, p0, LJ3/d;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LJ3/K;

    .line 8
    .line 9
    iget-object v1, v1, LJ3/K;->e:Landroid/util/SparseArray;

    .line 10
    .line 11
    invoke-direct {v0, p2, v1}, LJ3/b$b;-><init>(Lz3/q;Landroid/util/SparseArray;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LJ3/d;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 17
    .line 18
    invoke-interface {p1, p0, v0}, LJ3/b;->e(Landroidx/media3/exoplayer/c;LJ3/b$b;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 4
    .line 5
    if-eqz p1, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_4

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    new-instance v1, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Ljava/util/HashMap;-><init>(I)V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->a(I)LB6/f;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    check-cast v3, LB6/i;

    .line 32
    .line 33
    iget-wide v4, v3, LB6/i;->a:J

    .line 34
    .line 35
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object v5, v3, LB6/i;->b:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iget-object v3, v3, LB6/i;->c:LB6/i$a;

    .line 45
    .line 46
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Ljava/util/Map$Entry;

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v3, p0, LJ3/d;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v3, LF/b;

    .line 85
    .line 86
    invoke-virtual {v3, v2}, LF/b;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 93
    .line 94
    sget-object v0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 95
    .line 96
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Ljava/lang/Long;

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 103
    .line 104
    .line 105
    move-result-wide v1

    .line 106
    new-instance v3, LM6/d;

    .line 107
    .line 108
    invoke-direct {v3, p1, v0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 109
    .line 110
    .line 111
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceNone:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 112
    .line 113
    iget-object p0, p0, LJ3/d;->b:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 116
    .line 117
    invoke-interface {p0, v3, p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->u(LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary$d;)Lzh/m;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0

    .line 122
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 123
    .line 124
    .line 125
    :cond_4
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 126
    .line 127
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 128
    .line 129
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 130
    .line 131
    .line 132
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    return-object p0
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    iget-object p3, p0, LJ3/d;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, LJ3/d;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LJ4/A1$a;

    .line 10
    .line 11
    invoke-virtual {p1, p2, p3, p0}, LJ4/b2;->H(LJ4/q2$e;Ljava/lang/String;LJ4/A1$a;)LZf/q;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
