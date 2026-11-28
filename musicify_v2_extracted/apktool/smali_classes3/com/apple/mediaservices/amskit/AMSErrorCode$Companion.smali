.class public final Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AMSErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;",
        "",
        "<init>",
        "()V",
        "entries",
        "",
        "",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "getEntries",
        "()Ljava/util/Map;",
        "fromInt",
        "code",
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


# static fields
.field static final synthetic $$INSTANCE:Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;

.field private static final entries:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->getEntries()Lhi/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->getEntries()Lhi/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Bag;->getEntries()Lhi/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;->getEntries()Lhi/a;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->getEntries()Lhi/a;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$JNI;->getEntries()Lhi/a;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$FairPlay;->getEntries()Lhi/a;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Dialog;->getEntries()Lhi/a;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Compression;->getEntries()Lhi/a;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Data;->getEntries()Lhi/a;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Metrics;->getEntries()Lhi/a;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Apple;->getEntries()Lhi/a;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;->getEntries()Lhi/a;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->getEntries()Lhi/a;

    .line 61
    .line 62
    .line 63
    move-result-object v13

    .line 64
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->getEntries()Lhi/a;

    .line 65
    .line 66
    .line 67
    move-result-object v14

    .line 68
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$WebContainer;->getEntries()Lhi/a;

    .line 69
    .line 70
    .line 71
    move-result-object v15

    .line 72
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$ICloud;->getEntries()Lhi/a;

    .line 73
    .line 74
    .line 75
    move-result-object v16

    .line 76
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;->getEntries()Lhi/a;

    .line 77
    .line 78
    .line 79
    move-result-object v17

    .line 80
    move-object/from16 v18, v0

    .line 81
    .line 82
    const/16 v0, 0x12

    .line 83
    .line 84
    new-array v0, v0, [Lhi/a;

    .line 85
    .line 86
    move-object/from16 v19, v0

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    aput-object v18, v19, v0

    .line 90
    .line 91
    const/16 v18, 0x1

    .line 92
    .line 93
    aput-object v1, v19, v18

    .line 94
    .line 95
    const/4 v1, 0x2

    .line 96
    aput-object v2, v19, v1

    .line 97
    .line 98
    const/4 v1, 0x3

    .line 99
    aput-object v3, v19, v1

    .line 100
    .line 101
    const/4 v1, 0x4

    .line 102
    aput-object v4, v19, v1

    .line 103
    .line 104
    const/4 v1, 0x5

    .line 105
    aput-object v5, v19, v1

    .line 106
    .line 107
    const/4 v1, 0x6

    .line 108
    aput-object v6, v19, v1

    .line 109
    .line 110
    const/4 v1, 0x7

    .line 111
    aput-object v7, v19, v1

    .line 112
    .line 113
    const/16 v1, 0x8

    .line 114
    .line 115
    aput-object v8, v19, v1

    .line 116
    .line 117
    const/16 v1, 0x9

    .line 118
    .line 119
    aput-object v9, v19, v1

    .line 120
    .line 121
    const/16 v1, 0xa

    .line 122
    .line 123
    aput-object v10, v19, v1

    .line 124
    .line 125
    const/16 v1, 0xb

    .line 126
    .line 127
    aput-object v11, v19, v1

    .line 128
    .line 129
    const/16 v1, 0xc

    .line 130
    .line 131
    aput-object v12, v19, v1

    .line 132
    .line 133
    const/16 v1, 0xd

    .line 134
    .line 135
    aput-object v13, v19, v1

    .line 136
    .line 137
    const/16 v1, 0xe

    .line 138
    .line 139
    aput-object v14, v19, v1

    .line 140
    .line 141
    const/16 v1, 0xf

    .line 142
    .line 143
    aput-object v15, v19, v1

    .line 144
    .line 145
    const/16 v1, 0x10

    .line 146
    .line 147
    aput-object v16, v19, v1

    .line 148
    .line 149
    const/16 v1, 0x11

    .line 150
    .line 151
    aput-object v17, v19, v1

    .line 152
    .line 153
    invoke-static/range {v19 .. v19}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    new-instance v2, LFj/o;

    .line 158
    .line 159
    invoke-direct {v2, v0}, LFj/o;-><init>(I)V

    .line 160
    .line 161
    .line 162
    invoke-static {v1, v2}, LFj/p;->v(LFj/i;Loi/l;)LFj/f;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 167
    .line 168
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 169
    .line 170
    .line 171
    new-instance v2, LFj/f$a;

    .line 172
    .line 173
    invoke-direct {v2, v0}, LFj/f$a;-><init>(LFj/f;)V

    .line 174
    .line 175
    .line 176
    :goto_0
    invoke-virtual {v2}, LFj/f$a;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_0

    .line 181
    .line 182
    invoke-virtual {v2}, LFj/f$a;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    move-object v3, v0

    .line 187
    check-cast v3, Lcom/apple/mediaservices/amskit/AMSErrorCode;

    .line 188
    .line 189
    invoke-interface {v3}, Lcom/apple/mediaservices/amskit/AMSErrorCode;->getValue()I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-interface {v1, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_0
    sput-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;->entries:Ljava/util/Map;

    .line 202
    .line 203
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final fromInt(I)Lcom/apple/mediaservices/amskit/AMSErrorCode;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;->entries:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getEntries()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;->entries:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method
