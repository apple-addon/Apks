.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "GroupSessionParticipantProtobuf"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final CONNECTED_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field public static final GUEST_FIELD_NUMBER:I = 0x4

.field public static final HIDDEN_FIELD_NUMBER:I = 0x5

.field public static final IDENTIFIER_FIELD_NUMBER:I = 0x1

.field public static final IDENTITY_FIELD_NUMBER:I = 0x2

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private connected_:Z

.field private guest_:Z

.field private hidden_:Z

.field private volatile identifier_:Ljava/lang/Object;

.field private identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

.field private memoizedIsInitialized:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->memoizedIsInitialized:B

    .line 7
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    const/4 p1, -0x1

    .line 4
    iput-byte p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;-><init>()V

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 11
    new-instance v0, Lcom/google/protobuf/M0$a;

    invoke-direct {v0}, Lcom/google/protobuf/M0$a;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-nez v1, :cond_9

    .line 12
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/16 v4, 0xa

    if-eq v2, v4, :cond_8

    const/16 v4, 0x12

    if-eq v2, v4, :cond_5

    const/16 v4, 0x18

    if-eq v2, v4, :cond_4

    const/16 v4, 0x20

    if-eq v2, v4, :cond_3

    const/16 v4, 0x28

    if-eq v2, v4, :cond_2

    .line 13
    invoke-virtual {p0, p1, v0, p2, v2}, Lcom/google/protobuf/I;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_1
    move v1, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_3

    .line 14
    :cond_2
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    or-int/lit8 v2, v2, 0x10

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 15
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v2

    iput-boolean v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hidden_:Z

    goto :goto_0

    .line 16
    :cond_3
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    or-int/lit8 v2, v2, 0x8

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 17
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v2

    iput-boolean v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->guest_:Z

    goto :goto_0

    .line 18
    :cond_4
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    or-int/lit8 v2, v2, 0x4

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 19
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v2

    iput-boolean v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->connected_:Z

    goto :goto_0

    .line 20
    :cond_5
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    and-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_6

    .line 21
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    move-result-object v2

    goto :goto_1

    :cond_6
    const/4 v2, 0x0

    .line 22
    :goto_1
    sget-object v3, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-virtual {p1, v3, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v3

    check-cast v3, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    iput-object v3, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    if-eqz v2, :cond_7

    .line 23
    invoke-virtual {v2, v3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 25
    :cond_7
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    or-int/lit8 v2, v2, 0x2

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    goto :goto_0

    .line 26
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v2

    .line 27
    iget v4, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    or-int/2addr v3, v4

    iput v3, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 28
    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 29
    :goto_2
    :try_start_1
    new-instance p2, Lcom/google/protobuf/L;

    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 30
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 31
    throw p2

    .line 32
    :goto_3
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 33
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    :goto_4
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p2

    iput-object p2, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 35
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    .line 36
    throw p1

    .line 37
    :cond_9
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$300(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(ILcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->connected_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->guest_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hidden_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->u()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentifier()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentifier()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentifier()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    return v3

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentity()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentity()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eq v1, v2, :cond_4

    .line 58
    .line 59
    return v3

    .line 60
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentity()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    return v3

    .line 81
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasConnected()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasConnected()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v1, v2, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasConnected()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getConnected()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getConnected()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eq v1, v2, :cond_7

    .line 107
    .line 108
    return v3

    .line 109
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasGuest()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasGuest()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eq v1, v2, :cond_8

    .line 118
    .line 119
    return v3

    .line 120
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasGuest()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getGuest()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getGuest()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eq v1, v2, :cond_9

    .line 135
    .line 136
    return v3

    .line 137
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasHidden()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasHidden()Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eq v1, v2, :cond_a

    .line 146
    .line 147
    return v3

    .line 148
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasHidden()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_b

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getHidden()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getHidden()Z

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-eq v1, v2, :cond_b

    .line 163
    .line 164
    return v3

    .line 165
    :cond_b
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 166
    .line 167
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 168
    .line 169
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-nez p0, :cond_c

    .line 174
    .line 175
    return v3

    .line 176
    :cond_c
    return v0
.end method

.method public getConnected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->connected_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getGuest()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->guest_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getHidden()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hidden_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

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

.method public getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getIdentityOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identity_:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    and-int/2addr v1, v2

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    :cond_2
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    and-int/2addr v1, v2

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const/4 v1, 0x3

    .line 43
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v0, v1

    .line 48
    :cond_3
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 49
    .line 50
    and-int/lit8 v1, v1, 0x8

    .line 51
    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    add-int/2addr v0, v1

    .line 59
    :cond_4
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 60
    .line 61
    and-int/lit8 v1, v1, 0x10

    .line 62
    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    const/4 v1, 0x5

    .line 66
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v0, v1

    .line 71
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    add-int/2addr v1, v0

    .line 78
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 79
    .line 80
    return v1
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasConnected()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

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

.method public hasGuest()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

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

.method public hasHidden()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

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

.method public hasIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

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

.method public hasIdentity()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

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

.method public hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit16 v0, v0, 0x30b

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentifier()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x35

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x25

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasIdentity()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasConnected()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const/16 v1, 0x25

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getConnected()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasGuest()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    const/16 v1, 0x25

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getGuest()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hasHidden()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const/16 v1, 0x25

    .line 113
    .line 114
    const/4 v3, 0x5

    .line 115
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getHidden()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    mul-int/lit8 v0, v0, 0x1d

    .line 129
    .line 130
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 131
    .line 132
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    add-int/2addr v1, v0

    .line 137
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 138
    .line 139
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;->v()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->memoizedIsInitialized:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->identifier_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    and-int/2addr v0, v1

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    iget-boolean v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->connected_:Z

    .line 33
    .line 34
    invoke-virtual {p1, v0, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 38
    .line 39
    and-int/lit8 v0, v0, 0x8

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    iget-boolean v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->guest_:Z

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->x(IZ)V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->bitField0_:I

    .line 49
    .line 50
    and-int/lit8 v0, v0, 0x10

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    iget-boolean v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hidden_:Z

    .line 56
    .line 57
    invoke-virtual {p1, v0, v1}, Lcom/google/protobuf/k;->x(IZ)V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method
