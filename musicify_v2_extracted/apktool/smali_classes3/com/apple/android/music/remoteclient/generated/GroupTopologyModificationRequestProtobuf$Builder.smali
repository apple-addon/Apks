.class public final Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private detailsBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

.field private fadeAudio_:Z

.field private muteUntilFinished_:Z

.field private outputDeviceUIDs_:Lcom/google/protobuf/Q;

.field private password_:Ljava/lang/Object;

.field private shouldNotPauseIfLastDeviceRemoved_:Z

.field private suppressErrorDialog_:Z

.field private type_:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 5
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 6
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 10
    sget-object p1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 11
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 19
    .line 20
    :goto_0
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v1, 0x0

    .line 26
    :goto_1
    and-int/lit8 v2, v0, 0x2

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;I)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x4

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x8

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x10

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x20

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v0, v0, 0x80

    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    .line 86
    .line 87
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Z)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x40

    .line 91
    .line 92
    :cond_7
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    or-int/2addr p0, v1

    .line 97
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;I)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 14
    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, -0x5

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;Lcom/google/protobuf/Q;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private ensureOutputDeviceUIDsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/google/protobuf/P;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x4

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getDetailsFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDetailsFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllOutputDeviceUIDs(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public addOutputDeviceUIDs(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public addOutputDeviceUIDsBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 3

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 8
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    if-eqz v2, :cond_0

    .line 9
    iput-object v1, v2, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 11
    :cond_0
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 12
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 15
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 16
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearDetails()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearFadeAudio()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearMuteUntilFinished()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOutputDeviceUIDs()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, -0x5

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearPassword()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getPassword()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x11

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearShouldNotPauseIfLastDeviceRemoved()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSuppressErrorDialog()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getDetailsBuilder()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDetailsFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getDetailsOrBuilder()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getFadeAudio()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getMuteUntilFinished()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getOutputDeviceUIDs(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public getOutputDeviceUIDsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public getOutputDeviceUIDsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public getOutputDeviceUIDsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getOutputDeviceUIDsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getOutputDeviceUIDsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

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

.method public getPasswordBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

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

.method public getShouldNotPauseIfLastDeviceRemoved()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSuppressErrorDialog()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->Unknown:Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public hasDetails()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasFadeAudio()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasMuteUntilFinished()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasPassword()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasShouldNotPauseIfLastDeviceRemoved()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasSuppressErrorDialog()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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

.method public hasType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRRequestDetailsProto;->internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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

.method public mergeDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDetailsBuilder()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x1

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasDetails()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getDetails()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasType()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getType()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setType(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 15
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    .line 16
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 17
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    .line 18
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x5

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 19
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 21
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 22
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasFadeAudio()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getFadeAudio()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setFadeAudio(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 24
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasPassword()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 25
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 26
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 27
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 28
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasSuppressErrorDialog()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getSuppressErrorDialog()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setSuppressErrorDialog(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 30
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasShouldNotPauseIfLastDeviceRemoved()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getShouldNotPauseIfLastDeviceRemoved()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setShouldNotPauseIfLastDeviceRemoved(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 32
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->hasMuteUntilFinished()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getMuteUntilFinished()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setMuteUntilFinished(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 34
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    .line 35
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 6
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

    const/16 v3, 0x10

    if-eq v1, v3, :cond_8

    const/16 v4, 0x1a

    if-eq v1, v4, :cond_7

    const/16 v4, 0x20

    if-eq v1, v4, :cond_6

    const/16 v5, 0x2a

    if-eq v1, v5, :cond_5

    const/16 v3, 0x30

    if-eq v1, v3, :cond_4

    const/16 v3, 0x38

    const/16 v4, 0x40

    if-eq v1, v3, :cond_3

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

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 39
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    .line 40
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/lit16 v1, v1, 0x80

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 41
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 42
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 43
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 44
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 45
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 46
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 47
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 48
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 49
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 50
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 51
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto/16 :goto_0

    .line 52
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 53
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;

    move-result-object v2

    const/4 v3, 0x2

    if-nez v2, :cond_9

    .line 54
    invoke-virtual {p0, v3, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 55
    :cond_9
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 56
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 57
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->getDetailsFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 58
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 59
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 60
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 62
    throw p1

    .line 63
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setDetails(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->detailsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->details_:Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setFadeAudio(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->fadeAudio_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setMuteUntilFinished(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->muteUntilFinished_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setOutputDeviceUIDs(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->ensureOutputDeviceUIDsIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->outputDeviceUIDs_:Lcom/google/protobuf/Q;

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

.method public setPassword(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setPasswordBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->password_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x10

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setShouldNotPauseIfLastDeviceRemoved(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->shouldNotPauseIfLastDeviceRemoved_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSuppressErrorDialog(Z)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->suppressErrorDialog_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setType(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x2

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->type_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
