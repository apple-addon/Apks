.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private leaderParticipantBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field private localParticipantBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 6
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->g()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getLeaderParticipantFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getLocalParticipantFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->access$1700()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLocalParticipantFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLeaderParticipantFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 3

    .line 3
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;)V

    .line 4
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_1

    .line 5
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v2, :cond_0

    .line 6
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-static {v0, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->c(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    move-result-object v2

    check-cast v2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-static {v0, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->c(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    :goto_0
    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    and-int/lit8 v1, v1, 0x2

    if-eqz v1, :cond_3

    .line 8
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v1, :cond_2

    .line 9
    iget-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-static {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    goto :goto_2

    .line 10
    :cond_2
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    move-result-object v1

    check-cast v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-static {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V

    :goto_2
    or-int/lit8 v2, v2, 0x2

    .line 11
    :cond_3
    invoke-static {v0, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;I)V

    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 6
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 7
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->c()V

    .line 9
    :goto_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 10
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_1

    .line 11
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    goto :goto_1

    .line 12
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->c()V

    .line 13
    :goto_1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clear()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->c()V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, -0x3

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    return-object p0
.end method

.method public clearLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->c()V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, -0x2

    .line 18
    .line 19
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->clone()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->g()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLeaderParticipantBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLeaderParticipantFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLeaderParticipantOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLocalParticipantBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->getLocalParticipantFieldBuilder()Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getLocalParticipantOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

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
    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public hasLeaderParticipant()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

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

.method public hasLocalParticipant()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->h()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 10
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLocalParticipant()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeLocalParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    .line 13
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLeaderParticipant()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeLeaderParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    .line 15
    :cond_2
    invoke-static {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->access$1800(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 17
    :try_start_0
    sget-object v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v1, p1, p2}, Lcom/google/protobuf/s0;->parsePartialFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    :cond_0
    return-object p0

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    iget-object p2, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 20
    check-cast p2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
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

    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    .line 23
    :cond_1
    throw p1
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeLeaderParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 39
    .line 40
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 48
    .line 49
    or-int/lit8 p1, p1, 0x2

    .line 50
    .line 51
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 52
    .line 53
    return-object p0
.end method

.method public mergeLocalParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 39
    .line 40
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 48
    .line 49
    or-int/lit8 p1, p1, 0x1

    .line 50
    .line 51
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    .line 52
    .line 53
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setLeaderParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 11
    :goto_0
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public setLeaderParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 6
    :goto_0
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public setLocalParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->build()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 11
    :goto_0
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public setLocalParticipant(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipantBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 6
    :goto_0
    iget p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
