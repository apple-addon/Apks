.class public final Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private artworkUpdates_:Z

.field private bitField0_:I

.field private keyboardUpdates_:Z

.field private nowPlayingUpdates_:Z

.field private outputDeviceUpdates_:Z

.field private subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private subscribedPlayerPaths_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private systemEndpointUpdates_:Z

.field private volumeUpdates_:Z


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 6
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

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
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v0, v0, 0x20

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 64
    .line 65
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Z)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    or-int/2addr p0, v1

    .line 75
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;I)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x40

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    and-int/lit8 v0, v0, -0x41

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private ensureSubscribedPlayerPathsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x40

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRClientUpdatesConfigurationProto;->internal_static_ClientUpdatesConfigurationProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x40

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method


# virtual methods
.method public addAllSubscribedPlayerPaths(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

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

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public addSubscribedPlayerPaths(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSubscribedPlayerPaths(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSubscribedPlayerPaths(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSubscribedPlayerPaths(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addSubscribedPlayerPathsBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    return-object p0
.end method

.method public addSubscribedPlayerPathsBuilder(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 16
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 17
    :goto_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x41

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearArtworkUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearKeyboardUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearNowPlayingUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOutputDeviceUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSubscribedPlayerPaths()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x41

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public clearSystemEndpointUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearVolumeUpdates()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getArtworkUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRClientUpdatesConfigurationProto;->internal_static_ClientUpdatesConfigurationProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getKeyboardUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getOutputDeviceUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSubscribedPlayerPaths(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getSubscribedPlayerPathsBuilder(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getSubscribedPlayerPathsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getSubscribedPlayerPathsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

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

.method public getSubscribedPlayerPathsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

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

.method public getSubscribedPlayerPathsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getSubscribedPlayerPathsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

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

.method public getSystemEndpointUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getVolumeUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasArtworkUpdates()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public hasKeyboardUpdates()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public hasNowPlayingUpdates()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public hasOutputDeviceUpdates()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public hasSystemEndpointUpdates()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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

.method public hasVolumeUpdates()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRClientUpdatesConfigurationProto;->internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasNowPlayingUpdates()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getNowPlayingUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setNowPlayingUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasArtworkUpdates()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getArtworkUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setArtworkUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasVolumeUpdates()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getVolumeUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setVolumeUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasKeyboardUpdates()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getKeyboardUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setKeyboardUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 19
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasOutputDeviceUpdates()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getOutputDeviceUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setOutputDeviceUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 21
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->hasSystemEndpointUpdates()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getSystemEndpointUpdates()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setSystemEndpointUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 23
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_8

    .line 24
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    .line 25
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x41

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 28
    :cond_7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 29
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 30
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_1

    .line 31
    :cond_8
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_b

    .line 32
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 33
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 34
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    const/4 v1, 0x0

    .line 36
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 38
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    .line 39
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x41

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 40
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->access$000()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 41
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->getSubscribedPlayerPathsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v1

    :cond_9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_1

    .line 42
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 43
    :cond_b
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 44
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 45
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_a

    .line 46
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0x8

    if-eq v1, v3, :cond_9

    const/16 v4, 0x10

    if-eq v1, v4, :cond_8

    const/16 v5, 0x18

    if-eq v1, v5, :cond_7

    const/16 v5, 0x20

    if-eq v1, v5, :cond_6

    const/16 v3, 0x28

    if-eq v1, v3, :cond_5

    const/16 v3, 0x30

    if-eq v1, v3, :cond_4

    const/16 v3, 0x3a

    if-eq v1, v3, :cond_2

    .line 47
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    .line 48
    :cond_2
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 49
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 50
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_3

    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 53
    :cond_3
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto :goto_0

    .line 54
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 55
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v5

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 56
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 57
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 58
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 59
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 60
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 61
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 62
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 63
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 64
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 65
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 66
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 68
    throw p1

    .line 69
    :cond_a
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeSubscribedPlayerPaths(I)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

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

.method public setArtworkUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->artworkUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setKeyboardUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->keyboardUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setNowPlayingUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->nowPlayingUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setOutputDeviceUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->outputDeviceUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setSubscribedPlayerPaths(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setSubscribedPlayerPaths(ILcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPathsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->ensureSubscribedPlayerPathsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->subscribedPlayerPaths_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setSystemEndpointUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->systemEndpointUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setVolumeUpdates(Z)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->volumeUpdates_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
