.class public final Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfoOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;",
        ">;",
        "Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfoOrBuilder;"
    }
.end annotation


# instance fields
.field private handle_:Ljava/lang/Object;

.field private publicKey_:Lcom/google/protobuf/h;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 8
    sget-object p1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 9
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 10
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->a()Lcom/google/protobuf/q$b;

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->access$000()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->build()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->build()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    invoke-direct {v0, p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;-><init>(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;)V

    .line 4
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    invoke-static {v0, v1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->c(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;Lcom/google/protobuf/h;)V

    .line 5
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    invoke-static {v0, v1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->b(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;Ljava/lang/Object;)V

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 6
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 7
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearHandle()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getHandle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearPublicKey()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->a()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getHandle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_0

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
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    return-object v0
.end method

.method public getHandleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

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

.method public getPublicKey()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass;->b()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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

.method public mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    move-result-object v0

    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    if-eq v0, v1, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getPublicKey()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setPublicKey(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->getHandle()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 14
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->a(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    :cond_2
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->access$100(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 18
    :try_start_0
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->d()Lcom/google/protobuf/s0;

    move-result-object v1

    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/s0;->parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    :cond_0
    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 20
    :try_start_1
    iget-object p2, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 21
    check-cast p2, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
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

    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    .line 24
    :cond_1
    throw p1
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setHandle(Ljava/lang/String;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public setHandleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo;->access$200(Lcom/google/protobuf/h;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->handle_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPublicKey(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->publicKey_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/InvitationDataOuterClass$HostConnectionInfo$Builder;

    move-result-object p0

    return-object p0
.end method
