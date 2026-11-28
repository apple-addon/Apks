.class public abstract Lorg/bytedeco/javacpp/indexer/Indexer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field protected final index:Lorg/bytedeco/javacpp/indexer/Index;

.field protected indexable:Lorg/bytedeco/javacpp/indexer/Indexable;

.field protected sizes:[J
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field protected strides:[J
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/indexer/Index;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    .line 3
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/indexer/Index;->sizes()[J

    move-result-object v0

    iput-object v0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 4
    instance-of v0, p1, Lorg/bytedeco/javacpp/indexer/StrideIndex;

    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lorg/bytedeco/javacpp/indexer/StrideIndex;

    invoke-virtual {p1}, Lorg/bytedeco/javacpp/indexer/StrideIndex;->strides()[J

    move-result-object p1

    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->strides:[J

    :cond_0
    return-void
.end method

.method public constructor <init>([J[J)V
    .locals 0

    .line 6
    invoke-static {p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->create([J[J)Lorg/bytedeco/javacpp/indexer/Index;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/indexer/Indexer;-><init>(Lorg/bytedeco/javacpp/indexer/Index;)V

    return-void
.end method

.method public static final checkIndex(JJ)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p0, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    cmp-long p2, p0, p2

    .line 8
    .line 9
    if-gez p2, :cond_0

    .line 10
    .line 11
    return-wide p0

    .line 12
    :cond_0
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    .line 13
    .line 14
    invoke-static {p0, p1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {p2, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2
.end method

.method public static varargs strides([J)[J
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lorg/bytedeco/javacpp/indexer/StrideIndex;->defaultStrides([J)[J

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public array()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public buffer()Ljava/nio/Buffer;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public channels()J
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x2

    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    const/4 v2, 0x4

    .line 9
    if-ge v0, v2, :cond_0

    .line 10
    .line 11
    aget-wide v0, p0, v1

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/Indexer;->release()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public cols()J
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    const/4 v2, 0x4

    .line 9
    if-ge v0, v2, :cond_0

    .line 10
    .line 11
    aget-wide v0, p0, v1

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public varargs abstract getDouble([J)D
.end method

.method public height()J
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x4

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    aget-wide v0, p0, v0

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public index(J)J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/Index;->index(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public index(JJ)J
    .locals 0

    .line 2
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    invoke-virtual {p0, p1, p2, p3, p4}, Lorg/bytedeco/javacpp/indexer/Index;->index(JJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public index(JJJ)J
    .locals 0

    .line 3
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    invoke-virtual/range {p0 .. p6}, Lorg/bytedeco/javacpp/indexer/Index;->index(JJJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public varargs index([J)J
    .locals 0

    .line 4
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Index;->index([J)J

    move-result-wide p0

    return-wide p0
.end method

.method public indexable()Lorg/bytedeco/javacpp/indexer/Indexable;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->indexable:Lorg/bytedeco/javacpp/indexer/Indexable;

    return-object p0
.end method

.method public indexable(Lorg/bytedeco/javacpp/indexer/Indexable;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .locals 0

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->indexable:Lorg/bytedeco/javacpp/indexer/Indexable;

    return-object p0
.end method

.method public pointer()Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract putDouble([JD)Lorg/bytedeco/javacpp/indexer/Indexer;
.end method

.method public rank()I
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/Index;->rank()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public abstract reindex(Lorg/bytedeco/javacpp/indexer/Index;)Lorg/bytedeco/javacpp/indexer/Indexer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:",
            "Lorg/bytedeco/javacpp/indexer/Indexer;",
            ">(",
            "Lorg/bytedeco/javacpp/indexer/Index;",
            ")TI;"
        }
    .end annotation
.end method

.method public abstract release()V
.end method

.method public rows()J
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x4

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    aget-wide v0, p0, v0

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public size(I)J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/indexer/Index;->size(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public sizes()[J
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->index:Lorg/bytedeco/javacpp/indexer/Index;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/indexer/Index;->sizes()[J

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public stride(I)J
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->strides:[J

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    aget-wide p0, p0, p1

    .line 6
    .line 7
    return-wide p0

    .line 8
    :cond_0
    const-wide/16 p0, -0x1

    .line 9
    .line 10
    return-wide p0
.end method

.method public strides()[J
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->strides:[J

    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-object v3, v0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    const/4 v5, 0x0

    .line 9
    const-wide/16 v6, 0x1

    .line 10
    .line 11
    if-lez v4, :cond_0

    .line 12
    .line 13
    aget-wide v8, v3, v5

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-wide v8, v6

    .line 17
    :goto_0
    array-length v4, v3

    .line 18
    if-le v4, v2, :cond_1

    .line 19
    .line 20
    aget-wide v10, v3, v2

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-wide v10, v6

    .line 24
    :goto_1
    array-length v4, v3

    .line 25
    if-le v4, v1, :cond_2

    .line 26
    .line 27
    aget-wide v3, v3, v1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide v3, v6

    .line 31
    :goto_2
    new-instance v12, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    cmp-long v13, v8, v6

    .line 34
    .line 35
    if-lez v13, :cond_3

    .line 36
    .line 37
    const-string v13, "\n[ "

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    const-string v13, "[ "

    .line 41
    .line 42
    :goto_3
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    move v13, v5

    .line 46
    :goto_4
    int-to-long v14, v13

    .line 47
    cmp-long v16, v14, v8

    .line 48
    .line 49
    if-gez v16, :cond_b

    .line 50
    .line 51
    move/from16 v16, v1

    .line 52
    .line 53
    move/from16 v17, v2

    .line 54
    .line 55
    move-wide/from16 v18, v3

    .line 56
    .line 57
    move v1, v5

    .line 58
    :goto_5
    int-to-long v2, v1

    .line 59
    cmp-long v4, v2, v10

    .line 60
    .line 61
    if-gez v4, :cond_9

    .line 62
    .line 63
    cmp-long v4, v18, v6

    .line 64
    .line 65
    move/from16 v20, v5

    .line 66
    .line 67
    if-lez v4, :cond_4

    .line 68
    .line 69
    const-string v5, "("

    .line 70
    .line 71
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    :cond_4
    move-wide/from16 v21, v6

    .line 75
    .line 76
    move/from16 v5, v20

    .line 77
    .line 78
    :goto_6
    int-to-long v6, v5

    .line 79
    cmp-long v23, v6, v18

    .line 80
    .line 81
    move/from16 v24, v1

    .line 82
    .line 83
    const-string v1, ", "

    .line 84
    .line 85
    if-gez v23, :cond_6

    .line 86
    .line 87
    move-wide/from16 v25, v2

    .line 88
    .line 89
    const/4 v2, 0x3

    .line 90
    new-array v2, v2, [J

    .line 91
    .line 92
    aput-wide v14, v2, v20

    .line 93
    .line 94
    aput-wide v25, v2, v17

    .line 95
    .line 96
    aput-wide v6, v2, v16

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/indexer/Indexer;->getDouble([J)D

    .line 99
    .line 100
    .line 101
    move-result-wide v2

    .line 102
    double-to-float v2, v2

    .line 103
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    sub-long v2, v18, v21

    .line 107
    .line 108
    cmp-long v2, v6, v2

    .line 109
    .line 110
    if-gez v2, :cond_5

    .line 111
    .line 112
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 116
    .line 117
    move/from16 v1, v24

    .line 118
    .line 119
    move-wide/from16 v2, v25

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_6
    move-wide/from16 v25, v2

    .line 123
    .line 124
    if-lez v4, :cond_7

    .line 125
    .line 126
    const-string v2, ")"

    .line 127
    .line 128
    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    :cond_7
    sub-long v2, v10, v21

    .line 132
    .line 133
    cmp-long v2, v25, v2

    .line 134
    .line 135
    if-gez v2, :cond_8

    .line 136
    .line 137
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :cond_8
    add-int/lit8 v1, v24, 0x1

    .line 141
    .line 142
    move/from16 v5, v20

    .line 143
    .line 144
    move-wide/from16 v6, v21

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_9
    move/from16 v20, v5

    .line 148
    .line 149
    move-wide/from16 v21, v6

    .line 150
    .line 151
    sub-long v1, v8, v21

    .line 152
    .line 153
    cmp-long v1, v14, v1

    .line 154
    .line 155
    if-gez v1, :cond_a

    .line 156
    .line 157
    const-string v1, "\n  "

    .line 158
    .line 159
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    :cond_a
    add-int/lit8 v13, v13, 0x1

    .line 163
    .line 164
    move/from16 v1, v16

    .line 165
    .line 166
    move/from16 v2, v17

    .line 167
    .line 168
    move-wide/from16 v3, v18

    .line 169
    .line 170
    move/from16 v5, v20

    .line 171
    .line 172
    move-wide/from16 v6, v21

    .line 173
    .line 174
    goto/16 :goto_4

    .line 175
    .line 176
    :cond_b
    const-string v0, " ]"

    .line 177
    .line 178
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    return-object v0
.end method

.method public width()J
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/indexer/Indexer;->sizes:[J

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    const/4 v2, 0x4

    .line 9
    if-ge v0, v2, :cond_0

    .line 10
    .line 11
    aget-wide v0, p0, v1

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method
