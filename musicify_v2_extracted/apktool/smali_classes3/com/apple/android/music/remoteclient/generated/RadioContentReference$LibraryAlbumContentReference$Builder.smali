.class public final Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReferenceOrBuilder;"
    }
.end annotation


# instance fields
.field private albumName_:Ljava/lang/Object;

.field private bitField0_:I

.field private playbackAuthorizationToken_:Ljava/lang/Object;

.field private representativeItemCloudID_:J

.field private storeAdamID_:J


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 7
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->d(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;Ljava/lang/Object;)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 20
    .line 21
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->g(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;J)V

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
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 31
    .line 32
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->h(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;J)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v0, v0, 0x8

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->f(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->b(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    or-int/2addr p0, v1

    .line 53
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->e(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;-><init>(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 3

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 7
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    .line 8
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 9
    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAlbumName()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getAlbumName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPlaybackAuthorizationToken()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getPlaybackAuthorizationToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRepresentativeItemCloudID()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearStoreAdamID()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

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

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackAuthorizationToken()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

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

.method public getRepresentativeItemCloudID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStoreAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hasAlbumName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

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

.method public hasPlaybackAuthorizationToken()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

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

.method public hasRepresentativeItemCloudID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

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

.method public hasStoreAdamID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->hasAlbumName()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->a(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->hasRepresentativeItemCloudID()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getRepresentativeItemCloudID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setRepresentativeItemCloudID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 17
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->hasStoreAdamID()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getStoreAdamID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setStoreAdamID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 19
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->hasPlaybackAuthorizationToken()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 20
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->c(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 21
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    .line 24
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 26
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_5

    const/16 v3, 0x10

    if-eq v1, v3, :cond_4

    const/16 v3, 0x18

    if-eq v1, v3, :cond_3

    const/16 v3, 0x22

    if-eq v1, v3, :cond_2

    .line 27
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    .line 28
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 29
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 30
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 31
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 32
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 33
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    goto :goto_0

    .line 34
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 35
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 36
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 38
    throw p1

    .line 39
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAlbumName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setPlaybackAuthorizationToken(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPlaybackAuthorizationTokenBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->playbackAuthorizationToken_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRepresentativeItemCloudID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->representativeItemCloudID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setStoreAdamID(J)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->storeAdamID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;

    move-result-object p0

    return-object p0
.end method
