.class public final Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private collectionIdentifierSet_:Lcom/google/protobuf/h;

.field private firstTrackIdentifier_:Ljava/lang/Object;

.field private repeatMode_:I

.field private shuffleMode_:I

.field private trackIdentifiers_:Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 6
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 10
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 12
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;Lcom/google/protobuf/h;)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;I)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v0, v0, 0x10

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    .line 53
    .line 54
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;I)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    or-int/2addr p0, v1

    .line 64
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 9
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearCollectionIdentifierSet()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getCollectionIdentifierSet()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearFirstTrackIdentifier()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getFirstTrackIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearRepeatMode()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearShuffleMode()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearTrackIdentifiers()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getTrackIdentifiers()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getCollectionIdentifierSet()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFirstTrackIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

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

.method public getFirstTrackIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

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

.method public getTrackIdentifiers()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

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

.method public getTrackIdentifiersBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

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

.method public hasCollectionIdentifierSet()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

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

.method public hasFirstTrackIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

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

.method public hasRepeatMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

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

.method public hasShuffleMode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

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

.method public hasTrackIdentifiers()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->hasFirstTrackIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->hasTrackIdentifiers()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->hasCollectionIdentifierSet()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getCollectionIdentifierSet()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setCollectionIdentifierSet(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->hasShuffleMode()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->hasRepeatMode()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 27
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_9

    .line 28
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_8

    const/16 v3, 0x12

    if-eq v1, v3, :cond_7

    const/16 v3, 0x1a

    const/4 v4, 0x4

    if-eq v1, v3, :cond_6

    const/16 v3, 0x20

    if-eq v1, v3, :cond_4

    const/16 v3, 0x28

    if-eq v1, v3, :cond_2

    .line 29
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

    .line 30
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 31
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_3

    const/4 v2, 0x5

    .line 32
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 33
    :cond_3
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    .line 34
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 35
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 36
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    move-result-object v2

    if-nez v2, :cond_5

    .line 37
    invoke-virtual {p0, v4, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 38
    :cond_5
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 39
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 40
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 41
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 42
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 43
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 44
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 45
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 46
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 48
    throw p1

    .line 49
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setCollectionIdentifierSet(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->collectionIdentifierSet_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setFirstTrackIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setFirstTrackIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->firstTrackIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x10

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->repeatMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x8

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->shuffleMode_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setTrackIdentifiers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTrackIdentifiersBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->trackIdentifiers_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
