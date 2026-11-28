.class public final Lx7/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Lx7/c;

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:Z

.field public h:Z

.field public i:I

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lx7/c;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lx7/d;->d:I

    .line 6
    .line 7
    iput v0, p0, Lx7/d;->e:I

    .line 8
    .line 9
    iput v0, p0, Lx7/d;->f:I

    .line 10
    .line 11
    iput v0, p0, Lx7/d;->i:I

    .line 12
    .line 13
    iput-object p1, p0, Lx7/d;->a:Landroid/net/Uri;

    .line 14
    .line 15
    iput-object p2, p0, Lx7/d;->b:Lx7/c;

    .line 16
    .line 17
    new-instance p1, Lx7/d$a;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lx7/d$a;-><init>(Lx7/d;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-virtual {p2}, Lx7/c;->n()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ge v0, v1, :cond_d

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lx7/c;->h(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p2, v0}, Lx7/c;->m(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "Cache-Control"

    .line 38
    .line 39
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-static {v2, p1}, Lx7/a;->a(Ljava/lang/String;Lx7/a$a;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_1

    .line 49
    .line 50
    :cond_0
    const-string v3, "Pragma"

    .line 51
    .line 52
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/4 v4, 0x1

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    const-string v1, "no-cache"

    .line 60
    .line 61
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_c

    .line 66
    .line 67
    iput-boolean v4, p0, Lx7/d;->c:Z

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_1
    const-string v3, "If-None-Match"

    .line 72
    .line 73
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    iput-object v2, p0, Lx7/d;->q:Ljava/lang/String;

    .line 80
    .line 81
    goto/16 :goto_1

    .line 82
    .line 83
    :cond_2
    const-string v3, "If-Modified-Since"

    .line 84
    .line 85
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_3

    .line 90
    .line 91
    iput-object v2, p0, Lx7/d;->p:Ljava/lang/String;

    .line 92
    .line 93
    goto/16 :goto_1

    .line 94
    .line 95
    :cond_3
    const-string v3, "Authorization"

    .line 96
    .line 97
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_4

    .line 102
    .line 103
    iput-boolean v4, p0, Lx7/d;->h:Z

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    const-string v3, "Content-Length"

    .line 107
    .line 108
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_5

    .line 113
    .line 114
    :try_start_0
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    iput v1, p0, Lx7/d;->i:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_5
    const-string v3, "Transfer-Encoding"

    .line 122
    .line 123
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    if-eqz v3, :cond_6

    .line 128
    .line 129
    iput-object v2, p0, Lx7/d;->j:Ljava/lang/String;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    const-string v3, "User-Agent"

    .line 133
    .line 134
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-eqz v3, :cond_7

    .line 139
    .line 140
    iput-object v2, p0, Lx7/d;->k:Ljava/lang/String;

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_7
    const-string v3, "Host"

    .line 144
    .line 145
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_8

    .line 150
    .line 151
    iput-object v2, p0, Lx7/d;->l:Ljava/lang/String;

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_8
    const-string v3, "Connection"

    .line 155
    .line 156
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_9

    .line 161
    .line 162
    iput-object v2, p0, Lx7/d;->m:Ljava/lang/String;

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_9
    const-string v3, "Accept-Encoding"

    .line 166
    .line 167
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_a

    .line 172
    .line 173
    iput-object v2, p0, Lx7/d;->n:Ljava/lang/String;

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_a
    const-string v3, "Content-Type"

    .line 177
    .line 178
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_b

    .line 183
    .line 184
    iput-object v2, p0, Lx7/d;->o:Ljava/lang/String;

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_b
    const-string v3, "Proxy-Authorization"

    .line 188
    .line 189
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_c

    .line 194
    .line 195
    iput-object v2, p0, Lx7/d;->r:Ljava/lang/String;

    .line 196
    .line 197
    :catch_0
    :cond_c
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 198
    .line 199
    goto/16 :goto_0

    .line 200
    .line 201
    :cond_d
    return-void
.end method

.method public static synthetic a(Lx7/d;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/d;->c:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic b(Lx7/d;I)I
    .locals 0

    .line 1
    iput p1, p0, Lx7/d;->d:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lx7/d;I)I
    .locals 0

    .line 1
    iput p1, p0, Lx7/d;->e:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic d(Lx7/d;I)I
    .locals 0

    .line 1
    iput p1, p0, Lx7/d;->f:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic e(Lx7/d;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lx7/d;->g:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/d;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public B(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->n:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Accept-Encoding"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->n:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public C()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx7/d;->j:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Transfer-Encoding"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    const-string v2, "chunked"

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Lx7/d;->j:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public D(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->m:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Connection"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->m:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public E(I)V
    .locals 3

    .line 1
    iget v0, p0, Lx7/d;->i:I

    .line 2
    .line 3
    const-string v1, "Content-Length"

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq v0, v2, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eq p1, v2, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput p1, p0, Lx7/d;->i:I

    .line 25
    .line 26
    return-void
.end method

.method public F(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->o:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Content-Type"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->o:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public G(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Host"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->l:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public H(Ljava/util/Date;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->p:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "If-Modified-Since"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {p1}, Lv7/C;->a(Ljava/util/Date;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lx7/d;->p:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public I(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->q:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "If-None-Match"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->q:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public J(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx7/d;->k:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "User-Agent"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lx7/c;->p(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lx7/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lx7/d;->k:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public f(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    const-string v2, "Cookie"

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    const-string v2, "Cookie2"

    .line 36
    .line 37
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    :cond_1
    iget-object v2, p0, Lx7/d;->b:Lx7/c;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Ljava/util/List;

    .line 50
    .line 51
    invoke-virtual {v2, v1, v0}, Lx7/c;->b(Ljava/lang/String;Ljava/util/List;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-void
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/d;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lx7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->b:Lx7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/d;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/d;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public q()I
    .locals 1

    .line 1
    iget v0, p0, Lx7/d;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->a:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/d;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public w()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/d;->p:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lx7/d;->q:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public x()Z
    .locals 2

    .line 1
    const-string v0, "close"

    .line 2
    .line 3
    iget-object v1, p0, Lx7/d;->m:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public y()Z
    .locals 2

    .line 1
    const-string v0, "chunked"

    .line 2
    .line 3
    iget-object v1, p0, Lx7/d;->j:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/d;->c:Z

    .line 2
    .line 3
    return v0
.end method
