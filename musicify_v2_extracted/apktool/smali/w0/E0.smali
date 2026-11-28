.class public final Lw0/E0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lui/f;

.field public final b:Lw0/Z3;

.field public final c:Lx0/T;

.field public final d:Lw0/H0;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public i:Ljava/lang/Long;

.field public j:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lui/f;Lw0/Z3;Lx0/T;Lw0/H0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/E0;->a:Lui/f;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/E0;->b:Lw0/Z3;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/E0;->c:Lx0/T;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/E0;->d:Lw0/H0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/E0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/E0;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/E0;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/E0;->h:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lx0/L;ILjava/util/Locale;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lw0/E0;->c:Lx0/T;

    .line 5
    .line 6
    iget-object p1, p1, Lx0/T;->a:Ljava/lang/String;

    .line 7
    .line 8
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string p2, "toUpperCase(...)"

    .line 15
    .line 16
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    array-length p2, p1

    .line 28
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p0, p0, Lw0/E0;->e:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    iget v1, p1, Lx0/L;->a:I

    .line 40
    .line 41
    iget-object v2, p0, Lw0/E0;->a:Lui/f;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Lui/f;->g(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v3, 0x2

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    iget p1, v2, Lui/d;->a:I

    .line 51
    .line 52
    invoke-static {p1, p3}, Lw0/M;->a(ILjava/util/Locale;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget p2, v2, Lui/d;->b:I

    .line 57
    .line 58
    invoke-static {p2, p3}, Lw0/M;->a(ILjava/util/Locale;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    array-length p2, p1

    .line 71
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p0, p0, Lw0/E0;->f:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_1
    iget-object v1, p0, Lw0/E0;->b:Lw0/Z3;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-wide v4, p1, Lx0/L;->d:J

    .line 88
    .line 89
    invoke-interface {v1, v4, v5}, Lw0/Z3;->a(J)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_2

    .line 94
    .line 95
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const/4 p2, 0x0

    .line 100
    iget-object v1, p0, Lw0/E0;->d:Lw0/H0;

    .line 101
    .line 102
    invoke-interface {v1, p1, p3, p2}, Lw0/H0;->b(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    array-length p2, p1

    .line 115
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iget-object p0, p0, Lw0/E0;->g:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_2
    if-ne p2, v0, :cond_4

    .line 127
    .line 128
    iget-object p1, p0, Lw0/E0;->j:Ljava/lang/Long;

    .line 129
    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 133
    .line 134
    .line 135
    move-result-wide v0

    .line 136
    goto :goto_0

    .line 137
    :cond_3
    const-wide v0, 0x7fffffffffffffffL

    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    :goto_0
    cmp-long p1, v4, v0

    .line 143
    .line 144
    if-gtz p1, :cond_6

    .line 145
    .line 146
    :cond_4
    if-ne p2, v3, :cond_7

    .line 147
    .line 148
    iget-object p1, p0, Lw0/E0;->i:Ljava/lang/Long;

    .line 149
    .line 150
    if-eqz p1, :cond_5

    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 153
    .line 154
    .line 155
    move-result-wide p1

    .line 156
    goto :goto_1

    .line 157
    :cond_5
    const-wide/high16 p1, -0x8000000000000000L

    .line 158
    .line 159
    :goto_1
    cmp-long p1, v4, p1

    .line 160
    .line 161
    if-gez p1, :cond_7

    .line 162
    .line 163
    :cond_6
    iget-object p0, p0, Lw0/E0;->h:Ljava/lang/String;

    .line 164
    .line 165
    return-object p0

    .line 166
    :cond_7
    const-string p0, ""

    .line 167
    .line 168
    return-object p0
.end method
