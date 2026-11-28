.class public final Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPathOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPathOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private containerIndex_:J

.field private itemIndex_:J


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 8
    .line 9
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->c(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;J)V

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
    and-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    .line 20
    .line 21
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->d(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;J)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->a(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    or-int/2addr p0, v1

    .line 31
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->b(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->build()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->build()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;-><init>(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearContainerIndex()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearItemIndex()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getContainerIndex()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemIndex()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hasContainerIndex()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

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

.method public hasItemIndex()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->hasContainerIndex()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->getContainerIndex()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setContainerIndex(J)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->hasItemIndex()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->getItemIndex()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setItemIndex(J)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 17
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_4

    .line 18
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0x8

    if-eq v1, v3, :cond_3

    const/16 v3, 0x10

    if-eq v1, v3, :cond_2

    .line 19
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

    .line 20
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    .line 21
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    goto :goto_0

    .line 22
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 23
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 24
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 26
    throw p1

    .line 27
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setContainerIndex(J)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->containerIndex_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setItemIndex(J)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->itemIndex_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    move-result-object p0

    return-object p0
.end method
