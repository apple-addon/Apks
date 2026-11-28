.class public final Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private displayName_:Ljava/lang/Object;

.field private identifier_:Ljava/lang/Object;

.field private type_:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    .line 7
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 9
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    .line 12
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity;->a()Lcom/google/protobuf/q$b;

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 4

    .line 3
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;-><init>(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    .line 5
    :goto_0
    iget-object v3, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    invoke-static {v0, v3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->e(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;Ljava/lang/Object;)V

    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    or-int/lit8 v2, v2, 0x2

    .line 6
    :cond_1
    iget-object v3, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    invoke-static {v0, v3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->d(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;Ljava/lang/Object;)V

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_2

    or-int/lit8 v2, v2, 0x4

    .line 7
    :cond_2
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    invoke-static {v1, v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->f(ILcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V

    .line 8
    invoke-static {v2, v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->c(ILcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V

    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 6
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 7
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 8
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    and-int/lit8 v0, v1, -0x8

    .line 10
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearDisplayName()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDisplayName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearIdentifier()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity;->a()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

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

.method public getType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;->valueOf(I)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;->BasicIdentity:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public hasDisplayName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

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

.method public hasIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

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

.method public hasType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity;->b()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->hasIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 13
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->b(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->hasDisplayName()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 17
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->a(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->hasType()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setType(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 21
    :cond_3
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->access$100(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 23
    :try_start_0
    sget-object v1, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/s0;->parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    :cond_0
    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 25
    :try_start_1
    iget-object p2, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 26
    check-cast p2, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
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

    .line 28
    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 29
    :cond_1
    throw p1
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setDisplayName(Ljava/lang/String;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x2

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDisplayNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x2

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->displayName_:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setIdentifier(Ljava/lang/String;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->identifier_:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setType(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x4

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->type_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
