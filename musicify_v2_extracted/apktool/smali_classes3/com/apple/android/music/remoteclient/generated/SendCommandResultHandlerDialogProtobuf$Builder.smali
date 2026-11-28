.class public final Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private actionsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private actions_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private bitField0_:I

.field private localizedMessage_:Ljava/lang/Object;

.field private localizedTitle_:Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 5
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 8
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 9
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;Ljava/lang/Object;)V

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
    and-int/lit8 v0, v0, 0x4

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    or-int/2addr p0, v1

    .line 31
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    and-int/lit8 v0, v0, -0x2

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;Ljava/util/List;)V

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
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private ensureActionsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getActionsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    and-int/2addr v2, v3

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v3, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-direct {v0, v1, v3, v2, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 32
    .line 33
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 34
    .line 35
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addActions(ILcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addActions(ILcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addActions(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addActions(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addActionsBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;

    return-object p0
.end method

.method public addActionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;

    return-object p0
.end method

.method public addAllActions(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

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

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 10
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 11
    :goto_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 12
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearActions()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x2

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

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

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearLocalizedMessage()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getLocalizedMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLocalizedTitle()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getLocalizedTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getActions(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getActionsBuilder(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getActionsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getActionsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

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

.method public getActionsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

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

.method public getActionsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getActionsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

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

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLocalizedMessage()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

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

.method public getLocalizedMessageBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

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

.method public getLocalizedTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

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

.method public getLocalizedTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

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

.method public hasLocalizedMessage()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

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

.method public hasLocalizedTitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandResultMessageProtobuf;->internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsCount()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActions(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;->isInitialized()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_2

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 15
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 16
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 17
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_1

    .line 19
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 21
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 22
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    const/4 v1, 0x0

    .line 24
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 25
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    .line 27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 28
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->access$000()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->getActionsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v1

    :cond_3
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_1

    .line 30
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 31
    :cond_5
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->hasLocalizedTitle()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 32
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 33
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->hasLocalizedMessage()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 36
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 37
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 39
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    .line 40
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 42
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_4

    const/16 v3, 0x12

    if-eq v1, v3, :cond_3

    const/16 v3, 0x1a

    if-eq v1, v3, :cond_2

    .line 43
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

    .line 44
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 45
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 46
    :cond_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 47
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 48
    :cond_4
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 49
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    .line 50
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_5

    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 53
    :cond_5
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 54
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 56
    throw p1

    .line 57
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeActions(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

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

.method public setActions(ILcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setActions(ILcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogActionProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actionsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->ensureActionsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->actions_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setLocalizedMessage(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedMessageBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedMessage_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->localizedTitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultHandlerDialogProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
