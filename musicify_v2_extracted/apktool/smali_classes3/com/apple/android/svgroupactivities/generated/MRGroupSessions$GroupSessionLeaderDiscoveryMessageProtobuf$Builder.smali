.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private signature_:Lcom/google/protobuf/h;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 5
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 7
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 8
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->q()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->access$800()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    .locals 3

    .line 3
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;-><init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    invoke-static {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;Lcom/google/protobuf/h;)V

    .line 6
    invoke-static {v0, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;I)V

    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 1

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 6
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 7
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearSignature()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->getSignature()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->q()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getSignature()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasSignature()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->r()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->hasSignature()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->getSignature()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setSignature(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 13
    :cond_1
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->access$900(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;)Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 15
    :try_start_0
    sget-object v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/s0;->parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    :cond_0
    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 17
    :try_start_1
    iget-object p2, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 18
    check-cast p2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    :try_start_2
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    move-object v0, p2

    :goto_0
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    .line 21
    :cond_1
    throw p1
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setSignature(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->signature_:Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionLeaderDiscoveryMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
