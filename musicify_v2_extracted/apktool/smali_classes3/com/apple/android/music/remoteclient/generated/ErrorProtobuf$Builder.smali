.class public final Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private code_:I

.field private domain_:Ljava/lang/Object;

.field private localizedDescription_:Ljava/lang/Object;

.field private localizedFailureReason_:Ljava/lang/Object;

.field private underlyingErrorsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private underlyingErrors_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 7
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 0

    .line 8
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 9
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 12
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;Ljava/lang/Object;)V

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
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 20
    .line 21
    invoke-static {v2, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->g(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v0, v0, 0x8

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    or-int/2addr p0, v1

    .line 53
    invoke-static {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->f(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x10

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    and-int/lit8 v0, v0, -0x11

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;Ljava/util/List;)V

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
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private ensureUnderlyingErrorsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x10

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->internal_static_ErrorProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x10

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method


# virtual methods
.method public addAllUnderlyingErrors(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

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

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public addUnderlyingErrors(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addUnderlyingErrors(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addUnderlyingErrors(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addUnderlyingErrors(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addUnderlyingErrorsBuilder()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public addUnderlyingErrorsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->isInitialized()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 2

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 9
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 10
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 12
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 14
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 15
    :goto_0
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearCode()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearDomain()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDomain()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearLocalizedDescription()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getLocalizedDescription()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLocalizedFailureReason()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getLocalizedFailureReason()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearUnderlyingErrors()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x11

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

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

.method public clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->internal_static_ErrorProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDomain()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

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

.method public getDomainBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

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

.method public getLocalizedDescription()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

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

.method public getLocalizedDescriptionBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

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

.method public getLocalizedFailureReason()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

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
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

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

.method public getLocalizedFailureReasonBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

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

.method public getUnderlyingErrors(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getUnderlyingErrorsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getUnderlyingErrorsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;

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

.method public getUnderlyingErrorsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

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

.method public getUnderlyingErrorsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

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

.method public getUnderlyingErrorsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;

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
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getUnderlyingErrorsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ErrorProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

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

.method public hasCode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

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

.method public hasDomain()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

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

.method public hasLocalizedDescription()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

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

.method public hasLocalizedFailureReason()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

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

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRErrorProto;->internal_static_ErrorProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 2

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->hasDomain()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->hasCode()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getCode()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setCode(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 17
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->hasLocalizedDescription()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 18
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->hasLocalizedFailureReason()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 23
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 24
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 25
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_6

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 28
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 30
    :cond_5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 31
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 32
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_1

    .line 33
    :cond_6
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    .line 34
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 36
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 37
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    const/4 v1, 0x0

    .line 38
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 39
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 40
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    .line 41
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x11

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 42
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->access$000()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->getUnderlyingErrorsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v1

    :cond_7
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_1

    .line 44
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 45
    :cond_9
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    .line 46
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 47
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_8

    .line 48
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_7

    const/16 v3, 0x10

    if-eq v1, v3, :cond_6

    const/16 v3, 0x1a

    if-eq v1, v3, :cond_5

    const/16 v3, 0x22

    if-eq v1, v3, :cond_4

    const/16 v3, 0x2a

    if-eq v1, v3, :cond_2

    .line 49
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

    .line 50
    :cond_2
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 51
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_3

    .line 53
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 54
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto :goto_0

    .line 56
    :cond_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 57
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x8

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 58
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 59
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 60
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 61
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 62
    :cond_7
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 63
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 64
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 66
    throw p1

    .line 67
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeUnderlyingErrors(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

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

.method public setCode(I)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->code_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setDomain(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDomainBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->domain_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setLocalizedDescription(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedDescriptionBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedDescription_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedFailureReason(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedFailureReasonBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->localizedFailureReason_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setUnderlyingErrors(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setUnderlyingErrors(ILcom/apple/android/music/remoteclient/generated/ErrorProtobuf;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrorsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->ensureUnderlyingErrorsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->underlyingErrors_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ErrorProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
