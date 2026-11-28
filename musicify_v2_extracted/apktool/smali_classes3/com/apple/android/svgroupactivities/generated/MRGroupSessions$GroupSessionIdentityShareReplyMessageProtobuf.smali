.class public final Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/svgroupactivities/generated/MRGroupSessions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "GroupSessionIdentityShareReplyMessageProtobuf"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

.field public static final LEADERPARTICIPANT_FIELD_NUMBER:I = 0x2

.field public static final LOCALPARTICIPANT_FIELD_NUMBER:I = 0x1

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field private localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

.field private memoizedIsInitialized:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    iput-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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
    iput-byte p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 7
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>()V

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 10
    new-instance v0, Lcom/google/protobuf/M0$a;

    invoke-direct {v0}, Lcom/google/protobuf/M0$a;-><init>()V

    const/4 v1, 0x0

    :cond_0
    :goto_0
    if-nez v1, :cond_8

    .line 11
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/16 v4, 0xa

    const/4 v5, 0x0

    if-eq v2, v4, :cond_5

    const/16 v4, 0x12

    if-eq v2, v4, :cond_2

    .line 12
    invoke-virtual {p0, p1, v0, p2, v2}, Lcom/google/protobuf/I;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_1
    move v1, v3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 13
    :cond_2
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    and-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_3

    .line 14
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object v5

    .line 15
    :cond_3
    sget-object v2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-virtual {p1, v2, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v2

    check-cast v2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    if-eqz v5, :cond_4

    .line 16
    invoke-virtual {v5, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 17
    invoke-virtual {v5}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 18
    :cond_4
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    or-int/lit8 v2, v2, 0x2

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    goto :goto_0

    .line 19
    :cond_5
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    and-int/2addr v2, v3

    if-eqz v2, :cond_6

    .line 20
    iget-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    invoke-virtual {v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    move-result-object v5

    .line 21
    :cond_6
    sget-object v2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-virtual {p1, v2, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v2

    check-cast v2, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    if-eqz v5, :cond_7

    .line 22
    invoke-virtual {v5, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;

    .line 23
    invoke-virtual {v5}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf$Builder;->buildPartial()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 24
    :cond_7
    iget v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    or-int/2addr v2, v3

    iput v2, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 25
    :goto_1
    :try_start_1
    new-instance p2, Lcom/google/protobuf/L;

    invoke-direct {p2, p1}, Lcom/google/protobuf/L;-><init>(Ljava/io/IOException;)V

    .line 26
    iput-object p0, p2, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 27
    throw p2

    .line 28
    :goto_2
    iput-object p0, p1, Lcom/google/protobuf/L;->a:Lcom/google/protobuf/g0;

    .line 29
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :goto_3
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p2

    iput-object p2, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 31
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    .line 32
    throw p1

    .line 33
    :cond_8
    invoke-virtual {v0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 34
    invoke-virtual {p0}, Lcom/google/protobuf/I;->makeExtensionsImmutable()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic access$1700()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$1800(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 2
    .line 3
    return-object v0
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

.method public static newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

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
    check-cast p1, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLocalParticipant()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLocalParticipant()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLocalParticipant()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->equals(Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLeaderParticipant()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLeaderParticipant()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLeaderParticipant()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->equals(Ljava/lang/Object;)Z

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
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 82
    .line 83
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 84
    .line 85
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    return v0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getDefaultInstanceForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getLeaderParticipantOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->leaderParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getLocalParticipantOrBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->localParticipant_:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getDefaultInstance()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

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
            "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    and-int/2addr v1, v2

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v2, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_2
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/2addr v1, v0

    .line 45
    iput v1, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 46
    .line 47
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

.method public hasLeaderParticipant()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLocalParticipant()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->hasLeaderParticipant()Z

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
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    mul-int/lit8 v0, v0, 0x1d

    .line 63
    .line 64
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v1, v0

    .line 71
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 72
    .line 73
    return v1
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
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->newBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->newBuilderForType()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;->mergeFrom(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->toBuilder()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLocalParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->bitField0_:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    and-int/2addr v0, v1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionIdentityShareReplyMessageProtobuf;->getLeaderParticipant()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
