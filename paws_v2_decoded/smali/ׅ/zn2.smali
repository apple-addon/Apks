.class public final Lׅ/zn2;
.super Lׅ/pi2;
.source "_"


# static fields
.field public static final Р:Lׅ/zn2;


# instance fields
.field public final transient H:I

.field public final transient K:[Ljava/lang/Object;

.field public final transient y:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/zn2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v3, v2, v1}, Lׅ/zn2;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/zn2;->Р:Lׅ/zn2;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lׅ/pi2;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lׅ/zn2;->y:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p2, p0, Lׅ/zn2;->K:[Ljava/lang/Object;

    .line 8
    .line 9
    iput p3, p0, Lׅ/zn2;->H:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    :cond_0
    :goto_0
    move-object p1, v0

    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_1
    const/4 v1, 0x1

    .line 8
    iget v2, p0, Lׅ/zn2;->H:I

    .line 9
    .line 10
    iget-object v3, p0, Lׅ/zn2;->K:[Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v2, v1, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aget-object v2, v3, v2

    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    aget-object p1, v3, v1

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_2
    iget-object v2, p0, Lׅ/zn2;->y:Ljava/lang/Object;

    .line 28
    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    instance-of v4, v2, [B

    .line 33
    .line 34
    const/4 v5, -0x1

    .line 35
    if-eqz v4, :cond_6

    .line 36
    .line 37
    move-object v4, v2

    .line 38
    check-cast v4, [B

    .line 39
    .line 40
    array-length v2, v4

    .line 41
    add-int/lit8 v6, v2, -0x1

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {v2}, Lׅ/iy1;->у(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    :goto_1
    and-int/2addr v2, v6

    .line 52
    aget-byte v5, v4, v2

    .line 53
    .line 54
    const/16 v7, 0xff

    .line 55
    .line 56
    and-int/2addr v5, v7

    .line 57
    if-ne v5, v7, :cond_4

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    aget-object v7, v3, v5

    .line 61
    .line 62
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_5

    .line 67
    .line 68
    xor-int/lit8 p1, v5, 0x1

    .line 69
    .line 70
    aget-object p1, v3, p1

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    instance-of v4, v2, [S

    .line 77
    .line 78
    if-eqz v4, :cond_9

    .line 79
    .line 80
    move-object v4, v2

    .line 81
    check-cast v4, [S

    .line 82
    .line 83
    array-length v2, v4

    .line 84
    add-int/lit8 v6, v2, -0x1

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v2}, Lׅ/iy1;->у(I)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    :goto_2
    and-int/2addr v2, v6

    .line 95
    aget-short v5, v4, v2

    .line 96
    .line 97
    int-to-char v5, v5

    .line 98
    const v7, 0xffff

    .line 99
    .line 100
    .line 101
    if-ne v5, v7, :cond_7

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_7
    aget-object v7, v3, v5

    .line 105
    .line 106
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_8

    .line 111
    .line 112
    xor-int/lit8 p1, v5, 0x1

    .line 113
    .line 114
    aget-object p1, v3, p1

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_9
    check-cast v2, [I

    .line 121
    .line 122
    array-length v4, v2

    .line 123
    add-int/2addr v4, v5

    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    invoke-static {v6}, Lׅ/iy1;->у(I)I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    :goto_3
    and-int/2addr v6, v4

    .line 133
    aget v7, v2, v6

    .line 134
    .line 135
    if-ne v7, v5, :cond_a

    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :cond_a
    aget-object v8, v3, v7

    .line 140
    .line 141
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_c

    .line 146
    .line 147
    xor-int/lit8 p1, v7, 0x1

    .line 148
    .line 149
    aget-object p1, v3, p1

    .line 150
    .line 151
    :goto_4
    if-nez p1, :cond_b

    .line 152
    .line 153
    return-object v0

    .line 154
    :cond_b
    return-object p1

    .line 155
    :cond_c
    add-int/lit8 v6, v6, 0x1

    .line 156
    .line 157
    goto :goto_3
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/zn2;->H:I

    .line 2
    .line 3
    return v0
.end method
