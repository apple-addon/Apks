.class public final Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReferenceOrBuilder;"
    }
.end annotation


# instance fields
.field private albumArtistName_:Ljava/lang/Object;

.field private albumDiscCount_:I

.field private albumName_:Ljava/lang/Object;

.field private albumTrackCount_:I

.field private artistName_:Ljava/lang/Object;

.field private bitField0_:I

.field private cloudID_:J

.field private composerName_:Ljava/lang/Object;

.field private contentType_:I

.field private copyrightText_:Ljava/lang/Object;

.field private discNumber_:I

.field private duration_:D

.field private fileSize_:D

.field private genreName_:Ljava/lang/Object;

.field private isCompilation_:Z

.field private playbackAuthorizationToken_:Ljava/lang/Object;

.field private storeAdamID_:J

.field private title_:Ljava/lang/Object;

.field private trackNumber_:I

.field private year_:I


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 13
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 14
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->j(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->l(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->n(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->q(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->r(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->s(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->k(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->t(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 97
    .line 98
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->v(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;D)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->w(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->x(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Z)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 130
    .line 131
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->u(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;D)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->A(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 152
    .line 153
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->z(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;J)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 163
    .line 164
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->p(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;J)V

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->m(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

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
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->B(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->C(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int/2addr v0, v2

    .line 209
    if-eqz v0, :cond_12

    .line 210
    .line 211
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 212
    .line 213
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->y(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    or-int/2addr v1, v2

    .line 217
    :cond_12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->d(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)I

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    or-int/2addr p0, v1

    .line 222
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->o(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;I)V

    .line 223
    .line 224
    .line 225
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;-><init>(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 4

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 14
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    const-wide/16 v2, 0x0

    .line 15
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 18
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 19
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    const-wide/16 v2, 0x0

    .line 20
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 21
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 22
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 24
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 25
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAlbumArtistName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumArtistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAlbumDiscCount()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearAlbumName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAlbumTrackCount()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearArtistName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getArtistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearCloudID()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x4001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearComposerName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getComposerName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearContentType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearCopyrightText()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCopyrightText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDiscNumber()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearDuration()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearFileSize()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearGenreName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getGenreName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearIsCompilation()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlaybackAuthorizationToken()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x40001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearStoreAdamID()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearTitle()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x1001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTrackNumber()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearYear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAlbumArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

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

.method public getAlbumArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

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

.method public getAlbumDiscCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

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

.method public getAlbumNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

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

.method public getAlbumTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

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

.method public getArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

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

.method public getCloudID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getComposerName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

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

.method public getComposerNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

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

.method public getContentType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getCopyrightText()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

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

.method public getCopyrightTextBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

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

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDiscNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFileSize()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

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

.method public getGenreNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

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

.method public getIsCompilation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackAuthorizationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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

.method public getPlaybackAuthorizationTokenBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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

.method public getStoreAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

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

.method public getTrackNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getYear()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 2
    .line 3
    return p0
.end method

.method public hasAlbumArtistName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasAlbumDiscCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasAlbumName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasAlbumTrackCount()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasArtistName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasCloudID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasComposerName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasContentType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasCopyrightText()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasDiscNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasDuration()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasFileSize()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasGenreName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasIsCompilation()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasPlaybackAuthorizationToken()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasStoreAdamID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasTrackNumber()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public hasYear()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumArtistName()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->a(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumName()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->b(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasArtistName()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->c(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasComposerName()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 24
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->e(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 25
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 27
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasContentType()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getContentType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setContentType(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 29
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCopyrightText()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 30
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->f(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 31
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 33
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumDiscCount()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumDiscCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setAlbumDiscCount(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 35
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDiscNumber()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDiscNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setDiscNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 37
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasFileSize()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getFileSize()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setFileSize(D)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 39
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasGenreName()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 40
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->g(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 41
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 42
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 43
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasIsCompilation()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getIsCompilation()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setIsCompilation(Z)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 45
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasDuration()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getDuration()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setDuration(D)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 47
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTitle()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->i(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 49
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x1000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 50
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 51
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasStoreAdamID()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getStoreAdamID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setStoreAdamID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 53
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasCloudID()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getCloudID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setCloudID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 55
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasAlbumTrackCount()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getAlbumTrackCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setAlbumTrackCount(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 57
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasTrackNumber()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getTrackNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setTrackNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 59
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasYear()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getYear()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setYear(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 61
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->hasPlaybackAuthorizationToken()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 62
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->h(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 63
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    const/high16 v1, 0x40000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 64
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 65
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    .line 66
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 67
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_2

    .line 68
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 69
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

    .line 70
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 71
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    const/high16 v2, 0x40000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 72
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 73
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    const/high16 v2, 0x20000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 74
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 75
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    const/high16 v2, 0x10000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 76
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 77
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    const v2, 0x8000

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 78
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 79
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 80
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 81
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 82
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 83
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 84
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 85
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 86
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 87
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 88
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 89
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 90
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->n()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 91
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 92
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    .line 93
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 94
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 95
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 96
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 97
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 98
    :sswitch_f
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 99
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;

    move-result-object v2

    if-nez v2, :cond_1

    const/4 v2, 0x5

    .line 100
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 101
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 102
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 103
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 104
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 105
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 106
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 107
    :sswitch_12
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 108
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 109
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 110
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 111
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 113
    throw p1

    .line 114
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_13
        0x12 -> :sswitch_12
        0x1a -> :sswitch_11
        0x22 -> :sswitch_10
        0x28 -> :sswitch_f
        0x32 -> :sswitch_e
        0x38 -> :sswitch_d
        0x40 -> :sswitch_c
        0x49 -> :sswitch_b
        0x52 -> :sswitch_a
        0x58 -> :sswitch_9
        0x61 -> :sswitch_8
        0x6a -> :sswitch_7
        0x70 -> :sswitch_6
        0x80 -> :sswitch_5
        0x88 -> :sswitch_4
        0x90 -> :sswitch_3
        0x98 -> :sswitch_2
        0xa2 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAlbumArtistName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumArtistNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumDiscCount(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumDiscCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setAlbumName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumTrackCount(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->albumTrackCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    const v0, 0x8000

    .line 6
    .line 7
    .line 8
    or-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public setArtistName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtistNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->artistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setCloudID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->cloudID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x4000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setComposerName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setComposerNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->composerName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setContentType(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x10

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->contentType_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setCopyrightText(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setCopyrightTextBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->copyrightText_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDiscNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->discNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setDuration(D)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->duration_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setFileSize(D)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->fileSize_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setGenreName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setGenreNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->genreName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIsCompilation(Z)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->isCompilation_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackAuthorizationToken(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlaybackAuthorizationTokenBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setStoreAdamID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->storeAdamID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x1000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x1000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTrackNumber(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->trackNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setYear(I)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->year_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method
