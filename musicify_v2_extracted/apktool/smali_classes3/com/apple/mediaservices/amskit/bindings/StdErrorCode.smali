.class public final Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;,
        Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "error_code"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::std"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Error Handling/Error.hpp",
        "AMSKit/Android/Java/JNIException.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

.field private static final errorCodeLookup$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    .line 8
    .line 9
    new-instance v0, LSa/G;

    .line 10
    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-direct {v0, v1}, LSa/G;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->errorCodeLookup$delegate:Lai/k;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getErrorCodeLookup$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->errorCodeLookup$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$makeAccountsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeAccountsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeAppleErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeAppleErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeBagErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeBagErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeCompressionErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeCompressionErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeDataErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeDataErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeDialogErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeDialogErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeFairPlayErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeFairPlayErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeJNIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeJNIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeMediaAPIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeMediaAPIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeMetricsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeMetricsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$makeNetworkErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->makeNetworkErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final errorCodeLookup_delegate$lambda$13()Ljava/util/Map;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$0:Lhi/a;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 23
    .line 24
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->value:I

    .line 25
    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$1:Lhi/a;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;

    .line 55
    .line 56
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;->value:I

    .line 57
    .line 58
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$2:Lhi/a;

    .line 71
    .line 72
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;

    .line 87
    .line 88
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;->value:I

    .line 89
    .line 90
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$3:Lhi/a;

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_3

    .line 113
    .line 114
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 119
    .line 120
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->value:I

    .line 121
    .line 122
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_3
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$4:Lhi/a;

    .line 135
    .line 136
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_4

    .line 145
    .line 146
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;

    .line 151
    .line 152
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;->value:I

    .line 153
    .line 154
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_4
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$5:Lhi/a;

    .line 167
    .line 168
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_5

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;

    .line 183
    .line 184
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;->value:I

    .line 185
    .line 186
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_5
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$6:Lhi/a;

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_6

    .line 209
    .line 210
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;

    .line 215
    .line 216
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;->value:I

    .line 217
    .line 218
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_6
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$7:Lhi/a;

    .line 231
    .line 232
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_7

    .line 241
    .line 242
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 247
    .line 248
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->value:I

    .line 249
    .line 250
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_7
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$8:Lhi/a;

    .line 263
    .line 264
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-eqz v2, :cond_8

    .line 273
    .line 274
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;

    .line 279
    .line 280
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;->value:I

    .line 281
    .line 282
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    goto :goto_8

    .line 294
    :cond_8
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$9:Lhi/a;

    .line 295
    .line 296
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    if-eqz v2, :cond_9

    .line 305
    .line 306
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v2

    .line 310
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;

    .line 311
    .line 312
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;->value:I

    .line 313
    .line 314
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    goto :goto_9

    .line 326
    :cond_9
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$10:Lhi/a;

    .line 327
    .line 328
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    if-eqz v2, :cond_a

    .line 337
    .line 338
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;

    .line 343
    .line 344
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;->value:I

    .line 345
    .line 346
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    goto :goto_a

    .line 358
    :cond_a
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$11:Lhi/a;

    .line 359
    .line 360
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 365
    .line 366
    .line 367
    move-result v2

    .line 368
    if-eqz v2, :cond_b

    .line 369
    .line 370
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v2

    .line 374
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;

    .line 375
    .line 376
    iget v3, v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;->value:I

    .line 377
    .line 378
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    goto :goto_b

    .line 390
    :cond_b
    return-object v0
.end method

.method private static final native makeAccountsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::AccountsErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeAppleErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::AppleErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeBagErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::BagErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeCompressionErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::CompressionErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeDataErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::DataErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeDialogErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::DialogErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::ErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeFairPlayErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::FairPlayErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeJNIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::JNIErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeMediaAPIErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::MediaAPIErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeMetricsErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::MetricsErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method private static final native makeNetworkErrorCode(I)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "::AMSCore::NetworkErrorCode"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make_error_code"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation
.end method

.method public static synthetic u()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->errorCodeLookup_delegate$lambda$13()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
