.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private artworkHeight_:D

.field private artworkWidth_:D

.field private bitField0_:I

.field private cachingPolicy_:I

.field private contentItemIdentifiers_:Lcom/google/protobuf/Q;

.field private contextBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

.field private includeAvailableArtworkFormats_:Z

.field private includeInfo_:Z

.field private includeLanguageOptions_:Z

.field private includeLyrics_:Z

.field private includeMetadata_:Z

.field private includeParticipants_:Z

.field private includeSections_:Z

.field private isLegacyNowPlayingInfoRequest_:Z

.field private label_:Ljava/lang/Object;

.field private length_:I

.field private location_:I

.field private playerPathBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

.field private requestID_:Ljava/lang/Object;

.field private requestedArtworkFormats_:Lcom/google/protobuf/Q;

.field private requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

.field private returnContentItemAssetsInUserCompletion_:Z


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 5
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 7
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 10
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 11
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 12
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 42
    .line 43
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;D)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 53
    .line 54
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;D)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_a

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 108
    .line 109
    if-nez v2, :cond_9

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_9
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 119
    .line 120
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x200

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x400

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x400

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x800

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_e

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 152
    .line 153
    if-nez v2, :cond_d

    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_d
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 163
    .line 164
    :goto_2
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x1000

    .line 168
    .line 169
    :cond_e
    and-int/lit16 v2, v0, 0x4000

    .line 170
    .line 171
    if-eqz v2, :cond_f

    .line 172
    .line 173
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 174
    .line 175
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V

    .line 176
    .line 177
    .line 178
    or-int/lit16 v1, v1, 0x2000

    .line 179
    .line 180
    :cond_f
    const v2, 0x8000

    .line 181
    .line 182
    .line 183
    and-int v3, v0, v2

    .line 184
    .line 185
    if-eqz v3, :cond_10

    .line 186
    .line 187
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 188
    .line 189
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    or-int/lit16 v1, v1, 0x4000

    .line 193
    .line 194
    :cond_10
    const/high16 v3, 0x10000

    .line 195
    .line 196
    and-int v4, v0, v3

    .line 197
    .line 198
    if-eqz v4, :cond_11

    .line 199
    .line 200
    iget-boolean v4, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 201
    .line 202
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x20000

    .line 207
    .line 208
    and-int v4, v0, v2

    .line 209
    .line 210
    if-eqz v4, :cond_12

    .line 211
    .line 212
    iget-boolean v4, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 213
    .line 214
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v3

    .line 218
    :cond_12
    const/high16 v3, 0x40000

    .line 219
    .line 220
    and-int/2addr v0, v3

    .line 221
    if-eqz v0, :cond_13

    .line 222
    .line 223
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 224
    .line 225
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Z)V

    .line 226
    .line 227
    .line 228
    or-int/2addr v1, v2

    .line 229
    :cond_13
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)I

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    or-int/2addr p0, v1

    .line 234
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;I)V

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x800

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    and-int/lit16 v0, v0, -0x801

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V

    .line 24
    .line 25
    .line 26
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 27
    .line 28
    const/high16 v1, 0x80000

    .line 29
    .line 30
    and-int/2addr v0, v1

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 40
    .line 41
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 42
    .line 43
    const v1, -0x80001

    .line 44
    .line 45
    .line 46
    and-int/2addr v0, v1

    .line 47
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 48
    .line 49
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 50
    .line 51
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V

    .line 52
    .line 53
    .line 54
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 55
    .line 56
    const/high16 v1, 0x100000

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 62
    .line 63
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 68
    .line 69
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 70
    .line 71
    const v1, -0x100001

    .line 72
    .line 73
    .line 74
    and-int/2addr v0, v1

    .line 75
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 76
    .line 77
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 78
    .line 79
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;Lcom/google/protobuf/Q;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method private ensureContentItemIdentifiersIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x800

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/google/protobuf/P;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x800

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureRequestedArtworkFormatsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x80000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/P;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureRequestedRemoteArtworkFormatsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x100000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/P;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getContextFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllContentItemIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllRequestedArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllRequestedRemoteArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addContentItemIdentifiers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addContentItemIdentifiersBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public addRequestedArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addRequestedArtworkFormatsBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addRequestedRemoteArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addRequestedRemoteArtworkFormatsBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 5

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    const-wide/16 v1, 0x0

    .line 10
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 11
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-eqz v2, :cond_0

    .line 18
    iput-object v1, v2, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 19
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 20
    :cond_0
    const-string v2, ""

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 21
    sget-object v3, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 22
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 25
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-eqz v4, :cond_1

    .line 26
    iput-object v1, v4, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 28
    :cond_1
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 29
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 31
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 32
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 33
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 34
    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 35
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearArtworkHeight()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearArtworkWidth()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearCachingPolicy()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearContentItemIdentifiers()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, -0x801

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIncludeAvailableArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIncludeInfo()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIncludeLanguageOptions()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIncludeLyrics()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIncludeMetadata()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIncludeParticipants()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIncludeSections()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsLegacyNowPlayingInfoRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearLabel()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLabel()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x8001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearLength()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearLocation()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearRequestID()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getRequestID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x401

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRequestedArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x80001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearRequestedRemoteArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x100001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearReturnContentItemAssetsInUserCompletion()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getArtworkHeight()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getArtworkWidth()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCachingPolicy()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 2
    .line 3
    return p0
.end method

.method public getContentItemIdentifiers(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getContentItemIdentifiersBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentItemIdentifiersCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getContentItemIdentifiersList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getContentItemIdentifiersList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContextBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x200

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContextOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIncludeAvailableArtworkFormats()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeInfo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeLyrics()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeMetadata()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeParticipants()Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIncludeSections()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLegacyNowPlayingInfoRequest()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLabelBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getLength()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 2
    .line 3
    return p0
.end method

.method public getLocation()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x2000

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlayerPathOrBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getRequestID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getRequestIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getRequestedArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getRequestedArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRequestedArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getRequestedArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getRequestedRemoteArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getRequestedRemoteArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getRequestedRemoteArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getRequestedRemoteArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasArtworkHeight()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasArtworkWidth()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasCachingPolicy()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasContext()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIncludeAvailableArtworkFormats()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIncludeInfo()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIncludeLyrics()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIncludeMetadata()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIncludeParticipants()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIncludeSections()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsLegacyNowPlayingInfoRequest()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasLabel()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasLength()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocation()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasPlayerPath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasRequestID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x200

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContextBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x200

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLocation()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLocation()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLength()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getLength()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setLength(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeMetadata()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeMetadata()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeMetadata(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkWidth()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkWidth()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setArtworkWidth(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 19
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasArtworkHeight()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getArtworkHeight()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setArtworkHeight(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 21
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLyrics()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLyrics()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeLyrics(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 23
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeSections()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeSections()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeSections(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 25
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeInfo()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeInfo()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeInfo(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 27
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeLanguageOptions()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeLanguageOptions()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeLanguageOptions(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 29
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasContext()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 31
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasRequestID()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 32
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    :cond_b
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_d

    .line 36
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 37
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 38
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x801

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 39
    :cond_c
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 40
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 41
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasReturnContentItemAssetsInUserCompletion()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getReturnContentItemAssetsInUserCompletion()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setReturnContentItemAssetsInUserCompletion(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 44
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasPlayerPath()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergePlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 46
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasCachingPolicy()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getCachingPolicy()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setCachingPolicy(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 48
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasLabel()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 49
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 50
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const v1, 0x8000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 51
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 52
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIsLegacyNowPlayingInfoRequest()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIsLegacyNowPlayingInfoRequest()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIsLegacyNowPlayingInfoRequest(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 54
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeParticipants()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeParticipants()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeParticipants(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 56
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->hasIncludeAvailableArtworkFormats()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getIncludeAvailableArtworkFormats()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeAvailableArtworkFormats(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 58
    :cond_14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_16

    .line 59
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 60
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 61
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const v1, -0x80001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_1

    .line 62
    :cond_15
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 63
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 64
    :goto_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 65
    :cond_16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    .line 66
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 67
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 68
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const v1, -0x100001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_2

    .line 69
    :cond_17
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 70
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 71
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 72
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 73
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 74
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_1

    .line 75
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 76
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :sswitch_0
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 77
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 78
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 79
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 80
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 81
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 82
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 83
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 84
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x40000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 85
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 86
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x20000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 87
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 88
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x10000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 89
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 90
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 91
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 92
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 93
    :sswitch_8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 94
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 95
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 96
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 97
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 98
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 99
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 100
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 101
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 102
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 103
    :sswitch_c
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 104
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 105
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 106
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    .line 107
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 108
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 109
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 110
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 111
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 112
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 113
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 114
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 115
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 116
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 117
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 118
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    .line 119
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 120
    :sswitch_14
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 121
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 122
    :sswitch_15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 123
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 124
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 125
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 126
    throw p1

    .line 127
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_15
        0x10 -> :sswitch_14
        0x18 -> :sswitch_13
        0x21 -> :sswitch_12
        0x29 -> :sswitch_11
        0x30 -> :sswitch_10
        0x38 -> :sswitch_f
        0x40 -> :sswitch_e
        0x48 -> :sswitch_d
        0x52 -> :sswitch_c
        0x5a -> :sswitch_b
        0x62 -> :sswitch_a
        0x68 -> :sswitch_9
        0x72 -> :sswitch_8
        0x78 -> :sswitch_7
        0x82 -> :sswitch_6
        0x88 -> :sswitch_5
        0x90 -> :sswitch_4
        0x98 -> :sswitch_3
        0xa2 -> :sswitch_2
        0xaa -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergePlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, 0x2000

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit16 p1, p1, 0x2000

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setArtworkHeight(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkHeight_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setArtworkWidth(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->artworkWidth_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setCachingPolicy(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->cachingPolicy_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setContentItemIdentifiers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureContentItemIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contentItemIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIncludeAvailableArtworkFormats(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeAvailableArtworkFormats_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIncludeInfo(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeInfo_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIncludeLanguageOptions(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLanguageOptions_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIncludeLyrics(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeLyrics_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIncludeMetadata(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeMetadata_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIncludeParticipants(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeParticipants_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIncludeSections(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->includeSections_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsLegacyNowPlayingInfoRequest(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->isLegacyNowPlayingInfoRequest_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setLabel(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setLabelBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->label_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setLength(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->length_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->location_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 p1, p1, 0x2000

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRequestID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRequestIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRequestedArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRequestedRemoteArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->ensureRequestedRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->requestedRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setReturnContentItemAssetsInUserCompletion(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->returnContentItemAssetsInUserCompletion_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
