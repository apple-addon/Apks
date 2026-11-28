.class public final Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    }
.end annotation


# static fields
.field public static final CHARACTERISTICS_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

.field public static final DISPLAYNAME_FIELD_NUMBER:I = 0x4

.field public static final IDENTIFIER_FIELD_NUMBER:I = 0x5

.field public static final LANGUAGETAG_FIELD_NUMBER:I = 0x2

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TYPE_FIELD_NUMBER:I = 0x1

.field private static final serialVersionUID:J


# instance fields
.field private bitField0_:I

.field private characteristics_:Lcom/google/protobuf/Q;

.field private volatile displayName_:Ljava/lang/Object;

.field private volatile identifier_:Ljava/lang/Object;

.field private volatile languageTag_:Ljava/lang/Object;

.field private memoizedIsInitialized:B

.field private type_:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 8
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 10
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    const/4 v1, -0x1

    .line 13
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->memoizedIsInitialized:B

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 15
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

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

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 4
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 7
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/google/protobuf/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;Lcom/google/protobuf/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(ILcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)V
    .locals 0

    .line 1
    iput p0, p1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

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
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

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
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasType()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasType()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasType()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getType()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getType()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eq v1, v2, :cond_3

    .line 43
    .line 44
    return v3

    .line 45
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasLanguageTag()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasLanguageTag()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eq v1, v2, :cond_4

    .line 54
    .line 55
    return v3

    .line 56
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasLanguageTag()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getLanguageTag()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getLanguageTag()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_5

    .line 75
    .line 76
    return v3

    .line 77
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsList()Lcom/google/protobuf/w0;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsList()Lcom/google/protobuf/w0;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasDisplayName()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasDisplayName()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eq v1, v2, :cond_7

    .line 101
    .line 102
    return v3

    .line 103
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasDisplayName()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDisplayName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDisplayName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_8

    .line 122
    .line 123
    return v3

    .line 124
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasIdentifier()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasIdentifier()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eq v1, v2, :cond_9

    .line 133
    .line 134
    return v3

    .line 135
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasIdentifier()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    if-eqz v1, :cond_a

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getIdentifier()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getIdentifier()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_a

    .line 154
    .line 155
    return v3

    .line 156
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-nez p0, :cond_b

    .line 169
    .line 170
    return v3

    .line 171
    :cond_b
    return v0
.end method

.method public getCharacteristics(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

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

.method public getCharacteristicsBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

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

.method public getCharacteristicsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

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

.method public getCharacteristicsList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    return-object p0
.end method

.method public bridge synthetic getCharacteristicsList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDisplayNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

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

.method public getLanguageTag()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLanguageTagBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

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

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSerializedSize()I
    .locals 4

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->k(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-static {v3, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    move v1, v2

    .line 36
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 37
    .line 38
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-ge v2, v3, :cond_3

    .line 43
    .line 44
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 45
    .line 46
    invoke-interface {v3, v2}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v3}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    add-int/2addr v1, v3

    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    add-int/2addr v0, v1

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsList()Lcom/google/protobuf/w0;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-int/2addr v1, v0

    .line 68
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 69
    .line 70
    const/4 v2, 0x4

    .line 71
    and-int/2addr v0, v2

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {v2, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v1, v0

    .line 81
    :cond_4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 82
    .line 83
    and-int/lit8 v0, v0, 0x8

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    const/4 v0, 0x5

    .line 88
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    .line 89
    .line 90
    invoke-static {v0, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    add-int/2addr v1, v0

    .line 95
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    add-int/2addr v0, v1

    .line 104
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 105
    .line 106
    return v0
.end method

.method public getType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 2
    .line 3
    return p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasDisplayName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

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

.method public hasIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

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

.method public hasLanguageTag()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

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

.method public hasType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasType()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getType()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasLanguageTag()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const/16 v1, 0x25

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getLanguageTag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    add-int/2addr v0, v1

    .line 58
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsCount()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-lez v1, :cond_3

    .line 63
    .line 64
    const/16 v1, 0x25

    .line 65
    .line 66
    const/4 v3, 0x3

    .line 67
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getCharacteristicsList()Lcom/google/protobuf/w0;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    add-int/2addr v0, v1

    .line 80
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasDisplayName()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    const/16 v1, 0x25

    .line 87
    .line 88
    const/4 v3, 0x4

    .line 89
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getDisplayName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    add-int/2addr v0, v1

    .line 102
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->hasIdentifier()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_5

    .line 107
    .line 108
    const/16 v1, 0x25

    .line 109
    .line 110
    const/4 v3, 0x5

    .line 111
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getIdentifier()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    add-int/2addr v0, v1

    .line 124
    :cond_5
    mul-int/lit8 v0, v0, 0x1d

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    add-int/2addr v1, v0

    .line 135
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 136
    .line 137
    return v1
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_LanguageOptionProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->memoizedIsInitialized:B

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
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;)Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf$Builder;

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
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->type_:I

    .line 8
    .line 9
    invoke-virtual {p1, v1, v0}, Lcom/google/protobuf/k;->H(II)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->languageTag_:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ge v0, v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->characteristics_:Lcom/google/protobuf/Q;

    .line 33
    .line 34
    invoke-interface {v1, v0}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x3

    .line 39
    invoke-static {p1, v2, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 46
    .line 47
    const/4 v1, 0x4

    .line 48
    and-int/2addr v0, v1

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->displayName_:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->bitField0_:I

    .line 57
    .line 58
    and-int/lit8 v0, v0, 0x8

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    const/4 v0, 0x5

    .line 63
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->identifier_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/LanguageOptionProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
