.class public final Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private command_:I

.field private optionsBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

.field private playerPathBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;I)V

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
    if-eqz v2, :cond_2

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 31
    .line 32
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v0, v0, 0x4

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 42
    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 53
    .line 54
    :goto_2
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x4

    .line 58
    .line 59
    :cond_4
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    or-int/2addr p0, v1

    .line 64
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->internal_static_SendCommandMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getOptionsFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptionsFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_0

    .line 10
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 12
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_1

    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    :cond_1
    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearCommand()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearOptions()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->internal_static_SendCommandMessageProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptionsFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getOptionsOrBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPlayerPathOrBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public hasCommand()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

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

.method public hasOptions()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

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

.method public hasPlayerPath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRSendCommandMessageProto;->internal_static_SendCommandMessageProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->hasOptions()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->isInitialized()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->hasCommand()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getCommand()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->hasOptions()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getOptions()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 15
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->hasPlayerPath()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergePlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 17
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 19
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_6

    .line 20
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0x8

    if-eq v1, v3, :cond_4

    const/16 v3, 0x12

    if-eq v1, v3, :cond_3

    const/16 v3, 0x1a

    if-eq v1, v3, :cond_2

    .line 21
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

    .line 22
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 23
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 24
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 25
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptionsFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 26
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 27
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 28
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->o()I

    move-result v1

    .line 29
    invoke-static {v1}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    move-result-object v3

    if-nez v3, :cond_5

    .line 30
    invoke-virtual {p0, v2, v1}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto :goto_0

    .line 31
    :cond_5
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 32
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 33
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 35
    throw p1

    .line 36
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getOptionsBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x2

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergePlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->getPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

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
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x4

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->getNumber()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->command_:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->optionsBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->options_:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->playerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
