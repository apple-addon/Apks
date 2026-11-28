.class public abstract Lcom/google/protobuf/I$b;
.super Lcom/google/protobuf/a$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/I$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<BuilderType:",
        "Lcom/google/protobuf/I$b<",
        "TBuilderType;>;>",
        "Lcom/google/protobuf/a$a<",
        "TBuilderType;>;"
    }
.end annotation


# instance fields
.field private builderParent:Lcom/google/protobuf/I$c;

.field private isClean:Z

.field private meAsParent:Lcom/google/protobuf/I$b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/I$b<",
            "TBuilderType;>.a;"
        }
    .end annotation
.end field

.field private unknownFieldsOrBuilder:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/google/protobuf/a$a;-><init>()V

    .line 3
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 4
    iput-object v0, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, Lcom/google/protobuf/I$b;->builderParent:Lcom/google/protobuf/I$c;

    return-void
.end method

.method public static synthetic access$900(Lcom/google/protobuf/I$b;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;->getAllFieldsMutable()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getAllFieldsMutable()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ge v2, v3, :cond_5

    .line 22
    .line 23
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 28
    .line 29
    iget-object v4, v3, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    iget v3, v4, Lcom/google/protobuf/q$k;->f:I

    .line 34
    .line 35
    add-int/lit8 v3, v3, -0x1

    .line 36
    .line 37
    add-int/2addr v2, v3

    .line 38
    invoke-virtual {p0, v4}, Lcom/google/protobuf/I$b;->hasOneof(Lcom/google/protobuf/q$k;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_0
    invoke-virtual {p0, v4}, Lcom/google/protobuf/I$b;->getOneofFieldDescriptor(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/q$g;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {v3}, Lcom/google/protobuf/q$g;->i()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v3}, Lcom/google/protobuf/I$b;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-nez v5, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0, v3, v4}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    invoke-virtual {p0, v3}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-nez v4, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    :goto_1
    invoke-virtual {p0, v3}, Lcom/google/protobuf/I$b;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v0, v3, v4}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    return-object v0
.end method

.method private setUnknownFieldsInternal(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/M0;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    move-result-object p1

    invoke-interface {p1, p0, p2}, Lcom/google/protobuf/I$f$a;->i(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 2
    iput-object v0, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            ")TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    move-result-object p1

    invoke-interface {p1, p0}, Lcom/google/protobuf/I$f$a;->d(Lcom/google/protobuf/I$b;)V

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$k;",
            ")TBuilderType;"
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->a(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$f$c;

    move-result-object p1

    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    iget-object p1, p1, Lcom/google/protobuf/I$f$c;->d:Ljava/lang/reflect/Method;

    .line 6
    invoke-static {p1, p0, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public clone()Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TBuilderType;"
        }
    .end annotation

    .line 6
    invoke-interface {p0}, Lcom/google/protobuf/j0;->getDefaultInstanceForType()Lcom/google/protobuf/d0;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/protobuf/d0;->newBuilderForType()Lcom/google/protobuf/d0$a;

    move-result-object v0

    check-cast v0, Lcom/google/protobuf/I$b;

    .line 7
    invoke-interface {p0}, Lcom/google/protobuf/d0$a;->buildPartial()Lcom/google/protobuf/d0;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object v0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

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

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/protobuf/I$b;->builderParent:Lcom/google/protobuf/I$c;

    .line 3
    .line 4
    return-void
.end method

.method public getAllFields()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;->getAllFieldsMutable()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 6
    .line 7
    return-object p0
.end method

.method public getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p0}, Lcom/google/protobuf/I$f$a;->o(Lcom/google/protobuf/I$b;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p0, Ljava/util/List;

    .line 20
    .line 21
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :cond_0
    return-object p0
.end method

.method public getFieldBuilder(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0}, Lcom/google/protobuf/I$f$a;->h(Lcom/google/protobuf/I$b;)Lcom/google/protobuf/d0$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getOneofFieldDescriptor(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/q$g;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->a(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$f$c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p1, Lcom/google/protobuf/I$f$c;->e:Lcom/google/protobuf/q$g;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    new-array v0, v0, [Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v1, p1, Lcom/google/protobuf/I$f$c;->c:Ljava/lang/reflect/Method;

    .line 24
    .line 25
    invoke-static {v1, p0, v0}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/protobuf/K$c;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/protobuf/K$c;->getNumber()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-lez p0, :cond_1

    .line 36
    .line 37
    iget-object p1, p1, Lcom/google/protobuf/I$f$c;->a:Lcom/google/protobuf/q$b;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Lcom/google/protobuf/q$b;->q(I)Lcom/google/protobuf/q$g;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method

.method public getParentForChildren()Lcom/google/protobuf/I$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$b;->meAsParent:Lcom/google/protobuf/I$b$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/I$b$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/google/protobuf/I$b$a;-><init>(Lcom/google/protobuf/I$b;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/protobuf/I$b;->meAsParent:Lcom/google/protobuf/I$b$a;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/google/protobuf/I$b;->meAsParent:Lcom/google/protobuf/I$b$a;

    .line 13
    .line 14
    return-object p0
.end method

.method public getRepeatedField(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0, p2}, Lcom/google/protobuf/I$f$a;->n(Lcom/google/protobuf/I$b;I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getRepeatedFieldBuilder(Lcom/google/protobuf/q$g;I)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0, p2}, Lcom/google/protobuf/I$f$a;->a(Lcom/google/protobuf/I$b;I)Lcom/google/protobuf/d0$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getRepeatedFieldCount(Lcom/google/protobuf/q$g;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0}, Lcom/google/protobuf/I$f$a;->c(Lcom/google/protobuf/I$b;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/protobuf/M0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/M0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/google/protobuf/M0$a;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/google/protobuf/M0$a;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lcom/google/protobuf/M0$a;

    .line 28
    .line 29
    return-object p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/google/protobuf/M0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/google/protobuf/M0;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    check-cast p0, Lcom/google/protobuf/M0$a;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/M0$a;->a()Lcom/google/protobuf/M0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public hasField(Lcom/google/protobuf/q$g;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0}, Lcom/google/protobuf/I$f$a;->p(Lcom/google/protobuf/I$b;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public hasOneof(Lcom/google/protobuf/q$k;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->a(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$f$c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p1, Lcom/google/protobuf/I$f$c;->e:Lcom/google/protobuf/q$g;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    new-array v1, v0, [Ljava/lang/Object;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/google/protobuf/I$f$c;->c:Ljava/lang/reflect/Method;

    .line 22
    .line 23
    invoke-static {p1, p0, v1}, Lcom/google/protobuf/I;->access$1100(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/google/protobuf/K$c;

    .line 28
    .line 29
    invoke-interface {p0}, Lcom/google/protobuf/K$c;->getNumber()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_1

    .line 34
    .line 35
    return v0

    .line 36
    :cond_1
    const/4 p0, 0x1

    .line 37
    return p0
.end method

.method public abstract internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
.end method

.method public internalGetMapField(I)Lcom/google/protobuf/X;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "No map fields found in "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public internalGetMutableMapField(I)Lcom/google/protobuf/X;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "No map fields found in "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public isClean()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/protobuf/I$b;->isClean:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInitialized()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_4

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/google/protobuf/q$g;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->v()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    return v3

    .line 39
    :cond_1
    iget-object v2, v1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v4, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 46
    .line 47
    if-ne v2, v4, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/google/protobuf/q$g;->i()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/google/protobuf/I$b;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Lcom/google/protobuf/d0;

    .line 76
    .line 77
    invoke-interface {v2}, Lcom/google/protobuf/h0;->isInitialized()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    return v3

    .line 84
    :cond_3
    invoke-virtual {p0, v1}, Lcom/google/protobuf/I$b;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_0

    .line 89
    .line 90
    invoke-virtual {p0, v1}, Lcom/google/protobuf/I$b;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lcom/google/protobuf/d0;

    .line 95
    .line 96
    invoke-interface {v1}, Lcom/google/protobuf/h0;->isInitialized()Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_0

    .line 101
    .line 102
    return v3

    .line 103
    :cond_4
    const/4 p0, 0x1

    .line 104
    return p0
.end method

.method public markClean()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/protobuf/I$b;->isClean:Z

    .line 3
    .line 4
    return-void
.end method

.method public mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/M0;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/protobuf/M0;->b:Lcom/google/protobuf/M0;

    .line 2
    invoke-virtual {v0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p0

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    iput-object p1, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/protobuf/M0$a;->g(Lcom/google/protobuf/M0;)V

    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 8
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public final mergeUnknownLengthDelimitedField(ILcom/google/protobuf/h;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-lez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0$a;->b(I)Lcom/google/protobuf/M0$b$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p2}, Lcom/google/protobuf/M0$b$a;->a(Lcom/google/protobuf/h;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    new-instance p2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, " is not a valid field number."

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
.end method

.method public final mergeUnknownVarintField(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/M0$a;->h(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public newBuilderForField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Lcom/google/protobuf/I$f$a;->j()Lcom/google/protobuf/d0$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public onBuilt()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$b;->builderParent:Lcom/google/protobuf/I$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->markClean()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onChanged()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/I$b;->isClean:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/protobuf/I$b;->builderParent:Lcom/google/protobuf/I$c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/google/protobuf/a$b;->a()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/google/protobuf/I$b;->isClean:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getUnknownFieldSetBuilder()Lcom/google/protobuf/M0$a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/M0$a;->e(ILcom/google/protobuf/i;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    move-result-object p1

    invoke-interface {p1, p0, p2}, Lcom/google/protobuf/I$f$a;->g(Lcom/google/protobuf/I$b;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g;",
            "I",
            "Ljava/lang/Object;",
            ")TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/google/protobuf/I$f;->b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;

    move-result-object p1

    .line 3
    invoke-interface {p1, p0, p2, p3}, Lcom/google/protobuf/I$f$a;->m(Lcom/google/protobuf/I$b;ILjava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public setUnknownFieldSetBuilder(Lcom/google/protobuf/M0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/protobuf/I$b;->unknownFieldsOrBuilder:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/M0;",
            ")TBuilderType;"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFieldsInternal(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    return-object p0
.end method

.method public setUnknownFieldsProto3(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/M0;",
            ")TBuilderType;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFieldsInternal(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
