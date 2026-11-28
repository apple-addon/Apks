.class public final Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private audioSessionID_:I

.field private audioSessionType_:I

.field private bitField0_:I

.field private displayName_:Ljava/lang/Object;

.field private iconURL_:Ljava/lang/Object;

.field private identifier_:Ljava/lang/Object;

.field private mxSessionID_:Lcom/google/protobuf/K$i;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->access$100()Lcom/google/protobuf/K$i;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 9
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 10
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 13
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->access$100()Lcom/google/protobuf/K$i;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;Ljava/lang/Object;)V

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
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;Ljava/lang/Object;)V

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
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;I)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x10

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;I)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v0, v0, 0x20

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    or-int/2addr p0, v1

    .line 64
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x8

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 8
    .line 9
    check-cast v1, Lcom/google/protobuf/d;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput-boolean v2, v1, Lcom/google/protobuf/d;->a:Z

    .line 13
    .line 14
    and-int/lit8 v0, v0, -0x9

    .line 15
    .line 16
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 19
    .line 20
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;Lcom/google/protobuf/K$i;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private ensureMxSessionIDIsMutable()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->access$200(Lcom/google/protobuf/K$i;)Lcom/google/protobuf/K$i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x8

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addAllMxSessionID(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/lang/Long;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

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

.method public addMxSessionID(J)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/T;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/T;->e(J)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 3

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->access$000()Lcom/google/protobuf/K$i;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 12
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearAudioSessionID()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearDisplayName()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDisplayName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIconURL()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getIconURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearIdentifier()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearMxSessionID()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->access$300()Lcom/google/protobuf/K$i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    and-int/lit8 v0, v0, -0x9

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getAudioSessionID()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 2
    .line 3
    return p0
.end method

.method public getAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;->Default:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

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

.method public getDisplayNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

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

.method public getIconURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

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

.method public getIconURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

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

.method public getIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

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

.method public getMxSessionID(I)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 2
    .line 3
    check-cast p0, Lcom/google/protobuf/T;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/T;->g(I)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public getMxSessionIDCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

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

.method public getMxSessionIDList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 8
    .line 9
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 15
    .line 16
    return-object p0
.end method

.method public hasAudioSessionID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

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

.method public hasAudioSessionType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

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

.method public hasDisplayName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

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

.method public hasIconURL()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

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

.method public hasIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRNowPlayingPlayerPathProto;->internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->hasIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->hasDisplayName()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->hasAudioSessionType()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getAudioSessionType()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setAudioSessionType(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 21
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Lcom/google/protobuf/K$i;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    .line 22
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 23
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Lcom/google/protobuf/K$i;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 24
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x9

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 25
    :cond_4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 26
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Lcom/google/protobuf/K$i;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 27
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 28
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->hasAudioSessionID()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getAudioSessionID()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setAudioSessionID(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 30
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->hasIconURL()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 31
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 32
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 33
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 34
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    .line 35
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_b

    .line 37
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_a

    const/16 v3, 0x12

    if-eq v1, v3, :cond_9

    const/16 v3, 0x20

    if-eq v1, v3, :cond_7

    const/16 v4, 0x28

    if-eq v1, v4, :cond_6

    const/16 v4, 0x2a

    if-eq v1, v4, :cond_4

    const/16 v4, 0x30

    if-eq v1, v4, :cond_3

    const/16 v4, 0x3a

    if-eq v1, v4, :cond_2

    .line 38
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catch_0
    move-exception p1

    goto/16 :goto_2

    .line 39
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 40
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 41
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->G()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 42
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 43
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    move-result v1

    .line 44
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    move-result v1

    .line 45
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 46
    :goto_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    move-result v2

    if-lez v2, :cond_5

    .line 47
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v3

    check-cast v2, Lcom/google/protobuf/T;

    invoke-virtual {v2, v3, v4}, Lcom/google/protobuf/T;->e(J)V

    goto :goto_1

    .line 48
    :cond_5
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    goto :goto_0

    .line 49
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->u()J

    move-result-wide v1

    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 51
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    check-cast v3, Lcom/google/protobuf/T;

    invoke-virtual {v3, v1, v2}, Lcom/google/protobuf/T;->e(J)V

    goto :goto_0

    .line 52
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 53
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;

    move-result-object v2

    const/4 v3, 0x4

    if-nez v2, :cond_8

    .line 54
    invoke-virtual {p0, v3, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 55
    :cond_8
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 56
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 57
    :cond_9
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 58
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 59
    :cond_a
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 60
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 61
    :goto_2
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 63
    throw p1

    .line 64
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setAudioSessionID(I)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionID_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setAudioSessionType(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x4

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->audioSessionType_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setDisplayName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDisplayNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIconURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIconURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->iconURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setMxSessionID(IJ)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->ensureMxSessionIDIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->mxSessionID_:Lcom/google/protobuf/K$i;

    .line 5
    .line 6
    check-cast v0, Lcom/google/protobuf/T;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/google/protobuf/d;->d()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/google/protobuf/T;->f(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lcom/google/protobuf/T;->b:[J

    .line 15
    .line 16
    aget-wide v1, v0, p1

    .line 17
    .line 18
    aput-wide p2, v0, p1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
