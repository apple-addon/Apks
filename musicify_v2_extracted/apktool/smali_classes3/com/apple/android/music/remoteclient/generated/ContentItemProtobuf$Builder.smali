.class public final Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private ancestorIdentifier_:Ljava/lang/Object;

.field private artworkDataHeight_:I

.field private artworkDataWidth_:I

.field private artworkData_:Lcom/google/protobuf/h;

.field private associatedParticipantIdentifier_:Ljava/lang/Object;

.field private availableArtworkFormats_:Lcom/google/protobuf/Q;

.field private availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private availableLanguageOptions_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

.field private bitField0_:I

.field private currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private currentLanguageOptions_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private dataArtworksBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private dataArtworks_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private identifier_:Ljava/lang/Object;

.field private info_:Ljava/lang/Object;

.field private lyricsBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

.field private metadataBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

.field private parentIdentifier_:Ljava/lang/Object;

.field private queueIdentifier_:Ljava/lang/Object;

.field private remoteArtworksBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private remoteArtworks_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private requestIdentifier_:Ljava/lang/Object;

.field private sectionsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private sections_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 7
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 15
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 17
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 18
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 20
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 21
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 22
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 24
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 32
    sget-object p1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 36
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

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
    if-eqz v2, :cond_2

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 31
    .line 32
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->D(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x4

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Lcom/google/protobuf/h;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x4

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x8

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x8

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x40

    .line 60
    .line 61
    if-eqz v2, :cond_6

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 64
    .line 65
    if-nez v2, :cond_5

    .line 66
    .line 67
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 75
    .line 76
    :goto_2
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x10

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x100

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->E(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x20

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x200

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    or-int/lit8 v1, v1, 0x40

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x400

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->F(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x80

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x800

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->H(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x100

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x1000

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 130
    .line 131
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->r(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x200

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x2000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 141
    .line 142
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->q(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x400

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v0, v0, 0x4000

    .line 148
    .line 149
    if-eqz v0, :cond_d

    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x800

    .line 157
    .line 158
    :cond_d
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)I

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    or-int/2addr p0, v1

    .line 163
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->x(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x10

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    and-int/lit8 v0, v0, -0x11

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 39
    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 43
    .line 44
    and-int/lit8 v0, v0, 0x20

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 55
    .line 56
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 57
    .line 58
    and-int/lit8 v0, v0, -0x21

    .line 59
    .line 60
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 61
    .line 62
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 76
    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 80
    .line 81
    and-int/lit16 v0, v0, 0x80

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 86
    .line 87
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 92
    .line 93
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 94
    .line 95
    and-int/lit16 v0, v0, -0x81

    .line 96
    .line 97
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 98
    .line 99
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 100
    .line 101
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->I(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->I(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 110
    .line 111
    .line 112
    :goto_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 113
    .line 114
    const v1, 0x8000

    .line 115
    .line 116
    .line 117
    and-int/2addr v0, v1

    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 121
    .line 122
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 127
    .line 128
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 129
    .line 130
    const v1, -0x8001

    .line 131
    .line 132
    .line 133
    and-int/2addr v0, v1

    .line 134
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 135
    .line 136
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 137
    .line 138
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Lcom/google/protobuf/Q;)V

    .line 139
    .line 140
    .line 141
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 142
    .line 143
    const/high16 v1, 0x10000

    .line 144
    .line 145
    and-int/2addr v0, v1

    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 149
    .line 150
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 155
    .line 156
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 157
    .line 158
    const v1, -0x10001

    .line 159
    .line 160
    .line 161
    and-int/2addr v0, v1

    .line 162
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 163
    .line 164
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 165
    .line 166
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Lcom/google/protobuf/Q;)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 170
    .line 171
    if-nez v0, :cond_9

    .line 172
    .line 173
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 174
    .line 175
    const/high16 v1, 0x20000

    .line 176
    .line 177
    and-int/2addr v0, v1

    .line 178
    if-eqz v0, :cond_8

    .line 179
    .line 180
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 181
    .line 182
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 187
    .line 188
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 189
    .line 190
    const v1, -0x20001

    .line 191
    .line 192
    .line 193
    and-int/2addr v0, v1

    .line 194
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 195
    .line 196
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 197
    .line 198
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_9
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 207
    .line 208
    .line 209
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 210
    .line 211
    if-nez v0, :cond_b

    .line 212
    .line 213
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 214
    .line 215
    const/high16 v1, 0x40000

    .line 216
    .line 217
    and-int/2addr v0, v1

    .line 218
    if-eqz v0, :cond_a

    .line 219
    .line 220
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 221
    .line 222
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 227
    .line 228
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 229
    .line 230
    const v1, -0x40001

    .line 231
    .line 232
    .line 233
    and-int/2addr v0, v1

    .line 234
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 235
    .line 236
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 237
    .line 238
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->G(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :cond_b
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->G(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Ljava/util/List;)V

    .line 247
    .line 248
    .line 249
    return-void
.end method

.method private ensureAvailableArtworkFormatsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/google/protobuf/P;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 17
    .line 18
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 19
    .line 20
    or-int/2addr v0, v1

    .line 21
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private ensureAvailableLanguageOptionsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x10

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureAvailableRemoteArtworkFormatsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x10000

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureCurrentLanguageOptionsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x20

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureDataArtworksIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x20000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureRemoteArtworksIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v1, 0x40000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureSectionsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x80

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x10

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x20

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const/high16 v3, 0x20000

    .line 12
    .line 13
    and-int/2addr v2, v3

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 36
    .line 37
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getLyricsFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getLyrics()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getMetadataFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const/high16 v3, 0x40000

    .line 12
    .line 13
    and-int/2addr v2, v3

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 36
    .line 37
    return-object p0
.end method

.method private getSectionsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x80

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getMetadataFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getLyricsFieldBuilder()Lcom/google/protobuf/C0;

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllAvailableArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addAllAvailableLanguageOptions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllAvailableRemoteArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addAllCurrentLanguageOptions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllDataArtworks(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllRemoteArtworks(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllSections(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAvailableArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addAvailableArtworkFormatsBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addAvailableLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAvailableLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAvailableLanguageOptions(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAvailableLanguageOptions(Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAvailableLanguageOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    return-object p0
.end method

.method public addAvailableLanguageOptionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    return-object p0
.end method

.method public addAvailableRemoteArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addAvailableRemoteArtworkFormatsBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public addCurrentLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addCurrentLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addCurrentLanguageOptions(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addCurrentLanguageOptions(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addCurrentLanguageOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    return-object p0
.end method

.method public addCurrentLanguageOptionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    return-object p0
.end method

.method public addDataArtworks(ILcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addDataArtworks(ILcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addDataArtworks(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addDataArtworks(Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addDataArtworksBuilder()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    return-object p0
.end method

.method public addDataArtworksBuilder(I)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    return-object p0
.end method

.method public addRemoteArtworks(ILcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addRemoteArtworks(ILcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addRemoteArtworks(Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addRemoteArtworks(Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addRemoteArtworksBuilder()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;

    return-object p0
.end method

.method public addRemoteArtworksBuilder(I)Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;

    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public addSections(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSections(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSections(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSections(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSectionsBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public addSectionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 5

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    const/4 v2, 0x0

    .line 8
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 9
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_0

    .line 10
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 11
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 12
    :cond_0
    sget-object v3, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 14
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v3, :cond_1

    .line 15
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    goto :goto_0

    .line 16
    :cond_1
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 17
    invoke-virtual {v3}, Lcom/google/protobuf/z0;->h()V

    .line 18
    :goto_0
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v3, v3, -0x11

    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 19
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v3, :cond_2

    .line 20
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    goto :goto_1

    .line 21
    :cond_2
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 22
    invoke-virtual {v3}, Lcom/google/protobuf/z0;->h()V

    .line 23
    :goto_1
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v3, v3, -0x21

    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 24
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 25
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_3

    .line 26
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 27
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 28
    :cond_3
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v3, :cond_4

    .line 29
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    goto :goto_2

    .line 30
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 31
    invoke-virtual {v3}, Lcom/google/protobuf/z0;->h()V

    .line 32
    :goto_2
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit16 v4, v3, -0x81

    iput v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 33
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 34
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 35
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 37
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 38
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 39
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 40
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    const v0, -0x18081

    and-int/2addr v0, v3

    .line 42
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 43
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_5

    .line 44
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    goto :goto_3

    .line 45
    :cond_5
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 46
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 47
    :goto_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    const v1, -0x20001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 48
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_6

    .line 49
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    goto :goto_4

    .line 50
    :cond_6
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 51
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 52
    :goto_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    const v1, -0x40001

    and-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAncestorIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAncestorIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtworkData()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getArtworkData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtworkDataHeight()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearArtworkDataWidth()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearAssociatedParticipantIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAvailableArtworkFormats()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x8001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearAvailableLanguageOptions()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x11

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearAvailableRemoteArtworkFormats()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const v1, -0x10001

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearCurrentLanguageOptions()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x21

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearDataArtworks()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const v1, -0x20001

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, v1

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearInfo()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getInfo()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLyrics()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearParentIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getParentIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x101

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearQueueIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x401

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRemoteArtworks()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const v1, -0x40001

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, v1

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public clearRequestIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getRequestIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x801

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSections()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit16 v0, v0, -0x81

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAncestorIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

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

.method public getAncestorIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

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

.method public getArtworkData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkDataHeight()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkDataWidth()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 2
    .line 3
    return p0
.end method

.method public getAssociatedParticipantIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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

.method public getAssociatedParticipantIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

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

.method public getAvailableArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getAvailableArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getAvailableLanguageOptions(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getAvailableLanguageOptionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getAvailableLanguageOptionsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getAvailableLanguageOptionsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getAvailableLanguageOptionsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getAvailableLanguageOptionsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getAvailableLanguageOptionsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getAvailableRemoteArtworkFormats(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableRemoteArtworkFormatsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableRemoteArtworkFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public getAvailableRemoteArtworkFormatsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getAvailableRemoteArtworkFormatsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getCurrentLanguageOptions(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getCurrentLanguageOptionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getCurrentLanguageOptionsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getCurrentLanguageOptionsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getCurrentLanguageOptionsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getCurrentLanguageOptionsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getCurrentLanguageOptionsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getDataArtworks(I)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getDataArtworksBuilder(I)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getDataArtworksBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getDataArtworksCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getDataArtworksList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getDataArtworksOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getDataArtworksOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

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

.method public getIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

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

.method public getInfo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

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

.method public getInfoBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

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

.method public getLyrics()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLyricsBuilder()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getLyricsFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLyricsOrBuilder()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getMetadataBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getMetadataFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getMetadataOrBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getParentIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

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

.method public getParentIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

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

.method public getQueueIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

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

.method public getQueueIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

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

.method public getRemoteArtworks(I)Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getRemoteArtworksBuilder(I)Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getRemoteArtworksBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getRemoteArtworksCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getRemoteArtworksList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getRemoteArtworksOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getRemoteArtworksOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getRequestIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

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

.method public getRequestIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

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

.method public getSections(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getSectionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getSectionsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getSectionsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getSectionsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getSectionsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSectionsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public hasAncestorIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasArtworkData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasArtworkDataHeight()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasArtworkDataWidth()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasAssociatedParticipantIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasInfo()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasLyrics()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasMetadata()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasParentIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasQueueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public hasRequestIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 3

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasMetadata()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 17
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasArtworkData()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getArtworkData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setArtworkData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 19
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasInfo()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 20
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    .line 24
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    .line 25
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 28
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 29
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 30
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_2

    .line 31
    :cond_6
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    .line 32
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 33
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 34
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 36
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 38
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 39
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 40
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$100()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 41
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getAvailableLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_1

    :cond_7
    move-object v0, v1

    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_2

    .line 42
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 43
    :cond_9
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_b

    .line 44
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_e

    .line 45
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 46
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 47
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_3

    .line 48
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 49
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 50
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_5

    .line 51
    :cond_b
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_e

    .line 52
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 53
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 54
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 55
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 56
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 57
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 58
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 59
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x21

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 60
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$200()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 61
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getCurrentLanguageOptionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_4

    :cond_c
    move-object v0, v1

    :goto_4
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_5

    .line 62
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 63
    :cond_e
    :goto_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasLyrics()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getLyrics()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeLyrics(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 65
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_11

    .line 66
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    .line 67
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 68
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 69
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_6

    .line 70
    :cond_10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 71
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 72
    :goto_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_8

    .line 73
    :cond_11
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    .line 74
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 75
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 76
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 77
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 78
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 79
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 80
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 81
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 82
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$300()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 83
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getSectionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_7

    :cond_12
    move-object v0, v1

    :goto_7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_8

    .line 84
    :cond_13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 85
    :cond_14
    :goto_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasParentIdentifier()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 86
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 87
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 88
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 89
    :cond_15
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasAncestorIdentifier()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 90
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 91
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 92
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 93
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasQueueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 94
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 95
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x400

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 96
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 97
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasRequestIdentifier()Z

    move-result v0

    if-eqz v0, :cond_18

    .line 98
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 99
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x800

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 100
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 101
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasArtworkDataWidth()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getArtworkDataWidth()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setArtworkDataWidth(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 103
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasArtworkDataHeight()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getArtworkDataHeight()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setArtworkDataHeight(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 105
    :cond_1a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasAssociatedParticipantIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 106
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 107
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 108
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 109
    :cond_1b
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1d

    .line 110
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 111
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    .line 112
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    const v2, -0x8001

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_9

    .line 113
    :cond_1c
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 114
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 115
    :goto_9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 116
    :cond_1d
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1f

    .line 117
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 118
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    .line 119
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    const v2, -0x10001

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_a

    .line 120
    :cond_1e
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 121
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 122
    :goto_a
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 123
    :cond_1f
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    const v2, -0x20001

    if-nez v0, :cond_21

    .line 124
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    .line 125
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_20

    .line 126
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 127
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_b

    .line 128
    :cond_20
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 129
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 130
    :goto_b
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_d

    .line 131
    :cond_21
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_24

    .line 132
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 133
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 134
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_23

    .line 135
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 136
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 137
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 138
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 139
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 140
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$400()Z

    move-result v0

    if-eqz v0, :cond_22

    .line 141
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getDataArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_c

    :cond_22
    move-object v0, v1

    :goto_c
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    goto :goto_d

    .line 142
    :cond_23
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 143
    :cond_24
    :goto_d
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    const v2, -0x40001

    if-nez v0, :cond_26

    .line 144
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_29

    .line 145
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_25

    .line 146
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 147
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_e

    .line 148
    :cond_25
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 149
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 150
    :goto_e
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_f

    .line 151
    :cond_26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_29

    .line 152
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 153
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 154
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_28

    .line 155
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 156
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 157
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 158
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 159
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    and-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 160
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->access$500()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 161
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getRemoteArtworksFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v1

    :cond_27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    goto :goto_f

    .line 162
    :cond_28
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 163
    :cond_29
    :goto_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 164
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 165
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 166
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    sparse-switch v1, :sswitch_data_0

    .line 167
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

    .line 168
    :sswitch_1
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 169
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    .line 170
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_1

    .line 171
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 172
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 173
    :cond_1
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto :goto_0

    .line 174
    :sswitch_2
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 175
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    .line 176
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_2

    .line 177
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 178
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 179
    :cond_2
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto :goto_0

    .line 180
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 181
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 182
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 183
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 184
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 185
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 186
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 187
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x4000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 188
    :sswitch_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 189
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x2000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 190
    :sswitch_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 191
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x1000

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 192
    :sswitch_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 193
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x800

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 194
    :sswitch_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 195
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x400

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 196
    :sswitch_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 197
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x200

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 198
    :sswitch_b
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 199
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x100

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 200
    :sswitch_c
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 201
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 202
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_3

    .line 203
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 204
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 205
    :cond_3
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 206
    :sswitch_d
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getLyricsFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 207
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 208
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 209
    :sswitch_e
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 210
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 211
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_4

    .line 212
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 213
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 214
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 215
    :sswitch_f
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 216
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    .line 217
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_5

    .line 218
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 219
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 220
    :cond_5
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 221
    :sswitch_10
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 222
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 223
    :sswitch_11
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 224
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 225
    :sswitch_12
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getMetadataFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 226
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 227
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 228
    :sswitch_13
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 229
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 230
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 231
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 232
    throw p1

    .line 233
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_13
        0x12 -> :sswitch_12
        0x1a -> :sswitch_11
        0x22 -> :sswitch_10
        0x2a -> :sswitch_f
        0x32 -> :sswitch_e
        0x3a -> :sswitch_d
        0x42 -> :sswitch_c
        0x4a -> :sswitch_b
        0x52 -> :sswitch_a
        0x5a -> :sswitch_9
        0x62 -> :sswitch_8
        0x68 -> :sswitch_7
        0x70 -> :sswitch_6
        0x7a -> :sswitch_5
        0x82 -> :sswitch_4
        0x8a -> :sswitch_3
        0x92 -> :sswitch_2
        0x9a -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeLyrics(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x40

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getLyricsBuilder()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x40

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->getMetadataBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x2

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeAvailableLanguageOptions(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public removeCurrentLanguageOptions(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public removeDataArtworks(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public removeRemoteArtworks(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public removeSections(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setAncestorIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAncestorIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ancestorIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkDataHeight(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataHeight_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setArtworkDataWidth(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->artworkDataWidth_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setAssociatedParticipantIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAssociatedParticipantIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->associatedParticipantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAvailableArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public setAvailableLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAvailableLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionGroupProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableLanguageOptionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAvailableRemoteArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureAvailableRemoteArtworkFormatsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->availableRemoteArtworkFormats_:Lcom/google/protobuf/Q;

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

.method public setCurrentLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setCurrentLanguageOptions(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureCurrentLanguageOptionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->currentLanguageOptions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setDataArtworks(ILcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setDataArtworks(ILcom/apple/android/music/remoteclient/generated/DataArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureDataArtworksIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->dataArtworks_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setInfo(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setInfoBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->info_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLyrics(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setLyrics(Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyricsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->lyrics_:Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x40

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setMetadata(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadataBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->metadata_:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setParentIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setParentIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->parentIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setQueueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setQueueIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x400

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRemoteArtworks(ILcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setRemoteArtworks(ILcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworksBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureRemoteArtworksIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->remoteArtworks_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRequestIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x800

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRequestIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->requestIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x800

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSections(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setSections(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sectionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->ensureSectionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->sections_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
