.class public LX9/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX9/i$b;,
        LX9/i$c;,
        LX9/i$a;
    }
.end annotation


# static fields
.field public static final p:I = 0x7ffffff7

.field public static final q:I = 0x400

.field public static final synthetic r:Z


# instance fields
.field public a:Ljava/nio/ByteBuffer;

.field public b:I

.field public c:I

.field public d:[I

.field public e:I

.field public f:Z

.field public g:Z

.field public h:I

.field public i:[I

.field public j:I

.field public k:I

.field public l:Z

.field public m:LX9/i$b;

.field public final n:LX9/v;

.field public o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x400

    .line 2
    invoke-direct {p0, v0}, LX9/i;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    .line 22
    sget-object v0, LX9/i$c;->a:LX9/i$c;

    const/4 v1, 0x0

    invoke-static {}, LX9/v;->e()LX9/v;

    move-result-object v2

    invoke-direct {p0, p1, v0, v1, v2}, LX9/i;-><init>(ILX9/i$b;Ljava/nio/ByteBuffer;LX9/v;)V

    return-void
.end method

.method public constructor <init>(ILX9/i$b;)V
    .locals 2

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {}, LX9/v;->e()LX9/v;

    move-result-object v1

    invoke-direct {p0, p1, p2, v0, v1}, LX9/i;-><init>(ILX9/i$b;Ljava/nio/ByteBuffer;LX9/v;)V

    return-void
.end method

.method public constructor <init>(ILX9/i$b;Ljava/nio/ByteBuffer;LX9/v;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 6
    iput v0, p0, LX9/i;->c:I

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LX9/i;->d:[I

    const/4 v0, 0x0

    .line 8
    iput v0, p0, LX9/i;->e:I

    .line 9
    iput-boolean v0, p0, LX9/i;->f:Z

    .line 10
    iput-boolean v0, p0, LX9/i;->g:Z

    const/16 v1, 0x10

    .line 11
    new-array v1, v1, [I

    iput-object v1, p0, LX9/i;->i:[I

    .line 12
    iput v0, p0, LX9/i;->j:I

    .line 13
    iput v0, p0, LX9/i;->k:I

    .line 14
    iput-boolean v0, p0, LX9/i;->l:Z

    if-gtz p1, :cond_0

    const/16 p1, 0x400

    .line 15
    :cond_0
    iput-object p2, p0, LX9/i;->m:LX9/i$b;

    if-eqz p3, :cond_1

    .line 16
    iput-object p3, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 17
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 18
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    sget-object p2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p2, p1}, LX9/i$b;->a(I)Ljava/nio/ByteBuffer;

    move-result-object p1

    iput-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 20
    :goto_0
    iput-object p4, p0, LX9/i;->n:LX9/v;

    .line 21
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    move-result p1

    iput p1, p0, LX9/i;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 1

    .line 24
    new-instance v0, LX9/i$c;

    invoke-direct {v0}, LX9/i$c;-><init>()V

    invoke-direct {p0, p1, v0}, LX9/i;-><init>(Ljava/nio/ByteBuffer;LX9/i$b;)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;LX9/i$b;)V
    .locals 2

    .line 23
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    move-result v0

    invoke-static {}, LX9/v;->e()LX9/v;

    move-result-object v1

    invoke-direct {p0, v0, p2, p1, v1}, LX9/i;-><init>(ILX9/i$b;Ljava/nio/ByteBuffer;LX9/v;)V

    return-void
.end method

.method public static O(Ljava/nio/ByteBuffer;LX9/i$b;)Ljava/nio/ByteBuffer;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/nio/Buffer;->capacity()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x400

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const v1, 0x7ffffff7

    .line 11
    .line 12
    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/high16 v2, -0x40000000    # -2.0f

    .line 16
    .line 17
    and-int/2addr v2, v0

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    shl-int/lit8 v1, v0, 0x1

    .line 22
    .line 23
    :goto_0
    const/4 v2, 0x0

    .line 24
    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, LX9/i$b;->a(I)Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    sub-int/2addr v1, v0

    .line 40
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 44
    .line 45
    .line 46
    return-object p1

    .line 47
    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    .line 48
    .line 49
    const-string p1, "FlatBuffers: cannot grow buffer beyond 2 gigabytes."

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public static Q(LX9/t;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX9/t;->d(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method


# virtual methods
.method public A(III)Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    mul-int v0, p1, p2

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX9/i;->i0(III)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    iget p2, p0, LX9/i;->b:I

    .line 9
    .line 10
    sub-int/2addr p2, v0

    .line 11
    iput p2, p0, LX9/i;->b:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 29
    .line 30
    .line 31
    return-object p1
.end method

.method public B([I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, LX9/i;->R()V

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {p0, v1, v0, v1}, LX9/i;->i0(III)V

    .line 7
    .line 8
    .line 9
    array-length v0, p1

    .line 10
    add-int/lit8 v0, v0, -0x1

    .line 11
    .line 12
    :goto_0
    if-ltz v0, :cond_0

    .line 13
    .line 14
    aget v1, p1, v0

    .line 15
    .line 16
    invoke-virtual {p0, v1}, LX9/i;->n(I)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v0, v0, -0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, LX9/i;->F()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public C()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX9/i;->M()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    return-object v0
.end method

.method public final D()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LX9/i;->M()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LX9/i;->b:I

    .line 5
    .line 6
    return v0
.end method

.method public E()I
    .locals 11

    .line 1
    iget-object v0, p0, LX9/i;->d:[I

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-boolean v0, p0, LX9/i;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_9

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, LX9/i;->j(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LX9/i;->S()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, p0, LX9/i;->e:I

    .line 18
    .line 19
    add-int/lit8 v2, v2, -0x1

    .line 20
    .line 21
    :goto_0
    if-ltz v2, :cond_0

    .line 22
    .line 23
    iget-object v3, p0, LX9/i;->d:[I

    .line 24
    .line 25
    aget v3, v3, v2

    .line 26
    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    add-int/lit8 v2, v2, -0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v3, v2

    .line 33
    :goto_1
    if-ltz v3, :cond_2

    .line 34
    .line 35
    iget-object v4, p0, LX9/i;->d:[I

    .line 36
    .line 37
    aget v4, v4, v3

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    sub-int v4, v1, v4

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const/4 v4, 0x0

    .line 45
    :goto_2
    int-to-short v4, v4

    .line 46
    invoke-virtual {p0, v4}, LX9/i;->q(S)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v3, v3, -0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget v3, p0, LX9/i;->h:I

    .line 53
    .line 54
    sub-int v3, v1, v3

    .line 55
    .line 56
    int-to-short v3, v3

    .line 57
    invoke-virtual {p0, v3}, LX9/i;->q(S)V

    .line 58
    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x3

    .line 61
    .line 62
    const/4 v3, 0x2

    .line 63
    mul-int/lit8 v2, v2, 0x2

    .line 64
    .line 65
    int-to-short v2, v2

    .line 66
    invoke-virtual {p0, v2}, LX9/i;->q(S)V

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    :goto_3
    iget v4, p0, LX9/i;->j:I

    .line 71
    .line 72
    if-ge v2, v4, :cond_6

    .line 73
    .line 74
    iget-object v4, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/nio/Buffer;->capacity()I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    iget-object v5, p0, LX9/i;->i:[I

    .line 81
    .line 82
    aget v5, v5, v2

    .line 83
    .line 84
    sub-int/2addr v4, v5

    .line 85
    iget v5, p0, LX9/i;->b:I

    .line 86
    .line 87
    iget-object v6, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 88
    .line 89
    invoke-virtual {v6, v4}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    iget-object v7, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 94
    .line 95
    invoke-virtual {v7, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-ne v6, v7, :cond_5

    .line 100
    .line 101
    const/4 v7, 0x2

    .line 102
    :goto_4
    if-ge v7, v6, :cond_4

    .line 103
    .line 104
    iget-object v8, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 105
    .line 106
    add-int v9, v4, v7

    .line 107
    .line 108
    invoke-virtual {v8, v9}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    iget-object v9, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 113
    .line 114
    add-int v10, v5, v7

    .line 115
    .line 116
    invoke-virtual {v9, v10}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 117
    .line 118
    .line 119
    move-result v9

    .line 120
    if-eq v8, v9, :cond_3

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_3
    add-int/lit8 v7, v7, 0x2

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_4
    iget-object v4, p0, LX9/i;->i:[I

    .line 127
    .line 128
    aget v2, v4, v2

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_5
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_6
    const/4 v2, 0x0

    .line 135
    :goto_6
    if-eqz v2, :cond_7

    .line 136
    .line 137
    iget-object v3, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 138
    .line 139
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    sub-int/2addr v3, v1

    .line 144
    iput v3, p0, LX9/i;->b:I

    .line 145
    .line 146
    iget-object v4, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 147
    .line 148
    sub-int/2addr v2, v1

    .line 149
    invoke-virtual {v4, v3, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 150
    .line 151
    .line 152
    goto :goto_7

    .line 153
    :cond_7
    iget v2, p0, LX9/i;->j:I

    .line 154
    .line 155
    iget-object v4, p0, LX9/i;->i:[I

    .line 156
    .line 157
    array-length v5, v4

    .line 158
    if-ne v2, v5, :cond_8

    .line 159
    .line 160
    mul-int/lit8 v2, v2, 0x2

    .line 161
    .line 162
    invoke-static {v4, v2}, Ljava/util/Arrays;->copyOf([II)[I

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    iput-object v2, p0, LX9/i;->i:[I

    .line 167
    .line 168
    :cond_8
    iget-object v2, p0, LX9/i;->i:[I

    .line 169
    .line 170
    iget v3, p0, LX9/i;->j:I

    .line 171
    .line 172
    add-int/lit8 v4, v3, 0x1

    .line 173
    .line 174
    iput v4, p0, LX9/i;->j:I

    .line 175
    .line 176
    invoke-virtual {p0}, LX9/i;->S()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    aput v4, v2, v3

    .line 181
    .line 182
    iget-object v2, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 183
    .line 184
    invoke-virtual {v2}, Ljava/nio/Buffer;->capacity()I

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    sub-int/2addr v3, v1

    .line 189
    invoke-virtual {p0}, LX9/i;->S()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    sub-int/2addr v4, v1

    .line 194
    invoke-virtual {v2, v3, v4}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 195
    .line 196
    .line 197
    :goto_7
    iput-boolean v0, p0, LX9/i;->f:Z

    .line 198
    .line 199
    return v1

    .line 200
    :cond_9
    new-instance v0, Ljava/lang/AssertionError;

    .line 201
    .line 202
    const-string v1, "FlatBuffers: endTable called without startTable"

    .line 203
    .line 204
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    throw v0
.end method

.method public F()I
    .locals 2

    .line 1
    iget-boolean v0, p0, LX9/i;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LX9/i;->f:Z

    .line 7
    .line 8
    iget v0, p0, LX9/i;->k:I

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LX9/i;->Z(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LX9/i;->S()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 19
    .line 20
    const-string v1, "FlatBuffers: endVector called without startVector"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public G(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LX9/i;->J(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public H(ILjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LX9/i;->I(ILjava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public I(ILjava/lang/String;Z)V
    .locals 3

    .line 1
    iget v0, p0, LX9/i;->c:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    add-int/lit8 v2, v2, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, v0, v2}, LX9/i;->U(II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ne v0, v1, :cond_2

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    :goto_1
    if-ltz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    int-to-byte v1, v1

    .line 28
    invoke-virtual {p0, v1}, LX9/i;->d(B)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p0, p1, p3}, LX9/i;->J(IZ)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 39
    .line 40
    const-string p2, "FlatBuffers: file identifier must be length 4"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public J(IZ)V
    .locals 3

    .line 1
    iget v0, p0, LX9/i;->c:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    const/4 v2, 0x4

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    :goto_0
    add-int/2addr v2, v1

    .line 10
    invoke-virtual {p0, v0, v2}, LX9/i;->U(II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LX9/i;->n(I)V

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iget p2, p0, LX9/i;->b:I

    .line 25
    .line 26
    sub-int/2addr p1, p2

    .line 27
    invoke-virtual {p0, p1}, LX9/i;->j(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    iget p2, p0, LX9/i;->b:I

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    iput-boolean p1, p0, LX9/i;->g:Z

    .line 39
    .line 40
    return-void
.end method

.method public K(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LX9/i;->J(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public L(ILjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LX9/i;->I(ILjava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public M()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LX9/i;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 7
    .line 8
    const-string v1, "FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish()."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public N(Z)LX9/i;
    .locals 0

    .line 1
    iput-boolean p1, p0, LX9/i;->l:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public P(Ljava/nio/ByteBuffer;LX9/i$b;)LX9/i;
    .locals 0

    .line 1
    iput-object p2, p0, LX9/i;->m:LX9/i$b;

    .line 2
    .line 3
    iput-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    sget-object p2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput p1, p0, LX9/i;->c:I

    .line 17
    .line 18
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, LX9/i;->b:I

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput p1, p0, LX9/i;->e:I

    .line 28
    .line 29
    iput-boolean p1, p0, LX9/i;->f:Z

    .line 30
    .line 31
    iput-boolean p1, p0, LX9/i;->g:Z

    .line 32
    .line 33
    iput p1, p0, LX9/i;->h:I

    .line 34
    .line 35
    iput p1, p0, LX9/i;->j:I

    .line 36
    .line 37
    iput p1, p0, LX9/i;->k:I

    .line 38
    .line 39
    iget-object p1, p0, LX9/i;->o:Ljava/util/Map;

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-object p0
.end method

.method public R()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LX9/i;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 7
    .line 8
    const-string v1, "FlatBuffers: object serialization must not be nested."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public S()I
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public T(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, p1, :cond_0

    .line 4
    .line 5
    iget-object v2, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    iget v3, p0, LX9/i;->b:I

    .line 8
    .line 9
    add-int/lit8 v3, v3, -0x1

    .line 10
    .line 11
    iput v3, p0, LX9/i;->b:I

    .line 12
    .line 13
    invoke-virtual {v2, v3, v0}, Ljava/nio/ByteBuffer;->put(IB)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method

.method public U(II)V
    .locals 4

    .line 1
    iget v0, p0, LX9/i;->c:I

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, LX9/i;->c:I

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget v1, p0, LX9/i;->b:I

    .line 14
    .line 15
    sub-int/2addr v0, v1

    .line 16
    add-int/2addr v0, p2

    .line 17
    not-int v0, v0

    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    add-int/lit8 v1, p1, -0x1

    .line 21
    .line 22
    and-int/2addr v0, v1

    .line 23
    :goto_0
    iget v1, p0, LX9/i;->b:I

    .line 24
    .line 25
    add-int v2, v0, p1

    .line 26
    .line 27
    add-int/2addr v2, p2

    .line 28
    if-ge v1, v2, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget-object v2, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 37
    .line 38
    iget-object v3, p0, LX9/i;->m:LX9/i$b;

    .line 39
    .line 40
    invoke-static {v2, v3}, LX9/i;->O(Ljava/nio/ByteBuffer;LX9/i$b;)Ljava/nio/ByteBuffer;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iput-object v3, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 45
    .line 46
    if-eq v2, v3, :cond_1

    .line 47
    .line 48
    iget-object v3, p0, LX9/i;->m:LX9/i$b;

    .line 49
    .line 50
    invoke-virtual {v3, v2}, LX9/i$b;->b(Ljava/nio/ByteBuffer;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget v2, p0, LX9/i;->b:I

    .line 54
    .line 55
    iget-object v3, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/nio/Buffer;->capacity()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    sub-int/2addr v3, v1

    .line 62
    add-int/2addr v2, v3

    .line 63
    iput v2, p0, LX9/i;->b:I

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {p0, v0}, LX9/i;->T(I)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public V(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    int-to-byte p1, p1

    .line 10
    invoke-virtual {v0, v1, p1}, Ljava/nio/ByteBuffer;->put(IB)Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public W(B)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Ljava/nio/ByteBuffer;->put(IB)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public X(D)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x8

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, p2}, Ljava/nio/ByteBuffer;->putDouble(ID)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Y(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x4

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Ljava/nio/ByteBuffer;->putFloat(IF)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Z(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x4

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public a(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LX9/i;->S()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 9
    .line 10
    const-string v0, "FlatBuffers: struct must be serialized inline."

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public a0(J)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x8

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, p2}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(IZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eq p2, p3, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->c(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public b0(S)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iget v1, p0, LX9/i;->b:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x2

    .line 6
    .line 7
    iput v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, Ljava/nio/ByteBuffer;->putShort(IS)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public c(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->V(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public c0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr v0, p1

    .line 8
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    sub-int/2addr v0, p1

    .line 15
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    add-int/2addr v0, p2

    .line 18
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "FlatBuffers: field "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p2, " must be set"

    .line 41
    .line 42
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public d(B)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->W(B)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public d0()[B
    .locals 3

    .line 1
    iget v0, p0, LX9/i;->b:I

    .line 2
    .line 3
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, LX9/i;->b:I

    .line 10
    .line 11
    sub-int/2addr v1, v2

    .line 12
    invoke-virtual {p0, v0, v1}, LX9/i;->e0(II)[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public e(IBI)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eq p2, p3, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->d(B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public e0(II)[B
    .locals 1

    .line 1
    invoke-virtual {p0}, LX9/i;->M()V

    .line 2
    .line 3
    .line 4
    new-array p2, p2, [B

    .line 5
    .line 6
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method

.method public f(D)V
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LX9/i;->X(D)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f0()Ljava/io/InputStream;
    .locals 2

    .line 1
    invoke-virtual {p0}, LX9/i;->M()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, LX9/i;->b:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 22
    .line 23
    .line 24
    new-instance v1, LX9/i$a;

    .line 25
    .line 26
    invoke-direct {v1, v0}, LX9/i$a;-><init>(Ljava/nio/ByteBuffer;)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public g(IDD)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    cmpl-double v0, p2, p4

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0, p2, p3}, LX9/i;->f(D)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public g0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LX9/i;->d:[I

    .line 2
    .line 3
    invoke-virtual {p0}, LX9/i;->S()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aput v1, v0, p1

    .line 8
    .line 9
    return-void
.end method

.method public h(F)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->Y(F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public h0(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LX9/i;->R()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LX9/i;->d:[I

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    if-ge v0, p1, :cond_1

    .line 10
    .line 11
    :cond_0
    new-array v0, p1, [I

    .line 12
    .line 13
    iput-object v0, p0, LX9/i;->d:[I

    .line 14
    .line 15
    :cond_1
    iput p1, p0, LX9/i;->e:I

    .line 16
    .line 17
    iget-object v0, p0, LX9/i;->d:[I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, v1, p1, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, LX9/i;->f:Z

    .line 25
    .line 26
    invoke-virtual {p0}, LX9/i;->S()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, p0, LX9/i;->h:I

    .line 31
    .line 32
    return-void
.end method

.method public i(IFD)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    float-to-double v0, p2

    .line 6
    cmpl-double v2, v0, p3

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->h(F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public i0(III)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LX9/i;->R()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, LX9/i;->k:I

    .line 5
    .line 6
    mul-int p1, p1, p2

    .line 7
    .line 8
    const/4 p2, 0x4

    .line 9
    invoke-virtual {p0, p2, p1}, LX9/i;->U(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p3, p1}, LX9/i;->U(II)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, LX9/i;->f:Z

    .line 17
    .line 18
    return-void
.end method

.method public j(I)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->Z(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public k(III)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eq p2, p3, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->j(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public l(IJJ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    cmp-long v0, p2, p4

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0, p2, p3}, LX9/i;->m(J)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public m(J)V
    .locals 2

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LX9/i;->a0(J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public n(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    invoke-virtual {p0, v1, v0}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LX9/i;->S()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sub-int/2addr v0, p1

    .line 11
    add-int/2addr v0, v1

    .line 12
    invoke-virtual {p0, v0}, LX9/i;->Z(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public o(III)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eq p2, p3, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->n(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public p(ISI)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX9/i;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eq p2, p3, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p2}, LX9/i;->q(S)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public q(S)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, LX9/i;->U(II)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->b0(S)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public r(III)V
    .locals 0

    .line 1
    if-eq p2, p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LX9/i;->a(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LX9/i;->g0(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public s()V
    .locals 3

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, LX9/i;->b:I

    .line 8
    .line 9
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput v0, p0, LX9/i;->c:I

    .line 16
    .line 17
    :goto_0
    iget v0, p0, LX9/i;->e:I

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    iget-object v2, p0, LX9/i;->d:[I

    .line 23
    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 25
    .line 26
    iput v0, p0, LX9/i;->e:I

    .line 27
    .line 28
    aput v1, v2, v0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput v1, p0, LX9/i;->e:I

    .line 32
    .line 33
    iput-boolean v1, p0, LX9/i;->f:Z

    .line 34
    .line 35
    iput-boolean v1, p0, LX9/i;->g:Z

    .line 36
    .line 37
    iput v1, p0, LX9/i;->h:I

    .line 38
    .line 39
    iput v1, p0, LX9/i;->j:I

    .line 40
    .line 41
    iput v1, p0, LX9/i;->k:I

    .line 42
    .line 43
    iget-object v0, p0, LX9/i;->o:Ljava/util/Map;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public t(Ljava/nio/ByteBuffer;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, v1, v0, v1}, LX9/i;->i0(III)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/i;->b:I

    .line 12
    .line 13
    sub-int/2addr v2, v0

    .line 14
    iput v2, p0, LX9/i;->b:I

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LX9/i;->F()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public u([B)I
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v1, v0, v1}, LX9/i;->i0(III)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    iget v2, p0, LX9/i;->b:I

    .line 9
    .line 10
    sub-int/2addr v2, v0

    .line 11
    iput v2, p0, LX9/i;->b:I

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LX9/i;->F()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public v([BII)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p3, v0}, LX9/i;->i0(III)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    iget v1, p0, LX9/i;->b:I

    .line 8
    .line 9
    sub-int/2addr v1, p3

    .line 10
    iput v1, p0, LX9/i;->b:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, p3}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, LX9/i;->F()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public w(Ljava/lang/String;)I
    .locals 3

    .line 1
    iget-object v0, p0, LX9/i;->o:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LX9/i;->o:Ljava/util/Map;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, LX9/i;->o:Ljava/util/Map;

    .line 17
    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, LX9/i;->o:Ljava/util/Map;

    .line 43
    .line 44
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1
.end method

.method public x(LX9/t;[I)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LX9/t;",
            ">(TT;[I)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, LX9/t;->t([ILjava/nio/ByteBuffer;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LX9/i;->B([I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public y(Ljava/lang/CharSequence;)I
    .locals 3

    .line 1
    iget-object v0, p0, LX9/i;->n:LX9/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LX9/v;->d(Ljava/lang/CharSequence;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1}, LX9/i;->d(B)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {p0, v1, v0, v1}, LX9/i;->i0(III)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    iget v2, p0, LX9/i;->b:I

    .line 18
    .line 19
    sub-int/2addr v2, v0

    .line 20
    iput v2, p0, LX9/i;->b:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LX9/i;->n:LX9/v;

    .line 26
    .line 27
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    invoke-virtual {v0, p1, v1}, LX9/v;->b(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, LX9/i;->F()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public z(Ljava/nio/ByteBuffer;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1}, LX9/i;->d(B)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v1, v0, v1}, LX9/i;->i0(III)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    iget v2, p0, LX9/i;->b:I

    .line 16
    .line 17
    sub-int/2addr v2, v0

    .line 18
    iput v2, p0, LX9/i;->b:I

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LX9/i;->a:Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LX9/i;->F()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method
