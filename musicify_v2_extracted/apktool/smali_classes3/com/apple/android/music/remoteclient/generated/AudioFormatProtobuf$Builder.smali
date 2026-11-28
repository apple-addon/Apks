.class public final Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private audioChannelLayoutDescription_:Ljava/lang/Object;

.field private bitDepth_:J

.field private bitField0_:I

.field private bitrate_:J

.field private channelLayout_:I

.field private codec_:I

.field private groupID_:Ljava/lang/Object;

.field private multiChannel_:Z

.field private renderingMode_:I

.field private sampleRate_:J

.field private spatialized_:Z

.field private stableVariantID_:Ljava/lang/Object;

.field private tier_:I


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 5
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 6
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 7
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 9
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 11
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 8
    .line 9
    invoke-static {v1, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->q(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 20
    .line 21
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 31
    .line 32
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 42
    .line 43
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;J)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 53
    .line 54
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->j(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Z)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 86
    .line 87
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->i(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v0, v0, 0x800

    .line 126
    .line 127
    if-eqz v0, :cond_b

    .line 128
    .line 129
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    .line 130
    .line 131
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->m(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)I

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    or-int/2addr p0, v1

    .line 141
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->g(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 3

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    const-wide/16 v1, 0x0

    .line 8
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 9
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 10
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 14
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 15
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 17
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 18
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAudioChannelLayoutDescription()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getAudioChannelLayoutDescription()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x101

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearBitDepth()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearBitrate()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearChannelLayout()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearCodec()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearGroupID()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getGroupID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearMultiChannel()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSampleRate()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearSpatialized()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearStableVariantID()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getStableVariantID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x401

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAudioChannelLayoutDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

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

.method public getAudioChannelLayoutDescriptionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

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

.method public getBitDepth()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getBitrate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getChannelLayout()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 2
    .line 3
    return p0
.end method

.method public getCodec()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGroupID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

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

.method public getGroupIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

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

.method public getMultiChannel()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->Unknown:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getSampleRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSpatialized()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getStableVariantID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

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

.method public getStableVariantIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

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

.method public getTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public hasAudioChannelLayoutDescription()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasBitDepth()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasBitrate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasChannelLayout()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasCodec()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasGroupID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasMultiChannel()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasRenderingMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasSampleRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasSpatialized()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasStableVariantID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public hasTier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_AudioFormatProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasTier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getTier()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setTier(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitrate()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitrate()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setBitrate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSampleRate()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSampleRate()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setSampleRate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasBitDepth()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getBitDepth()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setBitDepth(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 19
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasCodec()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getCodec()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setCodec(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 21
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasSpatialized()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getSpatialized()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setSpatialized(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 23
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasMultiChannel()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getMultiChannel()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setMultiChannel(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 25
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasChannelLayout()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getChannelLayout()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setChannelLayout(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 27
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasAudioChannelLayoutDescription()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 28
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 30
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 31
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasGroupID()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 32
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasStableVariantID()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 36
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 37
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 39
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hasRenderingMode()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getRenderingMode()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setRenderingMode(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 41
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 42
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 43
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_3

    .line 44
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 45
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

    .line 46
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 47
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;

    move-result-object v2

    if-nez v2, :cond_1

    const/16 v2, 0xc

    .line 48
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 49
    :cond_1
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    .line 50
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 51
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 52
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 53
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 54
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 55
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 56
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 57
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 58
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 59
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 60
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 61
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 62
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 63
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 64
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 65
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 66
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 67
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 68
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 69
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 70
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 71
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 72
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;

    move-result-object v3

    if-nez v3, :cond_2

    .line 73
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 74
    :cond_2
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 75
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 76
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 78
    throw p1

    .line 79
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x8 -> :sswitch_c
        0x10 -> :sswitch_b
        0x18 -> :sswitch_a
        0x20 -> :sswitch_9
        0x28 -> :sswitch_8
        0x30 -> :sswitch_7
        0x38 -> :sswitch_6
        0x40 -> :sswitch_5
        0x4a -> :sswitch_4
        0x52 -> :sswitch_3
        0x5a -> :sswitch_2
        0x60 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAudioChannelLayoutDescription(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAudioChannelLayoutDescriptionBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->audioChannelLayoutDescription_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setBitDepth(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitDepth_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setBitrate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitrate_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setChannelLayout(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->channelLayout_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setCodec(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->codec_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setGroupID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setGroupIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->groupID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setMultiChannel(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->multiChannel_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRenderingMode(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit16 v0, v0, 0x800

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatRenderingMode;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->renderingMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setSampleRate(J)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->sampleRate_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSpatialized(Z)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->spatialized_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setStableVariantID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setStableVariantIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->stableVariantID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTier(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$AudioFormatTier;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->tier_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
