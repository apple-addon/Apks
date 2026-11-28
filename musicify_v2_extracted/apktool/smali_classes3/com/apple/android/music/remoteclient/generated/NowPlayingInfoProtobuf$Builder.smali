.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private album_:Ljava/lang/Object;

.field private artist_:Ljava/lang/Object;

.field private artworkDataDigest_:Lcom/google/protobuf/h;

.field private bitField0_:I

.field private duration_:D

.field private elapsedTime_:D

.field private isAdvertisement_:Z

.field private isAlwaysLive_:Z

.field private isExplicitTrack_:Z

.field private isMusicApp_:Z

.field private playbackRate_:F

.field private radioStationHash_:Ljava/lang/Object;

.field private radioStationIdentifier_:J

.field private radioStationName_:Ljava/lang/Object;

.field private repeatMode_:I

.field private shuffleMode_:I

.field private timestamp_:D

.field private title_:Ljava/lang/Object;

.field private uniqueIdentifier_:J


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 7
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 11
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 12
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 13
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 16
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 20
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 31
    .line 32
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    .line 42
    .line 43
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;F)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 86
    .line 87
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;D)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V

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
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 108
    .line 109
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;J)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 141
    .line 142
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;J)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Lcom/google/protobuf/h;)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int/2addr v0, v2

    .line 197
    if-eqz v0, :cond_11

    .line 198
    .line 199
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    .line 200
    .line 201
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;Z)V

    .line 202
    .line 203
    .line 204
    or-int/2addr v1, v2

    .line 205
    :cond_11
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)I

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    or-int/2addr p0, v1

    .line 210
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;I)V

    .line 211
    .line 212
    .line 213
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 5

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    const-wide/16 v2, 0x0

    .line 9
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 10
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    const/4 v4, 0x0

    .line 11
    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 12
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 14
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 15
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    const-wide/16 v2, 0x0

    .line 16
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 19
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 20
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 22
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAlbum()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getAlbum()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtist()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtist()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtworkDataDigest()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtworkDataDigest()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearDuration()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearElapsedTime()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIsAdvertisement()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsAlwaysLive()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsExplicitTrack()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsMusicApp()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlaybackRate()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearRadioStationHash()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationHash()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x2001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRadioStationIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearRadioStationName()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRepeatMode()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearShuffleMode()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearTimestamp()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearTitle()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x101

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearUniqueIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAlbum()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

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

.method public getAlbumBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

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

.method public getArtist()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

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

.method public getArtistBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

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

.method public getArtworkDataDigest()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getElapsedTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIsAdvertisement()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsAlwaysLive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsExplicitTrack()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsMusicApp()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getRadioStationHash()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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

.method public getRadioStationHashBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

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

.method public getRadioStationIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioStationName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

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

.method public getRadioStationNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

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

.method public getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->RepeatModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->ShuffleModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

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

.method public getTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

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

.method public getUniqueIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hasAlbum()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasArtist()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasArtworkDataDigest()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasDuration()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasElapsedTime()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasIsAdvertisement()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasIsAlwaysLive()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasIsExplicitTrack()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasIsMusicApp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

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

.method public hasPlaybackRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasRadioStationHash()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasRadioStationIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasRadioStationName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public hasUniqueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingInfoProto;->internal_static_NowPlayingInfoProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasAlbum()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtist()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasDuration()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getDuration()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setDuration(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasElapsedTime()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getElapsedTime()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setElapsedTime(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasPlaybackRate()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getPlaybackRate()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 27
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 29
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTimestamp()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getTimestamp()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setTimestamp(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 31
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasTitle()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 32
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasUniqueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUniqueIdentifier()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setUniqueIdentifier(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 37
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsExplicitTrack()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsExplicitTrack()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setIsExplicitTrack(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 39
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsMusicApp()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsMusicApp()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setIsMusicApp(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 41
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationIdentifier()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRadioStationIdentifier()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setRadioStationIdentifier(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 43
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationHash()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 44
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 45
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x2000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 46
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 47
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRadioStationName()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 49
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 50
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 51
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasArtworkDataDigest()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getArtworkDataDigest()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setArtworkDataDigest(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 53
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAlwaysLive()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAlwaysLive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setIsAlwaysLive(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 55
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasIsAdvertisement()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getIsAdvertisement()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setIsAdvertisement(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 57
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    .line 58
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 59
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_3

    .line 60
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 61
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

    .line 62
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    .line 63
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x20000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 64
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 65
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    const/high16 v2, 0x10000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 66
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 67
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 68
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 69
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 70
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 71
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 72
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 73
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 74
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 75
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 76
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 77
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 78
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->H()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 79
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 80
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 81
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 82
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 83
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 84
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 85
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_1

    const/4 v2, 0x7

    .line 86
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 87
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 88
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 89
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 90
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_2

    const/4 v2, 0x6

    .line 91
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 92
    :cond_2
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 93
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 94
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->r()F

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 95
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 96
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    .line 97
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 98
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 99
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 100
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 101
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 102
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 103
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 104
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 106
    throw p1

    .line 107
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_12
        0x12 -> :sswitch_11
        0x19 -> :sswitch_10
        0x21 -> :sswitch_f
        0x2d -> :sswitch_e
        0x30 -> :sswitch_d
        0x38 -> :sswitch_c
        0x41 -> :sswitch_b
        0x4a -> :sswitch_a
        0x50 -> :sswitch_9
        0x58 -> :sswitch_8
        0x60 -> :sswitch_7
        0x68 -> :sswitch_6
        0x72 -> :sswitch_5
        0x7a -> :sswitch_4
        0x82 -> :sswitch_3
        0x88 -> :sswitch_2
        0x90 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAlbum(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->album_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtist(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtistBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artist_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkDataDigest(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->artworkDataDigest_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setDuration(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->duration_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setElapsedTime(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->elapsedTime_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIsAdvertisement(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAdvertisement_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsAlwaysLive(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isAlwaysLive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsExplicitTrack(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isExplicitTrack_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsMusicApp(Z)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->isMusicApp_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRadioStationHash(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationHashBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationHash_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x2000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationIdentifier(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRadioStationName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x20

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->repeatMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x40

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->shuffleMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setTimestamp(D)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->timestamp_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setUniqueIdentifier(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->uniqueIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
