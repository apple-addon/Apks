.class public final Lcom/google/protobuf/G0$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/G0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/G0$c$a;
    }
.end annotation


# static fields
.field public static final b:Lcom/google/protobuf/G0$c;


# instance fields
.field public final a:Lcom/google/protobuf/J0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/protobuf/G0$c;

    .line 2
    .line 3
    sget v1, Lcom/google/protobuf/J0;->b:I

    .line 4
    .line 5
    sget-object v1, Lcom/google/protobuf/J0$a;->a:Lcom/google/protobuf/J0;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Lcom/google/protobuf/G0$c;-><init>(Lcom/google/protobuf/J0;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/google/protobuf/G0$c;->b:Lcom/google/protobuf/G0$c;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lcom/google/protobuf/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/G0$c;->a:Lcom/google/protobuf/J0;

    .line 5
    .line 6
    return-void
.end method

.method public static d(IILjava/util/List;Lcom/google/protobuf/G0$d;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "*>;",
            "Lcom/google/protobuf/G0$d;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p3, v1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    const-string v1, ": "

    .line 23
    .line 24
    invoke-virtual {p3, v1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    and-int/lit8 v1, p1, 0x7

    .line 28
    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eq v1, v2, :cond_3

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    if-eq v1, v2, :cond_2

    .line 37
    .line 38
    const/4 v2, 0x3

    .line 39
    if-eq v1, v2, :cond_1

    .line 40
    .line 41
    const/4 v2, 0x5

    .line 42
    if-ne v1, v2, :cond_0

    .line 43
    .line 44
    check-cast v0, Ljava/lang/Integer;

    .line 45
    .line 46
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v1, "0x%08x"

    .line 51
    .line 52
    invoke-static {v3, v1, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string p2, "Bad tag: "

    .line 64
    .line 65
    invoke-static {p1, p2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_1
    check-cast v0, Lcom/google/protobuf/M0;

    .line 74
    .line 75
    invoke-static {v0, p3}, Lcom/google/protobuf/G0$c;->e(Lcom/google/protobuf/M0;Lcom/google/protobuf/G0$d;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_4

    .line 79
    .line 80
    :cond_2
    :try_start_0
    move-object v1, v0

    .line 81
    check-cast v1, Lcom/google/protobuf/h;

    .line 82
    .line 83
    sget-object v2, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 84
    .line 85
    new-instance v2, Lcom/google/protobuf/M0$a;

    .line 86
    .line 87
    invoke-direct {v2}, Lcom/google/protobuf/M0$a;-><init>()V
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_2

    .line 88
    .line 89
    .line 90
    :try_start_1
    invoke-virtual {v1}, Lcom/google/protobuf/h;->s()Lcom/google/protobuf/i;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v2, v1}, Lcom/google/protobuf/M0$a;->f(Lcom/google/protobuf/i;)V

    .line 95
    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    invoke-virtual {v1, v3}, Lcom/google/protobuf/i;->a(I)V
    :try_end_1
    .catch Lcom/google/protobuf/L; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 99
    .line 100
    .line 101
    :try_start_2
    invoke-virtual {v2}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v2, "{"

    .line 106
    .line 107
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->a()V

    .line 111
    .line 112
    .line 113
    iget-object v2, p3, Lcom/google/protobuf/G0$d;->b:Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v3, "  "

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-static {v1, p3}, Lcom/google/protobuf/G0$c;->e(Lcom/google/protobuf/M0;Lcom/google/protobuf/G0$d;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->b()V

    .line 124
    .line 125
    .line 126
    const-string v1, "}"

    .line 127
    .line 128
    invoke-virtual {p3, v1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :catch_0
    move-exception v1

    .line 133
    goto :goto_1

    .line 134
    :catch_1
    move-exception v1

    .line 135
    goto :goto_2

    .line 136
    :goto_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 137
    .line 138
    const-string v3, "Reading from a ByteString threw an IOException (should never happen)."

    .line 139
    .line 140
    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    throw v2

    .line 144
    :goto_2
    throw v1
    :try_end_2
    .catch Lcom/google/protobuf/L; {:try_start_2 .. :try_end_2} :catch_2

    .line 145
    :catch_2
    const-string v1, "\""

    .line 146
    .line 147
    invoke-virtual {p3, v1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 148
    .line 149
    .line 150
    check-cast v0, Lcom/google/protobuf/h;

    .line 151
    .line 152
    sget-object v2, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 153
    .line 154
    invoke-static {v0}, Lcom/google/protobuf/H0;->a(Lcom/google/protobuf/h;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p3, v1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 162
    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_3
    check-cast v0, Ljava/lang/Long;

    .line 166
    .line 167
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const-string v1, "0x%016x"

    .line 172
    .line 173
    invoke-static {v3, v1, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_4
    check-cast v0, Ljava/lang/Long;

    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 184
    .line 185
    .line 186
    move-result-wide v0

    .line 187
    sget-object v2, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 188
    .line 189
    const-wide/16 v2, 0x0

    .line 190
    .line 191
    cmp-long v2, v0, v2

    .line 192
    .line 193
    if-ltz v2, :cond_5

    .line 194
    .line 195
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    goto :goto_3

    .line 200
    :cond_5
    const-wide v2, 0x7fffffffffffffffL

    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    and-long/2addr v0, v2

    .line 206
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    const/16 v1, 0x3f

    .line 211
    .line 212
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->setBit(I)Ljava/math/BigInteger;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v0}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :goto_3
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    :goto_4
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->a()V

    .line 224
    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_6
    return-void
.end method

.method public static e(Lcom/google/protobuf/M0;Lcom/google/protobuf/G0$d;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/M0;->a:Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/TreeMap;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/util/Map$Entry;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/google/protobuf/M0$b;

    .line 44
    .line 45
    iget-object v3, v2, Lcom/google/protobuf/M0$b;->a:Ljava/util/List;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-static {v1, v4, v3, p1}, Lcom/google/protobuf/G0$c;->d(IILjava/util/List;Lcom/google/protobuf/G0$d;)V

    .line 49
    .line 50
    .line 51
    iget-object v3, v2, Lcom/google/protobuf/M0$b;->b:Ljava/util/List;

    .line 52
    .line 53
    const/4 v4, 0x5

    .line 54
    invoke-static {v1, v4, v3, p1}, Lcom/google/protobuf/G0$c;->d(IILjava/util/List;Lcom/google/protobuf/G0$d;)V

    .line 55
    .line 56
    .line 57
    iget-object v3, v2, Lcom/google/protobuf/M0$b;->c:Ljava/util/List;

    .line 58
    .line 59
    const/4 v4, 0x1

    .line 60
    invoke-static {v1, v4, v3, p1}, Lcom/google/protobuf/G0$c;->d(IILjava/util/List;Lcom/google/protobuf/G0$d;)V

    .line 61
    .line 62
    .line 63
    iget-object v3, v2, Lcom/google/protobuf/M0$b;->d:Ljava/util/List;

    .line 64
    .line 65
    const/4 v4, 0x2

    .line 66
    invoke-static {v1, v4, v3, p1}, Lcom/google/protobuf/G0$c;->d(IILjava/util/List;Lcom/google/protobuf/G0$d;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v2, Lcom/google/protobuf/M0$b;->e:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_0

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/google/protobuf/M0;

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {p1, v3}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    const-string v3, " {"

    .line 101
    .line 102
    invoke-virtual {p1, v3}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/google/protobuf/G0$d;->a()V

    .line 106
    .line 107
    .line 108
    iget-object v3, p1, Lcom/google/protobuf/G0$d;->b:Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v4, "  "

    .line 111
    .line 112
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-static {v2, p1}, Lcom/google/protobuf/G0$c;->e(Lcom/google/protobuf/M0;Lcom/google/protobuf/G0$d;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/google/protobuf/G0$d;->b()V

    .line 119
    .line 120
    .line 121
    const-string v2, "}"

    .line 122
    .line 123
    invoke-virtual {p1, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/google/protobuf/G0$d;->a()V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/j0;Lcom/google/protobuf/G0$d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    const-string v1, "google.protobuf.Any"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Lcom/google/protobuf/q$b;->q(I)Lcom/google/protobuf/q$g;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-virtual {v0, v3}, Lcom/google/protobuf/q$b;->q(I)Lcom/google/protobuf/q$g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v2, :cond_4

    .line 30
    .line 31
    iget-object v3, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 32
    .line 33
    sget-object v4, Lcom/google/protobuf/q$g$c;->STRING:Lcom/google/protobuf/q$g$c;

    .line 34
    .line 35
    if-ne v3, v4, :cond_4

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-object v3, v0, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 40
    .line 41
    sget-object v4, Lcom/google/protobuf/q$g$c;->BYTES:Lcom/google/protobuf/q$g$c;

    .line 42
    .line 43
    if-eq v3, v4, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {p1, v2}, Lcom/google/protobuf/j0;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-interface {p1, v0}, Lcom/google/protobuf/j0;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :try_start_0
    iget-object v3, p0, Lcom/google/protobuf/G0$c;->a:Lcom/google/protobuf/J0;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    const-string v3, "/"

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    array-length v4, v3

    .line 75
    if-eq v4, v1, :cond_3

    .line 76
    .line 77
    array-length v4, v3

    .line 78
    sub-int/2addr v4, v1

    .line 79
    aget-object v1, v3, v4

    .line 80
    .line 81
    sget-object v3, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 82
    .line 83
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/google/protobuf/q$b;

    .line 88
    .line 89
    if-nez v1, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    invoke-static {v1}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v3, Lcom/google/protobuf/s$c;

    .line 97
    .line 98
    iget-object v1, v1, Lcom/google/protobuf/s;->a:Lcom/google/protobuf/q$b;

    .line 99
    .line 100
    invoke-direct {v3, v1}, Lcom/google/protobuf/s$c;-><init>(Lcom/google/protobuf/q$b;)V

    .line 101
    .line 102
    .line 103
    check-cast v0, Lcom/google/protobuf/h;

    .line 104
    .line 105
    invoke-interface {v3, v0}, Lcom/google/protobuf/d0$a;->mergeFrom(Lcom/google/protobuf/h;)Lcom/google/protobuf/d0$a;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    .line 107
    .line 108
    const-string p1, "["

    .line 109
    .line 110
    invoke-virtual {p2, p1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    const-string p1, "] {"

    .line 117
    .line 118
    invoke-virtual {p2, p1}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/google/protobuf/G0$d;->a()V

    .line 122
    .line 123
    .line 124
    iget-object p1, p2, Lcom/google/protobuf/G0$d;->b:Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string v0, "  "

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v3, p2}, Lcom/google/protobuf/G0$c;->a(Lcom/google/protobuf/j0;Lcom/google/protobuf/G0$d;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2}, Lcom/google/protobuf/G0$d;->b()V

    .line 135
    .line 136
    .line 137
    const-string p0, "}"

    .line 138
    .line 139
    invoke-virtual {p2, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2}, Lcom/google/protobuf/G0$d;->a()V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_3
    :try_start_1
    new-instance v0, Lcom/google/protobuf/L;

    .line 147
    .line 148
    const-string v1, "Invalid type url found: "

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, v1}, Lcom/google/protobuf/L;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v0
    :try_end_1
    .catch Lcom/google/protobuf/L; {:try_start_1 .. :try_end_1} :catch_0

    .line 158
    :catch_0
    :cond_4
    :goto_0
    invoke-interface {p1}, Lcom/google/protobuf/j0;->getAllFields()Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :cond_5
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_a

    .line 175
    .line 176
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/util/Map$Entry;

    .line 181
    .line 182
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Lcom/google/protobuf/q$g;

    .line 187
    .line 188
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->s()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_8

    .line 197
    .line 198
    new-instance v3, Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 201
    .line 202
    .line 203
    check-cast v1, Ljava/util/List;

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    if-eqz v4, :cond_6

    .line 214
    .line 215
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    new-instance v5, Lcom/google/protobuf/G0$c$a;

    .line 220
    .line 221
    invoke-direct {v5, v2, v4}, Lcom/google/protobuf/G0$c$a;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_6
    invoke-static {v3}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    if-eqz v3, :cond_5

    .line 240
    .line 241
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Lcom/google/protobuf/G0$c$a;

    .line 246
    .line 247
    iget-object v4, v3, Lcom/google/protobuf/G0$c$a;->b:Lcom/google/protobuf/V;

    .line 248
    .line 249
    if-eqz v4, :cond_7

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_7
    iget-object v4, v3, Lcom/google/protobuf/G0$c$a;->a:Ljava/lang/Object;

    .line 253
    .line 254
    :goto_4
    invoke-virtual {p0, v2, v4, p2}, Lcom/google/protobuf/G0$c;->b(Lcom/google/protobuf/q$g;Ljava/lang/Object;Lcom/google/protobuf/G0$d;)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_8
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->i()Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_9

    .line 263
    .line 264
    check-cast v1, Ljava/util/List;

    .line 265
    .line 266
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    if-eqz v3, :cond_5

    .line 275
    .line 276
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-virtual {p0, v2, v3, p2}, Lcom/google/protobuf/G0$c;->b(Lcom/google/protobuf/q$g;Ljava/lang/Object;Lcom/google/protobuf/G0$d;)V

    .line 281
    .line 282
    .line 283
    goto :goto_5

    .line 284
    :cond_9
    invoke-virtual {p0, v2, v1, p2}, Lcom/google/protobuf/G0$c;->b(Lcom/google/protobuf/q$g;Ljava/lang/Object;Lcom/google/protobuf/G0$d;)V

    .line 285
    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_a
    invoke-interface {p1}, Lcom/google/protobuf/j0;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    invoke-static {p0, p2}, Lcom/google/protobuf/G0$c;->e(Lcom/google/protobuf/M0;Lcom/google/protobuf/G0$d;)V

    .line 293
    .line 294
    .line 295
    return-void
.end method

.method public final b(Lcom/google/protobuf/q$g;Ljava/lang/Object;Lcom/google/protobuf/G0$d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    const-string v0, "["

    .line 12
    .line 13
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->a()Lcom/google/protobuf/p$k;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-boolean v0, v0, Lcom/google/protobuf/p$k;->c:Z

    .line 25
    .line 26
    iget-object v2, p1, Lcom/google/protobuf/q$g;->c:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 31
    .line 32
    sget-object v3, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 33
    .line 34
    if-ne v0, v3, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->t()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/google/protobuf/p$g;->g()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p1, Lcom/google/protobuf/q$g;->e:Lcom/google/protobuf/q$b;

    .line 53
    .line 54
    if-ne v1, v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object v0, v0, Lcom/google/protobuf/q$b;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 67
    .line 68
    const-string p1, "This field is not an extension. ("

    .line 69
    .line 70
    const-string p2, ")"

    .line 71
    .line 72
    invoke-static {p1, v2, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_1
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    const-string v0, "]"

    .line 84
    .line 85
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 90
    .line 91
    sget-object v2, Lcom/google/protobuf/q$g$c;->GROUP:Lcom/google/protobuf/q$g$c;

    .line 92
    .line 93
    if-ne v0, v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v0, v0, Lcom/google/protobuf/q$b;->a:Lcom/google/protobuf/p$a;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/google/protobuf/p$a;->getName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    invoke-virtual {v1}, Lcom/google/protobuf/p$g;->getName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    :goto_1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 117
    .line 118
    invoke-virtual {v0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    sget-object v1, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 123
    .line 124
    if-ne v0, v1, :cond_4

    .line 125
    .line 126
    const-string v0, " {"

    .line 127
    .line 128
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->a()V

    .line 132
    .line 133
    .line 134
    iget-object v0, p3, Lcom/google/protobuf/G0$d;->b:Ljava/lang/StringBuilder;

    .line 135
    .line 136
    const-string v2, "  "

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    const-string v0, ": "

    .line 143
    .line 144
    invoke-virtual {p3, v0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    :goto_2
    sget-object v0, Lcom/google/protobuf/G0$a;->b:[I

    .line 148
    .line 149
    iget-object v2, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    aget v0, v0, v2

    .line 156
    .line 157
    const-string v2, "\""

    .line 158
    .line 159
    packed-switch v0, :pswitch_data_0

    .line 160
    .line 161
    .line 162
    goto/16 :goto_6

    .line 163
    .line 164
    :pswitch_0
    check-cast p2, Lcom/google/protobuf/j0;

    .line 165
    .line 166
    invoke-virtual {p0, p2, p3}, Lcom/google/protobuf/G0$c;->a(Lcom/google/protobuf/j0;Lcom/google/protobuf/G0$d;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_6

    .line 170
    .line 171
    :pswitch_1
    check-cast p2, Lcom/google/protobuf/q$f;

    .line 172
    .line 173
    iget-object p0, p2, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/google/protobuf/p$d;->getName()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_6

    .line 183
    .line 184
    :pswitch_2
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    instance-of p0, p2, Lcom/google/protobuf/h;

    .line 188
    .line 189
    if-eqz p0, :cond_5

    .line 190
    .line 191
    check-cast p2, Lcom/google/protobuf/h;

    .line 192
    .line 193
    sget-object p0, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 194
    .line 195
    invoke-static {p2}, Lcom/google/protobuf/H0;->a(Lcom/google/protobuf/h;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_5
    check-cast p2, [B

    .line 204
    .line 205
    sget-object p0, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 206
    .line 207
    new-instance p0, Lcom/google/protobuf/I0;

    .line 208
    .line 209
    invoke-direct {p0, p2}, Lcom/google/protobuf/I0;-><init>([B)V

    .line 210
    .line 211
    .line 212
    invoke-static {p0}, Lcom/google/protobuf/H0;->b(Lcom/google/protobuf/H0$b;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    :goto_3
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    goto/16 :goto_6

    .line 223
    .line 224
    :pswitch_3
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 225
    .line 226
    .line 227
    check-cast p2, Ljava/lang/String;

    .line 228
    .line 229
    invoke-static {p2}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-static {p0}, Lcom/google/protobuf/H0;->a(Lcom/google/protobuf/h;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p3, v2}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_6

    .line 244
    .line 245
    :pswitch_4
    check-cast p2, Ljava/lang/Long;

    .line 246
    .line 247
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 248
    .line 249
    .line 250
    move-result-wide v2

    .line 251
    sget-object p0, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 252
    .line 253
    const-wide/16 v4, 0x0

    .line 254
    .line 255
    cmp-long p0, v2, v4

    .line 256
    .line 257
    if-ltz p0, :cond_6

    .line 258
    .line 259
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    goto :goto_4

    .line 264
    :cond_6
    const-wide v4, 0x7fffffffffffffffL

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    and-long/2addr v2, v4

    .line 270
    invoke-static {v2, v3}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    const/16 p2, 0x3f

    .line 275
    .line 276
    invoke-virtual {p0, p2}, Ljava/math/BigInteger;->setBit(I)Ljava/math/BigInteger;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    invoke-virtual {p0}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    :goto_4
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    goto :goto_6

    .line 288
    :pswitch_5
    check-cast p2, Ljava/lang/Integer;

    .line 289
    .line 290
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 291
    .line 292
    .line 293
    move-result p0

    .line 294
    sget-object p2, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 295
    .line 296
    if-ltz p0, :cond_7

    .line 297
    .line 298
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    goto :goto_5

    .line 303
    :cond_7
    int-to-long v2, p0

    .line 304
    const-wide v4, 0xffffffffL

    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    and-long/2addr v2, v4

    .line 310
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    :goto_5
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    goto :goto_6

    .line 318
    :pswitch_6
    check-cast p2, Ljava/lang/Double;

    .line 319
    .line 320
    invoke-virtual {p2}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p0

    .line 324
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 325
    .line 326
    .line 327
    goto :goto_6

    .line 328
    :pswitch_7
    check-cast p2, Ljava/lang/Float;

    .line 329
    .line 330
    invoke-virtual {p2}, Ljava/lang/Float;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 335
    .line 336
    .line 337
    goto :goto_6

    .line 338
    :pswitch_8
    check-cast p2, Ljava/lang/Boolean;

    .line 339
    .line 340
    invoke-virtual {p2}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 345
    .line 346
    .line 347
    goto :goto_6

    .line 348
    :pswitch_9
    check-cast p2, Ljava/lang/Long;

    .line 349
    .line 350
    invoke-virtual {p2}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object p0

    .line 354
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    goto :goto_6

    .line 358
    :pswitch_a
    check-cast p2, Ljava/lang/Integer;

    .line 359
    .line 360
    invoke-virtual {p2}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 365
    .line 366
    .line 367
    :goto_6
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 368
    .line 369
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 370
    .line 371
    .line 372
    move-result-object p0

    .line 373
    if-ne p0, v1, :cond_8

    .line 374
    .line 375
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->b()V

    .line 376
    .line 377
    .line 378
    const-string p0, "}"

    .line 379
    .line 380
    invoke-virtual {p3, p0}, Lcom/google/protobuf/G0$d;->c(Ljava/lang/CharSequence;)V

    .line 381
    .line 382
    .line 383
    :cond_8
    invoke-virtual {p3}, Lcom/google/protobuf/G0$d;->a()V

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Lcom/google/protobuf/j0;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/google/protobuf/G0;->a:Ljava/util/logging/Logger;

    .line 7
    .line 8
    new-instance v1, Lcom/google/protobuf/G0$d;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lcom/google/protobuf/G0$d;-><init>(Ljava/lang/StringBuilder;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, v1}, Lcom/google/protobuf/G0$c;->a(Lcom/google/protobuf/j0;Lcom/google/protobuf/G0$d;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method
