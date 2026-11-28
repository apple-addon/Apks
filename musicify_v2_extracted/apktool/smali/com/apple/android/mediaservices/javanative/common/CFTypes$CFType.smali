.class public Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFType"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "CFTypeRef"
    }
.end annotation


# static fields
.field private static arrayTypeId:J

.field private static booleanTypeId:J

.field private static dictionaryTypeId:J

.field private static numberTypeId:J

.field private static stringTypeId:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->allocateArray(I)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocateArray(I)V
.end method

.method public static valueOf(Ljava/lang/Object;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 3

    .line 1
    instance-of v0, p0, Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    instance-of v0, p0, Ljava/lang/Number;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    check-cast p0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;->valueOf(J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    instance-of v0, p0, Ljava/lang/Boolean;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    check-cast p0, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;->valueOf(Z)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    instance-of v0, p0, Ljava/util/Map;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    check-cast p0, Ljava/util/Map;

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    :cond_3
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Ljava/util/Map$Entry;

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v2, :cond_3

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;->valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->valueOf(Ljava/lang/Object;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;->put(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_4
    return-object v0

    .line 127
    :cond_5
    instance-of v0, p0, Ljava/util/Collection;

    .line 128
    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    check-cast p0, Ljava/util/Collection;

    .line 132
    .line 133
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    invoke-static {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->createMutable(I)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    :cond_6
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_7

    .line 150
    .line 151
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-eqz v1, :cond_6

    .line 156
    .line 157
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->valueOf(Ljava/lang/Object;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;->add(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 162
    .line 163
    .line 164
    invoke-static {v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFRelease(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_7
    return-object v0

    .line 172
    :cond_8
    instance-of v0, p0, [B

    .line 173
    .line 174
    if-eqz v0, :cond_9

    .line 175
    .line 176
    check-cast p0, [B

    .line 177
    .line 178
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;->valueOf([B)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFData;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :cond_9
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 184
    .line 185
    new-instance v1, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v2, "Cannot convert "

    .line 188
    .line 189
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string p0, " to a CF type"

    .line 204
    .line 205
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v0
.end method


# virtual methods
.method public asJavaType()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public narrow()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;
    .locals 5

    .line 1
    const-class v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->stringTypeId:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v1, v1, v3

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFStringGetTypeID()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    sput-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->stringTypeId:J

    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetTypeID()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    sput-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->numberTypeId:J

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetTypeID()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    sput-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->dictionaryTypeId:J

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetTypeID()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    sput-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->arrayTypeId:J

    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFBooleanGetTypeID()J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    sput-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->booleanTypeId:J

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFGetTypeID(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    sget-wide v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->stringTypeId:J

    .line 52
    .line 53
    cmp-long v2, v0, v2

    .line 54
    .line 55
    if-nez v2, :cond_1

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFString;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_1
    sget-wide v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->numberTypeId:J

    .line 64
    .line 65
    cmp-long v2, v0, v2

    .line 66
    .line 67
    if-nez v2, :cond_2

    .line 68
    .line 69
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 72
    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    sget-wide v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->dictionaryTypeId:J

    .line 76
    .line 77
    cmp-long v2, v0, v2

    .line 78
    .line 79
    if-nez v2, :cond_3

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 82
    .line 83
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_3
    sget-wide v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->arrayTypeId:J

    .line 88
    .line 89
    cmp-long v2, v0, v2

    .line 90
    .line 91
    if-nez v2, :cond_4

    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 96
    .line 97
    .line 98
    return-object v0

    .line 99
    :cond_4
    sget-wide v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->booleanTypeId:J

    .line 100
    .line 101
    cmp-long v2, v0, v2

    .line 102
    .line 103
    if-nez v2, :cond_5

    .line 104
    .line 105
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 106
    .line 107
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 108
    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_5
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetTypeID()J

    .line 112
    .line 113
    .line 114
    move-result-wide v2

    .line 115
    cmp-long v2, v0, v2

    .line 116
    .line 117
    if-nez v2, :cond_6

    .line 118
    .line 119
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 120
    .line 121
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 122
    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_6
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFNumberGetTypeID()J

    .line 126
    .line 127
    .line 128
    move-result-wide v2

    .line 129
    cmp-long v2, v0, v2

    .line 130
    .line 131
    if-nez v2, :cond_7

    .line 132
    .line 133
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;

    .line 134
    .line 135
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFNumber;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 136
    .line 137
    .line 138
    return-object v0

    .line 139
    :cond_7
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetTypeID()J

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    cmp-long v2, v0, v2

    .line 144
    .line 145
    if-nez v2, :cond_8

    .line 146
    .line 147
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 148
    .line 149
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 150
    .line 151
    .line 152
    return-object v0

    .line 153
    :cond_8
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetTypeID()J

    .line 154
    .line 155
    .line 156
    move-result-wide v2

    .line 157
    cmp-long v2, v0, v2

    .line 158
    .line 159
    if-nez v2, :cond_9

    .line 160
    .line 161
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 162
    .line 163
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 164
    .line 165
    .line 166
    return-object v0

    .line 167
    :cond_9
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFBooleanGetTypeID()J

    .line 168
    .line 169
    .line 170
    move-result-wide v2

    .line 171
    cmp-long v2, v0, v2

    .line 172
    .line 173
    if-nez v2, :cond_a

    .line 174
    .line 175
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;

    .line 176
    .line 177
    invoke-direct {v0, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFBoolean;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 178
    .line 179
    .line 180
    return-object v0

    .line 181
    :cond_a
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 182
    .line 183
    const-string v2, "Unsupported CF type: "

    .line 184
    .line 185
    const-string v3, " dictionaryTypeId is "

    .line 186
    .line 187
    invoke-static {v0, v1, v2, v3}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sget-wide v1, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;->dictionaryTypeId:J

    .line 192
    .line 193
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    const-string v1, " CFDictionaryGetTypeID() "

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetTypeID()J

    .line 202
    .line 203
    .line 204
    move-result-wide v1

    .line 205
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    sget-object v0, Lcom/apple/android/mediaservices/utils/a$b;->CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE:Lcom/apple/android/mediaservices/utils/a$b;

    .line 216
    .line 217
    invoke-static {v0}, Lcom/apple/android/mediaservices/utils/a;->a(Lcom/apple/android/mediaservices/utils/a$b;)Lcom/apple/android/mediaservices/utils/a;

    .line 218
    .line 219
    .line 220
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 225
    .line 226
    .line 227
    throw p0

    .line 228
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 229
    throw p0
.end method
