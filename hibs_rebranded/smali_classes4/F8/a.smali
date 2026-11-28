.class public abstract LF8/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld8/h;


# static fields
.field public static final d:I = 0x4000

.field public static final e:I = 0x4000


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public b:I

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LF8/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    const/16 v0, 0x4000

    .line 12
    .line 13
    iput v0, p0, LF8/a;->b:I

    .line 14
    .line 15
    iput v0, p0, LF8/a;->c:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public b(Lb8/b;Lb8/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lg8/a;

    .line 2
    .line 3
    const/16 v1, 0x4000

    .line 4
    .line 5
    invoke-direct {v0, v1, v1, p1, p2}, Lg8/a;-><init>(IILb8/b;Lb8/b;)V

    .line 6
    .line 7
    .line 8
    new-instance p2, Ljava/io/ByteArrayOutputStream;

    .line 9
    .line 10
    invoke-direct {p2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ld8/e;

    .line 14
    .line 15
    invoke-direct {v1, p2}, Ld8/e;-><init>(Ljava/io/OutputStream;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LF8/a;->d()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v0, v2}, Lb8/a;->n(I)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lb8/e;->b:Lb8/e;

    .line 26
    .line 27
    sget-object v3, Lb8/e;->c:Lb8/e;

    .line 28
    .line 29
    invoke-static {v2, v3}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, Lb8/a;->t(Ljava/util/Set;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lg8/a;->b(Ld8/e;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, LF8/a;->f()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    new-array v0, v0, [B

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-interface {p0, p2, v0}, Ld8/h;->a([B[B)I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v1, v0, v2, p2}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 57
    .line 58
    .line 59
    new-instance p2, Ld8/d;

    .line 60
    .line 61
    invoke-direct {p2, v1}, Ld8/d;-><init>(Ljava/io/InputStream;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lg8/b;

    .line 65
    .line 66
    invoke-direct {v0}, Lg8/b;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p2}, Lg8/b;->d(Ld8/d;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Lg8/b;->w()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_0

    .line 77
    .line 78
    invoke-virtual {v0}, Lg8/b;->v()S

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    invoke-virtual {p0, p1}, LF8/a;->h(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Lg8/b;->u()S

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    invoke-virtual {p0, p1}, LF8/a;->g(I)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_0
    new-instance p2, Ljava/io/IOException;

    .line 94
    .line 95
    invoke-virtual {p1}, Lb8/b;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1}, Lb8/b;->c()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const/4 v1, 0x2

    .line 104
    new-array v1, v1, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object v0, v1, v2

    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    aput-object p1, v1, v0

    .line 110
    .line 111
    const-string p1, "BIND %s (%s) failed."

    .line 112
    .line 113
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p2
.end method

.method public c(Lg8/f;)Lg8/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lg8/g;",
            ">(",
            "Lg8/f<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v2, Ld8/e;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Ld8/e;-><init>(Ljava/io/OutputStream;)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Lg8/e;

    .line 13
    .line 14
    invoke-direct {v3}, Lg8/e;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LF8/a;->d()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {v3, v4}, Lb8/a;->n(I)V

    .line 22
    .line 23
    .line 24
    sget-object v4, Lb8/e;->b:Lb8/e;

    .line 25
    .line 26
    sget-object v5, Lb8/e;->c:Lb8/e;

    .line 27
    .line 28
    invoke-static {v4, v5}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v3, v4}, Lb8/a;->t(Ljava/util/Set;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lg8/f;->e()S

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-virtual {v3, v4}, Lg8/e;->w(S)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lg8/f;->g()[B

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Lg8/e;->x([B)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v2}, Lg8/e;->b(Ld8/e;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p0}, LF8/a;->f()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    new-array v2, v2, [B

    .line 61
    .line 62
    new-instance v3, Lorg/apache/commons/lang3/mutable/MutableInt;

    .line 63
    .line 64
    invoke-direct {v3}, Lorg/apache/commons/lang3/mutable/MutableInt;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-interface {p0, v1, v2}, Ld8/h;->a([B[B)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-virtual {v3, v1}, Lorg/apache/commons/lang3/mutable/MutableInt;->setValue(I)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v4, Lg8/h;

    .line 80
    .line 81
    invoke-direct {v4}, Lg8/h;-><init>()V

    .line 82
    .line 83
    .line 84
    :goto_0
    new-instance v5, Ljava/io/ByteArrayInputStream;

    .line 85
    .line 86
    invoke-virtual {v3}, Lorg/apache/commons/lang3/mutable/MutableInt;->getValue()Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-direct {v5, v2, v0, v6}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 95
    .line 96
    .line 97
    new-instance v6, Ld8/d;

    .line 98
    .line 99
    invoke-direct {v6, v5}, Ld8/d;-><init>(Ljava/io/InputStream;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4, v6}, Lg8/h;->d(Ld8/d;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4}, Lg8/h;->u()[B

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {v1, v5}, Ljava/io/OutputStream;->write([B)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4}, Lb8/a;->l()Ljava/util/Set;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    sget-object v6, Lb8/e;->c:Lb8/e;

    .line 117
    .line 118
    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_3

    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 129
    .line 130
    invoke-direct {v2, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 131
    .line 132
    .line 133
    new-instance v1, Ld8/d;

    .line 134
    .line 135
    invoke-direct {v1, v2}, Ld8/d;-><init>(Ljava/io/InputStream;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4}, Lb8/a;->k()Lb8/d;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    sget-object v3, Lb8/d;->d:Lb8/d;

    .line 143
    .line 144
    if-eq v2, v3, :cond_2

    .line 145
    .line 146
    invoke-virtual {v4}, Lb8/a;->k()Lb8/d;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    sget-object v2, Lb8/d;->e:Lb8/d;

    .line 151
    .line 152
    if-eq p1, v2, :cond_1

    .line 153
    .line 154
    invoke-virtual {v4}, Lb8/a;->k()Lb8/d;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    sget-object v2, Lb8/d;->h:Lb8/d;

    .line 159
    .line 160
    if-ne p1, v2, :cond_0

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 164
    .line 165
    invoke-virtual {v4}, Lb8/a;->k()Lb8/d;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    const/4 v2, 0x2

    .line 170
    new-array v2, v2, [Ljava/lang/Object;

    .line 171
    .line 172
    aput-object v3, v2, v0

    .line 173
    .line 174
    const/4 v0, 0x1

    .line 175
    aput-object v1, v2, v0

    .line 176
    .line 177
    const-string v0, "Expected PDU %s but got: %s"

    .line 178
    .line 179
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_1
    :goto_1
    invoke-static {v1}, LG8/a;->c(Ld8/d;)LG8/a;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    throw p1

    .line 192
    :cond_2
    invoke-virtual {p1}, Lg8/f;->f()Lg8/g;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1, v1}, Lg8/g;->d(Ld8/d;)V

    .line 197
    .line 198
    .line 199
    return-object p1

    .line 200
    :cond_3
    invoke-interface {p0, v2}, Ld8/h;->read([B)I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    invoke-virtual {v3, v5}, Lorg/apache/commons/lang3/mutable/MutableInt;->setValue(I)V

    .line 205
    .line 206
    .line 207
    goto :goto_0
.end method

.method public d()I
    .locals 1

    .line 1
    iget-object v0, p0, LF8/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, LF8/a;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, LF8/a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public g(I)V
    .locals 0

    .line 1
    iput p1, p0, LF8/a;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public h(I)V
    .locals 0

    .line 1
    iput p1, p0, LF8/a;->b:I

    .line 2
    .line 3
    return-void
.end method
