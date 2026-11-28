.class public final LAk/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/f;
.implements LDh/e;
.implements LVe/e;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LL3/e;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    const/4 v3, 0x5

    .line 4
    invoke-direct {v0, v3, v1, v2}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 5
    iput-object v0, p0, LAk/s;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAk/s;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "throwable"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LAk/s;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LE8/e;

    .line 11
    .line 12
    iget-object p0, p0, LE8/e;->d:Ls8/a;

    .line 13
    .line 14
    new-instance v0, LE8/i;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "DownloadManagerV3 "

    .line 21
    .line 22
    invoke-static {v1, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, LE8/i;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public b(LVe/k;)V
    .locals 9

    .line 1
    iget-object p0, p0, LAk/s;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/gms/internal/cast/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    sget-object v1, Lcom/google/android/gms/internal/cast/Z;->m:Lge/b;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, LVe/k;->k()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroid/os/Bundle;

    .line 23
    .line 24
    const-string v0, "com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    move v4, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v4, v3

    .line 37
    :goto_0
    if-eq v2, v4, :cond_1

    .line 38
    .line 39
    const-string v5, "not existed"

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const-string v5, "existed"

    .line 43
    .line 44
    :goto_1
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const-string v6, "The module-to-client output switcher flag %s"

    .line 49
    .line 50
    invoke-virtual {v1, v6, v5}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    if-eqz v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/Z;->k:Z

    .line 60
    .line 61
    :cond_2
    iget-boolean p1, p0, Lcom/google/android/gms/internal/cast/Z;->k:Z

    .line 62
    .line 63
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 64
    .line 65
    if-eqz v0, :cond_8

    .line 66
    .line 67
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/Z;->g:Lce/c;

    .line 68
    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_3
    if-eqz p1, :cond_4

    .line 73
    .line 74
    iget-boolean p1, v0, Lce/c;->y:Z

    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    move p1, v2

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move p1, v3

    .line 81
    :goto_2
    new-instance v4, LN4/q$a;

    .line 82
    .line 83
    invoke-direct {v4}, LN4/q$a;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-boolean p1, v4, LN4/q$a;->b:Z

    .line 87
    .line 88
    iget-boolean v5, v0, Lce/c;->l:Z

    .line 89
    .line 90
    iput-boolean v5, v4, LN4/q$a;->d:Z

    .line 91
    .line 92
    iget-boolean v6, v0, Lce/c;->k:Z

    .line 93
    .line 94
    iput-boolean v6, v4, LN4/q$a;->c:Z

    .line 95
    .line 96
    iget-boolean v0, v0, Lce/c;->T:Z

    .line 97
    .line 98
    iput-boolean v0, v4, LN4/q$a;->e:Z

    .line 99
    .line 100
    new-instance v0, LN4/q;

    .line 101
    .line 102
    invoke-direct {v0, v4}, LN4/q;-><init>(LN4/q$a;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v0}, LN4/m;->l(LN4/q;)V

    .line 106
    .line 107
    .line 108
    iget-boolean v0, p0, Lcom/google/android/gms/internal/cast/Z;->j:Z

    .line 109
    .line 110
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    filled-new-array {v4, v7, v8, v6}, [Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    const-string v6, "media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b"

    .line 131
    .line 132
    invoke-virtual {v1, v6, v4}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    .line 136
    .line 137
    if-eqz p0, :cond_6

    .line 138
    .line 139
    if-eqz v0, :cond_5

    .line 140
    .line 141
    if-eqz p1, :cond_5

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    move v2, v3

    .line 145
    :goto_3
    iput-boolean v2, p0, Lcom/google/android/gms/internal/cast/d0;->f:Z

    .line 146
    .line 147
    :cond_6
    if-eqz v0, :cond_7

    .line 148
    .line 149
    if-eqz p1, :cond_7

    .line 150
    .line 151
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzJ:Lcom/google/android/gms/internal/cast/N2;

    .line 152
    .line 153
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 154
    .line 155
    .line 156
    :cond_7
    if-eqz v5, :cond_8

    .line 157
    .line 158
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzK:Lcom/google/android/gms/internal/cast/N2;

    .line 159
    .line 160
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 161
    .line 162
    .line 163
    :cond_8
    :goto_4
    return-void
.end method

.method public c(LAk/d;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p0, p0, LAk/s;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LNj/l;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public g(LAk/d;LAk/E;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LAk/s;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LNj/l;

    .line 9
    .line 10
    invoke-virtual {p0, p2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
