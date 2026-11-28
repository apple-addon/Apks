.class Lcom/auraudio/subsonicapi/SubsonicAPIVersions$SubsonicAPIVersionsDeserializer;
.super LG3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/SubsonicAPIVersions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SubsonicAPIVersionsDeserializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/k<",
        "Lcom/auraudio/subsonicapi/SubsonicAPIVersions;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getClosestKnownClientApiVersion(Ljava/lang/String;)Lcom/auraudio/subsonicapi/SubsonicAPIVersions;
    .locals 9

    .line 1
    const-string v0, "\\."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const-string v2, "Unknown api version "

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-le v1, v3, :cond_13

    .line 12
    .line 13
    array-length v1, v0

    .line 14
    const/4 v4, 0x3

    .line 15
    if-gt v1, v4, :cond_13

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :try_start_0
    aget-object v5, v0, v1

    .line 19
    .line 20
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    aget-object v6, v0, v3

    .line 25
    .line 26
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    array-length v7, v0

    .line 31
    const/4 v8, 0x2

    .line 32
    if-le v7, v8, :cond_0

    .line 33
    .line 34
    aget-object v0, v0, v8

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :cond_0
    if-ne v5, v3, :cond_12

    .line 41
    .line 42
    if-lt v6, v3, :cond_11

    .line 43
    .line 44
    if-ge v6, v8, :cond_1

    .line 45
    .line 46
    if-ge v1, v3, :cond_1

    .line 47
    .line 48
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_1_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    if-ge v6, v8, :cond_2

    .line 52
    .line 53
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_1_1:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_2
    if-ge v6, v4, :cond_3

    .line 57
    .line 58
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_2_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    const/4 v0, 0x4

    .line 62
    if-ge v6, v0, :cond_4

    .line 63
    .line 64
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_3_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    const/4 v0, 0x5

    .line 68
    if-ge v6, v0, :cond_5

    .line 69
    .line 70
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_4_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_5
    const/4 v0, 0x6

    .line 74
    if-ge v6, v0, :cond_6

    .line 75
    .line 76
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_5_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_6
    const/4 v0, 0x7

    .line 80
    if-ge v6, v0, :cond_7

    .line 81
    .line 82
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_6_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_7
    const/16 v0, 0x8

    .line 86
    .line 87
    if-ge v6, v0, :cond_8

    .line 88
    .line 89
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_7_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_8
    const/16 v0, 0x9

    .line 93
    .line 94
    if-ge v6, v0, :cond_9

    .line 95
    .line 96
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_8_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_9
    const/16 v0, 0xa

    .line 100
    .line 101
    if-ge v6, v0, :cond_a

    .line 102
    .line 103
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_9_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_a
    const/16 v0, 0xb

    .line 107
    .line 108
    if-ge v6, v0, :cond_b

    .line 109
    .line 110
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_10_2:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_b
    const/16 v0, 0xc

    .line 114
    .line 115
    if-ge v6, v0, :cond_c

    .line 116
    .line 117
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_11_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_c
    const/16 v0, 0xd

    .line 121
    .line 122
    if-ge v6, v0, :cond_d

    .line 123
    .line 124
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_12_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 125
    .line 126
    return-object p0

    .line 127
    :cond_d
    const/16 v0, 0xe

    .line 128
    .line 129
    if-ge v6, v0, :cond_e

    .line 130
    .line 131
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_13_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 132
    .line 133
    return-object p0

    .line 134
    :cond_e
    const/16 v0, 0xf

    .line 135
    .line 136
    if-ge v6, v0, :cond_f

    .line 137
    .line 138
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_14_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 139
    .line 140
    return-object p0

    .line 141
    :cond_f
    const/16 v0, 0x10

    .line 142
    .line 143
    if-ge v6, v0, :cond_10

    .line 144
    .line 145
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_15_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_10
    sget-object p0, Lcom/auraudio/subsonicapi/SubsonicAPIVersions;->V1_16_0:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 149
    .line 150
    return-object p0

    .line 151
    :cond_11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 152
    .line 153
    const-string v1, "Unknown api version $apiVersion"

    .line 154
    .line 155
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v0

    .line 159
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 181
    .line 182
    new-instance v1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string v2, "Malformed api version "

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0

    .line 203
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 204
    .line 205
    new-instance v1, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0
.end method


# virtual methods
.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/SubsonicAPIVersions;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H()Ljava/lang/String;

    move-result-object p2

    const-string v0, "version"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->F2()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/subsonicapi/SubsonicAPIVersions$SubsonicAPIVersionsDeserializer;->getClosestKnownClientApiVersion(Ljava/lang/String;)Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    new-instance p2, Lcom/fasterxml/jackson/core/k;

    const-string v0, "Not valid token for API version!"

    invoke-direct {p2, p1, v0}, Lcom/fasterxml/jackson/core/k;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    throw p2
.end method

.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/subsonicapi/SubsonicAPIVersions$SubsonicAPIVersionsDeserializer;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    move-result-object p1

    return-object p1
.end method
