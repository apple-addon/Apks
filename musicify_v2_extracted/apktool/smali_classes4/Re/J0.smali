.class public final LRe/J0;
.super LF/w;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF/w<",
        "Ljava/lang/String;",
        "Lcom/google/android/gms/internal/measurement/A;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic g:LRe/G0;


# direct methods
.method public constructor <init>(LRe/G0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRe/J0;->g:LRe/G0;

    .line 2
    .line 3
    const/16 p1, 0x14

    .line 4
    .line 5
    invoke-direct {p0, p1}, LF/w;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/J0;->g:LRe/G0;

    .line 7
    .line 8
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 9
    .line 10
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 11
    .line 12
    sget-object v1, LRe/I;->n1:LRe/S;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, LRe/G0;->k:LRe/J0;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LRe/T3;->i()LRe/o;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, LRe/o;->i0(Ljava/lang/String;)LRe/q;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-string v3, "Populate EES config from database on cache miss. appId"

    .line 45
    .line 46
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 47
    .line 48
    invoke-virtual {v2, p1, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v0, LRe/q;->a:[B

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LRe/G0;->t(Ljava/lang/String;[B)Lcom/google/android/gms/internal/measurement/t1;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, p1, v0}, LRe/G0;->v(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, LF/w;->h()Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Lcom/google/android/gms/internal/measurement/A;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 72
    .line 73
    .line 74
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    iget-object v0, p0, LRe/G0;->h:LF/a;

    .line 85
    .line 86
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Lcom/google/android/gms/internal/measurement/t1;

    .line 91
    .line 92
    if-nez v3, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t1;->t()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_5

    .line 100
    .line 101
    invoke-virtual {v0, p1}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_4

    .line 106
    .line 107
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_4

    .line 112
    .line 113
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 118
    .line 119
    invoke-virtual {p0, p1, v0}, LRe/G0;->v(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_0
    invoke-virtual {v1}, LF/w;->h()Ljava/util/LinkedHashMap;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    check-cast p0, Lcom/google/android/gms/internal/measurement/A;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_5
    :goto_1
    return-object v2
.end method
